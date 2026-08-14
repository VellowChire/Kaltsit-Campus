package com.taobao.android.riverlogger;

import android.content.Context;
import android.content.pm.PackageManager;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p1580ut.device.UTDevice;
import com.taobao.android.riverlogger.inspector.ChannelManager;
import com.taobao.android.riverlogger.inspector.Inspector;
import com.taobao.android.riverlogger.inspector.RVLWVPlugin;
import com.taobao.android.riverlogger.internal.RVLUtils;
import com.taobao.android.riverlogger.internal.SoLoader;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes6.dex */
public class RVLLog {
    private static final ConcurrentLinkedQueue<RVLLogInterface> _registeredLogs;
    private static final AtomicLong _uniqueId;
    private static final AtomicBoolean contextRegistered;
    private static RVLLevel logLevel;
    private static final AtomicBoolean serviceRegistered;

    static {
        ConcurrentLinkedQueue<RVLLogInterface> concurrentLinkedQueue = new ConcurrentLinkedQueue<>();
        _registeredLogs = concurrentLinkedQueue;
        serviceRegistered = new AtomicBoolean(false);
        contextRegistered = new AtomicBoolean(false);
        logLevel = RVLLevel.Info;
        _uniqueId = new AtomicLong(1L);
        concurrentLinkedQueue.add(RVLDefaultLog.instance);
    }

    public static RVLLevel getLogLevel() {
        return logLevel;
    }

    public static void setLogLevel(RVLLevel rVLLevel) {
        RVLDefaultLog.instance.setLogLevel(rVLLevel);
    }

    public static void logLevelUpdated() {
        RVLLevel rVLLevel = RVLLevel.Off;
        Iterator<RVLLogInterface> it = _registeredLogs.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            RVLLevel rVLLevelLogLevel = it.next().logLevel();
            if (rVLLevelLogLevel.value > rVLLevel.value) {
                if (rVLLevelLogLevel == RVLLevel.Verbose) {
                    rVLLevel = rVLLevelLogLevel;
                    break;
                }
                rVLLevel = rVLLevelLogLevel;
            }
        }
        if (rVLLevel == logLevel) {
            return;
        }
        logLevel = rVLLevel;
        NativeAdaptor.setLogLevel(rVLLevel.value);
    }

    public static void registerExternalLog(RVLLogInterface rVLLogInterface) {
        if (rVLLogInterface == null) {
            return;
        }
        _registeredLogs.add(rVLLogInterface);
        logLevelUpdated();
        RVLInfo rVLInfo = new RVLInfo(RVLLevel.Info, RVLUtils.RVLModuleName, System.currentTimeMillis());
        rVLInfo.isStructured = true;
        rVLInfo.event = "registerExternalLog";
        rVLInfo.ext = "{\"log\":\"" + rVLLogInterface.getClass().getName() + "\",\"level\":\"" + logLevel.toString() + "\"}";
        log(rVLInfo);
    }

    public static void unregisterExternalLog(RVLLogInterface rVLLogInterface) {
        if (rVLLogInterface == null) {
            return;
        }
        _registeredLogs.remove(rVLLogInterface);
        logLevelUpdated();
        RVLInfo rVLInfo = new RVLInfo(RVLLevel.Info, RVLUtils.RVLModuleName, System.currentTimeMillis());
        rVLInfo.isStructured = true;
        rVLInfo.event = "unregisterExternalLog";
        rVLInfo.ext = "{\"log\":\"" + rVLLogInterface.getClass().getName() + "\",\"level\":\"" + logLevel.toString() + "\"}";
        log(rVLInfo);
    }

    public static void log(@NonNull RVLLevel rVLLevel, @NonNull String str, @Nullable String str2) {
        if (rVLLevel == null || rVLLevel.value > logLevel.value || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        RVLInfo rVLInfo = new RVLInfo(rVLLevel, str, System.currentTimeMillis());
        rVLInfo.ext = str2;
        log(rVLInfo);
    }

    public static RVLBuilder build(@NonNull RVLLevel rVLLevel, @NonNull String str) {
        return new RVLBuilder(rVLLevel, str);
    }

    public static void log(RVLInfo rVLInfo) {
        Iterator<RVLLogInterface> it = _registeredLogs.iterator();
        while (it.hasNext()) {
            it.next().log(rVLInfo);
        }
    }

    public static long nextUniqueID() {
        return _uniqueId.getAndIncrement();
    }

    public static String generateID(String str) {
        if (str == null || str.length() == 0) {
            str = "TRACE";
        }
        return str + "_" + nextUniqueID();
    }

    public static void setup(@Nullable Context context) {
        SoLoader.loadSO();
        if (context != null && contextRegistered.compareAndSet(false, true)) {
            Inspector.registerInfo("os", MUSConfig.ANDROID);
            Inspector.registerInfo("AppInfo", getAppInfo(context));
            try {
                String utdid = UTDevice.getUtdid(context);
                if (!TextUtils.isEmpty(utdid)) {
                    Inspector.registerInfo("UTDID", utdid);
                }
            } catch (Exception | NoClassDefFoundError unused) {
            }
            ChannelManager.setContext(context);
            RVLUtils.setContext(context);
        }
        if (serviceRegistered.compareAndSet(false, true)) {
            RVLOrange.setup();
            try {
                WVPluginManager.registerPlugin(RVLUtils.RVLModuleName, RVLWVPlugin.class);
            } catch (Exception | NoClassDefFoundError unused2) {
            }
        }
    }

    private static String getAppInfo(Context context) {
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationLabel(context.getApplicationInfo()).toString() + "/" + packageManager.getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "UnknownApp";
        }
    }

    @Deprecated
    public static void log(@NonNull String str, @Nullable String str2, @Nullable String str3) {
        RVLLogAPI.log(str, str2, str3);
    }

    @Deprecated
    public static void openRemote(RVLRemoteInfo rVLRemoteInfo, RVLRemoteConnectCallback rVLRemoteConnectCallback) {
        if (rVLRemoteInfo == null) {
            if (rVLRemoteConnectCallback != null) {
                rVLRemoteConnectCallback.finish(false, "Invalid parameter");
            }
        } else if (rVLRemoteInfo.getTrustServer()) {
            rVLRemoteConnectCallback.finish(false, "Not supported");
        } else {
            RVLLogAPI.openRemote(rVLRemoteInfo.getServer(), rVLRemoteInfo.getConnectId(), rVLRemoteConnectCallback);
        }
    }

    @Deprecated
    public static void closeRemote() {
        ChannelManager.closeRemote("user close");
    }
}
