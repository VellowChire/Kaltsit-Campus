package com.taobao.analysis.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.util.Utils;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.login4android.session.SessionManager;

/* JADX INFO: loaded from: classes6.dex */
public class NetAnalyUtils {
    public static volatile Context context = null;
    public static int curNetType = 0;
    public static boolean isLogger = false;
    public static String sMainProcess;

    @TargetApi(3)
    public static void checkNetworkStatus() {
        if (context == null) {
            return;
        }
        try {
            curNetType = parseNetworkStatus();
        } catch (Exception unused) {
        }
    }

    public static int parseNetworkStatus() {
        NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (status.isWifi()) {
            return 1;
        }
        if (status.isMobile()) {
            String type = status.getType();
            type.hashCode();
            switch (type) {
                case "2G":
                    return 2;
                case "3G":
                    return 3;
                case "4G":
                    return 4;
                case "5G":
                    return 5;
            }
        }
        return 0;
    }

    public static String[] splitRefer(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.split("_");
    }

    public static String convertUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("//")) {
                str = "http:" + str;
            }
            try {
                int iIndexOf = str.indexOf("?");
                if (iIndexOf != -1) {
                    str = str.substring(0, iIndexOf);
                } else {
                    int iIndexOf2 = str.indexOf("#");
                    if (iIndexOf2 != -1) {
                        str = str.substring(0, iIndexOf2);
                    }
                }
                return str;
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static boolean isMainProcess() {
        try {
            sMainProcess = Utils.getMainProcessName(context);
            String processName = SceneIdentifier.getProcessName();
            if (TextUtils.isEmpty(sMainProcess) || TextUtils.isEmpty(processName)) {
                return true;
            }
            return processName.equalsIgnoreCase(sMainProcess);
        } catch (Throwable unused) {
            return true;
        }
    }

    public static boolean isChannelProcess() {
        return GlobalAppRuntimeInfo.getCurrentProcess().contains(SessionManager.CHANNEL_PROCESS);
    }

    public static String getMainProcess() {
        if (TextUtils.isEmpty(sMainProcess)) {
            sMainProcess = Utils.getMainProcessName(context);
        }
        return sMainProcess;
    }

    public static Context getContext() {
        if (context != null) {
            return context;
        }
        context = GlobalAppRuntimeInfo.getContext();
        if (context == null) {
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Object objInvoke = cls.getMethod("currentActivityThread", new Class[0]).invoke(cls, new Object[0]);
                context = (Context) objInvoke.getClass().getMethod("getApplication", new Class[0]).invoke(objInvoke, new Object[0]);
            } catch (Exception unused) {
            }
        }
        return context;
    }
}
