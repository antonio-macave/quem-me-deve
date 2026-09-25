package mz.co.macave.quemmedeve.ui.screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Info
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mz.co.macave.quemmedeve.R
import mz.co.macave.quemmedeve.util.toMzn

@Composable
fun SummaryContainer(
    debtsCount: Int,
    totalAmount: Double,
    onClick: () -> Unit,
) {
    OutlinedCard(
        modifier = Modifier
            .padding(
                horizontal = 16.dp,
                vertical = 8.dp
            )
            .clickable(enabled = true, onClick = onClick)
    ) {
        Column {
            //SummaryHeader()
            //SummaryContent()
        }

    }
}

@Composable
fun SummaryContent(
    expanded: Boolean,
    debtsCount: Int,
    totalAmount: Double,
    onExpandButtonClickListener: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        SummaryHeader(
            debtsCount = debtsCount,
            totalAmount = totalAmount,
            expanded = expanded,
            onExpandButtonClickListener = onExpandButtonClickListener
        )
    }
}

@Composable
fun SummaryExpandedContent(
    customersWithDebt: Int,
    overdueDebts: Int,
    dueToday: Int,
    oldestDebt: String,
    lastPayment: String
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        RowInfo(
            title = stringResource(R.string.costumers_with_debt),
            content = "$customersWithDebt"
        )
        Spacer(Modifier.height(4.dp))
        RowInfo(
            title = stringResource(R.string.overdue_debts),
            content = "$overdueDebts"
        )
        Spacer(Modifier.height(4.dp))
        RowInfo(
            title = stringResource(R.string.due_today),
            content = "$dueToday"
        )
        Spacer(Modifier.height(4.dp))
        RowInfo(
            title = stringResource(R.string.oldest_debt),
            content = oldestDebt //Há 3 dais
        )
        Spacer(Modifier.height(4.dp))
        RowInfo(
            title = stringResource(R.string.last_payment),
            content = lastPayment
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SummaryHeader(
    debtsCount: Int,
    totalAmount: Double,
    expanded: Boolean,
    onExpandButtonClickListener: () -> Unit
) {
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = stringResource(R.string.overview_title),
                style = MaterialTheme.typography.titleSmall
            )
            IconButton(
                onClick = onExpandButtonClickListener
            ) {
                Icon(
                    imageVector = Icons.Default.Info,
                    contentDescription = null
                )
            }
        }
        RowInfo(
            title = stringResource(R.string.pending_debts_count),
            content = debtsCount.toString()
        )
        Spacer(Modifier.height(4.dp))
        RowInfo(
            title = stringResource(R.string.amount_due),
            content = totalAmount.toMzn()
        )
    }
}

@Composable
fun RowInfo(
    title: String,
    content: String,
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall
        )
        Text(
            text = content,
            style = MaterialTheme.typography.bodySmall
        )
    }
}