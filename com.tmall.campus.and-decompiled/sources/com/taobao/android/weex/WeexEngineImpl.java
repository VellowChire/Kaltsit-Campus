package com.taobao.android.weex;

import android.app.Application;
import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.WeexEngine;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.config.WeexDarkMode;
import com.taobao.android.weex.downloader.WeexPreDownloader;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex.module.WeexModuleManager;
import com.taobao.android.weex_framework.MUSEngine;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.jni.MUSCommonNativeBridge;
import com.taobao.android.weex_framework.p1469ui.UINodeRegistry;
import com.taobao.android.weex_framework.platform.SimpleComponentHolder;
import com.taobao.android.weex_framework.util.MUSUtils;
import com.taobao.android.weex_framework.util.WeexBinaryUtil;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexEngineImpl implements WeexEngine {
    public static final String KEY_DARK_MODE_ACTION = "com.taobao.android.weex.darkmode.action";
    public static final String KEY_DARK_MODE_EXTRA = "key_dark_mode_extra";
    private volatile WeexDarkMode mDarkMode = WeexDarkMode.DARK;

    @Override // com.taobao.android.weex.WeexEngine
    public void loadResourceOnIdle() {
    }

    public static final class Holder {
        private static final WeexEngine INS = new WeexEngineImpl();

        private Holder() {
        }
    }

    public static WeexEngine getInstance() {
        return Holder.INS;
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void preloadSo() {
        MUSCommonNativeBridge.loadSo();
    }

    @Override // com.taobao.android.weex.WeexEngine
    public boolean isInitDone() {
        return WeexLoader.isInitDone(null);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void initApplicationSync(@NonNull Application application) {
        WeexLoader.init(null, application);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void initApplicationAsync(@NonNull Application application, @Nullable WeexEngine.InitApplicationCallback initApplicationCallback) {
        WeexLoader.initAsync(null, application, initApplicationCallback);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public boolean isInitDone(WeexInstanceMode weexInstanceMode) {
        return WeexLoader.isInitDone(weexInstanceMode);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void initApplicationSync(WeexInstanceMode weexInstanceMode, @NonNull Application application) {
        WeexLoader.init(weexInstanceMode, application);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void initApplicationAsync(WeexInstanceMode weexInstanceMode, @NonNull Application application, @Nullable WeexEngine.InitApplicationCallback initApplicationCallback) {
        WeexLoader.initAsync(weexInstanceMode, application, initApplicationCallback);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void registerModule(String str, Class<? extends WeexModule> cls) {
        WeexModuleManager.registerModule(str, cls);
    }

    public void registerInnerModule(String str, Class<? extends WeexInnerModule> cls, @NonNull String[] strArr) {
        WeexModuleManager.registerInnerModule(str, cls, strArr);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public WeexValue requireModule(String str) {
        return WeexModuleManager.requireModule(str);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public boolean hasJSBindingPlugin(String str) {
        tryMakeSureInit(WeexInstanceMode.SCRIPT);
        return MUSEngine.hasJSBindingPlugin(str);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void registerPlatformView(String str, @NonNull Class<?> cls) {
        UINodeRegistry.registerPlatformView(str, new SimpleComponentHolder(cls));
    }

    public static void tryMakeSureInit(@Nullable WeexInstanceMode weexInstanceMode) {
        Application globalApplication = getGlobalApplication();
        if (globalApplication == null) {
            return;
        }
        makeSureInit(weexInstanceMode, globalApplication);
    }

    public static boolean makeSureInit(@Nullable WeexInstanceMode weexInstanceMode, @NonNull Application application) {
        if (WeexLoader.isInitDone(weexInstanceMode)) {
            return false;
        }
        WeexLoader.init(weexInstanceMode, application);
        return true;
    }

    @Nullable
    public static Application getGlobalApplication() {
        return WeexEngineConfig.getApplication();
    }

    @Override // com.taobao.android.weex.WeexEngine
    public String getHttpAcceptHeader() {
        return WeexBinaryUtil.getHttpAcceptHeader();
    }

    @Override // com.taobao.android.weex.WeexEngine
    public String getUserAgent() {
        tryMakeSureInit(WeexInstanceMode.SCRIPT);
        return MUSEnvironment.getWXConfig("userAgent");
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void updateGlobalSystemEnv(String str) {
        WeexPlatformCommonBridge.updateGlobalSystemEnv(str);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public boolean isValidWeexV2URL(String str) {
        return MUSUtils.isValidWeexV2URL(str);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void preDownloadScript(Application application, String str) {
        WeexPreDownloader.startPreDownload(application, str);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public void setDarkMode(WeexDarkMode weexDarkMode) {
        if (this.mDarkMode.compareTo(weexDarkMode) == 0 || getGlobalApplication() == null) {
            return;
        }
        this.mDarkMode = weexDarkMode;
        Intent intent = new Intent();
        intent.setAction(KEY_DARK_MODE_ACTION);
        intent.putExtra(KEY_DARK_MODE_EXTRA, weexDarkMode.ordinal());
        getGlobalApplication().sendBroadcast(intent);
    }

    @Override // com.taobao.android.weex.WeexEngine
    public WeexDarkMode getDarkMode() {
        return this.mDarkMode;
    }
}
