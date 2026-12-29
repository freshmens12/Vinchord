package com.spotineil.feature.discover.free

import com.spotineil.core.designsystem.theme.liquidPanel

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.spotineil.core.designsystem.component.CoverImage
import com.spotineil.core.model.YouTubeVideo
import com.spotineil.feature.discover.R

@Composable
internal fun VinchordHeader(
    title: String,
    settings: () -> Unit,
    modifier: Modifier = Modifier,
    initial: String? = null,
    picture: String? = null,
    notifications: (@Composable () -> Unit)? = null,
) {
    Row(
        modifier.fillMaxWidth().padding(start = 18.dp, end = 14.dp, top = 12.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Image(painterResource(com.spotineil.core.designsystem.R.drawable.ic_vinchord), null, Modifier.size(36.dp))
        Text(
            title, Modifier.weight(1f).padding(horizontal = 10.dp),
            style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold,
            maxLines = 2, overflow = TextOverflow.Ellipsis,
        )
        notifications?.invoke()
        ProfileButton(settings, initial, picture)
    }
}

/** The cover is the current chart entry. The record itself is drawn locally, even when offline. */
@Composable
internal fun Vinyl(modifier: Modifier, label: Color) {
    Canvas(modifier.aspectRatio(1f)) {
        val r = size.minDimension / 2
        drawCircle(Brush.linearGradient(listOf(
            Color(0xFF0C0B10), Color(0xFF353438), Color(0xFF0A090D),
            Color(0xFF111015), Color(0xFF37363A), Color(0xFF0C0B10),
        )), radius = r)
        repeat(9) { i ->
            drawCircle(Color.White.copy(alpha = if (i == 0) 0.24f else 0.10f),
                radius = r * (0.985f - i * 0.068f), style = Stroke(0.7.dp.toPx()))
        }
        drawCircle(label, radius = r * 0.37f)
        drawCircle(Color(0xFFFFF4D8), radius = r * 0.13f)
        drawCircle(Color.Black, radius = r * 0.055f)
    }
}

@Composable
internal fun RecordShelf(
    songs: List<YouTubeVideo>,
    likedCount: Int,
    openLikes: () -> Unit,
    play: (Int) -> Unit,
) {
    val count = songs.size.coerceIn(1, 5)
    val pager = rememberPagerState { count }
    val colors = MaterialTheme.colorScheme
    HorizontalPager(
        state = pager, contentPadding = PaddingValues(horizontal = 16.dp), pageSpacing = 10.dp,
        modifier = Modifier.fillMaxWidth().testTag("vinchord_records"),
    ) { index ->
        val song = songs.getOrNull(index)
        val tint = colors.primary
        Row(
            Modifier.fillMaxWidth().liquidPanel(RoundedCornerShape(24.dp)).clip(RoundedCornerShape(24.dp))
                .background(colors.surfaceContainerLow)
                .background(Brush.linearGradient(listOf(tint.copy(alpha = 0.26f), tint.copy(alpha = 0.04f))))
                .clickable { if (song == null) openLikes() else play(index) }
                .padding(start = 18.dp, top = 16.dp, bottom = 16.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(Modifier.weight(1.1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(if (song == null) Icons.Rounded.Favorite else Icons.Rounded.GraphicEq,
                        null, Modifier.size(17.dp), tint = tint)
                    Text(stringResource(if (song == null) R.string.free_library_title else R.string.discover_trending_audius),
                        Modifier.padding(start = 6.dp), style = MaterialTheme.typography.labelLarge,
                        color = colors.onSurface, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
                }
                Spacer(Modifier.height(10.dp))
                Text(song?.songTitle ?: stringResource(R.string.free_liked_songs),
                    style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.ExtraBold,
                    maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(song?.artist ?: pluralStringResource(R.plurals.free_liked_count, likedCount, likedCount),
                    style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
                if (song != null) {
                    Row(Modifier.padding(top = 14.dp).clip(CircleShape).background(tint)
                        .padding(start = 12.dp, end = 17.dp, top = 7.dp, bottom = 7.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Rounded.PlayArrow, null, Modifier.size(22.dp), tint = colors.onPrimary)
                        Text(stringResource(R.string.free_play), color = colors.onPrimary,
                            style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    }
                }
            }
            Box(Modifier.weight(1f).wrapContentWidth().widthIn(max = 226.dp).fillMaxWidth().padding(vertical = 5.dp), contentAlignment = Alignment.CenterStart) {
                Vinyl(Modifier.align(Alignment.CenterEnd).fillMaxWidth(0.76f).offset(x = (-6).dp), tint)
                Box(Modifier.fillMaxWidth(0.65f).aspectRatio(1f).rotate(-7f)
                    .shadow(8.dp, RoundedCornerShape(9.dp)).clip(RoundedCornerShape(9.dp))) {
                    if (song == null) LikedArt(iconSize = 42.dp)
                    else CoverImage(song.thumbnailUrl, null, Modifier.fillMaxSize(), shape = RoundedCornerShape(9.dp))
                }
            }
        }
    }
    if (count > 1) {
        Row(Modifier.fillMaxWidth().padding(top = 10.dp), horizontalArrangement = Arrangement.spacedBy(5.dp, Alignment.CenterHorizontally)) {
            repeat(count) { i ->
                val on = pager.currentPage == i
                Box(Modifier.size(if (on) 18.dp else 5.dp, 5.dp).clip(CircleShape)
                    .background(if (on) colors.primary else colors.onSurface.copy(alpha = 0.3f)))
            }
        }
    }
}

@Composable
internal fun QuickLinks(nav: FreeNavigation) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 8.dp, vertical = 10.dp)) {
        QuickLink(Icons.Rounded.Favorite, R.string.free_liked_songs, nav.onLikedSongs)
        QuickLink(Icons.Rounded.FileDownload, R.string.free_downloads, nav.onDownloads)
        QuickLink(Icons.Rounded.SpatialAudioOff, R.string.free_listen_party, nav.onParty)
        QuickLink(Icons.Rounded.History, R.string.free_history, nav.onHistory)
    }
}

@Composable
private fun RowScope.QuickLink(icon: ImageVector, name: Int, open: () -> Unit) {
    Column(Modifier.weight(1f).clip(MaterialTheme.shapes.medium).clickable(onClick = open)
        .padding(vertical = 6.dp), horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.size(46.dp).liquidPanel(RoundedCornerShape(16.dp)).clip(RoundedCornerShape(16.dp)).background(MaterialTheme.colorScheme.surfaceContainer),
            contentAlignment = Alignment.Center) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary)
        }
        Text(stringResource(name), Modifier.padding(top = 6.dp), style = MaterialTheme.typography.labelMedium,
            maxLines = 2, textAlign = TextAlign.Center, overflow = TextOverflow.Ellipsis)
    }
}

