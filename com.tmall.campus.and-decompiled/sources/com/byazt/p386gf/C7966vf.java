package com.byazt.p386gf;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.gf.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1355, 16})
public class C7966vf {

    /* JADX INFO: renamed from: a */
    public boolean f34335a;

    /* JADX INFO: renamed from: dt */
    public boolean f34336dt;

    /* JADX INFO: renamed from: i */
    public long f34337i;

    /* JADX INFO: renamed from: mj */
    public long f34338mj;

    /* JADX INFO: renamed from: t */
    public boolean f34339t;

    /* JADX INFO: renamed from: vf */
    public boolean f34340vf;

    /* JADX INFO: renamed from: w */
    public long f34341w;

    /* JADX INFO: renamed from: y */
    public boolean f34342y;

    /* JADX INFO: renamed from: com.byazt.gf.vf$vf */
    public interface vf {
        boolean getHasUseCustomizeVideo();

        C7966vf getVideoModel();
    }

    /* JADX INFO: renamed from: vf */
    public void m35518vf(boolean z) {
        this.f34342y = z;
    }

    /* JADX INFO: renamed from: a */
    public C7966vf m35511a(boolean z) {
        this.f34336dt = z;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C7966vf m35515t(boolean z) {
        this.f34340vf = z;
        return this;
    }

    /* JADX INFO: renamed from: dt */
    public C7966vf m35512dt(boolean z) {
        this.f34335a = z;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C7966vf m35513i(boolean z) {
        this.f34339t = z;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public C7966vf m35516vf(long j) {
        this.f34337i = j;
        return this;
    }

    /* JADX INFO: renamed from: a */
    public C7966vf m35510a(long j) {
        this.f34341w = j;
        return this;
    }

    /* JADX INFO: renamed from: t */
    public C7966vf m35514t(long j) {
        this.f34338mj = j;
        return this;
    }

    /* JADX INFO: renamed from: vf */
    public JSONObject m35517vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isCompleted", this.f34340vf);
            jSONObject.put("isFromVideoDetailPage", this.f34335a);
            jSONObject.put("isFromDetailPage", this.f34339t);
            jSONObject.put("duration", this.f34337i);
            jSONObject.put("totalPlayDuration", this.f34341w);
            jSONObject.put("currentPlayPosition", this.f34338mj);
            jSONObject.put("isAutoPlay", this.f34336dt);
            jSONObject.put("isMute", this.f34342y);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static C7966vf m35509vf(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        C7966vf c7966vf = new C7966vf();
        c7966vf.m35515t(jSONObject.optBoolean("isCompleted"));
        c7966vf.m35512dt(jSONObject.optBoolean("isFromVideoDetailPage"));
        c7966vf.m35513i(jSONObject.optBoolean("isFromDetailPage"));
        c7966vf.m35516vf(jSONObject.optLong("duration"));
        c7966vf.m35510a(jSONObject.optLong("totalPlayDuration"));
        c7966vf.m35514t(jSONObject.optLong("currentPlayPosition"));
        c7966vf.m35511a(jSONObject.optBoolean("isAutoPlay"));
        c7966vf.m35518vf(jSONObject.optBoolean("isMute"));
        return c7966vf;
    }
}
