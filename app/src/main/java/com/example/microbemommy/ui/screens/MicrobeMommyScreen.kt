package com.example.microbemommy.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.microbemommy.data.FermentDao
import com.example.microbemommy.data.LactoDao
import com.example.microbemommy.data.KombuchaDao
import com.example.microbemommy.data.KombuchaBottleDao
import com.example.microbemommy.data.MicrobeDatabase
import com.example.microbemommy.model.CombinedFerment
import com.example.microbemommy.model.FermentData
import com.example.microbemommy.model.FermentFilter
import com.example.microbemommy.model.LactoData
import com.example.microbemommy.model.KombuchaData
import com.example.microbemommy.model.KombuchaBottleData
import com.example.microbemommy.model.toEntity
import com.example.microbemommy.model.toFermentData
import com.example.microbemommy.model.toLactoData
import com.example.microbemommy.model.toKombuchaData
import com.example.microbemommy.model.toKombuchaBottleData
import com.example.microbemommy.ui.components.FermentCard
import com.example.microbemommy.ui.components.FermentList
import com.example.microbemommy.ui.components.LactoCard
import com.example.microbemommy.ui.components.LactoList
import com.example.microbemommy.ui.components.KombuchaCard
import com.example.microbemommy.ui.components.KombuchaList
import com.example.microbemommy.ui.components.KombuchaBottleCard
import com.example.microbemommy.ui.components.KombuchaBottleList
import com.example.microbemommy.ui.dialogs.AddMeadDialog
import com.example.microbemommy.ui.dialogs.AddLactoDialog
import com.example.microbemommy.ui.dialogs.AddKombuchaDialog
import com.example.microbemommy.ui.dialogs.AddKombuchaBottleDialog
import com.example.microbemommy.ui.dialogs.EditMeadDialog
import com.example.microbemommy.ui.dialogs.EditLactoDialog
import com.example.microbemommy.ui.dialogs.EditKombuchaDialog
import com.example.microbemommy.ui.dialogs.EditKombuchaBottleDialog
import com.example.microbemommy.util.SortOption
import com.example.microbemommy.util.getActiveFermentsSorted
import com.example.microbemommy.util.getFinishedFermentsSorted
import com.example.microbemommy.util.getActiveLactoSorted
import com.example.microbemommy.util.getFinishedLactoSorted
import com.example.microbemommy.util.getActiveKombuchaSorted
import com.example.microbemommy.util.getFinishedKombuchaSorted
import com.example.microbemommy.util.getActiveBottlesSorted
import com.example.microbemommy.util.getFinishedBottlesSorted
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class, androidx.compose.foundation.ExperimentalFoundationApi::class)
@Composable
fun MicrobeMommyScreen() {
    val context = LocalContext.current
    val database = remember { MicrobeDatabase.getDatabase(context) }
    val fermentDao = remember { database.fermentDao() }
    val lactoDao = remember { database.lactoDao() }
    val kombuchaDao = remember { database.kombuchaDao() }
    val bottleDao = remember { database.kombuchaBottleDao() }
    val scope = rememberCoroutineScope()

    var showAddMeadDialog by remember { mutableStateOf(false) }
    var showAddLactoDialog by remember { mutableStateOf(false) }
    var showAddKombuchaDialog by remember { mutableStateOf(false) }
    var showAddTypeMenu by remember { mutableStateOf(false) }
    var editingMead by remember { mutableStateOf<FermentData?>(null) }
    var editingLacto by remember { mutableStateOf<LactoData?>(null) }
    var editingKombucha by remember { mutableStateOf<KombuchaData?>(null) }
    var editingBottle by remember { mutableStateOf<KombuchaBottleData?>(null) }
    var bottlingFromKombucha by remember { mutableStateOf<KombuchaData?>(null) }

    val dateFormat = DateTimeFormatter.ofPattern("MM/dd/yy")
    val timeStamp = LocalDateTime.now().format(dateFormat)

    val tabs = listOf("Active", "Finished")
    val pagerState = rememberPagerState(pageCount = { tabs.size })

    var showSortMenu by remember { mutableStateOf(false) }
    var showFilterMenu by remember { mutableStateOf(false) }
    var sortOption by remember { mutableStateOf(SortOption.DATE_OLDEST) }
    var filterOption by remember { mutableStateOf(FermentFilter.ALL) }

    // Collect mead ferments
    val activeMeads by fermentDao.getActiveFermentsSorted(sortOption)
        .collectAsState(initial = emptyList())
    val finishedMeads by fermentDao.getFinishedFermentsSorted(sortOption)
        .collectAsState(initial = emptyList())

    // Collect lacto ferments
    val activeLactos by lactoDao.getActiveLactoSorted(sortOption)
        .collectAsState(initial = emptyList())
    val finishedLactos by lactoDao.getFinishedLactoSorted(sortOption)
        .collectAsState(initial = emptyList())

    // Collect kombucha ferments
    val activeKombuchas by kombuchaDao.getActiveKombuchaSorted(sortOption)
        .collectAsState(initial = emptyList())
    val finishedKombuchas by kombuchaDao.getFinishedKombuchaSorted(sortOption)
        .collectAsState(initial = emptyList())

    // Collect bottles
    val activeBottles by bottleDao.getActiveBottlesSorted(sortOption)
        .collectAsState(initial = emptyList())
    val finishedBottles by bottleDao.getFinishedBottlesSorted(sortOption)
        .collectAsState(initial = emptyList())

    // Combined and sorted lists for "All" filter
    val activeCombined = remember(activeMeads, activeLactos, activeKombuchas, activeBottles, sortOption) {
        val combined = mutableListOf<CombinedFerment>()
        combined.addAll(activeMeads.map { CombinedFerment.Mead(it) })
        combined.addAll(activeLactos.map { CombinedFerment.Lacto(it) })
        combined.addAll(activeKombuchas.map { CombinedFerment.Kombucha(it) })
        combined.addAll(activeBottles.map { CombinedFerment.Bottle(it) })

        when (sortOption) {
            SortOption.NAME_AZ -> combined.sortedBy { it.name.lowercase() }
            SortOption.DATE_OLDEST -> combined.sortedBy { it.startDate }
            else -> combined
        }
    }

    val finishedCombined = remember(finishedMeads, finishedLactos, finishedKombuchas, finishedBottles, sortOption) {
        val combined = mutableListOf<CombinedFerment>()
        combined.addAll(finishedMeads.map { CombinedFerment.Mead(it) })
        combined.addAll(finishedLactos.map { CombinedFerment.Lacto(it) })
        combined.addAll(finishedKombuchas.map { CombinedFerment.Kombucha(it) })
        combined.addAll(finishedBottles.map { CombinedFerment.Bottle(it) })

        when (sortOption) {
            SortOption.NAME_AZ -> combined.sortedBy { it.name.lowercase() }
            SortOption.DATE_OLDEST -> combined.sortedBy { it.startDate }
            else -> combined
        }
    }

    Scaffold(
        topBar = {
            Column {
                TopAppBar(
                    title = {
                        Text(
                            text = "Microbe Mommy",
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF6200EE)
                        )
                    },
                    actions = {
                        // Filter Menu
                        Box {
                            TextButton(onClick = { showFilterMenu = true }) {
                                Text(filterOption.displayName)
                            }

                            DropdownMenu(
                                expanded = showFilterMenu,
                                onDismissRequest = { showFilterMenu = false }
                            ) {
                                FermentFilter.values().forEach { filter ->
                                    DropdownMenuItem(
                                        text = {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                RadioButton(
                                                    selected = filterOption == filter,
                                                    onClick = null
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(filter.displayName)
                                            }
                                        },
                                        onClick = {
                                            filterOption = filter
                                            // Reset sort to DATE if switching to ALL and currently on ABV/Salt
                                            if (filter == FermentFilter.ALL && sortOption == SortOption.ABV_OR_SALT_HIGHEST) {
                                                sortOption = SortOption.DATE_OLDEST
                                            }
                                            showFilterMenu = false
                                        }
                                    )
                                }
                            }
                        }

                        // Sort Menu
                        Box {
                            TextButton(onClick = { showSortMenu = true }) {
                                Text("Sort")
                            }

                            DropdownMenu(
                                expanded = showSortMenu,
                                onDismissRequest = { showSortMenu = false }
                            ) {
                                SortOption.values().forEach { option ->
                                    // Skip ABV/Salt/Size option when "All" is selected
                                    if (filterOption == FermentFilter.ALL && option == SortOption.ABV_OR_SALT_HIGHEST) {
                                        return@forEach
                                    }

                                    DropdownMenuItem(
                                        text = {
                                            Row(
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                RadioButton(
                                                    selected = sortOption == option,
                                                    onClick = null
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    when (filterOption) {
                                                        FermentFilter.MEAD -> option.meadDisplayName
                                                        FermentFilter.LACTO -> option.lactoDisplayName
                                                        FermentFilter.KOMBUCHA -> option.kombuchaDisplayName
                                                        FermentFilter.BOTTLES -> option.bottleDisplayName
                                                        else -> option.allDisplayName

                                                    }
                                                )
                                            }
                                        },
                                        onClick = {
                                            sortOption = option
                                            showSortMenu = false
                                        }
                                    )
                                }
                            }
                        }
                    }
                )
                // Tab Row
                TabRow(
                    selectedTabIndex = pagerState.currentPage,
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    tabs.forEachIndexed { index, title ->
                        Tab(
                            selected = pagerState.currentPage == index,
                            onClick = {
                                scope.launch {
                                    pagerState.animateScrollToPage(index)
                                }
                            },
                            text = {
                                Text(
                                    text = title,
                                    fontWeight = if (pagerState.currentPage == index)
                                        FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            Box {
                FloatingActionButton(onClick = { showAddTypeMenu = true }) {
                    Icon(Icons.Default.Add, contentDescription = "Add Ferment")
                }

                DropdownMenu(
                    expanded = showAddTypeMenu,
                    onDismissRequest = { showAddTypeMenu = false }
                ) {
                    DropdownMenuItem(
                        text = { Text("New Mead") },
                        onClick = {
                            showAddTypeMenu = false
                            showAddMeadDialog = true
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("New Lacto Ferment") },
                        onClick = {
                            showAddTypeMenu = false
                            showAddLactoDialog = true
                        }
                    )
                    DropdownMenuItem(
                        text = { Text("New Kombucha") },
                        onClick = {
                            showAddTypeMenu = false
                            showAddKombuchaDialog = true
                        }
                    )
                }
            }
        }
    ) { innerPadding ->

        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) { page ->
            val isActive = page == 0

            when (filterOption) {
                FermentFilter.ALL -> {
                    CombinedFermentList(
                        combinedFerments = if (isActive) activeCombined else finishedCombined,
                        fermentDao = fermentDao,
                        lactoDao = lactoDao,
                        kombuchaDao = kombuchaDao,
                        bottleDao = bottleDao,
                        scope = scope,
                        emptyMessage = if (isActive) "No active ferments. Tap + to add one!" else "No finished ferments yet.",
                        onEditMead = { editingMead = it },
                        onEditLacto = { editingLacto = it },
                        onEditKombucha = { editingKombucha = it },
                        onEditBottle = { editingBottle = it },
                        onBottleKombucha = { bottlingFromKombucha = it }
                    )
                }
                FermentFilter.MEAD -> {
                    FermentList(
                        ferments = if (isActive) activeMeads else finishedMeads,
                        fermentDao = fermentDao,
                        scope = scope,
                        emptyMessage = if (isActive) "No active meads. Tap + to add one!" else "No finished meads yet.",
                        onEditFerment = { editingMead = it }
                    )
                }
                FermentFilter.LACTO -> {
                    LactoList(
                        lactoFerments = if (isActive) activeLactos else finishedLactos,
                        lactoDao = lactoDao,
                        scope = scope,
                        emptyMessage = if (isActive) "No active lacto ferments. Tap + to add one!" else "No finished lacto ferments yet.",
                        onEditLacto = { editingLacto = it }
                    )
                }
                FermentFilter.KOMBUCHA -> {
                    KombuchaList(
                        kombuchaFerments = if (isActive) activeKombuchas else finishedKombuchas,
                        kombuchaDao = kombuchaDao,
                        scope = scope,
                        emptyMessage = if (isActive) "No active kombucha. Tap + to add one!" else "No finished kombucha yet.",
                        onEditKombucha = { editingKombucha = it },
                        onBottleKombucha = { bottlingFromKombucha = it }
                    )
                }
                FermentFilter.BOTTLES -> {
                    KombuchaBottleList(
                        bottles = if (isActive) activeBottles else finishedBottles,
                        bottleDao = bottleDao,
                        scope = scope,
                        emptyMessage = if (isActive) "No active bottles. Bottle some kombucha!" else "No consumed bottles yet.",
                        onEditBottle = { editingBottle = it }
                    )
                }
            }
        }
    }

    // Add Mead Dialog
    if (showAddMeadDialog) {
        AddMeadDialog(
            onDismiss = { showAddMeadDialog = false },
            onAdd = { fermentData ->
                scope.launch {
                    fermentDao.insertFerment(fermentData.toEntity())
                    showAddMeadDialog = false
                }
            },
            defaultDate = timeStamp
        )
    }

    // Add Lacto Dialog
    if (showAddLactoDialog) {
        AddLactoDialog(
            onDismiss = { showAddLactoDialog = false },
            onAdd = { lactoData ->
                scope.launch {
                    lactoDao.insertLacto(lactoData.toEntity())
                    showAddLactoDialog = false
                }
            },
            defaultDate = timeStamp
        )
    }

    // Add Kombucha Dialog
    if (showAddKombuchaDialog) {
        AddKombuchaDialog(
            onDismiss = { showAddKombuchaDialog = false },
            onAdd = { kombuchaData ->
                scope.launch {
                    kombuchaDao.insertKombucha(kombuchaData.toEntity())
                    showAddKombuchaDialog = false
                }
            },
            defaultDate = timeStamp
        )
    }

    // Add Bottle Dialog (from mother kombucha)
    bottlingFromKombucha?.let { mother ->
        AddKombuchaBottleDialog(
            motherKombucha = mother,
            onDismiss = { bottlingFromKombucha = null },
            onAdd = { bottleData ->
                scope.launch {
                    bottleDao.insertBottle(bottleData.toEntity())
                    bottlingFromKombucha = null
                }
            },
            defaultDate = timeStamp
        )
    }

    // Edit Mead Dialog
    editingMead?.let { mead ->
        EditMeadDialog(
            ferment = mead,
            onDismiss = { editingMead = null },
            onSave = { updatedMead ->
                scope.launch {
                    fermentDao.updateFerment(updatedMead.toEntity())
                    editingMead = null
                }
            }
        )
    }

    // Edit Lacto Dialog
    editingLacto?.let { lacto ->
        EditLactoDialog(
            lacto = lacto,
            onDismiss = { editingLacto = null },
            onSave = { updatedLacto ->
                scope.launch {
                    lactoDao.updateLacto(updatedLacto.toEntity())
                    editingLacto = null
                }
            }
        )
    }

    // Edit Kombucha Dialog
    editingKombucha?.let { kombucha ->
        EditKombuchaDialog(
            kombucha = kombucha,
            onDismiss = { editingKombucha = null },
            onSave = { updatedKombucha ->
                scope.launch {
                    kombuchaDao.updateKombucha(updatedKombucha.toEntity())
                    editingKombucha = null
                }
            }
        )
    }

    // Edit Bottle Dialog
    editingBottle?.let { bottle ->
        EditKombuchaBottleDialog(
            bottle = bottle,
            onDismiss = { editingBottle = null },
            onSave = { updatedBottle ->
                scope.launch {
                    bottleDao.updateBottle(updatedBottle.toEntity())
                    editingBottle = null
                }
            }
        )
    }
}

@Composable
private fun CombinedFermentList(
    combinedFerments: List<CombinedFerment>,
    fermentDao: FermentDao,
    lactoDao: LactoDao,
    kombuchaDao: KombuchaDao,
    bottleDao: KombuchaBottleDao,
    scope: CoroutineScope,
    emptyMessage: String,
    onEditMead: (FermentData) -> Unit,
    onEditLacto: (LactoData) -> Unit,
    onEditKombucha: (KombuchaData) -> Unit,
    onEditBottle: (KombuchaBottleData) -> Unit,
    onBottleKombucha: (KombuchaData) -> Unit
) {
    val dateFormat = DateTimeFormatter.ofPattern("MM/dd/yy")
    val today = LocalDateTime.now().format(dateFormat)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        if (combinedFerments.isEmpty()) {
            Text(
                text = emptyMessage,
                modifier = Modifier.padding(top = 32.dp),
                color = Color.Gray,
                fontSize = 16.sp
            )
        } else {
            combinedFerments.forEach { item ->
                when (item) {
                    is CombinedFerment.Mead -> {
                        val fermentData = item.entity.toFermentData()
                        FermentCard(
                            data = fermentData,
                            onDelete = {
                                scope.launch {
                                    fermentDao.deleteFerment(item.entity)
                                }
                            },
                            onEdit = {
                                onEditMead(fermentData)
                            },
                            onToggleActive = {
                                scope.launch {
                                    fermentDao.updateFerment(
                                        item.entity.copy(active = !item.entity.active)
                                    )
                                }
                            }
                        )
                    }

                    is CombinedFerment.Lacto -> {
                        val lactoData = item.entity.toLactoData()
                        LactoCard(
                            data = lactoData,
                            onDelete = {
                                scope.launch {
                                    lactoDao.deleteLacto(item.entity)
                                }
                            },
                            onEdit = {
                                onEditLacto(lactoData)
                            },
                            onToggleActive = {
                                scope.launch {
                                    lactoDao.updateLacto(
                                        item.entity.copy(active = !item.entity.active)
                                    )
                                }
                            }
                        )
                    }

                    is CombinedFerment.Kombucha -> {
                        val kombuchaData = item.entity.toKombuchaData()
                        KombuchaCard(
                            data = kombuchaData,
                            onDelete = {
                                scope.launch {
                                    kombuchaDao.deleteKombucha(item.entity)
                                }
                            },
                            onEdit = {
                                onEditKombucha(kombuchaData)
                            },
                            onToggleActive = {
                                scope.launch {
                                    kombuchaDao.updateKombucha(
                                        item.entity.copy(active = !item.entity.active)
                                    )
                                }
                            },
                            onMoveToSecondary = {
                                scope.launch {
                                    kombuchaDao.updateKombucha(
                                        item.entity.copy(
                                            inSecondary = true,
                                            secondaryStartDate = today
                                        )
                                    )
                                }
                            },
                            onBottle = {
                                onBottleKombucha(kombuchaData)
                            }
                        )
                    }

                    is CombinedFerment.Bottle -> {
                        val bottleData = item.entity.toKombuchaBottleData()
                        KombuchaBottleCard(
                            data = bottleData,
                            onDelete = {
                                scope.launch {
                                    bottleDao.deleteBottle(item.entity)
                                }
                            },
                            onEdit = {
                                onEditBottle(bottleData)
                            },
                            onToggleActive = {
                                scope.launch {
                                    bottleDao.updateBottle(
                                        item.entity.copy(active = !item.entity.active)
                                    )
                                }
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(80.dp))
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewMicrobeMommyScreen() {
    MicrobeMommyScreen()
}