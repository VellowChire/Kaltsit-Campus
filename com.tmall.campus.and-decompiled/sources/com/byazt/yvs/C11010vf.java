package com.byazt.yvs;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.yvs.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 16})
public class C11010vf implements Comparable {

    /* JADX INFO: renamed from: a */
    public static int f50459a = 2;

    /* JADX INFO: renamed from: cz */
    public static int f50460cz = 0;

    /* JADX INFO: renamed from: dt */
    public static int f50461dt = 0;

    /* JADX INFO: renamed from: i */
    public static int f50462i = 1;

    /* JADX INFO: renamed from: lg */
    public static long f50463lg = 0;

    /* JADX INFO: renamed from: qa */
    public static long f50464qa = 0;

    /* JADX INFO: renamed from: t */
    public static int f50465t = 3;

    /* JADX INFO: renamed from: vf */
    public static int f50466vf = 1;

    /* JADX INFO: renamed from: w */
    public static int f50467w = 2;

    /* JADX INFO: renamed from: fo */
    public long f50468fo;

    /* JADX INFO: renamed from: g */
    public long f50469g;

    /* JADX INFO: renamed from: h */
    public long f50470h;

    /* JADX INFO: renamed from: ju */
    public int f50471ju;

    /* JADX INFO: renamed from: l */
    public long f50472l;

    /* JADX INFO: renamed from: mj */
    public long f50473mj;

    /* JADX INFO: renamed from: y */
    public long f50474y;

    /* JADX INFO: renamed from: z */
    public long f50475z;

    /* JADX INFO: renamed from: vf */
    public long m53783vf() {
        return this.f50475z;
    }

    /* JADX INFO: renamed from: vf */
    public void m53784vf(long j) {
        this.f50475z = j;
    }

    /* JADX INFO: renamed from: a */
    public long m53772a() {
        return this.f50472l;
    }

    /* JADX INFO: renamed from: a */
    public void m53774a(long j) {
        this.f50472l = j;
    }

    /* JADX INFO: renamed from: t */
    public static long m53767t() {
        return f50463lg + m53771w();
    }

    /* JADX INFO: renamed from: dt */
    public static long m53764dt() {
        return f50464qa + m53766mj();
    }

    /* JADX INFO: renamed from: vf */
    public static void m53769vf(int i) {
        C11005a c11005a = new C11005a();
        long jM53755mj = C11009t.m53743t().m53755mj();
        List<C11010vf> listM53725vf = c11005a.m53725vf(jM53755mj);
        Collections.sort(listM53725vf);
        HashSet hashSet = new HashSet();
        if (listM53725vf != null && !listM53725vf.isEmpty()) {
            f50463lg = 0L;
            f50464qa = 0L;
            f50460cz = 0;
            for (C11010vf c11010vf : listM53725vf) {
                if (c11010vf.m53779ju() == f50459a) {
                    f50464qa += m53768vf(c11010vf, jM53755mj);
                } else if (c11010vf.m53779ju() == f50465t) {
                    f50463lg += c11010vf.m53783vf();
                } else if (c11010vf.m53779ju() == f50466vf && c11010vf.f50473mj == jM53755mj) {
                    hashSet.add(Long.valueOf(c11010vf.m53776fo()));
                }
            }
        }
        f50460cz = hashSet.size();
        if (i == f50462i) {
            f50460cz = 1;
        }
        c11005a.m53726vf();
    }

    /* JADX INFO: renamed from: vf */
    private static long m53768vf(C11010vf c11010vf, long j) {
        long j2 = j - 518400000;
        long jM53786y = c11010vf.m53786y();
        if (jM53786y - c11010vf.m53772a() >= j2) {
            return c11010vf.m53772a();
        }
        long j3 = jM53786y - j2;
        if (j3 < 0) {
            return 0L;
        }
        return j3;
    }

    /* JADX INFO: renamed from: i */
    public static int m53765i() {
        int i = f50460cz;
        if (i == 0) {
            return 1;
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static void m53770vf(int i, long j, long j2) {
        C11010vf c11010vf = new C11010vf();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jM53757vf = C11009t.m53743t().m53757vf();
        c11010vf.m53775dt(C11009t.m53743t().m53755mj());
        c11010vf.m53778i(jM53757vf);
        c11010vf.m53773a(i);
        c11010vf.m53782t(jCurrentTimeMillis);
        if (i == f50466vf) {
            c11010vf.m53784vf(0L);
            c11010vf.m53774a(0L);
            c11010vf.m53781mj(0L);
            c11010vf.m53785w(0L);
        } else if (i == f50459a) {
            c11010vf.m53784vf(0L);
            c11010vf.m53774a(j2);
            c11010vf.m53781mj(0L);
            c11010vf.m53785w(jCurrentTimeMillis);
        } else if (i == f50465t) {
            c11010vf.m53784vf(j);
            c11010vf.m53774a(0L);
            c11010vf.m53781mj(jCurrentTimeMillis);
            c11010vf.m53785w(0L);
        }
        new C11005a().insert(c11010vf);
    }

    /* JADX INFO: renamed from: w */
    public static long m53771w() {
        long jM53763y = C11009t.m53743t().m53763y();
        long jCurrentTimeMillis = System.currentTimeMillis() - jM53763y;
        if (C11009t.m53743t().m53753g() > jM53763y) {
            return 0L;
        }
        return jM53763y == 0 ? System.currentTimeMillis() - C11009t.m53743t().m53757vf() : jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: mj */
    public static long m53766mj() {
        long jM53753g = C11009t.m53743t().m53753g();
        if (C11009t.m53743t().m53763y() > jM53753g) {
            return 0L;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - jM53753g;
        if (jM53753g == 0) {
            return 0L;
        }
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: y */
    public long m53786y() {
        return this.f50470h;
    }

    /* JADX INFO: renamed from: t */
    public void m53782t(long j) {
        this.f50470h = j;
    }

    /* JADX INFO: renamed from: g */
    public long m53777g() {
        return this.f50473mj;
    }

    /* JADX INFO: renamed from: dt */
    public void m53775dt(long j) {
        this.f50473mj = j;
    }

    /* JADX INFO: renamed from: fo */
    public long m53776fo() {
        return this.f50474y;
    }

    /* JADX INFO: renamed from: i */
    public void m53778i(long j) {
        this.f50474y = j;
    }

    /* JADX INFO: renamed from: z */
    public long m53787z() {
        return this.f50469g;
    }

    /* JADX INFO: renamed from: w */
    public void m53785w(long j) {
        this.f50469g = j;
    }

    /* JADX INFO: renamed from: l */
    public long m53780l() {
        return this.f50468fo;
    }

    /* JADX INFO: renamed from: mj */
    public void m53781mj(long j) {
        this.f50468fo = j;
    }

    /* JADX INFO: renamed from: ju */
    public int m53779ju() {
        return this.f50471ju;
    }

    /* JADX INFO: renamed from: a */
    public void m53773a(int i) {
        this.f50471ju = i;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null) {
            return 1;
        }
        C11010vf c11010vf = (C11010vf) obj;
        return (this.f50473mj <= c11010vf.f50473mj && this.f50469g <= c11010vf.f50469g && this.f50468fo <= c11010vf.f50468fo) ? 0 : 1;
    }
}
