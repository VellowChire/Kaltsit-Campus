package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.qa */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 50})
public class C11162qa implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public boolean f51208a;

    /* JADX INFO: renamed from: vf */
    public long f51209vf;

    /* JADX INFO: renamed from: vf */
    public void m54796vf(long j) {
        this.f51209vf = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54797vf(boolean z) {
        this.f51208a = z;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("video_cache_size", this.f51209vf);
            jSONObject.put("is_auto_play", this.f51208a);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
