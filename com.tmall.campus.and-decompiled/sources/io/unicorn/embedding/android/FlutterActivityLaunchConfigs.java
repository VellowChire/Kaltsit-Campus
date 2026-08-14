package io.unicorn.embedding.android;

/* JADX INFO: loaded from: classes8.dex */
public class FlutterActivityLaunchConfigs {
    static final String DEFAULT_BACKGROUND_MODE = BackgroundMode.opaque.name();
    public static final String EXTRA_BACKGROUND_MODE = "background_mode";
    static final String EXTRA_CACHED_ENGINE_ID = "cached_engine_id";
    static final String EXTRA_DESTROY_ENGINE_WITH_ACTIVITY = "destroy_engine_with_activity";
    static final String EXTRA_ENABLE_STATE_RESTORATION = "enable_state_restoration";
    public static final String EXTRA_RENDER_CONTENT = "render_content";
    public static final String EXTRA_RENDER_TYPE = "render_type";
    public static final String EXTRA_RENDER_TYPE_ASSET = "asset";
    public static final String EXTRA_RENDER_TYPE_JS = "js";
    static final String NORMAL_THEME_META_DATA_KEY = "io.flutter.embedding.android.NormalTheme";
    static final String SPLASH_SCREEN_META_DATA_KEY = "io.flutter.embedding.android.SplashScreenDrawable";

    public enum BackgroundMode {
        opaque,
        transparent
    }

    private FlutterActivityLaunchConfigs() {
    }
}
