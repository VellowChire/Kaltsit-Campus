package com.kwad.sdk.core.videocache.p1129a;

import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.utils.C15559an;
import com.meizu.cloud.pushsdk.notification.model.AppIconSetting;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15184f implements InterfaceC15181c {
    @Override // com.kwad.sdk.core.videocache.p1129a.InterfaceC15181c
    public final String generate(String str) {
        String strM69345fF = m69345fF(str);
        String extension = getExtension(strM69345fF);
        String strMd5 = C15559an.md5(strM69345fF);
        if (TextUtils.isEmpty(extension)) {
            return strMd5;
        }
        return strMd5 + "." + extension;
    }

    private static String getExtension(String str) {
        int iLastIndexOf = str.lastIndexOf(46);
        int iLastIndexOf2 = str.lastIndexOf(47);
        if (iLastIndexOf != -1 && iLastIndexOf > iLastIndexOf2 && iLastIndexOf + 6 > str.length()) {
            return str.substring(iLastIndexOf + 1, str.length());
        }
        return "";
    }

    /* JADX INFO: renamed from: fF */
    private static String m69345fF(String str) {
        if (!str.startsWith("http://") && !str.startsWith("https://")) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (uri.getHost() == null || !uri.getHost().endsWith(".yximgs.com")) {
            return str;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        HashMap map = new HashMap();
        if (uri.isHierarchical()) {
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            for (String str2 : queryParameterNames) {
                map.put(str2, uri.getQueryParameter(str2));
            }
            builderBuildUpon.clearQuery();
            for (String str3 : queryParameterNames) {
                if (!"tag".equals(str3) && !AppIconSetting.DEFAULT_LARGE_ICON.equals(str3) && str3 != null) {
                    builderBuildUpon.appendQueryParameter(str3, (String) map.get(str3));
                }
            }
        }
        return builderBuildUpon.toString();
    }
}
