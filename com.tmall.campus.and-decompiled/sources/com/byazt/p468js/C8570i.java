package com.byazt.p468js;

import android.os.SystemClock;
import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.js.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 700, 73})
public class C8570i {

    /* JADX INFO: renamed from: dt */
    public long f37902dt;

    /* JADX INFO: renamed from: g */
    public String f37904g;

    /* JADX INFO: renamed from: i */
    public long f37905i;

    /* JADX INFO: renamed from: mj */
    public long f37908mj;

    /* JADX INFO: renamed from: t */
    public long f37909t;

    /* JADX INFO: renamed from: vf */
    public int f37910vf;

    /* JADX INFO: renamed from: w */
    public long f37911w;

    /* JADX INFO: renamed from: y */
    public C7088k f37912y;

    /* JADX INFO: renamed from: a */
    public AtomicBoolean f37901a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: fo */
    public AtomicLong f37903fo = new AtomicLong(0);

    /* JADX INFO: renamed from: z */
    public AtomicInteger f37913z = new AtomicInteger(0);

    /* JADX INFO: renamed from: l */
    public AtomicLong f37907l = new AtomicLong(0);

    /* JADX INFO: renamed from: ju */
    public volatile boolean f37906ju = false;

    /* JADX INFO: renamed from: t */
    private boolean m39579t(int i) {
        return i == 56 || i == 51 || i == 52 || i == 57 || i == 55 || i == 53 || i == 54;
    }

    public C8570i(C7088k c7088k, String str) {
        this.f37912y = c7088k;
        this.f37904g = str;
    }

    /* JADX INFO: renamed from: vf */
    public void m39586vf(boolean z) {
        this.f37906ju = z;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m39587vf() {
        return this.f37906ju;
    }

    /* JADX INFO: renamed from: vf */
    private void m39580vf(long j) {
        if (this.f37909t <= 0) {
            this.f37909t = j;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39574a(long j) {
        if (this.f37902dt <= 0) {
            this.f37902dt = j;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m39578t(long j) {
        if (this.f37905i <= 0) {
            this.f37905i = j;
        }
    }

    /* JADX INFO: renamed from: dt */
    private void m39575dt(long j) {
        if (this.f37911w <= 0) {
            this.f37911w = j;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m39577i(long j) {
        if (this.f37908mj <= 0) {
            this.f37908mj = j;
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m39585vf(int i) {
        if (m39576dt(i)) {
            return;
        }
        int i2 = this.f37913z.get();
        StringBuilder sb = new StringBuilder("index:");
        int i3 = this.f37910vf + 1;
        this.f37910vf = i3;
        sb.append(i3);
        sb.append(" lifeScene:");
        sb.append(i2);
        sb.append(" scene:");
        sb.append(i);
        sb.append(" showTs:");
        sb.append(this.f37907l);
        C8826qa.m41136vf("xgc_ad", sb.toString());
        if (i2 != 13 && i2 != 15 && this.f37907l.get() != 0) {
            m39581vf(SystemClock.elapsedRealtime(), i);
        } else if (i2 == 14) {
            C10944h.m53426vf().m53473vf(this.f37912y, "attach");
        } else {
            C8826qa.m41136vf("ast", "no need report");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m39573a(int i) {
        this.f37913z.set(i);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime == 0) {
            C10944h.m53426vf().m53473vf(this.f37912y, "currentElapsedRealTime");
        }
        switch (i) {
            case 11:
                this.f37903fo.set(jElapsedRealtime);
                this.f37907l.set(jElapsedRealtime);
                break;
            case 12:
                if (this.f37907l.get() != 0) {
                    this.f37903fo.set(jElapsedRealtime);
                }
                break;
            case 13:
                if (this.f37907l.get() != 0) {
                    m39581vf(jElapsedRealtime, i);
                }
                break;
            case 15:
                if (this.f37903fo.get() != 0 && this.f37913z.get() != 14) {
                    m39581vf(jElapsedRealtime, i);
                    break;
                }
                break;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m39581vf(long j, int i) {
        C8567dt.m39507vf(String.valueOf(j - (this.f37903fo.get() == 0 ? this.f37907l : this.f37903fo).get()), this.f37912y, this.f37904g, i, m39582a());
        this.f37903fo.set(0L);
    }

    /* JADX INFO: renamed from: dt */
    private boolean m39576dt(int i) {
        return !this.f37906ju && m39579t(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m39584vf(float f, int i) {
        if (m39576dt(i)) {
            return;
        }
        m39583vf(f);
        m39573a(i);
    }

    /* JADX INFO: renamed from: vf */
    public void m39583vf(float f) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (f >= 1.0f) {
            m39580vf(jCurrentTimeMillis);
            m39574a(jCurrentTimeMillis);
            m39578t(jCurrentTimeMillis);
            m39575dt(jCurrentTimeMillis);
            m39577i(jCurrentTimeMillis);
            return;
        }
        double d = f;
        if (d >= 0.75d) {
            m39580vf(jCurrentTimeMillis);
            m39574a(jCurrentTimeMillis);
            m39578t(jCurrentTimeMillis);
            m39575dt(jCurrentTimeMillis);
            return;
        }
        if (d >= 0.5d) {
            m39580vf(jCurrentTimeMillis);
            m39574a(jCurrentTimeMillis);
            m39578t(jCurrentTimeMillis);
        } else if (d >= 0.25d) {
            m39580vf(jCurrentTimeMillis);
            m39574a(jCurrentTimeMillis);
        } else if (f > 0.0f) {
            m39580vf(jCurrentTimeMillis);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Long> m39582a() {
        HashMap map = new HashMap();
        try {
            long j = this.f37909t;
            if (j > 0) {
                map.put("show_start", Long.valueOf(j));
                long j2 = this.f37902dt;
                if (j2 > 0) {
                    map.put("show_firstQuartile", Long.valueOf(j2));
                    long j3 = this.f37905i;
                    if (j3 > 0) {
                        map.put("show_mid", Long.valueOf(j3));
                        long j4 = this.f37911w;
                        if (j4 > 0) {
                            map.put("show_thirdQuartile", Long.valueOf(j4));
                            long j5 = this.f37908mj;
                            if (j5 > 0) {
                                map.put("show_full", Long.valueOf(j5));
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return map;
    }
}
