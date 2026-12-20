抖音極速版一鍵停止（Android）

功能：
按下「強制停止」後，開啟 Android 系統中抖音極速版的「應用程式資訊」頁。
再由使用者按下系統提供的「強制停止」按鈕。

重要限制：
Android 不允許一般第三方 App 在沒有特殊權限的情況下，直接強制停止另一個 App。
因此本工具是「一鍵跳到強制停止頁面」，不是自動執行強制停止。

預設套件名稱：
com.ss.android.ugc.aweme.lite
若你的抖音極速版不是這個套件名稱，需修改 MainActivity.java 中的 DOUYIN_LITE_PACKAGE。

如何產生 APK：
1. 在電腦安裝 Android Studio。
2. 解壓縮本專案。
3. Android Studio 選擇 Open，開啟 DouyinLiteStopper 資料夾。
4. 等待 Gradle Sync 完成。
5. 選單 Build > Build Bundle(s) / APK(s) > Build APK(s)。
6. APK 通常會在 app/build/outputs/apk/debug/app-debug.apk。

此專案使用 Android SDK compileSdk 35、minSdk 23，適用 Android 10。