@Composable
internal fun LibraryHighlights(count: Int, onLiked: () -> Unit, onHistory: () -> Unit) {
    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp, vertical = 6.dp),
        horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        Highlight(
            stringResource(R.string.free_liked_songs), pluralStringResource(R.plurals.free_liked_count, count, count),
            Icons.Rounded.Favorite, onLiked, MaterialTheme.colorScheme.primary,
        )
        Highlight(
            stringResource(R.string.free_history), stringResource(R.string.free_history_desc),
            Icons.Rounded.History, onHistory, MaterialTheme.colorScheme.onSurfaceVariant,
        )
    }
}

@Composable
private fun RowScope.Highlight(
    title: String, subtitle: String, icon: ImageVector, onClick: () -> Unit, tint: Color,
) {
    val colors = MaterialTheme.colorScheme
    Column(
        Modifier.weight(1f).liquidPanel(MaterialTheme.shapes.large).clip(MaterialTheme.shapes.large).background(colors.surfaceContainer)
            .background(Brush.linearGradient(listOf(tint.copy(alpha = 0.2f), Color.Transparent)))
            .clickable(onClick = onClick).padding(14.dp),
    ) {
        Icon(icon, null, Modifier.size(32.dp), tint = tint)
        Text(title, Modifier.padding(top = 12.dp), style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant,
            maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}
