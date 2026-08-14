package com.anythink.core.common;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATAdRequest;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.ATSharedPlacementConfig;
import com.anythink.core.api.AdError;
import com.anythink.core.basead.adx.api.ATAdxSetting;
import com.anythink.core.common.p115b.C4541e;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4606ae;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4655c;
import com.anythink.core.common.p121h.C4672n;
import com.anythink.core.common.p183r.C5079b;
import com.anythink.core.common.p183r.C5080c;
import com.anythink.core.common.p183r.C5082e;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.common.p183r.C5085h;
import com.anythink.core.common.p183r.InterfaceC5078a;
import com.anythink.core.common.p183r.InterfaceC5081d;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p215e.C5263b;
import com.anythink.core.p215e.C5265d;
import com.anythink.core.p215e.C5273l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.anythink.core.common.v */
/* JADX INFO: loaded from: classes2.dex */
public class C5162v {

    /* JADX INFO: renamed from: a */
    public static final String f17455a = "v";

    /* JADX INFO: renamed from: x */
    private static volatile C5162v f17456x;

    /* JADX INFO: renamed from: e */
    private volatile Handler f17460e;

    /* JADX INFO: renamed from: f */
    private C5084g f17461f;

    /* JADX INFO: renamed from: g */
    private List<C5085h> f17462g;

    /* JADX INFO: renamed from: l */
    private Map<String, C5080c> f17467l;

    /* JADX INFO: renamed from: m */
    private Map<String, a> f17468m;

    /* JADX INFO: renamed from: n */
    private int f17469n;

    /* JADX INFO: renamed from: o */
    private ATSharedPlacementConfig f17470o;

    /* JADX INFO: renamed from: p */
    private List<C5085h> f17471p;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f17458c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: q */
    private final int f17472q = 0;

    /* JADX INFO: renamed from: r */
    private final int f17473r = 1;

    /* JADX INFO: renamed from: s */
    private final int f17474s = 2;

    /* JADX INFO: renamed from: t */
    private final int f17475t = 3;

    /* JADX INFO: renamed from: u */
    private int f17476u = 0;

    /* JADX INFO: renamed from: v */
    private long f17477v = -1;

    /* JADX INFO: renamed from: w */
    private final int f17478w = 30000;

    /* JADX INFO: renamed from: b */
    private final Context f17457b = C4569s.m8182b().m8317g();

    /* JADX INFO: renamed from: h */
    private final Map<String, C5085h> f17463h = new ConcurrentHashMap(4);

    /* JADX INFO: renamed from: i */
    private final Map<String, Boolean> f17464i = new ConcurrentHashMap(4);

