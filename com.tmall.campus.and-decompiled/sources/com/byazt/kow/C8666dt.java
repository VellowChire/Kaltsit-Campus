package com.byazt.kow;

import android.text.TextUtils;
import com.byazt.p271az.C7088k;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.sql.C9992vf;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kow.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1068, 71})
public class C8666dt {
    /* JADX INFO: renamed from: vf */
    public static boolean m40106vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    String strOptString = jSONObject.optString("name", null);
                    if (TextUtils.equals(strOptString, "ec_reward_gold") || TextUtils.equals(strOptString, "reward_gold") || TextUtils.equals(strOptString, "auth_reward_gold")) {
                        return false;
                    }
                }
            }
            return true;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m40105vf(C7088k c7088k) {
        JSONObject jSONObjectM48240i;
        C9992vf c9992vfM28290ls = c7088k.m28290ls();
        return (c9992vfM28290ls == null || (jSONObjectM48240i = c9992vfM28290ls.m48240i()) == null || jSONObjectM48240i.optBoolean("landing_type", false)) ? false : true;
    }
}
