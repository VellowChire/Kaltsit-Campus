package p007cj.mobile;

import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class _ba implements Serializable {

    /* JADX INFO: renamed from: _a */
    public int f350_a;

    /* JADX INFO: renamed from: _b */
    public int f351_b;

    /* JADX INFO: renamed from: _c */
    public long f352_c;

    /* JADX INFO: renamed from: _a */
    public static _ba m450_a(JSONObject jSONObject) {
        _ba _baVar = new _ba();
        long jOptLong = 5;
        if (jSONObject != null) {
            _baVar.f350_a = jSONObject.optInt("autoPlayMode");
            _baVar.f351_b = jSONObject.optInt("soundType");
            jSONObject.optInt("renderType");
            jOptLong = jSONObject.optLong("countDownTime", 5L);
        } else {
            _baVar.f350_a = 1;
            _baVar.f351_b = 0;
        }
        _baVar.f352_c = jOptLong;
        return _baVar;
    }
}
