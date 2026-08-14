package android.taobao.windvane;

import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.webkit.CookieManager;

/* JADX INFO: loaded from: classes.dex */
public class WVCookieManager {
    public static String getCookie(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String cookie = CookieManager.getInstance().getCookie(str);
        TaoLog.m19e("WVCookieManager", "getCookie url=" + str + ",cookieStr=" + cookie);
        return cookie;
    }

    public static void setCookie(String str, String str2) {
        if (TextUtils.isEmpty(str) || str2 == null) {
            return;
        }
        TaoLog.m19e("WVCookieManager", "setCookie url=" + str + ",cookieStr=" + str2);
        if (!CookieManager.getInstance().acceptCookie()) {
            CookieManager.getInstance().setAcceptCookie(true);
        }
        CookieManager.getInstance().setCookie(str, str2);
    }
}
