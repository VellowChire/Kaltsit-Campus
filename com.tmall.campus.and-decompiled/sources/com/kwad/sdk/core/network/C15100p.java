package com.kwad.sdk.core.network;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15554ai;
import java.net.HttpURLConnection;
import java.net.URLEncoder;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.p */
/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class C15100p {
    private static String aTX = "";
    private static String aTY = "";

    /* JADX INFO: renamed from: Mh */
    public static String m68670Mh() {
        try {
            if (!TextUtils.isEmpty(aTX)) {
                return aTX;
            }
            String property = System.getProperty("http.agent");
            aTX = property;
            if (TextUtils.isEmpty(property)) {
                return aTX;
            }
            StringBuffer stringBuffer = new StringBuffer();
            int length = aTX.length();
            for (int i = 0; i < length; i++) {
                char cCharAt = aTX.charAt(i);
                if (cCharAt <= 31 || cCharAt >= 127) {
                    stringBuffer.append(String.format("\\u%04x", Integer.valueOf(cCharAt)));
                } else {
                    stringBuffer.append(cCharAt);
                }
            }
            String string = stringBuffer.toString();
            aTX = string;
            return string;
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String getDefaultUserAgent() {
        return m68670Mh() + "-ksad-android-5.4.10.2";
    }

    public static String getUserAgent() {
        String userAgent = ((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).getUserAgent();
        return TextUtils.isEmpty(userAgent) ? getDefaultUserAgent() : userAgent;
    }

    /* JADX INFO: renamed from: Mi */
    public static String m68671Mi() {
        String strM70939dv;
        if (!TextUtils.isEmpty(aTY)) {
            return aTY;
        }
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context == null) {
            return "";
        }
        try {
            strM70939dv = C15554ai.m70939dv(context);
            aTY = strM70939dv;
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(strM70939dv)) {
            return aTY;
        }
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        aTY = defaultUserAgent;
        String strEncode = URLEncoder.encode(defaultUserAgent, "UTF-8");
        aTY = strEncode;
        C15554ai.m70913ar(context, strEncode);
        return aTY;
    }

    /* JADX INFO: renamed from: b */
    public static void m68672b(HttpURLConnection httpURLConnection) {
        httpURLConnection.setRequestProperty(RequestParamsUtils.USER_AGENT_KEY, getUserAgent());
        httpURLConnection.setRequestProperty("BrowserUa", m68671Mi());
        httpURLConnection.setRequestProperty("SystemUa", m68670Mh());
    }
}
