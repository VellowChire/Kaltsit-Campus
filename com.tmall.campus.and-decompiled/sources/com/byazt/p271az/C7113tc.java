package com.byazt.p271az;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.tc */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 2417})
public class C7113tc {

    /* JADX INFO: renamed from: a */
    public int f29565a;

    /* JADX INFO: renamed from: vf */
    public boolean f29566vf;

    public C7113tc(JSONObject jSONObject) {
        this.f29566vf = jSONObject.optBoolean("enable_reward_callback");
        this.f29565a = jSONObject.optInt("browse_duration_limit", 10);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m28834vf() {
        return this.f29566vf;
    }

    /* JADX INFO: renamed from: a */
    public int m28832a() {
        return this.f29565a;
    }

    /* JADX INFO: renamed from: vf */
    public void m28833vf(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("enable_reward_callback", m28834vf());
            jSONObject2.put("browse_duration_limit", m28832a());
            jSONObject.put("self_reward_callback", jSONObject2);
        } catch (JSONException unused) {
        }
    }
}
