package com.byazt.p559ob;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.anythink.core.common.p119f.C4590o;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p551nt.C9245tn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ob.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 103, 63})
public class C9270a {

    /* JADX INFO: renamed from: a */
    public final Map<String, Float> f41169a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: t */
    public final Map<String, C9271dt> f41170t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public int f41171vf;

    public C9270a(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null) {
            this.f41171vf = jSONObject.optInt("lt_days");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("estimate");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.f41169a.put(next, Float.valueOf((float) jSONObjectOptJSONObject.optDouble(next)));
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("rule_excs");
            if (jSONObjectOptJSONObject2 == null || jSONObjectOptJSONObject2.length() == 0) {
                return;
            }
            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
            while (itKeys2.hasNext()) {
                String next2 = itKeys2.next();
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject(next2);
                if (jSONObjectOptJSONObject3 != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray("prime_rits")) != null && jSONArrayOptJSONArray.length() > 0) {
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        String strOptString = jSONArrayOptJSONArray.optString(i);
                        this.f41170t.put(strOptString, new C9271dt(next2, strOptString, jSONObjectOptJSONObject3));
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m43805vf(String str, @NonNull C9245tn c9245tn) {
        C9272i c9272i;
        if (!C8155a.m36855a().m41542yq() || str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        float fM43803vf = m43803vf(str);
        C9271dt c9271dt = this.f41170t.get(str);
        if (c9271dt != null) {
            Map<String, C9272i> mapM43808i = c9271dt.m43808i();
            String[] strArrM43809t = c9271dt.m43809t();
            if (mapM43808i != null && !mapM43808i.isEmpty() && strArrM43809t != null && strArrM43809t.length > 0) {
                for (String str2 : strArrM43809t) {
                    if (!TextUtils.isEmpty(str2) && (c9272i = mapM43808i.get(str2)) != null) {
                        try {
                            jSONObject.putOpt(str2, Integer.valueOf(c9272i.m43811vf(fM43803vf)));
                        } catch (Exception e) {
                            C8651a.m40003dt("", "calculateRangeByScore计算异常：(tableName：" + str2 + ",primeRit:" + str + "），" + e.getMessage());
                        }
                    }
                }
            }
        }
        c9245tn.put(MediationConstant.KEY_GM_POLICY, jSONObject);
        c9245tn.put("adl_scr", Float.valueOf(fM43803vf));
        C8157vf.m36867l().m36919vf(str, fM43803vf);
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public float m43803vf(String str) {
        C9271dt c9271dt = this.f41170t.get(str);
        float fM43800vf = -1.0f;
        if (c9271dt != null) {
            Map<String, Float> mapM43806a = c9271dt.m43806a();
            String strM43807dt = c9271dt.m43807dt();
            if (mapM43806a != null) {
                if (mapM43806a.containsKey("lt_x_times")) {
                    Float f = mapM43806a.get("lt_x_times");
                    int iM43813a = C9274vf.m43813a();
                    if (f != null) {
                        fM43800vf = m43800vf(strM43807dt, f.floatValue() * iM43813a, -1.0f);
                    }
                }
                if (mapM43806a.containsKey("active_duration")) {
                    Float f2 = mapM43806a.get("active_duration");
                    long jM43834w = C9274vf.m43834w();
                    if (f2 != null) {
                        fM43800vf = m43800vf(strM43807dt, f2.floatValue() * jM43834w, fM43800vf);
                    }
                }
                if (mapM43806a.containsKey("active_count")) {
                    Float f3 = mapM43806a.get("active_count");
                    int iM43816dt = C9274vf.m43816dt();
                    if (f3 != null) {
                        fM43800vf = m43800vf(strM43807dt, f3.floatValue() * iM43816dt, fM43800vf);
                    }
                }
                if (mapM43806a.containsKey("show_period")) {
                    Float f4 = mapM43806a.get("show_period");
                    long jM43835y = C9274vf.m43835y(str);
                    if (f4 != null) {
                        fM43800vf = m43800vf(strM43807dt, f4.floatValue() * jM43835y, fM43800vf);
                    }
                }
                if (mapM43806a.containsKey("show_count")) {
                    Float f5 = mapM43806a.get("show_count");
                    int iM43817dt = C9274vf.m43817dt(str);
                    if (f5 != null) {
                        fM43800vf = m43800vf(strM43807dt, f5.floatValue() * iM43817dt, fM43800vf);
                    }
                }
                if (mapM43806a.containsKey("dislike_count")) {
                    Float f6 = mapM43806a.get("dislike_count");
                    int iM43814a = C9274vf.m43814a(str);
                    if (f6 != null) {
                        fM43800vf = m43800vf(strM43807dt, f6.floatValue() * iM43814a, fM43800vf);
                    }
                }
                if (mapM43806a.containsKey(C4590o.a.f12152e)) {
                    Float f7 = mapM43806a.get(C4590o.a.f12152e);
                    int iM43833w = C9274vf.m43833w(str);
                    if (f7 != null) {
                        fM43800vf = m43800vf(strM43807dt, f7.floatValue() * iM43833w, fM43800vf);
                    }
                }
                if (mapM43806a.containsKey("install_days")) {
                    Float f8 = mapM43806a.get("install_days");
                    int iM43819i = C9274vf.m43819i();
                    if (f8 != null) {
                        fM43800vf = m43800vf(strM43807dt, f8.floatValue() * iM43819i, fM43800vf);
                    }
                }
                if (!this.f41169a.isEmpty()) {
                    for (Map.Entry<String, Float> entry : this.f41169a.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            float fFloatValue = entry.getValue().floatValue();
                            Float f9 = mapM43806a.get(key);
                            if (f9 != null) {
                                fM43800vf = m43800vf(strM43807dt, f9.floatValue() * fFloatValue, fM43800vf);
                            }
                        }
                    }
                }
            }
        }
        return fM43800vf;
    }

    /* JADX INFO: renamed from: vf */
    private float m43800vf(String str, float f, float f2) {
        if (f2 == -1.0f) {
            return f;
        }
        str.hashCode();
        switch (str) {
            case "*":
                return f2 * f;
            case "+":
                return f2 + f;
            case "max":
                return Math.max(f, f2);
            case "min":
                return Math.min(f, f2);
            default:
                return f2;
        }
    }

    /* JADX INFO: renamed from: vf */
    public int m43804vf() {
        return this.f41171vf;
    }

    /* JADX INFO: renamed from: a */
    public C9271dt m43801a(String str) {
        return this.f41170t.get(str);
    }

    /* JADX INFO: renamed from: t */
    public String m43802t(String str) {
        C9271dt c9271dtM43801a;
        if (str == null || (c9271dtM43801a = m43801a(str)) == null) {
            return null;
        }
        return c9271dtM43801a.m43810vf();
    }
}
