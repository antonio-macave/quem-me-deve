package mz.co.macave.quemmedeve.util

import mz.co.macave.quemmedeve.model.DebtCardItem

fun getCustomersWithDebt(cards: List<DebtCardItem>): Int {
    return cards.count {
        it.amount < it.paidAmount
    }
}