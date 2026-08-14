package com.baidu.passbqt.http;

import android.annotation.TargetApi;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import java.net.HttpCookie;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SimpleTimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class PassHttpCookieUtil {

    /* JADX INFO: renamed from: a */
    public static final String f22058a = "PassHttpCookieUtil";

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public static void m18886a(Context context, HttpURLConnection httpURLConnection, PassHttpParamDTO passHttpParamDTO) {
        HttpCookie httpCookie;
        try {
            CookieSyncManager.createInstance(context);
            String cookie = CookieManager.getInstance().getCookie("https://" + new URI(passHttpParamDTO.f22059a).getHost());
            String str = f22058a;
            PassHttpUtils.m18893a(str, "asyncCookie" + passHttpParamDTO.f22064f);
            PassHttpUtils.m18893a(str, "webviewCookies" + cookie);
            if (!passHttpParamDTO.f22064f) {
                cookie = null;
            }
            List<HttpCookie> list = passHttpParamDTO.f22060b;
            if (!TextUtils.isEmpty(cookie) || (list != null && !list.isEmpty())) {
                String str2 = "";
                String[] strArrSplit = TextUtils.isEmpty(cookie) ? null : cookie.split(";");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (String str3 : strArrSplit) {
                        if (!TextUtils.isEmpty(str3)) {
                            List<HttpCookie> list2 = HttpCookie.parse(str3);
                            if (!list2.isEmpty() && (httpCookie = list2.get(0)) != null && !httpCookie.hasExpired()) {
                                if (list != null) {
                                    for (HttpCookie httpCookie2 : list) {
                                        if (httpCookie.getName().equals(httpCookie2.getName()) && m18888a(passHttpParamDTO.f22059a, httpCookie)) {
                                            httpCookie = httpCookie2;
                                        }
                                    }
                                }
                                if (!httpCookie.hasExpired()) {
                                    str2 = str2 + httpCookie.getName() + "=" + httpCookie.getValue() + ";";
                                }
                                PassHttpUtils.m18893a(f22058a, "httpCookie webview item name:" + httpCookie.getName() + ",value:" + httpCookie.getValue());
                            }
                        }
                    }
                }
                if (list != null) {
                    for (HttpCookie httpCookie3 : list) {
                        if (m18888a(passHttpParamDTO.f22059a, httpCookie3)) {
                            str2 = str2 + httpCookie3.getName() + "=" + httpCookie3.getValue() + ";";
                        }
                    }
                }
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                String strSubstring = str2.substring(0, str2.length() - 1);
                PassHttpUtils.m18893a(f22058a, "cookieStr" + strSubstring);
                httpURLConnection.setRequestProperty("Cookie", strSubstring);
            }
        } catch (Exception e) {
            PassHttpUtils.m18893a(f22058a, "asyncWebviewCookie2NA:" + e.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m18885a(String str, String str2, String str3, long j, boolean z) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd-MMM-yyyy HH:mm:ss 'GMT'", Locale.US);
        simpleDateFormat.setTimeZone(new SimpleTimeZone(0, "GMT"));
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("=");
        sb.append(str3);
        sb.append(";domain=");
        sb.append(str);
        sb.append(";path=/;expires=");
        sb.append(simpleDateFormat.format(calendar.getTime()));
        sb.append(";httponly");
        sb.append(z ? ";secure" : "");
        return sb.toString();
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: b */
    public static void m18890b(Context context, HttpURLConnection httpURLConnection, PassHttpParamDTO passHttpParamDTO) {
        Map<String, List<String>> headerFields;
        List<String> list;
        try {
            PassHttpUtils.m18893a(f22058a, "asyncCookie" + passHttpParamDTO.f22064f);
            if (passHttpParamDTO.f22064f && (headerFields = httpURLConnection.getHeaderFields()) != null && !headerFields.isEmpty() && (list = headerFields.get("Set-Cookie")) != null && !list.isEmpty()) {
                CookieSyncManager.createInstance(context);
                CookieManager cookieManager = CookieManager.getInstance();
                cookieManager.setAcceptCookie(true);
                if (cookieManager.acceptCookie()) {
                    for (String str : list) {
                        if (!TextUtils.isEmpty(str)) {
                            List<HttpCookie> list2 = HttpCookie.parse(str);
                            if (!list2.isEmpty()) {
                                HttpCookie httpCookie = list2.get(0);
                                if (m18888a(passHttpParamDTO.f22059a, httpCookie)) {
                                    String str2 = f22058a;
                                    Log.e(str2, "httpcookie:" + httpCookie.toString());
                                    String strM18885a = m18885a(httpCookie.getDomain(), httpCookie.getName(), httpCookie.getValue(), System.currentTimeMillis() + (httpCookie.getMaxAge() * 1000), httpCookie.getSecure());
                                    Log.e(str2, "httpcookie build:" + strM18885a);
                                    cookieManager.setCookie("https://" + httpCookie.getDomain(), strM18885a);
                                }
                            }
                        }
                    }
                    cookieManager.flush();
                }
            }
        } catch (Exception e) {
            PassHttpUtils.m18893a(f22058a, "asyncNaCookie2Webview:" + e.toString());
        }
    }

    @TargetApi(9)
    /* JADX INFO: renamed from: a */
    public static boolean m18888a(String str, HttpCookie httpCookie) {
        try {
            URL url = new URL(str);
            if (!httpCookie.getDiscard() && !httpCookie.hasExpired() && m18887a(url.getHost(), httpCookie.getDomain()) && m18891b(url.getPath(), httpCookie.getPath())) {
                if (m18889a(str, httpCookie.getSecure())) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18889a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return !z || str.startsWith("https://");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m18887a(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        return (str.endsWith(str2) && str.charAt((str.length() - str2.length()) - 1) == '.' && !PassHttpUtils.m18894b(str)) || str.endsWith(str2) || str2.startsWith(".") || !PassHttpUtils.m18894b(str);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m18891b(String str, String str2) {
        if (str.equals(str2)) {
            return true;
        }
        if (str.startsWith(str2)) {
            return str2.endsWith("/") || str.charAt(str2.length()) == '/';
        }
        return false;
    }
}
