package com.spotineil.feature.discover.free

import com.spotineil.core.designsystem.theme.liquidPanel

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.sp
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
import androidx.compose.material3.IconButton
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import com.spotineil.core.designsystem.component.rememberDominantColor
import com.spotineil.core.designsystem.theme.LocalReduceMotion
import com.spotineil.core.model.YOUTUBE_MEDIA_PREFIX
import kotlinx.coroutines.launch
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
        Image(painterResource(com.spotineil.core.designsystem.R.drawable.ic_vinchord), null, Modifier.size(33.dp).clip(CircleShape))
        Text(
            title, Modifier.weight(1f).padding(horizontal = 10.dp),
            style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black, letterSpacing = (-0.8).sp,
            maxLines = 2, overflow = TextOverflow.Ellipsis,
        )
        notifications?.invoke()
        ProfileButton(settings, initial, picture)
    }
}

private val historyInk = Color(0xFFB59AFF)

private fun Modifier.grooves(color: Color) = drawBehind {
    val pivot = Offset(size.width * 0.90f, size.height * 0.35f)
    repeat(14) {
        drawCircle(color, size.width * (0.12f + it * 0.025f), pivot, style = Stroke(1.dp.toPx()))
    }
}

/** The chart art provides the colour wash. The record and its vinyl V label are drawn locally. */
@Composable
internal fun Vinyl(modifier: Modifier, label: Color) {
    Box(modifier.aspectRatio(1f), contentAlignment = Alignment.Center) {
        // Put the sweep seam under the sleeve.
        Canvas(Modifier.fillMaxSize().rotate(180f)) {
            val r = size.minDimension / 2
            val black = Color(0xFF0C0B10)
            val graphite = Color(0xFF39383D)
            drawCircle(Brush.sweepGradient(listOf(
                black, graphite, black, Color(0xFF242326), black, graphite, black, Color(0xFF242326), black,
            )))
            repeat(25) { i ->
                drawCircle(Color.White.copy(alpha = if (i == 0) 0.38f else 0.10f),
                    radius = r * (0.99f - i * 0.024f), style = Stroke(0.65.dp.toPx()))
            }
            drawCircle(black, radius = r * 0.40f)
            drawCircle(label, radius = r * 0.36f)
        }
        Image(painterResource(com.spotineil.core.designsystem.R.drawable.ic_vinchord), null,
            Modifier.fillMaxWidth(0.22f).aspectRatio(1f).clip(CircleShape))
    }
}

