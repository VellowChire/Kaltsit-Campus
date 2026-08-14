package com.anythink.core.common;

import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.p215e.C5273l;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.e */
/* JADX INFO: loaded from: classes2.dex */
public class C4572e {

    /* JADX INFO: renamed from: a */
    public static String f11893a = "e";

    /* JADX INFO: renamed from: b */
    public static final String f11894b = "cp_event_callback_info";

    /* JADX INFO: renamed from: c */
    public static final String f11895c = "type_start_load";

    /* JADX INFO: renamed from: a */
    private static JSONObject m8370a(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(C5273l.a.f18651T, str);
                jSONObject.put("request_id", str2);
                return jSONObject;
            } catch (Throwable unused) {
                return jSONObject;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m8372a(Object obj, String str, String str2, String str3) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Map) {
                Map map = (Map) obj;
                JSONObject jSONObjectM8370a = m8370a(str2, str3);
                if (jSONObjectM8370a != null) {
                    map.put(str, jSONObjectM8370a);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m8371a(Object obj, String str, C4672n c4672n) {
        if (c4672n == null) {
            return;
        }
        c4672n.m9532aO();
        m8372a(obj, str, c4672n.m9525aH(), c4672n.m9533aP());
    }

    /* JADX INFO: renamed from: a */
    public static void m8373a(Map<String, Object> map, String str, String str2, String str3) {
        if (map == null) {
            return;
        }
        m8372a(map.get(f11894b), str, str2, str3);
    }
}
