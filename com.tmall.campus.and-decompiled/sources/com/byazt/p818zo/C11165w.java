package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.w */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 80})
public class C11165w implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51218a;

    /* JADX INFO: renamed from: vf */
    public long f51219vf;

    /* JADX INFO: renamed from: vf */
    public void m54809vf(long j) {
        this.f51219vf = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54808a(long j) {
        this.f51218a = j;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f51219vf);
            jSONObject.put("total_duration", this.f51218a);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
