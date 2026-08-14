package com.byazt.yvs;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.yvs.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_CLIP_HEAACV2_FIRSTPTS_PACKET, 73})
public class C11007i {

    /* JADX INFO: renamed from: a */
    public static int f50421a = 0;

    /* JADX INFO: renamed from: dt */
    public static int f50422dt = 2;

    /* JADX INFO: renamed from: i */
    public static int f50423i = 3;

    /* JADX INFO: renamed from: t */
    public static int f50424t = 1;

    /* JADX INFO: renamed from: vf */
    public static int f50425vf = -1;

    /* JADX INFO: renamed from: w */
    public int f50429w = f50425vf;

    /* JADX INFO: renamed from: mj */
    public long f50428mj = 0;

    /* JADX INFO: renamed from: y */
    public long f50430y = 0;

    /* JADX INFO: renamed from: g */
    public long f50427g = 0;

    /* JADX INFO: renamed from: fo */
    public final List<C11011w> f50426fo = new ArrayList();

    /* JADX INFO: renamed from: vf */
    public void m53739vf(long j) {
        this.f50429w = f50421a;
        this.f50428mj = j;
    }

    /* JADX INFO: renamed from: a */
    public void m53734a(long j) {
        int i;
        int i2 = this.f50429w;
        if (i2 == f50425vf || i2 == (i = f50423i)) {
            return;
        }
        this.f50429w = i;
        this.f50427g = j;
    }

    /* JADX INFO: renamed from: t */
    public void m53736t(long j) {
        int i;
        int i2 = this.f50429w;
        if (i2 == f50425vf || i2 == (i = f50422dt) || i2 == f50423i) {
            return;
        }
        this.f50429w = i;
        this.f50430y = j;
    }

    /* JADX INFO: renamed from: dt */
    public void m53735dt(long j) {
        int i = this.f50429w;
        if (i == f50425vf || i != f50422dt) {
            return;
        }
        this.f50429w = f50424t;
        this.f50426fo.add(new C11011w(this.f50430y, j));
        this.f50430y = 0L;
    }

    /* JADX INFO: renamed from: vf */
    public long m53738vf(long j, long j2) {
        long j3;
        long j4;
        long jM53788a;
        long j5 = this.f50427g;
        if (j5 != 0 && j > j5) {
            return 0L;
        }
        int i = 0;
        for (C11011w c11011w : this.f50426fo) {
            if (c11011w.m53788a() > j) {
                if (j < c11011w.m53789vf()) {
                    j4 = i;
                    jM53788a = c11011w.m53788a() - c11011w.m53789vf();
                } else {
                    j4 = i;
                    jM53788a = c11011w.m53788a() - j;
                }
                i = (int) (j4 + jM53788a);
            }
        }
        long j6 = this.f50428mj;
        if (j6 < j) {
            long j7 = this.f50430y;
            if (j7 == 0) {
                j7 = this.f50427g;
                if (j7 == 0) {
                    j3 = j2 - j;
                }
            } else if (j7 <= j) {
                return 0L;
            }
            return (j7 - j) - ((long) i);
        }
        long j8 = this.f50430y;
        if (j8 == 0) {
            j8 = this.f50427g;
            if (j8 == 0) {
                j3 = j2 - j6;
            }
        } else if (j8 <= j6) {
            return 0L;
        }
        return (j8 - j6) - ((long) i);
        return j3 - ((long) i);
    }

    /* JADX INFO: renamed from: vf */
    public int m53737vf() {
        return this.f50429w;
    }
}
