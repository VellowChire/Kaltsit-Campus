package com.byazt.xft;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xft.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1919, 63})
public class C10706a {

    /* JADX INFO: renamed from: a */
    public int f49004a;

    /* JADX INFO: renamed from: dt */
    public boolean f49005dt;

    /* JADX INFO: renamed from: t */
    public int f49006t;

    /* JADX INFO: renamed from: vf */
    public int f49007vf;

    /* JADX INFO: renamed from: vf */
    public int m52512vf() {
        return this.f49007vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m52513vf(int i) {
        this.f49007vf = i;
    }

    /* JADX INFO: renamed from: a */
    public int m52507a() {
        return this.f49004a;
    }

    /* JADX INFO: renamed from: a */
    public void m52508a(int i) {
        this.f49004a = i;
    }

    /* JADX INFO: renamed from: t */
    public int m52510t() {
        return this.f49006t;
    }

    /* JADX INFO: renamed from: t */
    public void m52511t(int i) {
        this.f49006t = i;
    }

    /* JADX INFO: renamed from: vf */
    public static C10706a m52505vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return m52506vf(new JSONObject(str));
        } catch (JSONException e) {
            C8826qa.m41121a("CLogConfig", "parse failed:".concat(String.valueOf(e)));
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C10706a m52506vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C10706a c10706a = new C10706a();
        c10706a.m52508a(jSONObject.optInt("expire_days"));
        c10706a.m52513vf(jSONObject.optInt("log_level"));
        c10706a.m52511t(jSONObject.optInt("max_size"));
        c10706a.m52514vf(jSONObject.optBoolean("is_open"));
        return c10706a;
    }

    public String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("expire_days", m52507a());
            jSONObject.put("log_level", m52512vf());
            jSONObject.put("max_size", m52510t());
            jSONObject.put("is_open", m52509dt());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject.toString();
    }

    /* JADX INFO: renamed from: dt */
    public boolean m52509dt() {
        return this.f49005dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m52514vf(boolean z) {
        this.f49005dt = z;
    }
}
