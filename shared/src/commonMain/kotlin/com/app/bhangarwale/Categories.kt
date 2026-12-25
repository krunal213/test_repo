package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.action_add
import adminpanel.shared.generated.resources.action_add_category
import adminpanel.shared.generated.resources.action_cancel
import adminpanel.shared.generated.resources.action_delete
import adminpanel.shared.generated.resources.action_edit
import adminpanel.shared.generated.resources.action_next_page
import adminpanel.shared.generated.resources.action_previous_page
import adminpanel.shared.generated.resources.action_update
import adminpanel.shared.generated.resources.action_update_category
import adminpanel.shared.generated.resources.categories_subtitle
import adminpanel.shared.generated.resources.cd_more_actions
import adminpanel.shared.generated.resources.delete_category_message
import adminpanel.shared.generated.resources.delete_category_title
import adminpanel.shared.generated.resources.header_action
import adminpanel.shared.generated.resources.header_category
import adminpanel.shared.generated.resources.header_status
import adminpanel.shared.generated.resources.label_category
import adminpanel.shared.generated.resources.nav_categories
import adminpanel.shared.generated.resources.status_active
import adminpanel.shared.generated.resources.status_hidden
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.StringResource
import androidx.compose.foundation.background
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
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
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
import androidx.compose.ui.graphics.vector.ImageVector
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

enum class CategoryStatus(val label: StringResource) {
    ACTIVE(Res.string.status_active),
    HIDDEN(Res.string.status_hidden)
}

/** Chip colours for each status: written once, used by the table and the list. */
private fun CategoryStatus.colors(): CategoryStatusColors = when (this) {
    CategoryStatus.ACTIVE -> CategoryStatusColors.Active
    CategoryStatus.HIDDEN -> CategoryStatusColors.Hidden
}

data class Category(
    val id: String,
    val name: String,
    val categoryStatus: CategoryStatus,
)

val categories = listOf(
    Category("CT001", "Paper", CategoryStatus.ACTIVE),
    Category("CT002", "Plastic", CategoryStatus.ACTIVE),
    Category("CT003", "Metal", CategoryStatus.ACTIVE),
    Category("CT004", "E-waste", CategoryStatus.ACTIVE),
    Category("CT005", "Others", CategoryStatus.HIDDEN),
)

/** true on phones (window narrower than 600dp) */
@Composable
private fun isCompactWindow(): Boolean =
    !currentWindowAdaptiveInfoV2().windowSizeClass
        .isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)

/* =========================================================
 *  Screen: chooses the layout by window width
 *  Phone  (< 600dp): title + list + floating "Add category"
 *  Tablet / laptop : title + "Add category" button + table
 * ========================================================= */
@Preview
@Composable
fun Categories() {
    val isCompact = isCompactWindow()
    var isAddCategoryDialogOpen by remember { mutableStateOf(false) }
    var isUpdateCategoryDialogOpen by remember { mutableStateOf(false) }
    var selectedCategoryToBeUpdated by remember { mutableStateOf<Category?>(null) }
    var isDeleteCategoryDialogOpen by remember { mutableStateOf(false) }
    var selectedCategoryToBeDeleted by remember { mutableStateOf<Category?>(null) }

    // Same Edit / Delete actions for the table and the list
    val onEdit: (Category) -> Unit = { category ->
        isUpdateCategoryDialogOpen = true
        selectedCategoryToBeUpdated = category
    }
    val onDelete: (Category) -> Unit = { category ->
        isDeleteCategoryDialogOpen = true
        selectedCategoryToBeDeleted = category
    }

    if (isCompact) {
        Box(Modifier.fillMaxSize()) {
            // Phone: the title scrolls away with the list (search bar stays fixed above)
            CategoriesList(
                items = categories,
                onEdit = onEdit,
                onDelete = onDelete,
                modifier = Modifier.fillMaxSize()
            )
            ExtendedFloatingActionButton(
                onClick = { isAddCategoryDialogOpen = true },
                icon = { Icon(Icons.Filled.Add, contentDescription = null) },
                text = { Text(stringResource(Res.string.action_add_category)) },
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
                CategoriesHeader(isCompact = false, modifier = Modifier.weight(1f))
                Button(onClick = { isAddCategoryDialogOpen = true }) {
                    Icon(Icons.Filled.Add, contentDescription = null)
                    Spacer(Modifier.width(ButtonDefaults.IconSpacing))
                    Text(stringResource(Res.string.action_add_category))
                }
            }
            // 24dp: matches the visible gap between the chips and the table on Requests
            // (the chips there have an 8dp touch-target margin around them)
            Spacer(Modifier.height(24.dp))
            CategoriesTable(
                items = categories,
                onEdit = onEdit,
                onDelete = onDelete,
                modifier = Modifier.weight(1f)
            )
        }
    }

    if (isAddCategoryDialogOpen) {
        showCategoryDialog(onDismissRequest = { isAddCategoryDialogOpen = false })
    }
    if (isUpdateCategoryDialogOpen) {
        showCategoryDialog(
            isOpenForUpdate = true,
            category = selectedCategoryToBeUpdated,
            onDismissRequest = { isUpdateCategoryDialogOpen = false }
        )
    }
    if (isDeleteCategoryDialogOpen) {
        showDeleteCategoryDialog(
            category = selectedCategoryToBeDeleted as Category,
            onDismissRequest = { isDeleteCategoryDialogOpen = false }
        )
    }
}

