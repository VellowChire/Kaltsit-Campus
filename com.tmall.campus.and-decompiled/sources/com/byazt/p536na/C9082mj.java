package com.byazt.p536na;

import android.os.Bundle;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.byazt.p303cj.C7367g;
import com.byazt.p303cj.C7381y;
import com.byazt.p479kg.C8607vf;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p742wi.AbstractC10455vf;
import com.byazt.p742wi.C10450fo;
import com.byazt.p742wi.C10451g;
import com.byazt.p742wi.C10456w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: renamed from: com.byazt.na.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 465, 120})
public class C9082mj {

    /* JADX INFO: renamed from: lg */
    public static vf f40248lg;

    /* JADX INFO: renamed from: w */
    public static final AtomicLong f40249w = new AtomicLong(1000);

    /* JADX INFO: renamed from: a */
    public final C7367g f40250a;

    /* JADX INFO: renamed from: dt */
    public C10451g f40251dt;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f40252fo;

    /* JADX INFO: renamed from: g */
    public long f40253g = -1;

    /* JADX INFO: renamed from: h */
    public C10456w f40254h;

    /* JADX INFO: renamed from: i */
    public String f40255i;

    /* JADX INFO: renamed from: ju */
    public String f40256ju;

    /* JADX INFO: renamed from: l */
    public int f40257l;

    /* JADX INFO: renamed from: mj */
    public long f40258mj;

    /* JADX INFO: renamed from: t */
    public C10451g f40259t;

    /* JADX INFO: renamed from: vf */
    public final C7381y f40260vf;

    /* JADX INFO: renamed from: y */
    public int f40261y;

    /* JADX INFO: renamed from: z */
    public long f40262z;

    public C9082mj(C7367g c7367g, C7381y c7381y) {
        this.f40250a = c7367g;
        this.f40260vf = c7381y;
    }

