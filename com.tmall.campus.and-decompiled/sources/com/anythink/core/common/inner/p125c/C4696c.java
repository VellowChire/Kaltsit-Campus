package com.anythink.core.common.inner.p125c;

import android.hardware.SensorEvent;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p191u.C5160f;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.inner.c.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4696c extends AbstractC4695b {

    /* JADX INFO: renamed from: e */
    List<Double> f13891e;

    /* JADX INFO: renamed from: f */
    long f13892f;

    /* JADX INFO: renamed from: n */
    InterfaceC4694a f13900n;

    /* JADX INFO: renamed from: o */
    float f13901o;

    /* JADX INFO: renamed from: p */
    float f13902p;

    /* JADX INFO: renamed from: q */
    float f13903q;

    /* JADX INFO: renamed from: d */
    public long f13890d = 0;

    /* JADX INFO: renamed from: t */
    private long f13906t = 0;

    /* JADX INFO: renamed from: r */
    String f13904r = "";

    /* JADX INFO: renamed from: k */
    List<Double> f13897k = new ArrayList();

    /* JADX INFO: renamed from: l */
    List<Double> f13898l = new ArrayList();

    /* JADX INFO: renamed from: m */
    List<Double> f13899m = new ArrayList();

    /* JADX INFO: renamed from: g */
    long f13893g = 0;

    /* JADX INFO: renamed from: h */
    int f13894h = 0;

    /* JADX INFO: renamed from: i */
    int f13895i = 0;

    /* JADX INFO: renamed from: j */
    int f13896j = 0;

    /* JADX INFO: renamed from: s */
    boolean f13905s = false;

    @Override // com.anythink.core.common.inner.p125c.InterfaceC4697d
    /* JADX INFO: renamed from: a */
    public final void mo10877a(C4698e c4698e) {
        this.f13906t = c4698e.m10883d();
        this.f13891e = c4698e.f13907a;
        this.f13892f = c4698e.f13908b;
        this.f13904r = c4698e.toString();
    }

    @Override // com.anythink.core.common.inner.p125c.InterfaceC4697d
    /* JADX INFO: renamed from: a */
    public final void mo10876a(InterfaceC4694a interfaceC4694a) {
        this.f13900n = interfaceC4694a;
    }

    @Override // com.anythink.core.common.inner.p125c.InterfaceC4697d
    /* JADX INFO: renamed from: b */
    public final boolean mo10878b(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.f13900n != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            try {
                float f = this.f13901o;
                if (f == 0.0f) {
                    this.f13901o = -fArr[0];
                    this.f13902p = -fArr[1];
                    this.f13903q = -fArr[2];
                    return false;
                }
                float f2 = (-fArr[0]) - f;
                float f3 = (-fArr[1]) - this.f13902p;
                float f4 = (-fArr[2]) - this.f13903q;
                m10869a(sensorEvent);
                if (this.f13893g == 0) {
                    this.f13893g = m10872a(f2, f3, f4);
                } else if (System.currentTimeMillis() - this.f13893g > this.f13892f) {
                    m10874c();
                } else {
                    if (this.f13894h > 0 && this.f13897k.size() > 0) {
                        if (this.f13894h >= this.f13897k.size()) {
                            m10874c();
                            return m10875d();
                        }
                        double dDoubleValue = this.f13897k.get(this.f13894h).doubleValue();
                        if (((double) f2) * dDoubleValue > 0.0d && Math.abs(f2) > Math.abs(dDoubleValue)) {
                            this.f13894h++;
                        }
                    }
                    if (this.f13895i > 0 && this.f13898l.size() > 0) {
                        if (this.f13895i >= this.f13898l.size()) {
                            m10874c();
                            return m10875d();
                        }
                        double dDoubleValue2 = this.f13898l.get(this.f13895i).doubleValue();
                        if (((double) f3) * dDoubleValue2 > 0.0d && Math.abs(f3) > Math.abs(dDoubleValue2)) {
                            this.f13895i++;
                        }
                    }
                    if (this.f13896j > 0 && this.f13899m.size() > 0) {
                        if (this.f13896j >= this.f13899m.size()) {
                            m10874c();
                            return m10875d();
                        }
                        double dDoubleValue3 = this.f13899m.get(this.f13896j).doubleValue();
                        if (((double) f4) * dDoubleValue3 > 0.0d && Math.abs(f4) > Math.abs(dDoubleValue3)) {
                            this.f13896j++;
                        }
                    }
                    m10872a(f2, f3, f4);
                }
            } catch (Throwable th) {
                if (!this.f13905s) {
                    C5160f.m14180b("ShakeHandler", "Throwable:" + th.getMessage() + ",params:" + this.f13904r, C4569s.m8182b().m8338r());
                    this.f13905s = true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private void m10874c() {
        this.f13893g = 0L;
        this.f13894h = 0;
        this.f13897k.clear();
        this.f13895i = 0;
        this.f13898l.clear();
        this.f13896j = 0;
        this.f13899m.clear();
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0025  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private long m10872a(float f, float f2, float f3) {
        long jCurrentTimeMillis;
        double dM10871a = m10871a(0);
        if (this.f13894h != 0 || Math.abs(f) < dM10871a) {
            jCurrentTimeMillis = 0;
        } else {
            m10873a(0, f);
            this.f13894h = 1;
            if (this.f13893g == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (this.f13895i == 0 && Math.abs(f2) >= dM10871a) {
            m10873a(1, f2);
            this.f13895i = 1;
            if (this.f13893g == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (this.f13896j != 0 || Math.abs(f3) < dM10871a) {
            return jCurrentTimeMillis;
        }
        m10873a(2, f3);
        this.f13896j = 1;
        return this.f13893g == 0 ? System.currentTimeMillis() : jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: d */
    private boolean m10875d() {
        if (this.f13900n == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f13890d <= this.f13906t) {
            return false;
        }
        m10870b();
        if (!this.f13900n.mo10866a()) {
            return false;
        }
        this.f13890d = jCurrentTimeMillis;
        mo10868a();
        return true;
    }

    /* JADX INFO: renamed from: a */
    private void m10873a(int i, float f) {
        List<Double> list;
        if (i == 1) {
            list = this.f13898l;
        } else if (i == 2) {
            list = this.f13899m;
        } else {
            list = this.f13897k;
        }
        list.clear();
        for (int i2 = 0; i2 < this.f13891e.size() - 1; i2++) {
            double dM10871a = m10871a(i2);
            if (f < 0.0f) {
                list.add(Double.valueOf((-1.0d) * dM10871a));
                list.add(Double.valueOf(dM10871a * 1.0d));
            } else {
                list.add(Double.valueOf(1.0d * dM10871a));
                list.add(Double.valueOf(dM10871a * (-1.0d)));
            }
        }
        double dM10871a2 = m10871a(this.f13891e.size() - 1);
        if (f < 0.0f) {
            list.add(Double.valueOf(dM10871a2 * (-1.0d)));
        } else {
            list.add(Double.valueOf(dM10871a2 * 1.0d));
        }
    }

    /* JADX INFO: renamed from: a */
    private double m10871a(int i) {
        List<Double> list = this.f13891e;
        if (list == null || list.size() <= i) {
            return Double.MAX_VALUE;
        }
        return this.f13891e.get(i).doubleValue();
    }

    @Override // com.anythink.core.common.inner.p125c.AbstractC4695b
    /* JADX INFO: renamed from: a */
    public final void mo10868a() {
        super.mo10868a();
        m10874c();
    }
}
