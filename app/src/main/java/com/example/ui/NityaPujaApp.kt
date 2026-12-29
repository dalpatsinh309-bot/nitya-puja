package com.example.ui

import android.app.Activity
import android.view.WindowManager
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Spa
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.Spa
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.data.PujaContentRepository
import com.example.ui.components.AdMobBannerPlaceholder
import com.example.ui.screens.AartiDhyanKoshScreen
import com.example.ui.screens.AartiJalBhramanScreen
import com.example.ui.screens.BalSanskarScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.JapaMalaScreen
import com.example.ui.screens.NaivedyaArpanScreen
import com.example.ui.screens.NavratriSadhanaScreen
import com.example.ui.screens.PanchangTabsScreen
import com.example.ui.screens.PitruMaryadaScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.ProfileScreen
import com.example.ui.screens.PujaHomeScreen
import com.example.ui.screens.PujaReaderScreen
import com.example.ui.screens.DevalayaMaryadaScreen
import com.example.ui.screens.GrahaShantiKathaScreen
import com.example.ui.screens.PanchMahayajnaScreen
import com.example.ui.screens.PitruKarmaGuideScreen
import com.example.ui.screens.RakshaStavanScreen
import com.example.ui.screens.RegionalFestivalsScreen
import com.example.ui.screens.SadhanaTrackerAndRemindersScreen
import com.example.ui.screens.SandhyaPujaScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TravelModeScreen
import com.example.ui.screens.VratUpvaasScreen
import com.example.ui.theme.NityaPujaTheme
import com.example.util.LocalizedStrings
import com.example.util.LocalizedUiStrings
import com.example.viewmodel.PujaViewModel

private object Routes {
    const val PUJA_HOME = "puja_home"
    const val PANCHANG = "panchang"
    const val TRAVEL = "travel"
    const val JAPA_MALA = "japa_mala"
    const val PROFILE = "profile"
    const val PITRU_MARYADA = "pitru_maryada"
    const val PITRU_MARYADA_ROUTE = "pitru_maryada?tab={tab}"
    const val BAL_SANSKAR = "bal_sanskar"
    const val REGIONAL_FESTIVALS = "regional_festivals"
    const val NAVRATRI_SADHANA = "navratri_sadhana"
    const val SADHANA_TRACKER = "sadhana_tracker"
    const val SADHANA_TRACKER_ROUTE = "sadhana_tracker?tab={tab}"
    const val SANDHYA_PUJA = "sandhya_puja"
    const val SANDHYA_PUJA_ROUTE = "sandhya_puja?section={section}"
    const val VRAT_UPVAAS = "vrat_upvaas"
    const val NAIVEDYA = "naivedya"
    const val AARTI_JAL_BHRAMAN = "aarti_jal_bhraman"
    const val AARTI_DHYAN_KOSH = "aarti_dhyan_kosh"
    const val RAKSHA_STAVAN = "raksha_stavan"
    const val DEVALAYA_MARYADA = "devalaya_maryada"
    const val GRAHA_SHANTI_KATHA = "graha_shanti_katha"
    const val PANCH_MAHAYAJNA = "panch_mahayajna"
    const val PITRU_KARMA_GUIDE = "pitru_karma_guide"
    const val SETTINGS = "settings"
    const val PRIVACY_POLICY = "privacy_policy"
    const val PUJA_READER = "puja_reader"
    const val ARG_STEP_ID = "stepId"
    const val PUJA_READER_ROUTE = "$PUJA_READER/{$ARG_STEP_ID}"
}

