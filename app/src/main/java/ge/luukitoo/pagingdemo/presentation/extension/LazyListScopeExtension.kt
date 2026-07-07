package ge.luukitoo.pagingdemo.presentation.extension

import androidx.compose.animation.Crossfade
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.LazyScopeMarker
import androidx.compose.runtime.Composable
import androidx.paging.LoadState
import androidx.paging.compose.LazyPagingItems

@LazyScopeMarker
fun <T : Any> LazyListScope.appendedPagingDecoration(
    lazyPagingItems: LazyPagingItems<T>,
    appendedLoader: @Composable () -> Unit = { },
    loadError: @Composable () -> Unit = { }
) {
    item {
        Crossfade(lazyPagingItems.loadState.append) { loadState ->
            when (loadState) {
                is LoadState.Loading -> appendedLoader.invoke()
                is LoadState.Error -> loadError.invoke()
                is LoadState.NotLoading -> Unit
            }
        }
    }
}
