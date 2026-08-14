package com.byazt.p257ag;

import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ag.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 155, 73})
public class C6973i {

    /* JADX INFO: renamed from: vf */
    public static C6973i f28196vf;

    /* JADX INFO: renamed from: a */
    public boolean f28197a = false;

    /* JADX INFO: renamed from: t */
    public long f28201t = 180000;

    /* JADX INFO: renamed from: dt */
    public long f28198dt = 43200000;

    /* JADX INFO: renamed from: i */
    public long f28199i = 3;

    /* JADX INFO: renamed from: w */
    public long f28202w = 30;

    /* JADX INFO: renamed from: mj */
    public long f28200mj = 15;

    private C6973i() {
    }

    /* JADX INFO: renamed from: vf */
    public static C6973i m26679vf() {
        if (f28196vf == null) {
            synchronized (C6973i.class) {
                try {
                    if (f28196vf == null) {
                        f28196vf = new C6973i();
                    }
                } finally {
                }
            }
        }
        return f28196vf;
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m26685vf(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (!jSONObject.toString().isEmpty()) {
                this.f28197a = jSONObject.optBoolean("sensorenable", false);
                this.f28201t = jSONObject.optLong("interval", 180000L);
                this.f28198dt = jSONObject.optLong("expireduation", 43200000L);
                this.f28199i = jSONObject.optLong("showinterval", 3L);
                this.f28202w = jSONObject.optLong("azimuth_unit", 30L);
                this.f28200mj = jSONObject.optLong("angle_unit", 15L);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m26680a() {
        return this.f28197a;
    }

    /* JADX INFO: renamed from: t */
    public long m26684t() {
        return this.f28198dt;
    }

    /* JADX INFO: renamed from: dt */
    public long m26681dt() {
        return this.f28201t;
    }

    /* JADX INFO: renamed from: i */
    public long m26682i() {
        return this.f28199i;
    }

    /* JADX INFO: renamed from: w */
    public long m26686w() {
        return this.f28202w;
    }

    /* JADX INFO: renamed from: mj */
    public long m26683mj() {
        return this.f28200mj;
    }
}
