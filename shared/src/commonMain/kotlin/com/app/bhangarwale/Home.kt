package com.app.bhangarwale

import adminpanel.shared.generated.resources.action_logout
import adminpanel.shared.generated.resources.cd_profile
import adminpanel.shared.generated.resources.nav_categories
import adminpanel.shared.generated.resources.nav_requests
import adminpanel.shared.generated.resources.nav_scrap_rates
import adminpanel.shared.generated.resources.search_scrap_items
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.StringResource
import adminpanel.shared.generated.resources.Res
import adminpanel.shared.generated.resources.ic_bhangarwale
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.plus
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CurrencyRupee
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.Recycling
import androidx.compose.material.icons.filled.Sell
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material3.DockedSearchBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.PermanentDrawerSheet
import androidx.compose.material3.PermanentNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SearchBarDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteScaffold
import androidx.compose.material3.adaptive.navigationsuite.NavigationSuiteType
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight.Companion.W800
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.constraintlayout.compose.ChainStyle
import androidx.constraintlayout.compose.ConstraintLayout
import androidx.constraintlayout.compose.Dimension
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.window.core.layout.WindowSizeClass
import org.jetbrains.compose.resources.painterResource

/* ---------------------------------------------------------
 * Navigation items: written ONCE, used by the drawer (laptop)
 * and by NavigationSuiteScaffold (phone / tablet).
 * --------------------------------------------------------- */
private data class NavItem(val route: String, val label: StringResource, val icon: ImageVector)

private val navItems = listOf(
    NavItem("requests", Res.string.nav_requests, Icons.Filled.Recycling),
    NavItem("scrapRates", Res.string.nav_scrap_rates, Icons.Filled.CurrencyRupee),
    NavItem("categories", Res.string.nav_categories, Icons.Filled.Sell),
)

@Composable
@Preview
fun Home(
    onOpenRequestPage: (Request) -> Unit = {},
    // "en", "hi" or "mr" from the language menu in the top bar
    onLanguageChange: (String) -> Unit = {},
) {
    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val isExpanded = windowSizeClass.isWidthAtLeastBreakpoint(
        WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND
    )

    // Common for every layout: created once, outside the if/else,
    // so resizing the window keeps the admin on the same page.
    val navController = rememberNavController()
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val onNavigate: (String) -> Unit = { route -> navController.navigate(route) }

    BhangarwaleTheme {
        if (isExpanded) {
            // Laptop: your sidebar (logo, items, Logout)
            PermanentNavigationDrawer(
                drawerContent = {
                    DrawerContent(currentRoute = currentRoute, onNavigate = onNavigate)
                }
            ) {
                HomeContent(navController, onLanguageChange = onLanguageChange)
            }
        } else {
            // Phone: bottom bar, Tablet: rail (chosen automatically)
            NavigationSuiteScaffold(
                layoutType = NavigationSuiteType.NavigationBar,
                navigationSuiteItems = {
                    navItems.forEach { navItem ->
                        item(
                            icon = { Icon(navItem.icon, contentDescription = null) },
                            label = { Text(stringResource(navItem.label)) },
                            selected = currentRoute == navItem.route,
                            onClick = { onNavigate(navItem.route) }
                        )
                    }
                }
            ) {
                HomeContent(navController, onOpenRequestPage, onLanguageChange)
            }
        }
    }
}

/* ---------------------------------------------------------
 * Laptop sidebar
 * --------------------------------------------------------- */
@Composable
private fun DrawerContent(currentRoute: String?, onNavigate: (String) -> Unit) {
    PermanentDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.width(280.dp)
    ) {
        BrandHeader()
        Spacer(Modifier.height(28.dp))
        navItems.forEach { navItem ->
            NavigationDrawerItem(
                modifier = Modifier.padding(start = 20.dp, end = 20.dp),
                icon = {
                    Icon(navItem.icon, contentDescription = null, modifier = Modifier.size(20.dp))
                },
                label = { Text(stringResource(navItem.label), fontSize = 12.sp) },
                selected = currentRoute == navItem.route,
                onClick = { onNavigate(navItem.route) },
            )
        }
        Spacer(Modifier.weight(1f))
        NavigationDrawerItem(
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 20.dp),
            icon = {
                Icon(Icons.Filled.Logout, contentDescription = null, modifier = Modifier.size(20.dp))
            },
            label = { Text(stringResource(Res.string.action_logout), fontSize = 12.sp) },
            selected = false,
            onClick = {},
        )
    }
}

/* ---------------------------------------------------------
 * Logo + "The BHANGARWALE" (top of the sidebar)
 * --------------------------------------------------------- */
