package com.app.bhangarwale

import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.action_approve
import adminpanel.shared.generated.resources.action_back
import adminpanel.shared.generated.resources.action_reject
import adminpanel.shared.generated.resources.admin_message_accepted
import adminpanel.shared.generated.resources.admin_message_cancelled
import adminpanel.shared.generated.resources.admin_message_completed
import adminpanel.shared.generated.resources.admin_message_pending
import adminpanel.shared.generated.resources.admin_message_rejected
import adminpanel.shared.generated.resources.admin_message_waiting
import adminpanel.shared.generated.resources.cd_call_customer
import adminpanel.shared.generated.resources.header_customer
import adminpanel.shared.generated.resources.open_in_maps
import adminpanel.shared.generated.resources.pickup_not_scheduled
import adminpanel.shared.generated.resources.pickup_required_before_approving
import adminpanel.shared.generated.resources.raised_on
import adminpanel.shared.generated.resources.section_items_count
import adminpanel.shared.generated.resources.section_pickup_schedule
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.StringResource
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.outlined.Cancel
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.HourglassEmpty
import androidx.compose.material.icons.outlined.LocalShipping
import androidx.compose.material.icons.outlined.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.FilledTonalIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp

/* =========================================================
 *  Request details page (phone)
 *  Same look as the lists: white square blocks on the page colour,
 *  2dp gap between blocks, green section titles.
 *  Order: Status → Items → Customer → Pickup schedule
 *  Has its own top bar (←) and bottom bar (Reject / Approve),
 *  so it's shown INSTEAD of Home (no search bar, no bottom nav).
 * ========================================================= */
@Composable
fun RequestDetails(
    request: Request,
    onBack: () -> Unit,
) {
    BhangarwaleTheme {
        Scaffold(
            containerColor = MaterialTheme.colorScheme.background,
            topBar = { RequestDetailsTopBar(request, onBack) },
            // Reject / Approve stay fixed at the bottom while the page scrolls
            bottomBar = { RequestDetailsActions() }
        ) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .verticalScroll(rememberScrollState())
                    .padding(start = 16.dp, end = 16.dp, bottom = 24.dp)
            ) {
                // ---- Status ----
                StatusRow(request.status, Modifier.whiteBlock())

                // ---- Items ----
                DetailsSectionTitle(stringResource(Res.string.section_items_count, sampleRequestItems.size))
                Blocks {
                    sampleRequestItems.forEach { item ->
                        RequestItemRow(item, MaterialTheme.colorScheme.surface)
                    }
                    EstimatedTotalRow(request, Modifier.whiteBlock())
                }

                // ---- Customer ----
                DetailsSectionTitle(stringResource(Res.string.header_customer))
                Blocks {
                    Row(Modifier.whiteBlock(), verticalAlignment = Alignment.CenterVertically) {
                        Column(Modifier.weight(1f)) {
                            Text(request.customer, style = MaterialTheme.typography.bodyLarge)
                            Text(
                                "+91 98220 41573",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        // Call the customer: yours to add
                        FilledTonalIconButton(onClick = { }) {
                            Icon(Icons.Filled.Call, contentDescription = stringResource(Res.string.cd_call_customer))
                        }
                    }
                    Column(Modifier.whiteBlock()) {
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

                // ---- Pickup schedule ----
                DetailsSectionTitle(stringResource(Res.string.section_pickup_schedule))
                Column(Modifier.whiteBlock()) {
                    Text(stringResource(Res.string.pickup_not_scheduled), style = MaterialTheme.typography.bodyLarge)
                    Text(
                        stringResource(Res.string.pickup_required_before_approving),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Spacer(Modifier.height(12.dp))
                    PickupDateButton()
                }
            }
        }
    }
}

/* ---------------------------------------------------------
 *  Material 3 TopAppBar:  ←  Bhangar1004
 *                             Raised Today, 10:15 am
 * --------------------------------------------------------- */
@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterial3ExpressiveApi::class)
@Composable
private fun RequestDetailsTopBar(request: Request, onBack: () -> Unit) {
    TopAppBar(
        navigationIcon = {
            IconButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(Res.string.action_back))
            }
        },
        // Only what the slots are meant for: title = request ID, subtitle = when it was raised
        title = { Text(request.id) },
        subtitle = { Text(stringResource(Res.string.raised_on, request.raised)) },
        // same colour as the page
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            scrolledContainerColor = MaterialTheme.colorScheme.background,
        )
    )
}

/* ---------------------------------------------------------
 *  Status row
 *  [🕒]  Pending
 *        Set a pickup date to approve
 * --------------------------------------------------------- */
private fun RequestStatus.icon(): ImageVector = when (this) {
    RequestStatus.PENDING -> Icons.Outlined.Schedule
    RequestStatus.ACCEPTED -> Icons.Outlined.LocalShipping
    RequestStatus.WAITING -> Icons.Outlined.HourglassEmpty
    RequestStatus.COMPLETED -> Icons.Outlined.CheckCircle
    RequestStatus.REJECTED, RequestStatus.CANCELLED -> Icons.Outlined.Cancel
}

/** What the admin should know / do next, for each status */
private fun RequestStatus.adminMessage(): StringResource = when (this) {
    RequestStatus.PENDING -> Res.string.admin_message_pending
    RequestStatus.ACCEPTED -> Res.string.admin_message_accepted
    RequestStatus.WAITING -> Res.string.admin_message_waiting
    RequestStatus.COMPLETED -> Res.string.admin_message_completed
    RequestStatus.REJECTED -> Res.string.admin_message_rejected
    RequestStatus.CANCELLED -> Res.string.admin_message_cancelled
}

@Composable
private fun StatusRow(status: RequestStatus, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(status.container),
            contentAlignment = Alignment.Center
        ) {
            Icon(status.icon(), contentDescription = null, tint = status.content)
        }
        Spacer(Modifier.width(16.dp))
        Column {
            Text(
                stringResource(status.label),
                style = MaterialTheme.typography.titleMedium,
                color = status.content,
            )
            Text(
                stringResource(status.adminMessage()),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )
        }
    }
}

/* ---------------------------------------------------------
 *  Small building blocks used by the page
 * --------------------------------------------------------- */

/** White block with square corners, same as the list rows */
@Composable
private fun Modifier.whiteBlock(): Modifier = this
    .fillMaxWidth()
    .background(MaterialTheme.colorScheme.surface)
    .padding(horizontal = 16.dp, vertical = 14.dp)

/** Blocks of one section, with the same 2dp gap as the lists */
@Composable
private fun Blocks(content: @Composable () -> Unit) {
    Column(verticalArrangement = Arrangement.spacedBy(2.dp)) { content() }
}

/** Green section title with space above it */
@Composable
private fun DetailsSectionTitle(text: String) {
    Column(Modifier.padding(top = 22.dp, bottom = 8.dp)) {
        SectionTitle(text)
    }
}

/* ---------------------------------------------------------
 *  [  Reject  ]  [  Approve  ]   fixed at the bottom
 * --------------------------------------------------------- */
@Composable
private fun RequestDetailsActions() {
    Column(Modifier.background(MaterialTheme.colorScheme.surface)) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outline)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            OutlinedButton(
                onClick = { },
                modifier = Modifier.weight(1f),
                colors = ButtonDefaults.outlinedButtonColors(
                    contentColor = MaterialTheme.colorScheme.error
                )
            ) {
                Text(stringResource(Res.string.action_reject))
            }
            // disabled until a pickup date is set
            Button(
                onClick = { },
                enabled = false,
                modifier = Modifier.weight(1f)
            ) {
                Text(stringResource(Res.string.action_approve))
            }
        }
    }
}