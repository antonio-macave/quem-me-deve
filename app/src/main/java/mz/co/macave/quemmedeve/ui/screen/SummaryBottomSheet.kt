package mz.co.macave.quemmedeve.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp

@Composable
fun SummarySheet(
    customersWithDebt: Int,
    overdueDebts: Int,
    dueToday: Int,
    activeDebtAmount: Double,
) {
    Column(
        modifier = Modifier
            .padding(16.dp)
    ) {
        SummaryItem(
            index = 0,
            title = "Costumers with debt",
            content = "$customersWithDebt"
        )
        Spacer(Modifier.height(4.dp))
        SummaryItem(
            index = 1,
            title = "Overdue debts",
            content = "$overdueDebts"
        )
        Spacer(Modifier.height(4.dp))
        SummaryItem(
            index = 2,
            title = "Due to today",
            content = "$dueToday"
        )
        Spacer(Modifier.height(4.dp))
        SummaryItem(
            index = 3,
            title = "Active debts amount",
            content = "$activeDebtAmount MZN"
        )
    }
}


@Composable
fun SummaryItem(
    index: Int,
    title: String,
    content: String
) {

    val topShape = RoundedCornerShape(
        topStart = 16.dp,
        topEnd = 16.dp,
        bottomStart = 2.dp,
        bottomEnd = 2.dp
    )

    val bottomShape = RoundedCornerShape(
        topStart = 2.dp,
        topEnd = 2.dp,
        bottomStart = 16.dp,
        bottomEnd = 16.dp
    )

    val midShape = RoundedCornerShape(
        topStart = 2.dp,
        topEnd = 2.dp,
        bottomStart = 2.dp,
        bottomEnd = 2.dp
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(
                shape = when (index) {
                    0 -> topShape
                    3 -> bottomShape
                    else -> midShape
                }
            )
            .background(
                color = MaterialTheme.colorScheme.surface
            )
            .padding(10.dp)

    ) {
        Text(
            modifier = Modifier
                .alpha(0.8f),
            text = title,
            style = MaterialTheme.typography.bodySmall,
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = content,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}