package com.octopus.p1218ad.internal;

import com.octopus.p1218ad.C17080R;
import com.octopus.p1218ad.internal.p1259b.C17227c;
import com.octopus.p1218ad.internal.p1259b.C17228d;
import com.octopus.p1218ad.internal.p1260c.C17238f;
import com.octopus.p1218ad.internal.p1264e.C17292f;
import com.octopus.p1218ad.internal.p1264e.C17293g;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.internal.c */
/* JADX INFO: compiled from: AdFetcher.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17232c {

    /* JADX INFO: renamed from: d */
    private final InterfaceC17194a f63657d;

    /* JADX INFO: renamed from: e */
    private AbstractC17308s f63658e;

    /* JADX INFO: renamed from: a */
    private int f63654a = -1;

    /* JADX INFO: renamed from: b */
    private long f63655b = -1;

    /* JADX INFO: renamed from: c */
    private long f63656c = -1;

    /* JADX INFO: renamed from: f */
    private a f63659f = a.STOPPED;

    /* JADX INFO: renamed from: g */
    private boolean f63660g = false;

    /* JADX INFO: renamed from: com.octopus.ad.internal.c$a */
    /* JADX INFO: compiled from: AdFetcher.java */
    public enum a {
        STOPPED,
        SINGLE_REQUEST,
        AUTO_REFRESH
    }

    public C17232c(InterfaceC17194a interfaceC17194a) {
        this.f63657d = interfaceC17194a;
        C17177f.m74453d("OctopusAd_Time", "AdFetcher 开始");
    }

    /* JADX INFO: renamed from: a */
    public void m75041a(int i, String str) {
        boolean z = this.f63654a != i;
        this.f63654a = i;
        if (!z || this.f63659f.equals(a.STOPPED)) {
            return;
        }
        C17238f.m75098b(C17238f.f63732a, "AdFetcher refresh mPeriod changed to " + this.f63654a);
        C17238f.m75098b(C17238f.f63732a, "Resetting AdFetcher");
        m75040a();
        m75042a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m75040a() {
        AbstractC17308s abstractC17308s = this.f63658e;
        if (abstractC17308s != null) {
            abstractC17308s.mo74782c();
            this.f63658e = null;
        }
        C17238f.m75098b(C17238f.f63732a, C17238f.m75089a(C17080R.string.stop));
        this.f63656c = System.currentTimeMillis();
        this.f63659f = a.STOPPED;
    }

    /* JADX INFO: renamed from: b */
    public void m75043b() {
        this.f63660g = true;
    }

    /* JADX INFO: renamed from: a */
    public void m75042a(String str) {
        C17238f.m75098b(C17238f.f63732a, C17238f.m75089a(C17080R.string.start));
        int i = AnonymousClass1.f63661a[this.f63659f.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            C17238f.m75095a(C17238f.f63732a, C17238f.m75089a(C17080R.string.fetcher_start_single));
            m75044b(str);
            return;
        }
        if (this.f63654a <= 0) {
            C17238f.m75095a(C17238f.f63732a, C17238f.m75089a(C17080R.string.fetcher_start_single));
            m75044b(str);
            this.f63659f = a.SINGLE_REQUEST;
        } else {
            m75044b(str);
            this.f63659f = a.AUTO_REFRESH;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m75045c() {
        this.f63655b = -1L;
        this.f63656c = -1L;
    }

    /* JADX INFO: renamed from: b */
    public void m75044b(String str) {
        InterfaceC17194a interfaceC17194a;
        try {
            if (!this.f63660g && (interfaceC17194a = this.f63657d) != null && interfaceC17194a.mo74627a()) {
                this.f63655b = System.currentTimeMillis();
                switch (AnonymousClass1.f63662b[this.f63657d.getMediaType().ordinal()]) {
                    case 1:
                        this.f63658e = new C17295f((C17293g) this.f63657d, str);
                        break;
                    case 2:
                    case 3:
                    case 4:
                        this.f63658e = new C17295f((C17292f) this.f63657d, str);
                        break;
                    case 5:
                    case 6:
                    case 7:
                        this.f63658e = new C17228d((C17227c) this.f63657d, str);
                        break;
                    case 8:
                        this.f63658e = new C17307r(str);
                        break;
                }
                this.f63658e.mo74777a();
            }
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
        }
    }

    /* JADX INFO: renamed from: com.octopus.ad.internal.c$1, reason: invalid class name */
    /* JADX INFO: compiled from: AdFetcher.java */
    public static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f63661a;

        /* JADX INFO: renamed from: b */
        static final /* synthetic */ int[] f63662b;

        static {
            int[] iArr = new int[EnumC17305p.values().length];
            f63662b = iArr;
            try {
                iArr[EnumC17305p.SPLASH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f63662b[EnumC17305p.INTERSTITIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f63662b[EnumC17305p.FULLSCREEN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f63662b[EnumC17305p.REWARD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f63662b[EnumC17305p.NATIVE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f63662b[EnumC17305p.BANNER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f63662b[EnumC17305p.DRAW.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f63662b[EnumC17305p.PREFETCH.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[a.values().length];
            f63661a = iArr2;
            try {
                iArr2[a.STOPPED.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f63661a[a.SINGLE_REQUEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f63661a[a.AUTO_REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }
}
