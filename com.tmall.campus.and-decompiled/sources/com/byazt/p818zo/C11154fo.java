package com.byazt.p818zo;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 88})
public class C11154fo extends AbstractC11164vf {

    /* JADX INFO: renamed from: a */
    public long f51174a;

    /* JADX INFO: renamed from: vf */
    public String f51175vf;

    public C11154fo(String str, long j) {
        this.f51175vf = str;
        this.f51174a = j;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f51175vf);
            jSONObject.put("preload_size", this.f51174a);
            m54807vf(jSONObject);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
