package com.spotineil.feature.discover.free.wrapped

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalResources
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import com.spotineil.core.data.repository.ArtistStat
import com.spotineil.core.data.repository.ListeningSummary
import com.spotineil.core.designsystem.component.CoverImage
import com.spotineil.core.designsystem.theme.LocalReduceMotion
import com.spotineil.feature.discover.R
import kotlinx.coroutines.launch

private val Paper = Color(0xFFFFEAC4)
private val Night = Color(0xFF15141D)
private val Coral = Color(0xFFFF775F)
private val Mint = Color(0xFF79E0CC)

@Composable
internal fun RecordPrint(summary: ListeningSummary?, modifier: Modifier) {
    val art = remember(summary) { PressingArt(summary) }
    Canvas(modifier) { art.print(drawContext.canvas.nativeCanvas, center.x, center.y, size.minDimension * 0.49f) }
}

@Composable
private fun Stamp(text: String, color: Color) {
    Text(text.uppercase(), color = color, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.labelMedium, letterSpacing = 1.sp, maxLines = 2, overflow = TextOverflow.Ellipsis)
}

@Composable
private fun playsText(plays: Int): String =
    LocalResources.current.getQuantityString(R.plurals.wrapped_plays, plays, plays)

@Composable
internal fun PressingEmpty(period: String, bottomPadding: Dp) {
    Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState())
        .padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = bottomPadding + 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally) {
        Box(Modifier.widthIn(max = 330.dp).fillMaxWidth().aspectRatio(1f).clip(RoundedCornerShape(22.dp))
            .background(Brush.linearGradient(listOf(Paper, Coral)))) {
            RecordPrint(null, Modifier.fillMaxSize(0.90f).align(Alignment.CenterEnd).offset(x = 52.dp))
            Column(Modifier.align(Alignment.BottomStart).background(Paper, RoundedCornerShape(topEnd = 20.dp)).padding(20.dp)) {
                Stamp("VINCHORD  /  00", Night)
                Text(period, color = Night, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Black)
            }
        }
        Text(stringResource(R.string.wrapped_empty), Modifier.padding(top = 20.dp).widthIn(max = 330.dp),
            style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
fun WrappedRecap(
    summary: ListeningSummary,
    periodLabel: String,
    bottomPadding: Dp,
    onPlayStory: () -> Unit,
    onArtist: (ArtistStat) -> Unit,
) {
    LazyColumn(Modifier.fillMaxSize(), contentPadding = PaddingValues(16.dp, 12.dp, 16.dp, bottomPadding + 24.dp)) {
        item {
            Column(Modifier.fillMaxWidth().clip(RoundedCornerShape(24.dp)).background(Night)
                .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(24.dp))) {
                Row(Modifier.fillMaxWidth().background(Brush.linearGradient(listOf(Paper, Color(0xFFFFB489))))
                    .padding(start = 18.dp, end = 8.dp, top = 20.dp, bottom = 20.dp),
                    verticalAlignment = Alignment.CenterVertically) {
                    Column(Modifier.weight(1f)) {
                        Stamp(periodLabel, Night)
                        Text("%,d".format(summary.minutes), color = Night, fontWeight = FontWeight.Black,
                            style = MaterialTheme.typography.displaySmall, letterSpacing = (-1).sp)
                        Text(stringResource(R.string.wrapped_minutes_label), color = Night, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(12.dp))
                        Text(stringResource(R.string.wrapped_songs_count, summary.songCount), color = Night,
                            style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold)
                    }
                    RecordPrint(summary, Modifier.weight(1.06f).widthIn(max = 240.dp).aspectRatio(1f))
                }
                Row(Modifier.fillMaxWidth().clickable(onClick = onPlayStory).testTag("pressing_play").padding(14.dp),
                    verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Icon(Icons.Rounded.PlayArrow, null, Modifier.size(44.dp).background(Coral, CircleShape).padding(8.dp), tint = Night)
                    Column(Modifier.weight(1f)) {
                        Text(stringResource(R.string.wrapped_play_story), color = Paper, fontWeight = FontWeight.Bold)
                        Text(stringResource(R.string.pressing_grooves), color = Color(0xFFD2C8C2), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
        if (summary.topSongs.isNotEmpty()) {
            item { Side("A", stringResource(R.string.wrapped_top_songs)) }
            itemsIndexed(summary.topSongs) { index, track ->
                Cut(index, track.media.artworkUrl, track.media.title, track.media.artist, track.plays)
            }
        }
        if (summary.topArtists.isNotEmpty()) {
            item { Side("B", stringResource(R.string.wrapped_top_artists)) }
            itemsIndexed(summary.topArtists) { index, artist ->
                Cut(index, artist.artworkUrl, artist.name, null, artist.plays) { onArtist(artist) }
            }
        }
    }
}

@Composable
private fun Side(letter: String, title: String) {
    Row(Modifier.fillMaxWidth().padding(top = 24.dp, bottom = 8.dp), verticalAlignment = Alignment.CenterVertically) {
        Text(letter, Modifier.background(if (letter == "A") Coral else Mint, CircleShape).padding(horizontal = 10.dp, vertical = 4.dp),
            fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Black, color = Night)
        Text(title, Modifier.padding(start = 10.dp), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun Cut(index: Int, image: String?, title: String, artist: String?, plays: Int, open: (() -> Unit)? = null) {
    val colors = MaterialTheme.colorScheme
    Row(Modifier.fillMaxWidth().clip(MaterialTheme.shapes.medium)
        .then(if (open == null) Modifier else Modifier.clickable(onClick = open))
        .padding(vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
        Text("0${index + 1}", Modifier.background(if (open == null) Color(trackInks[index % trackInks.size]) else Mint,
            RoundedCornerShape(6.dp)).padding(5.dp), color = Night, style = MaterialTheme.typography.labelSmall,
            fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold)
        Spacer(Modifier.width(10.dp))
        CoverImage(image, null, Modifier.size(48.dp), shape = if (open == null) RoundedCornerShape(10.dp) else CircleShape)
        Column(Modifier.weight(1f).padding(horizontal = 10.dp)) {
            Text(title, maxLines = 2, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold)
            if (artist != null) Text(artist, style = MaterialTheme.typography.bodySmall, color = colors.onSurfaceVariant,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
        }
        Text(playsText(plays), Modifier.widthIn(max = 88.dp), color = colors.onSurfaceVariant, style = MaterialTheme.typography.labelMedium)
    }
}

private enum class CutType { Minutes, Tracks, Artist, Sleeve }

@Composable
fun WrappedStory(
    summary: ListeningSummary,
    periodLabel: String,
    onClose: () -> Unit,
    onShare: () -> Unit,
    bottomPadding: Dp,
) {
    val chapters = remember(summary) {
        buildList {
            add(CutType.Minutes)
            if (summary.topSongs.isNotEmpty()) add(CutType.Tracks)
            if (summary.topArtists.isNotEmpty()) add(CutType.Artist)
            add(CutType.Sleeve)
        }
    }
    val pager = rememberPagerState { chapters.size }
    val scope = rememberCoroutineScope()
    val reduce = LocalReduceMotion.current
    val lifecycle = LocalLifecycleOwner.current.lifecycle
    var playing by rememberSaveable { mutableStateOf(!reduce) }
    var finished by rememberSaveable { mutableStateOf(false) }
    var progress by remember(pager.settledPage) { mutableFloatStateOf(0f) }
    val page = pager.settledPage
    fun jump(index: Int) {
        if (index !in chapters.indices) return
        finished = false
        progress = 0f
        scope.launch { if (reduce) pager.scrollToPage(index) else pager.animateScrollToPage(index) }
    }
    LaunchedEffect(page) { finished = false }
    LaunchedEffect(page, playing, pager.isScrollInProgress, lifecycle) {
        if (!playing || pager.isScrollInProgress) return@LaunchedEffect
        lifecycle.repeatOnLifecycle(Lifecycle.State.RESUMED) {
            val start = withFrameMillis { it } - (progress * 8500).toLong()
            while (progress < 1f) {
                progress = ((withFrameMillis { it } - start) / 8500f).coerceIn(0f, 1f)
            }
            if (page < chapters.lastIndex) jump(page + 1) else {
                playing = false
                finished = true
            }
        }
    }

    Column(Modifier.fillMaxSize().background(Night).statusBarsPadding().padding(bottom = bottomPadding)) {
        Row(Modifier.padding(horizontal = 10.dp), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onClose) { Icon(Icons.Rounded.Close, stringResource(R.string.wrapped_close), tint = Paper) }
            Text(periodLabel, Modifier.weight(1f), color = Paper, fontWeight = FontWeight.Bold,
                maxLines = 1, overflow = TextOverflow.Ellipsis)
            IconButton(onClick = onShare) { Icon(Icons.Rounded.Share, stringResource(R.string.wrapped_share), tint = Paper) }
        }
        HorizontalPager(pager, Modifier.fillMaxWidth().weight(1f).testTag("pressing_turntable")) { index ->
            val type = chapters[index]
            val accent = listOf(Coral, Paper, Mint, Color(0xFFC2B4FF))[type.ordinal]
            Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(horizontal = 22.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally) {
                Box(Modifier.widthIn(max = 292.dp).fillMaxWidth().aspectRatio(1.4f)
                    .clip(RoundedCornerShape(22.dp)).background(accent)) {
                    RecordPrint(summary, Modifier.align(Alignment.CenterEnd).fillMaxHeight().aspectRatio(1f)
                        .graphicsLayer { if (!reduce && index == page) rotationZ = progress * 360f })
                    Column(Modifier.align(Alignment.CenterStart).padding(start = 12.dp)
                        .background(Night, RoundedCornerShape(12.dp)).padding(10.dp)) {
                        Stamp("V / 0${index + 1}", accent)
                        Text("33⅓", color = Paper, fontWeight = FontWeight.Bold)
                    }
                }
                Spacer(Modifier.height(20.dp))
                when (type) {
                    CutType.Minutes -> {
                        Stamp(stringResource(R.string.wrapped_minutes_label), Coral)
                        Text("%,d".format(summary.minutes), color = Paper, style = MaterialTheme.typography.displayLarge,
                            fontWeight = FontWeight.Black)
                        Text(stringResource(R.string.wrapped_story_minutes_sub, "%.1f".format(summary.minutes / 60f)), color = Paper)
                    }
                    CutType.Tracks, CutType.Artist -> {
                        val songs = type == CutType.Tracks
                        Stamp(stringResource(if (songs) R.string.wrapped_top_songs else R.string.wrapped_top_artists), accent)
                        val ranks = if (songs) summary.topSongs.map { it.media.title to it.plays }
                            else summary.topArtists.map { it.name to it.plays }
                        ranks.forEachIndexed { i, (name, plays) ->
                            Row(Modifier.fillMaxWidth().padding(vertical = 7.dp), verticalAlignment = Alignment.CenterVertically) {
                                Stamp("0${i + 1}", if (songs) Color(trackInks[i % trackInks.size]) else Mint)
                                Text(name, Modifier.weight(1f).padding(horizontal = 10.dp), color = Paper,
                                    maxLines = 2, overflow = TextOverflow.Ellipsis, fontWeight = FontWeight.Bold)
                                Text(playsText(plays), color = Paper, style = MaterialTheme.typography.labelSmall)
                            }
                        }
                    }
                    CutType.Sleeve -> {
                        Stamp(stringResource(R.string.wrapped_title), accent)
                        Text(stringResource(R.string.wrapped_songs_count, summary.songCount), color = Paper,
                            style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        summary.topArtists.firstOrNull()?.let {
                            Text(stringResource(R.string.wrapped_top_artist_is, it.name), color = Paper)
                        }
                        Button(onClick = onShare, modifier = Modifier.padding(top = 16.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = accent, contentColor = Night)) {
                            Text(stringResource(R.string.wrapped_share))
                        }
                    }
                }
            }
        }
        LinearProgressIndicator(progress = { (page + progress) / chapters.size }, modifier = Modifier.fillMaxWidth()
            .padding(horizontal = 24.dp, vertical = 8.dp), color = Coral, trackColor = Color(0xFF403C46))
        Row(Modifier.fillMaxWidth().padding(bottom = 8.dp), horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
            verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = { jump(page - 1) }, enabled = page > 0) {
                Icon(Icons.Rounded.SkipPrevious, stringResource(R.string.wrapped_previous), tint = Paper.copy(alpha = if (page > 0) 1f else 0.3f))
            }
            FilledIconButton(onClick = {
                if (finished) { jump(0); playing = true } else playing = !playing
            }, modifier = Modifier.size(56.dp), colors = IconButtonDefaults.filledIconButtonColors(containerColor = Coral, contentColor = Night)) {
                Icon(when { finished -> Icons.Rounded.Replay; playing -> Icons.Rounded.Pause; else -> Icons.Rounded.PlayArrow },
                    stringResource(when { finished -> R.string.wrapped_replay; playing -> R.string.wrapped_pause; else -> R.string.wrapped_resume }))
            }
            IconButton(onClick = { jump(page + 1) }, enabled = page < chapters.lastIndex) {
                Icon(Icons.Rounded.SkipNext, stringResource(R.string.wrapped_next), tint = Paper.copy(alpha = if (page < chapters.lastIndex) 1f else 0.3f))
            }
        }
    }
}
