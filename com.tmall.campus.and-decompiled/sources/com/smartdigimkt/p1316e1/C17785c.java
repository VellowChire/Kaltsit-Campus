package com.smartdigimkt.p1316e1;

import android.hardware.SensorEvent;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.smartdigimkt.e1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17785c extends AbstractC17784b {

    /* JADX INFO: renamed from: e */
    public List f65859e;

    /* JADX INFO: renamed from: g */
    public long f65861g;

    /* JADX INFO: renamed from: o */
    public InterfaceC17783a f65869o;

    /* JADX INFO: renamed from: p */
    public float f65870p;

    /* JADX INFO: renamed from: q */
    public float f65871q;

    /* JADX INFO: renamed from: r */
    public float f65872r;

    /* JADX INFO: renamed from: d */
    public long f65858d = 0;

    /* JADX INFO: renamed from: f */
    public long f65860f = 0;

    /* JADX INFO: renamed from: s */
    public String f65873s = "";

    /* JADX INFO: renamed from: l */
    public final ArrayList f65866l = new ArrayList();

    /* JADX INFO: renamed from: m */
    public final ArrayList f65867m = new ArrayList();

    /* JADX INFO: renamed from: n */
    public final ArrayList f65868n = new ArrayList();

    /* JADX INFO: renamed from: h */
    public long f65862h = 0;

    /* JADX INFO: renamed from: i */
    public int f65863i = 0;

    /* JADX INFO: renamed from: j */
    public int f65864j = 0;

    /* JADX INFO: renamed from: k */
    public int f65865k = 0;

    /* JADX INFO: renamed from: t */
    public boolean f65874t = false;

    @Override // com.smartdigimkt.p1316e1.InterfaceC17786d
    /* JADX INFO: renamed from: a */
    public final void mo76773a(C17788f c17788f) {
        this.f65860f = c17788f.f65879e;
        this.f65859e = c17788f.f65877c;
        this.f65861g = c17788f.f65878d;
        this.f65873s = c17788f.toString();
    }

    /* JADX INFO: renamed from: b */
    public final void m76775b() {
        this.f65862h = 0L;
        this.f65863i = 0;
        this.f65866l.clear();
        this.f65864j = 0;
        this.f65867m.clear();
        this.f65865k = 0;
        this.f65868n.clear();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m76776c() {
        if (this.f65869o == null) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f65858d <= this.f65860f) {
            return false;
        }
        m76768a();
        if (!this.f65869o.mo76610a()) {
            return false;
        }
        this.f65858d = jCurrentTimeMillis;
        this.f65855a = 0.0f;
        this.f65856b = 0.0f;
        this.f65857c = 0.0f;
        m76775b();
        return true;
    }

    @Override // com.smartdigimkt.p1316e1.InterfaceC17786d
    /* JADX INFO: renamed from: a */
    public final void mo76772a(InterfaceC17783a interfaceC17783a) {
        this.f65869o = interfaceC17783a;
    }

    @Override // com.smartdigimkt.p1316e1.InterfaceC17786d
    /* JADX INFO: renamed from: a */
    public final boolean mo76774a(SensorEvent sensorEvent) {
        float[] fArr;
        if (this.f65869o != null && (fArr = sensorEvent.values) != null && fArr.length >= 3) {
            try {
                float f = this.f65870p;
                if (f == 0.0f) {
                    this.f65870p = -fArr[0];
                    this.f65871q = -fArr[1];
                    this.f65872r = -fArr[2];
                    return false;
                }
                float f2 = (-fArr[0]) - f;
                float f3 = (-fArr[1]) - this.f65871q;
                float f4 = (-fArr[2]) - this.f65872r;
                m76769b(sensorEvent);
                if (this.f65862h == 0) {
                    this.f65862h = m76770a(f2, f3, f4);
                } else if (System.currentTimeMillis() - this.f65862h > this.f65861g) {
                    m76775b();
                } else {
                    if (this.f65863i > 0 && this.f65866l.size() > 0) {
                        if (this.f65863i >= this.f65866l.size()) {
                            m76775b();
                            return m76776c();
                        }
                        double dDoubleValue = ((Double) this.f65866l.get(this.f65863i)).doubleValue();
                        if (((double) f2) * dDoubleValue > 0.0d && Math.abs(f2) > Math.abs(dDoubleValue)) {
                            this.f65863i++;
                        }
                    }
                    if (this.f65864j > 0 && this.f65867m.size() > 0) {
                        if (this.f65864j >= this.f65867m.size()) {
                            m76775b();
                            return m76776c();
                        }
                        double dDoubleValue2 = ((Double) this.f65867m.get(this.f65864j)).doubleValue();
                        if (((double) f3) * dDoubleValue2 > 0.0d && Math.abs(f3) > Math.abs(dDoubleValue2)) {
                            this.f65864j++;
                        }
                    }
                    if (this.f65865k > 0 && this.f65868n.size() > 0) {
                        if (this.f65865k >= this.f65868n.size()) {
                            m76775b();
                            return m76776c();
                        }
                        double dDoubleValue3 = ((Double) this.f65868n.get(this.f65865k)).doubleValue();
                        if (((double) f4) * dDoubleValue3 > 0.0d && Math.abs(f4) > Math.abs(dDoubleValue3)) {
                            this.f65865k++;
                        }
                    }
                    m76770a(f2, f3, f4);
                }
            } catch (Throwable th) {
                if (!this.f65874t) {
                    AbstractC19029h.m77935a("ShakeHandler", "Throwable:" + th.getMessage() + ",params:" + this.f65873s, C19229g.m78213f().m78227g(), "");
                    this.f65874t = true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m76771a(int i, float f) {
        ArrayList arrayList;
        double dDoubleValue;
        if (i == 1) {
            arrayList = this.f65867m;
        } else if (i != 2) {
            arrayList = this.f65866l;
        } else {
            arrayList = this.f65868n;
        }
        arrayList.clear();
        int i2 = 0;
        while (true) {
            dDoubleValue = Double.MAX_VALUE;
            if (i2 >= this.f65859e.size() - 1) {
                break;
            }
            List list = this.f65859e;
            if (list != null && list.size() > i2) {
                dDoubleValue = ((Double) this.f65859e.get(i2)).doubleValue();
            }
            if (f < 0.0f) {
                arrayList.add(Double.valueOf((-1.0d) * dDoubleValue));
                arrayList.add(Double.valueOf(dDoubleValue * 1.0d));
            } else {
                arrayList.add(Double.valueOf(1.0d * dDoubleValue));
                arrayList.add(Double.valueOf(dDoubleValue * (-1.0d)));
            }
            i2++;
        }
        int size = this.f65859e.size() - 1;
        List list2 = this.f65859e;
        if (list2 != null && list2.size() > size) {
            dDoubleValue = ((Double) this.f65859e.get(size)).doubleValue();
        }
        if (f < 0.0f) {
            arrayList.add(Double.valueOf(dDoubleValue * (-1.0d)));
        } else {
            arrayList.add(Double.valueOf(dDoubleValue * 1.0d));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long m76770a(float f, float f2, float f3) {
        long jCurrentTimeMillis;
        List list = this.f65859e;
        double dDoubleValue = (list == null || list.size() <= 0) ? Double.MAX_VALUE : ((Double) this.f65859e.get(0)).doubleValue();
        if (this.f65863i != 0 || Math.abs(f) < dDoubleValue) {
            jCurrentTimeMillis = 0;
        } else {
            m76771a(0, f);
            this.f65863i = 1;
            if (this.f65862h == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (this.f65864j == 0 && Math.abs(f2) >= dDoubleValue) {
            m76771a(1, f2);
            this.f65864j = 1;
            if (this.f65862h == 0) {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
        }
        if (this.f65865k != 0 || Math.abs(f3) < dDoubleValue) {
            return jCurrentTimeMillis;
        }
        m76771a(2, f3);
        this.f65865k = 1;
        return this.f65862h == 0 ? System.currentTimeMillis() : jCurrentTimeMillis;
    }
}
