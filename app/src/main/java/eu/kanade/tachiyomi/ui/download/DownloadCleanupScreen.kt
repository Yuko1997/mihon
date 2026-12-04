package eu.kanade.tachiyomi.ui.download

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import dev.zacsweers.metrox.viewmodel.metroViewModel
import eu.kanade.presentation.download.DownloadCleanupContent
import mihon.core.navigation.LocalNavigator
import mihon.core.navigation.MangaRoute

@Composable
fun DownloadCleanupScreen() {
    val navigator = LocalNavigator.current
    val viewModel = metroViewModel<DownloadCleanupViewModel>()
    val state by viewModel.state.collectAsStateWithLifecycle()
    val canClean by viewModel.canClean.collectAsStateWithLifecycle()

    DownloadCleanupContent(
        state = state,
        canClean = canClean,
        onBack = { navigator.pop() },
        onRefresh = viewModel::refresh,
        onOpenManga = { navigator.push(MangaRoute(it)) },
        onDeleteManga = viewModel::deleteManga,
        onDeleteIncomplete = viewModel::deleteIncompleteDownloads,
        onDeleteNotInLibrary = viewModel::deleteDownloadsNotInLibrary,
        onDeleteDuplicateChapters = viewModel::deleteDuplicateChapterCopies,
        onConsumeOutcome = viewModel::consumeOutcome,
    )
}
