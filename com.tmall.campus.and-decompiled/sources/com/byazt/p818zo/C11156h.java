package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 417})
public class C11156h implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public int f51180a;

    /* JADX INFO: renamed from: t */
    public long f51181t;

    /* JADX INFO: renamed from: vf */
    public long f51182vf;

    /* JADX INFO: renamed from: vf */
    public void m54772vf(long j) {
        this.f51182vf = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54771vf(int i) {
        this.f51180a = i;
    }

    /* JADX INFO: renamed from: a */
    public void m54770a(long j) {
        this.f51181t = j;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f51182vf);
            jSONObject.put("buffers_count", this.f51180a);
            jSONObject.put("total_duration", this.f51181t);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