@Composable
internal fun RecordShelf(
    songs: List<YouTubeVideo>,
    likedIds: Set<String>,
    openLikes: () -> Unit,
    setLiked: (YouTubeVideo, Boolean) -> Unit,
    play: (Int) -> Unit,
) {
    val count = songs.size.coerceIn(1, 5)
    val pager = rememberPagerState { count }
    val scope = rememberCoroutineScope()
    val reduce = LocalReduceMotion.current
    val colors = MaterialTheme.colorScheme
    val index = pager.currentPage.coerceIn(0, count - 1)
    val song = songs.getOrNull(index)
    val tint by rememberDominantColor(song?.thumbnailUrl, colors.primary)
    val select: (Int) -> Unit = { direction ->
        val page = (index + direction + count) % count
        scope.launch {
            if (reduce) pager.scrollToPage(page) else pager.animateScrollToPage(page)
        }
    }
    val open = { if (song == null) openLikes() else play(index) }
    Column(Modifier.fillMaxWidth().drawBehind {
        drawRect(Brush.radialGradient(
            listOf(tint.copy(alpha = 0.48f), Color.Transparent),
            center = Offset(size.width * 0.42f, size.height * 0.39f), radius = size.height * 0.62f,
        ))
    }) {
        Row(
            Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, top = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val ink = if (colors.onSurface.luminance() > 0.5f) colors.primary else lerp(colors.primary, Color.Black, 0.43f)
            Icon(if (song == null) Icons.Rounded.Favorite else Icons.Rounded.GraphicEq,
                null, Modifier.size(17.dp), tint = ink)
            Text(stringResource(if (song == null) R.string.free_library_title else R.string.discover_trending_audius).uppercase(),
                Modifier.weight(1f).padding(horizontal = 6.dp), style = MaterialTheme.typography.labelSmall,
                letterSpacing = 1.2.sp, color = ink, fontWeight = FontWeight.Bold, maxLines = 1, overflow = TextOverflow.Ellipsis)
            if (count > 1) {
                Text("${(index + 1).toString().padStart(2, '0')} / ${count.toString().padStart(2, '0')}",
                    style = MaterialTheme.typography.labelSmall, letterSpacing = 1.sp, color = colors.onSurfaceVariant)
            }
        }
        Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
            HorizontalPager(state = pager, modifier = Modifier.fillMaxWidth().testTag("vinchord_records")) { page ->
                val entry = songs.getOrNull(page)
                Box(Modifier.fillMaxWidth().clickable {
                    if (entry == null) openLikes() else play(page)
                }.padding(horizontal = 44.dp, vertical = 15.dp), contentAlignment = Alignment.Center) {
                    Box(Modifier.widthIn(max = 340.dp).fillMaxWidth(), contentAlignment = Alignment.CenterStart) {
                        Vinyl(Modifier.align(Alignment.CenterEnd).fillMaxWidth(0.61f), lerp(tint, colors.primary, 0.48f))
                        val shape = RoundedCornerShape(3.dp)
                        Box(Modifier.fillMaxWidth(0.64f).aspectRatio(1f).rotate(-4f)
                            .shadow(10.dp, shape).border(0.6.dp, Color.White.copy(alpha = 0.28f), shape).clip(shape)) {
                            if (entry == null) LikedArt(iconSize = 48.dp)
                            else CoverImage(entry.thumbnailUrl, entry.songTitle, Modifier.fillMaxSize(), shape = shape)
                        }
                    }
                }
            }
            if (count > 1) {
                IconButton({ select(-1) }, Modifier.align(Alignment.CenterStart)) {
                    Icon(Icons.Rounded.ChevronLeft, stringResource(R.string.yt_previous), tint = colors.onSurfaceVariant)
                }
                IconButton({ select(1) }, Modifier.align(Alignment.CenterEnd)) {
                    Icon(Icons.Rounded.ChevronRight, stringResource(R.string.yt_next), tint = colors.onSurfaceVariant)
                }
            }
        }
        Row(Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp, bottom = 15.dp),
            verticalAlignment = Alignment.CenterVertically) {
            Column(Modifier.weight(1f).clickable(onClick = open)) {
                Text(song?.songTitle ?: stringResource(R.string.free_liked_songs),
                    style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.ExtraBold,
                    letterSpacing = (-0.8).sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
                Text(song?.artist ?: pluralStringResource(R.plurals.free_liked_count, likedIds.size, likedIds.size),
                    style = MaterialTheme.typography.bodyMedium, color = colors.onSurfaceVariant,
                    maxLines = 1, overflow = TextOverflow.Ellipsis)
            }
            if (song != null) {
                val liked = YOUTUBE_MEDIA_PREFIX + song.id in likedIds
                IconButton({ setLiked(song, !liked) }) {
                    Icon(if (liked) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                        stringResource(if (liked) R.string.yt_unlike else R.string.yt_like),
                        tint = if (liked) colors.primary else colors.onSurface)
                }
            }
            Spacer(Modifier.width(8.dp))
            IconButton(open, Modifier.size(54.dp).clip(CircleShape).background(colors.primary)) {
                Icon(if (song == null) Icons.Rounded.Favorite else Icons.Rounded.PlayArrow,
                    stringResource(if (song == null) R.string.free_library_title else R.string.free_play),
                    Modifier.size(31.dp), tint = colors.onPrimary)
            }
        }
    }
}

@Composable
internal fun QuickLinks(nav: FreeNavigation) {
    val line = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.12f)
    Row(
        Modifier.fillMaxWidth().padding(horizontal = 16.dp).drawBehind {
            drawLine(line, Offset.Zero, Offset(size.width, 0f), 1.dp.toPx())
            drawLine(line, Offset(0f, size.height), Offset(size.width, size.height), 1.dp.toPx())
            for (i in 1..3) {
                val x = size.width * i / 4f
                drawLine(line, Offset(x, size.height * 0.26f), Offset(x, size.height * 0.74f), 1.dp.toPx())
            }
        },
    ) {
        QuickLink(Icons.Rounded.FavoriteBorder, R.string.free_liked_songs, nav.onLikedSongs)
        QuickLink(Icons.Rounded.FileDownload, R.string.free_downloads, nav.onDownloads)
        QuickLink(Icons.Rounded.SpatialAudioOff, R.string.free_listen_party, nav.onParty)
        QuickLink(Icons.Rounded.History, R.string.free_history, nav.onHistory)
    }
}

@Composable
private fun RowScope.QuickLink(icon: ImageVector, name: Int, open: () -> Unit) {
    Column(Modifier.weight(1f).clickable(onClick = open).padding(vertical = 14.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Icon(icon, null, Modifier.size(24.dp))
        Text(stringResource(name), Modifier.padding(top = 6.dp), fontWeight = FontWeight.Bold,
            style = MaterialTheme.typography.labelSmall, maxLines = 2, textAlign = TextAlign.Center, overflow = TextOverflow.Ellipsis)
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
            Icons.Rounded.History, onHistory, historyInk,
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
            .background(Brush.linearGradient(listOf(tint.copy(alpha = 0.24f), Color.Transparent)))
            .grooves(tint.copy(alpha = 0.12f))
            .border(1.dp, tint.copy(alpha = 0.25f), MaterialTheme.shapes.large)
            .clickable(onClick = onClick).padding(14.dp),
    ) {
        Icon(icon, null, Modifier.size(32.dp), tint = if (colors.onSurface.luminance() > 0.5f) tint else lerp(tint, Color.Black, 0.5f))
        Text(title, Modifier.padding(top = 12.dp), style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold, maxLines = 2, overflow = TextOverflow.Ellipsis)
        Text(subtitle, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant,
            maxLines = 2, overflow = TextOverflow.Ellipsis)
    }
}
