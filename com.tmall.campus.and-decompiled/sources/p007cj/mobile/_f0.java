package p007cj.mobile;

import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class _f0 implements Serializable {

    /* JADX INFO: renamed from: _a */
    public int f918_a;

    /* JADX INFO: renamed from: _b */
    public int f919_b;

    /* JADX INFO: renamed from: _c */
    public int f920_c;

    /* JADX INFO: renamed from: _d */
    public String f921_d;

    /* JADX INFO: renamed from: _e */
    public int f922_e;

    /* JADX INFO: renamed from: _f */
    public int f923_f;

    /* JADX INFO: renamed from: _g */
    public String f924_g;

    /* JADX INFO: renamed from: _h */
    public C1523_a f925_h;

    /* JADX INFO: renamed from: cj.mobile._f0$_a */
    public static class C1523_a implements Serializable {

        /* JADX INFO: renamed from: _a */
        public int f926_a;

        /* JADX INFO: renamed from: _b */
        public int f927_b;
    }

    /* JADX INFO: renamed from: _a */
    public static _f0 m657_a(JSONObject jSONObject) {
        _f0 _f0Var = new _f0();
        if (jSONObject != null) {
            _f0Var.f918_a = jSONObject.optInt("screenType");
            jSONObject.optInt("renderType");
            _f0Var.f919_b = jSONObject.optInt("soundType");
            _f0Var.f920_c = jSONObject.optInt("countDownSkipSeconds");
            _f0Var.f921_d = jSONObject.optString("rewardName");
            _f0Var.f922_e = jSONObject.optInt("rewardQuantity");
            _f0Var.f923_f = jSONObject.optInt("rewardConfirmType");
            _f0Var.f924_g = jSONObject.optString("rewardCallbackUrl");
            jSONObject.optDouble("rewardProgressPercent", 0.7d);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("fastTask");
            C1523_a c1523_a = new C1523_a();
            if (jSONObjectOptJSONObject != null) {
                jSONObjectOptJSONObject.optInt("type");
                c1523_a.f926_a = jSONObjectOptJSONObject.optInt("delaySec");
                c1523_a.f927_b = jSONObjectOptJSONObject.optInt("duration");
            }
            _f0Var.f925_h = c1523_a;
        }
        return _f0Var;
    }
}
