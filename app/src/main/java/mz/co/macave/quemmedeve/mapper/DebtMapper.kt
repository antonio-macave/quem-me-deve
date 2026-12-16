package mz.co.macave.quemmedeve.mapper

import mz.co.macave.quemmedeve.model.DebtCardItem
import mz.co.macave.quemmedeve.model.DebtsWithDebtor

fun DebtsWithDebtor.toDebtCardItem(): DebtCardItem {
    return DebtCardItem(
        debtId = debt.id,
        debtorId = debtor.id,
        debtorName = debtor.name,
        debtorSurname = debtor.surname,
        amount = debt.amount,
        paidAmount = debt.paidAmount,
        status = debt.status,
        description = debt.description,
        additionalNotes = debt.additionalNotes,
        dueTo = debt.dueTo
    )
}