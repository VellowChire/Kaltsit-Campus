package com.byazt.p537nb;

import android.content.Context;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.nb.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 166, 417})
public class C9093h {

    /* JADX INFO: renamed from: a */
    public JSONObject f40313a;

    /* JADX INFO: renamed from: dt */
    public Map<String, Object> f40314dt;

    /* JADX INFO: renamed from: t */
    public JSONObject f40315t;

    /* JADX INFO: renamed from: vf */
    public Context f40316vf;

    public Context getContext() {
        return this.f40316vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m42645vf(Context context) {
        this.f40316vf = context;
    }

    /* JADX INFO: renamed from: vf */
    public void m42647vf(JSONObject jSONObject) {
        this.f40313a = jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m42644vf() {
        return this.f40315t;
    }

    /* JADX INFO: renamed from: a */
    public void m42643a(JSONObject jSONObject) {
        this.f40315t = jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m42642a() {
        return this.f40314dt;
    }

    /* JADX INFO: renamed from: vf */
    public void m42646vf(Map<String, Object> map) {
        this.f40314dt = map;
    }
}
