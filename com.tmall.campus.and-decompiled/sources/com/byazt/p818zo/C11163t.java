package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.weex_framework.util.AtomString;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 15})
public class C11163t implements InterfaceC11153dt {

    /* JADX INFO: renamed from: a */
    public long f51210a;

    /* JADX INFO: renamed from: dt */
    public int f51211dt;

    /* JADX INFO: renamed from: i */
    public long f51212i;

    /* JADX INFO: renamed from: mj */
    public int f51213mj;

    /* JADX INFO: renamed from: t */
    public int f51214t;

    /* JADX INFO: renamed from: vf */
    public long f51215vf;

    /* JADX INFO: renamed from: w */
    public long f51216w;

    /* JADX INFO: renamed from: vf */
    public void m54804vf(long j) {
        this.f51216w = j;
    }

    /* JADX INFO: renamed from: vf */
    public void m54803vf(int i) {
        this.f51213mj = i;
    }

    /* JADX INFO: renamed from: a */
    public void m54799a(long j) {
        this.f51212i = j;
    }

    /* JADX INFO: renamed from: t */
    public void m54802t(long j) {
        this.f51215vf = j;
    }

    /* JADX INFO: renamed from: dt */
    public void m54800dt(long j) {
        this.f51210a = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54798a(int i) {
        this.f51214t = i;
    }

    /* JADX INFO: renamed from: t */
    public void m54801t(int i) {
        this.f51211dt = i;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("buffers_time", this.f51215vf);
            jSONObject.put("total_duration", this.f51210a);
            jSONObject.put("vbtt_skip_type", this.f51214t);
            jSONObject.put("skip_reason", this.f51211dt);
            jSONObject.put("video_cache_size", this.f51212i);
            jSONObject.put(AtomString.ATOM_EXT_current, this.f51216w);
            jSONObject.put("percent", this.f51213mj);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
