package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.action_add
import adminpanel.shared.generated.resources.action_add_scrap_item
import adminpanel.shared.generated.resources.action_cancel
import adminpanel.shared.generated.resources.action_next_page
import adminpanel.shared.generated.resources.action_previous_page
import adminpanel.shared.generated.resources.cd_more_actions
import adminpanel.shared.generated.resources.header_action
import adminpanel.shared.generated.resources.header_category
import adminpanel.shared.generated.resources.header_rate
import adminpanel.shared.generated.resources.header_scrap_item
import adminpanel.shared.generated.resources.header_status
import adminpanel.shared.generated.resources.header_unit
import adminpanel.shared.generated.resources.label_category
import adminpanel.shared.generated.resources.label_name
import adminpanel.shared.generated.resources.label_rate
import adminpanel.shared.generated.resources.label_status
import adminpanel.shared.generated.resources.nav_scrap_rates
import adminpanel.shared.generated.resources.notify_customers
import adminpanel.shared.generated.resources.notify_customers_subtitle
import adminpanel.shared.generated.resources.scrap_rates_subtitle
import adminpanel.shared.generated.resources.status_active
import adminpanel.shared.generated.resources.status_inactive
import adminpanel.shared.generated.resources.status_pending
import adminpanel.shared.generated.resources.status_price_down
import adminpanel.shared.generated.resources.status_price_up
import adminpanel.shared.generated.resources.unit_per_kg
import adminpanel.shared.generated.resources.unit_per_piece
import adminpanel.shared.generated.resources.unit_slash_kg
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.StringResource
import androidx.compose.foundation.background
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W800
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.window.core.layout.WindowSizeClass
import kotlinx.coroutines.launch
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.layout.heightIn

enum class ScrapStatus(val label: StringResource) {
    ACTIVE(Res.string.status_active),
    INACTIVE(Res.string.status_inactive),
    PENDING(Res.string.status_pending),
    PRICE_UP(Res.string.status_price_up),
    PRICE_DOWN(Res.string.status_price_down),
}

/** Chip colours for each status: written once, used by the table and the list. */
private fun ScrapStatus.colors(): StatusColors = when (this) {
    ScrapStatus.ACTIVE -> StatusColors.Active
    ScrapStatus.INACTIVE -> StatusColors.Inactive
    ScrapStatus.PENDING -> StatusColors.Pending
    ScrapStatus.PRICE_UP -> StatusColors.PriceUp
    ScrapStatus.PRICE_DOWN -> StatusColors.PriceDown
}

data class ScrapItem(
    val id: String,
    val name: String,
    val rate: Int,
    val unit: String,
    val category: String,
    val status: ScrapStatus,
)

val scrapItems = listOf(
    ScrapItem("#SP100231", "Newspaper", 14, "per kg", "Paper", ScrapStatus.ACTIVE),
    ScrapItem("#SP100232", "Cardboard", 10, "per kg", "Paper", ScrapStatus.PRICE_DOWN),
    ScrapItem("#SM200118", "Iron", 28, "per kg", "Metal", ScrapStatus.ACTIVE),
    ScrapItem("#SM200119", "Copper", 650, "per kg", "Metal", ScrapStatus.PRICE_UP),
    ScrapItem("#SM200120", "Brass", 420, "per kg", "Metal", ScrapStatus.PENDING),
    ScrapItem("#SM200121", "Aluminium", 120, "per kg", "Metal", ScrapStatus.ACTIVE),
    ScrapItem("#SL300045", "Plastic Bottles", 12, "per kg", "Plastic", ScrapStatus.INACTIVE),
    ScrapItem("#SE400012", "Old Laptop", 450, "per piece", "E-waste", ScrapStatus.PRICE_UP),
    ScrapItem("#SM200122", "Steel Utensils", 40, "per kg", "Metal", ScrapStatus.PENDING),
    ScrapItem("#SB500007", "Car Battery", 90, "per kg", "Battery", ScrapStatus.ACTIVE),
)

/* =========================================================
 *  Screen: chooses the layout by window width
 *  Phone  (< 600dp): title + list + floating "Add scrap item"
 *  Tablet / laptop : title + "Add scrap item" button + table
 * ========================================================= */
