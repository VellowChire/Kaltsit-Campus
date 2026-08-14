package com.kwai.adclient.kscommerciallogger;

import android.text.TextUtils;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwai.adclient.kscommerciallogger.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15672b {
    private static final String[] bup = {"cache_limit", "cache_num", "segment_name_top1", "segment_count_top1"};

    /* JADX INFO: renamed from: A */
    public static String m71610A(JSONObject jSONObject) {
        if (jSONObject == null) {
            return "";
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: iJ */
    public static boolean m71611iJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return Pattern.matches("^[a-z][a-z0-9]*(_{1}[a-z0-9]+)+$", str);
    }
}
