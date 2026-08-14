package com.byazt.p478ke;

import android.text.TextUtils;
import com.byazt.p472jy.C8581vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p791yk.C10922vf;
import com.byazt.xlh.InterfaceC10751t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.ke.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ABR_PROBE_COUNT, 16})
public class C8601vf {

    /* JADX INFO: renamed from: a */
    public static volatile C8601vf f38150a;

    /* JADX INFO: renamed from: dt */
    public long f38151dt;

    /* JADX INFO: renamed from: i */
    public long f38152i;

    /* JADX INFO: renamed from: w */
    public String f38155w;

    /* JADX INFO: renamed from: vf */
    public final String f38154vf = C8601vf.class.getSimpleName();

    /* JADX INFO: renamed from: t */
    public final InterfaceC10751t f38153t = C8581vf.m39680i();

    private C8601vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C8601vf m39800vf() {
        if (f38150a == null) {
            synchronized (C8601vf.class) {
                try {
                    if (f38150a == null) {
                        f38150a = new C8601vf();
                    }
                } finally {
                }
            }
        }
        return f38150a;
    }

    /* JADX INFO: renamed from: vf */
    public void m39809vf(long j) {
        try {
            if (this.f38153t.getLong("first_install_time", -1L) == -1) {
                long j2 = C8581vf.m39682vf().getLong("first_install_time", -1L);
                if (j2 != -1) {
                    j = j2;
                }
                this.f38153t.put("first_install_time", j);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public long m39801a() {
        try {
            long jCurrentTimeMillis = this.f38153t.getLong("first_install_time", -1L);
            if (jCurrentTimeMillis == -1) {
                jCurrentTimeMillis = C8581vf.m39682vf().getLong("first_install_time", -1L);
                if (jCurrentTimeMillis == -1) {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                this.f38153t.put("first_install_time", jCurrentTimeMillis);
            }
            return jCurrentTimeMillis;
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return 0L;
        }
    }

    /* JADX INFO: renamed from: t */
    public synchronized void m39808t() {
        this.f38153t.put("discard_num", this.f38153t.getInt("discard_num", 0) + 1);
    }

    /* JADX INFO: renamed from: dt */
    public synchronized int m39802dt() {
        return this.f38153t.getInt("discard_num", 0);
    }

    /* JADX INFO: renamed from: i */
    public synchronized void m39805i() {
        this.f38153t.put("discard_num", 0);
    }

    /* JADX INFO: renamed from: w */
    public void m39811w() {
        this.f38151dt = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: mj */
    public void m39807mj() {
        this.f38152i = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: y */
    public long m39812y() {
        long j = this.f38152i - this.f38151dt;
        C8651a.m40000a(this.f38154vf, "InitMethodDuration = ".concat(String.valueOf(j)));
        return j;
    }

    /* JADX INFO: renamed from: g */
    public long m39804g() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f38151dt;
        C8651a.m40000a(this.f38154vf, "SplashRequestDuration = ".concat(String.valueOf(jCurrentTimeMillis)));
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: fo */
    public long m39803fo() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f38151dt;
        C8651a.m40000a(this.f38154vf, "SplashFillDuration = ".concat(String.valueOf(jCurrentTimeMillis)));
        return jCurrentTimeMillis;
    }

    /* JADX INFO: renamed from: vf */
    public void m39810vf(String str) {
        this.f38155w = str;
    }

    /* JADX INFO: renamed from: z */
    public boolean m39813z() {
        return TextUtils.isEmpty(this.f38155w);
    }

    /* JADX INFO: renamed from: l */
    public boolean m39806l() {
        String str = this.f38155w;
        String str2 = C10922vf.f49563t;
        boolean zEquals = TextUtils.equals(str, str2);
        C8651a.m40000a(this.f38154vf, "canUploadInitDuration = " + zEquals + " 当sessionId = " + str2 + " 存储的sessionId = " + this.f38155w);
        return !zEquals;
    }
}