@Preview
@Composable
fun ScrapRates() {
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val isCompact = !windowSizeClass.isWidthAtLeastBreakpoint(
        WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND
    )
    var isAddScrapItemDialogOpen by remember { mutableStateOf(false) }

    if (isCompact) {
        Box(Modifier.fillMaxSize()) {
            // Phone: the title scrolls away with the list (search bar stays fixed above)
            ScrapRatesList(items = scrapItems, modifier = Modifier.fillMaxSize())
            ExtendedFloatingActionButton(
                onClick = { isAddScrapItemDialogOpen = true },
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text(stringResource(Res.string.action_add_scrap_item)) },
                containerColor = MaterialTheme.colorScheme.primaryContainer,
                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                modifier = Modifier
                    .align(Alignment.BottomEnd)
                    .padding(bottom = 16.dp)
            )
        }
    } else {
        Column(Modifier.fillMaxSize()) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ScrapRatesHeader(isCompact = false, modifier = Modifier.weight(1f))
                Button(onClick = { isAddScrapItemDialogOpen = true }) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text(stringResource(Res.string.action_add_scrap_item))
                }
            }
            // 24dp: matches the visible gap between the chips and the table on Requests
            // (the chips there have an 8dp touch-target margin around them)
            Spacer(Modifier.height(24.dp))
            ScrapRatesTable(items = scrapItems, modifier = Modifier.weight(1f))
        }
    }

    if (isAddScrapItemDialogOpen) {
        showScrapItemDialog(onDismissRequest = { isAddScrapItemDialogOpen = false })
    }
}

/* ---------------------------------------------------------
 *  Title + subtitle (same text on every size, smaller title on phone)
 * --------------------------------------------------------- */
