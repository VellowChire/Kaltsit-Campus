package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 120})
public class C11161mj implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51205a;

    /* JADX INFO: renamed from: t */
    public int f51206t = 0;

    /* JADX INFO: renamed from: vf */
    public long f51207vf;

    /* JADX INFO: renamed from: vf */
    public void m54795vf(long j) {
        this.f51207vf = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54793a(long j) {
        this.f51205a = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54794vf(int i) {
        this.f51206t = i;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("total_duration", this.f51207vf);
            jSONObject.put("buffers_time", this.f51205a);
            jSONObject.put("video_backup", this.f51206t);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
