package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.action_approve
import adminpanel.shared.generated.resources.action_back
import adminpanel.shared.generated.resources.action_cancel
import adminpanel.shared.generated.resources.action_cancel_request
import adminpanel.shared.generated.resources.action_change
import adminpanel.shared.generated.resources.action_initiate_payment
import adminpanel.shared.generated.resources.action_next
import adminpanel.shared.generated.resources.action_next_page
import adminpanel.shared.generated.resources.action_previous_page
import adminpanel.shared.generated.resources.action_reject
import adminpanel.shared.generated.resources.action_set
import adminpanel.shared.generated.resources.action_set_pickup_date
import adminpanel.shared.generated.resources.cd_more_actions
import adminpanel.shared.generated.resources.estimated_total
import adminpanel.shared.generated.resources.filter_all
import adminpanel.shared.generated.resources.filter_with_count
import adminpanel.shared.generated.resources.header_action
import adminpanel.shared.generated.resources.header_amount
import adminpanel.shared.generated.resources.header_customer
import adminpanel.shared.generated.resources.header_raised
import adminpanel.shared.generated.resources.header_request
import adminpanel.shared.generated.resources.header_status
import adminpanel.shared.generated.resources.header_weight
import adminpanel.shared.generated.resources.nav_requests
import adminpanel.shared.generated.resources.open_in_maps
import adminpanel.shared.generated.resources.pickup_not_scheduled
import adminpanel.shared.generated.resources.pickup_required_before_approving
import adminpanel.shared.generated.resources.raised_on
import adminpanel.shared.generated.resources.requests_subtitle
import adminpanel.shared.generated.resources.section_items_count
import adminpanel.shared.generated.resources.section_pickup_schedule
import adminpanel.shared.generated.resources.section_track_request
import adminpanel.shared.generated.resources.status_accepted
import adminpanel.shared.generated.resources.status_cancelled
import adminpanel.shared.generated.resources.status_completed
import adminpanel.shared.generated.resources.status_pending
import adminpanel.shared.generated.resources.status_rejected
import adminpanel.shared.generated.resources.status_waiting
import adminpanel.shared.generated.resources.step_accepted_hint
import adminpanel.shared.generated.resources.step_customer_approves
import adminpanel.shared.generated.resources.step_customer_approves_hint
import adminpanel.shared.generated.resources.step_payment_initiated
import adminpanel.shared.generated.resources.step_payment_initiated_hint
import adminpanel.shared.generated.resources.step_request_raised
import adminpanel.shared.generated.resources.title_pickup_date
import adminpanel.shared.generated.resources.title_pickup_time
import adminpanel.shared.generated.resources.weight_and_item_count
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.StringResource
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ListItem
import androidx.compose.material3.ListItemDefaults
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.TimePicker
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.material3.rememberTimePickerState
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.TextButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.font.FontWeight.Companion.W800
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.window.core.layout.WindowSizeClass
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.border
import androidx.compose.material.icons.filled.Check

/** Request status with its chip colours (container = background, content = text). */
enum class RequestStatus(val label: StringResource, private val chip: ChipColors) {
    // ChipColors(light background, light text, dark background, dark text)
    PENDING(Res.string.status_pending, ChipColors(Color(0xFFFFF3DC), Color(0xFF946200), Color(0xFF5C4300), Color(0xFFFFDEA6))),
    ACCEPTED(Res.string.status_accepted, ChipColors(Color(0xFFE5F4E3), Color(0xFF1E7B34), Color(0xFF0F5223), Color(0xFFB7F1BD))),
    WAITING(Res.string.status_waiting, ChipColors(Color(0xFFE1ECF7), Color(0xFF1E4E8C), Color(0xFF0D3A6E), Color(0xFFD4E3FF))),
    COMPLETED(Res.string.status_completed, ChipColors(Color(0xFFE5F4E3), Color(0xFF1E7B34), Color(0xFF0F5223), Color(0xFFB7F1BD))),
    REJECTED(Res.string.status_rejected, ChipColors(Color(0xFFFDE7E7), Color(0xFFB3261E), Color(0xFF93000A), Color(0xFFFFDAD6))),
    CANCELLED(Res.string.status_cancelled, ChipColors(Color(0xFFEEF0EA), Color(0xFF5F665C), Color(0xFF33362E), Color(0xFFC5C8BA)));

