package com.baidu.oauth.sdkbqt.auth;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.baidu.oauth.sdkbqt.p233a.C5831c;
import com.baidu.oauth.sdkbqt.p233a.C5832d;
import com.baidu.oauth.sdkbqt.p233a.C5835h;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.oauth.sdkbqt.auth.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5837a {
    /* JADX INFO: renamed from: a */
    public String m18758a(Context context) {
        return m18759a(context, C5831c.m18727g(), "BDUSS");
    }

    /* JADX INFO: renamed from: a */
    public boolean m18762a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                HashMap<String, String> map = new HashMap<>(3);
                for (String str2 : C5831c.m18726d()) {
                    map.put("https://" + str2, m18760a(str2, str));
                }
                m18761a(context, map);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final String m18760a(String str, String str2) {
        return "cuid=" + str2 + ";domain=" + str + ";path=/;httponly";
    }

    /* JADX INFO: renamed from: a */
    public final void m18761a(Context context, HashMap<String, String> map) {
        C5835h.m18741a((Object) context, "context is null");
        if (map == null || map.size() == 0) {
            return;
        }
        CookieSyncManager.createInstance(context);
        CookieManager cookieManager = CookieManager.getInstance();
        cookieManager.setAcceptCookie(true);
        for (String str : map.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(map.get(str))) {
                cookieManager.setCookie(str, map.get(str));
            }
        }
        cookieManager.flush();
    }

    /* JADX INFO: renamed from: a */
    public final String m18759a(Context context, String str, String str2) {
        try {
            CookieSyncManager.createInstance(context);
            String cookie = CookieManager.getInstance().getCookie(str);
            if (TextUtils.isEmpty(cookie)) {
                return "";
            }
            for (String str3 : cookie.split(";")) {
                String strTrim = str3.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    String[] strArrSplit = strTrim.split("=");
                    if (strArrSplit.length == 2 && strArrSplit[0].equals(str2)) {
                        return strArrSplit[1];
                    }
                }
            }
            return "";
        } catch (Throwable th) {
            C5832d.m18730a(th);
            return "";
        }
    }
}
