package com.byazt.p818zo;

import com.baidu.mobads.sdk.internal.C5781d;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zo.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1033, 3})
public class C11158ju extends AbstractC11164vf {

    /* JADX INFO: renamed from: a */
    public long f51188a;

    /* JADX INFO: renamed from: dt */
    public long f51189dt;

    /* JADX INFO: renamed from: t */
    public long f51190t;

    /* JADX INFO: renamed from: vf */
    public String f51191vf;

    /* JADX INFO: renamed from: vf */
    public void m54781vf(String str) {
        this.f51191vf = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m54780vf(long j) {
        this.f51188a = j;
    }

    /* JADX INFO: renamed from: a */
    public void m54778a(long j) {
        this.f51190t = j;
    }

    /* JADX INFO: renamed from: t */
    public void m54779t(long j) {
        this.f51189dt = j;
    }

    @Override // com.byazt.p818zo.InterfaceC11153dt
    /* JADX INFO: renamed from: a_ */
    public void mo54765a_(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            jSONObject.put("preload_url", this.f51191vf);
            jSONObject.put("preload_size", this.f51188a);
            jSONObject.put(C5781d.f21545b, this.f51190t);
            jSONObject.put("local_cache", this.f51189dt);
            m54807vf(jSONObject);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
