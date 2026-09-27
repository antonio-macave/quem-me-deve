package mz.co.macave.quemmedeve.ui.screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import mz.co.macave.quemmedeve.R
import mz.co.macave.quemmedeve.model.Debt
import mz.co.macave.quemmedeve.util.DebtStatus
import mz.co.macave.quemmedeve.util.toMzn

@Composable
fun DebtorBottomSheetContent(
    debtorName: String,
    debtsList: List<Debt>,
    totalDebt: Double,
    totalPaidAmount: Double,
    debtsCount: Int,
    nextDueDate: String,
    pendingDebtsCount: Int,
    paidDebtsCount: Int,
    overdueDebts: Int,
    onDelete: () -> Unit,
    onEdit: () -> Unit,
    onNewDebt: () -> Unit,
    onSeeDebts: () -> Unit
) {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(
                start = 16.dp,
                end = 16.dp,
                bottom = 16.dp
            )
    ) {
        DebtorName(name = debtorName)

        Spacer(Modifier.height(12.dp))
        HorizontalDivider(modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))

        DebtsState(
            pendingDebtsCount = pendingDebtsCount,
            paidDebtsCount = paidDebtsCount,
            overdueDebts = overdueDebts
        )

        Spacer(Modifier.height(12.dp))
        HorizontalDivider(modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))

        if (debtsList.isNotEmpty()) {
            NextDueDate(nextDueDate)
            Spacer(Modifier.height(12.dp))
        }

        Spacer(Modifier.height(12.dp))

        TotalAndPaiAmount(
            totalDebt = totalDebt,
            paidAmount = totalPaidAmount,
            debtsQuantity = debtsCount
        )

        Spacer(Modifier.height(12.dp))
        HorizontalDivider(modifier = Modifier.fillMaxWidth())
        Spacer(Modifier.height(12.dp))

        ActionButtonRow(
            onDelete = { onDelete() },
            onEdit = { onEdit() },
            onNewDebt = { onNewDebt() },
            onSeeDebts = { onSeeDebts() }
        )
    }
}

@Composable
fun DebtorName(name: String){
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Header(debtorName = name)
        Spacer(Modifier.width(8.dp))
        Text(text = name)
    }
}


@Composable
fun NextDueDate(date: String) {
    Column {
        Text(
            text = stringResource(R.string.next_due_date),
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = date,
            style = MaterialTheme.typography.bodyMedium
        )
    }
}

@Composable
fun ActionButtonRow(
    onSeeDebts: () -> Unit,
    onNewDebt: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        ActionButton(
            icon = Icons.AutoMirrored.Filled.List,
            text = stringResource(R.string.see_debts),
            onClick = { onSeeDebts() }
        )

        ActionButton(
            icon = Icons.Default.Add,
            text = stringResource(R.string.new_debt),
            onClick = { onNewDebt() }
        )
        ActionButton(
            icon = Icons.Default.Edit,
            text = stringResource(R.string.edit),
            onClick = { onEdit() }
        )

        ActionButton(
            icon = Icons.Default.Delete,
            text = stringResource(R.string.delete),
            onClick = { onDelete() }
        )
    }
}

@Composable
fun ActionButton(
    icon: ImageVector,
    text: String,
    onClick: () -> Unit
) {
    Column(
        modifier = Modifier
            .padding(4.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        FilledIconButton(
            modifier = Modifier.size(56.dp),
            colors = IconButtonDefaults.iconButtonColors(
                containerColor = MaterialTheme.colorScheme.surface,
                contentColor = MaterialTheme.colorScheme.primary
            ),
            onClick = { onClick() }
        ) {
            Icon(

                imageVector = icon,
                contentDescription = text,
                tint = if (icon == Icons.Default.Delete) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.primary
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = text,
            maxLines = 1,
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.labelSmall
        )
    }
}

@Composable
fun TotalAndPaiAmount(
    totalDebt: Double,
    paidAmount: Double,
    debtsQuantity: Int
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(IntrinsicSize.Min)
    ) {

        Column(
            modifier = Modifier.weight(1f)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.total_debt),
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = totalDebt.toMzn(),
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Spacer(Modifier.height(8.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(16.dp)
            ) {
                Text(
                    text = stringResource(R.string.paid_amount),
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = paidAmount.toMzn(),
                    style = MaterialTheme.typography.bodyLarge
                )
            }

        }

        Spacer(Modifier.width(8.dp))

        Column(
            modifier = Modifier
                .fillMaxHeight()
                .background(
                    color = MaterialTheme.colorScheme.surface,
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = stringResource(R.string.debts),
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "$debtsQuantity",
                style = MaterialTheme.typography.bodyLarge
            )
        }
    }
}

@Composable
fun DebtsState(
    pendingDebtsCount: Int,
    paidDebtsCount: Int,
    overdueDebts: Int
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = stringResource(R.string.debts_state),
            style = MaterialTheme.typography.bodySmall
        )
        Spacer(Modifier.height(8.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DebtStatus(DebtStatus.PENDING.code, pendingDebtsCount)
            DebtStatus(DebtStatus.PAID.code, paidDebtsCount)
            DebtStatus(DebtStatus.OVERDUE.code, overdueDebts)
        }
    }
}