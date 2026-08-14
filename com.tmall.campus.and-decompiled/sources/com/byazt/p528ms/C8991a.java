package com.byazt.p528ms;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ms.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1704, 63})
public class C8991a {
    /* JADX INFO: renamed from: vf */
    public static long m42079vf(JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return 0L;
        }
        try {
            return Long.valueOf(jSONObject.optString(str)).longValue();
        } catch (NumberFormatException unused) {
            return 0L;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42084vf(C8187vf c8187vf, String str) {
        if (c8187vf == null || c8187vf.m37116vf("apk_update_handler_enable", 1) != 1) {
            return false;
        }
        return "application/ttpatch".equals(str);
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m42082vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject != null && jSONObject2 != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
            } catch (JSONException e) {
                C8826qa.m41139vf(e);
            }
        }
        return jSONObject2;
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static JSONObject m42081vf(JSONObject jSONObject) {
        return m42082vf(jSONObject, new JSONObject());
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public static JSONObject m42083vf(JSONObject... jSONObjectArr) {
        JSONObject jSONObject = new JSONObject();
        if (jSONObjectArr != null && jSONObjectArr.length != 0) {
            for (JSONObject jSONObject2 : jSONObjectArr) {
                if (jSONObject2 != null) {
                    m42082vf(jSONObject2, jSONObject);
                }
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static String m42080vf(String... strArr) {
        for (String str : strArr) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "";
    }
}