    /* JADX INFO: renamed from: vf */
    public String m42596vf() {
        return this.f40255i;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized Bundle m42595vf(long j, long j2) {
        Bundle bundle;
        if (this.f40260vf.m31117w() && m42594t()) {
            long j3 = this.f40258mj;
            if (j3 > 0 && j - j3 > j2) {
                bundle = new Bundle();
                bundle.putInt("session_no", this.f40257l);
                int i = this.f40261y + 1;
                this.f40261y = i;
                bundle.putInt("send_times", i);
                bundle.putLong("current_duration", (j - this.f40258mj) / 1000);
                bundle.putString("session_start_time", AbstractC10455vf.m51043a(this.f40253g));
                this.f40258mj = j;
            }
        } else {
            bundle = null;
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    public boolean m42593a() {
        return this.f40252fo;
    }

    /* JADX INFO: renamed from: t */
    public boolean m42594t() {
        return m42593a() && this.f40262z == 0;
    }

    /* JADX INFO: renamed from: vf */
    private synchronized void m42590vf(AbstractC10455vf abstractC10455vf, ArrayList<AbstractC10455vf> arrayList, boolean z) {
        try {
            long j = abstractC10455vf instanceof vf ? -1L : abstractC10455vf.f47563a;
            this.f40255i = UUID.randomUUID().toString();
            f40249w.set(1000L);
            this.f40253g = j;
            this.f40252fo = z;
            this.f40262z = 0L;
            this.f40258mj = 0L;
            if (C9549fo.f42876a) {
                C9549fo.m45787vf("startSession, " + this.f40255i + ", hadUi:" + z + " data:" + abstractC10455vf, null);
            }
            if (z) {
                Calendar calendar = Calendar.getInstance();
                StringBuilder sb = new StringBuilder();
                sb.append(calendar.get(1));
                sb.append(calendar.get(2));
                sb.append(calendar.get(5));
                String string = sb.toString();
                if (TextUtils.isEmpty(this.f40256ju)) {
                    this.f40256ju = this.f40260vf.m31110t();
                    this.f40257l = this.f40260vf.m31082dt();
                }
                if (!string.equals(this.f40256ju)) {
                    this.f40256ju = string;
                    this.f40257l = 1;
                } else {
                    this.f40257l++;
                }
                this.f40260vf.m31114vf(string, this.f40257l);
                this.f40261y = 0;
                this.f40258mj = abstractC10455vf.f47563a;
            }
            if (j != -1) {
                C10456w c10456w = new C10456w(false);
                c10456w.f47564dt = this.f40255i;
                c10456w.f47569t = m42588dt();
                c10456w.f47563a = this.f40253g;
                c10456w.f47576h = !this.f40252fo;
                c10456w.f47578ju = this.f40250a.m31062t();
                c10456w.f47579l = this.f40250a.m31053a();
                c10456w.f47571w = C8607vf.m39854z();
                c10456w.f47568mj = C8607vf.m39833fo();
                if (this.f40260vf.m31102ot()) {
                    c10456w.f47572y = C8607vf.m39836i();
                }
                arrayList.add(c10456w);
                this.f40254h = c10456w;
                if (C9549fo.f42876a) {
                    C9549fo.m45787vf("gen launch, " + c10456w.f47564dt + ", hadUi:" + z, null);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m42591vf(AbstractC10455vf abstractC10455vf) {
        if (abstractC10455vf instanceof C10451g) {
            return ((C10451g) abstractC10455vf).m51037fo();
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m42597vf(AbstractC10455vf abstractC10455vf, ArrayList<AbstractC10455vf> arrayList) {
        boolean z = abstractC10455vf instanceof C10451g;
        boolean zM42591vf = m42591vf(abstractC10455vf);
        boolean z2 = true;
        if (this.f40253g == -1) {
            m42590vf(abstractC10455vf, arrayList, m42591vf(abstractC10455vf));
        } else if (!this.f40252fo && zM42591vf) {
            m42590vf(abstractC10455vf, arrayList, true);
        } else {
            long j = this.f40262z;
            if (j == 0 || abstractC10455vf.f47563a <= j + this.f40260vf.m31103p()) {
                if (this.f40253g > abstractC10455vf.f47563a + C4559i.l.f11439a) {
                    m42590vf(abstractC10455vf, arrayList, zM42591vf);
                } else {
                    z2 = false;
                }
            } else if (!C9552ju.m45796a() && C9552ju.m45813vf()) {
                m42590vf(abstractC10455vf, arrayList, zM42591vf);
            }
        }
        if (z) {
            C10451g c10451g = (C10451g) abstractC10455vf;
            if (c10451g.m51037fo()) {
                this.f40262z = 0L;
                arrayList.add(abstractC10455vf);
                if (TextUtils.isEmpty(c10451g.f47542ju)) {
                    C10451g c10451g2 = this.f40251dt;
                    if (c10451g2 != null && (c10451g.f47563a - c10451g2.f47563a) - c10451g2.f47543l < 500) {
                        c10451g.f47542ju = c10451g2.f47540h;
                    } else {
                        C10451g c10451g3 = this.f40259t;
                        if (c10451g3 != null && (c10451g.f47563a - c10451g3.f47563a) - c10451g3.f47543l < 500) {
                            c10451g.f47542ju = c10451g3.f47540h;
                        }
                    }
                }
            } else {
                Bundle bundleM42595vf = m42595vf(abstractC10455vf.f47563a, 0L);
                if (bundleM42595vf != null) {
                    C8607vf.m39846vf("play_session", bundleM42595vf);
                }
                this.f40262z = c10451g.f47563a;
                arrayList.add(abstractC10455vf);
                if (c10451g.m51038z()) {
                    this.f40259t = c10451g;
                } else {
                    this.f40251dt = c10451g;
                    this.f40259t = null;
                }
            }
        } else if (!(abstractC10455vf instanceof vf)) {
            arrayList.add(abstractC10455vf);
        }
        m42592a(abstractC10455vf);
        return z2;
    }

    /* JADX INFO: renamed from: a */
    public void m42592a(AbstractC10455vf abstractC10455vf) {
        if (abstractC10455vf != null) {
            if (this.f40260vf.m31102ot()) {
                abstractC10455vf.f47572y = C8607vf.m39836i();
            }
            abstractC10455vf.f47571w = C8607vf.m39854z();
            abstractC10455vf.f47568mj = C8607vf.m39833fo();
            abstractC10455vf.f47564dt = this.f40255i;
            abstractC10455vf.f47569t = m42588dt();
        }
    }

    /* JADX INFO: renamed from: dt */
    public static long m42588dt() {
        return f40249w.incrementAndGet();
    }

    /* JADX INFO: renamed from: com.byazt.na.mj$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 465, MediaPlayer.MEDIA_PLAYER_OPTION_SECURE_BUFFER_THRESHOLD})
    public static class vf extends C10450fo {
        private vf() {
        }
    }

    /* JADX INFO: renamed from: i */
    public static vf m42589i() {
        if (f40248lg == null) {
            f40248lg = new vf();
        }
        f40248lg.f47563a = System.currentTimeMillis();
        return f40248lg;
    }
}
