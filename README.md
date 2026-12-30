<p align="center">
  <img src="docs/vinchord.svg" width="92" alt="Vinchord vinyl V logo">
</p>

<h1 align="center">Vinchord</h1>

<p align="center">
  A free music player for Android 10 and later.<br>
  Discover music, play files from your phone, or start a Listen Party with friends.
</p>

<p align="center">
  <a href="https://github.com/freshmens12/Vinchord/releases/latest"><strong>Download the latest APK</strong></a>
  &nbsp; · &nbsp; <a href="#install-and-update">Installation</a>
  &nbsp; · &nbsp; <a href="#build-and-test">Build from source</a>
  &nbsp; · &nbsp; <a href="docs/PRIVACY.md">Privacy</a>
  &nbsp; · &nbsp; <a href="LICENSE">GPL-3.0</a>
</p>

## Screenshots

Swipe through the records on **Home** or jump straight to **Liked Songs**, **Downloads**, **Listen Party**, and **History**.

> The Vinchord layout is the default from **v1.30.0**. For the previous layout, choose **Settings → Appearance → Theme → Spotify**.

<table>
  <tr>
    <td align="center"><a href="docs/screenshots/vinchord-home.png"><img src="docs/screenshots/vinchord-home.png" width="250" alt="Vinchord’s featured record and listening shortcuts"></a><br><sub>Home</sub></td>
    <td align="center"><a href="docs/screenshots/vinchord-search.png"><img src="docs/screenshots/vinchord-search.png" width="250" alt="Browse genres, concerts, radio, and podcasts"></a><br><sub>Search</sub></td>
    <td align="center"><a href="docs/screenshots/vinchord-pressings.png"><img src="docs/screenshots/vinchord-pressings.png" width="250" alt="Vinchord Pressings with the monthly record and top songs"></a><br><sub>Vinchord Pressings</sub></td>
  </tr>
  <tr>
    <td align="center"><a href="docs/screenshots/vinchord-player.png"><img src="docs/screenshots/vinchord-player.png" width="250" alt="Night Ferry with the Vinchord record cover and playback controls"></a><br><sub>Now playing</sub></td>
    <td align="center"><a href="docs/screenshots/vinchord-lyrics.png"><img src="docs/screenshots/vinchord-lyrics.png" width="250" alt="Lyrics for Night Ferry with the current line highlighted"></a><br><sub>Synced lyrics</sub></td>
    <td align="center"><a href="docs/screenshots/vinchord-theme.png"><img src="docs/screenshots/vinchord-theme.png" width="250" alt="Theme settings with the Vinchord layout selected"></a><br><sub>Appearance</sub></td>
  </tr>
</table>

Pressings shows sample listening history. The player and lyrics screenshots use a silent demo track with original sample lyrics.

Preview **Liquid Glass** on [Home](docs/screenshots/vinchord-liquid-home.png) and in [Now playing](docs/screenshots/vinchord-liquid-player.png). To try it, go to **Settings → Appearance → Theme** and choose **Liquid Glass** under **Colors**.

**Vinchord** is the default layout in the redesign. To use the earlier layout, tap your profile picture and open **Settings → Appearance → Theme → Spotify**. Each layout remembers its own accent color. Both share your library, queue, and playback position. You can switch layouts without linking a Spotify account.

## Install and update