/* ---------------------------------------------------------
 *  Title + subtitle (same text on every size, smaller title on phone)
 * --------------------------------------------------------- */
@Composable
private fun CategoriesHeader(isCompact: Boolean, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(
            stringResource(Res.string.nav_categories),
            style = if (isCompact) MaterialTheme.typography.headlineSmall
            else MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            stringResource(Res.string.categories_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/* ---------------------------------------------------------
 *  Status chip: same look in the table and the list
 * --------------------------------------------------------- */
@Composable
private fun CategoryStatusChip(status: CategoryStatus) {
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
 *  ⋮ / ⋯ button with Edit and Delete: written once,
 *  used by the list (vertical dots) and the table (horizontal dots)
 * --------------------------------------------------------- */
@Composable
private fun CategoryActionsMenu(
    icon: ImageVector,
    onEdit: () -> Unit,
    onDelete: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }
    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(icon, contentDescription = stringResource(Res.string.cd_more_actions))
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            DropdownMenuItem(
                text = { Text(stringResource(Res.string.action_edit)) },
                onClick = {
                    expanded = false
                    onEdit()
                }
            )
            DropdownMenuItem(
                text = { Text(stringResource(Res.string.action_delete), color = MaterialTheme.colorScheme.error) },
                onClick = {
                    expanded = false
                    onDelete()
                }
            )
        }
    }
}

/* ---------------------------------------------------------
 *  Phone: list
 *  Paper
 *  [Active]                                      ⋮
 * --------------------------------------------------------- */
@Composable
private fun CategoriesList(
    items: List<Category>,
    onEdit: (Category) -> Unit,
    onDelete: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        // space after the last item so it can scroll above the floating button
        contentPadding = PaddingValues(bottom = 88.dp)
    ) {
        // Title + subtitle are the first item, so they scroll with the list
        item {
            CategoriesHeader(
                isCompact = true,
                modifier = Modifier.padding(bottom = 16.dp)
            )
        }
        itemsIndexed(items) { index, category ->
            // Rows form one rounded block: round only the outer corners
            val rowShape = when {
                items.size == 1 -> RoundedCornerShape(16.dp)
                index == 0 -> RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                index == items.lastIndex -> RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                else -> RectangleShape
            }
            // 2dp gap between rows: shows the page colour as a thin line
            if (index > 0) Spacer(Modifier.height(2.dp))
            // One line: name, status, ⋮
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
                    category.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                )
                Spacer(Modifier.width(12.dp))
                CategoryStatusChip(category.categoryStatus)
                Spacer(Modifier.weight(1f))
                CategoryActionsMenu(
                    icon = Icons.Filled.MoreVert,
                    onEdit = { onEdit(category) },
                    onDelete = { onDelete(category) }
                )
            }
        }
    }
}

/* ---------------------------------------------------------
 *  Tablet / laptop: your table (unchanged layout)
 * --------------------------------------------------------- */
