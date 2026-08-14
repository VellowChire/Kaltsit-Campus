package com.kwad.sdk.core.p1100a;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.core.p1116f.C15040c;
import com.kwad.sdk.liteapi.encrypt.LiteKsSig1Util;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.kwad.sdk.core.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C14540f {
    /* JADX INFO: renamed from: a */
    public static void m67047a(String str, Map<String, String> map, String str2) {
        map.put(LiteKsSig1Util.PARAM_SIGNATURE, m67048eG(generateInputString(str, str2)));
    }

    private static String generateInputString(String str, String str2) {
        Uri uri = Uri.parse(str);
        return uri.getPath() + "&" + getSortedQuery(uri.getQuery()) + "&" + str2;
    }

    private static String getSortedQuery(String str) {
        if (TextUtils.isEmpty(str)) {
            return emptyIfNull(str);
        }
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        return TextUtils.join("&", strArrSplit);
    }

    private static String emptyIfNull(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: eG */
    private static String m67048eG(String str) {
        Context context = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getContext();
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                String strDoSign = C15040c.doSign(context, str);
                return strDoSign == null ? "" : strDoSign;
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
        return "";
    }
}