    val container: Color @Composable get() = chip.container
    val content: Color @Composable get() = chip.content
}

data class Request(
    val id: String,
    val customer: String,
    val weight: String,
    val amount: String,
    val status: RequestStatus,
    val raised: String,
)

val requests = listOf(
    Request("Bhangar1004", "Ramesh Patil", "1,050 kg", "₹48,000", RequestStatus.PENDING, "Today, 10:15 am"),
    Request("Bhangar1006", "Sunita Deshmukh", "180 kg", "₹3,240", RequestStatus.PENDING, "Today, 9:02 am"),
    Request("Bhangar1005", "Imran Shaikh", "420 kg", "₹14,600", RequestStatus.PENDING, "Yesterday"),
    Request("Bhangar1003", "Pooja Wankhede", "820 kg", "₹26,500", RequestStatus.ACCEPTED, "28 Nov"),
    Request("Bhangar1007", "Neha Joshi", "300 kg", "₹6,900", RequestStatus.WAITING, "27 Nov"),
    Request("Bhangar1002", "Anil Kulkarni", "1,050 kg", "₹48,000", RequestStatus.COMPLETED, "26 Nov"),
    Request("Bhangar1001", "Vikas Raut", "1,050 kg", "₹48,000", RequestStatus.REJECTED, "12 Nov"),
    Request("Bhangar1000", "Sachin More", "1,050 kg", "₹48,000", RequestStatus.CANCELLED, "9 Nov"),
)

/** Filter chip labels, same on phone and laptop. */
// label + count shown after it (sample counts; null = no count)
private val requestFilters: List<Pair<StringResource, Int?>> = listOf(
    Res.string.filter_all to null,
    Res.string.status_pending to 3,
    Res.string.status_accepted to 1,
    Res.string.status_waiting to 1,
    Res.string.status_completed to null,
    Res.string.status_rejected to null,
    Res.string.status_cancelled to null,
)

/** true on phones (window narrower than 600dp) */
@Composable
private fun isCompactWindow(): Boolean =
    !currentWindowAdaptiveInfoV2().windowSizeClass
        .isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)

/* =========================================================
 *  Screen: chooses the layout by window width
 *  Phone  (< 600dp): title + filters + list (all scroll together)
 *  Tablet / laptop : title + filters + table
 *  No "Add" button: customers create requests, not the admin.
 * ========================================================= */
@Preview
@Composable
fun Requests(
    // Phone: tapping a row opens the RequestDetails page (you wire the navigation)
    onOpenRequestPage: (Request) -> Unit = {},
) {
    // Laptop: the request whose details dialog is open (null = closed)
    var selectedRequest by remember { mutableStateOf<Request?>(null) }
    val onOpen: (Request) -> Unit = { selectedRequest = it }

    if (isCompactWindow()) {
        RequestsList(items = requests, onOpen = onOpenRequestPage, modifier = Modifier.fillMaxSize())
    } else {
        Column(Modifier.fillMaxSize()) {
            RequestsHeader(isCompact = false)
            Spacer(Modifier.height(16.dp))
            RequestFilterChips()
            Spacer(Modifier.height(16.dp))
            RequestsTable(items = requests, onOpen = onOpen, modifier = Modifier.weight(1f))
        }
    }

    selectedRequest?.let { request ->
        // Pick the dialog for the request's status
        when (request.status) {
            RequestStatus.ACCEPTED -> AcceptedRequestDialog(
                request = request,
                onDismissRequest = { selectedRequest = null }
            )
            else -> PendingRequestDialog(
                request = request,
                onDismissRequest = { selectedRequest = null }
            )
        }
    }
}

/* ---------------------------------------------------------
 *  Title + subtitle (same text on every size, smaller title on phone)
 * --------------------------------------------------------- */
