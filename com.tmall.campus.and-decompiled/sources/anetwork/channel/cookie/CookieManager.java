package anetwork.channel.cookie;

import android.content.Context;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.PublicErrorStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anetwork.channel.config.NetworkConfigCenter;
import anetwork.channel.http.NetworkSdkSetting;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.net.CookieHandler;
import java.net.CookieStore;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class CookieManager {
    public static boolean isCookieValid = true;
    public static volatile boolean isSetup = false;
    public static android.webkit.CookieManager webkitCookMgr;
    public static AtomicInteger cookieRetryTime = new AtomicInteger(0);
    public static volatile boolean isSuccess = false;

    public static void setup(final Context context) {
        final PublicErrorStatistic publicErrorStatistic = new PublicErrorStatistic("cookie_setup");
        publicErrorStatistic.startStackTrace = getStackTrace();
        if (AwcnConfig.isLaunchOptV2Opened()) {
            ALog.m356e("anet.CookieManager", "Cookie Manager setup async!", null, new Object[0]);
            ThreadPoolExecutorFactory.submitPriorityTask(new Runnable() { // from class: anetwork.channel.cookie.CookieManager.1
                @Override // java.lang.Runnable
                public void run() {
                    CookieManager.doSetupTask(context, publicErrorStatistic);
                }
            }, ThreadPoolExecutorFactory.Priority.NORMAL);
        } else {
            ALog.m356e("anet.CookieManager", "Cookie Manager setup sync!", null, new Object[0]);
            doSetupTask(context, publicErrorStatistic);
        }
    }

    public static synchronized void doSetupTask(Context context, PublicErrorStatistic publicErrorStatistic) {
        try {
            boolean zIsAllowCookieOpened = AwcnConfig.isAllowCookieOpened();
            ALog.m356e("anet.CookieManager", "Cookie Manager doSetupTask! isAllowCookieOpened = " + zIsAllowCookieOpened, null, "isSetup", Boolean.valueOf(isSetup), "isSuccess", Boolean.valueOf(isSuccess), "cookieRetryTime", Integer.valueOf(cookieRetryTime.get()));
            if (zIsAllowCookieOpened || !isSetup) {
                if (!zIsAllowCookieOpened || isSuccess || cookieRetryTime.get() <= AwcnConfig.getCookieRetryTime()) {
                    if (NetworkConfigCenter.isCookieDisable()) {
                        ALog.m356e("anet.CookieManager", "cookie manager disable.", null, new Object[0]);
                        isSetup = true;
                        isCookieValid = false;
                        isSuccess = true;
                        return;
                    }
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
                        webkitCookMgr = cookieManager;
                        cookieManager.setAcceptCookie(true);
                        if (AwcnConfig.isCookieOptEnable()) {
                            CookieHandler.setDefault(new NetworkCookieHandler(webkitCookMgr));
                        }
                        isSuccess = true;
                        isCookieValid = true;
                        ALog.m356e("anet.CookieManager", "Cookie Manager doSetupTask.", null, "cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis), "isCookieOptEnable", Boolean.valueOf(AwcnConfig.isCookieOptEnable()));
                        GlobalAppRuntimeInfo.onProperty("network_cookie_init", publicErrorStatistic == null ? "" : publicErrorStatistic.url);
                    } catch (Throwable th) {
                        isSuccess = false;
                        isCookieValid = false;
                        ALog.m355e("anet.CookieManager", "Cookie Manager doSetupTask failed!!!", null, th, new Object[0]);
                        if (publicErrorStatistic == null) {
                            try {
                                publicErrorStatistic = new PublicErrorStatistic("cookie_fail");
                            } catch (Throwable th2) {
                                ALog.m355e("anet.CookieManager", "Cookie Manager  PublicErrorStatistic fail! t=" + th2.toString(), null, th, new Object[0]);
                            }
                        }
                        publicErrorStatistic.errorMsg = th.toString();
                        publicErrorStatistic.errorStackTrace = getStackTrace();
                        AppMonitor.getInstance().commitStat(publicErrorStatistic);
                        ALog.m356e("anet.CookieManager", "Cookie Manager doSetupTask failed!!! commitStat ps=" + publicErrorStatistic.toString(), null, new Object[0]);
                    }
                    if (zIsAllowCookieOpened) {
                        cookieRetryTime.incrementAndGet();
                    }
                    isSetup = true;
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    public static String getStackTrace() {
        String str = "";
        try {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            if (stackTrace == null) {
                return "";
            }
            for (int i = 0; i < stackTrace.length; i++) {
                StackTraceElement stackTraceElement = stackTrace[i];
                if (stackTraceElement != null && i < 25) {
                    str = str + " [" + i + "] " + stackTraceElement.getClassName() + TextNode.PADDING_TEXT + stackTraceElement.getMethodName() + TextNode.PADDING_TEXT + stackTraceElement.getLineNumber();
                }
            }
        } catch (Throwable th) {
            ALog.m356e("anet.CookieManager", "Cookie Manager  getStackTrace fail! t=" + th.toString(), null, new Object[0]);
        }
        return str;
    }

    public static boolean checkSetup() {
        return checkSetup("");
    }

    public static boolean checkSetup(String str) {
        boolean zIsAllowCookieOpened = AwcnConfig.isAllowCookieOpened();
        Context context = NetworkSdkSetting.getContext();
        String str2 = "Cookie Manager checkSetup! isAllowCookieOpened = " + zIsAllowCookieOpened;
        Object[] objArr = new Object[6];
        objArr[0] = "isSetup";
        objArr[1] = Boolean.valueOf(isSetup);
        objArr[2] = "isSuccess";
        objArr[3] = Boolean.valueOf(isSuccess);
        objArr[4] = "isContextNotNull";
        objArr[5] = Boolean.valueOf(context != null);
        ALog.m356e("anet.CookieManager", str2, null, objArr);
        if (((!zIsAllowCookieOpened && !isSetup) || (zIsAllowCookieOpened && !isSuccess)) && context != null) {
            ALog.m356e("anet.CookieManager", "Cookie Manager checkSetup!", null, new Object[0]);
            PublicErrorStatistic publicErrorStatistic = new PublicErrorStatistic("cookie_checkSetup");
            publicErrorStatistic.url = str;
            doSetupTask(NetworkSdkSetting.getContext(), publicErrorStatistic);
        }
        return isSetup;
    }

    public static synchronized void setCookie(String str, String str2) {
        if (checkSetup() && isCookieValid) {
            try {
                webkitCookMgr.setCookie(str, str2);
                webkitCookMgr.flush();
            } catch (Throwable th) {
                ALog.m355e("anet.CookieManager", "set cookie failed.", null, th, "url", str, "cookies", str2);
            }
        }
    }

    public static void setCookie(String str, String str2, Map<String, List<String>> map) {
        if (str2 == null || map == null) {
            return;
        }
        try {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                String key = entry.getKey();
                if (key != null && (key.equalsIgnoreCase("Set-Cookie") || key.equalsIgnoreCase("Set-Cookie2"))) {
                    for (String str3 : entry.getValue()) {
                        setCookie(str2, str3);
                        if (AwcnConfig.isHostInCookiePrintLogWhiteList(str)) {
                            ALog.m356e("anet.CookieManager", "[cookie] " + key, null, "url", str2, "cookies", str3);
                        }
                    }
                }
            }
        } catch (Exception e) {
            ALog.m355e("anet.CookieManager", "set cookie failed", null, e, "url", str2, "\nheaders", map);
        }
    }

    public static synchronized String getCookie(String str) {
        String cookie = null;
        if (!checkSetup() || !isCookieValid) {
            return null;
        }
        try {
            cookie = webkitCookMgr.getCookie(str);
        } catch (Throwable th) {
            ALog.m355e("anet.CookieManager", "get cookie failed. url=" + str, null, th, new Object[0]);
        }
        return cookie;
    }

    public static void printLog(String str, String str2, String str3, String str4) {
        CookieStore cookieStore;
        try {
            ALog.m356e("anet.CookieManager", "[cookie] get " + str, str2, "url", str4, "cookies", str3);
            java.net.CookieManager cookieManager = (java.net.CookieManager) CookieHandler.getDefault();
            if (cookieManager == null || (cookieStore = cookieManager.getCookieStore()) == null) {
                return;
            }
            ALog.m356e("anet.CookieManager", "[cookie] get " + str, str2, "url", str4, "cookieClass", cookieStore.getClass().toString());
        } catch (Throwable th) {
            ALog.m356e("anet.CookieManager", "[cookie] get error " + str, str2, "url", str4, "cookies", str3, "error", th);
        }
    }

    public static void commitStat(String str, String str2, String str3, String str4, long j, long j2) {
        try {
            AppMonitor.getInstance().commitStat(new PublicErrorStatistic("custom_cookie", str, str4, str3, j, j2));
        } catch (Throwable th) {
            ALog.m356e("anet.CookieManager", "[cookie] get error ", str2, "url", str, "cookies", str3, "error", th);
        }
    }
}
