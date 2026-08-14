package com.byazt.p622rc;

import com.anythink.core.common.p119f.C4576a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rc.dt */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1050, 71})
public class C9710dt {

    /* JADX INFO: renamed from: a */
    public double f43659a;

    /* JADX INFO: renamed from: dt */
    public String f43660dt;

    /* JADX INFO: renamed from: i */
    public int f43661i;

    /* JADX INFO: renamed from: mj */
    public JSONObject f43662mj;

    /* JADX INFO: renamed from: t */
    public int f43663t;

    /* JADX INFO: renamed from: vf */
    public double f43664vf;

    /* JADX INFO: renamed from: w */
    public String f43665w;

    private C9710dt(double d, double d2, int i, String str, int i2, String str2, JSONObject jSONObject) {
        this.f43664vf = d;
        this.f43659a = d2;
        this.f43663t = i;
        this.f43660dt = str;
        this.f43661i = i2;
        this.f43665w = str2;
        this.f43662mj = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static void m46667vf(JSONObject jSONObject, Map<String, C9710dt> map) {
        JSONArray jSONArrayOptJSONArray;
        String strOptString;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("prime_rits")) == null) {
            return;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                strOptString = jSONArrayOptJSONArray.optString(i);
            } catch (Exception e) {
                e = e;
            }
            try {
                map.put(strOptString, new C9710dt(jSONObject.optDouble("upper", 0.0d), jSONObject.optDouble("lower", 0.0d), jSONObject.optInt("type"), strOptString, jSONObject.optInt("js_mode"), jSONObject.optString(C4576a.a.f12003o), jSONObject.optJSONObject("refresh_time")));
            } catch (Exception e2) {
                e = e2;
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public double m46672vf() {
        return this.f43664vf;
    }

    /* JADX INFO: renamed from: a */
    public double m46668a() {
        return this.f43659a;
    }

    public int getType() {
        return this.f43663t;
    }

    /* JADX INFO: renamed from: t */
    public int m46671t() {
        return this.f43661i;
    }

    /* JADX INFO: renamed from: dt */
    public String m46669dt() {
        return this.f43665w;
    }

    /* JADX INFO: renamed from: vf */
    public int m46673vf(String str) {
        JSONObject jSONObject = this.f43662mj;
        if (jSONObject != null) {
            return jSONObject.optInt(str);
        }
        return 0;
    }

    /* JADX INFO: renamed from: i */
    public boolean m46670i() {
        return this.f43664vf <= 0.0d && this.f43659a <= 0.0d;
    }
}
