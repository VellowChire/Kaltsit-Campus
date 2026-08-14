package com.anythink.core.common;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRealTimeFilter;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATAdStatusInfo;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.api.BaseAd;
import com.anythink.core.api.ErrorCode;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.C4600h;
import com.anythink.core.common.C4808j;
import com.anythink.core.common.p114a.C4523c;
import com.anythink.core.common.p115b.C4539c;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p115b.C4542f;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p117d.C4561k;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.InterfaceC4551a;
import com.anythink.core.common.p121h.AbstractC4651bw;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4604ac;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4645bq;
import com.anythink.core.common.p121h.C4646br;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4654bz;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4657cb;
import com.anythink.core.common.p121h.C4659cd;
import com.anythink.core.common.p121h.C4662d;
import com.anythink.core.common.p121h.C4666h;
import com.anythink.core.common.p121h.C4671m;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p121h.C4684z;
import com.anythink.core.common.p181p.C5067a;
import com.anythink.core.common.p181p.InterfaceC5069c;
import com.anythink.core.common.p181p.InterfaceC5070d;
import com.anythink.core.common.p191u.C5159e;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5172ac;
import com.anythink.core.common.p202v.C5177ah;
import com.anythink.core.common.p202v.C5197k;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.p202v.p204b.C5182a;
import com.anythink.core.common.p205w.C5242h;
import com.anythink.core.common.p205w.C5243i;
import com.anythink.core.common.p205w.p211b.C5233e;
import com.anythink.core.common.p205w.p211b.C5235g;
import com.anythink.core.common.p205w.p211b.C5236h;
import com.anythink.core.common.p205w.p211b.InterfaceC5230b;
import com.anythink.core.debugger.CoreDebuggerManager;
import com.anythink.core.p102a.C4439a;
import com.anythink.core.p102a.C4441c;
import com.anythink.core.p102a.C4442d;
import com.anythink.core.p109c.C4504b;
import com.anythink.core.p215e.C5273l;
import com.anythink.core.p215e.C5275n;
import com.anythink.core.p215e.C5282u;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.common.f */
/* JADX INFO: loaded from: classes2.dex */
public final class C4575f {

    /* JADX INFO: renamed from: a */
    protected Context f11911a;

    /* JADX INFO: renamed from: b */
    protected String f11912b;

    /* JADX INFO: renamed from: d */
    protected boolean f11914d;

    /* JADX INFO: renamed from: g */
    C4922n f11917g;

    /* JADX INFO: renamed from: i */
    InterfaceC5069c f11919i;

    /* JADX INFO: renamed from: j */
    InterfaceC5070d f11920j;

    /* JADX INFO: renamed from: n */
    private boolean f11924n;

    /* JADX INFO: renamed from: o */
    private long f11925o;

    /* JADX INFO: renamed from: q */
    private ATAdRequest f11927q;

    /* JADX INFO: renamed from: r */
    private C4619ar f11928r;

    /* JADX INFO: renamed from: l */
    private final String f11922l = C4575f.class.getSimpleName();

    /* JADX INFO: renamed from: e */
    protected String f11915e = "";

    /* JADX INFO: renamed from: m */
    private String f11923m = "";

    /* JADX INFO: renamed from: p */
    private boolean f11926p = false;

    /* JADX INFO: renamed from: f */
    protected int f11916f = 1;

    /* JADX INFO: renamed from: k */
    C4600h.d f11921k = new C4600h.d() { // from class: com.anythink.core.common.f.5
        @Override // com.anythink.core.common.C4600h.d
        /* JADX INFO: renamed from: a */
        public final void mo8469a(C4595g c4595g) {
            if (c4595g != null) {
                c4595g.m8715b();
            }
        }
    };

    /* JADX INFO: renamed from: c */
    protected ConcurrentHashMap<String, C4595g> f11913c = new ConcurrentHashMap<>(5);

