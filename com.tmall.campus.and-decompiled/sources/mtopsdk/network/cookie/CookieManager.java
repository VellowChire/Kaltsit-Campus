package mtopsdk.network.cookie;

import android.content.Context;
import android.webkit.CookieSyncManager;
import mtopsdk.common.util.TBSdkLog;

/* JADX INFO: loaded from: classes8.dex */
public class CookieManager {
    public static final String TAG = "mtopsdk.CookieManager";
    private static volatile boolean isSetup = false;
    public static android.webkit.CookieManager webkitCookMgr;

    public static synchronized void setup(Context context) {
        if (!isSetup && context != null) {
            CookieSyncManager.createInstance(context);
            android.webkit.CookieManager cookieManager = android.webkit.CookieManager.getInstance();
            webkitCookMgr = cookieManager;
            cookieManager.setAcceptCookie(true);
            webkitCookMgr.removeExpiredCookie();
            isSetup = true;
        }
    }

    public static synchronized void setCookie(String str, String str2) {
        if (isSetup) {
            try {
                webkitCookMgr.setCookie(str, str2);
                CookieSyncManager.getInstance().sync();
            } catch (Throwable th) {
                TBSdkLog.m86613e(TAG, "set cookie failed. url=" + str + " cookies=" + str2, th);
            }
        }
    }

    public static synchronized String getCookie(String str) {
        String cookie = null;
        if (!isSetup) {
            return null;
        }
        try {
            cookie = webkitCookMgr.getCookie(str);
        } catch (Throwable th) {
            TBSdkLog.m86613e(TAG, "get cookie failed. url=" + str, th);
        }
        return cookie;
    }
}