@Composable
private fun BrandHeader() {
    ConstraintLayout(
        modifier = Modifier.fillMaxWidth().padding(20.dp)
    ) {
        val (imageBhangarwaleLogo, textThe, textBhangarwale) = createRefs()
        // "The" + "BHANGARWALE" packed together, centred next to the logo
        createVerticalChain(textThe, textBhangarwale, chainStyle = ChainStyle.Packed)
        Image(
            painter = painterResource(Res.drawable.ic_bhangarwale),
            contentDescription = "The Bhangarwale",
            modifier = Modifier.size(60.dp).constrainAs(imageBhangarwaleLogo) {
                top.linkTo(parent.top)
                start.linkTo(parent.start)
            }
        )
        Text(
            "The",
            modifier = Modifier.constrainAs(textThe) {
                top.linkTo(imageBhangarwaleLogo.top)
                start.linkTo(imageBhangarwaleLogo.end, margin = 8.dp)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
            },
            fontSize = 16.sp,
            fontWeight = W800,
            color = MaterialTheme.colorScheme.primary,
            lineHeight = 17.sp
        )
        Text(
            "BHANGARWALE",
            modifier = Modifier.constrainAs(textBhangarwale) {
                bottom.linkTo(imageBhangarwaleLogo.bottom)
                start.linkTo(textThe.start)
                end.linkTo(parent.end)
                width = Dimension.fillToConstraints
            },
            fontSize = 21.sp,
            fontWeight = W800,
            color = MaterialTheme.colorScheme.primary,
            lineHeight = 22.sp
        )
    }
}

/* ---------------------------------------------------------
 * Common content: top bar + all screens (NavHost).
 * Same for laptop, tablet and phone.
 * --------------------------------------------------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun HomeContent(
    navController: NavHostController,
    onOpenRequestPage: (Request) -> Unit = {},
    onLanguageChange: (String) -> Unit = {},
) {
    // Phone: no outer padding, 16dp screen margin (Material 3).
    // Tablet / laptop: same spacing as before.
    val isCompact = !currentWindowAdaptiveInfoV2().windowSizeClass
        .isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_MEDIUM_LOWER_BOUND)

    Scaffold(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(if (isCompact) 0.dp else 20.dp),
        topBar = {
            if (isCompact) {
                // Phone: search fills the width, 16dp from the edges, space above
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(start = 16.dp, end = 8.dp, top = 20.dp, bottom = 8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    AdminSearchBar(Modifier.weight(1f))
                    Spacer(Modifier.width(8.dp))
                    LanguageMenuButton(onLanguageChange)
                    ProfileButton()
                }
            } else {
                // Tablet / laptop: unchanged
                TopAppBar(
                    title = { AdminSearchBar(Modifier.width(440.dp)) },
                    actions = {
                        LanguageMenuButton(onLanguageChange)
                        ProfileButton()
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = MaterialTheme.colorScheme.background
                    )
                )
            }
        },
        content = { innerPadding ->
            NavHost(
                navController, startDestination = "dashBoard", modifier = Modifier
                    .padding(
                        innerPadding.plus(
                            if (isCompact) PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp)
                            // bottom 24dp: space below the table
                            else PaddingValues(start = 20.dp, end = 18.dp, top = 40.dp, bottom = 24.dp)
                        )
                    )
                    .fillMaxSize()
            ) {
                composable("scrapRates") { ScrapRates() }
                composable("dashBoard") { DashBoard() }
                composable("categories") { Categories() }
                composable("requests") { Requests(onOpenRequestPage = onOpenRequestPage) }
            }
        }
    )
}

/* ---------------------------------------------------------
 * Search bar and profile button: written once,
 * used by the phone top bar and the laptop top bar.
 * --------------------------------------------------------- */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun AdminSearchBar(modifier: Modifier = Modifier) {
    DockedSearchBar(
        modifier = modifier.height(56.dp),
        // Same colour as the list blocks
        colors = SearchBarDefaults.colors(
            containerColor = MaterialTheme.colorScheme.surfaceContainerLow
        ),
        inputField = {
            SearchBarDefaults.InputField(
                query = "",
                onQueryChange = {},
                onSearch = {},
                expanded = false,
                onExpandedChange = {},
                placeholder = { Text(stringResource(Res.string.search_scrap_items)) },
                leadingIcon = {
                    Icon(Icons.Outlined.Search, contentDescription = null)
                }
            )
        },
        expanded = false,
        onExpandedChange = {},
    ) {}
}

@Composable
private fun ProfileButton() {
    IconButton(onClick = {}) {
        Icon(
            Icons.Rounded.AccountCircle,
            contentDescription = stringResource(Res.string.cd_profile),
            modifier = Modifier.size(40.dp)
        )
    }
}