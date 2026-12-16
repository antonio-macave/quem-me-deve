package mz.co.macave.quemmedeve.data.repository

import kotlinx.coroutines.flow.Flow
import mz.co.macave.quemmedeve.data.dao.DebtDao
import mz.co.macave.quemmedeve.model.Debt
import mz.co.macave.quemmedeve.model.DebtCardItem
import mz.co.macave.quemmedeve.model.DebtsWithDebtor

class DebtRepository(private val debtDao: DebtDao) {

    suspend fun saveDebt(debt: Debt) {
        debtDao.insertAll(debt)
    }

    suspend fun savePaidAmount(debtId: Int, paidAmount: Double, newDebtAmount: Double, newDebtStatus: Int) {
        debtDao.savePaidAmount(debtId, paidAmount, newDebtAmount, newDebtStatus)
    }

    suspend fun findDebtById(debtId: Int): Debt {
        return debtDao.findDebtById(debtId)
    }

    fun getAllDebts(): Flow<List<Debt>> {
        return debtDao.getAllDebts()
    }

    suspend fun updateDebt(debt: Debt) {
        debtDao.update(debt)
    }

    fun findDebtsWithDebtorName(): Flow<List<DebtCardItem>> {
        return debtDao.findDebtsWithDebtorName()
    }

    fun findDebtsWithDebtor(): Flow<List<DebtsWithDebtor>> {
        return debtDao.getDebtsWithDebtor();
    }

    fun findDebtWithDebtorByDebtorId(debtorId: IntArray): Flow<List<DebtsWithDebtor>> {
        return debtDao.findDebtsWithDebtorByDebtorId(debtorId)
    }

    suspend fun findDebtsByDebtorId(debtorId: IntArray): List<Debt> {
        return debtDao.loadAllDebtsById(debtorId)
    }

    fun loadAllDebtsByDebtorId(debtorIds: IntArray): Flow<List<DebtCardItem>> {
        return debtDao.findDebtsWithDebtorNameByDebtorId(debtorIds)
    }

    suspend fun deleteDebt(debt: Debt) {
        debtDao.delete(debt)
    }

    suspend fun deleteById(debtId: Int) {
        debtDao.deleteById(debtId)
    }

}