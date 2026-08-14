package com.taobao.zcache.core;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.zcache.Environment;
import com.taobao.zcache.Error;
import com.taobao.zcache.IZCacheClientService;
import com.taobao.zcache.IZCacheLibraryLoader;
import com.taobao.zcache.IZCachePushService;
import com.taobao.zcache.ZCacheConfig;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes7.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class ZCacheCoreManager {
    public static AssetManager _assetManager;
    public static ZCacheConfig _defaultConfig;
    public static ZCacheCoreProxy _zcacheCore;
    public static String _zcacheFolder;
    public static IZCacheClientService clientService;
    public static IZCachePushService pushService;
    public static final Lock _lock = new ReentrantLock();
    public static final AtomicBoolean soLoaded = new AtomicBoolean(false);
    public static boolean _hasContext = false;
    public static boolean _isMainProcess = false;
    public static final ConcurrentLinkedQueue<AcceptInfo> _accepts = new ConcurrentLinkedQueue<>();
    public static Error _lastError = new Error(9994, "context is null");
    public static int _initCount = 0;
    public static IZCacheLibraryLoader libraryLoader = new DefaultLibraryLoader();
    public static AtomicBoolean hasSetup = new AtomicBoolean();

    static {
        try {
            pushService = new OrangePushService();
        } catch (NoClassDefFoundError unused) {
        }
        try {
            clientService = new DefaultClientService();
        } catch (NoClassDefFoundError unused2) {
        }
    }

    public static void setEnv(@NonNull Environment environment) {
        if (environment == null || !loadSo()) {
            return;
        }
        ZCacheCoreProxy.setEnvNative(environment.value);
    }

    public static void registerAccept(String str, String str2, String str3) {
        ZCacheCoreProxy zCacheCoreProxy = _zcacheCore;
        if (zCacheCoreProxy == null) {
            _accepts.add(new AcceptInfo(str, str2, str3));
        } else {
            zCacheCoreProxy.registerAccept(str, str2, str3);
        }
    }

    public static synchronized void setContext(Context context) {
        if (context != null) {
            try {
                if (!_hasContext) {
                    String processName = getProcessName(context);
                    String packageName = context.getPackageName();
                    boolean zEquals = TextUtils.equals(processName, packageName);
                    _isMainProcess = zEquals;
                    if (!zEquals) {
                        RVLLog.build(RVLLevel.Warn, "ZCache/Setup").event("setContext").error(-1, "Current process name \"%s\" is not equal to packageName \"%s\"", processName, packageName).done();
                    }
                    _assetManager = context.getAssets();
                    String absolutePath = context.getDir("zcache", 0).getAbsolutePath();
                    _zcacheFolder = absolutePath;
                    if (!absolutePath.endsWith("/")) {
                        _zcacheFolder += "/";
                    }
                    _hasContext = true;
                    _lastError = new Error(9994, "ZCache is initializing");
                    core();
                }
            } finally {
            }
        }
    }

    public static boolean isMainProcess() {
        return _isMainProcess;
    }

    public static String getProcessName(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            int iMyPid = Process.myPid();
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses()) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean loadSo() {
        AtomicBoolean atomicBoolean = soLoaded;
        if (atomicBoolean.get()) {
            return true;
        }
        Lock lock = _lock;
        boolean z = false;
        if (lock.tryLock()) {
            if (!atomicBoolean.get()) {
                String strLoad = libraryLoader.load("zcachecore");
                boolean z2 = strLoad == null;
                if (!z2) {
                    _lastError = new Error(9993, strLoad);
                }
                z = z2;
            }
            Error error = _lastError;
            lock.unlock();
            if (!z) {
                reportSetupError(error);
            }
        }
        return z;
    }

    public static IZCacheCore core() {
        ZCacheCoreProxy zCacheCoreProxy;
        if (_zcacheCore == null && _hasContext && _initCount <= 5 && loadSo()) {
            Lock lock = _lock;
            if (lock.tryLock()) {
                boolean z = false;
                Error error = null;
                if (_zcacheCore == null) {
                    ZCacheCoreProxy zCacheCoreProxy2 = new ZCacheCoreProxy(_assetManager);
                    if (ZCacheCoreProxy.setProxyNative(zCacheCoreProxy2, _assetManager, _zcacheFolder, Monitor.supportAppMonitor, ConfigService.supportOrange)) {
                        _zcacheCore = zCacheCoreProxy2;
                        z = true;
                    } else {
                        error = new Error(9995, "JNI failed: proxy is null");
                        _lastError = error;
                    }
                }
                lock.unlock();
                _initCount++;
                if (error != null) {
                    reportSetupError(error);
                }
                if (z && (zCacheCoreProxy = _zcacheCore) != null) {
                    ZCacheConfig zCacheConfig = _defaultConfig;
                    if (zCacheConfig != null) {
                        zCacheCoreProxy.setDefaultConfig(zCacheConfig);
                    }
                    for (AcceptInfo acceptInfo : _accepts) {
                        _zcacheCore.registerAccept(acceptInfo.name, acceptInfo.variantName, acceptInfo.accept);
                    }
                }
            }
        }
        return _zcacheCore;
    }

    public static void beforeSetup() {
        if (hasSetup.compareAndSet(false, true)) {
            IZCachePushService iZCachePushService = pushService;
            if (iZCachePushService != null) {
                _zcacheCore.registerPushService(iZCachePushService);
            }
            IZCacheClientService iZCacheClientService = clientService;
            if (iZCacheClientService != null) {
                iZCacheClientService.addClientEventListener(_zcacheCore);
            }
        }
    }

    public static Error lastError() {
        return _lastError;
    }

    public static RVLBuilder logLastError(String str) {
        return RVLLog.build(RVLLevel.Error, str).error(_lastError.getCode(), _lastError.getMessage());
    }

    public static void reportSetupError(Error error) {
        RVLLog.build(RVLLevel.Error, "ZCache/Setup").event("loadSO").error(error.getCode(), error.getMessage()).done();
        HashMap map = new HashMap();
        map.put("errorCode", Integer.toString(error.getCode()));
        map.put(MediationConstant.KEY_ERROR_MSG, error.getMessage());
        Monitor.commitMonitor("ZCache.Init", map, new HashMap());
    }
}