    /* JADX INFO: renamed from: k */
    private final Set<String> f17466k = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: j */
    private final Set<String> f17465j = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: d */
    private final C5082e f17459d = new C5082e();

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ int m14218c(C5162v c5162v) {
        c5162v.f17476u = 3;
        return 3;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m14234a(ATSharedPlacementConfig aTSharedPlacementConfig) {
        if (aTSharedPlacementConfig == null) {
            if (ATSDK.isNetworkLogDebug()) {
                Log.i("anythink", "setSharedPlacementConfig: null");
            }
            return;
        }
        if (ATSDK.isNetworkLogDebug()) {
            Log.i("anythink", "setSharedPlacementConfig: " + aTSharedPlacementConfig.toString());
        }
        this.f17470o = aTSharedPlacementConfig;
        List<C5085h> list = this.f17462g;
        if (list != null) {
            for (C5085h c5085h : list) {
                m14222c(c5085h.f16830b, String.valueOf(c5085h.f16829a));
            }
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        String f17514a;

        /* JADX INFO: renamed from: b */
        ATAdRequest f17515b;

        public a(String str, ATAdRequest aTAdRequest) {
            this.f17514a = str;
            this.f17515b = aTAdRequest;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (C5162v.this) {
                try {
                    if (C5162v.this.m14240a(this.f17514a)) {
                        if (this.f17515b == null) {
                            this.f17515b = new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build();
                        }
                        C5162v.this.m14193a((C5085h) C5162v.this.f17463h.get(this.f17514a), 11, this.f17515b);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C5162v m14189a() {
        if (f17456x == null) {
            synchronized (C5162v.class) {
                try {
                    if (f17456x == null) {
                        f17456x = new C5162v();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f17456x;
    }

    private C5162v() {
    }

    /* JADX INFO: renamed from: a */
    private void m14203a(Runnable runnable) {
        m14204a(runnable, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14204a(Runnable runnable, long j) {
        Handler handlerM14219c = m14219c();
        if (handlerM14219c != null) {
            handlerM14219c.postDelayed(runnable, j);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14213b(Runnable runnable) {
        Handler handlerM14219c = m14219c();
        if (handlerM14219c != null) {
            handlerM14219c.removeCallbacks(runnable);
        }
    }

    /* JADX INFO: renamed from: c */
    private Handler m14219c() {
        if (this.f17460e == null) {
            synchronized (C5162v.class) {
                try {
                    if (this.f17460e == null) {
                        this.f17460e = C5185d.m14395a().m14402a(15);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.f17460e;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14239a(C5273l c5273l) {
        if (c5273l == null || ATAdxSetting.getInstance().isAdxNetworkMode(c5273l.m15725i()) || C4541e.m7977b()) {
            return false;
        }
        return m14240a(c5273l.m15737u());
    }

    /* JADX INFO: renamed from: a */
    private boolean m14207a(C5085h c5085h) {
        List<ATAdInfo> listM8436a;
        String str = c5085h.f16830b;
        C4575f c4575fM14188a = m14240a(str) ? m14188a(str, String.valueOf(c5085h.f16829a)) : null;
        if (c4575fM14188a == null) {
            return false;
        }
        int i = c5085h.f16832d;
        double d = c5085h.f16833e;
        boolean z = i > 0 && (listM8436a = c4575fM14188a.m8436a(this.f17457b, (C4606ae) null)) != null && listM8436a.size() < i;
        if (z) {
            return true;
        }
        if (d > 0.0d) {
            HashMap map = new HashMap();
            C4606ae c4606ae = new C4606ae();
            c4606ae.m8892a(map);
            C4655c c4655cM8433a = c4575fM14188a.m8433a(this.f17457b, false, false, c4606ae);
            if (c4655cM8433a != null && c4655cM8433a.m9868n() < d) {
                return true;
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m14235a(final C5084g c5084g) {
        try {
            if (m14217b(c5084g)) {
                if (C4541e.m7977b()) {
                    return;
                }
                if (c5084g.m13416i()) {
                    if (this.f17476u == 0 && this.f17477v == -1) {
                        this.f17477v = SystemClock.elapsedRealtime() + c5084g.m13407a();
                    }
                    m14204a(new Runnable() { // from class: com.anythink.core.common.v.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5162v.this.m14220c(c5084g);
                        }
                    }, 0L);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    private boolean m14225d() {
        boolean z = m14219c() == null;
        if (z) {
            C5160f.m14180b("shared handler error", "thread create failed", C4569s.m8182b().m8338r());
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    private boolean m14217b(C5084g c5084g) {
        boolean z = false;
        if (C4569s.m8182b().m8225B() || m14225d()) {
            this.f17458c.set(false);
            return false;
        }
        if (c5084g == null) {
            this.f17458c.set(false);
            return false;
        }
        List<C5085h> listM13412e = c5084g.m13412e();
        this.f17462g = listM13412e;
        AtomicBoolean atomicBoolean = this.f17458c;
        if (listM13412e != null && !listM13412e.isEmpty()) {
            z = true;
        }
        atomicBoolean.set(z);
        this.f17461f = c5084g;
        this.f17463h.clear();
        this.f17463h.putAll(c5084g.m13411d());
        return this.f17458c.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m14236a(C5084g c5084g, C5273l c5273l, final C4619ar c4619ar) {
        String strM15737u;
        final C5085h c5085h;
        if (c5273l == null) {
            strM15737u = "";
        } else {
            strM15737u = c5273l.m15737u();
        }
        if (!m14217b(c5084g) || TextUtils.isEmpty(strM15737u) || C4541e.m7977b() || !c5084g.m13408a(12, strM15737u) || (c5085h = this.f17463h.get(strM15737u)) == null || this.f17465j.contains(strM15737u)) {
            return;
        }
        this.f17465j.add(strM15737u);
        c5085h.f16834f = c4619ar;
        c5085h.f16836h = c5273l;
        m14204a(new Runnable() { // from class: com.anythink.core.common.v.3
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C5162v.this) {
                    try {
                        C5162v c5162v = C5162v.this;
                        C5085h c5085h2 = c5085h;
                        c5162v.m14216b(c5085h2.f16830b, String.valueOf(c5085h2.f16829a));
                        C4619ar c4619ar2 = c4619ar;
                        C5162v.m14197a(C5162v.this, c5085h, c4619ar2 != null ? c4619ar2.m9078b() : null);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m14216b(String str, String str2) {
        C5125t.m13864a().m13877a(str, false);
        m14222c(str, str2);
    }

    /* JADX INFO: renamed from: c */
    private void m14222c(String str, String str2) {
        Map<String, Object> nativeLocalExtra;
        if (this.f17470o == null) {
            return;
        }
        str2.hashCode();
        switch (str2) {
            case "0":
                nativeLocalExtra = this.f17470o.getNativeLocalExtra();
                break;
            case "1":
                nativeLocalExtra = this.f17470o.getRewardVideoLocalExtra();
                break;
            case "2":
                nativeLocalExtra = this.f17470o.getBannerLocalExtra();
                break;
            case "3":
                nativeLocalExtra = this.f17470o.getInterstitialLocalExtra();
                break;
            case "4":
                nativeLocalExtra = this.f17470o.getSplashLocalExtra();
                break;
            default:
                nativeLocalExtra = null;
                break;
        }
        C5125t.m13864a().m13875a(str, nativeLocalExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public synchronized void m14226e() {
        try {
            this.f17476u = 2;
            List<C5085h> list = this.f17471p;
            ArrayList arrayList = new ArrayList(3);
            int iMin = Math.min(this.f17461f.m13409b(), list.size());
            for (int i = 0; i < iMin; i++) {
                arrayList.add(list.get(i));
            }
            list.removeAll(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m14209b((C5085h) it.next());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private List<C5085h> m14190a(List<C5085h> list) {
        ArrayList arrayList = new ArrayList(3);
        int iMin = Math.min(this.f17461f.m13409b(), list.size());
        for (int i = 0; i < iMin; i++) {
            arrayList.add(list.get(i));
        }
        list.removeAll(arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private void m14209b(C5085h c5085h) {
        m14193a(c5085h, 10, new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build());
    }

    /* JADX INFO: renamed from: a */
    private void m14194a(C5085h c5085h, ATAdRequest aTAdRequest) {
        if (aTAdRequest == null) {
            aTAdRequest = new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build();
        }
        m14193a(c5085h, 12, aTAdRequest);
    }

    /* JADX INFO: renamed from: b */
    private void m14210b(C5085h c5085h, ATAdRequest aTAdRequest) {
        if (aTAdRequest == null) {
            aTAdRequest = new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build();
        }
        m14193a(c5085h, 6, aTAdRequest);
    }

    /* JADX INFO: renamed from: a */
    public final void m14238a(final String str, final ATAdRequest aTAdRequest) {
        if (this.f17461f == null || C4541e.m7977b() || !this.f17461f.m13408a(6, str)) {
            return;
        }
        m14204a(new Runnable() { // from class: com.anythink.core.common.v.4
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C5162v.this) {
                    try {
                        if (C5162v.this.m14240a(str)) {
                            C5162v.m14211b(C5162v.this, (C5085h) C5162v.this.f17463h.get(str), aTAdRequest);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, 0L);
    }

    /* JADX INFO: renamed from: b */
    public final synchronized void m14241b(final String str, final ATAdRequest aTAdRequest) {
        m14204a(new Runnable() { // from class: com.anythink.core.common.v.5
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (C5162v.this) {
                    try {
                        if (TextUtils.isEmpty(str)) {
                            return;
                        }
                        if (C5162v.this.f17466k.contains(str)) {
                            if (C5162v.this.f17468m == null || C5162v.this.f17468m.get(str) == null) {
                                C5162v.this.m14221c(str, aTAdRequest);
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m14193a(C5085h c5085h, int i, ATAdRequest aTAdRequest) {
        if (c5085h == null) {
            Log.e(f17455a, "loadSharedPlacement: sharedPlaceInfo = null");
            return;
        }
        if (i != 16) {
            this.f17459d.m13400a(c5085h);
        }
        m14214b(c5085h.f16830b);
        Boolean bool = this.f17464i.get(c5085h.f16830b);
        Boolean bool2 = Boolean.TRUE;
        if (bool2.equals(bool)) {
            return;
        }
        this.f17464i.put(c5085h.f16830b, bool2);
        if (i == 10 || i == 12) {
            if (i == 10) {
                this.f17469n++;
            }
            this.f17465j.add(c5085h.f16830b);
        }
        C5080c c5080c = new C5080c(c5085h.f16830b);
        if (this.f17467l == null) {
            this.f17467l = new ConcurrentHashMap();
        }
        this.f17467l.put(c5080c.m13391a(), c5080c);
        C5185d.m14395a().m14405a((Runnable) new AnonymousClass6(c5085h, i, aTAdRequest, c5080c), 2);
    }

    /* JADX INFO: renamed from: com.anythink.core.common.v$6, reason: invalid class name */
    public class AnonymousClass6 implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C5085h f17491a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f17492b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ ATAdRequest f17493c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C5080c f17494d;

        public AnonymousClass6(C5085h c5085h, int i, ATAdRequest aTAdRequest, C5080c c5080c) {
            this.f17491a = c5085h;
            this.f17492b = i;
            this.f17493c = aTAdRequest;
            this.f17494d = c5080c;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final C5079b c5079b = new C5079b(this.f17491a, this.f17492b, this.f17493c);
            if (this.f17492b == 10) {
                c5079b.m13378b();
                c5079b.m13376a(C5162v.this.f17461f.m13410c());
            }
            c5079b.m13377a(new InterfaceC5081d() { // from class: com.anythink.core.common.v.6.1
                @Override // com.anythink.core.common.p183r.InterfaceC5081d
                /* JADX INFO: renamed from: a */
                public final void mo13397a(final String str, final C5085h c5085h) {
                    C5162v.this.f17464i.remove(c5085h.f16830b);
                    synchronized (C5162v.this) {
                        C5162v.this.m14204a(new Runnable() { // from class: com.anythink.core.common.v.6.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C5162v.this.m14206a(str, c5085h, c5079b);
                            }
                        }, 0L);
                    }
                }

                @Override // com.anythink.core.common.p183r.InterfaceC5081d
                /* JADX INFO: renamed from: a */
                public final void mo13398a(final String str, final C5085h c5085h, final AdError adError) {
                    C5162v.this.f17464i.remove(c5085h.f16830b);
                    synchronized (C5162v.this) {
                        C5162v.this.m14204a(new Runnable() { // from class: com.anythink.core.common.v.6.1.2
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C5162v.this.m14215b(str, c5085h, c5079b);
                            }
                        }, 0L);
                    }
                }

                @Override // com.anythink.core.common.p183r.InterfaceC5081d
                /* JADX INFO: renamed from: b */
                public final void mo13399b(final String str, final C5085h c5085h) {
                    C5162v.this.f17464i.remove(c5085h.f16830b);
                    synchronized (C5162v.this) {
                        C5162v.this.m14204a(new Runnable() { // from class: com.anythink.core.common.v.6.1.3
                            @Override // java.lang.Runnable
                            public final void run() {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                C5162v.this.m14205a(str, c5079b);
                            }
                        }, 0L);
                    }
                }
            });
            this.f17494d.m13392a(c5079b);
            this.f17494d.m13394c();
        }
    }

    /* JADX INFO: renamed from: b */
    private void m14214b(String str) {
        Map<String, a> map;
        a aVarRemove;
        if (TextUtils.isEmpty(str) || (map = this.f17468m) == null || (aVarRemove = map.remove(str)) == null) {
            return;
        }
        m14213b(aVarRemove);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m14240a(String str) {
        try {
            if (!this.f17458c.get() || C4569s.m8182b().m8225B() || TextUtils.isEmpty(str)) {
                return false;
            }
            return this.f17463h.containsKey(str);
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:32:0x006d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m14206a(String str, C5085h c5085h, C5079b c5079b) {
        List<ATAdInfo> listM8436a;
        try {
            this.f17459d.m13400a(c5085h);
            C5080c c5080cRemove = this.f17467l.remove(str);
            if (c5080cRemove != null && c5079b != null) {
                String str2 = c5085h.f16830b;
                C4575f c4575fM14188a = m14240a(str2) ? m14188a(str2, String.valueOf(c5085h.f16829a)) : null;
                if (c4575fM14188a != null) {
                    int i = c5085h.f16832d;
                    double d = c5085h.f16833e;
                    boolean z = i > 0 && (listM8436a = c4575fM14188a.m8436a(this.f17457b, (C4606ae) null)) != null && listM8436a.size() < i;
                    if (!z) {
                        if (d > 0.0d) {
                            HashMap map = new HashMap();
                            C4606ae c4606ae = new C4606ae();
                            c4606ae.m8892a(map);
                            C4655c c4655cM8433a = c4575fM14188a.m8433a(this.f17457b, false, false, c4606ae);
                            if (c4655cM8433a == null || c4655cM8433a.m9868n() >= d) {
                                if (z) {
                                }
                            }
                        }
                    }
                    m14221c(c5080cRemove.m13396e(), c5079b.m13375a());
                }
                m14192a(c5080cRemove, c5079b);
            }
        } finally {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m14215b(String str, C5085h c5085h, final C5079b c5079b) {
        this.f17459d.m13401a(c5085h, m14219c(), new InterfaceC5078a() { // from class: com.anythink.core.common.v.7
            @Override // com.anythink.core.common.p183r.InterfaceC5078a
            /* JADX INFO: renamed from: a */
            public final void mo13372a(int i, C5085h c5085h2) {
                C5079b c5079b2 = c5079b;
                C5162v.this.m14193a(c5085h2, i, c5079b2 != null ? c5079b2.m13375a() : null);
            }
        });
        C5080c c5080cRemove = this.f17467l.remove(str);
        if (c5080cRemove != null && c5079b != null) {
            m14221c(c5080cRemove.m13396e(), c5079b.m13375a());
            m14192a(c5080cRemove, c5079b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m14205a(String str, C5079b c5079b) {
        C5080c c5080c = this.f17467l.get(str);
        if (c5080c == null) {
            return;
        }
        m14192a(c5080c, c5079b);
    }

    /* JADX INFO: renamed from: a */
    private void m14192a(C5080c c5080c, C5079b c5079b) {
        this.f17466k.add(c5080c.m13396e());
        if (c5080c.m13395d() == 10 && c5080c.m13393b()) {
            this.f17469n--;
            if (this.f17469n >= this.f17461f.m13409b()) {
                return;
            }
            if (!this.f17471p.isEmpty()) {
                C5085h c5085hRemove = this.f17471p.remove(0);
                ATAdRequest aTAdRequestM13375a = c5079b != null ? c5079b.m13375a() : null;
                if (aTAdRequestM13375a == null) {
                    aTAdRequestM13375a = new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build();
                }
                m14193a(c5085hRemove, 10, aTAdRequestM13375a);
                return;
            }
            if (this.f17469n == 0) {
                this.f17476u = 3;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private C4575f m14223d(String str, String str2) {
        if (m14240a(str)) {
            return m14188a(str, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static C4575f m14188a(String str, String str2) {
        return C5125t.m13864a().m13867a(str, str2);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m14242b() {
        return this.f17458c.get();
    }

    /* JADX INFO: renamed from: a */
    public final void m14237a(C5273l c5273l, final int i, final C4619ar c4619ar, C4672n c4672n) {
        String strM15737u;
        final C5085h c5085h;
        String strM15725i = "";
        if (c5273l != null) {
            try {
                strM15737u = c5273l.m15737u();
            } catch (Throwable unused) {
                return;
            }
        } else {
            strM15737u = "";
        }
        if (c5273l != null) {
            strM15725i = c5273l.m15725i();
        }
        C5263b c5263bM15374b = C5265d.m15352a(C4569s.m8182b().m8317g()).m15374b(C4569s.m8182b().m8334p());
        if (c5263bM15374b != null && !TextUtils.isEmpty(strM15737u) && !strM15737u.equals(strM15725i)) {
            C5084g c5084gM15267g = c5263bM15374b.m15267g();
            if (m14217b(c5084gM15267g) && !C4541e.m7977b() && c5084gM15267g.m13408a(i, strM15737u) && (c5085h = this.f17463h.get(strM15737u)) != null) {
                if (Boolean.TRUE.equals(this.f17464i.get(strM15737u))) {
                    return;
                }
                c5085h.f16836h = c5273l;
                c5085h.f16835g = c4672n;
                c5085h.f16834f = c4619ar;
                this.f17459d.m13400a(c5085h);
                m14204a(new Runnable() { // from class: com.anythink.core.common.v.8
                    @Override // java.lang.Runnable
                    public final void run() {
                        C4619ar c4619ar2 = c4619ar;
                        C5162v.this.m14193a(c5085h, i, c4619ar2 != null ? c4619ar2.m9078b() : null);
                    }
                }, i == 15 ? c5084gM15267g.m13413f() : 0L);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    private static Context m14228f() {
        return C4569s.m8182b().m8317g();
    }

    /* JADX INFO: renamed from: g */
    private static boolean m14231g() {
        return C4541e.m7977b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public synchronized void m14220c(C5084g c5084g) {
        try {
            if (C4541e.m7977b()) {
                return;
            }
            if (this.f17476u == 0) {
                this.f17476u = 1;
                this.f17471p = Collections.synchronizedList(new ArrayList());
                for (C5085h c5085h : this.f17462g) {
                    if (!this.f17465j.contains(c5085h.f16830b)) {
                        Integer[] numArr = c5085h.f16839k;
                        if (numArr != null) {
                            if (Arrays.asList(numArr).contains(10)) {
                                this.f17471p.add(c5085h);
                                m14216b(c5085h.f16830b, String.valueOf(c5085h.f16829a));
                            }
                        } else if (c5084g != null && c5084g.m13417j()) {
                            this.f17471p.add(c5085h);
                            m14216b(c5085h.f16830b, String.valueOf(c5085h.f16829a));
                        }
                    }
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.f17477v;
                m14204a(new Runnable() { // from class: com.anythink.core.common.v.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C4569s.m8182b().m8225B()) {
                            C5162v.this.f17458c.set(false);
                            C5162v.m14218c(C5162v.this);
                        } else if (C5162v.this.f17471p != null && !C5162v.this.f17471p.isEmpty()) {
                            C5162v.this.m14226e();
                        } else {
                            C5162v.m14218c(C5162v.this);
                        }
                    }
                }, jElapsedRealtime < j ? j - SystemClock.elapsedRealtime() : 0L);
                return;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList<String> arrayList2 = new ArrayList();
            List<C5085h> list = this.f17462g;
            if (list != null) {
                for (C5085h c5085h2 : list) {
                    if (c5085h2 != null) {
                        Integer[] numArr2 = c5085h2.f16839k;
                        if (numArr2 != null) {
                            if (Arrays.asList(numArr2).contains(10)) {
                                arrayList.add(c5085h2.f16830b);
                            }
                        } else if (c5084g != null && c5084g.m13417j()) {
                            arrayList.add(c5085h2.f16830b);
                        }
                    }
                }
            }
            Set<String> set = this.f17465j;
            if (set != null) {
                arrayList2.addAll(set);
            }
            if (!arrayList2.isEmpty()) {
                arrayList2.removeAll(arrayList);
            }
            Set<String> set2 = this.f17465j;
            if (set2 != null) {
                arrayList.removeAll(set2);
            }
            if (!arrayList.isEmpty()) {
                this.f17471p = Collections.synchronizedList(new ArrayList());
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C5085h c5085h3 = this.f17463h.get((String) it.next());
                    if (c5085h3 != null) {
                        m14216b(c5085h3.f16830b, String.valueOf(c5085h3.f16829a));
                        if (this.f17476u == 3) {
                            m14209b(c5085h3);
                        } else {
                            this.f17471p.add(c5085h3);
                        }
                    }
                }
            }
            if (!arrayList2.isEmpty()) {
                for (String str : arrayList2) {
                    m14214b(str);
                    this.f17465j.remove(str);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m14221c(String str, ATAdRequest aTAdRequest) {
        C5084g c5084g;
        if (!C4541e.m7977b() && (c5084g = this.f17461f) != null && c5084g.m13408a(11, str) && m14240a(str)) {
            C5085h c5085h = this.f17463h.get(str);
            if (c5085h == null) {
                Log.e(f17455a, "startScheduleLoadTask: sharedPlaceInfo = null");
                return;
            }
            if (this.f17468m == null) {
                this.f17468m = new ConcurrentHashMap(5);
            }
            int i = c5085h.f16831c;
            if (i < 30000) {
                i = 30000;
            }
            a aVar = new a(str, aTAdRequest);
            this.f17468m.put(str, aVar);
            m14204a(aVar, i);
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m14197a(C5162v c5162v, C5085h c5085h, ATAdRequest aTAdRequest) {
        if (aTAdRequest == null) {
            aTAdRequest = new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build();
        }
        c5162v.m14193a(c5085h, 12, aTAdRequest);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m14211b(C5162v c5162v, C5085h c5085h, ATAdRequest aTAdRequest) {
        if (aTAdRequest == null) {
            aTAdRequest = new ATAdRequest.Builder().setChannelSource(C4569s.m8182b().m8230G()).build();
        }
        c5162v.m14193a(c5085h, 6, aTAdRequest);
    }
}
