package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 68})
public class C11160lg implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51194a;

    /* JADX INFO: renamed from: dt */
    public int f51195dt;

    /* JADX INFO: renamed from: fo */
    public int f51196fo;

    /* JADX INFO: renamed from: g */
    public long f51197g;

    /* JADX INFO: renamed from: i */
    public String f51198i;

    /* JADX INFO: renamed from: mj */
    public int f51199mj;

    /* JADX INFO: renamed from: t */
    public int f51200t;

    /* JADX INFO: renamed from: vf */
    public long f51201vf;

    /* JADX INFO: renamed from: w */
    public JSONArray f51202w;

    /* JADX INFO: renamed from: y */
    public long f51203y;

    /* JADX INFO: renamed from: z */
    public boolean f51204z;

    /* JADX INFO: renamed from: vf */
    public void m54792vf(boolean z) {
        this.f51204z = z;
    }

    /* JADX INFO: renamed from: vf */
    public void m54789vf(long j) {
        this.f51197g = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54788vf(int i) {
        this.f51196fo = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54791vf(JSONArray jSONArray) {
        this.f51202w = jSONArray;
    }

    /* JADX INFO: renamed from: a */
    public void m54783a(long j) {
        this.f51203y = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54782a(int i) {
        this.f51199mj = i;
    }

    /* JADX INFO: renamed from: t */
    public void m54787t(long j) {
        this.f51201vf = j;
    }

    /* JADX INFO: renamed from: dt */
    public void m54785dt(long j) {
        this.f51194a = j;
    }

    /* JADX INFO: renamed from: t */
    public void m54786t(int i) {
        this.f51200t = i;
    }

    /* JADX INFO: renamed from: dt */
    public void m54784dt(int i) {
        this.f51195dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54790vf(String str) {
        this.f51198i = str;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f51201vf);
            jSONObject.put("total_duration", this.f51194a);
            jSONObject.put("error_code", this.f51200t);
            jSONObject.put("extra_error_code", this.f51195dt);
            jSONObject.put("error_message", this.f51198i);
            jSONObject.put("event_list", this.f51202w);
            jSONObject.put("vbtt_skip_type", this.f51199mj);
            jSONObject.put("video_cache_size", this.f51203y);
            jSONObject.put(AtomString.ATOM_EXT_current, this.f51197g);
            jSONObject.put("percent", this.f51196fo);
            jSONObject.put("has_endcard_skip", this.f51204z);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
