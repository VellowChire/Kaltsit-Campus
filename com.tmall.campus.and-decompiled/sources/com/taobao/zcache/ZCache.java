package com.taobao.zcache;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.util.AndroidRuntimeException;
import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import com.taobao.zcache.api.ZCacheAPI;
import com.taobao.zcache.core.IZCacheCore;
import com.taobao.zcache.core.Tasks;
import com.taobao.zcache.core.ZCacheCoreManager;
import com.taobao.zcache.network.DownloadTask;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class ZCache {
    public static Context context;
    public static final ZCacheService _service = new ZCacheService();
    public static boolean initialized = false;

    public static Context getContext() {
        return context;
    }

    public static void setContext(@NonNull Context context2) {
        if (context2 == null) {
            return;
        }
        if (context2 instanceof Activity) {
            new AndroidRuntimeException("Cannot use context which instance of Activity").printStackTrace();
            return;
        }
        context = context2;
        RVLLog.setup(context2);
        ZCacheCoreManager.setContext(context);
    }

    public static void setup(Context context2, String str, String str2) {
        setup(context2, str, str2, 0);
    }

    public static void setup(Context context2, String str, String str2, int i) {
        if (context2 != null) {
            setContext(context2);
        }
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            ZCacheCoreManager.logLastError("ZCache/Setup").event("setup").done();
            return;
        }
        if (initialized) {
            return;
        }
        initialized = true;
        if (ZCacheCoreManager.isMainProcess()) {
            ZCacheCoreManager.beforeSetup();
            registerOrangeListener();
            iZCacheCoreCore.setup(str, str2, i);
            registerAPI(true);
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.1
                @Override // java.lang.Runnable
                public void run() {
                    ZCache.installPreload();
                }
            });
            return;
        }
        iZCacheCoreCore.setupSubProcess();
        registerAPI(false);
    }

    public static void registerAPI(boolean z) {
        if (z) {
            try {
                WVPluginManager.registerPlugin("ZCache", ZCacheAPI.class);
            } catch (Exception | NoClassDefFoundError unused) {
            }
        }
    }

    public static void registerOrangeListener() {
        try {
            OrangeConfig.getInstance().registerListener(new String[]{"ZCache"}, new OConfigListener() { // from class: com.taobao.zcache.ZCache.2
                @Override // com.taobao.orange.OConfigListener
                public void onConfigUpdate(String str, Map<String, String> map) {
                    if ("ZCache".equals(str)) {
                        String str2 = OrangeConfig.getInstance().getConfigs("ZCache").get("useCustomBizId");
                        DownloadTask.useCustomBizId = str2 != null && "1".contentEquals(str2);
                    }
                }
            }, true);
        } catch (NoClassDefFoundError unused) {
        }
    }

    public static void setEnv(@NonNull Environment environment) {
        ZCacheCoreManager.setEnv(environment);
    }

    public static void registerAccept(String str, String str2, String str3) {
        ZCacheCoreManager.registerAccept(str, str2, str3);
    }

    public static long getAccessAPI() {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            return 0L;
        }
        return iZCacheCoreCore.getAccessAPI();
    }

    public static void installPreload() {
        installPreload("preload_packageapp.zip");
    }

    public static void installPreload(@NonNull String str) {
        if (ZCacheCoreManager.isMainProcess()) {
            IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
            if (iZCacheCoreCore == null) {
                ZCacheCoreManager.logLastError("ZCache/Preload").event("install").append(FileSchemeHandler.SCHEME, str).done();
            } else {
                iZCacheCoreCore.installPreload(str);
            }
        }
    }

    public static ResourceResponse getResource(@NonNull ResourceRequest resourceRequest) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            return ResourceResponse.getErrorResponse(ZCacheCoreManager.lastError());
        }
        return iZCacheCoreCore.getResource(resourceRequest);
    }

    public static void getResource(@NonNull final ResourceRequest resourceRequest, @NonNull final ResourceResponseCallback resourceResponseCallback) {
        if (resourceResponseCallback == null) {
            return;
        }
        final IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore == null) {
            resourceResponseCallback.finish(ResourceResponse.getErrorResponse(ZCacheCoreManager.lastError()));
        } else {
            Tasks.executeGlobal(new Runnable() { // from class: com.taobao.zcache.ZCache.5
                @Override // java.lang.Runnable
                public void run() {
                    iZCacheCoreCore.getResource(resourceRequest, resourceResponseCallback);
                }
            });
        }
    }

    public static void clearResource(@NonNull String str, @NonNull String str2, @NonNull String str3) {
        IZCacheCore iZCacheCoreCore = ZCacheCoreManager.core();
        if (iZCacheCoreCore != null) {
            iZCacheCoreCore.clearResource(str, str2, str3);
        }
    }
}
