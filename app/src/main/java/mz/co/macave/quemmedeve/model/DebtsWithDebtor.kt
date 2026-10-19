package mz.co.macave.quemmedeve.model

import androidx.room.Embedded
import androidx.room.Relation

data class DebtsWithDebtor(
    @Embedded val debt: Debt,
    @Relation(
        parentColumn = "debtorId",
        entityColumn = "id"
    )
    val debtor: Debtor
)