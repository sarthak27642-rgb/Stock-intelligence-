# Stock Radar — private Android project

This is a private-use Android Studio project foundation for the Stock Radar app. It is not published to Google Play and contains no public registration or distribution flow.

## Included in this first build
- Native Android app using Kotlin and Jetpack Compose.
- Home dashboard.
- Screener UI with exchange, maximum price, financial-history years, recent listing age, revenue-growth and profit-growth filters.
- News intelligence sections for Indian news, company news and India/global geopolitics.
- Private watchlist screen foundation.
- Explicit disconnected-feed states; no fabricated market prices, financials, headlines or stock recommendations.

## Important: not yet a live trading-data product
This project does not yet connect to NSE/BSE licensed market data, financial statements, live news, AI analysis, Firebase push notifications, or a cloud backend. The app deliberately shows these as pending rather than pretending they work.

To make those features real, configure:
1. A legally authorised NSE/BSE market-data provider.
2. A financial-statement/fundamentals provider with historical coverage.
3. Licensed news feeds/APIs with source and publication timestamps.
4. A secure backend (never put provider secrets in the Android APK).
5. Firebase project + Firebase Cloud Messaging for push notifications.
6. An AI API on the backend for evidence-based news impact analysis.

## Open and install privately
1. Install Android Studio on a computer.
2. Open this `StockRadar` folder.
3. Let Android Studio install the required Android SDK and sync Gradle.
4. Connect your Android phone with USB debugging enabled, or use Android Studio's Build > Build APK(s).
5. Install the generated debug APK only on your own phone.

Package/application ID: `com.stockradar.app`
Minimum Android version: Android 8.0 (API 26).

## Build status
Source project generated. It has not been compiled or tested in this environment because Android SDK, Gradle and Android build tools are not installed here. Do not treat this ZIP as an installable APK.


## Build from your Android phone (cloud build)
You can trigger the included GitHub Actions workflow from a mobile browser; a laptop is not required.
1. Sign in to GitHub and create a **private** repository.
2. Upload the contents of this ZIP into that private repository (including the `.github/workflows/build-apk.yml` file).
3. Open the repository's Actions tab, select **Build private Stock Radar APK**, then choose **Run workflow**.
4. When the run succeeds, open it and download the `Stock-Radar-debug-APK` artifact. GitHub may ask you to verify your account.
5. Extract the downloaded artifact ZIP on your phone and install `app-debug.apk`. Android may ask you to allow installation from that browser/file manager.
6. Keep the GitHub repository private. The APK artifact is available for 7 days under this workflow configuration.

The workflow is a convenience route, not a guarantee: GitHub Actions must be enabled for your account/repository and the build can fail if dependency versions or remote repositories change. The source project still needs a successful build before installation.
