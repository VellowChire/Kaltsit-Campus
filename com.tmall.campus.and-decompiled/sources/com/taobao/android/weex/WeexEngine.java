package com.taobao.android.weex;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex.config.WeexDarkMode;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexEngine {

    public interface InitApplicationCallback {
        void afterInitFinished();
    }

    WeexDarkMode getDarkMode();

    String getHttpAcceptHeader();

    String getUserAgent();

    boolean hasJSBindingPlugin(String str);

    @Deprecated
    void initApplicationAsync(@NonNull Application application, @Nullable InitApplicationCallback initApplicationCallback);

    void initApplicationAsync(WeexInstanceMode weexInstanceMode, @NonNull Application application, @Nullable InitApplicationCallback initApplicationCallback);

    @Deprecated
    void initApplicationSync(@NonNull Application application);

    void initApplicationSync(WeexInstanceMode weexInstanceMode, @NonNull Application application);

    @Deprecated
    boolean isInitDone();

    boolean isInitDone(WeexInstanceMode weexInstanceMode);

    boolean isValidWeexV2URL(String str);

    void loadResourceOnIdle();

    void preDownloadScript(Application application, String str);

    void preloadSo();

    void registerModule(String str, Class<? extends WeexModule> cls);

    void registerPlatformView(String str, @NonNull Class<?> cls);

    WeexValue requireModule(String str);

    void setDarkMode(WeexDarkMode weexDarkMode);

    void updateGlobalSystemEnv(String str);
}