private data class TopTab(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private fun buildTopTabs(ui: LocalizedStrings): List<TopTab> = listOf(
    TopTab(
        route = Routes.PUJA_HOME,
        label = ui.tabPuja,
        selectedIcon = Icons.Filled.Spa,
        unselectedIcon = Icons.Outlined.Spa,
        testTag = "tab_puja"
    ),
    TopTab(
        route = Routes.PANCHANG,
        label = ui.tabPanchang,
        selectedIcon = Icons.Filled.CalendarMonth,
        unselectedIcon = Icons.Outlined.CalendarMonth,
        testTag = "tab_panchang"
    ),
    TopTab(
        route = Routes.TRAVEL,
        label = ui.tabTravel,
        selectedIcon = Icons.Filled.DirectionsCar,
        unselectedIcon = Icons.Outlined.DirectionsCar,
        testTag = "tab_travel"
    ),
    TopTab(
        route = Routes.JAPA_MALA,
        label = ui.tabJapa,
        selectedIcon = Icons.Filled.SelfImprovement,
        unselectedIcon = Icons.Outlined.SelfImprovement,
        testTag = "tab_japa"
    ),
    TopTab(
        route = Routes.PROFILE,
        label = ui.tabProfile,
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person,
        testTag = "tab_profile"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NityaPujaApp(viewModel: PujaViewModel = viewModel()) {
    val preferences by viewModel.preferences.collectAsStateWithLifecycle()
    val hasLoadedPreferences by viewModel.hasLoadedPreferences.collectAsStateWithLifecycle()
    val userProfile by viewModel.userProfile.collectAsStateWithLifecycle()
    val allPujaSteps by viewModel.allPujaSteps.collectAsStateWithLifecycle()
    val selectedChapter by viewModel.selectedChapter.collectAsStateWithLifecycle()
    val isSpeaking by viewModel.isSpeaking.collectAsStateWithLifecycle()
    val activeSpeechKey by viewModel.activeSpeechKey.collectAsStateWithLifecycle()
    val mediaVolumePercent by viewModel.mediaVolumePercent.collectAsStateWithLifecycle()
    val journeyBlessed by viewModel.journeyBlessedMessageVisible.collectAsStateWithLifecycle()
    var previewSampradaya by remember { mutableStateOf<com.example.model.Sampradaya?>(null) }

    val context = LocalContext.current
    DisposableEffect(preferences.keepScreenOn) {
        val window = (context as? Activity)?.window
        if (preferences.keepScreenOn) {
            window?.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        } else {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
        onDispose {
            window?.clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        }
    }

    NityaPujaTheme(
        themeMode = preferences.themeMode,
        sampradaya = previewSampradaya ?: userProfile.sampradaya
    ) {
        if (hasLoadedPreferences && !preferences.onboardingCompleted) {
            OnboardingScreen(
                initialProfile = userProfile,
                onPreviewSampradaya = { previewSampradaya = it },
                onComplete = { completedProfile ->
                    previewSampradaya = null
                    viewModel.completeOnboarding(completedProfile)
                },
                onSkip = {
                    previewSampradaya = null
                    viewModel.skipOnboarding()
                }
            )
            return@NityaPujaTheme
        }

        val ui = remember(userProfile.appLanguage) {
            LocalizedUiStrings.forLanguage(userProfile.appLanguage)
        }
        val topTabs = remember(ui) { buildTopTabs(ui) }
        val navController = rememberNavController()
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentDestination = navBackStackEntry?.destination
        val currentRoute = currentDestination?.route
        val currentEntryId = navBackStackEntry?.id
        var lastEntryId by remember { mutableStateOf<String?>(null) }
        LaunchedEffect(currentEntryId) {
            if (lastEntryId != null && lastEntryId != currentEntryId) {
                viewModel.stopSpeaking()
            }
            lastEntryId = currentEntryId
        }
        val isReaderRoute = currentRoute?.startsWith(Routes.PUJA_READER) == true
        val isSecondaryRoute = currentRoute == Routes.BAL_SANSKAR ||
            currentRoute == Routes.REGIONAL_FESTIVALS ||
            currentRoute == Routes.NAVRATRI_SADHANA ||
            currentRoute == Routes.SETTINGS ||
            currentRoute == Routes.PRIVACY_POLICY ||
            (currentRoute?.startsWith(Routes.SADHANA_TRACKER) == true) ||
            (currentRoute?.startsWith(Routes.SANDHYA_PUJA) == true) ||
            currentRoute == Routes.VRAT_UPVAAS ||
            currentRoute == Routes.NAIVEDYA ||
            currentRoute == Routes.AARTI_JAL_BHRAMAN ||
            currentRoute == Routes.AARTI_DHYAN_KOSH ||
            currentRoute == Routes.RAKSHA_STAVAN ||
            currentRoute == Routes.DEVALAYA_MARYADA ||
            currentRoute == Routes.GRAHA_SHANTI_KATHA ||
            currentRoute == Routes.PANCH_MAHAYAJNA ||
            currentRoute == Routes.PITRU_KARMA_GUIDE ||
            (currentRoute?.startsWith(Routes.PITRU_MARYADA) == true)

        fun navigateToTab(route: String) {
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(
            modifier = Modifier.fillMaxSize()
        ) {
            val useNavRail = maxWidth >= 600.dp

            Row(modifier = Modifier.fillMaxSize()) {
                if (useNavRail && !isReaderRoute) {
                    NavigationRail(
                        containerColor = MaterialTheme.colorScheme.surface
                    ) {
                        topTabs.forEach { tab ->
                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateToTab(tab.route) },
                                icon = {
                                    Icon(
                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                        contentDescription = tab.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                },
                                modifier = Modifier.testTag(tab.testTag)
                            )
                        }
                    }
                }

                Scaffold(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight(),
                    contentWindowInsets = if (isReaderRoute) WindowInsets(0, 0, 0, 0) else WindowInsets.safeDrawing,
                    containerColor = MaterialTheme.colorScheme.background,
                    topBar = {
                        if (!isReaderRoute) {
                            TopAppBar(
                                colors = TopAppBarDefaults.topAppBarColors(
                                    containerColor = MaterialTheme.colorScheme.surface
                                ),
                                navigationIcon = {
                                    if (isSecondaryRoute) {
                                        IconButton(
                                            onClick = { navController.popBackStack() },
                                            modifier = Modifier
                                                .size(48.dp)
                                                .testTag("topbar_back_button")
                                        ) {
                                            Icon(
                                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                                contentDescription = stringResource(R.string.cd_back)
                                            )
                                        }
                                    }
                                },
                                title = {
                                    androidx.compose.foundation.layout.Column {
                                        Text(
                                            text = "卐 ॥ ॐ गणपतये नमः ॥  ॥ ॐ श्री सरस्वत्यै नमः ॥ 卐",
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.primary,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                        Text(
                                            text = ui.appTitle,
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }
                                },
                                actions = {
                                    IconButton(
                                        onClick = {
                                            navController.navigate(Routes.SETTINGS) {
                                                launchSingleTop = true
                                            }
                                        },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("topbar_settings_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Filled.Settings,
                                            contentDescription = stringResource(R.string.settings_title),
                                            tint = MaterialTheme.colorScheme.onSurface
                                        )
                                    }
                                }
                            )
                        }
                    },
                    bottomBar = {
                        if (!isReaderRoute) {
                            androidx.compose.foundation.layout.Column {
                                AdMobBannerPlaceholder()
                                if (!useNavRail) {
                                    NavigationBar(
                                        containerColor = MaterialTheme.colorScheme.surface
                                    ) {
                                        topTabs.forEach { tab ->
                                            val selected = currentDestination?.hierarchy?.any { it.route == tab.route } == true
                                            NavigationBarItem(
                                                selected = selected,
                                                onClick = { navigateToTab(tab.route) },
                                                icon = {
                                                    Icon(
                                                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                                        contentDescription = tab.label
                                                    )
                                                },
                                                label = {
                                                    Text(
                                                        text = tab.label,
                                                        maxLines = 1,
                                                        overflow = TextOverflow.Ellipsis,
                                                        softWrap = false
                                                    )
                                                },
                                                modifier = Modifier.testTag(tab.testTag)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Routes.PUJA_HOME,
                        enterTransition = { fadeIn(animationSpec = tween(durationMillis = 150)) },
                        exitTransition = { fadeOut(animationSpec = tween(durationMillis = 120)) },
                        popEnterTransition = { fadeIn(animationSpec = tween(durationMillis = 150)) },
                        popExitTransition = { fadeOut(animationSpec = tween(durationMillis = 120)) },
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding)
                            .consumeWindowInsets(innerPadding)
                    ) {
                        composable(Routes.PUJA_HOME) {
                            PujaHomeScreen(
                                profile = userProfile,
                                steps = allPujaSteps,
                                parishishtaSteps = viewModel.parishishtaSteps,
                                completedStepIds = preferences.completedStepIdsToday,
                                selectedChapter = selectedChapter,
                                familyRole = preferences.familyMemberRole,
                                isManasPujaMode = preferences.isManasPujaMode,
                                pujaMode = preferences.pujaMode,
                                onSetPujaMode = viewModel::setPujaMode,
                                onSelectLanguage = viewModel::setAppLanguage,
                                onSetManasPujaMode = viewModel::setManasPujaMode,
                                onSelectFamilyRole = viewModel::setFamilyMemberRole,
                                onSelectChapter = viewModel::selectChapter,
                                onOpenStep = { stepId ->
                                    navController.navigate("${Routes.PUJA_READER}/$stepId")
                                },
                                onToggleComplete = viewModel::toggleStepCompleted,
                                onResetToday = viewModel::resetTodayProgress,
                                onOpenVahanQuick = { navigateToTab(Routes.TRAVEL) },
                                onOpenBalSanskar = {
                                    navController.navigate(Routes.BAL_SANSKAR) { launchSingleTop = true }
                                },
                                onOpenPitruMaryada = {
                                    navController.navigate("${Routes.PITRU_MARYADA}?tab=0") { launchSingleTop = true }
                                },
                                onOpenShuddhiGuide = {
                                    navController.navigate("${Routes.PITRU_MARYADA}?tab=1") { launchSingleTop = true }
                                },
                                onOpenRegionalFestivals = {
                                    navController.navigate(Routes.REGIONAL_FESTIVALS) { launchSingleTop = true }
                                },
                                onOpenNavratriSadhana = {
                                    navController.navigate(Routes.NAVRATRI_SADHANA) { launchSingleTop = true }
                                },
                                onOpenSadhanaTracker = { tab ->
                                    navController.navigate("${Routes.SADHANA_TRACKER}?tab=$tab") { launchSingleTop = true }
                                },
                                onOpenSandhyaPuja = { section ->
                                    navController.navigate("${Routes.SANDHYA_PUJA}?section=$section") { launchSingleTop = true }
                                },
                                onOpenVratUpvaas = {
                                    navController.navigate(Routes.VRAT_UPVAAS) { launchSingleTop = true }
                                },
                                onOpenNaivedya = {
                                    navController.navigate(Routes.NAIVEDYA) { launchSingleTop = true }
                                },
                                onOpenAartiDhyanKosh = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.AARTI_DHYAN_KOSH) { launchSingleTop = true }
                                },
                                onOpenRakshaStavan = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.RAKSHA_STAVAN) { launchSingleTop = true }
                                },
                                onOpenDevalayaMaryada = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.DEVALAYA_MARYADA) { launchSingleTop = true }
                                },
                                onOpenGrahaShantiKatha = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.GRAHA_SHANTI_KATHA) { launchSingleTop = true }
                                },
                                onOpenPanchMahayajna = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.PANCH_MAHAYAJNA) { launchSingleTop = true }
                                },
                                onOpenPitruKarmaGuide = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.PITRU_KARMA_GUIDE) { launchSingleTop = true }
                                },
                                onOpenProfile = { navigateToTab(Routes.PROFILE) },
                                keepScreenOn = preferences.keepScreenOn,
                                onSetKeepScreenOn = viewModel::setKeepScreenOn,
                                panchangOverrides = preferences.panchangOverrides,
                                completedPujaDates = preferences.completedPujaDates,
                                hindiTithiReminders = preferences.hindiTithiReminders,
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh
                            )
                        }

                        composable(Routes.PANCHANG) {
                            PanchangTabsScreen(
                                profile = userProfile,
                                panchangOverrides = preferences.panchangOverrides,
                                onUpdateOverride = viewModel::updatePanchangOverride,
                                onClearOverrides = viewModel::clearPanchangOverrides,
                                isSpeakingSankalp = isSpeaking && activeSpeechKey == "panchang_sankalp",
                                onToggleSpeakSankalp = { text ->
                                    viewModel.toggleSpeak(key = "panchang_sankalp", text = text)
                                },
                                activeFestivalId = preferences.activeFestivalId,
                                activeNavratriDeviId = preferences.activeNavratriDeviId,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                showTransliteration = preferences.showTransliteration,
                                onToggleSpeakFestival = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onToggleFestivalInSankalp = viewModel::toggleFestivalInSankalp,
                                onClearFestivalInSankalp = viewModel::clearFestivalInSankalp
                            )
                        }

                        composable(Routes.TRAVEL) {
                            TravelModeScreen(
                                vahanSteps = viewModel.vahanSteps,
                                userProfile = userProfile,
                                sampradaya = userProfile.sampradaya,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                journeyBlessedVisible = journeyBlessed,
                                onToggleSpeakText = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onBlessJourney = viewModel::blessJourney,
                                onDismissBlessed = viewModel::dismissJourneyBlessed,
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh,
                                showTransliteration = preferences.showTransliteration,
                                onToggleSpeakMeaning = viewModel::toggleSpeakMeaning
                            )
                        }

                        composable(Routes.JAPA_MALA) {
                            JapaMalaScreen(
                                japaCount = preferences.japaCount,
                                completedMalasToday = preferences.completedMalasToday,
                                fontScale = preferences.fontScale,
                                hapticsEnabled = preferences.hapticsEnabled,
                                onIncrementBead = viewModel::incrementJapaBead,
                                onUndoBead = viewModel::undoJapaBead,
                                onResetMala = viewModel::resetJapaMala,
                                onRingBell = { viewModel.ringBell(soft = false) }
                            )
                        }

                        composable(Routes.PROFILE) {
                            ProfileScreen(
                                profile = userProfile,
                                onSaveProfile = viewModel::saveProfile,
                                onSelectLanguage = viewModel::setAppLanguage,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onOpenPrivacyPolicy = {
                                    navController.navigate(Routes.PRIVACY_POLICY) { launchSingleTop = true }
                                }
                            )
                        }

                        composable(
                            route = Routes.PITRU_MARYADA_ROUTE,
                            arguments = listOf(navArgument("tab") { type = NavType.IntType; defaultValue = 0 })
                        ) { backStackEntry ->
                            val initialTab = backStackEntry.arguments?.getInt("tab") ?: 0
                            PitruMaryadaScreen(
                                isManasPujaMode = preferences.isManasPujaMode,
                                onSetManasPujaMode = viewModel::setManasPujaMode,
                                initialTab = initialTab
                            )
                        }

                        composable(Routes.BAL_SANSKAR) {
                            BalSanskarScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                completedBalSteps = preferences.balCompletedStepsToday,
                                selectedQuizAnswers = preferences.balQuizAnswers,
                                onToggleBalStep = viewModel::toggleBalStepCompleted,
                                onSelectQuizAnswer = viewModel::setBalQuizAnswer,
                                onClearQuizAnswers = viewModel::clearBalQuizAnswers,
                                onToggleSpeak = viewModel::toggleSpeak
                            )
                        }

                        composable(Routes.REGIONAL_FESTIVALS) {
                            RegionalFestivalsScreen(
                                profile = userProfile,
                                activeFestivalId = preferences.activeFestivalId,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                showTransliteration = preferences.showTransliteration,
                                onToggleSpeakFestival = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onToggleFestivalInSankalp = viewModel::toggleFestivalInSankalp,
                                onClearFestivalInSankalp = viewModel::clearFestivalInSankalp
                            )
                        }

                        composable(Routes.NAVRATRI_SADHANA) {
                            NavratriSadhanaScreen(
                                profile = userProfile,
                                activeNavratriDeviId = preferences.activeNavratriDeviId,
                                japaCount = preferences.japaCount,
                                completedMalasToday = preferences.completedMalasToday,
                                hapticsEnabled = preferences.hapticsEnabled,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                showTransliteration = preferences.showTransliteration,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onToggleDeviInSankalp = viewModel::toggleNavratriDeviInSankalp,
                                onClearDeviInSankalp = viewModel::clearNavratriDeviInSankalp,
                                onIncrementJapa = viewModel::incrementJapaBead,
                                onResetJapa = viewModel::resetJapaMala
                            )
                        }

                        composable(
                            route = Routes.SADHANA_TRACKER_ROUTE,
                            arguments = listOf(navArgument("tab") { type = NavType.IntType; defaultValue = 0 })
                        ) { backStackEntry ->
                            val initialTab = backStackEntry.arguments?.getInt("tab") ?: 0
                            SadhanaTrackerAndRemindersScreen(
                                profile = userProfile,
                                panchangOverrides = preferences.panchangOverrides,
                                completedPujaDates = preferences.completedPujaDates,
                                hindiTithiReminders = preferences.hindiTithiReminders,
                                onTogglePujaDate = viewModel::togglePujaDateCompleted,
                                onAddReminder = viewModel::addHindiTithiReminder,
                                onRemoveReminder = viewModel::removeHindiTithiReminder,
                                initialTab = initialTab
                            )
                        }

                        composable(
                            route = Routes.SANDHYA_PUJA_ROUTE,
                            arguments = listOf(navArgument("section") { type = NavType.IntType; defaultValue = 0 })
                        ) { backStackEntry ->
                            val initialSection = backStackEntry.arguments?.getInt("section") ?: 0
                            SandhyaPujaScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh,
                                onMarkTodayPujaDone = {
                                    val todayKey = java.text.SimpleDateFormat("yyyy-MM-dd", java.util.Locale.US).apply {
                                        timeZone = java.util.TimeZone.getTimeZone("Asia/Kolkata")
                                    }.format(java.util.Date())
                                    if (todayKey !in preferences.completedPujaDates) {
                                        viewModel.togglePujaDateCompleted(todayKey)
                                    }
                                },
                                initialSection = initialSection
                            )
                        }

                        composable(Routes.VRAT_UPVAAS) {
                            VratUpvaasScreen(
                                profile = userProfile,
                                panchangOverrides = preferences.panchangOverrides,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh,
                                onOpenMandatorySamapan = {
                                    viewModel.stopSpeaking()
                                    navController.navigate("${Routes.SANDHYA_PUJA}?section=1") { launchSingleTop = true }
                                }
                            )
                        }

                        composable(Routes.NAIVEDYA) {
                            NaivedyaArpanScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onOpenAartiJalBhraman = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.AARTI_JAL_BHRAMAN) { launchSingleTop = true }
                                }
                            )
                        }

                        composable(Routes.AARTI_JAL_BHRAMAN) {
                            AartiJalBhramanScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh,
                                onOpenMandatorySamapan = {
                                    viewModel.stopSpeaking()
                                    navController.navigate("${Routes.SANDHYA_PUJA}?section=1") { launchSingleTop = true }
                                }
                            )
                        }

                        composable(Routes.AARTI_DHYAN_KOSH) {
                            AartiDhyanKoshScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh
                            )
                        }

                        composable(Routes.RAKSHA_STAVAN) {
                            RakshaStavanScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                }
                            )
                        }

                        composable(Routes.DEVALAYA_MARYADA) {
                            DevalayaMaryadaScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                }
                            )
                        }

                        composable(Routes.GRAHA_SHANTI_KATHA) {
                            GrahaShantiKathaScreen(
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                }
                            )
                        }

                        composable(Routes.PANCH_MAHAYAJNA) {
                            PanchMahayajnaScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onOpenPitruKarmaGuide = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.PITRU_KARMA_GUIDE) { launchSingleTop = true }
                                }
                            )
                        }

                        composable(Routes.PITRU_KARMA_GUIDE) {
                            PitruKarmaGuideScreen(
                                profile = userProfile,
                                fontScale = preferences.fontScale,
                                isSpeaking = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeak = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                },
                                onOpenSandhyaDeepdaan = {
                                    viewModel.stopSpeaking()
                                    navController.navigate("${Routes.SANDHYA_PUJA}?section=0") { launchSingleTop = true }
                                },
                                onOpenGrahaShantiKatha = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.GRAHA_SHANTI_KATHA) { launchSingleTop = true }
                                }
                            )
                        }

                        composable(Routes.SETTINGS) {
                            SettingsScreen(
                                preferences = preferences,
                                appLanguage = userProfile.appLanguage,
                                isTestingVoice = isSpeaking && activeSpeechKey == "settings_test",
                                mediaVolumePercent = mediaVolumePercent,
                                onSetAppLanguage = viewModel::setAppLanguage,
                                onSetFontScale = viewModel::setFontScale,
                                onSetThemeMode = viewModel::setThemeMode,
                                onSetSpeechRate = viewModel::setSpeechRate,
                                onSetClearLoudVoiceEnabled = viewModel::setClearLoudVoiceEnabled,
                                onTestVoice = {
                                    viewModel.toggleSpeak(
                                        key = "settings_test",
                                        text = "सर्वमङ्गलमाङ्गल्ये शिवे सर्वार्थसाधिके। शरण्ये त्र्यम्बके गौरि नारायणि नमोऽस्तु ते।"
                                    )
                                },
                                onSetHapticsEnabled = viewModel::setHapticsEnabled,
                                onSetChimeEnabled = viewModel::setChimeEnabled,
                                onSetKeepScreenOn = viewModel::setKeepScreenOn,
                                onSetManasPujaMode = viewModel::setManasPujaMode,
                                onTestChime = { viewModel.ringBell(soft = false) },
                                onTestShankh = viewModel::blowShankh,
                                onMaximizeMediaVolume = viewModel::maximizeMediaVolume,
                                onRefreshMediaVolume = viewModel::refreshMediaVolume,
                                onOpenPrivacyPolicy = {
                                    navController.navigate(Routes.PRIVACY_POLICY) { launchSingleTop = true }
                                },
                                sampradaya = userProfile.sampradaya,
                                onExportBackupJson = viewModel::exportBackupJson,
                                onImportBackupJson = viewModel::importBackupJson,
                                onReopenOnboarding = {
                                    viewModel.reopenOnboarding()
                                }
                            )
                        }

                        composable(Routes.PRIVACY_POLICY) {
                            PrivacyPolicyScreen(
                                onClearAllLocalData = viewModel::clearAllLocalData
                            )
                        }

                        composable(
                            route = Routes.PUJA_READER_ROUTE,
                            arguments = listOf(navArgument(Routes.ARG_STEP_ID) { type = NavType.StringType })
                        ) { backStackEntry ->
                            val stepId = backStackEntry.arguments?.getString(Routes.ARG_STEP_ID)
                                ?: allPujaSteps.first().id
                            val allSteps = allPujaSteps + viewModel.parishishtaSteps
                            val stepIndex = allSteps.indexOfFirst { it.id == stepId }.coerceAtLeast(0)
                            val step = allSteps[stepIndex]

                            PujaReaderScreen(
                                step = step,
                                stepIndex = stepIndex,
                                totalSteps = allSteps.size,
                                fontScale = preferences.fontScale,
                                speechRate = preferences.speechRate,
                                clearLoudVoiceEnabled = preferences.clearLoudVoiceEnabled,
                                japaCount = preferences.japaCount,
                                completedMalasToday = preferences.completedMalasToday,
                                hapticsEnabled = preferences.hapticsEnabled,
                                isSpeakingThisStep = isSpeaking && activeSpeechKey == step.id,
                                isManasPujaMode = preferences.isManasPujaMode,
                                userProfile = userProfile,
                                panchangOverrides = preferences.panchangOverrides,
                                onUpdateOverride = viewModel::updatePanchangOverride,
                                onClearOverrides = viewModel::clearPanchangOverrides,
                                onBack = {
                                    viewModel.stopSpeaking()
                                    navController.popBackStack()
                                },
                                onPrevStep = {
                                    if (stepIndex > 0) {
                                        viewModel.stopSpeaking()
                                        val prevId = allSteps[stepIndex - 1].id
                                        navController.navigate("${Routes.PUJA_READER}/$prevId") {
                                            popUpTo(Routes.PUJA_HOME)
                                        }
                                    }
                                },
                                onCompleteAndNext = {
                                    viewModel.stopSpeaking()
                                    viewModel.markStepCompleted(step.id)
                                    if (stepIndex < allSteps.lastIndex) {
                                        val nextId = allSteps[stepIndex + 1].id
                                        navController.navigate("${Routes.PUJA_READER}/$nextId") {
                                            popUpTo(Routes.PUJA_HOME)
                                        }
                                    } else {
                                        navController.popBackStack()
                                    }
                                },
                                onToggleSpeak = {
                                    viewModel.toggleSpeak(step.id, step.speechText)
                                },
                                onSetSpeechRate = viewModel::setSpeechRate,
                                onSetClearLoudVoiceEnabled = viewModel::setClearLoudVoiceEnabled,
                                onRingBell = { viewModel.ringBell(soft = false) },
                                onBlowShankh = viewModel::blowShankh,
                                onAdjustFontScale = viewModel::setFontScale,
                                onIncrementJapa = viewModel::incrementJapaBead,
                                onResetJapa = viewModel::resetJapaMala,
                                showTransliteration = preferences.showTransliteration,
                                onSetShowTransliteration = viewModel::setShowTransliteration,
                                onToggleSpeakMeaning = viewModel::toggleSpeakMeaning,
                                isSpeakingSankalp = isSpeaking && activeSpeechKey == "sankalp_${step.id}",
                                onToggleSpeakSankalp = { text ->
                                    viewModel.toggleSpeak(key = "sankalp_${step.id}", text = text)
                                },
                                activeFestivalId = preferences.activeFestivalId,
                                activeNavratriDeviId = preferences.activeNavratriDeviId,
                                onOpenSandhyaPuja = { section ->
                                    viewModel.stopSpeaking()
                                    navController.navigate("${Routes.SANDHYA_PUJA}?section=$section") { launchSingleTop = true }
                                },
                                onOpenAartiDhyanKosh = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.AARTI_DHYAN_KOSH) { launchSingleTop = true }
                                },
                                onOpenPanchMahayajna = {
                                    viewModel.stopSpeaking()
                                    navController.navigate(Routes.PANCH_MAHAYAJNA) { launchSingleTop = true }
                                },
                                isSpeakingAny = isSpeaking,
                                activeSpeechKey = activeSpeechKey,
                                onToggleSpeakDynamicText = { key, text ->
                                    viewModel.toggleSpeak(key = key, text = text)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
