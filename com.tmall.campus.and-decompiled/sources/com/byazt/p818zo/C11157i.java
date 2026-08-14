package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 73})
public class C11157i implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51183a;

    /* JADX INFO: renamed from: dt */
    public int f51184dt = 0;

    /* JADX INFO: renamed from: i */
    public int f51185i;

    /* JADX INFO: renamed from: t */
    public int f51186t;

    /* JADX INFO: renamed from: vf */
    public long f51187vf;

    /* JADX INFO: renamed from: vf */
    public void m54776vf(int i) {
        this.f51185i = i;
    }

    /* JADX INFO: renamed from: vf */
    public void m54777vf(long j) {
        this.f51187vf = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54774a(long j) {
        this.f51183a = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54773a(int i) {
        this.f51186t = i;
    }

    /* JADX INFO: renamed from: t */
    public void m54775t(int i) {
        this.f51184dt = i;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.f51187vf);
            jSONObject.put("buffers_time", this.f51183a);
            jSONObject.put("break_reason", this.f51186t);
            jSONObject.put("video_backup", this.f51184dt);
            jSONObject.put("vbtt_skip_type", this.f51185i);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
