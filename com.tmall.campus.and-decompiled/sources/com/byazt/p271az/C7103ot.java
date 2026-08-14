package com.byazt.p271az;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 5})
public class C7103ot {

    /* JADX INFO: renamed from: vf */
    public int f29485vf = 1;

    /* JADX INFO: renamed from: a */
    public int f29484a = 1;

    /* JADX INFO: renamed from: vf */
    public void m28707vf(int i) {
        this.f29485vf = i;
    }

    /* JADX INFO: renamed from: a */
    public void m28704a(int i) {
        this.f29484a = i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m28708vf() {
        return this.f29485vf == 1;
    }

    /* JADX INFO: renamed from: a */
    public boolean m28705a() {
        return this.f29484a == 1;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m28706t() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("ah", this.f29485vf);
            jSONObject.put("am", this.f29484a);
        } catch (Exception e) {
            C8826qa.m41126t(e.toString());
        }
        return jSONObject;
    }
}