    /* JADX INFO: renamed from: h */
    final List<C4654bz> f11918h = Collections.synchronizedList(new ArrayList(2));

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ boolean m8423g(C4575f c4575f) {
        c4575f.f11924n = false;
        return false;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ long m8424h(C4575f c4575f) {
        c4575f.f11925o = 0L;
        return 0L;
    }

    /* JADX INFO: renamed from: a */
    public final void m8442a(InterfaceC5069c interfaceC5069c) {
        this.f11919i = interfaceC5069c;
    }

    /* JADX INFO: renamed from: a */
    private void m8400a(InterfaceC5070d interfaceC5070d) {
        this.f11920j = interfaceC5070d;
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC5070d m8434a() {
        return this.f11920j;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x003e A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:7:0x000f, B:25:0x0045, B:24:0x003e, B:12:0x0022, B:17:0x002e, B:26:0x004c), top: B:31:0x000f }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C4575f m8382a(Context context, String str, String str2) {
        byte b;
        C4575f c4575fM13867a = C5125t.m13864a().m13867a(str, str2);
        if (c4575fM13867a == null) {
            synchronized (C4575f.class) {
                if (c4575fM13867a == null) {
                    try {
                        c4575fM13867a = new C4575f(context, str);
                        int iHashCode = str2.hashCode();
                        if (iHashCode != 49) {
                            b = (iHashCode == 51 && str2.equals("3")) ? (byte) 1 : (byte) -1;
                            if (b != 0 || b == 1) {
                                c4575fM13867a.f11920j = new C5067a(str, str2);
                            }
                            C5125t.m13864a().m13872a(str, str2, c4575fM13867a);
                        } else {
                            if (str2.equals("1")) {
                                b = 0;
                            }
                            if (b != 0) {
                                c4575fM13867a.f11920j = new C5067a(str, str2);
                                C5125t.m13864a().m13872a(str, str2, c4575fM13867a);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        return c4575fM13867a;
    }

    private C4575f(Context context, String str) {
        this.f11911a = context.getApplicationContext();
        this.f11912b = str;
        if (C4569s.m8182b().m8317g() == null) {
            C4569s.m8182b().m8254a(this.f11911a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m8449b() {
        synchronized (this.f11918h) {
            this.f11918h.clear();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8440a(C4654bz c4654bz, C5273l c5273l) {
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f11912b);
        if (c5273lM15749a != null) {
            if (c5273l == null) {
                return;
            }
            if (!TextUtils.equals(c5273lM15749a.m15665al(), c5273l.m15665al()) && !c5273lM15749a.m15383aY()) {
                return;
            }
        }
        synchronized (this.f11918h) {
            this.f11918h.add(c4654bz);
        }
    }

    /* JADX INFO: renamed from: c */
    public final int m8451c() {
        List<C4654bz> list = this.f11918h;
        int i = 0;
        if (list != null) {
            synchronized (list) {
                try {
                    Iterator<C4654bz> it = this.f11918h.iterator();
                    while (it.hasNext()) {
                        C4654bz next = it.next();
                        if (next == null || !next.m9842a()) {
                            it.remove();
                        } else {
                            i++;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: d */
    public final void m8454d() {
        List<C4654bz> list = this.f11918h;
        if (list != null) {
            synchronized (list) {
                try {
                    if (this.f11918h.size() > 0) {
                        this.f11918h.remove(0);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m8455e() {
        this.f11924n = false;
        this.f11925o = 0L;
        this.f11926p = false;
    }

    /* JADX INFO: renamed from: f */
    public final void m8456f() {
        C5273l c5273lM15756b = C5275n.m15745a(this.f11911a).m15756b(this.f11912b);
        if (this.f11924n || c5273lM15756b == null) {
            return;
        }
        this.f11924n = true;
        this.f11925o = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: k */
    private boolean m8426k() {
        return System.currentTimeMillis() - this.f11925o <= 2000;
    }

    /* JADX INFO: renamed from: a */
    public final void m8443a(String str) {
        this.f11913c.remove(str);
    }

    /* JADX INFO: renamed from: b */
    public final C4595g m8446b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f11913c.get(str);
    }

    /* JADX INFO: renamed from: a */
    public final void m8444a(String str, double d, C4652bx c4652bx) {
        C4595g c4595g = this.f11913c.get(str);
        if (c4595g != null) {
            c4595g.m8705a(d, c4652bx);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m8457g() {
        C4595g c4595g;
        if (this.f11914d) {
            return true;
        }
        return (TextUtils.isEmpty(this.f11915e) || (c4595g = this.f11913c.get(this.f11915e)) == null || c4595g.m8716c()) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public final String m8458h() {
        return this.f11915e;
    }

    /* JADX INFO: renamed from: i */
    public final ATAdRequest m8459i() {
        return this.f11927q;
    }

    /* JADX INFO: renamed from: l */
    private C4619ar m8427l() {
        return this.f11928r;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m8437a(final Context context, final String str, final String str2, final C4619ar c4619ar, final InterfaceC4551a interfaceC4551a) {
        final long j;
        if (!C4569s.m8182b().m8225B()) {
            C4569s.m8182b().f11753c = true;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (c4619ar != null) {
            long j2 = c4619ar.f12595n;
            j = j2 != 0 ? j2 : jElapsedRealtime;
        }
        final Map<String, Object> mapM13880b = C5125t.m13864a().m13880b(str2);
        final int[] iArr = {0};
        if (mapM13880b.containsKey(AbstractC4651bw.f12891X)) {
            try {
                iArr[0] = ((Integer) mapM13880b.get(AbstractC4651bw.f12891X)).intValue();
            } catch (Throwable unused) {
            }
        }
        int i = c4619ar.f12584c;
        if (i == 0 || i == 3) {
            StackTraceElement[] stackTrace = new Throwable().getStackTrace();
            C5125t.m13864a().m13878a(str2, stackTrace);
            if (!TextUtils.equals(str, "4")) {
                C5125t.m13864a().m13876a(str2, C5201o.m14612a(stackTrace));
            }
        }
        C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.common.f.1
            @Override // java.lang.Runnable
            public final void run() {
                String strM14607a;
                long j3;
                C5273l c5273l;
                int iM7367a;
                C5273l c5273lM15758c;
                synchronized (C4575f.this) {
                    try {
                        C4569s.m8182b();
                        C4569s.m8201e(C4575f.this.f11911a);
                        if (!C4575f.this.m8457g() || c4619ar.f12584c == 0) {
                            if (C4575f.m8406a(C4575f.this) || c4619ar.f12584c != 5) {
                                if (C4575f.this.m8429n() && c4619ar.f12584c == 0) {
                                    Log.e("anythink", "PlacementId(" + str2 + ") the load api calls are not allowed in Auto-load mode");
                                    return;
                                }
                                C4575f c4575f = C4575f.this;
                                if (c4575f.f11917g == null) {
                                    c4575f.f11917g = new C4922n();
                                }
                                C4922n c4922n = C4575f.this.f11917g;
                                String str3 = str2;
                                String str4 = str;
                                c4922n.f15386a = str3;
                                c4922n.f15387b = str4;
                                c4922n.m11808a(interfaceC4551a);
                                C4619ar c4619ar2 = c4619ar;
                                C4575f c4575f2 = C4575f.this;
                                c4619ar2.f12586e = c4575f2.f11917g;
                                int i2 = c4619ar2.f12584c;
                                if (i2 != 4 && i2 != 5) {
                                    c4575f2.f11916f = 1;
                                } else {
                                    c4575f2.f11916f++;
                                }
                                C4575f.m8417c(c4575f2);
                                C4569s.m8182b().m8307d(context);
                                if (TextUtils.isEmpty(c4619ar.f12582a)) {
                                    strM14607a = C5201o.m14607a(context);
                                    c4619ar.f12582a = strM14607a;
                                } else {
                                    strM14607a = c4619ar.f12582a;
                                }
                                String str5 = strM14607a;
                                C4575f c4575f3 = C4575f.this;
                                String str6 = c4619ar.f12582a;
                                InterfaceC4551a interfaceC4551a2 = interfaceC4551a;
                                InterfaceC5069c interfaceC5069c = c4575f3.f11919i;
                                if (interfaceC5069c != null) {
                                    interfaceC5069c.mo13333a(str6, interfaceC4551a2);
                                }
                                C4575f.this.f11928r = c4619ar;
                                C4575f.this.f11927q = c4619ar.m9078b();
                                if (C4569s.m8182b().m8317g() != null && !TextUtils.isEmpty(C4569s.m8182b().m8334p()) && !TextUtils.isEmpty(C4569s.m8182b().m8337q()) && !C5202p.m14654a(str2)) {
                                    Context contextM8317g = C4569s.m8182b().m8317g();
                                    String strM8334p = C4569s.m8182b().m8334p();
                                    String strM8337q = C4569s.m8182b().m8337q();
                                    boolean zM8225B = C4569s.m8182b().m8225B();
                                    C4619ar c4619ar3 = c4619ar;
                                    int i3 = c4619ar3.f12584c;
                                    C4666h c4666h = c4619ar3.f12594m;
                                    if (c4666h != null) {
                                        c4666h.m10019b(System.currentTimeMillis());
                                    }
                                    long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                                    C4619ar c4619ar4 = c4619ar;
                                    if (c4619ar4.f12595n != 0) {
                                        jElapsedRealtime2 = c4619ar4.f12596o;
                                    }
                                    C5275n c5275nM15745a = C5275n.m15745a(context);
                                    C5273l c5273lM8386a = C4575f.m8386a(zM8225B, mapM13880b);
                                    boolean zM15763h = c5275nM15745a.m15763h(str2);
                                    if (zM8225B || c5273lM8386a != null) {
                                        j3 = jElapsedRealtime2;
                                        c5273l = c5273lM8386a;
                                    } else {
                                        if (i3 == 13) {
                                            c5273lM15758c = c5275nM15745a.m15759d(str2);
                                        } else if (i3 == 14) {
                                            c5273lM15758c = c5275nM15745a.m15760e(str2);
                                        } else {
                                            c5273lM15758c = c5275nM15745a.m15758c(str2);
                                        }
                                        C5273l c5273lM15761f = c5275nM15745a.m15761f(str2);
                                        if (c5273lM15758c != null || c5273lM15761f == null) {
                                            c5273l = c5273lM15758c;
                                            j3 = 0;
                                        } else {
                                            j3 = jElapsedRealtime2;
                                            c5273l = c5273lM15761f;
                                        }
                                    }
                                    String str7 = str2;
                                    int i4 = iArr[0];
                                    C4619ar c4619ar5 = c4619ar;
                                    C5273l c5273l2 = c5273l;
                                    C4672n c4672nM14331a = C5177ah.m14331a(str5, str7, c5273l2, i3, i4, c4619ar5.f12588g, c4619ar5.f12590i, zM15763h ? 1 : 2, c4619ar5.m9078b());
                                    c4672nM14331a.m10295k(j);
                                    c4672nM14331a.m10257d(j3);
                                    c4672nM14331a.m9516L(str);
                                    Map<String, Object> map = mapM13880b;
                                    if (map != null) {
                                        c4672nM14331a.m10245b(map);
                                    }
                                    if (c5273l2 != null) {
                                        try {
                                            C4575f.this.m8452c(c5273l2, c4672nM14331a);
                                            C4575f.m8401a(c5273l2, c4672nM14331a);
                                            C4575f.m8414b(c5273l2, c4672nM14331a);
                                        } catch (C4671m e) {
                                            C4575f.this.m8404a(true, c4672nM14331a, (Throwable) e, c4619ar);
                                            return;
                                        } catch (Throwable th) {
                                            th.printStackTrace();
                                        }
                                    }
                                    if (!c4619ar.m9080d()) {
                                        int iM8451c = C4575f.this.m8451c();
                                        if (iM8451c > 0 && c5273l2 != null) {
                                            C4655c c4655cM7793a = C4520a.m7776a().m7793a(context, str2);
                                            if (c4655cM7793a != null) {
                                                if (iM8451c >= c5273l2.m15733q()) {
                                                    c4672nM14331a.m10246b(false);
                                                    c4672nM14331a.m10149L(4);
                                                    C4652bx c4652bxM9869o = c4655cM7793a.m9869o();
                                                    if (c4652bxM9869o != null) {
                                                        c4672nM14331a.m10188a(c4652bxM9869o);
                                                    }
                                                    c4672nM14331a.m10242b(1);
                                                    C5159e.m14054a(contextM8317g);
                                                    C5159e.m14055a(10, c4672nM14331a);
                                                    C5159e.m14054a(contextM8317g);
                                                    C5159e.m14055a(12, c4672nM14331a);
                                                    C4575f.this.f11914d = false;
                                                    InterfaceC4551a interfaceC4551a3 = interfaceC4551a;
                                                    if (interfaceC4551a3 != null) {
                                                        interfaceC4551a3.onAdLoaded();
                                                        C4575f.this.f11917g.m11809b(interfaceC4551a);
                                                    }
                                                    return;
                                                }
                                                InterfaceC4551a interfaceC4551a4 = interfaceC4551a;
                                                if (interfaceC4551a4 != null) {
                                                    interfaceC4551a4.onAdLoaded();
                                                    C4575f.this.f11917g.m11809b(interfaceC4551a);
                                                }
                                                C4619ar c4619ar6 = c4619ar;
                                                int i5 = c4619ar6.f12584c;
                                                c4619ar6.f12583b = i5;
                                                c4672nM14331a.m10132D(i5);
                                                c4619ar.f12584c = 9;
                                                c4672nM14331a.m10129C(9);
                                            } else {
                                                C4575f.this.m8449b();
                                            }
                                        }
                                    } else {
                                        C4575f.this.m8449b();
                                    }
                                    if (c5273l2 != null && C4575f.this.f11924n) {
                                        long jCurrentTimeMillis = System.currentTimeMillis() - C4575f.this.f11925o;
                                        if (jCurrentTimeMillis > 0 && jCurrentTimeMillis < c5273l2.m15632aB()) {
                                            AdError errorCode = ErrorCode.getErrorCode(ErrorCode.loadFailInPacingError, "", "");
                                            c4672nM14331a.m10149L(7);
                                            C4575f.this.m8404a(!C4575f.this.f11926p, c4672nM14331a, new C4671m(errorCode, errorCode.printStackTrace()), c4619ar);
                                            C4575f.this.f11926p = true;
                                            return;
                                        }
                                    }
                                    C4575f.m8423g(C4575f.this);
                                    C4575f.m8424h(C4575f.this);
                                    C4575f.this.f11926p = false;
                                    C4441c.m7356a();
                                    int iM7355a = C4441c.m7355a(contextM8317g, str);
                                    if (iM7355a != -1) {
                                        String str8 = ErrorCode.loadCappingError;
                                        if (iM7355a == 9) {
                                            str8 = ErrorCode.loadCappingError_Global;
                                        } else if (iM7355a == 10) {
                                            str8 = ErrorCode.loadCappingError_Format;
                                        }
                                        AdError errorCode2 = ErrorCode.getErrorCode(str8, "", "");
                                        c4672nM14331a.m10149L(iM7355a);
                                        C4575f.this.m8404a(true, c4672nM14331a, (Throwable) new C4671m(errorCode2, errorCode2.printStackTrace()), c4619ar);
                                        return;
                                    }
                                    if (c5273l2 != null && (iM7367a = C4441c.m7356a().m7367a(contextM8317g, str2, c5273l2)) != -1) {
                                        AdError errorCode3 = ErrorCode.getErrorCode(ErrorCode.loadCappingError, "", "");
                                        c4672nM14331a.m10149L(iM7367a);
                                        C4575f.this.m8404a(true, c4672nM14331a, (Throwable) new C4671m(errorCode3, errorCode3.printStackTrace()), c4619ar);
                                        return;
                                    }
                                    if (C4575f.this.m8457g()) {
                                        Log.i("anythink", "Placement(" + str2 + ") is loading.");
                                        C4572e.m8373a(c4619ar.f12588g, C4572e.f11895c, C4575f.this.f11923m, C4575f.this.f11915e);
                                        return;
                                    }
                                    c5275nM15745a.m15762g(str2);
                                    C4575f c4575f4 = C4575f.this;
                                    c4575f4.f11914d = true;
                                    Iterator<C4595g> it = c4575f4.f11913c.values().iterator();
                                    while (it.hasNext()) {
                                        it.next().m8719f();
                                    }
                                    int i6 = (zM8225B || !(c5273l2 == null || c5273l2.m15644aN() || zM15763h)) ? 2 : 3;
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    c4619ar.f12594m.m10021c(jCurrentTimeMillis2);
                                    c4619ar.f12594m.m10023d(jCurrentTimeMillis2);
                                    C4575f.m8394a(C4575f.this, context, strM8334p, strM8337q, c5273l2, c4619ar, c4672nM14331a, str, str5, i6);
                                    return;
                                }
                                C4575f.this.m8439a(c4619ar, ErrorCode.getErrorCode(ErrorCode.appIdOrPlaceIdEmpty, "", ""));
                                if (C4569s.m8182b().m8231H()) {
                                    Log.e("anythink", "Please check these params in your code (AppId: " + C4569s.m8182b().m8334p() + ", AppKey: " + C4569s.m8182b().m8337q() + ", PlacementId: " + str2 + ")");
                                }
                                C4575f.this.f11914d = false;
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f$2, reason: invalid class name */
    public class AnonymousClass2 implements C5275n.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4672n f11938a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f11939b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C4619ar f11940c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C5273l f11941d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f11942e;

        public AnonymousClass2(C4672n c4672n, String str, C4619ar c4619ar, C5273l c5273l, String str2) {
            this.f11938a = c4672n;
            this.f11939b = str;
            this.f11940c = c4619ar;
            this.f11941d = c5273l;
            this.f11942e = str2;
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: a */
        public final void mo8461a() {
            C4672n c4672n = this.f11938a;
            if (c4672n != null) {
                c4672n.m10280h(SystemClock.elapsedRealtime());
            }
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: b */
        public final void mo8464b() {
            C4672n c4672n = this.f11938a;
            if (c4672n != null) {
                c4672n.m10285i(SystemClock.elapsedRealtime());
            }
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: a */
        public final void mo8463a(C5273l c5273l) {
            C4672n c4672n;
            synchronized (C4575f.this) {
                try {
                    C5177ah.m14339a(this.f11938a, c5273l);
                    if (!TextUtils.equals(String.valueOf(c5273l != null ? c5273l.m15668ao() : 0), this.f11939b)) {
                        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.formatError, "", "Format corresponding to API: " + C5201o.m14639f(this.f11939b) + ", Format corresponding to placement strategy: " + C5201o.m14639f(String.valueOf(c5273l.m15668ao())));
                        C4575f.this.m8439a(this.f11940c, errorCode);
                        this.f11938a.m10246b(false);
                        C5160f.m14081a(this.f11938a, errorCode);
                        C4575f.this.f11914d = false;
                        return;
                    }
                    if (this.f11941d == null && c5273l != null) {
                        try {
                            try {
                                C4575f.this.m8452c(c5273l, this.f11938a);
                            } catch (Throwable th) {
                                C4575f.this.m8404a(true, this.f11938a, th, this.f11940c);
                                return;
                            }
                        } catch (C4671m e) {
                            C4575f.this.m8404a(true, this.f11938a, (Throwable) e, this.f11940c);
                            return;
                        }
                    }
                    if (c5273l != null && (c4672n = this.f11938a) != null) {
                        c4672n.m10290j(SystemClock.elapsedRealtime());
                        if (c5273l.m15691bI()) {
                            this.f11938a.m10179a(2);
                        } else {
                            this.f11938a.m10179a(1);
                        }
                    }
                    long j = 0;
                    long jM15689bG = c5273l != null ? c5273l.m15689bG() : 0L;
                    int iM15690bH = c5273l != null ? c5273l.m15690bH() : 0;
                    C4666h c4666h = this.f11940c.f12594m;
                    if (c4666h != null) {
                        if (c5273l == null || c5273l.m15691bI()) {
                            j = jM15689bG;
                        }
                        c4666h.m10025e(j);
                        c4666h.m10027f(System.currentTimeMillis());
                        c4666h.m10016a(iM15690bH);
                    }
                    C4575f c4575f = C4575f.this;
                    C4575f.m8395a(c4575f, c4575f.f11911a, c4575f.f11912b, this.f11942e, c5273l, this.f11938a, this.f11940c);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: a */
        public final void mo8462a(AdError adError) {
            String str = C4559i.s.f11497n;
            String str2 = C4575f.this.f11912b;
            String strM14639f = C5201o.m14639f(this.f11939b);
            String strPrintStackTrace = adError.printStackTrace();
            if (ATSDK.isNetworkLogDebug()) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("action", C4559i.s.f11482E);
                    jSONObject.put("result", str);
                    jSONObject.put("placementId", str2);
                    jSONObject.put("adtype", strM14639f);
                    jSONObject.put(MediationConstant.KEY_ERROR_MSG, strPrintStackTrace);
                    C5170aa.m14283a("anythink_network", jSONObject.toString(), TextUtils.equals(C4559i.s.f11497n, str));
                } catch (Throwable unused) {
                }
            }
            if (adError.getCode().equals(ErrorCode.statuError)) {
                adError = ErrorCode.getErrorCode(ErrorCode.placeStrategyError, adError.getPlatformCode(), adError.getPlatformMSG());
            }
            this.f11938a.m10149L(5);
            C4575f.this.m8403a(true, this.f11938a, adError, this.f11940c);
        }

        @Override // com.anythink.core.p215e.C5275n.b
        /* JADX INFO: renamed from: b */
        public final void mo8465b(C5273l c5273l) {
            if (c5273l.m15383aY()) {
                return;
            }
            C4575f.this.m8449b();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8392a(Context context, String str, String str2, C5273l c5273l, C4619ar c4619ar, C4672n c4672n, String str3, String str4, int i) {
        C5275n.m15745a(context).m15753a(c5273l, str, str2, this.f11912b, c4619ar.f12588g, new AnonymousClass2(c4672n, str3, c4619ar, c5273l, str4), i, false, c4619ar.m9078b(), true, null);
    }

    /* JADX INFO: renamed from: j */
    public final void m8460j() {
        try {
            C5125t.m13864a().m13876a(this.f11912b, C5201o.m14612a(new Throwable().getStackTrace()));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private void m8393a(Context context, String str, String str2, C5273l c5273l, C4672n c4672n, C4619ar c4619ar) {
        if (c4672n != null) {
            c4672n.m10270f(SystemClock.elapsedRealtime());
        }
        C5236h c5236h = new C5236h(context, str, c5273l, new AnonymousClass3(c4619ar, context, str, str2, c5273l, c4672n));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C5233e());
        new C5235g(arrayList, c5236h, 0).mo14812a(c5236h);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f$3, reason: invalid class name */
    public class AnonymousClass3 implements InterfaceC5230b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4619ar f11944a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f11945b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f11946c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f11947d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C5273l f11948e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C4672n f11949f;

        public AnonymousClass3(C4619ar c4619ar, Context context, String str, String str2, C5273l c5273l, C4672n c4672n) {
            this.f11944a = c4619ar;
            this.f11945b = context;
            this.f11946c = str;
            this.f11947d = str2;
            this.f11948e = c5273l;
            this.f11949f = c4672n;
        }

        @Override // com.anythink.core.common.p205w.p211b.InterfaceC5230b
        /* JADX INFO: renamed from: a */
        public final void mo8466a() {
            C4666h c4666h = this.f11944a.f12594m;
            if (c4666h != null) {
                c4666h.m10029g(System.currentTimeMillis());
            }
            C4575f.m8413b(C4575f.this, this.f11945b, this.f11946c, this.f11947d, this.f11948e, this.f11949f, this.f11944a);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    private void m8412b(Context context, String str, String str2, C5273l c5273l, C4672n c4672n, C4619ar c4619ar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C4604ac c4604ac;
        char c;
        C4652bx c4652bx;
        Context context2;
        C4604ac c4604ac2;
        long jM15694bL;
        int iM15713bu;
        C4595g c4595g;
        C4646br c4646br;
        C4657cb c4657cb;
        C4604ac c4604ac3;
        Map<String, Object> map;
        List<C4652bx> list;
        boolean z5;
        boolean z6;
        boolean z7;
        C4645bq c4645bq;
        C4659cd c4659cd;
        String str3 = "";
        C4619ar c4619ar2 = null;
        C5160f.m14137a("1", c4672n, str2, str, "", 0, c5273l.m15668ao(), 0L);
        C4659cd c4659cd2 = new C4659cd(c4619ar, c5273l);
        C5177ah.m14338a(c4672n, c4659cd2);
        try {
        } catch (C4671m e) {
            e = e;
            z2 = 1;
            c4619ar2 = c4619ar;
        } catch (Throwable th) {
            th = th;
            z = 1;
            c4619ar2 = c4619ar;
        }
        try {
            if (c5273l.m15702bj()) {
                m8401a(c5273l, c4672n);
                m8414b(c5273l, c4672n);
                C4645bq c4645bqM14294a = C5172ac.m14294a(c5273l, c4672n);
                C4672n c4672nM9464c = c4645bqM14294a.m9464c();
                if (c4645bqM14294a.m9462b() == 0) {
                    c4672nM9464c.m10149L(5);
                    if (c4645bqM14294a.m9460a().m15602D() == 1) {
                        throw new C4671m(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfigInDebugerMode, "", ""), "No Adsource.");
                    }
                    throw new C4671m(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfig, "", ""), "No Adsource.");
                }
                if (c4645bqM14294a.m9473i()) {
                    boolean zM9475k = c4645bqM14294a.m9475k();
                    ArrayList arrayList = new ArrayList(1);
                    C5172ac.m14303b(c4645bqM14294a, arrayList);
                    List<C4652bx> listM9466d = c4645bqM14294a.m9466d();
                    if (listM9466d != null && !listM9466d.isEmpty()) {
                        C5172ac.m14297a(c5273l, c4645bqM14294a.m9464c(), listM9466d);
                    }
                    List<C4652bx> listM14295a = C5172ac.m14295a(c4645bqM14294a, c4645bqM14294a.m9466d());
                    C4520a.m7776a().m7803b(str);
                    boolean z8 = arrayList.size() > 0;
                    if (z8 || !(c4645bqM14294a.m9468e() == null || c4645bqM14294a.m9468e().size() == 0)) {
                        z3 = zM9475k;
                        z4 = false;
                    } else {
                        z3 = zM9475k;
                        z4 = true;
                    }
                    c4672n.m10275g(SystemClock.elapsedRealtime());
                    if (z4 && ((listM14295a == null || listM14295a.size() == 0) && ((c4645bqM14294a.m9470f() == null || c4645bqM14294a.m9470f().size() == 0) && ((c4645bqM14294a.m9471g() == null || c4645bqM14294a.m9471g().size() == 0) && (c4645bqM14294a.m9472h() == null || c4645bqM14294a.m9472h().size() == 0))))) {
                        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                        c4672n.m10149L(6);
                        m8403a(true, c4672n, errorCode, c4619ar);
                        this.f11914d = false;
                        return;
                    }
                    C4441c.m7356a();
                    C4441c.m7364b(this.f11911a, str, c5273l);
                    Map<String, Object> mapM13880b = C5125t.m13864a().m13880b(this.f11912b);
                    Map<String, C4657cb> map2 = C5213w.m14772a(this.f11911a).f17874a;
                    C4657cb c4657cbRemove = map2 != null ? map2.remove(str) : null;
                    C4646br c4646brM13899a = C5131u.m13896a(this.f11911a).m13899a(str, str2);
                    C4604ac c4604acM8064a = C4550d.m8063a().m8064a(str);
                    C4604ac c4604ac4 = new C4604ac(str2);
                    boolean z9 = z8;
                    boolean z10 = z4;
                    C4550d.m8063a().m8066a(this.f11912b, c4604ac4);
                    c4672n.m10246b(true);
                    c4672n.m10126B(c4659cd2.m9912f());
                    C4595g c4595g2 = new C4595g(c4619ar.m9075a());
                    c4595g2.f12221h = mapM13880b;
                    c4595g2.f12222i = c4672n;
                    c4595g2.m8709a(c4619ar);
                    c4595g2.m8708a(c4619ar.f12585d);
                    this.f11915e = str2;
                    this.f11923m = c4672n.m9525aH();
                    List<C4652bx> listM15797a = C5282u.m15797a(c5273l, c5273l.m15623Y());
                    if (listM15797a.size() > 0) {
                        c4604ac = c4604ac4;
                        c = 0;
                        c4652bx = listM15797a.get(0);
                    } else {
                        c4604ac = c4604ac4;
                        c = 0;
                        c4652bx = null;
                    }
                    if (c4652bx != null) {
                        for (C4652bx c4652bx2 : c4645bqM14294a.m9468e()) {
                            if (c4652bx2.m9576G().equals(c4652bx.m9576G())) {
                                c4595g = c4595g2;
                                z6 = z9;
                                z7 = z10;
                                c = 0;
                                c4646br = c4646brM13899a;
                                c4657cb = c4657cbRemove;
                                c4604ac3 = c4604acM8064a;
                                c4659cd = c4659cd2;
                                map = mapM13880b;
                                z5 = z3;
                                c4645bq = c4645bqM14294a;
                                list = listM14295a;
                                C4523c.a aVarM7819a = C4523c.m7818a().m7819a(context, str, str2, c4652bx2, c5273l, map, this.f11927q);
                                if (aVarM7819a != null) {
                                    C4652bx c4652bxM7831d = aVarM7819a.m7831d();
                                    if (C5172ac.m14293a(0, c4672n, c4652bxM7831d, (C4684z) null) != null) {
                                        C4523c.m7818a().m7821a(str, c4652bxM7831d.m9576G());
                                    } else {
                                        c4595g.f12202K = aVarM7819a;
                                    }
                                    c4672n.m10264e(SystemClock.elapsedRealtime());
                                }
                            } else {
                                c4595g = c4595g2;
                                c4646br = c4646brM13899a;
                                c4657cb = c4657cbRemove;
                                c4604ac3 = c4604acM8064a;
                                map = mapM13880b;
                                list = listM14295a;
                                z5 = z3;
                                z6 = z9;
                                z7 = z10;
                                c = 0;
                                c4645bq = c4645bqM14294a;
                                c4659cd = c4659cd2;
                            }
                            c4595g2 = c4595g;
                            mapM13880b = map;
                            c4645bqM14294a = c4645bq;
                            c4659cd2 = c4659cd;
                            z9 = z6;
                            z10 = z7;
                            c4646brM13899a = c4646br;
                            c4657cbRemove = c4657cb;
                            c4604acM8064a = c4604ac3;
                            z3 = z5;
                            listM14295a = list;
                        }
                    }
                    C4595g c4595g3 = c4595g2;
                    C4646br c4646br2 = c4646brM13899a;
                    C4657cb c4657cb2 = c4657cbRemove;
                    C4604ac c4604ac5 = c4604acM8064a;
                    List<C4652bx> list2 = listM14295a;
                    boolean z11 = z3;
                    boolean z12 = z9;
                    boolean z13 = z10;
                    C4645bq c4645bq2 = c4645bqM14294a;
                    C4659cd c4659cd3 = c4659cd2;
                    C5159e.m14054a(this.f11911a);
                    C5159e.m14055a(10, c4672n);
                    boolean z14 = 1;
                    z14 = 1;
                    Double[] dArr = new Double[1];
                    Boolean boolM15706bn = c5273l.m15706bn();
                    if (c4645bq2.m9474j() || (boolM15706bn != null && boolM15706bn.booleanValue())) {
                        context2 = context;
                        c4604ac2 = c4604ac;
                        C4655c c4655cM7793a = C4520a.m7776a().m7793a(context2, str);
                        if (c4655cM7793a != null) {
                            dArr[c] = Double.valueOf(c4655cM7793a.m9868n());
                        }
                    } else {
                        context2 = context;
                        c4604ac2 = c4604ac;
                    }
                    C4539c c4539cM8007a = C4542f.m7982a().m8007a(c5273l);
                    boolean z15 = (c4539cM8007a == null || !c4539cM8007a.m7964f()) ? c : 1;
                    boolean zM15693bK = c5273l.m15693bK();
                    if (z15 == 0 && !zM15693bK) {
                        z14 = c;
                    }
                    if (z14 == 0 || z15 != 0) {
                        jM15694bL = -1;
                    } else {
                        Long biddingWaitMaxTime = ATAdRealTimeFilter.getInstance().getBiddingWaitMaxTime();
                        if (biddingWaitMaxTime != null) {
                            jM15694bL = biddingWaitMaxTime.longValue();
                        } else {
                            jM15694bL = c5273l.m15694bL() > 0 ? c5273l.m15694bL() : 5000L;
                        }
                    }
                    long j = jM15694bL;
                    C5243i c5243i = new C5243i(list2);
                    C5242h c5242h = new C5242h();
                    c5242h.f18019a = str;
                    c5242h.f18020b = str2;
                    c5242h.f18021c = c4659cd3;
                    c5242h.f18022d = list2;
                    c5242h.f18023e = c4645bq2.m9472h();
                    c5242h.f18027i = z13;
                    c5242h.f18028j = c4672n.m9528aK();
                    c5242h.f18029k = c4657cb2;
                    c5242h.f18031m = c4646br2;
                    c5242h.f18030l = c5243i;
                    c5242h.f18033o = c4604ac5;
                    c5242h.f18032n = c4604ac2;
                    c5242h.f18024f = c4645bq2.m9470f();
                    c5242h.f18025g = c4645bq2.m9471g();
                    Double d = dArr[0];
                    c5242h.f18026h = d != null ? d.doubleValue() : 0.0d;
                    c5242h.f18034p = c4645bq2.m9468e();
                    c5242h.f18035q = z15;
                    c4595g3.m8711a(c5242h);
                    this.f11913c.put(str2, c4595g3);
                    C4666h c4666h = c4619ar.f12594m;
                    if (c4666h != null) {
                        c4666h.m10031h(System.currentTimeMillis());
                    }
                    C5160f.m14074a(c4619ar.f12594m, c4672n);
                    C4600h c4600h = new C4600h(str, c4595g3);
                    c4595g3.m8710a(c4600h);
                    c4600h.m8806a(c5273l, z11);
                    c4600h.m8805a(this.f11921k);
                    if (z13 || z14 == 0) {
                        c4600h.m8803a();
                    }
                    this.f11914d = false;
                    if (!z13) {
                        List<C4652bx> listM9468e = c4645bq2.m9468e();
                        try {
                            C4601a c4601a = new C4601a();
                            c4601a.f12355b = context2;
                            c4601a.f12356c = c4619ar;
                            c4601a.f12357d = str2;
                            c4601a.f12358e = str;
                            c4601a.f12359f = c5273l.m15668ao();
                            c4601a.f12360g = c5273l.m15624Z();
                            c4601a.f12361h = c5273l.m15620V();
                            c4601a.f12362i = c5273l.m15603E();
                            C4685i.m10824a();
                            c4601a.f12365l = C4685i.m10826a(c5273l, z12);
                            C4685i.m10824a();
                            c4601a.f12368o = C4685i.m10825a(c5273l);
                            C4685i.m10824a();
                            c4601a.f12369p = C4685i.m10831b(c5273l);
                            c4601a.f12363j = listM9468e;
                            c4601a.f12367n = c4659cd3;
                            c4601a.f12372s = c4672n;
                            c4601a.f12375v = c4657cb2;
                            c4601a.f12376w = c4646br2;
                            c4601a.f12377x = c4604ac5;
                            c4601a.f12370q = C5125t.m13864a().m13880b(this.f11912b);
                            c4601a.f12366m = z12;
                            if (c4619ar.f12584c == 8) {
                                c4601a.f12373t = 7;
                            }
                            c4601a.f12378y = c5243i;
                            c4601a.f12346A = c4619ar.f12593l;
                            c4601a.f12347B = C4550d.m8063a().m8071c(this.f11912b);
                            if (boolM15706bn == null || !boolM15706bn.booleanValue()) {
                                iM15713bu = 0;
                            } else {
                                iM15713bu = 0;
                                Double d2 = dArr[0];
                                if (d2 != null) {
                                    c4601a.f12348C = d2.doubleValue();
                                }
                            }
                            if (z11 && c5273l.m15713bu() > 0) {
                                iM15713bu = c5273l.m15713bu();
                            }
                            c4601a.f12349D = iM15713bu;
                            c4601a.f12350E = c5273l.m15686bD();
                            c4601a.f12351F = c4600h;
                            c4601a.f12354I = c4539cM8007a;
                            c4601a.f12352G = z14;
                            c4601a.f12353H = j;
                            C4504b c4504b = new C4504b(c4601a);
                            c4504b.mo7614a(ATSDK.isNetworkLogDebug());
                            c4504b.mo7613a(new AnonymousClass4(c4659cd3, c4595g3));
                        } catch (Throwable th2) {
                            C5160f.m14180b("notifyBiddingFinish error", th2.getMessage() + ", " + C5202p.m14647a(th2.getStackTrace()), C4569s.m8182b().m8338r());
                            c4595g3.m8718e();
                        }
                    }
                    int i = c4619ar.f12584c;
                    if (i == 0 || i == 3) {
                        C5162v.m14189a().m14237a(c5273l, 15, c4619ar, c4672n);
                        return;
                    }
                    return;
                }
                c4672nM9464c.m10149L(6);
                AdError errorCode2 = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                throw new C4671m(errorCode2, errorCode2.printStackTrace());
            }
            c4672n.m10149L(5);
            throw new C4671m(ErrorCode.getErrorCode(ErrorCode.placementAdClose, "", ""), "Strategy is close.");
        } catch (C4671m e2) {
            e = e2;
            z2 = str3;
            m8404a(z2, c4672n, e, c4619ar2);
        } catch (Throwable th3) {
            th = th3;
            z = str3;
            m8404a(z, c4672n, th, c4619ar2);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f$4, reason: invalid class name */
    public class AnonymousClass4 implements C4808j.a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C4659cd f11951a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4595g f11952b;

        public AnonymousClass4(C4659cd c4659cd, C4595g c4595g) {
            this.f11951a = c4659cd;
            this.f11952b = c4595g;
        }

        @Override // com.anythink.core.common.C4808j.a
        /* JADX INFO: renamed from: a */
        public final void mo8468a(String str, List<C4652bx> list, List<C4652bx> list2, boolean z) {
            boolean zM9910d = this.f11951a.m9910d();
            ArrayList arrayList = null;
            for (C4652bx c4652bx : list2) {
                if (zM9910d && (c4652bx.m9830y() == 1 || c4652bx.m9830y() == 3)) {
                    if (c4652bx.m9663ab() != 1) {
                        if (arrayList == null) {
                            arrayList = new ArrayList(4);
                        }
                        c4652bx.m9577G(7);
                        arrayList.add(c4652bx);
                    }
                }
                if (!zM9910d && c4652bx.m9828x() != 0) {
                    C4543c c4543cM8013a = C4543c.m8013a();
                    c4543cM8013a.f11148c.put(c4652bx.m9576G(), Long.valueOf(System.currentTimeMillis()));
                }
            }
            this.f11952b.m8714a(list, list2, arrayList, list2);
            if (z) {
                this.f11952b.m8718e();
            }
        }

        @Override // com.anythink.core.common.C4808j.a
        /* JADX INFO: renamed from: a */
        public final void mo8467a(String str) {
            this.f11952b.m8717d();
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m8419d(C5273l c5273l, C4672n c4672n) {
        if (c5273l.m15702bj()) {
            return;
        }
        c4672n.m10149L(5);
        throw new C4671m(ErrorCode.getErrorCode(ErrorCode.placementAdClose, "", ""), "Strategy is close.");
    }

    /* JADX INFO: renamed from: a */
    private static void m8398a(C4645bq c4645bq) {
        C4672n c4672nM9464c = c4645bq.m9464c();
        if (c4645bq.m9462b() == 0) {
            c4672nM9464c.m10149L(5);
            if (c4645bq.m9460a().m15602D() == 1) {
                throw new C4671m(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfigInDebugerMode, "", ""), "No Adsource.");
            }
            throw new C4671m(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfig, "", ""), "No Adsource.");
        }
        if (c4645bq.m9473i()) {
            return;
        }
        c4672nM9464c.m10149L(6);
        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
        throw new C4671m(errorCode, errorCode.printStackTrace());
    }

    /* JADX INFO: renamed from: a */
    public static void m8401a(C5273l c5273l, C4672n c4672n) {
        int iM7309a = C4439a.m7307a(C4569s.m8182b().m8317g()).m7309a(c5273l, c4672n.m9532aO());
        if (iM7309a != -1) {
            String str = ErrorCode.outOfCapError;
            if (iM7309a != 2) {
                switch (iM7309a) {
                    case 7:
                        str = ErrorCode.outOfCapError_day_Global;
                        break;
                    case 8:
                        str = ErrorCode.outOfCapError_day_Format;
                        break;
                    case 9:
                        str = ErrorCode.outOfCapError_hour_Global;
                        break;
                    case 10:
                        str = ErrorCode.outOfCapError_hour_Format;
                        break;
                }
            }
            c4672n.m10149L(1);
            throw new C4671m(ErrorCode.getErrorCode(str, "", ""), "Capping.");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m8414b(C5273l c5273l, C4672n c4672n) {
        C4442d.m7370a();
        int iM7369a = C4442d.m7369a(c4672n.m9532aO(), c5273l);
        if (iM7369a != -1) {
            c4672n.m10149L(2);
            String str = ErrorCode.inPacingError;
            if (iM7369a != 3) {
                if (iM7369a == 11) {
                    str = ErrorCode.inPacingError_Global;
                } else if (iM7369a == 12) {
                    str = ErrorCode.inPacingError_Format;
                }
            }
            throw new C4671m(ErrorCode.getErrorCode(str, "", ""), "Pacing.");
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m8452c(C5273l c5273l, C4672n c4672n) {
        C4542f c4542fM7982a = C4542f.m7982a();
        int iM7992g = C4542f.m7992g();
        int iM7993h = C4542f.m7993h();
        int iM7994i = C4542f.m7994i();
        int iM8006a = c4542fM7982a.m8006a(this.f11912b, c5273l);
        String strM8012j = c4542fM7982a.m8012j();
        String strM8008a = c4542fM7982a.m8008a(this.f11912b);
        c4672n.m10227ao(iM7992g);
        c4672n.m10225an(iM7993h);
        c4672n.m10223am(iM7994i);
        c4672n.m10229ap(iM8006a);
        if (C4542f.m7986b()) {
            C5160f.m14077a(c4672n, iM8006a, iM7993h, iM7994i, strM8012j, strM8008a);
            if (c4542fM7982a.m8010e()) {
                c4672n.m10149L(11);
                throw new C4671m(ErrorCode.getErrorCode("2036", "", "SDK disabled due to ANR circuit breaker"), "SDK disabled.");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m8404a(boolean z, C4672n c4672n, Throwable th, C4619ar c4619ar) {
        AdError errorCode;
        if (th instanceof C4671m) {
            errorCode = ((C4671m) th).f13280a;
        } else {
            errorCode = ErrorCode.getErrorCode("9999", "", th.getMessage());
        }
        m8403a(z, c4672n, errorCode, c4619ar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m8403a(boolean z, C4672n c4672n, AdError adError, C4619ar c4619ar) {
        this.f11914d = false;
        c4672n.m10246b(false);
        if (z) {
            C5159e.m14054a(this.f11911a);
            C5159e.m14055a(10, c4672n);
            C5160f.m14081a(c4672n, adError);
        }
        m8439a(c4619ar, adError);
    }

    /* JADX INFO: renamed from: a */
    public final void m8441a(C4655c c4655c) {
        List<C4654bz> list;
        if (c4655c == null || (list = this.f11918h) == null) {
            return;
        }
        synchronized (list) {
            try {
                if (this.f11918h.size() > 0) {
                    this.f11918h.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final ATAdStatusInfo m8432a(Context context, Map<String, Object> map) {
        boolean zM8457g = m8457g();
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(map);
        c4606ae.m8890a(this.f11927q);
        C4655c c4655cM8447b = m8447b(context, true, false, c4606ae);
        ATAdStatusInfo aTAdStatusInfo = new ATAdStatusInfo(zM8457g, c4655cM8447b != null, c4655cM8447b != null ? c4655cM8447b.m9870p() : null);
        if (this.f11920j != null && System.currentTimeMillis() - this.f11925o > 2000 && m8445a(aTAdStatusInfo, 5) && (m8451c() <= 0 || !aTAdStatusInfo.isReady())) {
            InterfaceC5070d interfaceC5070d = this.f11920j;
            interfaceC5070d.mo13324a(context, ((C5067a) interfaceC5070d).m13322a(), 5);
        }
        return aTAdStatusInfo;
    }

    /* JADX INFO: renamed from: c */
    private List<C4655c> m8416c(Context context) {
        return C4520a.m7776a().m7795a(context, this.f11912b, false, false, true, (C4606ae) null);
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m8436a(Context context, C4606ae c4606ae) {
        List<C4655c> listM8418d = m8418d(context);
        if (listM8418d == null || listM8418d.size() <= 0) {
            return null;
        }
        return m8390a(c4606ae, listM8418d);
    }

    /* JADX INFO: renamed from: d */
    private List<C4655c> m8418d(Context context) {
        if (m8409a(false, false, (C4606ae) null)) {
            return null;
        }
        return C4520a.m7776a().m7795a(context, this.f11912b, false, false, true, (C4606ae) null);
    }

    /* JADX INFO: renamed from: a */
    private static List<ATAdInfo> m8390a(C4606ae c4606ae, List<C4655c> list) {
        C4672n detail;
        C4672n trackingInfo;
        ArrayList arrayList = new ArrayList(3);
        if (list != null && list.size() > 0) {
            Iterator<C4655c> it = list.iterator();
            C4662d c4662dM8893b = null;
            while (it.hasNext()) {
                C4655c next = it.next();
                if (c4606ae != null) {
                    c4662dM8893b = c4606ae.m8893b();
                }
                BaseAd baseAdM9860f = next != null ? next.m9860f() : null;
                ATBaseAdAdapter aTBaseAdAdapterM9859e = next != null ? next.m9859e() : null;
                if (baseAdM9860f != null) {
                    if (c4662dM8893b != null && (detail = baseAdM9860f.getDetail()) != null) {
                        detail.m10189a(c4662dM8893b);
                    }
                    arrayList.add(C4561k.m8129a(baseAdM9860f, aTBaseAdAdapterM9859e, 4));
                } else if (aTBaseAdAdapterM9859e != null) {
                    if (c4662dM8893b != null && (trackingInfo = aTBaseAdAdapterM9859e.getTrackingInfo()) != null) {
                        trackingInfo.m10189a(c4662dM8893b);
                    }
                    arrayList.add(C4561k.m8131a(aTBaseAdAdapterM9859e, 4));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C4655c m8433a(Context context, boolean z, boolean z2, C4606ae c4606ae) {
        if (m8409a(z2, z, c4606ae)) {
            return null;
        }
        return C4520a.m7776a().m7794a(context, this.f11912b, z, z2, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    private boolean m8409a(boolean z, boolean z2, C4606ae c4606ae) {
        Map<String, Object> mapM8888a = c4606ae != null ? c4606ae.m8888a() : null;
        C4662d c4662dM8893b = c4606ae != null ? c4606ae.m8893b() : null;
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f11912b);
        String str = TextUtils.isEmpty(this.f11915e) ? "" : this.f11915e;
        if (c5273lM15749a == null) {
            c5273lM15749a = C5275n.m15745a(this.f11911a).m15749a(this.f11912b);
        }
        C5273l c5273l = c5273lM15749a;
        if (c5273l == null) {
            if (z) {
                C5160f.m14148a(str, this.f11912b, c5273l, 4, "", mapM8888a, c4606ae);
            } else if (z2) {
                C5160f.m14166a(str, this.f11912b, false, 4, c5273l, (C4655c) null, "", "", mapM8888a, c4662dM8893b, c4606ae);
            }
            return true;
        }
        C4442d.m7370a();
        int iM7369a = C4442d.m7369a(this.f11912b, c5273l);
        if (iM7369a != -1) {
            if (z) {
                C5160f.m14148a(str, this.f11912b, c5273l, iM7369a, "", mapM8888a, c4606ae);
            } else if (z2) {
                C5160f.m14166a(str, this.f11912b, false, iM7369a, c5273l, (C4655c) null, "", "", mapM8888a, c4662dM8893b, c4606ae);
            }
            return true;
        }
        int iM7309a = C4439a.m7307a(this.f11911a).m7309a(c5273l, this.f11912b);
        if (iM7309a == -1) {
            return false;
        }
        if (z) {
            C5160f.m14148a(str, this.f11912b, c5273l, iM7309a, "", mapM8888a, c4606ae);
        } else if (z2) {
            C5160f.m14166a(str, this.f11912b, false, iM7309a, c5273l, (C4655c) null, "", "", mapM8888a, c4662dM8893b, c4606ae);
        }
        return true;
    }

    /* JADX INFO: renamed from: c */
    public final void m8453c(String str) {
        C4595g c4595g;
        if (TextUtils.isEmpty(str) || (c4595g = this.f11913c.get(str)) == null) {
            return;
        }
        c4595g.m8720g();
    }

    /* JADX INFO: renamed from: a */
    private void m8402a(String str, InterfaceC4551a interfaceC4551a) {
        InterfaceC5069c interfaceC5069c = this.f11919i;
        if (interfaceC5069c != null) {
            interfaceC5069c.mo13333a(str, interfaceC4551a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8439a(C4619ar c4619ar, AdError adError) {
        C4922n c4922n = this.f11917g;
        if (c4922n != null) {
            c4922n.m11807a(1, c4619ar, (C4659cd) null, adError);
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m8428m() {
        return !TextUtils.isEmpty(this.f11915e);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m8445a(ATAdStatusInfo aTAdStatusInfo, int i) {
        C5273l c5273lM15749a = C5275n.m15745a(C4569s.m8182b().m8317g()).m15749a(this.f11912b);
        if (c5273lM15749a == null) {
            return false;
        }
        if ((m8451c() >= c5273lM15749a.m15733q() && aTAdStatusInfo != null && aTAdStatusInfo.isReady()) || ATAdxSetting.getInstance().isAdxNetworkMode(this.f11912b)) {
            return false;
        }
        if (i == 6 || i == 18) {
            int iM15723g = c5273lM15749a.m15723g();
            if (iM15723g != -1) {
                if (iM15723g == 1) {
                    return false;
                }
                if (i == 6 && iM15723g == 2) {
                    return true;
                }
                return i == 18 && iM15723g == 3;
            }
            if (i == 18) {
                return false;
            }
        }
        if (!m8429n()) {
            return m8408a(c5273lM15749a);
        }
        if (m8405a(i, c5273lM15749a.m15717by())) {
            return true;
        }
        return m8408a(c5273lM15749a) && (i == 5 || i == 6 || i == 7);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m8408a(C5273l c5273l) {
        return C4541e.m7978b(c5273l, c5273l.m15666am() == 1);
    }

    /* JADX INFO: renamed from: a */
    private boolean m8405a(int i, List<String> list) {
        InterfaceC5070d interfaceC5070d = this.f11920j;
        if (interfaceC5070d != null) {
            return interfaceC5070d.mo13327a(i, list);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public boolean m8429n() {
        InterfaceC5070d interfaceC5070d = this.f11920j;
        return interfaceC5070d != null && interfaceC5070d.mo13328b();
    }

    /* JADX INFO: renamed from: o */
    private void m8430o() {
        InterfaceC5070d interfaceC5070d = this.f11920j;
        if (interfaceC5070d != null) {
            interfaceC5070d.mo13330d();
        }
    }

    /* JADX INFO: renamed from: p */
    private void m8431p() {
        InterfaceC5070d interfaceC5070d = this.f11920j;
        if (interfaceC5070d != null) {
            interfaceC5070d.mo13329c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m8438a(AdError adError) {
        InterfaceC5070d interfaceC5070d = this.f11920j;
        if (interfaceC5070d != null) {
            interfaceC5070d.mo13325a(adError, this.f11916f, m8445a((ATAdStatusInfo) null, 4));
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m8387a(C4682x c4682x) {
        return c4682x.f13642a + c4682x.f13646e + c4682x.f13651j + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public static String m8388a(String str, String str2, String str3) {
        return str + str2 + str3 + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: b */
    public final void m8450b(Context context, String str, String str2, C4619ar c4619ar, InterfaceC4551a interfaceC4551a) {
        if (C5162v.m14189a().m14242b()) {
            C5273l c5273lM15749a = C5275n.m15745a(context).m15749a(this.f11912b);
            String strM9533aP = "";
            if (c5273lM15749a != null && C5162v.m14189a().m14240a(this.f11912b)) {
                Log.w("anythink", "Forbidden placement");
                if (interfaceC4551a != null) {
                    interfaceC4551a.onAdLoadFail(ErrorCode.getErrorCode(ErrorCode.sharedPlacementIdError, "", ""));
                    return;
                }
                return;
            }
            if (C5162v.m14189a().m14239a(c5273lM15749a)) {
                String strM15737u = c5273lM15749a.m15737u();
                C4662d c4662d = new C4662d();
                m8399a(c4662d, str2, c5273lM15749a);
                c4619ar.f12590i = c4662d;
                InterfaceC4551a[] interfaceC4551aArr = {interfaceC4551a};
                if (c5273lM15749a.m15741y() == 1) {
                    C4655c c4655cM8410b = m8410b(context, strM15737u, str, c4619ar);
                    if (c4655cM8410b != null) {
                        String strM14607a = C5201o.m14607a(context);
                        c4619ar.f12582a = strM14607a;
                        C5170aa.m14277a("Shared", "placementId:" + str2 + ";result_callback:success;");
                        C4672n c4672nM9863i = c4655cM8410b.m9863i();
                        if (c4672nM9863i != null) {
                            strM9533aP = c4672nM9863i.m9533aP();
                        }
                        C5160f.m14146a(str2, strM15737u, c4672nM9863i, str, strM14607a, c5273lM15749a, true, "1", "2", strM9533aP);
                        InterfaceC4551a interfaceC4551a2 = interfaceC4551aArr[0];
                        if (interfaceC4551a2 != null) {
                            interfaceC4551a2.onAdLoaded();
                        }
                        interfaceC4551aArr[0] = null;
                    } else {
                        C5162v.m14189a().m14241b(strM15737u, c4619ar.m9078b());
                    }
                    m8437a(context, str, str2, c4619ar, new AnonymousClass6(interfaceC4551aArr, str2, strM15737u, str, c4619ar, c5273lM15749a));
                    return;
                }
                m8437a(context, str, str2, c4619ar, new AnonymousClass7(str2, strM15737u, str, c4619ar, c5273lM15749a, interfaceC4551aArr, context));
                return;
            }
        }
        m8437a(context, str, str2, c4619ar, interfaceC4551a);
    }

    /* JADX INFO: renamed from: b */
    public final C4655c m8447b(Context context, boolean z, boolean z2, C4606ae c4606ae) {
        if (C5162v.m14189a().m14242b()) {
            C5273l c5273lM15749a = C5275n.m15745a(context).m15749a(this.f11912b);
            if (c5273lM15749a != null && C5162v.m14189a().m14240a(this.f11912b)) {
                Log.w("anythink", "Forbidden placement");
                return null;
            }
            if (c5273lM15749a != null && C5162v.m14189a().m14239a(c5273lM15749a)) {
                return m8385a(context, z, z2, c4606ae, this, c5273lM15749a);
            }
        }
        return m8433a(context, z, z2, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    public final List<ATAdInfo> m8435a(Context context) {
        List<C4655c> listM8418d = null;
        if (C5162v.m14189a().m14242b()) {
            C5273l c5273lM15749a = C5275n.m15745a(context).m15749a(this.f11912b);
            if (c5273lM15749a != null && C5162v.m14189a().m14240a(this.f11912b)) {
                Log.w("anythink", "Forbidden placement");
                return null;
            }
            if (C5162v.m14189a().m14239a(c5273lM15749a)) {
                String strM15737u = c5273lM15749a.m15737u();
                C5162v.m14189a();
                C4575f c4575fM14188a = C5162v.m14188a(strM15737u, String.valueOf(c5273lM15749a.m15668ao()));
                C4606ae c4606ae = new C4606ae();
                C4662d c4662d = new C4662d();
                if (c4575fM14188a != null) {
                    m8399a(c4662d, this.f11912b, c5273lM15749a);
                    c4606ae.m8891a(c4662d);
                    c4606ae.m8890a(c4575fM14188a.f11927q);
                    listM8418d = c4575fM14188a.m8418d(context);
                }
                List<C4655c> listM8418d2 = m8418d(context);
                if (listM8418d == null) {
                    return m8390a(c4606ae, listM8418d2);
                }
                if (listM8418d2 == null || listM8418d2.size() == 0) {
                    return m8390a(c4606ae, listM8418d);
                }
                listM8418d2.addAll(listM8418d);
                Collections.sort(listM8418d2, new AnonymousClass8());
                return m8390a(c4606ae, listM8418d2);
            }
        }
        return m8436a(context, (C4606ae) null);
    }

    /* JADX INFO: renamed from: b */
    public final List<C4655c> m8448b(Context context) {
        C5273l c5273lM15749a;
        List<C4655c> listM8416c;
        try {
            List<C4655c> listM8416c2 = m8416c(context);
            ArrayList arrayList = new ArrayList();
            if (listM8416c2 != null) {
                arrayList.addAll(listM8416c2);
            }
            if (C5162v.m14189a().m14242b() && (c5273lM15749a = C5275n.m15745a(context).m15749a(this.f11912b)) != null && C5162v.m14189a().m14239a(c5273lM15749a)) {
                String strM15737u = c5273lM15749a.m15737u();
                int iM15668ao = c5273lM15749a.m15668ao();
                C5162v.m14189a();
                C4575f c4575fM14188a = C5162v.m14188a(strM15737u, String.valueOf(iM15668ao));
                if (c4575fM14188a != null && (listM8416c = c4575fM14188a.m8416c(context)) != null && !listM8416c.isEmpty()) {
                    arrayList.addAll(listM8416c);
                }
            }
            return arrayList;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static C4655c m8410b(Context context, String str, String str2, C4619ar c4619ar) {
        C5162v.m14189a();
        C4575f c4575fM14188a = C5162v.m14188a(str, str2);
        if (c4575fM14188a == null) {
            return null;
        }
        C4606ae c4606ae = new C4606ae();
        c4606ae.m8892a(c4619ar.f12588g);
        c4606ae.m8891a(c4619ar.f12590i);
        c4606ae.m8890a(c4619ar.m9078b());
        return c4575fM14188a.m8433a(context, true, false, c4606ae);
    }

    /* JADX INFO: renamed from: a */
    private void m8391a(Context context, String str, String str2, C4619ar c4619ar, InterfaceC4551a interfaceC4551a, C4575f c4575f, C5273l c5273l) {
        String strM9533aP;
        String strM15737u = c5273l.m15737u();
        C4662d c4662d = new C4662d();
        m8399a(c4662d, str2, c5273l);
        c4619ar.f12590i = c4662d;
        InterfaceC4551a[] interfaceC4551aArr = {interfaceC4551a};
        if (c5273l.m15741y() == 1) {
            C4655c c4655cM8410b = m8410b(context, strM15737u, str, c4619ar);
            if (c4655cM8410b != null) {
                String strM14607a = C5201o.m14607a(context);
                c4619ar.f12582a = strM14607a;
                C5170aa.m14277a("Shared", "placementId:" + str2 + ";result_callback:success;");
                C4672n c4672nM9863i = c4655cM8410b.m9863i();
                if (c4672nM9863i == null) {
                    strM9533aP = "";
                } else {
                    strM9533aP = c4672nM9863i.m9533aP();
                }
                C5160f.m14146a(str2, strM15737u, c4672nM9863i, str, strM14607a, c5273l, true, "1", "2", strM9533aP);
                InterfaceC4551a interfaceC4551a2 = interfaceC4551aArr[0];
                if (interfaceC4551a2 != null) {
                    interfaceC4551a2.onAdLoaded();
                }
                interfaceC4551aArr[0] = null;
            } else {
                C5162v.m14189a().m14241b(strM15737u, c4619ar.m9078b());
            }
            c4575f.m8437a(context, str, str2, c4619ar, new AnonymousClass6(interfaceC4551aArr, str2, strM15737u, str, c4619ar, c5273l));
            return;
        }
        c4575f.m8437a(context, str, str2, c4619ar, new AnonymousClass7(str2, strM15737u, str, c4619ar, c5273l, interfaceC4551aArr, context));
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f$6, reason: invalid class name */
    public class AnonymousClass6 implements InterfaceC4551a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC4551a[] f11955a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f11956b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f11957c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f11958d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C4619ar f11959e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ C5273l f11960f;

        public AnonymousClass6(InterfaceC4551a[] interfaceC4551aArr, String str, String str2, String str3, C4619ar c4619ar, C5273l c5273l) {
            this.f11955a = interfaceC4551aArr;
            this.f11956b = str;
            this.f11957c = str2;
            this.f11958d = str3;
            this.f11959e = c4619ar;
            this.f11960f = c5273l;
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public final void onAdLoaded() {
            if (this.f11955a[0] != null) {
                C5160f.m14146a(this.f11956b, this.f11957c, (C4672n) null, this.f11958d, this.f11959e.f12582a, this.f11960f, true, "0", "1", "");
                this.f11955a[0].onAdLoaded();
            }
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public final void onAdLoadFail(AdError adError) {
            if (this.f11955a[0] != null) {
                C5160f.m14146a(this.f11956b, this.f11957c, (C4672n) null, this.f11958d, this.f11959e.f12582a, this.f11960f, false, "0", "0", "");
                this.f11955a[0].onAdLoadFail(adError);
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f$7, reason: invalid class name */
    public class AnonymousClass7 implements InterfaceC4551a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f11962a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f11963b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f11964c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C4619ar f11965d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C5273l f11966e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ InterfaceC4551a[] f11967f;

        /* JADX INFO: renamed from: g */
        final /* synthetic */ Context f11968g;

        public AnonymousClass7(String str, String str2, String str3, C4619ar c4619ar, C5273l c5273l, InterfaceC4551a[] interfaceC4551aArr, Context context) {
            this.f11962a = str;
            this.f11963b = str2;
            this.f11964c = str3;
            this.f11965d = c4619ar;
            this.f11966e = c5273l;
            this.f11967f = interfaceC4551aArr;
            this.f11968g = context;
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public final void onAdLoaded() {
            C5160f.m14146a(this.f11962a, this.f11963b, (C4672n) null, this.f11964c, this.f11965d.f12582a, this.f11966e, true, "2", "1", "");
            InterfaceC4551a interfaceC4551a = this.f11967f[0];
            if (interfaceC4551a != null) {
                interfaceC4551a.onAdLoaded();
            }
        }

        @Override // com.anythink.core.common.p117d.InterfaceC4551a
        public final void onAdLoadFail(AdError adError) {
            String strM9533aP;
            C4655c c4655cM8410b = C4575f.m8410b(this.f11968g, this.f11963b, this.f11964c, this.f11965d);
            if (c4655cM8410b != null) {
                C5170aa.m14277a("Shared", "placementId:" + this.f11962a + ";result_callback:success;");
                C4672n c4672nM9863i = c4655cM8410b.m9863i();
                if (c4672nM9863i == null) {
                    strM9533aP = "";
                } else {
                    strM9533aP = c4672nM9863i.m9533aP();
                }
                C5160f.m14146a(this.f11962a, this.f11963b, c4672nM9863i, this.f11964c, this.f11965d.f12582a, this.f11966e, true, "1", "0", strM9533aP);
                InterfaceC4551a interfaceC4551a = this.f11967f[0];
                if (interfaceC4551a != null) {
                    interfaceC4551a.onAdLoaded();
                    return;
                }
                return;
            }
            C5162v.m14189a().m14241b(this.f11963b, this.f11965d.m9078b());
            C5160f.m14146a(this.f11962a, this.f11963b, (C4672n) null, this.f11964c, this.f11965d.f12582a, this.f11966e, false, "0", "0", "");
            InterfaceC4551a interfaceC4551a2 = this.f11967f[0];
            if (interfaceC4551a2 != null) {
                interfaceC4551a2.onAdLoadFail(adError);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private C4655c m8385a(Context context, boolean z, boolean z2, C4606ae c4606ae, C4575f c4575f, C5273l c5273l) {
        C4655c c4655cM8433a;
        boolean z3;
        String strM9533aP;
        String str;
        C4672n c4672n;
        boolean z4;
        String strValueOf;
        String strM15737u = c5273l.m15737u();
        int iM15668ao = c5273l.m15668ao();
        C5162v.m14189a();
        C4575f c4575fM14188a = C5162v.m14188a(strM15737u, String.valueOf(iM15668ao));
        if (c4575fM14188a != null) {
            C4662d c4662d = new C4662d();
            m8399a(c4662d, this.f11912b, c5273l);
            if (c4606ae != null) {
                c4606ae.m8891a(c4662d);
                c4606ae.m8890a(c4575fM14188a.f11927q);
            }
            c4655cM8433a = c4575fM14188a.m8433a(context, z, z2, c4606ae);
            if (c4655cM8433a != null) {
                C5177ah.m14342a(this.f11912b, c5273l, c4655cM8433a.m9863i());
            }
        } else {
            c4655cM8433a = null;
        }
        C4655c c4655cM8433a2 = c4575f.m8433a(context, z, z2, c4606ae);
        String strM9533aP2 = "";
        if (c4655cM8433a2 == null) {
            z3 = false;
            strM9533aP = "";
            str = strM9533aP;
            c4672n = null;
        } else {
            C4672n c4672nM9863i = c4655cM8433a2.m9863i();
            if (c4672nM9863i == null) {
                strM9533aP = "";
                strValueOf = strM9533aP;
                c4672nM9863i = null;
            } else {
                strM9533aP = c4672nM9863i.m9533aP();
                strValueOf = String.valueOf(c4672nM9863i.m10165U());
            }
            str = strValueOf;
            c4672n = c4672nM9863i;
            z3 = true;
        }
        if (c4655cM8433a != null) {
            C4672n c4672nM9863i2 = c4655cM8433a.m9863i();
            if (c4672nM9863i2 != null) {
                strM9533aP2 = c4672nM9863i2.m9533aP();
            }
            z4 = true;
        } else {
            C5162v.m14189a().m14241b(strM15737u, c4575f.f11927q);
            C5162v.m14189a().m14237a(c5273l, 17, c4575f.f11928r, c4672n);
            z4 = false;
        }
        String str2 = strM9533aP2;
        C4655c c4655c = (c4655cM8433a == null || (c4655cM8433a2 != null && C5197k.m14479a(c4655cM8433a.m9869o(), c4655cM8433a2.m9869o()) >= 0)) ? c4655cM8433a2 : c4655cM8433a;
        C5160f.m14149a(this.f11912b, strM15737u, c5273l, c4655c != null ? c4655c.m9863i() : null, z3 || z4, z3, z4, strM9533aP, str2, str);
        return c4655c;
    }

    /* JADX INFO: renamed from: a */
    private List<ATAdInfo> m8389a(Context context, C4575f c4575f, C5273l c5273l) {
        List<C4655c> listM8418d;
        String strM15737u = c5273l.m15737u();
        C5162v.m14189a();
        C4575f c4575fM14188a = C5162v.m14188a(strM15737u, String.valueOf(c5273l.m15668ao()));
        C4606ae c4606ae = new C4606ae();
        C4662d c4662d = new C4662d();
        if (c4575fM14188a != null) {
            m8399a(c4662d, this.f11912b, c5273l);
            c4606ae.m8891a(c4662d);
            c4606ae.m8890a(c4575fM14188a.f11927q);
            listM8418d = c4575fM14188a.m8418d(context);
        } else {
            listM8418d = null;
        }
        List<C4655c> listM8418d2 = c4575f.m8418d(context);
        if (listM8418d == null) {
            return m8390a(c4606ae, listM8418d2);
        }
        if (listM8418d2 == null || listM8418d2.size() == 0) {
            return m8390a(c4606ae, listM8418d);
        }
        listM8418d2.addAll(listM8418d);
        Collections.sort(listM8418d2, new AnonymousClass8());
        return m8390a(c4606ae, listM8418d2);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.f$8, reason: invalid class name */
    public class AnonymousClass8 implements Comparator<C4655c> {
        public AnonymousClass8() {
        }

        @Override // java.util.Comparator
        public final /* synthetic */ int compare(C4655c c4655c, C4655c c4655c2) {
            return C5197k.m14479a(c4655c.m9869o(), c4655c2.m9869o());
        }

        /* JADX INFO: renamed from: a */
        private static int m8470a(C4655c c4655c, C4655c c4655c2) {
            return C5197k.m14479a(c4655c.m9869o(), c4655c2.m9869o());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m8399a(C4662d c4662d, String str, C5273l c5273l) {
        c4662d.m9976a(str, c5273l.m15676aw(), c5273l.m15660ag());
    }

    /* JADX INFO: renamed from: b */
    private static C5273l m8411b(boolean z, Map<String, Object> map) {
        if (!z && map != null) {
            Object obj = map.get(CoreDebuggerManager.f18128a);
            if (obj instanceof C5273l) {
                return (C5273l) obj;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m8406a(C4575f c4575f) {
        return !TextUtils.isEmpty(c4575f.f11915e);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m8417c(C4575f c4575f) {
        InterfaceC5070d interfaceC5070d = c4575f.f11920j;
        if (interfaceC5070d != null) {
            interfaceC5070d.mo13330d();
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C5273l m8386a(boolean z, Map map) {
        if (z || map == null) {
            return null;
        }
        Object obj = map.get(CoreDebuggerManager.f18128a);
        if (obj instanceof C5273l) {
            return (C5273l) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8394a(C4575f c4575f, Context context, String str, String str2, C5273l c5273l, C4619ar c4619ar, C4672n c4672n, String str3, String str4, int i) {
        C5275n.m15745a(context).m15753a(c5273l, str, str2, c4575f.f11912b, c4619ar.f12588g, c4575f.new AnonymousClass2(c4672n, str3, c4619ar, c5273l, str4), i, false, c4619ar.m9078b(), true, null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m8395a(C4575f c4575f, Context context, String str, String str2, C5273l c5273l, C4672n c4672n, C4619ar c4619ar) {
        if (c4672n != null) {
            c4672n.m10270f(SystemClock.elapsedRealtime());
        }
        C5236h c5236h = new C5236h(context, str, c5273l, c4575f.new AnonymousClass3(c4619ar, context, str, str2, c5273l, c4672n));
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new C5233e());
        new C5235g(arrayList, c5236h, 0).mo14812a(c5236h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m8413b(C4575f c4575f, Context context, String str, String str2, C5273l c5273l, C4672n c4672n, C4619ar c4619ar) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        C4604ac c4604ac;
        char c;
        C4652bx c4652bx;
        Context context2;
        C4604ac c4604ac2;
        long jM15694bL;
        int iM15713bu;
        C4595g c4595g;
        C4646br c4646br;
        C4657cb c4657cb;
        C4604ac c4604ac3;
        Map<String, Object> map;
        List<C4652bx> list;
        boolean z5;
        boolean z6;
        boolean z7;
        C4645bq c4645bq;
        C4659cd c4659cd;
        String str3 = "";
        C4619ar c4619ar2 = null;
        C5160f.m14137a("1", c4672n, str2, str, "", 0, c5273l.m15668ao(), 0L);
        C4659cd c4659cd2 = new C4659cd(c4619ar, c5273l);
        C5177ah.m14338a(c4672n, c4659cd2);
        try {
        } catch (C4671m e) {
            e = e;
            z2 = 1;
            c4619ar2 = c4619ar;
        } catch (Throwable th) {
            th = th;
            z = 1;
            c4619ar2 = c4619ar;
        }
        try {
            if (c5273l.m15702bj()) {
                m8401a(c5273l, c4672n);
                m8414b(c5273l, c4672n);
                C4645bq c4645bqM14294a = C5172ac.m14294a(c5273l, c4672n);
                C4672n c4672nM9464c = c4645bqM14294a.m9464c();
                if (c4645bqM14294a.m9462b() == 0) {
                    c4672nM9464c.m10149L(5);
                    if (c4645bqM14294a.m9460a().m15602D() == 1) {
                        throw new C4671m(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfigInDebugerMode, "", ""), "No Adsource.");
                    }
                    throw new C4671m(ErrorCode.getErrorCode(ErrorCode.noAdsourceConfig, "", ""), "No Adsource.");
                }
                if (c4645bqM14294a.m9473i()) {
                    boolean zM9475k = c4645bqM14294a.m9475k();
                    ArrayList arrayList = new ArrayList(1);
                    C5172ac.m14303b(c4645bqM14294a, arrayList);
                    List<C4652bx> listM9466d = c4645bqM14294a.m9466d();
                    if (listM9466d != null && !listM9466d.isEmpty()) {
                        C5172ac.m14297a(c5273l, c4645bqM14294a.m9464c(), listM9466d);
                    }
                    List<C4652bx> listM14295a = C5172ac.m14295a(c4645bqM14294a, c4645bqM14294a.m9466d());
                    C4520a.m7776a().m7803b(str);
                    boolean z8 = arrayList.size() > 0;
                    if (z8 || !(c4645bqM14294a.m9468e() == null || c4645bqM14294a.m9468e().size() == 0)) {
                        z3 = zM9475k;
                        z4 = false;
                    } else {
                        z3 = zM9475k;
                        z4 = true;
                    }
                    c4672n.m10275g(SystemClock.elapsedRealtime());
                    if (z4 && ((listM14295a == null || listM14295a.size() == 0) && ((c4645bqM14294a.m9470f() == null || c4645bqM14294a.m9470f().size() == 0) && ((c4645bqM14294a.m9471g() == null || c4645bqM14294a.m9471g().size() == 0) && (c4645bqM14294a.m9472h() == null || c4645bqM14294a.m9472h().size() == 0))))) {
                        AdError errorCode = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                        c4672n.m10149L(6);
                        c4575f.m8403a(true, c4672n, errorCode, c4619ar);
                        c4575f.f11914d = false;
                        return;
                    }
                    C4441c.m7356a();
                    C4441c.m7364b(c4575f.f11911a, str, c5273l);
                    Map<String, Object> mapM13880b = C5125t.m13864a().m13880b(c4575f.f11912b);
                    Map<String, C4657cb> map2 = C5213w.m14772a(c4575f.f11911a).f17874a;
                    C4657cb c4657cbRemove = map2 != null ? map2.remove(str) : null;
                    C4646br c4646brM13899a = C5131u.m13896a(c4575f.f11911a).m13899a(str, str2);
                    C4604ac c4604acM8064a = C4550d.m8063a().m8064a(str);
                    C4604ac c4604ac4 = new C4604ac(str2);
                    boolean z9 = z8;
                    boolean z10 = z4;
                    C4550d.m8063a().m8066a(c4575f.f11912b, c4604ac4);
                    c4672n.m10246b(true);
                    c4672n.m10126B(c4659cd2.m9912f());
                    C4595g c4595g2 = new C4595g(c4619ar.m9075a());
                    c4595g2.f12221h = mapM13880b;
                    c4595g2.f12222i = c4672n;
                    c4595g2.m8709a(c4619ar);
                    c4595g2.m8708a(c4619ar.f12585d);
                    c4575f.f11915e = str2;
                    c4575f.f11923m = c4672n.m9525aH();
                    List<C4652bx> listM15797a = C5282u.m15797a(c5273l, c5273l.m15623Y());
                    if (listM15797a.size() > 0) {
                        c4604ac = c4604ac4;
                        c = 0;
                        c4652bx = listM15797a.get(0);
                    } else {
                        c4604ac = c4604ac4;
                        c = 0;
                        c4652bx = null;
                    }
                    if (c4652bx != null) {
                        for (C4652bx c4652bx2 : c4645bqM14294a.m9468e()) {
                            if (c4652bx2.m9576G().equals(c4652bx.m9576G())) {
                                c4595g = c4595g2;
                                z6 = z9;
                                z7 = z10;
                                c = 0;
                                c4646br = c4646brM13899a;
                                c4657cb = c4657cbRemove;
                                c4604ac3 = c4604acM8064a;
                                c4659cd = c4659cd2;
                                map = mapM13880b;
                                z5 = z3;
                                c4645bq = c4645bqM14294a;
                                list = listM14295a;
                                C4523c.a aVarM7819a = C4523c.m7818a().m7819a(context, str, str2, c4652bx2, c5273l, map, c4575f.f11927q);
                                if (aVarM7819a != null) {
                                    C4652bx c4652bxM7831d = aVarM7819a.m7831d();
                                    if (C5172ac.m14293a(0, c4672n, c4652bxM7831d, (C4684z) null) != null) {
                                        C4523c.m7818a().m7821a(str, c4652bxM7831d.m9576G());
                                    } else {
                                        c4595g.f12202K = aVarM7819a;
                                    }
                                    c4672n.m10264e(SystemClock.elapsedRealtime());
                                }
                            } else {
                                c4595g = c4595g2;
                                c4646br = c4646brM13899a;
                                c4657cb = c4657cbRemove;
                                c4604ac3 = c4604acM8064a;
                                map = mapM13880b;
                                list = listM14295a;
                                z5 = z3;
                                z6 = z9;
                                z7 = z10;
                                c = 0;
                                c4645bq = c4645bqM14294a;
                                c4659cd = c4659cd2;
                            }
                            c4595g2 = c4595g;
                            mapM13880b = map;
                            c4645bqM14294a = c4645bq;
                            c4659cd2 = c4659cd;
                            z9 = z6;
                            z10 = z7;
                            c4646brM13899a = c4646br;
                            c4657cbRemove = c4657cb;
                            c4604acM8064a = c4604ac3;
                            z3 = z5;
                            listM14295a = list;
                        }
                    }
                    C4595g c4595g3 = c4595g2;
                    C4646br c4646br2 = c4646brM13899a;
                    C4657cb c4657cb2 = c4657cbRemove;
                    C4604ac c4604ac5 = c4604acM8064a;
                    List<C4652bx> list2 = listM14295a;
                    boolean z11 = z3;
                    boolean z12 = z9;
                    boolean z13 = z10;
                    C4645bq c4645bq2 = c4645bqM14294a;
                    C4659cd c4659cd3 = c4659cd2;
                    C5159e.m14054a(c4575f.f11911a);
                    C5159e.m14055a(10, c4672n);
                    boolean z14 = 1;
                    z14 = 1;
                    Double[] dArr = new Double[1];
                    Boolean boolM15706bn = c5273l.m15706bn();
                    if (c4645bq2.m9474j() || (boolM15706bn != null && boolM15706bn.booleanValue())) {
                        context2 = context;
                        c4604ac2 = c4604ac;
                        C4655c c4655cM7793a = C4520a.m7776a().m7793a(context2, str);
                        if (c4655cM7793a != null) {
                            dArr[c] = Double.valueOf(c4655cM7793a.m9868n());
                        }
                    } else {
                        context2 = context;
                        c4604ac2 = c4604ac;
                    }
                    C4539c c4539cM8007a = C4542f.m7982a().m8007a(c5273l);
                    boolean z15 = (c4539cM8007a == null || !c4539cM8007a.m7964f()) ? c : 1;
                    boolean zM15693bK = c5273l.m15693bK();
                    if (z15 == 0 && !zM15693bK) {
                        z14 = c;
                    }
                    if (z14 == 0 || z15 != 0) {
                        jM15694bL = -1;
                    } else {
                        Long biddingWaitMaxTime = ATAdRealTimeFilter.getInstance().getBiddingWaitMaxTime();
                        if (biddingWaitMaxTime != null) {
                            jM15694bL = biddingWaitMaxTime.longValue();
                        } else {
                            jM15694bL = c5273l.m15694bL() > 0 ? c5273l.m15694bL() : 5000L;
                        }
                    }
                    long j = jM15694bL;
                    C5243i c5243i = new C5243i(list2);
                    C5242h c5242h = new C5242h();
                    c5242h.f18019a = str;
                    c5242h.f18020b = str2;
                    c5242h.f18021c = c4659cd3;
                    c5242h.f18022d = list2;
                    c5242h.f18023e = c4645bq2.m9472h();
                    c5242h.f18027i = z13;
                    c5242h.f18028j = c4672n.m9528aK();
                    c5242h.f18029k = c4657cb2;
                    c5242h.f18031m = c4646br2;
                    c5242h.f18030l = c5243i;
                    c5242h.f18033o = c4604ac5;
                    c5242h.f18032n = c4604ac2;
                    c5242h.f18024f = c4645bq2.m9470f();
                    c5242h.f18025g = c4645bq2.m9471g();
                    Double d = dArr[0];
                    c5242h.f18026h = d != null ? d.doubleValue() : 0.0d;
                    c5242h.f18034p = c4645bq2.m9468e();
                    c5242h.f18035q = z15;
                    c4595g3.m8711a(c5242h);
                    c4575f.f11913c.put(str2, c4595g3);
                    C4666h c4666h = c4619ar.f12594m;
                    if (c4666h != null) {
                        c4666h.m10031h(System.currentTimeMillis());
                    }
                    C5160f.m14074a(c4619ar.f12594m, c4672n);
                    C4600h c4600h = new C4600h(str, c4595g3);
                    c4595g3.m8710a(c4600h);
                    c4600h.m8806a(c5273l, z11);
                    c4600h.m8805a(c4575f.f11921k);
                    if (z13 || z14 == 0) {
                        c4600h.m8803a();
                    }
                    c4575f.f11914d = false;
                    if (!z13) {
                        List<C4652bx> listM9468e = c4645bq2.m9468e();
                        try {
                            C4601a c4601a = new C4601a();
                            c4601a.f12355b = context2;
                            c4601a.f12356c = c4619ar;
                            c4601a.f12357d = str2;
                            c4601a.f12358e = str;
                            c4601a.f12359f = c5273l.m15668ao();
                            c4601a.f12360g = c5273l.m15624Z();
                            c4601a.f12361h = c5273l.m15620V();
                            c4601a.f12362i = c5273l.m15603E();
                            C4685i.m10824a();
                            c4601a.f12365l = C4685i.m10826a(c5273l, z12);
                            C4685i.m10824a();
                            c4601a.f12368o = C4685i.m10825a(c5273l);
                            C4685i.m10824a();
                            c4601a.f12369p = C4685i.m10831b(c5273l);
                            c4601a.f12363j = listM9468e;
                            c4601a.f12367n = c4659cd3;
                            c4601a.f12372s = c4672n;
                            c4601a.f12375v = c4657cb2;
                            c4601a.f12376w = c4646br2;
                            c4601a.f12377x = c4604ac5;
                            c4601a.f12370q = C5125t.m13864a().m13880b(c4575f.f11912b);
                            c4601a.f12366m = z12;
                            if (c4619ar.f12584c == 8) {
                                c4601a.f12373t = 7;
                            }
                            c4601a.f12378y = c5243i;
                            c4601a.f12346A = c4619ar.f12593l;
                            c4601a.f12347B = C4550d.m8063a().m8071c(c4575f.f11912b);
                            if (boolM15706bn == null || !boolM15706bn.booleanValue()) {
                                iM15713bu = 0;
                            } else {
                                iM15713bu = 0;
                                Double d2 = dArr[0];
                                if (d2 != null) {
                                    c4601a.f12348C = d2.doubleValue();
                                }
                            }
                            if (z11 && c5273l.m15713bu() > 0) {
                                iM15713bu = c5273l.m15713bu();
                            }
                            c4601a.f12349D = iM15713bu;
                            c4601a.f12350E = c5273l.m15686bD();
                            c4601a.f12351F = c4600h;
                            c4601a.f12354I = c4539cM8007a;
                            c4601a.f12352G = z14;
                            c4601a.f12353H = j;
                            C4504b c4504b = new C4504b(c4601a);
                            c4504b.mo7614a(ATSDK.isNetworkLogDebug());
                            c4504b.mo7613a(c4575f.new AnonymousClass4(c4659cd3, c4595g3));
                        } catch (Throwable th2) {
                            C5160f.m14180b("notifyBiddingFinish error", th2.getMessage() + ", " + C5202p.m14647a(th2.getStackTrace()), C4569s.m8182b().m8338r());
                            c4595g3.m8718e();
                        }
                    }
                    int i = c4619ar.f12584c;
                    if (i == 0 || i == 3) {
                        C5162v.m14189a().m14237a(c5273l, 15, c4619ar, c4672n);
                        return;
                    }
                    return;
                }
                c4672nM9464c.m10149L(6);
                AdError errorCode2 = ErrorCode.getErrorCode(ErrorCode.noAvailableAdsource, "", "");
                throw new C4671m(errorCode2, errorCode2.printStackTrace());
            }
            c4672n.m10149L(5);
            throw new C4671m(ErrorCode.getErrorCode(ErrorCode.placementAdClose, "", ""), "Strategy is close.");
        } catch (C4671m e2) {
            e = e2;
            z2 = str3;
            c4575f.m8404a(z2, c4672n, e, c4619ar2);
        } catch (Throwable th3) {
            th = th3;
            z = str3;
            c4575f.m8404a(z, c4672n, th, c4619ar2);
        }
    }
}
