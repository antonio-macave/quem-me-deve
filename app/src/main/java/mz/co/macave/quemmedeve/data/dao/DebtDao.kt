package mz.co.macave.quemmedeve.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow
import mz.co.macave.quemmedeve.model.Debt
import mz.co.macave.quemmedeve.model.DebtCardItem
import mz.co.macave.quemmedeve.model.DebtorWithDebts
import mz.co.macave.quemmedeve.model.DebtsWithDebtor

@Dao
interface DebtDao {

    @Query("SELECT * FROM debts")
    fun getAllDebts(): Flow<List<Debt>>

    @Query("SELECT * FROM debts")
    fun getDebtsWithDebtor(): Flow<List<DebtsWithDebtor>>

    @Query("""
        SELECT 
            debts.id AS debtId, 
            debtors.id AS debtorId, 
            debtors.name AS debtorName,
            debtors.surname AS debtorSurname,
            debts.amount AS amount,
            debts.paidAmount AS paidAmount,
            debts.status AS status,
            debts.description AS description,
            debts.additionalNotes AS additionalNotes,
            debts.dueTo AS dueTo
        FROM debts
        INNER JOIN debtors ON debts.debtorId = debtors.id
        ORDER BY dueTo ASC
        """)
    fun findDebtsWithDebtorName(): Flow<List<DebtCardItem>>

    @Query("SELECT * FROM debts WHERE id IN (:debtIds)")
    suspend fun loadAllDebtsById(debtIds: IntArray): List<Debt>

    @Query("""
        SELECT 
            debts.id AS debtId, 
            debtors.id AS debtorId, 
            debtors.name AS debtorName,
            debtors.surname AS debtorSurname,
            debts.amount AS amount,
            debts.paidAmount AS paidAmount,
            debts.status AS status,
            debts.description AS description,
            debts.additionalNotes AS additionalNotes,
            debts.dueTo AS dueTo
        FROM debts
        INNER JOIN debtors ON debts.debtorId = debtors.id
        WHERE debtors.id IN (:debtorId)
        ORDER BY dueTo ASC
        """)
    fun findDebtsWithDebtorNameByDebtorId(debtorId: IntArray): Flow<List<DebtCardItem>>

    @Query("SELECT * FROM debtors")
    suspend fun findAllDebtorsWithDebts(): List<DebtorWithDebts>

    @Query("SELECT * FROM debts WHERE debtorId = :debtorId")
    fun findDebtsWithDebtorByDebtorId(debtorId: IntArray): Flow<List<DebtsWithDebtor>>

     @Query("SELECT * FROM debts WHERE id = :debtId")
     suspend fun findDebtById(debtId: Int): Debt

    @Query("UPDATE debts SET paidAmount = :paidAmount, amount = :newDebtAmount, status = :newDebtStatus WHERE id = :debtId")
    suspend fun savePaidAmount(debtId: Int, paidAmount: Double, newDebtAmount: Double, newDebtStatus: Int)

    @Update
    suspend fun update(debt: Debt)
    @Insert
    suspend fun insertAll(vararg debts: Debt)

    @Delete
    suspend fun delete(debt: Debt)

    @Query("DELETE FROM debts WHERE id = :debtId")
    suspend fun deleteById(debtId: Int)

}