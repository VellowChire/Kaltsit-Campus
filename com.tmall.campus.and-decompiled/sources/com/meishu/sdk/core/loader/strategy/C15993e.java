package com.meishu.sdk.core.loader.strategy;

import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.domain.MeishuAdInfo;
import com.meishu.sdk.core.domain.SdkAdInfo;
import com.meishu.sdk.core.loader.AbstractC15975c;
import com.meishu.sdk.core.loader.AdPlatformError;
import com.meishu.sdk.core.loader.C15973a;
import com.meishu.sdk.core.loader.InterfaceC15986d;
import com.meishu.sdk.core.loader.cache.C15976a;
import com.meishu.sdk.core.loader.cache.CacheManager;
import com.meishu.sdk.core.loader.concurrent.C15982d;
import com.meishu.sdk.core.loader.concurrent.C15983e;
import com.meishu.sdk.core.loader.concurrent.InterfaceC15984f;
import com.meishu.sdk.core.loader.concurrent.InterfaceC15985g;
import com.meishu.sdk.core.loader.loadbean.C15988a;
import com.meishu.sdk.core.loader.serverbidding.S2sbResultBean;
import com.meishu.sdk.core.p1175ad.AbstractC15902a;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16085h0;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16124u0;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.platform.BasePlatformLoader;
import com.meishu.sdk.platform.p1176bd.banner.BDBannerAdLoader;
import com.p1274qq.p1275e.comm.p1276pi.IBidding;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;

/* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e */
/* JADX INFO: compiled from: PriceFirstStrategy.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15993e implements InterfaceC15989a {

    /* JADX INFO: renamed from: A */
    public List<Integer> f59947A;

    /* JADX INFO: renamed from: a */
    public AbstractC15975c f59948a;

    /* JADX INFO: renamed from: b */
    public MeishuAdInfo f59949b;

    /* JADX INFO: renamed from: g */
    public List<C15988a> f59954g;

    /* JADX INFO: renamed from: i */
    public Map<String, Object> f59956i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f59957j;

    /* JADX INFO: renamed from: k */
    public InterfaceC15985g f59958k;

    /* JADX INFO: renamed from: m */
    public long f59960m;

    /* JADX INFO: renamed from: q */
    public List<C15988a> f59964q;

    /* JADX INFO: renamed from: r */
    public boolean f59965r;

    /* JADX INFO: renamed from: s */
    public long f59966s;

    /* JADX INFO: renamed from: t */
    public List<InterfaceC15986d> f59967t;

    /* JADX INFO: renamed from: u */
    public volatile boolean f59968u;

    /* JADX INFO: renamed from: v */
    public volatile boolean f59969v;

    /* JADX INFO: renamed from: w */
    public boolean f59970w;

    /* JADX INFO: renamed from: x */
    public volatile boolean f59971x;

    /* JADX INFO: renamed from: y */
    public int f59972y;

    /* JADX INFO: renamed from: z */
    public List<Integer> f59973z;

    /* JADX INFO: renamed from: c */
    public List<C15976a> f59950c = new LinkedList();

    /* JADX INFO: renamed from: d */
    public List<InterfaceC15986d> f59951d = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: e */
    public List<SdkAdInfo> f59952e = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: f */
    public List<C15988a> f59953f = new ArrayList();

    /* JADX INFO: renamed from: h */
    public LinkedList<C15988a> f59955h = new LinkedList<>();

    /* JADX INFO: renamed from: l */
    public Handler f59959l = new Handler();

    /* JADX INFO: renamed from: n */
    public List<C15988a> f59961n = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: o */
    public List<C15988a> f59962o = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: p */
    public List<C15988a> f59963p = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$a */
    /* JADX INFO: compiled from: PriceFirstStrategy.java */
    public class a implements Comparator<C15988a> {
        public a(C15993e c15993e) {
        }

        @Override // java.util.Comparator
        public int compare(C15988a c15988a, C15988a c15988a2) {
            return c15988a2.m71730a() - c15988a.m71730a();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$b */
    /* JADX INFO: compiled from: PriceFirstStrategy.java */
    public class b extends RunnableC16036l {
        public b() {
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            InterfaceC15985g interfaceC15985g = C15993e.this.f59958k;
            if (interfaceC15985g != null) {
                C15983e c15983e = (C15983e) interfaceC15985g;
                if (c15983e.f59925g) {
                    return;
                }
                c15983e.f59925g = true;
                c15983e.m71722a(false);
            }
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$c */
    /* JADX INFO: compiled from: PriceFirstStrategy.java */
    public class c implements Comparator<Integer> {
        public c(C15993e c15993e) {
        }

        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return num2.intValue() - num.intValue();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$d */
    /* JADX INFO: compiled from: PriceFirstStrategy.java */
    public class d implements Comparator<Integer> {
        public d(C15993e c15993e) {
        }

        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return num2.intValue() - num.intValue();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$e */
    /* JADX INFO: compiled from: PriceFirstStrategy.java */
    public class e implements Comparator<C15988a> {
        public e(C15993e c15993e) {
        }

        @Override // java.util.Comparator
        public int compare(C15988a c15988a, C15988a c15988a2) {
            return c15988a2.m71730a() - c15988a.m71730a();
        }
    }

    public C15993e(AbstractC15975c abstractC15975c, MeishuAdInfo meishuAdInfo) {
        Collections.synchronizedList(new ArrayList());
        this.f59964q = Collections.synchronizedList(new ArrayList());
        this.f59966s = 10000L;
        this.f59967t = Collections.synchronizedList(new ArrayList());
        this.f59972y = 1;
        this.f59973z = new ArrayList();
        this.f59947A = new ArrayList();
        this.f59948a = abstractC15975c;
        this.f59949b = meishuAdInfo;
    }

    /* JADX INFO: renamed from: a */
    public static void m71735a(C15993e c15993e, C15988a c15988a) {
        long j;
        long all_timeout;
        c15993e.getClass();
        long jMin = 0;
        long once_timeout = 10000;
        try {
            all_timeout = c15993e.f59949b.getAll_timeout() > 0 ? c15993e.f59949b.getAll_timeout() : 10000L;
            try {
                if (c15993e.f59949b.getOnce_timeout() > 0) {
                    once_timeout = c15993e.f59949b.getOnce_timeout();
                }
            } catch (Exception e2) {
                long j2 = all_timeout;
                e = e2;
                j = j2;
                e.printStackTrace();
                all_timeout = j;
            }
        } catch (Exception e3) {
            e = e3;
            j = 10000;
        }
        try {
            long jUptimeMillis = all_timeout - (SystemClock.uptimeMillis() - c15993e.f59960m);
            if (jUptimeMillis > 0) {
                jMin = Math.min(jUptimeMillis, once_timeout);
            }
            c15993e.f59959l.postDelayed(new C15991c(c15993e, c15988a), jMin);
        } catch (Exception e4) {
            e4.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71736b(C15993e c15993e, C15988a c15988a) {
        c15993e.getClass();
        try {
            SdkAdInfo sdkAdInfo = c15988a.f59936a;
            C15976a c15976a = new C15976a();
            c15976a.f59907d = c15988a.f59937b;
            c15976a.f59911h = c15993e.f59949b;
            sdkAdInfo.setCache(true);
            c15976a.f59905b = sdkAdInfo;
            c15976a.f59904a = c15993e.f59949b.getCacheKey();
            c15976a.f59906c = c15988a.m71730a();
            c15993e.f59950c.add(c15976a);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003a A[Catch: all -> 0x0038, TRY_LEAVE, TryCatch #0 {all -> 0x0038, blocks: (B:3:0x0001, B:5:0x000a, B:7:0x0012, B:10:0x0026, B:12:0x002d, B:17:0x003a), top: B:25:0x0001 }] */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m71737c(C15993e c15993e, C15988a c15988a) {
        synchronized (c15993e) {
            try {
                if (c15993e.f59949b.getCache() <= 0 && c15993e.f59961n.size() > 0) {
                    c15993e.m71743a(c15993e.f59961n);
                    C15988a c15988a2 = c15993e.f59961n.get(0);
                    if (c15988a2.f59940e <= c15988a.f59940e && (c15988a.m71730a() == -1 || c15988a2.m71730a() < c15988a.m71730a())) {
                    }
                } else if (!"".equals(c15988a.f59936a.getS2sb())) {
                    return false;
                }
                return true;
            } finally {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final List<C15988a> m71752d() {
        List<WeakReference<C15976a>> cacheListByKey;
        ArrayList arrayList = new ArrayList();
        try {
            String cacheKey = this.f59949b.getCacheKey();
            if (this.f59949b.getCache() > 0 && (cacheListByKey = CacheManager.INSTANCE.getCacheListByKey(cacheKey)) != null && cacheListByKey.size() > 0) {
                Iterator<WeakReference<C15976a>> it = cacheListByKey.iterator();
                while (it.hasNext()) {
                    C15976a c15976a = it.next().get();
                    if (c15976a != null && c15976a.m71712a()) {
                        C15988a c15988a = new C15988a();
                        c15988a.f59936a = c15976a.f59905b;
                        c15988a.f59937b = c15976a.f59907d;
                        c15988a.f59941f = c15976a.f59906c;
                        synchronized (c15988a) {
                            c15988a.f59938c = 2;
                        }
                        c15988a.f59942g = c15976a.f59908e;
                        c15988a.f59943h = true;
                        arrayList.add(c15988a);
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m71753e() {
        SdkHandler.runOnMainThread(new b());
    }

    /* JADX INFO: renamed from: f */
    public final void m71754f() {
        if (this.f59964q.size() == 0 && this.f59961n.size() == 0) {
            LogUtil.m71801d("PriceFirstStrategy", "handleFinish loadFinish=true");
            this.f59957j = true;
            this.f59963p.clear();
            m71753e();
            return;
        }
        m71757i();
        if (!this.f59957j) {
            this.f59964q.addAll(this.f59961n);
            m71743a(this.f59964q);
        }
        m71755g();
        m71750c();
    }

    /* JADX INFO: renamed from: g */
    public final synchronized void m71755g() {
        try {
            if (!this.f59968u) {
                if (this.f59964q.size() > 0) {
                    C15988a c15988a = this.f59964q.get(0);
                    if (this.f59949b.getCache() <= 0 || (this.f59949b.getCache() > 0 && !this.f59965r)) {
                        if (this.f59958k != null) {
                            if (!c15988a.f59942g || this.f59957j) {
                                if (this.f59949b.getCache() <= 0) {
                                    LogUtil.m71802e("PriceFirstStrategy", "handleReturnAd, loadFinished=true");
                                    this.f59957j = true;
                                    this.f59963p.clear();
                                }
                                this.f59968u = true;
                                m71741a(c15988a.f59936a);
                                this.f59955h.clear();
                                InterfaceC15985g interfaceC15985g = this.f59958k;
                                Object obj = c15988a.f59937b;
                                SdkAdInfo sdkAdInfo = c15988a.f59936a;
                                C15983e c15983e = (C15983e) interfaceC15985g;
                                MeishuAdInfo meishuAdInfo = c15983e.f59920b;
                                String accept_id = sdkAdInfo.getAccept_id();
                                if (meishuAdInfo != null) {
                                    try {
                                        meishuAdInfo.setEventUrl(C16088i0.m71912a(meishuAdInfo.getSourceEventUrl(), accept_id));
                                    } catch (Exception e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                if (!c15983e.f59925g) {
                                    c15983e.f59925g = true;
                                    C15973a.m71710a(c15983e.f59923e.getContext(), C16088i0.m71902a(C16088i0.m71905a(sdkAdInfo.getFinalRsp().replace("__TIMEOUT__", String.valueOf(0)), System.currentTimeMillis() - c15983e.f59923e.startLoadTime)));
                                    if (c15983e.f59923e.getLoaderListener() != null) {
                                        StringBuilder sbM71655a = C15897a.m71655a("onFinalAdLoaded: ");
                                        sbM71655a.append(sdkAdInfo.getSdk());
                                        sbM71655a.append(",group：");
                                        sbM71655a.append(sdkAdInfo.getGroup());
                                        LogUtil.m71801d("ConCurrentManager", sbM71655a.toString());
                                        c15983e.f59923e.getLoaderListener().onAdLoaded(obj);
                                    }
                                }
                                m71739a();
                            } else if (this.f59958k != null) {
                                m71741a(c15988a.f59936a);
                                this.f59968u = true;
                                m71753e();
                            }
                        }
                    }
                } else if (this.f59958k != null) {
                    this.f59968u = true;
                    LogUtil.m71802e("PriceFirstStrategy", "无广告返回，onAllError");
                    m71753e();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: h */
    public final synchronized void m71756h() {
        if (!this.f59957j) {
            try {
                if (this.f59971x) {
                    m71754f();
                    return;
                }
                LinkedList<C15988a> linkedList = this.f59955h;
                if (linkedList != null && linkedList.size() > 0) {
                    C15988a c15988aRemoveFirst = this.f59955h.removeFirst();
                    this.f59963p.add(c15988aRemoveFirst);
                    ExecutorService executorService = C16085h0.f60202a;
                    C16085h0.b.f60206a.m71901a(new f(c15988aRemoveFirst));
                } else if (this.f59963p.size() == 0) {
                    m71754f();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m71757i() {
        try {
            Iterator it = new ArrayList(this.f59961n).iterator();
            while (it.hasNext()) {
                C15988a c15988a = (C15988a) it.next();
                if (!this.f59957j && m71751c(c15988a)) {
                    m71749b(c15988a);
                    it.remove();
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$f */
    /* JADX INFO: compiled from: PriceFirstStrategy.java */
    public class f extends RunnableC16036l {

        /* JADX INFO: renamed from: a */
        public C15988a f59975a;

        public f(C15988a c15988a) {
            this.f59975a = c15988a;
        }

        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                C15988a c15988a = this.f59975a;
                if (c15988a == null) {
                    return;
                }
                C15993e.m71735a(C15993e.this, c15988a);
                SdkAdInfo sdkAdInfo = this.f59975a.f59936a;
                if (sdkAdInfo == null) {
                    return;
                }
                AdSdk.initSdkIfNot(C15993e.this.f59948a.getContext(), sdkAdInfo);
                C15993e c15993e = C15993e.this;
                InterfaceC15986d interfaceC15986dCreateDelegate = c15993e.f59948a.createDelegate(sdkAdInfo, c15993e.f59949b);
                if (interfaceC15986dCreateDelegate == null) {
                    C15993e.m71733a(C15993e.this, interfaceC15986dCreateDelegate, this.f59975a, (AdPlatformError) null);
                    return;
                }
                if (C15993e.m71737c(C15993e.this, this.f59975a)) {
                    C15993e.m71733a(C15993e.this, interfaceC15986dCreateDelegate, this.f59975a, (AdPlatformError) null);
                    return;
                }
                interfaceC15986dCreateDelegate.setLocalParams(C15993e.this.f59956i);
                C15993e.this.getClass();
                interfaceC15986dCreateDelegate.setGroupIndex(0);
                interfaceC15986dCreateDelegate.setConCurrentLoadListener(new a(interfaceC15986dCreateDelegate));
                if (interfaceC15986dCreateDelegate instanceof BDBannerAdLoader) {
                    return;
                }
                sdkAdInfo.setLoadTime(SystemClock.uptimeMillis());
                sdkAdInfo.setAlreadyLoaded(true);
                C15988a c15988a2 = this.f59975a;
                synchronized (c15988a2) {
                    c15988a2.f59938c = 4;
                }
                interfaceC15986dCreateDelegate.loadAd();
                C15993e.this.f59967t.add(interfaceC15986dCreateDelegate);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        /* JADX INFO: renamed from: com.meishu.sdk.core.loader.strategy.e$f$a */
        /* JADX INFO: compiled from: PriceFirstStrategy.java */
        public class a implements InterfaceC15984f {

            /* JADX INFO: renamed from: a */
            public final /* synthetic */ InterfaceC15986d f59977a;

            public a(InterfaceC15986d interfaceC15986d) {
                this.f59977a = interfaceC15986d;
            }

            @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
            /* JADX INFO: renamed from: a */
            public void mo71725a(AdPlatformError adPlatformError, int i) {
                StringBuilder sbM71655a = C15897a.m71655a("onAdError: ");
                sbM71655a.append(adPlatformError.getPlatform());
                sbM71655a.append("  ");
                sbM71655a.append(adPlatformError.getMessage());
                LogUtil.m71802e("PriceFirstStrategy", sbM71655a.toString());
                try {
                    f fVar = f.this;
                    C15993e.m71733a(C15993e.this, this.f59977a, fVar.f59975a, adPlatformError);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
            /* JADX INFO: renamed from: b */
            public void mo71728b(Object obj, int i) {
                try {
                    f fVar = f.this;
                    C15993e.m71734a(C15993e.this, this.f59977a, fVar.f59975a, obj);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
            public void onAdExposure() {
                InterfaceC15985g interfaceC15985g = C15993e.this.f59958k;
            }

            @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
            /* JADX INFO: renamed from: a */
            public void mo71726a(Object obj, int i) {
                try {
                    f fVar = f.this;
                    C15993e c15993e = C15993e.this;
                    C15988a c15988a = fVar.f59975a;
                    synchronized (c15993e) {
                        c15993e.f59962o.add(c15988a);
                        c15993e.m71739a();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }

            @Override // com.meishu.sdk.core.loader.concurrent.InterfaceC15984f
            /* JADX INFO: renamed from: a */
            public void mo71727a(String str, int i, int i2) {
                LogUtil.m71802e("PriceFirstStrategy", "onRenderFail :" + str);
                try {
                    f fVar = f.this;
                    C15993e.m71732a(C15993e.this, this.f59977a, fVar.f59975a, i, str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m71750c() {
        if (this.f59970w) {
            return;
        }
        this.f59970w = true;
        this.f59957j = true;
        synchronized (this) {
            try {
                try {
                    ArrayList arrayList = (ArrayList) m71752d();
                    if (arrayList.size() > 0) {
                        for (int i = 0; i < arrayList.size(); i++) {
                            C15988a c15988a = (C15988a) arrayList.get(i);
                            SdkAdInfo sdkAdInfo = c15988a.f59936a;
                            int ecpm = sdkAdInfo.getEcpm();
                            if ("bidding".equals(sdkAdInfo.getOtype()) && ecpm > 0 && "GDT".equals(sdkAdInfo.getSdk())) {
                                this.f59953f.add(c15988a);
                            }
                            if ("GDT".equals(sdkAdInfo.getSdk()) && !TextUtils.isEmpty(sdkAdInfo.getS2sb())) {
                                this.f59953f.add(c15988a);
                            }
                        }
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ExecutorService executorService = C16085h0.f60202a;
        C16085h0.b.f60206a.m71901a(new C15994f(this));
        try {
            List<InterfaceC15986d> list = this.f59951d;
            if (list != null && list.size() > 0) {
                for (int i2 = 0; i2 < this.f59951d.size(); i2++) {
                    InterfaceC15986d interfaceC15986d = this.f59951d.get(i2);
                    SdkAdInfo sdkAdInfo2 = interfaceC15986d.getSdkAdInfo();
                    m71740a(sdkAdInfo2.getEcpm(), sdkAdInfo2.getPrice(), sdkAdInfo2.getOtype());
                    if (this.f59973z.size() > 0) {
                        try {
                            ((BasePlatformLoader) interfaceC15986d).sendGdtWinResult(false, this.f59973z.get(0).intValue());
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                        }
                    }
                }
            }
            List<SdkAdInfo> list2 = this.f59952e;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            for (int i3 = 0; i3 < this.f59952e.size(); i3++) {
                SdkAdInfo sdkAdInfo3 = this.f59952e.get(i3);
                m71740a(sdkAdInfo3.getEcpm(), sdkAdInfo3.getPrice(), sdkAdInfo3.getOtype());
                if (this.f59973z.size() > 0) {
                    m71742a(sdkAdInfo3, this.f59973z.get(0).intValue());
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m71746b() {
        C15988a c15988a = new C15988a();
        c15988a.f59940e = (1000 - this.f59949b.getPriority()) * 1000000;
        c15988a.f59941f = this.f59949b.getCacheScore();
        synchronized (c15988a) {
            c15988a.f59938c = 2;
        }
        c15988a.f59942g = true;
        this.f59954g.add(c15988a);
    }

    /* JADX INFO: renamed from: b */
    public final void m71749b(C15988a c15988a) {
        try {
            if (this.f59949b.getCache() > 0 && this.f59965r) {
                if (this.f59964q.size() >= (this.f59949b.getCache() <= 0 ? 1 : this.f59949b.getCache()) && !this.f59957j) {
                    this.f59957j = true;
                    this.f59963p.clear();
                    m71750c();
                    return;
                } else {
                    this.f59954g.remove(c15988a);
                    this.f59961n.remove(c15988a);
                    if (!this.f59964q.contains(c15988a)) {
                        this.f59964q.add(c15988a);
                    }
                    Collections.sort(this.f59964q, new a(this));
                    return;
                }
            }
            if (!this.f59964q.contains(c15988a)) {
                this.f59964q.add(c15988a);
            }
            this.f59954g.remove(c15988a);
            this.f59961n.remove(c15988a);
            m71755g();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71732a(C15993e c15993e, InterfaceC15986d interfaceC15986d, C15988a c15988a, int i, String str) {
        InterfaceC15985g interfaceC15985g;
        SdkAdInfo sdkAdInfo;
        synchronized (c15993e) {
            synchronized (c15993e) {
                try {
                    c15993e.f59954g.remove(c15988a);
                    if (c15988a != null && (sdkAdInfo = c15988a.f59936a) != null) {
                        C16110p1.m71954b(sdkAdInfo.getEventUrl(), i, str);
                        String strReplace = c15988a.f59936a.getErr().replace("__MS_ERRNO__", "1026").replace("__ERROR_CODE__", String.valueOf(i)).replace("__TIMEOUT__", String.valueOf(c15988a.f59939d));
                        if (!TextUtils.isEmpty(strReplace)) {
                            C16063a0.m71815a(c15993e.f59948a.getContext().getApplicationContext(), C16088i0.m71902a(strReplace), new C16087i());
                        }
                    }
                    if (c15993e.f59957j && c15993e.f59964q.size() > 0 && c15988a.equals(c15993e.f59964q.get(0)) && ((c15993e.f59949b.getCache() <= 0 || (c15993e.f59949b.getCache() > 0 && !c15993e.f59965r)) && (interfaceC15985g = c15993e.f59958k) != null)) {
                        C15983e c15983e = (C15983e) interfaceC15985g;
                        if (c15983e.f59923e.getLoaderListener() != null && !c15983e.f59928j) {
                            LogUtil.m71801d("ConCurrentManager", "onRenderFail");
                            c15983e.f59923e.getLoaderListener().onAdRenderFail(str, -1);
                        }
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71731a(C15993e c15993e) {
        c15993e.getClass();
        try {
            if (c15993e.f59953f.size() > 0) {
                List<C15988a> listM71752d = c15993e.m71752d();
                for (C15988a c15988a : c15993e.f59953f) {
                    SdkAdInfo sdkAdInfo = c15988a.f59936a;
                    try {
                        ArrayList arrayList = (ArrayList) listM71752d;
                        if (arrayList.size() > 0) {
                            for (int i = 0; i < arrayList.size(); i++) {
                                if (((C15988a) arrayList.get(i)).f59936a.getReq_uid() == c15988a.f59936a.getReq_uid()) {
                                    break;
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                    Object obj = c15988a.f59937b;
                    if (obj instanceof AbstractC15902a) {
                        Object sdkAd = ((AbstractC15902a) obj).getSdkAd();
                        if (sdkAd instanceof IBidding) {
                            c15993e.m71740a(sdkAdInfo.getEcpm(), sdkAdInfo.getPrice(), sdkAdInfo.getOtype());
                            if (c15993e.f59973z.size() > 0) {
                                HashMap map = new HashMap();
                                map.put("winPrice", c15993e.f59973z.get(0));
                                map.put("lossReason", 1);
                                map.put("adnId", "2");
                                ((IBidding) sdkAd).sendLossNotification(map);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m71751c(C15988a c15988a) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f59954g);
        arrayList.addAll(this.f59961n);
        if (arrayList.size() <= 0) {
            return true;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C15988a c15988a2 = (C15988a) it.next();
            if (!c15988a2.equals(c15988a) && c15988a2.f59938c == 2 && !this.f59961n.contains(c15988a2)) {
                this.f59961n.add(c15988a2);
                it.remove();
            }
            int i = c15988a2.f59940e;
            int i2 = c15988a.f59940e;
            if (i > i2) {
                return false;
            }
            if (i == i2 && ((!c15988a2.f59942g && "bidding".equals(c15988a2.f59936a.getOtype()) && c15988a2.m71730a() == -1) || c15988a2.m71730a() > c15988a.m71730a())) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m71748b(SdkAdInfo sdkAdInfo, int i) {
        S2sbResultBean s2sbResultBean;
        try {
            if (TextUtils.isEmpty(sdkAdInfo.getS2sb()) || (s2sbResultBean = (S2sbResultBean) new Gson().fromJson(sdkAdInfo.getS2sb(), S2sbResultBean.class)) == null) {
                return;
            }
            C16063a0.m71815a(this.f59948a.getContext(), s2sbResultBean.getNurl().replace("AUCTION_PRICE", String.valueOf(sdkAdInfo.getPrice())).replace("HIGHEST_LOSS_PRICE", String.valueOf(Math.min(i, sdkAdInfo.getPrice()))), new C16087i());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m71747b(int i, int i2, String str) {
        try {
            this.f59947A.clear();
            this.f59947A.addAll(m71745b(this.f59961n, i));
            this.f59947A.addAll(m71745b(this.f59954g, i));
            this.f59947A.addAll(m71745b(m71752d(), i));
            if (i2 > 0 && "bidding".equals(str)) {
                this.f59947A.add(Integer.valueOf(i2));
            }
            Collections.sort(this.f59947A, new d(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71733a(C15993e c15993e, InterfaceC15986d interfaceC15986d, C15988a c15988a, AdPlatformError adPlatformError) {
        synchronized (c15993e) {
            synchronized (c15988a) {
                c15988a.f59938c = 3;
            }
            c15988a.f59936a.replaceErrorPst(adPlatformError);
            c15993e.f59954g.remove(c15988a);
            c15993e.m71757i();
            c15993e.f59963p.remove(c15988a);
            c15993e.m71756h();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e9 A[Catch: all -> 0x00c6, TryCatch #1 {all -> 0x00c6, blocks: (B:25:0x008e, B:27:0x00b4, B:29:0x00ba, B:32:0x00c9, B:33:0x00d1, B:36:0x00d5, B:37:0x00d6, B:39:0x00e1, B:40:0x00e2, B:41:0x00e3, B:43:0x00e9, B:45:0x00f6, B:47:0x00fd, B:49:0x0106, B:51:0x010a, B:53:0x011d, B:55:0x0149, B:48:0x0102, B:56:0x0160, B:58:0x0164, B:59:0x0168, B:60:0x016a, B:62:0x016e, B:64:0x0172, B:65:0x0176, B:69:0x0199, B:71:0x01a6, B:72:0x01ab, B:74:0x01af, B:76:0x01b2, B:77:0x01b3, B:79:0x01b9, B:91:0x01e6, B:93:0x01eb, B:94:0x01ec, B:68:0x0196, B:95:0x01ed, B:97:0x01f1, B:99:0x0204, B:101:0x0230, B:102:0x0246, B:24:0x008b, B:35:0x00d3, B:75:0x01b0, B:81:0x01be, B:83:0x01c6, B:86:0x01ce, B:89:0x01d8, B:3:0x0001, B:6:0x001b, B:8:0x002b, B:10:0x003b, B:12:0x004b, B:17:0x005e, B:18:0x0063, B:20:0x0073, B:22:0x0081), top: B:109:0x0001, inners: #0, #2, #3, #4, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016e A[Catch: all -> 0x00c6, TryCatch #1 {all -> 0x00c6, blocks: (B:25:0x008e, B:27:0x00b4, B:29:0x00ba, B:32:0x00c9, B:33:0x00d1, B:36:0x00d5, B:37:0x00d6, B:39:0x00e1, B:40:0x00e2, B:41:0x00e3, B:43:0x00e9, B:45:0x00f6, B:47:0x00fd, B:49:0x0106, B:51:0x010a, B:53:0x011d, B:55:0x0149, B:48:0x0102, B:56:0x0160, B:58:0x0164, B:59:0x0168, B:60:0x016a, B:62:0x016e, B:64:0x0172, B:65:0x0176, B:69:0x0199, B:71:0x01a6, B:72:0x01ab, B:74:0x01af, B:76:0x01b2, B:77:0x01b3, B:79:0x01b9, B:91:0x01e6, B:93:0x01eb, B:94:0x01ec, B:68:0x0196, B:95:0x01ed, B:97:0x01f1, B:99:0x0204, B:101:0x0230, B:102:0x0246, B:24:0x008b, B:35:0x00d3, B:75:0x01b0, B:81:0x01be, B:83:0x01c6, B:86:0x01ce, B:89:0x01d8, B:3:0x0001, B:6:0x001b, B:8:0x002b, B:10:0x003b, B:12:0x004b, B:17:0x005e, B:18:0x0063, B:20:0x0073, B:22:0x0081), top: B:109:0x0001, inners: #0, #2, #3, #4, #5 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m71734a(C15993e c15993e, InterfaceC15986d interfaceC15986d, C15988a c15988a, Object obj) {
        synchronized (c15993e) {
            try {
                try {
                    int ecpm = interfaceC15986d.getSdkAdInfo().getEcpm();
                    if ("bidding".equals(interfaceC15986d.getSdkAdInfo().getOtype()) && ecpm > 0 && ("GDT".equals(interfaceC15986d.getSdkAdInfo().getSdk()) || "KS".equals(interfaceC15986d.getSdkAdInfo().getSdk()) || "BAIDU".equals(interfaceC15986d.getSdkAdInfo().getSdk()) || "SGM".equals(interfaceC15986d.getSdkAdInfo().getSdk()))) {
                        c15993e.f59951d.add(interfaceC15986d);
                    }
                    if ("GDT".equals(interfaceC15986d.getSdkAdInfo().getSdk()) && !TextUtils.isEmpty(interfaceC15986d.getSdkAdInfo().getS2sb())) {
                        c15993e.f59952e.add(interfaceC15986d.getSdkAdInfo());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
                c15993e.f59963p.remove(c15988a);
                c15988a.getClass();
                c15988a.f59936a.setLoadedTime(SystemClock.uptimeMillis());
                c15988a.f59936a.replace();
                c15988a.f59937b = obj;
                if ("bidding".equals(c15988a.f59936a.getOtype())) {
                    if (!c15993e.m71744a(c15988a)) {
                        c15988a.f59941f = c15988a.f59936a.getEcpm() + c15988a.f59940e;
                        if (c15993e.f59957j) {
                        }
                        if (!c15993e.f59971x) {
                        }
                        c15993e.m71756h();
                    } else {
                        c15993e.f59954g.remove(c15988a);
                        c15993e.m71757i();
                        synchronized (c15988a) {
                            c15988a.f59938c = 3;
                        }
                        c15993e.f59963p.remove(c15988a);
                        c15993e.m71756h();
                    }
                } else {
                    if (c15993e.f59957j) {
                        if (SystemClock.uptimeMillis() - c15993e.f59960m > c15993e.f59966s) {
                            c15993e.f59971x = true;
                            if (c15988a.f59939d == 2) {
                                c15988a.f59939d = 10;
                            } else {
                                c15988a.f59939d = 8;
                            }
                            if (c15988a.f59936a != null) {
                                c15993e.f59954g.remove(c15988a);
                                String err = c15988a.f59936a.getErr();
                                if (err.contains("__MS_ERRNO__")) {
                                    String strReplace = err.replace("__MS_ERRNO__", "1025").replace("__TIMEOUT__", c15988a.f59939d + "");
                                    c15988a.f59936a.setErr(strReplace);
                                    if (!TextUtils.isEmpty(strReplace)) {
                                        C16063a0.m71815a(c15993e.f59948a.getContext().getApplicationContext(), C16088i0.m71902a(strReplace), new C16087i());
                                    }
                                }
                            }
                        } else if (c15988a.f59939d == 2) {
                            c15988a.f59939d = 6;
                        } else {
                            c15988a.f59939d = 4;
                        }
                    }
                    if (!c15993e.f59971x) {
                        if (!c15993e.f59957j) {
                            try {
                                C16063a0.m71815a(interfaceC15986d.getContext(), C16088i0.m71902a(c15988a.f59936a.getRsp().replace("__TIMEOUT__", String.valueOf(c15988a.f59939d))), new C16087i());
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                            c15993e.f59954g.remove(c15988a);
                            if (!c15993e.f59961n.contains(c15988a)) {
                                c15993e.f59961n.add(c15988a);
                            }
                            if (c15988a.f59938c == 4) {
                                synchronized (c15988a) {
                                    c15988a.f59938c = 2;
                                }
                                if (c15993e.m71751c(c15988a)) {
                                    c15993e.m71749b(c15988a);
                                } else {
                                    try {
                                        if (!c15993e.f59961n.contains(c15988a)) {
                                            c15993e.f59961n.add(c15988a);
                                        }
                                        c15993e.f59954g.remove(c15988a);
                                        if (!c15993e.f59957j) {
                                            Collections.sort(c15993e.f59961n, new C15992d(c15993e));
                                            c15993e.m71757i();
                                        }
                                    } catch (Throwable th2) {
                                        th2.printStackTrace();
                                    }
                                }
                            }
                        } else if (c15988a.f59936a != null) {
                            c15993e.f59954g.remove(c15988a);
                            String err2 = c15988a.f59936a.getErr();
                            if (err2.contains("__MS_ERRNO__")) {
                                String strReplace2 = err2.replace("__MS_ERRNO__", "1025").replace("__TIMEOUT__", c15988a.f59939d + "");
                                c15988a.f59936a.setErr(strReplace2);
                                if (!TextUtils.isEmpty(strReplace2)) {
                                    C16063a0.m71815a(c15993e.f59948a.getContext().getApplicationContext(), C16088i0.m71902a(strReplace2), new C16087i());
                                }
                            }
                        }
                    }
                    c15993e.m71756h();
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final List<Integer> m71745b(List<C15988a> list, int i) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < list.size(); i2++) {
            try {
                C15988a c15988a = list.get(i2);
                SdkAdInfo sdkAdInfo = c15988a.f59936a;
                if (sdkAdInfo != null) {
                    int ecpm = sdkAdInfo.getEcpm();
                    if (ecpm < i && ecpm > 0 && c15988a.f59936a.getOriginEcpm() >= ecpm) {
                        arrayList.add(Integer.valueOf(c15988a.f59936a.getOriginEcpm()));
                    }
                    int codPrice = c15988a.f59936a.getCodPrice();
                    if (codPrice < i && codPrice > 0 && c15988a.f59936a.getPrice() >= codPrice) {
                        arrayList.add(Integer.valueOf(c15988a.f59936a.getPrice()));
                    }
                } else if (c15988a.f59942g && this.f59949b.getEcpm() > 0 && this.f59949b.getEcpm() < i) {
                    arrayList.add(Integer.valueOf(this.f59949b.getEcpm()));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized boolean m71744a(C15988a c15988a) {
        boolean z;
        z = false;
        try {
            SdkAdInfo sdkAdInfo = c15988a.f59936a;
            int ecpm = sdkAdInfo.getEcpm();
            if ("bidding".equals(sdkAdInfo.getOtype())) {
                if (sdkAdInfo.getCodPrice() > ecpm) {
                    try {
                        SdkAdInfo sdkAdInfo2 = c15988a.f59936a;
                        if (sdkAdInfo2 != null && sdkAdInfo2.getErr().contains("__MS_ERRNO__")) {
                            String strReplace = c15988a.f59936a.getErr().replace("__MS_ERRNO__", "1027").replace("__ERROR_CODE__", String.valueOf(0)).replace("__TIMEOUT__", String.valueOf(c15988a.f59939d)).replace("__P__", String.valueOf(sdkAdInfo.getPrice())).replace("__S__", String.valueOf(ecpm));
                            if (!TextUtils.isEmpty(strReplace)) {
                                C16063a0.m71815a(this.f59948a.getContext().getApplicationContext(), C16088i0.m71902a(strReplace), new C16087i());
                            }
                        }
                        z = true;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m71739a() {
        try {
            if (this.f59969v) {
                return;
            }
            if (this.f59964q.size() > 0) {
                C15988a c15988a = this.f59964q.get(0);
                if (!this.f59962o.contains(c15988a)) {
                    return;
                }
                if (this.f59949b.getCache() <= 0 || (this.f59949b.getCache() > 0 && !this.f59965r)) {
                    if (this.f59958k != null) {
                        this.f59969v = true;
                        StringBuilder sbM71655a = C15897a.m71655a("回调adReady,成功的平台为：");
                        sbM71655a.append(c15988a.f59936a.getSdk());
                        sbM71655a.append(", readyAd=");
                        sbM71655a.append(c15988a.f59937b);
                        LogUtil.m71802e("PriceFirstStrategy", sbM71655a.toString());
                        InterfaceC15985g interfaceC15985g = this.f59958k;
                        Object obj = c15988a.f59937b;
                        C15983e c15983e = (C15983e) interfaceC15985g;
                        if (c15983e.f59923e.getLoaderListener() != null && !c15983e.f59928j) {
                            LogUtil.m71801d("ConCurrentManager", "onAdReady");
                            c15983e.f59923e.getLoaderListener().onAdReady(obj);
                            if (!c15983e.f59928j) {
                                c15983e.f59927i.post(new C15982d(c15983e, obj));
                            }
                        }
                    }
                }
                if (this.f59949b.getCache() > 0) {
                    try {
                        Iterator<C15988a> it = this.f59964q.iterator();
                        while (it.hasNext()) {
                            C15988a next = it.next();
                            if (next != null && next.equals(c15988a)) {
                                it.remove();
                            }
                        }
                        Iterator<C15988a> it2 = this.f59961n.iterator();
                        while (it2.hasNext()) {
                            C15988a next2 = it2.next();
                            if (next2 != null && next2.equals(c15988a)) {
                                it2.remove();
                            }
                        }
                        Iterator<C15988a> it3 = this.f59954g.iterator();
                        while (it3.hasNext()) {
                            C15988a next3 = it3.next();
                            if (next3 != null && next3.equals(c15988a)) {
                                it3.remove();
                            }
                        }
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71741a(SdkAdInfo sdkAdInfo) {
        try {
            List<InterfaceC15986d> list = this.f59951d;
            if (list != null && list.size() > 0) {
                Iterator<InterfaceC15986d> it = this.f59951d.iterator();
                while (it.hasNext()) {
                    InterfaceC15986d next = it.next();
                    if (next.getSdkAdInfo().getReq_uid() == sdkAdInfo.getReq_uid()) {
                        try {
                            m71740a(sdkAdInfo.getEcpm(), sdkAdInfo.getPrice(), sdkAdInfo.getOtype());
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        int iIntValue = this.f59973z.size() > 0 ? this.f59973z.get(0).intValue() : 0;
                        m71747b(sdkAdInfo.getEcpm(), sdkAdInfo.getPrice(), sdkAdInfo.getOtype());
                        if (this.f59947A.size() == 0) {
                            this.f59947A.add(0);
                        }
                        if (this.f59947A.size() > 0) {
                            int iIntValue2 = this.f59947A.get(0).intValue();
                            try {
                                int iM71987a = C16124u0.m71987a(iIntValue, iIntValue2, sdkAdInfo.getAt_rate(), sdkAdInfo.getPrice());
                                String finalRsp = sdkAdInfo.getFinalRsp();
                                if (!TextUtils.isEmpty(finalRsp)) {
                                    sdkAdInfo.setFinalRsp(finalRsp.replace("__S2__", String.valueOf(iM71987a)));
                                }
                            } catch (Throwable th2) {
                                th2.printStackTrace();
                            }
                            try {
                                ((BasePlatformLoader) next).sendGdtWinResult(true, iIntValue2);
                            } catch (Throwable th3) {
                                th3.printStackTrace();
                            }
                            it.remove();
                            return;
                        }
                    }
                }
            }
            List<SdkAdInfo> list2 = this.f59952e;
            if (list2 == null || list2.size() <= 0) {
                return;
            }
            Iterator<SdkAdInfo> it2 = this.f59952e.iterator();
            while (it2.hasNext()) {
                SdkAdInfo next2 = it2.next();
                if (next2.getReq_uid() == next2.getReq_uid()) {
                    m71747b(sdkAdInfo.getCodPrice(), 0, sdkAdInfo.getOtype());
                    if (this.f59947A.size() > 0) {
                        m71748b(sdkAdInfo, this.f59947A.get(0).intValue());
                        it2.remove();
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71742a(SdkAdInfo sdkAdInfo, int i) {
        S2sbResultBean s2sbResultBean;
        try {
            if (TextUtils.isEmpty(sdkAdInfo.getS2sb()) || (s2sbResultBean = (S2sbResultBean) new Gson().fromJson(sdkAdInfo.getS2sb(), S2sbResultBean.class)) == null) {
                return;
            }
            C16063a0.m71815a(this.f59948a.getContext(), s2sbResultBean.getLurl().replace("AUCTION_PRICE", String.valueOf(i)).replace("AUCTION_SEAT_ID", String.valueOf(2)).replace("AUCTION_LOSS", String.valueOf(1)), new C16087i());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m71740a(int i, int i2, String str) {
        try {
            this.f59973z.clear();
            this.f59973z.addAll(m71738a(this.f59961n, i));
            this.f59973z.addAll(m71738a(this.f59964q, i));
            this.f59973z.addAll(m71738a(this.f59954g, i));
            this.f59973z.addAll(m71738a(m71752d(), i));
            if (i2 > 0 && "bidding".equals(str)) {
                this.f59973z.add(Integer.valueOf(i2));
            }
            Collections.sort(this.f59973z, new c(this));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final List<Integer> m71738a(List<C15988a> list, int i) {
        ArrayList arrayList = new ArrayList();
        try {
            if (list.size() > 0) {
                for (int i2 = 0; i2 < list.size(); i2++) {
                    C15988a c15988a = list.get(i2);
                    SdkAdInfo sdkAdInfo = c15988a.f59936a;
                    if (sdkAdInfo != null) {
                        if (sdkAdInfo.getEcpm() > 0 && sdkAdInfo.getEcpm() >= i && sdkAdInfo.getOriginEcpm() >= sdkAdInfo.getEcpm()) {
                            arrayList.add(Integer.valueOf(sdkAdInfo.getOriginEcpm()));
                        }
                        if (sdkAdInfo.getCodPrice() > 0 && sdkAdInfo.getCodPrice() >= i && sdkAdInfo.getPrice() >= sdkAdInfo.getCodPrice()) {
                            arrayList.add(Integer.valueOf(sdkAdInfo.getPrice()));
                        }
                    } else if (c15988a.f59942g && this.f59949b.getEcpm() > 0 && this.f59949b.getEcpm() >= i) {
                        arrayList.add(Integer.valueOf(this.f59949b.getEcpm()));
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final void m71743a(List<C15988a> list) {
        try {
            Collections.sort(list, new e(this));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