1. Open the [latest release](https://github.com/freshmens12/Vinchord/releases/latest) on your Android device.
2. Under **Assets**, download the file ending in `.apk`.
3. Open the file and follow Android’s installation prompts. If prompted, allow your browser or file manager to install apps from this source.

**Already have the app?** Keep it installed. When you open the app online, it checks GitHub for a newer release. The **Update available** dialog shows the release notes. Tap **Update** to download the APK and confirm installation in Android, or choose **Later** to keep listening. After an upgrade, **What’s new** highlights the changes.

**Upgrading from v1.14.0 or earlier?** Back up your library first. The signing key changed in v1.15.0. If Android installs a separate app, restore your backup and check your library before removing the old installation.

## Listen your way

| What you want to do | Where to start |
| --- | --- |
| Find a song | Browse charts, moods, and genres on **Search**, or tap the microphone and say a title. Start a radio queue from a song or playlist. |
| Pick up where you left off | Open **History** or **Continue listening**. Episodes remember your place, and the player keeps your queue between sessions. |
| Listen together | Start a **Listen Party**, share the room code, and take song requests. Share a playlist so friends can add and remove tracks. |
| Learn a song | Tap a synced lyric to jump to that line. Use **A–B repeat** to practice a section or reduce the vocals in **Karaoke mode**. |
| Play offline | Open **Downloads** for saved songs and videos or **On this device** for local audio. |
| Organize your collection | Create folders, build smart playlists from rules, find duplicates, or search saved tracks by lyrics. |
| Explore your history | Open **Vinchord Pressings** for your top tracks, artists and listening time. Share a personal record based on your plays. Use **Listening map** to revisit a particular day. |

<details>
<summary><strong>Music, radio, and podcasts</strong></summary>

- Browse YouTube Music, Audius, Jamendo, ccMixter, and the Internet Archive. Open shared music links in the player.
- Find nearby stations with Radio Browser. Follow podcasts and choose a playback speed for each show.
- Follow artists for new releases, set daily or weekly listening goals, and revisit past favorites with **On this day**.
- Use **Play similar** or let autoplay extend the queue. Block tracks or artists you prefer to skip.
- Optionally link Spotify to bring playlists and Liked Songs into your library. Playback uses YouTube Music.

</details>

<details>
<summary><strong>Playback, video, and sound</strong></summary>

- Switch between **Song** and **Video** on supported tracks. Watch in full screen and choose fit or fill.
- Touch and hold the cover to choose one of nine styles, including Vinyl, Cassette, and Neon. Customize player buttons, gestures, and the floating mini player.
- Reorder several songs at once, replay a track from the **Played** list, or save the queue as a playlist.
- Choose crossfade, AutoMix, or gapless album playback. Adjust the five-band equalizer, save presets, or turn on volume leveling, mono audio, or a volume cap.
- Set a sleep timer for a time, a number of tracks, or the end of an album. Adjust podcast speed and skip silence.
- Use car mode, party mode, Android Auto, Bluetooth, or lock screen controls. Play local files on compatible DLNA speakers and TVs.

</details>

<details>
<summary><strong>Downloads, lyrics, and playlists</strong></summary>

- Save audio in its original format, MP3, or M4A. Choose a video resolution and format when available.
- New downloads in the redesign go to `Music/Vinchord` and `Movies/Vinchord` by default. You can choose another folder. Files in previous download folders stay visible.
- Save an album or playlist into its own folder with tracks numbered in order. Use **Keep downloaded** to save new additions automatically.
- Adjust lyric timing, translate lines, export LRC or text files, or share a favorite line as a picture.
- Import and export playlists in JSON, M3U, or plain text. Give a playlist its own cover or share it with friends.

</details>

<details>
<summary><strong>Appearance, accessibility, and widgets</strong></summary>

- Choose from ten color schemes in the redesign. **Liquid Glass** adds translucent controls to either layout. Android 13 and newer add lens refraction. Android 12 uses blur, and older phones use tinted panels.
- Set a photo or video background, change the font and text size, or turn on **Reduce motion** to switch tabs without the sliding animation.
- Choose English, Portuguese, Spanish, or Tagalog, or follow your phone’s language.
- Add home screen widgets for playback, playlists, lyrics, recent tracks, quick picks, and shortcuts. Quick Settings tiles can shuffle Liked Songs, set a sleep timer, or open party mode.

</details>

## Your library and backups

Listen without signing in. To move your library and selected settings to another phone, open **Settings → Data & storage → Backup & restore** and choose **Back up**. On the other phone, choose **Restore** and select the backup file. Keep a separate copy of any local audio and video files you want to move.

Schedule automatic backups daily, weekly, or monthly. Optional Google sign-in enables account backups. See [Privacy](docs/PRIVACY.md) for details about storage and connected services.

## Help and feedback

[Report a problem](https://github.com/freshmens12/Vinchord/issues) with your app version, Android version, and the steps that led to it. If you enable **Keep crash logs** in Settings, you can review a report before deciding whether to share it. Remove personal information before posting.

## Build and test

Use **JDK 21** and **Android SDK platform 37**. Open the project in Android Studio or use the Gradle wrapper. On Windows, run `.\gradlew.bat` in place of `./gradlew`.

```bash
./gradlew :app:assembleDebug
./gradlew :app:installDebug
./gradlew testDebugUnitTest :core:model:test :core:separation:test
./gradlew :app:connectedDebugAndroidTest
```

The debug APK goes to `app/build/outputs/apk/debug/`. Installation and connected tests need a device or emulator. Unit tests and Robolectric tests can run on a computer. The [CI workflow](.github/workflows/ci.yml) builds the app and runs automated checks.

<details>
<summary><strong>Configuration and release builds</strong></summary>

Set the Android SDK path in `local.properties`. Optional integrations read keys from that file or environment variables. Use `LASTFM_API_KEY` for similar-artist lookups and `JAMENDO_CLIENT_ID` for the Jamendo catalog. Keep credentials and signing material out of Git.

For release builds, use the exact signing property names from the [app’s Gradle configuration](app/build.gradle.kts). Keep the application ID and release signing key unchanged so existing installations can update.

1. Increase both `versionName` and `versionCode`. Build with `./gradlew :app:assembleRelease` and verify the APK is signed with the release key.
2. Test an upgrade over the previous signed release. Check that saved playlists, settings, and downloads remain accessible.
3. Publish a stable GitHub release tagged `v<versionName>` with the signed APK attached. Mark it as the latest release and put the most important change first in the release description. The app uses that text for **Update available** and **What’s new**.

The [release script](scripts/publish-release.sh) accepts the version, signed APK path, and release notes. See the [changelog](CHANGELOG.md) for previous versions.

</details>

<details>
<summary><strong>Project structure</strong></summary>

The app uses Kotlin, Jetpack Compose, Hilt, coroutines, and Flow.

| Module | Responsibility |
| --- | --- |
| `:app` | Navigation, app startup, widgets, and in-app updates |
| `:core:model`, `:core:common` | Shared models and configuration |
| `:core:network`, `:core:data` | Catalogs, lyrics, Room, and DataStore |
| `:core:player`, `:core:separation` | Media3 playback, stream routing, and on-device vocal reduction |
| `:core:designsystem`, `:core:ui` | Themes and shared UI components |
| `:feature:discover`, `:feature:library`, `:feature:player`, `:feature:settings` | Browsing, collections, playback controls, and preferences |
| `:core:testing` | Shared test utilities |

When you start a song from Home, Search, or a widget, `PlaybackController` passes it to the Media3 player in `LocalEngine`. `RoutingDataSource` resolves YouTube Music streams and routes radio, podcasts, and local audio to the appropriate data source.

</details>

## Credits and license

Vinchord is free software under the [GNU General Public License v3.0](LICENSE). Copyright © 2026 the Vinchord contributors.

The project uses [InnerTube X](https://github.com/MetrolistGroup/innertubex), AndroidX Media3, [Backdrop by Kyant](https://github.com/Kyant0/AndroidLiquidGlass), and the Manrope typeface. Manrope is distributed under the SIL Open Font License 1.1. See **Settings → Open-source licenses** for more credits.

Vinchord is an independent project with no affiliation to YouTube, Google, Spotify, or other music services. It plays YouTube content in its own player. Music, artwork, and lyrics belong to their respective rights holders. Respect each service’s terms and download only content you have permission to save.
