package com.anythink.core.p109c;

import android.os.SystemClock;
import android.text.TextUtils;
import com.anythink.core.api.ATAdConst;
import com.anythink.core.api.ATBidRequestInfo;
import com.anythink.core.api.ATSDK;
import com.anythink.core.api.AdError;
import com.anythink.core.api.bridge.ATBaseAdAdapter;
import com.anythink.core.common.p114a.C4529i;
import com.anythink.core.common.p115b.C4539c;
import com.anythink.core.common.p121h.C4601a;
import com.anythink.core.common.p121h.C4605ad;
import com.anythink.core.common.p121h.C4617ap;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p121h.C4684z;
import com.anythink.core.common.p157m.InterfaceC4915s;
import com.anythink.core.common.p190t.C5129d;
import com.anythink.core.common.p190t.InterfaceRunnableC5127b;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5170aa;
import com.anythink.core.common.p202v.C5172ac;
import com.anythink.core.common.p202v.p204b.C5182a;
import com.anythink.core.common.p202v.p204b.C5185d;
import com.anythink.core.p109c.C4519h;
import com.anythink.core.p109c.p111b.InterfaceC4506b;
import com.anythink.core.p109c.p112c.C4509a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.anythink.core.c.e */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC4516e extends AbstractC4512d {

    /* JADX INFO: renamed from: k */
    public static final double f10890k = 10000.0d;

    /* JADX INFO: renamed from: A */
    ConcurrentHashMap<String, C4652bx> f10891A;

    /* JADX INFO: renamed from: B */
    ConcurrentHashMap<String, C4652bx> f10892B;

    /* JADX INFO: renamed from: C */
    Queue<C4652bx> f10893C;

    /* JADX INFO: renamed from: D */
    InterfaceRunnableC5127b f10894D;

    /* JADX INFO: renamed from: l */
    final String f10895l;

    /* JADX INFO: renamed from: m */
    protected final List<C4509a> f10896m;

    /* JADX INFO: renamed from: n */
    List<C4652bx> f10897n;

    /* JADX INFO: renamed from: o */
    List<C4652bx> f10898o;

    /* JADX INFO: renamed from: p */
    String f10899p;

    /* JADX INFO: renamed from: q */
    String f10900q;

    /* JADX INFO: renamed from: r */
    String f10901r;

    /* JADX INFO: renamed from: s */
    InterfaceC4506b f10902s;

    /* JADX INFO: renamed from: t */
    long f10903t;

    /* JADX INFO: renamed from: u */
    long f10904u;

    /* JADX INFO: renamed from: v */
    C4539c f10905v;

    /* JADX INFO: renamed from: w */
    protected AtomicBoolean f10906w;

    /* JADX INFO: renamed from: x */
    protected AtomicBoolean f10907x;

    /* JADX INFO: renamed from: y */
    ConcurrentHashMap<String, C4652bx> f10908y;

    /* JADX INFO: renamed from: z */
    ConcurrentHashMap<String, C4652bx> f10909z;

    /* JADX INFO: renamed from: a */
    public abstract void mo7628a(List<JSONObject> list, InterfaceC4915s interfaceC4915s);

    /* JADX INFO: renamed from: b */
    public abstract String mo7630b();

    /* JADX INFO: renamed from: com.anythink.core.c.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        long f10930a;

        /* JADX INFO: renamed from: b */
        long f10931b;

        /* JADX INFO: renamed from: c */
        long f10932c = 0;

        public b(long j, long j2) {
            this.f10930a = j;
            this.f10931b = j2;
        }

        /* JADX INFO: renamed from: a */
        private long m7751a() {
            return this.f10930a;
        }

        /* JADX INFO: renamed from: b */
        private long m7753b() {
            return this.f10931b;
        }

        /* JADX INFO: renamed from: c */
        private long m7754c() {
            return this.f10932c;
        }

        /* JADX INFO: renamed from: a */
        private void m7752a(long j) {
            this.f10932c = j;
        }
    }

    public AbstractC4516e(C4601a c4601a) {
        super(c4601a);
        this.f10895l = getClass().getSimpleName() + SymbolExpUtil.SYMBOL_COLON;
        this.f10896m = new ArrayList();
        this.f10897n = new ArrayList();
        this.f10898o = new ArrayList();
        this.f10906w = new AtomicBoolean(false);
        this.f10907x = new AtomicBoolean(false);
        this.f10908y = new ConcurrentHashMap<>();
        this.f10909z = new ConcurrentHashMap<>();
        this.f10891A = new ConcurrentHashMap<>();
        this.f10892B = new ConcurrentHashMap<>();
        this.f10894D = new InterfaceRunnableC5127b() { // from class: com.anythink.core.c.e.1
            @Override // java.lang.Runnable
            public final void run() {
                C5185d.m14395a().m14404a(new Runnable() { // from class: com.anythink.core.c.e.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC4516e.this.m7734i();
                    }
                });
            }
        };
        this.f10905v = this.f10802f.f12354I;
        List<C4652bx> list = c4601a.f12363j;
        if (list != null && list.size() > 0) {
            m7729c(c4601a.f12363j);
            for (C4652bx c4652bx : c4601a.f12363j) {
                if (c4652bx != null) {
                    this.f10908y.put(c4652bx.m9576G(), c4652bx);
                    this.f10891A.put(c4652bx.m9576G(), c4652bx);
                }
            }
        }
        List<C4652bx> list2 = c4601a.f12364k;
        if (list2 != null && list2.size() > 0) {
            for (C4652bx c4652bx2 : c4601a.f12364k) {
                this.f10909z.put(c4652bx2.m9576G(), c4652bx2);
                this.f10892B.put(c4652bx2.m9576G(), c4652bx2);
            }
        }
        C4509a c4509a = c4601a.f12371r;
        if (c4509a != null) {
            this.f10896m.add(c4509a);
        }
        this.f10899p = c4601a.f12357d;
        this.f10900q = c4601a.f12358e;
        this.f10901r = mo7630b();
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final void mo7657a(boolean z) {
        this.f10803g = z;
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final void mo7584a(InterfaceC4506b interfaceC4506b) {
        List<C4652bx> list;
        List<C4652bx> list2;
        this.f10903t = SystemClock.elapsedRealtime();
        this.f10904u = System.currentTimeMillis();
        this.f10902s = interfaceC4506b;
        if (ATSDK.isNetworkLogDebug()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("PlacementId", this.f10802f.f12358e);
                if (this.f10802f.f12372s.m10219ak()) {
                    jSONObject.put("isAdxNetworkMode", true);
                }
                jSONObject.put("S2S Start HeadBidding List", AbstractC4512d.m7645a(this.f10802f.f12363j));
                jSONObject.put("S2S Start HeadBidding List(Directly)", AbstractC4512d.m7650b(this.f10896m));
            } catch (Exception unused) {
            }
            C5170aa.m14283a(C5170aa.f17553a, jSONObject.toString(), false);
        }
        if (this.f10802f.f12363j.isEmpty() && ((list2 = this.f10802f.f12364k) == null || list2.isEmpty())) {
            m7708a(new b(this.f10903t, this.f10904u));
            return;
        }
        if (this.f10802f.f12363j.size() == 0 && (list = this.f10802f.f12364k) != null && list.size() > 0) {
            m7708a(new b(this.f10903t, this.f10904u));
            return;
        }
        long jM9920n = this.f10802f.f12367n.m9920n();
        if (jM9920n <= 0) {
            jM9920n = 500;
        }
        C5129d.m13894a().mo13889a(this.f10894D, jM9920n, false);
        m7731f();
    }

    /* JADX INFO: renamed from: f */
    private void m7731f() {
        this.f10893C = new LinkedList(this.f10802f.f12363j);
        C4539c c4539c = this.f10905v;
        int iM7965g = c4539c != null ? c4539c.m7965g() : 0;
        if (iM7965g == 1) {
            m7732g();
            return;
        }
        if (iM7965g == 2) {
            Iterator<Map.Entry<String, C4652bx>> it = this.f10908y.entrySet().iterator();
            while (it.hasNext()) {
                m7723b(it.next().getValue());
            }
        } else {
            final long jM7963e = c4539c != null ? c4539c.m7963e() : 0L;
            Runnable runnable = new Runnable() { // from class: com.anythink.core.c.e.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (AbstractC4516e.this.f10893C.isEmpty()) {
                        return;
                    }
                    AbstractC4516e.this.m7723b(AbstractC4516e.this.f10893C.poll());
                    if (AbstractC4516e.this.f10893C.isEmpty()) {
                        return;
                    }
                    C5185d.m14395a().m14406a(this, jM7963e);
                }
            };
            if (this.f10893C.isEmpty()) {
                return;
            }
            C5185d.m14395a().m14404a(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m7732g() {
        if (this.f10905v == null || this.f10893C.isEmpty() || this.f10905v.m7965g() != 1) {
            return;
        }
        m7723b(this.f10893C.poll());
    }

    /* JADX INFO: renamed from: c */
    private void m7729c(List<C4652bx> list) {
        if (this.f10905v == null) {
            return;
        }
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        int[] iArrM7962d = this.f10905v.m7962d();
        if (iArrM7962d != null && iArrM7962d.length > 0) {
            for (int i = 0; i < iArrM7962d.length; i++) {
                concurrentHashMap.put(Integer.valueOf(iArrM7962d[i]), Integer.valueOf(i));
            }
        }
        Collections.sort(list, new Comparator<C4652bx>() { // from class: com.anythink.core.c.e.3
            @Override // java.util.Comparator
            public final /* synthetic */ int compare(C4652bx c4652bx, C4652bx c4652bx2) {
                int iM9795n = c4652bx.m9795n();
                int iM9795n2 = c4652bx2.m9795n();
                boolean zContainsKey = concurrentHashMap.containsKey(Integer.valueOf(iM9795n));
                boolean zContainsKey2 = concurrentHashMap.containsKey(Integer.valueOf(iM9795n2));
                if (zContainsKey && zContainsKey2) {
                    return ((Integer) concurrentHashMap.get(Integer.valueOf(iM9795n))).intValue() - ((Integer) concurrentHashMap.get(Integer.valueOf(iM9795n2))).intValue();
                }
                if (zContainsKey) {
                    return -1;
                }
                if (zContainsKey2) {
                    return 1;
                }
                return Integer.compare(iM9795n, iM9795n2);
            }

            /* JADX INFO: renamed from: a */
            private int m7743a(C4652bx c4652bx, C4652bx c4652bx2) {
                int iM9795n = c4652bx.m9795n();
                int iM9795n2 = c4652bx2.m9795n();
                boolean zContainsKey = concurrentHashMap.containsKey(Integer.valueOf(iM9795n));
                boolean zContainsKey2 = concurrentHashMap.containsKey(Integer.valueOf(iM9795n2));
                if (zContainsKey && zContainsKey2) {
                    return ((Integer) concurrentHashMap.get(Integer.valueOf(iM9795n))).intValue() - ((Integer) concurrentHashMap.get(Integer.valueOf(iM9795n2))).intValue();
                }
                if (zContainsKey) {
                    return -1;
                }
                if (zContainsKey2) {
                    return 1;
                }
                return Integer.compare(iM9795n, iM9795n2);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m7723b(C4652bx c4652bx) {
        if (c4652bx == null) {
            return;
        }
        if (c4652bx.m9795n() == 66) {
            C4529i.m7874a(this.f10802f.f12355b).m7879a(c4652bx.m9576G(), System.currentTimeMillis());
        }
        new a(c4652bx).m7747a();
    }

    /* JADX INFO: renamed from: com.anythink.core.c.e$a */
    public class a implements C4519h.a, InterfaceRunnableC5127b {

        /* JADX INFO: renamed from: a */
        C4652bx f10921a;

        /* JADX INFO: renamed from: b */
        boolean f10922b;

        /* JADX INFO: renamed from: c */
        C4509a f10923c;

        /* JADX INFO: renamed from: d */
        AtomicBoolean f10924d = new AtomicBoolean(false);

        /* JADX INFO: renamed from: e */
        AtomicBoolean f10925e = new AtomicBoolean(false);

        /* JADX INFO: renamed from: f */
        AtomicBoolean f10926f = new AtomicBoolean(false);

        /* JADX INFO: renamed from: g */
        AtomicBoolean f10927g = new AtomicBoolean(false);

        /* JADX INFO: renamed from: h */
        C4519h f10928h;

        public a(C4652bx c4652bx) {
            this.f10921a = c4652bx;
            this.f10922b = c4652bx.m9711bJ();
        }

        /* JADX INFO: renamed from: a */
        public final void m7747a() {
            AbstractC4516e abstractC4516e = AbstractC4516e.this;
            C4601a c4601a = abstractC4516e.f10802f;
            this.f10928h = new C4519h(c4601a.f12358e, c4601a, abstractC4516e.f10903t);
            if (this.f10922b) {
                C4509a c4509aM7766b = C4517f.m7755a().m7766b(AbstractC4516e.this.f10900q, this.f10921a);
                this.f10923c = c4509aM7766b;
                if (c4509aM7766b != null) {
                    C5129d.m13894a().mo13889a(this, this.f10921a.m9712bK(), false);
                }
            }
            this.f10928h.m7775a(this.f10921a, this);
        }

        @Override // com.anythink.core.p109c.C4519h.a
        /* JADX INFO: renamed from: a */
        public final void mo7749a(C4652bx c4652bx, ATBaseAdAdapter aTBaseAdAdapter) {
            InterfaceC4506b interfaceC4506b = AbstractC4516e.this.f10902s;
            if (interfaceC4506b != null) {
                interfaceC4506b.mo7619a(c4652bx, aTBaseAdAdapter);
            }
        }

        @Override // com.anythink.core.p109c.C4519h.a
        /* JADX INFO: renamed from: a */
        public final void mo7748a(C4509a c4509a) {
            if (AbstractC4516e.this.f10804h.get() || this.f10924d.getAndSet(true)) {
                return;
            }
            if (this.f10922b) {
                if (this.f10928h != null && this.f10927g.get()) {
                    C4519h c4519h = this.f10928h;
                    c4519h.f10946g = true;
                    c4519h.f10947h = true;
                }
                boolean z = !c4509a.m7635c();
                if (!this.f10926f.get() && !this.f10927g.get() && z) {
                    C5129d.m13894a().mo13887a(this);
                }
            }
            AbstractC4516e.this.f10891A.remove(this.f10921a.m9576G());
            AbstractC4516e.m7710a(AbstractC4516e.this, c4509a);
            AbstractC4516e.m7721b(AbstractC4516e.this, c4509a);
            if (this.f10925e.compareAndSet(false, true)) {
                AbstractC4516e.this.m7732g();
            }
        }

        @Override // com.anythink.core.p109c.C4519h.a
        /* JADX INFO: renamed from: b */
        public final void mo7750b(C4509a c4509a) {
            String strM7636d;
            if (AbstractC4516e.this.f10804h.get()) {
                if (AbstractC4516e.this.f10805i.get() || !this.f10922b || this.f10923c == null || !this.f10927g.get()) {
                    return;
                }
                AbstractC4516e.this.m7728c(c4509a.m7634b());
                return;
            }
            if (this.f10922b) {
                if (this.f10923c != null) {
                    if (!this.f10926f.get()) {
                        C5129d.m13894a().mo13887a(this);
                        m7744b();
                    }
                    AbstractC4516e.this.m7728c(c4509a.m7634b());
                    return;
                }
                if (!this.f10924d.get()) {
                    AbstractC4516e.this.m7728c(c4509a.m7634b());
                }
            }
            strM7636d = c4509a.m7636d();
            this.f10921a.m9801o(SystemClock.elapsedRealtime() - AbstractC4516e.this.f10903t);
            if (strM7636d == null) {
                strM7636d = "";
            }
            AbstractC4516e.this.f10891A.remove(this.f10921a.m9576G());
            AbstractC4516e.this.f10908y.remove(this.f10921a.m9576G());
            AbstractC4516e.m7727c(AbstractC4516e.this, c4509a);
            switch (strM7636d) {
                case "This network don't support header bidding in current TopOn's version.":
                case "Network init error.":
                case "The parameter is abnormal.":
                case "There is no Network Adapter.":
                    AbstractC4516e.this.m7725b(this.f10921a, strM7636d, 0L, -9);
                    break;
                case "Request Token or Custom bid info Timeout.":
                case "Network BidToken or Custom bid info is Empty.":
                    AbstractC4516e.this.m7725b(this.f10921a, strM7636d, 0L, -2);
                    break;
                default:
                    AbstractC4516e.this.m7725b(this.f10921a, "Unknown error: ".concat(strM7636d), 0L, -9);
                    break;
            }
            AbstractC4516e.m7721b(AbstractC4516e.this, (C4509a) null);
            if (this.f10925e.compareAndSet(false, true)) {
                AbstractC4516e.this.m7732g();
            }
        }

        /* JADX INFO: renamed from: c */
        private void m7745c(C4509a c4509a) {
            if (this.f10922b) {
                if (this.f10928h != null && this.f10927g.get()) {
                    C4519h c4519h = this.f10928h;
                    c4519h.f10946g = true;
                    c4519h.f10947h = true;
                }
                boolean z = !c4509a.m7635c();
                if (this.f10926f.get() || this.f10927g.get() || !z) {
                    return;
                }
                C5129d.m13894a().mo13887a(this);
            }
        }

        /* JADX INFO: renamed from: d */
        private boolean m7746d(C4509a c4509a) {
            if (!this.f10922b) {
                return false;
            }
            if (this.f10923c != null) {
                if (!this.f10926f.get()) {
                    C5129d.m13894a().mo13887a(this);
                    m7744b();
                }
                AbstractC4516e.this.m7728c(c4509a.m7634b());
                return true;
            }
            if (this.f10924d.get()) {
                return false;
            }
            AbstractC4516e.this.m7728c(c4509a.m7634b());
            return false;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f10926f.set(true);
            m7744b();
        }

        /* JADX INFO: renamed from: b */
        private void m7744b() {
            if (this.f10924d.get()) {
                return;
            }
            this.f10927g.set(true);
            mo7748a(this.f10923c);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m7718b(long j) {
        C5129d.m13894a().mo13889a(this.f10894D, j, false);
    }

    /* JADX INFO: renamed from: h */
    private void m7733h() {
        C5129d.m13894a().mo13887a(this.f10894D);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m7707a(C4509a c4509a) {
        boolean z;
        JSONObject jSONObjectM7631a = c4509a != null ? c4509a.m7631a() : null;
        C4652bx c4652bxM7634b = c4509a != null ? c4509a.m7634b() : null;
        if (this.f10891A.size() == 0) {
            m7733h();
            z = !this.f10907x.get();
        }
        synchronized (this) {
            if (jSONObjectM7631a != null && c4652bxM7634b != null) {
                try {
                    this.f10896m.add(c4509a);
                    this.f10892B.put(c4652bxM7634b.m9576G(), c4652bxM7634b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (this.f10896m.size() > 0 && (z || (this.f10906w.get() && !this.f10907x.get()))) {
                m7708a(new b(this.f10903t, this.f10904u));
            } else {
                if (this.f10897n.size() <= 0 || !m7740o()) {
                    return;
                }
                m7715a(null, new b(0L, 0L), "", null, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public synchronized void m7734i() {
        if (this.f10804h.get()) {
            return;
        }
        this.f10906w.set(true);
        if (this.f10896m.size() > 0) {
            m7708a(new b(SystemClock.elapsedRealtime(), System.currentTimeMillis()));
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void mo7629a(List<JSONObject> list, Map<String, C4652bx> map, Map<String, JSONObject> map2) {
        try {
            for (C4509a c4509a : this.f10896m) {
                JSONObject jSONObjectM7631a = c4509a.m7631a();
                list.add(jSONObjectM7631a);
                map2.put(jSONObjectM7631a.optString("ad_source_id"), jSONObjectM7631a);
                C4652bx c4652bxM7634b = c4509a.m7634b();
                if (c4652bxM7634b != null && c4652bxM7634b.m9711bJ()) {
                    C4517f c4517fM7755a = C4517f.m7755a();
                    String str = this.f10802f.f12358e;
                    C4509a c4509a2 = c4517fM7755a.f10937d.get(str + c4652bxM7634b.m9576G());
                    if (c4509a2 != null && c4509a2 == c4509a) {
                        c4517fM7755a.f10937d.remove(str + c4652bxM7634b.m9576G());
                    }
                    if (!c4509a.m7635c() && C4517f.m7755a().m7766b(this.f10802f.f12358e, c4652bxM7634b) == null) {
                        m7728c(c4652bxM7634b);
                    }
                }
            }
            this.f10896m.clear();
            ConcurrentHashMap<String, C4652bx> concurrentHashMap = this.f10892B;
            if (concurrentHashMap != null) {
                Iterator<Map.Entry<String, C4652bx>> it = concurrentHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    C4652bx value = it.next().getValue();
                    if (value != null) {
                        value.m9742c(SystemClock.elapsedRealtime());
                    }
                }
            }
            map.putAll(this.f10892B);
            this.f10892B.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m7708a(final b bVar) {
        if (this.f10907x.get()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        final ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        final ConcurrentHashMap concurrentHashMap2 = new ConcurrentHashMap();
        mo7629a(arrayList, concurrentHashMap, concurrentHashMap2);
        this.f10907x.set(true);
        mo7628a(arrayList, new InterfaceC4915s() { // from class: com.anythink.core.c.e.4
            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadStart(int i) {
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadFinish(int i, Object obj) {
                synchronized (AbstractC4516e.this) {
                    try {
                        if (AbstractC4516e.this.f10804h.get()) {
                            return;
                        }
                        AbstractC4516e.this.f10907x.set(false);
                        if (bVar != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            b bVar2 = bVar;
                            bVar2.f10932c = jElapsedRealtime - bVar2.f10930a;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        if (obj instanceof JSONObject) {
                            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("data");
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                                arrayList2.add(C4605ad.m8848a(jSONArrayOptJSONArray.optJSONObject(i2)));
                            }
                        }
                        AbstractC4516e.this.m7715a(arrayList2, bVar, null, concurrentHashMap, concurrentHashMap2);
                        AbstractC4516e.this.m7741d();
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadError(int i, String str, AdError adError) {
                synchronized (AbstractC4516e.this) {
                    try {
                        if (AbstractC4516e.this.f10804h.get()) {
                            return;
                        }
                        AbstractC4516e.this.f10907x.set(false);
                        AbstractC4516e.this.m7741d();
                        if (bVar != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            b bVar2 = bVar;
                            bVar2.f10932c = jElapsedRealtime - bVar2.f10930a;
                        }
                        AbstractC4516e.this.m7715a(null, bVar, adError != null ? adError.getPlatformMSG() : "", concurrentHashMap, concurrentHashMap2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }

            @Override // com.anythink.core.common.p157m.InterfaceC4915s
            public final void onLoadCanceled(int i) {
                synchronized (AbstractC4516e.this) {
                    try {
                        if (AbstractC4516e.this.f10804h.get()) {
                            return;
                        }
                        AbstractC4516e.this.f10907x.set(false);
                        AbstractC4516e.this.m7741d();
                        if (bVar != null) {
                            long jElapsedRealtime = SystemClock.elapsedRealtime();
                            b bVar2 = bVar;
                            bVar2.f10932c = jElapsedRealtime - bVar2.f10930a;
                        }
                        AbstractC4516e.this.m7715a(null, bVar, "onLoadCanceled.", concurrentHashMap, concurrentHashMap2);
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m7741d() {
        if (m7742e()) {
            C5182a.m14379a().m14381a(new Runnable() { // from class: com.anythink.core.c.e.5
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (AbstractC4516e.this) {
                        try {
                            if (AbstractC4516e.this.m7742e()) {
                                AbstractC4516e.this.m7708a(new b(SystemClock.elapsedRealtime(), System.currentTimeMillis()));
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m7742e() {
        return !this.f10907x.get() && this.f10896m.size() > 0;
    }

    /* JADX INFO: renamed from: j */
    private boolean m7735j() {
        return this.f10906w.get() && !this.f10907x.get();
    }

    /* JADX INFO: renamed from: k */
    private synchronized void m7736k() {
        this.f10805i.set(true);
        if (!this.f10804h.get()) {
            this.f10804h.set(true);
            m7733h();
            this.f10891A.clear();
            m7706a(0L, -3, ATBidRequestInfo.BIDDING_REQUEST_TIMEOUT_TYPE, this.f10908y);
            m7706a(0L, -3, ATBidRequestInfo.BIDDING_REQUEST_TIMEOUT_TYPE, this.f10909z);
            m7739n();
            m7738m();
            m7737l();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m7737l() {
        InterfaceC4506b interfaceC4506b;
        if ((this.f10898o.size() > 0 || this.f10897n.size() > 0) && (interfaceC4506b = this.f10902s) != null) {
            interfaceC4506b.mo7620a(this.f10898o, this.f10897n);
        }
        this.f10898o.clear();
        this.f10897n.clear();
    }

    /* JADX INFO: renamed from: a */
    private void m7706a(long j, int i, String str, Map<String, C4652bx> map) {
        for (C4652bx c4652bx : map.values()) {
            if (m7658a(c4652bx, str, i)) {
                this.f10898o.add(c4652bx);
            } else {
                m7725b(c4652bx, str, j, i);
            }
        }
        map.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public synchronized void m7715a(List<C4605ad> list, b bVar, String str, Map<String, C4652bx> map, Map<String, JSONObject> map2) {
        long j;
        if (list != null) {
            try {
                if (list.size() > 0) {
                    Collections.sort(list);
                    for (int i = 0; i < list.size(); i++) {
                        C4605ad c4605ad = list.get(i);
                        this.f10908y.remove(c4605ad.f12461k);
                        C4652bx c4652bxRemove = map.remove(c4605ad.f12461k);
                        if (this.f10909z.containsKey(c4605ad.f12461k)) {
                            c4652bxRemove = this.f10909z.remove(c4605ad.f12461k);
                            this.f10909z.clear();
                        }
                        C4652bx c4652bx = c4652bxRemove;
                        if (c4652bx != null) {
                            if (c4605ad.isSuccessWithUseType()) {
                                int i2 = i + 1;
                                m7654a(c4652bx.m9795n(), c4605ad, i2 < list.size() ? list.get(i2).getSortPrice() : 0.0d, c4605ad.isSamePrice());
                                C4617ap c4617apM9717be = c4652bx.m9717be();
                                if (c4617apM9717be != null) {
                                    c4617apM9717be.m9061b(c4605ad.m8871l());
                                    c4617apM9717be.m9065d(c4605ad.m8872m());
                                    c4617apM9717be.m9057a(c4605ad.m8873n());
                                }
                                JSONObject jSONObject = map2.get(c4652bx.m9576G());
                                if (jSONObject != null) {
                                    String strOptString = jSONObject.optString(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN);
                                    if (TextUtils.isEmpty(strOptString)) {
                                        strOptString = jSONObject.optString(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID);
                                    }
                                    c4605ad.m8862c(strOptString);
                                }
                            }
                            if (bVar != null) {
                                j = bVar.f10932c;
                                c4652bx.m9822u(bVar.f10931b);
                            } else {
                                j = 0;
                            }
                            mo7585a(c4652bx, c4605ad, j);
                            if (c4652bx.m9795n() == 66) {
                                C4529i.m7874a(this.f10802f.f12355b).m7880a(c4652bx.m9576G(), c4605ad.f12473w);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (map != null) {
            for (String str2 : map.keySet()) {
                if (str2 != null) {
                    this.f10908y.remove(str2);
                }
                if (this.f10909z.containsKey(str2)) {
                    this.f10909z.clear();
                }
            }
        }
        if (map != null) {
            m7706a(bVar != null ? bVar.f10932c : 0L, -4, TextUtils.isEmpty(str) ? "No Response error." : "No Response error." + str, map);
        }
        if (this.f10898o.size() >= 2) {
            Collections.sort(this.f10898o);
        }
        m7739n();
        m7738m();
        m7737l();
    }

    /* JADX INFO: renamed from: a */
    private static void m7716a(Map<String, JSONObject> map, C4652bx c4652bx, C4605ad c4605ad) {
        JSONObject jSONObject = map.get(c4652bx.m9576G());
        if (jSONObject != null) {
            String strOptString = jSONObject.optString(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BID_TOKEN);
            if (TextUtils.isEmpty(strOptString)) {
                strOptString = jSONObject.optString(ATAdConst.NETWORK_REQUEST_PARAMS_KEY.BUYERUID);
            }
            c4605ad.m8862c(strOptString);
        }
    }

    /* JADX INFO: renamed from: m */
    private synchronized void m7738m() {
        if (m7740o()) {
            this.f10804h.set(true);
        }
    }

    /* JADX INFO: renamed from: n */
    private void m7739n() {
        if (ATSDK.isNetworkLogDebug()) {
            if (this.f10898o.size() > 0 || this.f10897n.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("PlacementId", this.f10802f.f12358e);
                    if (this.f10802f.f12372s.m10219ak()) {
                        jSONObject.put("isAdxNetworkMode", true);
                    }
                    jSONObject.put("S2S HeadBidding Success List", AbstractC4512d.m7645a(this.f10898o));
                    jSONObject.put("S2S HeadBidding Fail List", AbstractC4512d.m7645a(this.f10897n));
                } catch (Exception unused) {
                }
                C5170aa.m14283a(C5170aa.f17553a, jSONObject.toString(), false);
            }
        }
    }

    /* JADX INFO: renamed from: o */
    private boolean m7740o() {
        return this.f10908y.size() == 0 && this.f10909z.size() == 0 && this.f10891A.size() == 0;
    }

    /* JADX INFO: renamed from: a */
    private static List<C4605ad> m7705a(Object obj) {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof JSONObject) {
            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(C4605ad.m8848a(jSONArrayOptJSONArray.optJSONObject(i)));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    private void m7719b(C4509a c4509a) {
        C4652bx c4652bxM7634b = c4509a.m7634b();
        long jM7637e = c4509a.m7637e();
        c4652bxM7634b.m9801o(jM7637e - this.f10903t);
        c4652bxM7634b.m9619a(jM7637e);
        c4652bxM7634b.m9699b(c4509a.m7638f());
        int iM9795n = c4652bxM7634b.m9795n();
        C5160f.m14072a(c4652bxM7634b, this.f10802f, c4652bxM7634b.m9669ae(), true, C4517f.m7755a().m7767b(iM9795n), c4509a.m7635c());
        C4517f.m7755a().m7763a(iM9795n);
    }

    /* JADX INFO: renamed from: c */
    private void m7726c(C4509a c4509a) {
        C4652bx c4652bxM7634b = c4509a.m7634b();
        if (c4509a.m7639g()) {
            return;
        }
        int iM9795n = c4652bxM7634b.m9795n();
        C5160f.m14072a(c4652bxM7634b, this.f10802f, c4652bxM7634b.m9669ae(), false, C4517f.m7755a().m7767b(iM9795n), c4509a.m7635c());
        C4517f.m7755a().m7763a(iM9795n);
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public void mo7585a(C4652bx c4652bx, C4684z c4684z, long j) {
        String str;
        int i;
        if (c4684z instanceof C4605ad) {
            C4605ad c4605ad = (C4605ad) c4684z;
            boolean zIsSuccessWithUseType = c4605ad.isSuccessWithUseType();
            boolean zM7649a = AbstractC4512d.m7649a(zIsSuccessWithUseType, c4652bx, c4684z);
            int i2 = 0;
            AdError adErrorM14293a = zIsSuccessWithUseType ? C5172ac.m14293a(0, this.f10802f.f12372s, c4652bx, c4684z) : null;
            boolean z = adErrorM14293a != null;
            if (zIsSuccessWithUseType && !zM7649a && !z) {
                c4652bx.m9754e(j > 0 ? c4652bx.m9669ae() + j : 0L);
                this.f10898o.add(c4652bx);
                if (c4652bx.m9830y() == 3 || c4652bx.m9830y() == 7) {
                    c4605ad.f12456f = c4605ad.f12455e + System.currentTimeMillis();
                } else {
                    c4605ad.f12456f = c4652bx.m9564A() + System.currentTimeMillis();
                }
                m7656a(c4652bx, c4605ad);
                return;
            }
            if (zM7649a) {
                m7725b(c4652bx, ATBidRequestInfo.LESS_THAN_BID_FLOOR_TYPE, j, -11);
                c4652bx.m9697b(c4684z.getPrice());
                c4652bx.m9752e(c4684z.getSortPrice());
                c4652bx.m9625a(c4605ad);
                return;
            }
            if (z) {
                m7725b(c4652bx, adErrorM14293a.getPlatformMSG(), j, -13);
                c4652bx.m9697b(c4684z.getPrice());
                c4652bx.m9752e(c4684z.getSortPrice());
                c4652bx.m9625a(c4605ad);
                return;
            }
            if (c4605ad.useType == 2) {
                c4652bx.m9665ac();
                str = "filter by s2s bid max count";
                i = 0;
                i2 = 1;
            } else {
                str = "errorCode:[" + c4605ad.f12451a + "],errorMsg:[" + c4605ad.errorMsg + "]";
                i = -1;
            }
            if (m7659a(c4652bx, str, i, i2)) {
                this.f10898o.add(c4652bx);
            } else {
                m7725b(c4652bx, str, j, i);
            }
        }
    }

    @Override // com.anythink.core.p109c.AbstractC4512d
    /* JADX INFO: renamed from: a */
    public final void mo7583a() {
        m7736k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public synchronized void m7725b(C4652bx c4652bx, String str, long j, int i) {
        long jM9669ae = 0;
        if (j > 0) {
            try {
                jM9669ae = c4652bx.m9669ae() + j;
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC4512d.m7648a(c4652bx, str, jM9669ae, i);
        this.f10897n.add(c4652bx);
    }

    /* JADX INFO: renamed from: b */
    private static void m7724b(C4652bx c4652bx, C4605ad c4605ad) {
        C4617ap c4617apM9717be;
        if (c4652bx == null || c4605ad == null || (c4617apM9717be = c4652bx.m9717be()) == null) {
            return;
        }
        c4617apM9717be.m9061b(c4605ad.m8871l());
        c4617apM9717be.m9065d(c4605ad.m8872m());
        c4617apM9717be.m9057a(c4605ad.m8873n());
    }

    /* JADX INFO: renamed from: d */
    private void m7730d(C4509a c4509a) {
        C4652bx c4652bxM7634b = c4509a.m7634b();
        if (c4652bxM7634b == null || !c4652bxM7634b.m9711bJ()) {
            return;
        }
        C4517f c4517fM7755a = C4517f.m7755a();
        String str = this.f10802f.f12358e;
        C4509a c4509a2 = c4517fM7755a.f10937d.get(str + c4652bxM7634b.m9576G());
        if (c4509a2 != null && c4509a2 == c4509a) {
            c4517fM7755a.f10937d.remove(str + c4652bxM7634b.m9576G());
        }
        if (c4509a.m7635c() || C4517f.m7755a().m7766b(this.f10802f.f12358e, c4652bxM7634b) != null) {
            return;
        }
        m7728c(c4652bxM7634b);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m7728c(C4652bx c4652bx) {
        C4601a c4601a = this.f10802f;
        C4519h c4519h = new C4519h(c4601a.f12358e, c4601a, SystemClock.elapsedRealtime());
        c4519h.f10946g = true;
        c4519h.f10947h = true;
        c4519h.m7775a(c4652bx, (C4519h.a) null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m7710a(AbstractC4516e abstractC4516e, C4509a c4509a) {
        C4652bx c4652bxM7634b = c4509a.m7634b();
        long jM7637e = c4509a.m7637e();
        c4652bxM7634b.m9801o(jM7637e - abstractC4516e.f10903t);
        c4652bxM7634b.m9619a(jM7637e);
        c4652bxM7634b.m9699b(c4509a.m7638f());
        int iM9795n = c4652bxM7634b.m9795n();
        C5160f.m14072a(c4652bxM7634b, abstractC4516e.f10802f, c4652bxM7634b.m9669ae(), true, C4517f.m7755a().m7767b(iM9795n), c4509a.m7635c());
        C4517f.m7755a().m7763a(iM9795n);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ void m7721b(AbstractC4516e abstractC4516e, C4509a c4509a) {
        boolean z;
        JSONObject jSONObjectM7631a = c4509a != null ? c4509a.m7631a() : null;
        C4652bx c4652bxM7634b = c4509a != null ? c4509a.m7634b() : null;
        if (abstractC4516e.f10891A.size() == 0) {
            abstractC4516e.m7733h();
            z = !abstractC4516e.f10907x.get();
        }
        synchronized (abstractC4516e) {
            if (jSONObjectM7631a != null && c4652bxM7634b != null) {
                try {
                    abstractC4516e.f10896m.add(c4509a);
                    abstractC4516e.f10892B.put(c4652bxM7634b.m9576G(), c4652bxM7634b);
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (abstractC4516e.f10896m.size() > 0 && (z || (abstractC4516e.f10906w.get() && !abstractC4516e.f10907x.get()))) {
                abstractC4516e.m7708a(new b(abstractC4516e.f10903t, abstractC4516e.f10904u));
            } else {
                if (abstractC4516e.f10897n.size() <= 0 || !abstractC4516e.m7740o()) {
                    return;
                }
                abstractC4516e.m7715a(null, new b(0L, 0L), "", null, null);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m7727c(AbstractC4516e abstractC4516e, C4509a c4509a) {
        C4652bx c4652bxM7634b = c4509a.m7634b();
        if (c4509a.m7639g()) {
            return;
        }
        int iM9795n = c4652bxM7634b.m9795n();
        C5160f.m14072a(c4652bxM7634b, abstractC4516e.f10802f, c4652bxM7634b.m9669ae(), false, C4517f.m7755a().m7767b(iM9795n), c4509a.m7635c());
        C4517f.m7755a().m7763a(iM9795n);
    }

    /* JADX INFO: renamed from: b */
    private static /* synthetic */ List m7717b(Object obj) {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof JSONObject) {
            JSONArray jSONArrayOptJSONArray = ((JSONObject) obj).optJSONArray("data");
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(C4605ad.m8848a(jSONArrayOptJSONArray.optJSONObject(i)));
            }
        }
        return arrayList;
    }
}