@Composable
private fun CategoriesTable(
    items: List<Category>,
    onEdit: (Category) -> Unit,
    onDelete: (Category) -> Unit,
    modifier: Modifier = Modifier
) {
    // One rounded block that reaches the bottom of the screen:
    // rows at the top, pagination row fixed at the bottom
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surfaceContainerLow)
    ) {
        LazyVerticalGrid(
            columns = GridCells.Fixed(3),
            modifier = Modifier
                .fillMaxWidth()
                // fills the space above the pagination row
                .weight(1f),
            // No scrolling: each page shows a fixed set of rows, pagination moves between pages
            userScrollEnabled = false
        ) {
            stickyHeader {
                Row(
                    Modifier.fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    val headers = listOf(Res.string.header_category, Res.string.header_status, Res.string.header_action)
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
            items.forEach { category ->
                item(span = { GridItemSpan(maxLineSpan) }) {
                    // 2dp gap between rows: shows the page colour as a thin line
                    Spacer(
                        Modifier
                            .fillMaxWidth()
                            .height(2.dp)
                            // painted in the page colour, since the block behind it is now filled
                            .background(MaterialTheme.colorScheme.background)
                    )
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
                            category.name,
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
                        CategoryStatusChip(category.categoryStatus)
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
                        CategoryActionsMenu(
                            icon = Icons.Filled.MoreHoriz,
                            onEdit = { onEdit(category) },
                            onDelete = { onDelete(category) }
                        )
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

/* ---------------------------------------------------------
 *  Dialog frame shared by both dialogs:
 *  phone  = screen width - 16dp each side, 24dp inner padding
 *  laptop = given width, 32dp inner padding (as before)
 * --------------------------------------------------------- */
@Composable
private fun AdaptiveDialog(
    onDismissRequest: () -> Unit,
    content: @Composable () -> Unit
) {
    val isCompact = isCompactWindow()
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
                    else Modifier.width(384.dp)
                )
                .clip(RoundedCornerShape(16.dp))
                .background(MaterialTheme.colorScheme.background)
                .padding(if (isCompact) 24.dp else 32.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            content()
        }
    }
}

@Composable
private fun DialogTitle(text: String) {
    Text(
        text = text,
        fontSize = 24.sp,
        fontWeight = W800,
        lineHeight = 25.sp,
    )
}

@Preview
@Composable
private fun showDeleteCategoryDialog(
    onDismissRequest: () -> Unit,
    category: Category
) {
    AdaptiveDialog(onDismissRequest) {
        DialogTitle(stringResource(Res.string.delete_category_title, category.name))
        Text(stringResource(Res.string.delete_category_message))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.End
        ) {
            TextButton(onClick = onDismissRequest) {
                Text(stringResource(Res.string.action_cancel))
            }
            TextButton(onClick = {}) {
                Text(stringResource(Res.string.action_delete), color = MaterialTheme.colorScheme.error)
            }
        }
    }
}

@Preview
@Composable
private fun showCategoryDialog(
    onDismissRequest: () -> Unit,
    isOpenForUpdate: Boolean? = false,
    category: Category? = null
) {
    val scope = rememberCoroutineScope()
    var shouldShowPleaseWaitProgress by remember { mutableStateOf(false) }
    val (
        titleMessage: String,
        buttonMessage: String,
        categoryTextFieldState: TextFieldState
    ) = if (isOpenForUpdate == true) {
        Triple(
            stringResource(Res.string.action_update_category),
            stringResource(Res.string.action_update),
            rememberTextFieldState(category!!.name)
        )
    } else {
        Triple(
            stringResource(Res.string.action_add_category),
            stringResource(Res.string.action_add),
            rememberTextFieldState("")
        )
    }
    AdaptiveDialog(onDismissRequest) {
        DialogTitle(titleMessage)
        OutlinedTextField(
            state = categoryTextFieldState,
            label = { Text(stringResource(Res.string.label_category)) },
            lineLimits = TextFieldLineLimits.SingleLine,
            modifier = Modifier.fillMaxWidth()
        )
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
                Text(buttonMessage)
            }
        }
        if (shouldShowPleaseWaitProgress) {
            showProgressBarDialog {
                shouldShowPleaseWaitProgress = false
            }
        }
    }
}