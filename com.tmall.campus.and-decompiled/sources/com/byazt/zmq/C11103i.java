package com.byazt.zmq;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zmq.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1289, 73})
public class C11103i {

    /* JADX INFO: renamed from: a */
    public Map<String, JSONObject> f50881a;

    /* JADX INFO: renamed from: vf */
    public int f50882vf;

    /* JADX INFO: renamed from: vf */
    public boolean m54144vf() {
        int i = this.f50882vf;
        return i > 20000 && i < 100000;
    }

    /* JADX INFO: renamed from: vf */
    public static C11103i m54142vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int iOptInt = jSONObject.optInt("code");
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("result");
        HashMap map = new HashMap();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("id", "");
                    String strOptString2 = jSONObjectOptJSONObject.optString("req_id", "");
                    if (!TextUtils.isEmpty(m54143vf(strOptString, strOptString2))) {
                        map.put(m54143vf(strOptString, strOptString2), jSONObjectOptJSONObject);
                    }
                }
            }
        }
        C11103i c11103i = new C11103i();
        c11103i.f50881a = map;
        c11103i.f50882vf = iOptInt;
        return c11103i;
    }

    /* JADX INFO: renamed from: vf */
    public static String m54143vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2 + "_" + str;
    }
}
