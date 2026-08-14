package com.amap.api.col.p0933l;

import android.os.SystemClock;
import com.amap.api.col.p0933l.C4055ji;
import java.util.List;

/* JADX INFO: renamed from: com.amap.api.col.3l.jf */
/* JADX INFO: compiled from: FpsBufferBuilder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4052jf extends AbstractC4051je {
    public C4052jf() {
        super(2048);
    }

    /* JADX INFO: renamed from: a */
    public final byte[] m5168a(C4088ko c4088ko, C4055ji.a aVar, long j, List<C4089kp> list) {
        List<AbstractC4082ki> list2;
        super.m5162a();
        try {
            int iM5167a = m5167a(c4088ko);
            int iM5165a = -1;
            int iM5166a = (aVar == null || (list2 = aVar.f7511f) == null || list2.size() <= 0) ? -1 : m5166a(aVar);
            if (list != null && list.size() > 0) {
                iM5165a = m5165a(j, list);
            }
            C4060jn.m5195a(this.f7498a);
            C4060jn.m5196a(this.f7498a, iM5167a);
            if (iM5166a > 0) {
                C4060jn.m5199c(this.f7498a, iM5166a);
            }
            if (iM5165a > 0) {
                C4060jn.m5198b(this.f7498a, iM5165a);
            }
            this.f7498a.m5460c(C4060jn.m5197b(this.f7498a));
            return this.f7498a.m5463c();
        } catch (Throwable th) {
            C4092ks.m5427a(th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final int m5167a(C4088ko c4088ko) {
        return C4067ju.m5243a(this.f7498a, c4088ko.f7617c, c4088ko.f7625k, (int) (c4088ko.f7619e * 1000000.0d), (int) (c4088ko.f7618d * 1000000.0d), (int) c4088ko.f7620f, (int) c4088ko.f7623i, (int) c4088ko.f7621g, (short) c4088ko.f7622h, c4088ko.f7626l);
    }

    /* JADX INFO: renamed from: a */
    public final int m5166a(C4055ji.a aVar) {
        int iM5282a;
        int i;
        int i2;
        byte b;
        int i3;
        int iM5289a;
        byte b2;
        int iM5210a;
        int iM5255a;
        m5163a(aVar.f7511f);
        int size = aVar.f7511f.size();
        int[] iArr = new int[size];
        for (int i4 = 0; i4 < size; i4++) {
            AbstractC4082ki abstractC4082ki = aVar.f7511f.get(i4);
            if (abstractC4082ki instanceof C4084kk) {
                C4084kk c4084kk = (C4084kk) abstractC4082ki;
                if (!c4084kk.f7594i) {
                    iM5255a = C4068jv.m5254a(this.f7498a, c4084kk.f7600j, c4084kk.f7601k, c4084kk.f7588c, c4084kk.f7602l);
                } else {
                    iM5255a = C4068jv.m5255a(this.f7498a, c4084kk.m5372b(), c4084kk.m5373c(), c4084kk.f7600j, c4084kk.f7601k, c4084kk.f7588c, c4084kk.f7603m, c4084kk.f7604n, c4084kk.f7589d, c4084kk.f7602l);
                }
                i3 = iM5255a;
                i2 = -1;
                b = 1;
            } else {
                if (abstractC4082ki instanceof C4085kl) {
                    C4085kl c4085kl = (C4085kl) abstractC4082ki;
                    iM5289a = C4069jw.m5266a(this.f7498a, c4085kl.m5372b(), c4085kl.m5373c(), c4085kl.f7606j, c4085kl.f7607k, c4085kl.f7608l, c4085kl.f7588c, c4085kl.f7609m, c4085kl.f7589d);
                    b2 = 3;
                } else if (abstractC4082ki instanceof C4083kj) {
                    C4083kj c4083kj = (C4083kj) abstractC4082ki;
                    if (!c4083kj.f7594i) {
                        iM5210a = C4062jp.m5209a(this.f7498a, c4083kj.f7595j, c4083kj.f7596k, c4083kj.f7597l, c4083kj.f7598m, c4083kj.f7599n, c4083kj.f7588c);
                    } else {
                        iM5210a = C4062jp.m5210a(this.f7498a, c4083kj.f7595j, c4083kj.f7596k, c4083kj.f7597l, c4083kj.f7598m, c4083kj.f7599n, c4083kj.f7588c, c4083kj.f7589d);
                    }
                    i3 = iM5210a;
                    b = 2;
                    i2 = -1;
                } else if (abstractC4082ki instanceof C4086km) {
                    C4086km c4086km = (C4086km) abstractC4082ki;
                    iM5289a = C4072jz.m5289a(this.f7498a, c4086km.m5372b(), c4086km.m5373c(), c4086km.f7611j, c4086km.f7612k, c4086km.f7613l, c4086km.f7588c, c4086km.f7614m, c4086km.f7589d);
                    b2 = 4;
                } else {
                    i2 = -1;
                    b = 0;
                    i3 = -1;
                }
                b = b2;
                i3 = iM5289a;
                i2 = -1;
            }
            if (i3 == i2) {
                return i2;
            }
            iArr[i4] = C4065js.m5231a(this.f7498a, abstractC4082ki.f7593h ? (byte) 1 : (byte) 0, abstractC4082ki.f7594i ? (byte) 1 : (byte) 0, (short) abstractC4082ki.f7592g, b, i3);
        }
        int iMo5169a = this.f7498a.mo5169a(aVar.f7507b);
        int iM5220a = C4063jq.m5220a(this.f7498a, iArr);
        int size2 = aVar.f7512g.size();
        int[] iArr2 = new int[size2];
        for (int i5 = 0; i5 < size2; i5++) {
            AbstractC4082ki abstractC4082ki2 = aVar.f7512g.get(i5);
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - abstractC4082ki2.f7590e) / 1000;
            if (jElapsedRealtime > 32767 || jElapsedRealtime < 0) {
                jElapsedRealtime = 32767;
            }
            if (abstractC4082ki2 instanceof C4084kk) {
                C4084kk c4084kk2 = (C4084kk) abstractC4082ki2;
                iM5282a = C4071jy.m5282a(this.f7498a, c4084kk2.f7600j, c4084kk2.f7601k, (short) jElapsedRealtime);
            } else if (abstractC4082ki2 instanceof C4085kl) {
                C4085kl c4085kl2 = (C4085kl) abstractC4082ki2;
                iM5282a = C4071jy.m5282a(this.f7498a, c4085kl2.f7606j, c4085kl2.f7607k, (short) jElapsedRealtime);
            } else {
                if (abstractC4082ki2 instanceof C4083kj) {
                    C4083kj c4083kj2 = (C4083kj) abstractC4082ki2;
                    iM5282a = C4070jx.m5275a(this.f7498a, c4083kj2.f7595j, c4083kj2.f7596k, c4083kj2.f7597l, (short) jElapsedRealtime);
                    i = 2;
                } else if (abstractC4082ki2 instanceof C4086km) {
                    C4086km c4086km2 = (C4086km) abstractC4082ki2;
                    iM5282a = C4071jy.m5282a(this.f7498a, c4086km2.f7611j, c4086km2.f7612k, (short) jElapsedRealtime);
                } else {
                    iM5282a = 0;
                    i = 0;
                }
                iArr2[i5] = C4064jr.m5227a(this.f7498a, (byte) i, iM5282a);
            }
            i = 1;
            iArr2[i5] = C4064jr.m5227a(this.f7498a, (byte) i, iM5282a);
        }
        return C4063jq.m5219a(this.f7498a, iMo5169a, aVar.f7506a, iM5220a, C4063jq.m5223b(this.f7498a, iArr2));
    }

    /* JADX INFO: renamed from: a */
    public final int m5165a(long j, List<C4089kp> list) {
        m5164b(list);
        int size = list.size();
        if (size <= 0) {
            return -1;
        }
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            C4089kp c4089kp = list.get(i);
            int iMo5169a = this.f7498a.mo5169a(c4089kp.f7628b);
            long j2 = c4089kp.f7627a;
            iArr[i] = C4075kb.m5323a(this.f7498a, j2 == j && j2 != -1, j2, (short) c4089kp.f7629c, iMo5169a, c4089kp.f7633g, (short) c4089kp.f7630d);
        }
        return C4074ka.m5319a(this.f7498a, C4074ka.m5320a(this.f7498a, iArr));
    }

    /* JADX INFO: renamed from: a */
    public static void m5163a(List<AbstractC4082ki> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        for (AbstractC4082ki abstractC4082ki : list) {
            if (abstractC4082ki instanceof C4084kk) {
                C4084kk c4084kk = (C4084kk) abstractC4082ki;
                abstractC4082ki.f7592g = C4078ke.m5341a(C4078ke.m5340a(c4084kk.f7600j, c4084kk.f7601k));
            } else if (abstractC4082ki instanceof C4085kl) {
                C4085kl c4085kl = (C4085kl) abstractC4082ki;
                abstractC4082ki.f7592g = C4078ke.m5341a(C4078ke.m5340a(c4085kl.f7606j, c4085kl.f7607k));
            } else if (abstractC4082ki instanceof C4086km) {
                C4086km c4086km = (C4086km) abstractC4082ki;
                abstractC4082ki.f7592g = C4078ke.m5341a(C4078ke.m5340a(c4086km.f7611j, c4086km.f7612k));
            } else if (abstractC4082ki instanceof C4083kj) {
                C4083kj c4083kj = (C4083kj) abstractC4082ki;
                abstractC4082ki.f7592g = C4078ke.m5341a(C4078ke.m5340a(c4083kj.f7596k, c4083kj.f7597l));
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5164b(List<C4089kp> list) {
        for (C4089kp c4089kp : list) {
            c4089kp.f7633g = C4078ke.m5343b(c4089kp.f7627a);
        }
    }
}