@Composable
private fun ScrapRatesHeader(isCompact: Boolean, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(
            stringResource(Res.string.nav_scrap_rates),
            style = if (isCompact) MaterialTheme.typography.headlineSmall
            else MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            stringResource(Res.string.scrap_rates_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/* ---------------------------------------------------------
 *  Status chip: same look in the table and the list
 * --------------------------------------------------------- */
@Composable
private fun StatusChip(status: ScrapStatus) {
    val colors = status.colors()
    Text(
        stringResource(status.label),
        modifier = Modifier
            .background(colors.container, RoundedCornerShape(16.dp))
            .padding(horizontal = 8.dp),
        fontSize = 12.sp,
        fontWeight = W800,
        color = colors.content,
    )
}

/* ---------------------------------------------------------
 *  Phone: two-line list
 *  Newspaper · Paper
 *  ₹14/kg  [Active]                              ⋮
 * --------------------------------------------------------- */
@Composable
private fun ScrapRatesList(items: List<ScrapItem>, modifier: Modifier = Modifier) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        // space after the last item so it can scroll above the floating button
        contentPadding = PaddingValues(bottom = 88.dp)
    ) {
        // Title + subtitle are the first item, so they scroll with the list
        item {
            ScrapRatesHeader(
                isCompact = true,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        // One block per category (Paper, Metal…), each under a green header
        items.groupBy { it.category }.forEach { (category, group) ->
            item {
                Text(
                    category,
                    modifier = Modifier.padding(top = 16.dp, bottom = 8.dp),
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.primary,
                )
            }
            itemsIndexed(group) { index, scrapItem ->
                // Rows form one rounded block: round only the outer corners
                val rowShape = when {
                    group.size == 1 -> RoundedCornerShape(16.dp)
                    index == 0 -> RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                    index == group.lastIndex -> RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                    else -> RectangleShape
                }
                // 2dp gap between rows: shows the page colour as a thin line
                if (index > 0) Spacer(Modifier.height(2.dp))
                // One line: name, rate (green), status, ⋮
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = 80.dp)
                        .clip(rowShape)
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(start = 16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        scrapItem.name,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.width(12.dp))
                    Text(
                        "₹${scrapItem.rate}/${scrapItem.unit.removePrefix("per ")}",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.primary,
                    )
                    Spacer(Modifier.width(12.dp))
                    StatusChip(scrapItem.status)
                    Spacer(Modifier.weight(1f))
                    IconButton(onClick = { }) {
                        Icon(Icons.Filled.MoreVert, contentDescription = stringResource(Res.string.cd_more_actions))
                    }
                }
            }
        }
    }
}

/* ---------------------------------------------------------
 *  Tablet / laptop: your table (unchanged layout)
 * --------------------------------------------------------- */
@Composable
private fun ScrapRatesTable(items: List<ScrapItem>, modifier: Modifier = Modifier) {
    // One rounded block: scrolling rows + fixed pagination row at the bottom
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(6),
            modifier = Modifier
                .fillMaxWidth()
                // takes the space it needs, up to what is left above the pagination;
                // the pagination row stays fixed below
                .weight(1f, fill = false),
            // No scrolling: each page shows a fixed set of rows, pagination moves between pages
            userScrollEnabled = false
        ) {
            stickyHeader {
                Row(
                    Modifier.fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    val headers = listOf(
                        Res.string.header_scrap_item, Res.string.header_rate, Res.string.header_unit,
                        Res.string.header_category, Res.string.header_status, Res.string.header_action
                    )
                    headers.forEachIndexed { index, title ->
                        Text(
                            stringResource(title),
                            Modifier.weight(1f),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            textAlign = when (index) {
                                0 -> TextAlign.Start
                                headers.lastIndex -> TextAlign.End
                                else -> TextAlign.Center
                            }
                        )
                    }
                }
            }
            items.forEach { scrapItem ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    // 2dp gap between rows: shows the page colour as a thin line
                    Spacer(Modifier.height(2.dp))
                }
                // Every cell is 56dp tall (same row height as the Requests table),
                // content centred vertically
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceContainerLow)
                            .padding(start = 20.dp)
                            .height(56.dp),
                        contentAlignment = Alignment.CenterStart
                    ) {
                        Text(
                            scrapItem.name,
                            fontSize = 12.sp,
                            fontWeight = W800,
                        )
                    }
                }
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLow).height(56.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "₹ ${scrapItem.rate}",
                            fontSize = 12.sp,
                            fontWeight = W800,
                            color = MaterialTheme.colorScheme.primary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLow).height(56.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            scrapItem.unit,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLow).height(56.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            scrapItem.category,
                            fontSize = 12.sp,
                            textAlign = TextAlign.Center
                        )
                    }
                }
                item {
                    Box(
                        modifier = Modifier.fillMaxWidth().background(MaterialTheme.colorScheme.surfaceContainerLow).height(56.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        StatusChip(scrapItem.status)
                    }
                }
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(MaterialTheme.colorScheme.surfaceContainerLow)
                            .padding(end = 20.dp)
                            .height(56.dp),
                        contentAlignment = Alignment.CenterEnd,
                    ) {
                        Icon(Icons.Filled.MoreHoriz, contentDescription = stringResource(Res.string.cd_more_actions))
                    }
                }
            }
        }
        // Pagination row (UI only: page selection and clicks are yours to wire).
        // Outside the list, so it stays fixed at the bottom of the block.
        // ‹ Previous            01  02  03  04  …  10  11            Next ›
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                // 24dp above: clear separation from the last row (no divider);
                // 16dp below: even space to the block's bottom edge
                .padding(start = 8.dp, end = 8.dp, top = 24.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Disabled on page 1: Material greys it out by itself
            TextButton(onClick = {}, enabled = false) {
                Text(stringResource(Res.string.action_previous_page), style = MaterialTheme.typography.labelMedium)
            }
            Spacer(Modifier.weight(1f))
            Row(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                listOf("01", "02", "03", "04", "…", "10", "11").forEach { page ->
                    if (page == "…") {
                        Text(
                            page,
                            modifier = Modifier.padding(horizontal = 4.dp),
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    } else {
                        val selected = page == "01"
                        Box(
                            modifier = Modifier
                                .size(32.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (selected) MaterialTheme.colorScheme.primary
                                    else MaterialTheme.colorScheme.surfaceContainerLow
                                )
                                .clickable {},
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                page,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (selected) MaterialTheme.colorScheme.onPrimary
                                else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.weight(1f))
            TextButton(
                onClick = {},
                colors = ButtonDefaults.textButtonColors(
                    contentColor = MaterialTheme.colorScheme.onSurface
                )
            ) {
                Text(stringResource(Res.string.action_next_page), style = MaterialTheme.typography.labelMedium)
            }
        }
    }
}




/* =========================================================
 *  Add / edit scrap item dialog
 *  Phone : wider dialog (screen - 16dp each side), one field per row
 *  Laptop: same size as before, two fields per row
 * ========================================================= */
@Preview
@Composable
private fun showScrapItemDialog(
    onDismissRequest: () -> Unit,
    isOpenForUpdate: Boolean? = false,
    scrapItem: ScrapItem? = null
) {
    val isCompact = !currentWindowAdaptiveInfoV2().windowSizeClass
        .isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)
    val scope = rememberCoroutineScope()
    var shouldShowPleaseWaitProgress by remember { mutableStateOf(false) }
    val options = listOf("Option 1", "Option 2", "Option 3", "Option 4", "Option 5")
    var isChecked by remember { mutableStateOf(false) }

    Dialog(
        onDismissRequest,
        DialogProperties(
            dismissOnBackPress = false,
            dismissOnClickOutside = false,
            // phone: let the dialog use the screen width (default is too narrow)
            usePlatformDefaultWidth = !isCompact
        )
    ) {
        Column(
            modifier = Modifier
                .then(
                    if (isCompact) Modifier.fillMaxWidth().padding(horizontal = 16.dp)
                    else Modifier.width(480.dp)
                )
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.background)
                .verticalScroll(rememberScrollState())
                .padding(if (isCompact) 24.dp else 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                stringResource(Res.string.action_add_scrap_item),
                fontSize = 24.sp,
                fontWeight = W800,
                lineHeight = 25.sp,
            )
            OutlinedTextField(
                state = rememberTextFieldState(),
                label = { Text(stringResource(Res.string.label_name)) },
                lineLimits = TextFieldLineLimits.SingleLine,
                modifier = Modifier.fillMaxWidth()
            )
            // Category + Status: side by side on laptop, stacked on phone
            TwoFields(
                isCompact = isCompact,
                first = { modifier -> DropdownField(stringResource(Res.string.label_category), options, modifier) },
                second = { modifier -> DropdownField(stringResource(Res.string.label_status), options, modifier) }
            )
            // Rate + per kg / per piece: side by side on laptop, stacked on phone
            TwoFields(
                isCompact = isCompact,
                first = { modifier ->
                    OutlinedTextField(
                        state = rememberTextFieldState(),
                        label = { Text(stringResource(Res.string.label_rate)) },
                        lineLimits = TextFieldLineLimits.SingleLine,
                        modifier = modifier,
                        leadingIcon = { Icon(Icons.Filled.CurrencyRupee, "") },
                        trailingIcon = { Text(stringResource(Res.string.unit_slash_kg)) }
                    )
                },
                second = { modifier ->
                    SingleChoiceSegmentedButtonRow(modifier = modifier) {
                        SegmentedButton(
                            selected = true,
                            onClick = { },
                            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
                        ) {
                            Text(stringResource(Res.string.unit_per_kg))
                        }
                        SegmentedButton(
                            selected = false,
                            onClick = { },
                            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
                        ) {
                            Text(stringResource(Res.string.unit_per_piece))
                        }
                    }
                }
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text(stringResource(Res.string.notify_customers))
                    Text(stringResource(Res.string.notify_customers_subtitle), fontSize = 12.sp)
                }
                Switch(
                    checked = isChecked,
                    onCheckedChange = { isChecked = !isChecked }
                )
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                TextButton(onClick = onDismissRequest) {
                    Text(stringResource(Res.string.action_cancel))
                }
                TextButton(
                    onClick = {
                        scope.launch {
                            shouldShowPleaseWaitProgress = true
                        }
                    }
                ) {
                    Text(stringResource(Res.string.action_add))
                }
            }
            if (shouldShowPleaseWaitProgress) {
                showProgressBarDialog {
                    shouldShowPleaseWaitProgress = false
                }
            }
        }
    }
}

