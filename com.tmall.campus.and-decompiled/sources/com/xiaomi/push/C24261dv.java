package com.xiaomi.push;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.anythink.core.common.p119f.C4576a;
import com.varbto.utils.api.UtilConst;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.xiaomi.push.dv */
/* JADX INFO: loaded from: classes8.dex */
public class C24261dv {
    /* JADX INFO: renamed from: a */
    public static Uri m84646a(String str, String str2) {
        return Uri.parse("content://" + str).buildUpon().appendPath(str2).build();
    }

    /* JADX INFO: renamed from: a */
    public static String m84647a(String str) {
        return Base64.encodeToString(C24204bn.m84202a(str), 2);
    }

    /* JADX INFO: renamed from: a */
    public static String m84648a(HashMap<String, String> map) {
        if (map == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (String str : map.keySet()) {
                jSONObject.put(str, map.get(str));
            }
        } catch (JSONException e) {
            AbstractC24090b.m83713a(e);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: b */
    public static String m84649b(String str) {
        return C24204bn.m84198a(Base64.decode(str, 2));
    }

    /* JADX INFO: renamed from: b */
    public static String m84650b(HashMap<String, String> map) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.put(C4576a.a.f11990b, map.get(C4576a.a.f11990b) + "");
            map2.put("description", map.get("description") + "");
            String str = map.get("awake_info");
            if (!TextUtils.isEmpty(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    map2.put("__planId__", String.valueOf(jSONObject.opt("__planId__")));
                    map2.put("flow_id", String.valueOf(jSONObject.opt("flow_id")));
                    map2.put("jobkey", String.valueOf(jSONObject.opt("jobkey")));
                    map2.put("msg_id", String.valueOf(jSONObject.opt("msg_id")));
                    map2.put("A", String.valueOf(jSONObject.opt("awake_app")));
                    map2.put(UtilConst.CRASH_CAT_B, String.valueOf(jSONObject.opt("awakened_app")));
                    map2.put("module", String.valueOf(jSONObject.opt("awake_type")));
                } catch (JSONException e) {
                    AbstractC24090b.m83713a(e);
                }
            }
        }
        return m84648a((HashMap<String, String>) map2);
    }
}
