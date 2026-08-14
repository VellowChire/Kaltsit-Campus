package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import com.beizi.fusion.AbstractC6138da;
import com.beizi.fusion.AbstractC6356l5;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.AdResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid.BiddingModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.requrl.RequestUrlModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.StrategyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.cache.AdCacheModel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.beizi.fusion.a */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C5986a {

    /* JADX INFO: renamed from: b */
    private final C6350l f22705b;

    /* JADX INFO: renamed from: c */
    private final Context f22706c;

    /* JADX INFO: renamed from: f */
    private final ScheduledExecutorService f22709f;

    /* JADX INFO: renamed from: g */
    private final k f22710g = new a();

    /* JADX INFO: renamed from: a */
    private final Map f22704a = new ArrayMap();

    /* JADX INFO: renamed from: d */
    private final HashMap f22707d = new HashMap();

    /* JADX INFO: renamed from: e */
    private final HashMap f22708e = new HashMap();

    /* JADX INFO: renamed from: com.beizi.fusion.a$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6463oc {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C6211g f22712a;

        public b(C6211g c6211g) {
            this.f22712a = c6211g;
        }

        @Override // com.beizi.fusion.InterfaceC6463oc
        /* JADX INFO: renamed from: a */
        public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
            C5986a.this.m19361a();
            if (C6211g.a.VALID != aVar || configResponseModel == null) {
                return;
            }
            C5986a.this.m19370c(configResponseModel.getStrategyList());
            C5986a.this.m19368c();
            C5986a.this.m19364a(configResponseModel.getRequestUrl());
            C6316jl.m22437a().m22438a(C5986a.this.f22706c, configResponseModel.getRequestUrl());
            this.f22712a.m21267b(this);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements AbstractC6356l5.a {
        public c() {
        }

        @Override // com.beizi.fusion.AbstractC6356l5.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long mo19383a(AdvertCacheDBModel advertCacheDBModel) {
            return Long.valueOf(advertCacheDBModel.getPrimaryID());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class d extends AbstractC6250ha {
        public d(Context context) {
            super(context);
        }

        @Override // com.beizi.fusion.AbstractC6083bb
        /* JADX INFO: renamed from: a */
        public void mo19385a(String str, InterfaceC6195fb interfaceC6195fb, InterfaceC6628ua interfaceC6628ua) {
            super.mo19385a(str, interfaceC6195fb, interfaceC6628ua);
        }

        @Override // com.beizi.fusion.AbstractC6250ha
        /* JADX INFO: renamed from: a */
        public String mo19384a(ConfigResponseModel configResponseModel) {
            return super.mo19384a(configResponseModel);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class e extends AbstractC6138da {
        public e(AbstractC6138da.d dVar) {
            super(dVar);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class f extends AbstractC6138da.d {

        /* JADX INFO: renamed from: l */
        private final EnumC6127d f22715l;

        public /* synthetic */ f(AdCacheModel adCacheModel, EnumC6127d enumC6127d, a aVar) {
            this(adCacheModel, enumC6127d);
        }

        @Override // com.beizi.fusion.AbstractC6138da.d
        /* JADX INFO: renamed from: a */
        public EnumC6127d mo19386a() {
            return this.f22715l;
        }

        @Override // com.beizi.fusion.AbstractC6138da.d
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public e mo19387l(AbstractC6138da.d dVar) {
            return new e(this);
        }

        private f(AdCacheModel adCacheModel, EnumC6127d enumC6127d) {
            m20703a(adCacheModel.getBatchFetchCount());
            this.f22715l = enumC6127d;
            m20704a(10000L);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class g implements Runnable {

        /* JADX INFO: renamed from: a */
        private final d f22716a;

        /* JADX INFO: renamed from: b */
        private final Context f22717b;

        /* JADX INFO: renamed from: c */
        private final AdCacheModel f22718c;

        /* JADX INFO: renamed from: d */
        private final String f22719d;

        /* JADX INFO: renamed from: e */
        private EnumC6127d f22720e;

        /* JADX INFO: renamed from: f */
        private InterfaceC6628ua f22721f;

        /* JADX INFO: renamed from: com.beizi.fusion.a$g$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6772xp {
            public a(Context context) {
                super(context);
            }

            @Override // com.beizi.fusion.AbstractC6772xp
            /* JADX INFO: renamed from: a */
            public void mo19394a(AdResponseModel adResponseModel, EnumC6424n1[] enumC6424n1Arr) {
                if (adResponseModel != null) {
                    ((C5986a) C6071b.m20058a().m25701b(g.this.f22717b)).m19375a(g.this.f22719d, adResponseModel);
                }
            }

            @Override // com.beizi.fusion.AbstractC6772xp
            /* JADX INFO: renamed from: b */
            public void mo19395b(InterfaceC6491pc interfaceC6491pc) {
            }
        }

        public /* synthetic */ g(Context context, String str, AdCacheModel adCacheModel, a aVar) {
            this(context, str, adCacheModel);
        }

        @Override // java.lang.Runnable
        public void run() {
            if (m19392a()) {
                if (C6072b0.m20061a().m20062a(this.f22717b) || C6072b0.m20061a().m20064b(this.f22717b)) {
                    C6675w1 c6675w1 = new C6675w1(this.f22717b);
                    e eVar = (e) new f(this.f22718c, this.f22720e, null).m20707a(this.f22719d);
                    C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f22717b);
                    C6645v c6645vM21260a = c6211g.m21260a();
                    ConfigResponseModel configResponseModelM21258a = c6211g.m21258a(false);
                    c6675w1.m25140a(eVar, c6645vM21260a, eVar.m20682b(), AbstractC6530qn.m24024a(), configResponseModelM21258a.getStrategyMD5(this.f22719d));
                    String strM24035a = AbstractC6531qo.m24035a(this.f22716a.mo19384a(configResponseModelM21258a), c6645vM21260a.m24842z());
                    if (this.f22721f == null) {
                        this.f22721f = new a(this.f22717b);
                    }
                    this.f22716a.mo19385a(strM24035a, c6675w1, this.f22721f);
                }
            }
        }

        private g(Context context, String str, AdCacheModel adCacheModel) {
            this.f22717b = context;
            this.f22718c = adCacheModel;
            this.f22719d = str;
            this.f22716a = new d(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m19391a(EnumC6127d enumC6127d) {
            this.f22720e = enumC6127d;
        }

        /* JADX INFO: renamed from: a */
        private boolean m19392a() {
            return ((C5986a) C6071b.m20058a().m25701b(this.f22717b)).m19367c(this.f22719d) < this.f22718c.getCacheMaxQty();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class h extends AbstractC6166eb {

        /* JADX INFO: renamed from: d */
        private final String f22723d;

        /* JADX INFO: renamed from: e */
        private final ScheduledExecutorService f22724e;

        /* JADX INFO: renamed from: f */
        private AdCacheModel f22725f;

        /* JADX INFO: renamed from: g */
        private final k f22726g;

        /* JADX INFO: renamed from: h */
        private volatile boolean f22727h;

        public /* synthetic */ h(Context context, String str, AdCacheModel adCacheModel, ScheduledExecutorService scheduledExecutorService, k kVar, a aVar) {
            this(context, str, adCacheModel, scheduledExecutorService, kVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public synchronized boolean m19401d() {
            return this.f22727h;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public synchronized void m19402e() {
            if (this.f22725f.getCacheRefreshInterval() > 0) {
                this.f22727h = true;
                m21040a(0L, this.f22725f.getCacheRefreshInterval(), TimeUnit.MILLISECONDS);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public synchronized void m19403f() {
            this.f22727h = false;
            m21041c();
            k kVar = this.f22726g;
            if (kVar != null) {
                kVar.mo19379a(this.f22723d);
            }
        }

        private h(Context context, String str, AdCacheModel adCacheModel, ScheduledExecutorService scheduledExecutorService, k kVar) {
            super(new g(context.getApplicationContext(), str, adCacheModel, null));
            this.f22727h = false;
            this.f22724e = scheduledExecutorService;
            this.f22723d = str;
            this.f22726g = kVar;
            this.f22725f = adCacheModel;
        }

        @Override // com.beizi.fusion.AbstractC6166eb
        /* JADX INFO: renamed from: b */
        public ScheduledExecutorService mo19405b() {
            return this.f22724e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public synchronized void m19397a(AdCacheModel adCacheModel) {
            if (!adCacheModel.equals(this.f22725f)) {
                this.f22725f = adCacheModel;
                m19403f();
                m19402e();
                k kVar = this.f22726g;
                if (kVar != null) {
                    kVar.mo19380a(this.f22723d, this);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m19404a(EnumC6127d enumC6127d) {
            Runnable runnableM21039a = m21039a();
            if (runnableM21039a instanceof g) {
                ((g) runnableM21039a).m19391a(enumC6127d);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class i implements Runnable {

        /* JADX INFO: renamed from: a */
        private final String f22728a;

        /* JADX INFO: renamed from: b */
        private final Context f22729b;

        public /* synthetic */ i(Context context, String str, a aVar) {
            this(context, str);
        }

        @Override // java.lang.Runnable
        public void run() {
            C6522qf.m23982b().m24978a(this.f22729b, this.f22728a, EnumC6579sh.TEMPORARY);
        }

        private i(Context context, String str) {
            this.f22728a = str;
            this.f22729b = context;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$j */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class j implements Runnable {

        /* JADX INFO: renamed from: a */
        private final String f22730a;

        /* JADX INFO: renamed from: b */
        private final Context f22731b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC6251hb f22732c;

        /* JADX INFO: renamed from: com.beizi.fusion.a$j$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6073b1 {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6628ua
            /* JADX INFO: renamed from: a */
            public void mo19408a(InterfaceC6491pc interfaceC6491pc) {
            }

            @Override // com.beizi.fusion.AbstractC6073b1
            /* JADX INFO: renamed from: a */
            public void mo19409a(InterfaceC6600ta interfaceC6600ta) {
                JSONArray jSONArrayM23788b;
                if (interfaceC6600ta != null) {
                    String strMo23290b = interfaceC6600ta.mo23290b();
                    if (TextUtils.isEmpty(strMo23290b) || (jSONArrayM23788b = AbstractC6495pg.m23788b(strMo23290b)) == null || jSONArrayM23788b.length() <= 0) {
                        return;
                    }
                    for (int i = 0; i < jSONArrayM23788b.length(); i++) {
                        String strM23774a = AbstractC6495pg.m23774a(jSONArrayM23788b, i);
                        if (!TextUtils.isEmpty(strM23774a)) {
                            j.this.f22732c.mo21095c(new i(j.this.f22731b, strM23774a, null));
                        }
                    }
                }
            }
        }

        public /* synthetic */ j(Context context, String str, InterfaceC6251hb interfaceC6251hb, a aVar) {
            this(context, str, interfaceC6251hb);
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC6683w9 interfaceC6683w9 = (InterfaceC6683w9) C6451o0.m23453a().m25701b(this.f22731b);
            String strM24822e = ((C6211g) C6239h.m21589a().m25701b(this.f22731b)).m21260a().m24822e();
            if (TextUtils.isEmpty(strM24822e)) {
                return;
            }
            interfaceC6683w9.mo23152a(this.f22730a + "?id=" + C6215g3.m21308c(strM24822e), new a());
        }

        private j(Context context, String str, InterfaceC6251hb interfaceC6251hb) {
            this.f22731b = context.getApplicationContext();
            this.f22730a = str;
            this.f22732c = interfaceC6251hb;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$k */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface k {
        /* JADX INFO: renamed from: a */
        void mo19379a(String str);

        /* JADX INFO: renamed from: a */
        void mo19380a(String str, h hVar);
    }

    public C5986a(Context context) {
        this.f22706c = context.getApplicationContext();
        this.f22705b = (C6350l) C6378m.m22874a().m25701b(context);
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(null);
        if (interfaceC6251hb instanceof C6178en) {
            this.f22709f = ((C6178en) interfaceC6251hb).m21089a();
        } else {
            this.f22709f = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19370c(List list) {
        synchronized (this.f22708e) {
            try {
                this.f22708e.clear();
                if (list != null && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        StrategyModel strategyModel = (StrategyModel) it.next();
                        if (strategyModel != null) {
                            this.f22708e.put(strategyModel.getSpaceID(), strategyModel.getAdCache());
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m19377b() {
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f22706c);
        c6211g.m21264a(new b(c6211g));
    }

    /* JADX INFO: renamed from: com.beizi.fusion.a$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements k {
        public a() {
        }

        @Override // com.beizi.fusion.C5986a.k
        /* JADX INFO: renamed from: a */
        public void mo19379a(String str) {
            synchronized (C5986a.this.f22707d) {
                C5986a.this.f22707d.remove(str);
            }
        }

        @Override // com.beizi.fusion.C5986a.k
        /* JADX INFO: renamed from: a */
        public void mo19380a(String str, h hVar) {
            synchronized (C5986a.this.f22707d) {
                C5986a.this.f22707d.put(str, hVar);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m19378b(String str) {
        synchronized (this.f22708e) {
            try {
                boolean z = false;
                if (TextUtils.isEmpty(str) || !this.f22708e.containsKey(str)) {
                    return false;
                }
                AdCacheModel adCacheModel = (AdCacheModel) this.f22708e.get(str);
                if (adCacheModel != null && adCacheModel.getEnable() == 1) {
                    z = true;
                }
                return z;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19364a(RequestUrlModel requestUrlModel) {
        if (requestUrlModel != null) {
            String preloadImageUrl = requestUrlModel.getPreloadImageUrl();
            InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f22706c);
            interfaceC6251hb.mo21093b(new j(this.f22706c, preloadImageUrl, interfaceC6251hb, null));
        }
    }

    /* JADX INFO: renamed from: a */
    private Set m19360a(Set set, Set set2) {
        HashSet hashSet = new HashSet();
        if (set != null) {
            hashSet.addAll(set);
        }
        if (set2 != null) {
            hashSet.addAll(set2);
        }
        return hashSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m19368c() {
        HashMap map;
        synchronized (this.f22707d) {
            try {
                Set setKeySet = this.f22707d.keySet();
                synchronized (this.f22708e) {
                    map = new HashMap(this.f22708e);
                }
                Set<String> setM19360a = m19360a(setKeySet, map.keySet());
                if (!setM19360a.isEmpty()) {
                    for (String str : setM19360a) {
                        h hVar = (h) this.f22707d.get(str);
                        AdCacheModel adCacheModel = (AdCacheModel) map.get(str);
                        if (hVar != null) {
                            if (adCacheModel == null || adCacheModel.getEnable() == 0) {
                                hVar.m19403f();
                            } else {
                                hVar.m19397a(adCacheModel);
                            }
                        } else if (adCacheModel != null && adCacheModel.getEnable() == 1) {
                            this.f22707d.put(str, new h(this.f22706c, str, adCacheModel, this.f22709f, this.f22710g, null));
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m19366b(List list) {
        C6350l c6350l = this.f22705b;
        if (c6350l != null) {
            c6350l.m23313b();
            try {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(Long.valueOf(((AdvertCacheDBModel) it.next()).getPrimaryID()));
                }
                this.f22705b.m23304a(AdvertCacheDBModel.class, new String[]{"status"}, new String[]{"1"}, arrayList);
                this.f22705b.m23320h();
                this.f22705b.m23317d();
            } catch (Exception unused) {
                this.f22705b.m23317d();
            } catch (Throwable th) {
                this.f22705b.m23317d();
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m19361a() {
        if (this.f22705b != null) {
            this.f22705b.m23301a(AdvertCacheDBModel.class, "status = ? OR expireTime < ? ", new String[]{"1", String.valueOf(System.currentTimeMillis())});
        }
    }

    /* JADX INFO: renamed from: a */
    public List m19374a(AbstractC6138da abstractC6138da) {
        if (abstractC6138da == null || TextUtils.isEmpty(abstractC6138da.m20687g())) {
            return null;
        }
        String strM20687g = abstractC6138da.m20687g();
        if (!m19378b(strM20687g)) {
            return null;
        }
        h hVar = (h) this.f22707d.get(strM20687g);
        if (hVar != null && !hVar.m19401d()) {
            hVar.m19404a(abstractC6138da.m20682b());
            hVar.m19402e();
        }
        int iM20681a = abstractC6138da.m20681a();
        AdCacheModel adCacheModel = (AdCacheModel) this.f22708e.get(strM20687g);
        if (adCacheModel != null) {
            return m19359a(strM20687g, iM20681a, adCacheModel.getPriorityMode());
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private List m19359a(String str, int i2, int i3) {
        String strM23312b;
        C6350l c6350l = this.f22705b;
        if (c6350l == null) {
            return null;
        }
        if (i3 == 0) {
            strM23312b = c6350l.m23312b(AdvertCacheDBModel.COLUMN_CACHE_TIME);
        } else {
            strM23312b = c6350l.m23312b("ecpm");
        }
        List listM23306a = this.f22705b.m23306a(AdvertCacheDBModel.class, "cacheKey = ? AND status = ? AND expireTime > ? ", new String[]{str, "0", String.valueOf(System.currentTimeMillis())}, strM23312b, i2);
        if (listM23306a == null || listM23306a.isEmpty()) {
            return null;
        }
        m19366b(listM23306a);
        return listM23306a;
    }

    /* JADX INFO: renamed from: a */
    public void m19375a(String str, AdResponseModel adResponseModel) {
        C6350l c6350l;
        List<AdItemModel> listM19358a = m19358a(adResponseModel);
        if (listM19358a == null || listM19358a.isEmpty() || (c6350l = this.f22705b) == null) {
            return;
        }
        c6350l.m23313b();
        try {
            for (AdItemModel adItemModel : listM19358a) {
                if (adItemModel != null) {
                    AdvertCacheDBModel advertCacheDBModel = new AdvertCacheDBModel();
                    BiddingModel3 biddingModel = adItemModel.getBiddingModel();
                    advertCacheDBModel.setCacheEcpm(String.valueOf(biddingModel != null ? (int) biddingModel.getPrice() : 0));
                    advertCacheDBModel.setCacheTime(String.valueOf(System.currentTimeMillis()));
                    advertCacheDBModel.setExpireTime(adItemModel.getExpired() + "");
                    advertCacheDBModel.setCacheStatus("0");
                    advertCacheDBModel.setCacheKey(str);
                    advertCacheDBModel.setCacheData(adItemModel.toJsonString());
                    this.f22705b.mo22719a(advertCacheDBModel);
                }
            }
            this.f22705b.m23320h();
            this.f22705b.m23317d();
        } catch (Exception unused) {
            this.f22705b.m23317d();
        } catch (Throwable th) {
            this.f22705b.m23317d();
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    private List m19358a(AdResponseModel adResponseModel) {
        if (adResponseModel != null) {
            return adResponseModel.getAdItemList();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public synchronized View m19372a(String str) {
        if (!this.f22704a.containsKey(str)) {
            return null;
        }
        return (View) this.f22704a.remove(str);
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m19373a(AbstractC6138da abstractC6138da, View view) {
        if (abstractC6138da != null) {
            String strM19356a = m19356a(abstractC6138da.m20687g(), abstractC6138da.m20682b());
            this.f22704a.put(strM19356a, view);
            return strM19356a;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private String m19356a(String str, EnumC6127d enumC6127d) {
        return AbstractC6607th.m24641a(str + enumC6127d.m20511c() + System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public void m19376a(List list) {
        if (list == null || this.f22705b == null) {
            return;
        }
        this.f22705b.m23304a(AdvertCacheDBModel.class, new String[]{"status"}, new String[]{"0"}, AbstractC6356l5.m22696a(list, new c()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public int m19367c(String str) {
        C6350l c6350l = this.f22705b;
        if (c6350l == null) {
            return 0;
        }
        return c6350l.m23302a(AdvertCacheDBModel.class, "cacheKey = ? AND status = ? AND expireTime > ? ", new String[]{str, "0", System.currentTimeMillis() + ""}, this.f22705b.m23312b(AdvertCacheDBModel.COLUMN_CACHE_DATA));
    }
}