@Composable
private fun RequestsHeader(isCompact: Boolean, modifier: Modifier = Modifier) {
    Column(modifier) {
        Text(
            stringResource(Res.string.nav_requests),
            style = if (isCompact) MaterialTheme.typography.headlineSmall
            else MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold,
        )
        Text(
            stringResource(Res.string.requests_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

/* ---------------------------------------------------------
 *  Filter chips: one row, scrolls sideways when it doesn't fit.
 *  "All" is shown selected; selecting a chip is yours to add.
 * --------------------------------------------------------- */
@Composable
private fun RequestFilterChips(modifier: Modifier = Modifier) {
    LazyRow(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(requestFilters) { filter ->
            FilterChip(
                selected = filter.first == Res.string.filter_all,
                onClick = {},
                label = {
                    val (label, count) = filter
                    Text(
                        if (count == null) stringResource(label)
                        else stringResource(Res.string.filter_with_count, stringResource(label), count)
                    )
                },
                shape = RoundedCornerShape(50),
                colors = FilterChipDefaults.filterChipColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                    selectedLabelColor = MaterialTheme.colorScheme.onSecondaryContainer,
                )
            )
        }
    }
}

/* ---------------------------------------------------------
 *  Status chip: same look in the table and the list
 * --------------------------------------------------------- */
@Composable
fun RequestStatusChip(status: RequestStatus) {
    Text(
        stringResource(status.label),
        modifier = Modifier
            .background(status.container, RoundedCornerShape(16.dp))
            .padding(horizontal = 8.dp),
        fontSize = 12.sp,
        fontWeight = W800,
        color = status.content,
    )
}

/* ---------------------------------------------------------
 *  Phone: list
 *  Bhangar1004 [Pending]                 Today, 10:15 am
 *  Ramesh Patil · ₹48,000 · 1,050 kg
 * --------------------------------------------------------- */
@Composable
private fun RequestsList(
    items: List<Request>,
    onOpen: (Request) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxWidth(),
        contentPadding = PaddingValues(bottom = 16.dp)
    ) {
        // Title scrolls away with the list
        item {
            RequestsHeader(isCompact = true, modifier = Modifier.padding(bottom = 8.dp))
        }
        // Filters stay pinned at the top while the rows scroll under them.
        // Background = page colour, so rows don't show through behind the chips.
        stickyHeader {
            RequestFilterChips(
                modifier = Modifier
                    .background(MaterialTheme.colorScheme.background)
                    .padding(top = 8.dp, bottom = 14.dp)
            )
        }
        itemsIndexed(items) { index, request ->
            // Rows form one rounded block: round only the outer corners
            val rowShape = when {
                items.size == 1 -> RoundedCornerShape(16.dp)
                index == 0 -> RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
                index == items.lastIndex -> RoundedCornerShape(bottomStart = 16.dp, bottomEnd = 16.dp)
                else -> RectangleShape
            }
            // 2dp gap between rows: shows the page colour as a thin line
            if (index > 0) Spacer(Modifier.height(2.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(rowShape)
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .clickable { onOpen(request) }
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        request.id,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Spacer(Modifier.width(8.dp))
                    RequestStatusChip(request.status)
                    Spacer(Modifier.weight(1f))
                    Text(
                        request.raised,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        maxLines = 1,
                    )
                }
                Spacer(Modifier.height(6.dp))
                // Name · amount (green, bold) · weight, cut with "…" if too long
                Text(
                    buildAnnotatedString {
                        append("${request.customer} · ")
                        withStyle(
                            SpanStyle(
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        ) {
                            append(request.amount)
                        }
                        append(" · ${request.weight}")
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
        }
    }
}

/* ---------------------------------------------------------
 *  Tablet / laptop: table (same look as Scrap Rates and Categories)
 *  Columns get different widths with weight()
 * --------------------------------------------------------- */
private val tableHeaders = listOf(
    Res.string.header_request, Res.string.header_customer, Res.string.header_weight,
    Res.string.header_amount, Res.string.header_status, Res.string.header_raised, Res.string.header_action
)
private val tableWeights = listOf(1.2f, 1.4f, 0.9f, 0.9f, 1f, 1.2f, 0.6f)

@Composable
private fun RequestsTable(
    items: List<Request>,
    onOpen: (Request) -> Unit,
    modifier: Modifier = Modifier
) {
    // One rounded block: header + rows, separated by 2dp gaps that show the page colour
    // One rounded block: scrolling rows + fixed pagination row at the bottom
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                // takes the space it needs, up to what is left above the pagination;
                // the pagination row stays fixed below
                .weight(1f, fill = false),
            // No scrolling: each page shows a fixed set of rows, pagination moves between pages
            userScrollEnabled = false,
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            stickyHeader {
                Row(
                    Modifier.fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(horizontal = 20.dp, vertical = 14.dp)
                ) {
                    tableHeaders.forEachIndexed { index, title ->
                        Text(
                            stringResource(title),
                            Modifier.weight(tableWeights[index]),
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            // Request at the left, Action at the right, the rest centred
                            textAlign = when (index) {
                                0 -> TextAlign.Start
                                tableHeaders.lastIndex -> TextAlign.End
                                else -> TextAlign.Center
                            }
                        )
                    }
                }
            }
            items(items) { request ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                        .padding(horizontal = 20.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(request.id, Modifier.weight(tableWeights[0]), fontSize = 12.sp, fontWeight = W800)
                    Text(request.customer, Modifier.weight(tableWeights[1]), fontSize = 12.sp, textAlign = TextAlign.Center)
                    Text(request.weight, Modifier.weight(tableWeights[2]), fontSize = 12.sp, textAlign = TextAlign.Center)
                    Text(request.amount, Modifier.weight(tableWeights[3]), fontSize = 12.sp, fontWeight = W800, textAlign = TextAlign.Center)
                    Row(Modifier.weight(tableWeights[4]), horizontalArrangement = Arrangement.Center) {
                        RequestStatusChip(request.status)
                    }
                    Text(
                        request.raised,
                        Modifier.weight(tableWeights[5]),
                        fontSize = 12.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        textAlign = TextAlign.Center,
                    )
                    Row(Modifier.weight(tableWeights[6]), horizontalArrangement = Arrangement.End) {
                        IconButton(onClick = { onOpen(request) }) {
                            Icon(Icons.Filled.MoreHoriz, contentDescription = stringResource(Res.string.cd_more_actions))
                        }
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
 *  Request details dialog (laptop / tablet only)
 *  Items on the left, customer + pickup on the right.
 *  Phone uses the RequestDetails page instead.
 * ========================================================= */

/** One scrap item inside a request (sample data until the API is ready). */
data class RequestItem(
    val name: String,
    val type: String,
    val weight: String,
    val rate: String,
    val amount: String,
)

val sampleRequestItems = listOf(
    RequestItem("Loha", "Iron", "300 kg", "₹30/kg", "₹9,000"),
    RequestItem("Raddi", "Paper", "500 kg", "₹14/kg", "₹7,000"),
    RequestItem("Plastic", "Bottles", "200 kg", "₹10/kg", "₹2,000"),
    RequestItem("Tamba", "Copper", "50 kg", "₹600/kg", "₹30,000"),
)

/* ---------------------------------------------------------
 *  Request details dialog: one layout, two versions
 *  Pending:  not scheduled + Set pickup date, Reject / Approve
 *  Accepted: date + Change, Accepted ticked, Cancel request / Initiate payment
 * --------------------------------------------------------- */
@Composable
private fun PendingRequestDialog(
    request: Request,
    onDismissRequest: () -> Unit,
) {
    RequestDetailsDialog(
        request = request,
        onDismissRequest = onDismissRequest,
        pickupContent = {
            Column(
                Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(horizontal = 16.dp, vertical = 14.dp)
            ) {
                Text(stringResource(Res.string.pickup_not_scheduled), style = MaterialTheme.typography.bodyLarge)
                Text(
                    stringResource(Res.string.pickup_required_before_approving),
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(12.dp))
                PickupDateButton()
            }
        },
        // Steps (sample values): title, time/hint, done?
        trackSteps = listOf(
            Triple(stringResource(Res.string.step_request_raised), "Today · 10:15 am", true),
            Triple(stringResource(Res.string.status_accepted), stringResource(Res.string.step_accepted_hint), false),
            Triple(stringResource(Res.string.step_payment_initiated), stringResource(Res.string.step_payment_initiated_hint), false),
            Triple(stringResource(Res.string.step_customer_approves), stringResource(Res.string.step_customer_approves_hint), false),
        ),
        actions = {
            TextButton(onClick = { }) {
                Text(stringResource(Res.string.action_reject), color = MaterialTheme.colorScheme.error)
            }
            // disabled until a pickup date is set
            TextButton(onClick = { }, enabled = false) {
                Text(stringResource(Res.string.action_approve))
            }
        }
    )
}

@Composable
private fun AcceptedRequestDialog(
    request: Request,
    onDismissRequest: () -> Unit,
) {
    RequestDetailsDialog(
        request = request,
        onDismissRequest = onDismissRequest,
        // Date and time set: shown with a Change button (sample values)
        pickupContent = {
            Row(
                modifier = Modifier
                    .clip(RoundedCornerShape(16.dp))
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column(Modifier.weight(1f)) {
                    Text("Sat, 20 Dec", style = MaterialTheme.typography.bodyLarge)
                    Text(
                        "10:00 am",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                OutlinedButton(
                    onClick = { },
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                ) {
                    Text(stringResource(Res.string.action_change))
                }
            }
        },
        trackSteps = listOf(
            Triple(stringResource(Res.string.step_request_raised), "Today · 10:15 am", true),
            Triple(stringResource(Res.string.status_accepted), "Today · 10:32 am · by Krunal Kathikar", true),
            Triple(stringResource(Res.string.step_payment_initiated), stringResource(Res.string.step_payment_initiated_hint), false),
            Triple(stringResource(Res.string.step_customer_approves), stringResource(Res.string.step_customer_approves_hint), false),
        ),
        actions = {
            TextButton(onClick = { }) {
                Text(stringResource(Res.string.action_cancel_request), color = MaterialTheme.colorScheme.error)
            }
            TextButton(onClick = { }) {
                Text(stringResource(Res.string.action_initiate_payment))
            }
        }
    )
}

@Composable
private fun RequestDetailsDialog(
    request: Request,
    onDismissRequest: () -> Unit,
    // what changes between Pending and Accepted:
    pickupContent: @Composable () -> Unit,
    trackSteps: List<Triple<String, String, Boolean>>,
    actions: @Composable RowScope.() -> Unit,
) {
    Dialog(
        onDismissRequest,
        DialogProperties(
            // we set the width ourselves (wider than the default dialog)
            usePlatformDefaultWidth = false
        )
    ) {
        Column(
            modifier = Modifier
                .padding(horizontal = 24.dp)
                .widthIn(max = 1120.dp)
                .fillMaxWidth()
                // 28dp corners; same colour pattern as the pages:
                // cream surface behind slightly darker surfaceContainerLow blocks
                .clip(RoundedCornerShape(28.dp))
                .background(MaterialTheme.colorScheme.surface)
                .verticalScroll(rememberScrollState())
                .padding(32.dp)
        ) {
            // Title: Bhangar1004 [Pending]
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    request.id,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.SemiBold,
                )
                Spacer(Modifier.width(12.dp))
                RequestStatusChip(request.status)
            }
            Text(
                stringResource(Res.string.raised_on, request.raised),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
            Spacer(Modifier.height(24.dp))

            // Three columns, 32dp apart (no divider line): Items | Customer + Pickup | Track request.
            // IntrinsicSize.Min: both columns get the height of the taller one.
            Row(
                modifier = Modifier.height(IntrinsicSize.Min),
                horizontalArrangement = Arrangement.spacedBy(32.dp)
            ) {
                // fillMaxHeight: the items block stretches so Estimated total
                // lines up with the bottom of the tallest column
                RequestItemsSection(request, Modifier.weight(1.2f).fillMaxHeight())
                RequestCustomerSection(request, pickupContent, Modifier.weight(1f))
                RequestTrackSection(trackSteps, Modifier.weight(1f))
            }

            Spacer(Modifier.height(24.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                content = actions
            )
        }
    }
}

/** Green small heading used for each section ("Items · 4", "Customer", …) */
@Composable
fun SectionTitle(text: String) {
    Text(
        text,
        style = MaterialTheme.typography.titleSmall,
        fontWeight = FontWeight.Bold,
        color = MaterialTheme.colorScheme.primary,
    )
}

@Composable
private fun RequestItemsSection(
    request: Request,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        SectionTitle(stringResource(Res.string.section_items_count, sampleRequestItems.size))
        Spacer(Modifier.height(8.dp))
        // One rounded block: the items, then Estimated total as the last row.
        // weight(1f): fills the column height, Estimated total at the bottom
        Column(
            Modifier
                .clip(RoundedCornerShape(16.dp))
                .weight(1f)
        ) {
            // Items scroll when there are many (about 4 rows visible);
            // Estimated total stays fixed below them
            Column(
                modifier = Modifier
                    .heightIn(max = 344.dp)
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(2.dp)
            ) {
                sampleRequestItems.forEach { item ->
                    RequestItemRow(item, MaterialTheme.colorScheme.surfaceContainerLow)
                }
            }
            // Empty space below the last item, same colour as the rows
            Spacer(
                Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
            )
            Spacer(Modifier.height(2.dp))
            // Taller than the item rows (24dp top/bottom instead of 14dp)
            EstimatedTotalRow(
                request,
                Modifier
                    .background(MaterialTheme.colorScheme.surfaceContainerLow)
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            )
        }
    }
}

/* ---------------------------------------------------------
 *  Shared by the dialog (laptop) and RequestDetails page (phone)
 * --------------------------------------------------------- */

/** [photo]  Loha (Iron)              ₹9,000
 *           300 kg · ₹30/kg                  */
@Composable
fun RequestItemRow(
    item: RequestItem,
    // background of the row: surfaceContainerLow in the dialog, surface on the phone page
    containerColor: Color,
    modifier: Modifier = Modifier
) {
    // Same pattern as the customer app's request list: Material 3 ListItem
    // (16dp side padding, 16dp gap after the photo, 72dp two-line row)
    ListItem(
        modifier = modifier.fillMaxWidth(),
        colors = ListItemDefaults.colors(containerColor = containerColor),
        leadingContent = {
            // Photo placeholder: replace with the item's image later
            Spacer(
                Modifier
                    .size(48.dp)
                    .clip(MaterialTheme.shapes.small)
                    .background(MaterialTheme.colorScheme.primaryContainer)
            )
        },
        headlineContent = {
            Text(
                buildAnnotatedString {
                    append(item.name)
                    withStyle(SpanStyle(color = MaterialTheme.colorScheme.onSurfaceVariant)) {
                        append(" (${item.type})")
                    }
                }
            )
        },
        supportingContent = { Text("${item.weight} · ${item.rate}") },
        // Amount kept green and bold (money should stand out)
        trailingContent = {
            Text(
                item.amount,
                style = MaterialTheme.typography.titleSmall,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    )
}

/** Estimated total                    ₹48,000
 *  1,050 kg · 4 items                         */
@Composable
fun EstimatedTotalRow(request: Request, modifier: Modifier = Modifier) {
    Row(modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
        Column(Modifier.weight(1f)) {
            Text(
                stringResource(Res.string.estimated_total),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
            )
            Text(
                stringResource(Res.string.weight_and_item_count, request.weight, sampleRequestItems.size),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
        Text(
            request.amount,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
        )
    }
}

@Composable
private fun RequestCustomerSection(
    request: Request,
    pickupContent: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    // Each row on its own background; 2dp gaps show the dialog colour as thin lines
    val rowModifier = Modifier
        .fillMaxWidth()
        .background(MaterialTheme.colorScheme.surfaceContainerLow)
        .padding(horizontal = 16.dp, vertical = 14.dp)
    Column(modifier) {
        SectionTitle(stringResource(Res.string.header_customer))
        Spacer(Modifier.height(8.dp))
        Column(
            modifier = Modifier.clip(RoundedCornerShape(16.dp)),
            verticalArrangement = Arrangement.spacedBy(2.dp)
        ) {
            Column(rowModifier) {
                Text(request.customer, style = MaterialTheme.typography.bodyLarge)
                Text(
                    "+91 98220 41573",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Column(rowModifier) {
                Text("Near Dharampeth Science College", style = MaterialTheme.typography.bodyLarge)
                Text(
                    "Plot 14, Shivaji Nagar, Dharampeth, Nagpur 440010",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    stringResource(Res.string.open_in_maps),
                    modifier = Modifier.clickable { },
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.primary,
                    textDecoration = TextDecoration.Underline,
                )
            }
        }

        Spacer(Modifier.height(24.dp))
        SectionTitle(stringResource(Res.string.section_pickup_schedule))
        Spacer(Modifier.height(8.dp))
        pickupContent()
    }
}

/** Third column: the request's progress, one step per row */
@Composable
private fun RequestTrackSection(
    steps: List<Triple<String, String, Boolean>>,
    modifier: Modifier = Modifier
) {
    Column(modifier) {
        SectionTitle(stringResource(Res.string.section_track_request))
        Spacer(Modifier.height(8.dp))
        // steps: title, time/hint, done? — done steps get a green ✓
        Column(
            Modifier
                .clip(RoundedCornerShape(16.dp))
                .fillMaxWidth()
                .background(MaterialTheme.colorScheme.surfaceContainerLow)
                .padding(horizontal = 16.dp, vertical = 18.dp)
        ) {
            // Line colour leading into step i: green when that step is done
            val doneLine = MaterialTheme.colorScheme.primary
            val pendingLine = MaterialTheme.colorScheme.outlineVariant
            val lineColor = { i: Int -> if (steps[i].third) doneLine else pendingLine }
            steps.forEachIndexed { index, (title, hint, done) ->
                val isLast = index == steps.lastIndex
                // IntrinsicSize.Min: the rail is as tall as the two text lines,
                // so the dot sits at the vertical centre of title + hint
                Row(Modifier.height(IntrinsicSize.Min)) {
                    Column(
                        modifier = Modifier.width(20.dp).fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        // Line above the dot (none for the first step)
                        if (index > 0) {
                            Box(
                                Modifier
                                    .padding(bottom = 2.dp)
                                    .width(2.dp)
                                    .weight(1f)
                                    .background(lineColor(index))
                            )
                        } else {
                            Spacer(Modifier.weight(1f))
                        }
                        if (done) {
                            Box(
                                modifier = Modifier
                                    .size(20.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    Icons.Filled.Check,
                                    contentDescription = null,
                                    modifier = Modifier.size(14.dp),
                                    tint = MaterialTheme.colorScheme.onPrimary
                                )
                            }
                        } else {
                            Box(
                                Modifier
                                    .size(20.dp)
                                    .border(2.dp, MaterialTheme.colorScheme.outline, CircleShape)
                            )
                        }
                        // Line below the dot (none for the last step)
                        if (!isLast) {
                            Box(
                                Modifier
                                    .padding(top = 2.dp)
                                    .width(2.dp)
                                    .weight(1f)
                                    .background(lineColor(index + 1))
                            )
                        } else {
                            Spacer(Modifier.weight(1f))
                        }
                    }
                    Spacer(Modifier.width(16.dp))
                    Column {
                        Text(title, style = MaterialTheme.typography.bodyLarge)
                        Text(
                            hint,
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                // 20dp gap between steps; the line continues through it
                if (!isLast) {
                    Box(
                        Modifier
                            .padding(start = 9.dp)
                            .width(2.dp)
                            .height(20.dp)
                            .background(lineColor(index + 1))
                    )
                }
            }
        }
    }
}

/** "Set pickup date": green border + dark green text so it stands out on the page colour */
@Composable
fun PickupDateButton() {
    // Which dialog is open: 0 = none, 1 = date, 2 = time
    var pickupStep by remember { mutableStateOf(0) }

    OutlinedButton(
        onClick = { pickupStep = 1 },
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
        colors = ButtonDefaults.outlinedButtonColors(
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Text(stringResource(Res.string.action_set_pickup_date))
    }

    if (pickupStep == 1) {
        PickupDatePickerDialog(
            onConfirm = { pickupStep = 2 },   // Next → time
            onDismiss = { pickupStep = 0 },   // Cancel → close
        )
    }
    if (pickupStep == 2) {
        PickupTimePickerDialog(
            onConfirm = { pickupStep = 0 },   // Set → close (save the date/time here later)
            onDismiss = { pickupStep = 1 },   // Back → date
        )
    }
}

/** Step 1 of "Set pickup date": Material 3 date picker in a dialog.
 *  Opened by PickupDateButton. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickupDatePickerDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val datePickerState = rememberDatePickerState()
    DatePickerDialog(
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(stringResource(Res.string.action_next)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(Res.string.action_cancel)) }
        }
    ) {
        DatePicker(
            state = datePickerState,
            title = {
                Text(
                    stringResource(Res.string.title_pickup_date),
                    modifier = Modifier.padding(start = 24.dp, end = 12.dp, top = 16.dp)
                )
            }
        )
    }
}

/** Step 2 of "Set pickup date": Material 3 time picker (clock) in a dialog. */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PickupTimePickerDialog(
    onConfirm: () -> Unit,
    onDismiss: () -> Unit,
) {
    val timePickerState = rememberTimePickerState(initialHour = 9, initialMinute = 0)
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(Res.string.title_pickup_time)) },
        text = { TimePicker(state = timePickerState) },
        confirmButton = {
            TextButton(onClick = onConfirm) { Text(stringResource(Res.string.action_set)) }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(Res.string.action_back)) }
        }
    )
}
