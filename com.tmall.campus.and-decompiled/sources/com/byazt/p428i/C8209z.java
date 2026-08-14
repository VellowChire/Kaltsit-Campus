package com.byazt.p428i;

import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.byazt.i.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 73, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8209z {

    /* JADX INFO: renamed from: vf */
    public static final String f35854vf = "z";

    /* JADX INFO: renamed from: a */
    public final C8199dt f35855a;

    /* JADX INFO: renamed from: dt */
    public final AtomicReference<EnumC8203l> f35856dt;

    /* JADX INFO: renamed from: i */
    public AtomicReference<EnumC8203l> f35857i;

    /* JADX INFO: renamed from: mj */
    public int f35858mj;

    /* JADX INFO: renamed from: t */
    public volatile boolean f35859t;

    /* JADX INFO: renamed from: w */
    public final ArrayList<Object> f35860w;

    /* JADX INFO: renamed from: com.byazt.i.z$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 73, MediaPlayer.MEDIA_PLAYER_OPTION_SET_FFMPEG_LOG_LEVEL})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C8209z f35862vf = new C8209z(null);
    }

    public /* synthetic */ C8209z(AnonymousClass1 anonymousClass1) {
        this();
    }

    /* JADX INFO: renamed from: vf */
    public static C8209z m37256vf() {
        return vf.f35862vf;
    }

    private C8209z() {
        this.f35855a = new C8199dt(0.05d);
        this.f35859t = false;
        this.f35856dt = new AtomicReference<>(EnumC8203l.UNKNOWN);
        this.f35860w = new ArrayList<>();
    }

    /* JADX INFO: renamed from: vf */
    public synchronized void m37258vf(long j, long j2) {
        double d = ((j * 1.0d) / j2) * 8.0d;
        if (j2 == 0 || d < 3.0d) {
            return;
        }
        try {
            this.f35855a.m37243vf(d);
            EnumC8203l enumC8203lM37257a = m37257a();
            if (this.f35859t) {
                this.f35858mj++;
                if (enumC8203lM37257a != this.f35857i.get()) {
                    this.f35859t = false;
                    this.f35858mj = 1;
                }
                if (this.f35858mj >= 5.0d && m37254t()) {
                    this.f35859t = false;
                    this.f35858mj = 1;
                    this.f35856dt.set(this.f35857i.get());
                    m37253dt();
                }
                return;
            }
            if (this.f35856dt.get() != enumC8203lM37257a) {
                this.f35859t = true;
                this.f35857i = new AtomicReference<>(enumC8203lM37257a);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: t */
    private boolean m37254t() {
        double d;
        if (this.f35855a == null) {
            return false;
        }
        try {
            int i = AnonymousClass1.f35861vf[this.f35856dt.get().ordinal()];
            double d2 = 150.0d;
            if (i == 1) {
                d = 0.0d;
            } else if (i == 2) {
                d2 = 550.0d;
                d = 150.0d;
            } else if (i == 3) {
                d = 550.0d;
                d2 = 2000.0d;
            } else {
                if (i != 4) {
                    return true;
                }
                d2 = 3.4028234663852886E38d;
                d = 2000.0d;
            }
            double dM37242vf = this.f35855a.m37242vf();
            if (dM37242vf > d2) {
                if (dM37242vf > d2 * 1.25d) {
                    return true;
                }
            } else if (dM37242vf < d * 0.8d) {
                return true;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return false;
    }

    /* JADX INFO: renamed from: com.byazt.i.z$1, reason: invalid class name */
    @InterfaceC10114vf(m49241vf = {0, 1, 73, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RANGE_TIME})
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: vf */
        public static final /* synthetic */ int[] f35861vf;

        static {
            int[] iArr = new int[EnumC8203l.values().length];
            f35861vf = iArr;
            try {
                iArr[EnumC8203l.POOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f35861vf[EnumC8203l.MODERATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f35861vf[EnumC8203l.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f35861vf[EnumC8203l.EXCELLENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized EnumC8203l m37257a() {
        C8199dt c8199dt = this.f35855a;
        if (c8199dt == null) {
            return EnumC8203l.UNKNOWN;
        }
        try {
            return m37255vf(c8199dt.m37242vf());
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return EnumC8203l.UNKNOWN;
        }
    }

    /* JADX INFO: renamed from: vf */
    private EnumC8203l m37255vf(double d) {
        if (d < 0.0d) {
            return EnumC8203l.UNKNOWN;
        }
        if (d < 150.0d) {
            return EnumC8203l.POOR;
        }
        if (d < 550.0d) {
            return EnumC8203l.MODERATE;
        }
        if (d < 2000.0d) {
            return EnumC8203l.GOOD;
        }
        return EnumC8203l.EXCELLENT;
    }

    /* JADX INFO: renamed from: dt */
    private void m37253dt() {
        try {
            int size = this.f35860w.size();
            for (int i = 0; i < size; i++) {
                this.f35860w.get(i);
                this.f35856dt.get();
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
    }
}
