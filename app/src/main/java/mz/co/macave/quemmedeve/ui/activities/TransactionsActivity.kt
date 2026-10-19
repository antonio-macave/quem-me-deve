package mz.co.macave.quemmedeve.ui.activities

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import mz.co.macave.quemmedeve.R
import mz.co.macave.quemmedeve.data.DatabaseProvider
import mz.co.macave.quemmedeve.data.repository.DebtRepository
import mz.co.macave.quemmedeve.data.repository.TransactionRepository
import mz.co.macave.quemmedeve.ui.screen.EmptyListScreen
import mz.co.macave.quemmedeve.ui.screen.LoadingScreen
import mz.co.macave.quemmedeve.ui.screen.TransactionsList
import mz.co.macave.quemmedeve.ui.theme.WhoOwesMeTheme
import mz.co.macave.quemmedeve.viewmodel.TransactionsActivityViewModel
import mz.co.macave.quemmedeve.viewmodel.ViewModelFactory

class TransactionsActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            val debtId = intent.getIntExtra("debtId",0)
            val debtorId = intent.getIntExtra("debtorId", 0)
            val debtAmount = intent.getDoubleExtra("debtAmount", 0.0)
            val paidAmount = intent.getDoubleExtra("paidAmount", 0.0)

            val db = DatabaseProvider.getDatabase(applicationContext)
            val transactionDao = db.transactionDao()
            val debtDao = db.debtDao()
            val transactionRepository = TransactionRepository(transactionDao)
            val debtRepository = DebtRepository(debtDao)
            val factory = ViewModelFactory {
                TransactionsActivityViewModel(
                    transactionRepository,
                    debtRepository
                )
            }
            val viewModel: TransactionsActivityViewModel = viewModel(factory = factory)

            WhoOwesMeTheme {
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    topBar = {
                        val isAddTransactionButtonVisible by remember { mutableStateOf(debtAmount > paidAmount) }
                        TransactionsTopAppBar(
                            title = stringResource(R.string.title_activity_transactions),
                            isAddTransactionButtonVisible = isAddTransactionButtonVisible,
                            viewModel = viewModel
                        ) { finish() }

                    }
                ) { innerPadding ->

                    LaunchedEffect(debtId, debtorId)  {
                        viewModel.updateDebtId(debtId)
                        viewModel.updateDebtorId(debtorId)
                        viewModel.updateDebtAmount(debtAmount)
                        viewModel.updatePaidAmount(paidAmount)
                    }

                    Column(Modifier.padding(innerPadding)) {
                        val transactions by viewModel.transactions.collectAsStateWithLifecycle(initialValue = emptyList())
                        val isLoading by viewModel.isLoading.collectAsStateWithLifecycle()
                        when {
                            isLoading -> LoadingScreen()

                            transactions.isEmpty() -> EmptyListScreen(
                                description = stringResource(R.string.empty_list, stringResource(R.string.transactions_lowercase))
                            )

                            else -> TransactionsList(viewModel)

                        }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun TransactionsTopAppBar(
    title: String?,
    viewModel: TransactionsActivityViewModel,
    isAddTransactionButtonVisible: Boolean = true,
    onNavigationButtonClick: () -> Unit
) {
    val context = LocalContext.current
    TopAppBar(
        title = {
            if (title != null) {
                Text(
                    text = title,
                    color = MaterialTheme.colorScheme.onPrimaryContainer
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = onNavigationButtonClick) {
                Icon(imageVector = Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            }
        },
        actions = {
            if (isAddTransactionButtonVisible) {
                IconButton(
                    onClick = {
                        val intent = Intent(context, AddTransactionActivity::class.java).apply {
                            putExtra("debtId", viewModel.debtId.value)
                            putExtra("debtAmount", viewModel.debtAmount.value)
                            putExtra("paidAmount", viewModel.paidAmount.value)
                        }
                        context.startActivity(intent)
                    }
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = stringResource(R.string.title_activity_add_transaction),
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer,
            titleContentColor = MaterialTheme.colorScheme.primary
        )
    )
}