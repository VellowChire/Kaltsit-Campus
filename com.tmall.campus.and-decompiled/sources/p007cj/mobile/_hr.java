package p007cj.mobile;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import p007cj.mobile.adsdk.lib.utils.C1973_a;

/* JADX INFO: loaded from: classes.dex */
public final class _hr {
    /* JADX INFO: renamed from: _a */
    public static String m757_a(C1522_f c1522_f) {
        return c1522_f != null ? c1522_f.f914_w : "";
    }

    /* JADX INFO: renamed from: _a */
    public static String m758_a(String str, HashMap map) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!str.contains("?")) {
            str = str + "?";
        }
        if (str.endsWith("&")) {
            str = str.substring(0, str.length() - 1);
        }
        StringBuilder sb = new StringBuilder(str);
        for (Map.Entry entry : map.entrySet()) {
            sb.append("&");
            sb.append((String) entry.getKey());
            sb.append("=");
            sb.append(C1973_a.m1218_b((String) entry.getValue()));
        }
        return sb.toString();
    }
}
