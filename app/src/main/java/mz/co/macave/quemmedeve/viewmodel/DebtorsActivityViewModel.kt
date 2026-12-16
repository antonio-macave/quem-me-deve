package mz.co.macave.quemmedeve.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

import mz.co.macave.quemmedeve.data.repository.DebtorRepository
import mz.co.macave.quemmedeve.model.Debt
import mz.co.macave.quemmedeve.model.Debtor
import mz.co.macave.quemmedeve.model.DebtorWithDebts
import java.time.LocalDate

class DebtorsActivityViewModel(val debtorsRepository: DebtorRepository) : ViewModel() {

    private val _cardExpanded = MutableStateFlow<Int?>(null)
    val cardExpanded: StateFlow<Int?> get() = _cardExpanded.asStateFlow()

    private val _selectedDebtorWithDebts = MutableStateFlow<DebtorWithDebts?>(null)
    val selectedDebtorWithDebts: StateFlow<DebtorWithDebts?> get() = _selectedDebtorWithDebts.asStateFlow()


    private val _isLoading = MutableStateFlow(true)
    val isLoading: StateFlow<Boolean> get() = _isLoading.asStateFlow()

    val debtors = debtorsRepository.getAllDebtors()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val debtorsWithDebts = debtorsRepository.getAllDebtorsWithDebts().onEach {
        _isLoading.value = false
    }

    fun updateSelectedDebtorWithDebts(debtorWithDebts: DebtorWithDebts) {
        _selectedDebtorWithDebts.value = debtorWithDebts
    }

    fun updateCardExpanded(id: Int) {
        _cardExpanded.value = if (_cardExpanded.value == id) null else id
    }

    fun getTotalDebt(debts: List<Debt>): Double {
        return debts.sumOf { it.amount - it.paidAmount }
    }

    fun deleteDebtor(debtor: Debtor) {
        viewModelScope.launch {
            debtorsRepository.deleteDebtor(debtor)
        }
    }

    fun getTotalDebts(debts: List<Debt>): Double {
        return debts.sumOf { it.amount }
    }

    fun getNextDueDate(debts: List<Debt>): LocalDate? {
        val today = LocalDate.now()
        return debts
            .map { it.dueTo }
            .filter { !it.isBefore(today) }
            .minOrNull()
    }

    fun getOverdueDebts(debts: List<Debt>): List<Debt> {
        val today = LocalDate.now()
        return debts.filter { it.dueTo.isBefore(today) }
    }

    fun getOverdueDebtsCount(debts: List<Debt>): Int {
        val today = LocalDate.now()
        return debts.filter { it.dueTo.isBefore(today) }.size
    }

    fun getPaidDebtsCount(debts: List<Debt>): Int {
        return debts.filter { (it.amount - it.paidAmount) <= 0 }.size
    }

    fun getUnpaidDebtsCount(debts: List<Debt>): Int {
        return debts.filter { it.paidAmount < it.amount }.size
    }

    fun getPendingDebtsCount(debts: List<Debt>): Int {
        return debts.filter { (it.amount - it.paidAmount) > 0 }.size
    }

    fun getTotalPaidDebts(debts: List<Debt>): Double {
        return debts.sumOf { it.paidAmount }
    }

    fun getDebtsCount(debts: List<Debt>): Int {
        return debts.size
    }
}