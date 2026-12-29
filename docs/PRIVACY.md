# Vinchord privacy policy

_Last updated 28 December 2026_

Vinchord is a free, open-source Android music app. This page explains what it does with your data.

## What the app collects
You can play music without signing in. Choosing **Spotify** in **Appearance → Theme** changes the layout only. It does not sign you in or share anything with Spotify.

In builds connected to the developer’s panel, the app registers a stable device identifier, phone model, Android version and app version. While a track is loaded, playback updates include the device identifier, playback position, source category and whether playback is active. These updates leave the track ID, song name, artist and artwork blank. The panel also provides messages and access controls.

When you sign in with Google, the panel links the device to your account and saves backups. These can include your playlists, liked songs, follows, listening and search history, queue, equalizer presets and selected settings. Listen Party and shared playlists exchange room or playlist data, such as the songs, participants, votes and messages, with the services that run those features.

## What the app stores on your phone
Clearing app data or uninstalling removes these local copies. Backups and exported files are separate.
- your Liked Songs, followed podcasts, favourite radio stations and play history;
- where you stopped in each song, and your recent searches;
- temporary copies of song lists (cache) so the app loads faster and uses less data;
- your settings (theme, accent colour, language).

## Karaoke "vocals off"
Removing the singer's voice happens entirely on your phone, with an AI model stored in the app's private storage. The song is processed in memory while it plays; no audio is recorded, saved or sent anywhere.

## Services the app talks to
To show and play music, the app sends requests (such as your search words and your approximate country) directly from your phone to the services below. Each one handles those requests under its own privacy policy. The account backups described above can also include recent searches.
- **YouTube Music**: the music catalog, search, charts and audio streams. When you tap Download on a YouTube song, its audio is fetched the same way and saved on your phone (in Music/Vinchord, or the folder you picked in Settings); nothing is uploaded.
- **YouTube Music and YouTube, for music videos**: while a player screen is open, the name and artist of the YouTube song playing are sent to YouTube Music's search to see whether it has a music video. Answers are kept on the phone for a week. When you choose Video, the picture is streamed from YouTube, and the sound of the song and of its video is downloaded so your phone can compare them and line up the picture. This comparison happens only on your phone. Afterwards only the resulting times are kept, and reused for up to 90 days. If a comparison is interrupted, a small outline of the sound's rhythm (it can't be played) can stay in the app's cache so it doesn't have to start over, and so can a temporary sound file if the app was closed partway. A later comparison removes sound files older than an hour and outlines older than a week. Once you have watched a music video, this is also done early for the song playing and, while you watch, for the next one (that song is then searched for too). It only happens early on unmetered networks (such as most Wi-Fi) and not with Data saver. When you open the video download choices, the video's available sizes are looked up, and if you download it, its picture and sound are fetched the same way. The finished file is made and saved on your phone (in Movies/Vinchord, or the folder you picked in Settings); nothing is uploaded. While a video plays, Vinchord looks at small copies of its picture in memory to find black bars; they are not saved or sent.
- **LRCLIB**: song lyrics (the song name, artist, album and length). With "Lyrics on the lock screen" on, this happens for each song as it starts playing, so its lines can show on the lock screen; answers are kept on the phone.
- **Google Translate** (only when you turn on "Translate lyrics"): the lyric lines of the song, to translate them into your language.
- **Last.fm**: similar artists, used for radio and "Play similar".
- **Audius, Jamendo, ccMixter, Internet Archive**: free and Creative Commons music.
- **Radio Browser**: the radio station directory.
- **Apple Podcasts directory** and each podcast's own RSS feed.
- **Apple Music** (only while "Animated artwork" is on, and not with Data saver): the name and artist of the song playing, sent to Apple's public iTunes search to find its album, then that album's public page on music.apple.com and its moving-cover video. Answers are kept on the phone for a week.
- **Spotify (only if you choose to connect it)**: see below.
- **GitHub**: when the app opens it asks GitHub whether a newer version exists, and downloads it only if you agree. After an update it reads that version's release notes for "What's new". The first time you turn vocals off in Karaoke mode, the voice model is downloaded from this project's GitHub releases (once, after you agree).

## Crash reports
If you enable crash logs, the app saves crash details on your phone. The next time you open the app it asks whether to send it. Only if you tap **Send report** does it open a GitHub issue in your browser, filled in with the app version, Android version, phone model and the error, which you can read and edit before posting. Nothing is sent automatically.

## Connecting Spotify (optional)
If you tap **Connect Spotify**, you either paste your own `sp_dc` cookie (copied from open.spotify.com on a computer) or sign in on Spotify's own web page inside the app. Your password and cookie go only to Spotify. Spotify's session cookie (`sp_dc`) and the short-lived access token stay on your phone (the cookie in the app's web storage) and are sent only to Spotify, to read your playlists and Liked Songs. **Settings → Account → Spotify → Disconnect** deletes the cookies and the token. This uses Spotify's unofficial web-player route, which Spotify's terms do not allow for apps, so use it at your own risk.

## Contact
Questions: open an issue on the project's GitHub page, <https://github.com/freshmens12/Vinchord/issues>.