/* ---------------------------------------------------------
 *  Two fields: in one row (laptop) or one below the other (phone)
 * --------------------------------------------------------- */
@Composable
private fun TwoFields(
    isCompact: Boolean,
    first: @Composable (Modifier) -> Unit,
    second: @Composable (Modifier) -> Unit,
) {
    if (isCompact) {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            first(Modifier.fillMaxWidth())
            second(Modifier.fillMaxWidth())
        }
    } else {
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            first(Modifier.weight(1f))
            second(Modifier.weight(1f))
        }
    }
}

/* ---------------------------------------------------------
 *  Dropdown field: written once, used for Category and Status.
 *  Each one has its OWN expanded state, so opening one doesn't open the other.
 * --------------------------------------------------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DropdownField(label: String, options: List<String>, modifier: Modifier = Modifier) {
    var expanded by remember { mutableStateOf(false) }
    var selectedOption by remember { mutableStateOf(options.first()) }
    ExposedDropdownMenuBox(
        expanded = expanded,
        onExpandedChange = { expanded = !expanded },
        modifier = modifier
    ) {
        OutlinedTextField(
            state = rememberTextFieldState(),
            label = { Text(label) },
            lineLimits = TextFieldLineLimits.SingleLine,
            readOnly = true,
            trailingIcon = {
                ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
            },
            modifier = Modifier
                .fillMaxWidth()
                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
        )
        ExposedDropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { option ->
                DropdownMenuItem(
                    text = { Text(option) },
                    onClick = {
                        selectedOption = option
                        expanded = false
                    },
                    contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                )
            }
        }
    }
}