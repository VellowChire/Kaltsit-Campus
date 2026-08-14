package com.kwad.components.core.p1037t;

import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15321c;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.t.u */
/* JADX INFO: loaded from: classes5.dex */
public final class C13978u {
    @NonNull
    /* JADX INFO: renamed from: a */
    public static Map<String, String> m64751a(@NonNull Uri uri) {
        HashMap map = new HashMap();
        Set<String> setM64752b = m64752b(uri);
        if (!C15321c.m69821b(setM64752b)) {
            for (String str : setM64752b) {
                if (!TextUtils.isEmpty(str)) {
                    String strM64749a = m64749a(uri, str);
                    if (!TextUtils.isEmpty(strM64749a)) {
                        map.put(str, strM64749a);
                    }
                }
            }
        }
        return map;
    }

    /* JADX INFO: renamed from: b */
    private static Set<String> m64752b(Uri uri) {
        try {
            return uri.getQueryParameterNames();
        } catch (Throwable th) {
            C14994c.m68250e("SafetyUriUtil", "getQueryParameterNamesFromUri", th);
            th.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m64749a(Uri uri, String str) {
        return m64750a(uri, str, null);
    }

    /* JADX INFO: renamed from: a */
    public static String m64750a(Uri uri, String str, String str2) {
        try {
            String queryParameter = uri.getQueryParameter(str);
            return TextUtils.isEmpty(queryParameter) ? str2 : queryParameter;
        } catch (Throwable th) {
            C14994c.m68250e("SafetyUriUtil", "getQueryParameterFromUri", th);
            th.printStackTrace();
            return str2;
        }
    }
}
