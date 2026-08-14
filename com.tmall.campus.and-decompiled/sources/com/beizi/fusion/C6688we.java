package com.beizi.fusion;

import android.content.Context;
import android.os.Message;
import android.text.TextUtils;
import android.util.ArrayMap;
import com.beizi.fusion.InterfaceC6603td;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.p240db.AdvertCacheDBModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.AdResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.ext.ResponseExtModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.s2s.S2SAdVerifyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.StrategyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.cache.AdCacheModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.we */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6688we extends AbstractC6250ha implements InterfaceC6278ia {

    /* JADX INFO: renamed from: h */
    private static String f27049h = "";

    /* JADX INFO: renamed from: b */
    private final b f27050b;

    /* JADX INFO: renamed from: c */
    private final EnumC6127d f27051c;

    /* JADX INFO: renamed from: d */
    private final Map f27052d;

    /* JADX INFO: renamed from: e */
    private C6645v f27053e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6251hb f27054f;

    /* JADX INFO: renamed from: g */
    private AbstractC6138da f27055g;

    /* JADX INFO: renamed from: com.beizi.fusion.we$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6545rb {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6545rb
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean fetch(StrategyModel strategyModel, String str) {
            if (strategyModel != null) {
                return str.equals(strategyModel.getSpaceID());
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b extends AbstractHandlerC6617u {

        /* JADX INFO: renamed from: b */
        private InterfaceC6602tc f27057b;

        public /* synthetic */ b(Context context, a aVar) {
            this(context);
        }

        private b(Context context) {
            super(context);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25288a(InterfaceC6602tc interfaceC6602tc) {
            this.f27057b = interfaceC6602tc;
        }

        @Override // com.beizi.fusion.AbstractHandlerC6617u
        /* JADX INFO: renamed from: a */
        public void mo24683a(Message message) {
            InterfaceC6602tc interfaceC6602tc;
            if (message == null || (interfaceC6602tc = this.f27057b) == null) {
                return;
            }
            int i = message.what;
            if (i == 0) {
                Object obj = message.obj;
                if (obj instanceof EnumC6424n1) {
                    interfaceC6602tc.mo21036a((EnumC6424n1) obj);
                    return;
                }
                return;
            }
            if (i != 1) {
                return;
            }
            Object obj2 = message.obj;
            if (obj2 instanceof List) {
                interfaceC6602tc.mo21037a((List) obj2);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final AdTraceModel f27058a;

        /* JADX INFO: renamed from: b */
        private final ConfigResponseModel f27059b;

        /* JADX INFO: renamed from: c */
        private final AbstractC6138da f27060c;

        /* JADX INFO: renamed from: d */
        private final InterfaceC6571s9 f27061d;

        public /* synthetic */ c(C6688we c6688we, ConfigResponseModel configResponseModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel, a aVar) {
            this(configResponseModel, abstractC6138da, adTraceModel);
        }

        /* JADX INFO: renamed from: a */
        private void m25291a(d dVar, f fVar, h hVar) {
            List list = (List) dVar.m25305b();
            List list2 = (List) fVar.m25305b();
            List list3 = (List) hVar.m25305b();
            if (list == null && list2 == null && list3 == null) {
                if (dVar.m25301a() != null) {
                    m25290a(dVar.m25301a());
                    return;
                } else if (hVar.m25301a() != null) {
                    m25290a(hVar.m25301a());
                    return;
                } else {
                    m25290a(EnumC6424n1.ERROR_NO_FILL);
                    return;
                }
            }
            boolean z = false;
            if (list == null) {
                if (list2 != null) {
                    this.f27058a.setByCacheAd(true);
                    z = true;
                    list = list2;
                } else {
                    list = list3;
                }
            }
            if (!z) {
                fVar.m25312h();
            }
            if (list.isEmpty()) {
                m25290a(EnumC6424n1.ERROR_NO_FILL);
            } else {
                m25292a(list);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ((C6507q0) C6534r0.m24054a().m25701b(C6688we.this.f23200a)).m23839a(this.f27060c.m20687g(), EnumC6681w7.EVENT_REPORT_LOAD_CODE);
            this.f27061d.mo23826a(EnumC6681w7.EVENT_REPORT_REQUEST_CODE, this.f27058a);
            CountDownLatch countDownLatch = new CountDownLatch(3);
            CountDownLatch countDownLatch2 = new CountDownLatch(1);
            C6688we c6688we = C6688we.this;
            d dVar = c6688we.new d(c6688we.f23200a, this.f27059b, this.f27058a, this.f27060c, countDownLatch, countDownLatch2);
            C6688we c6688we2 = C6688we.this;
            f fVar = c6688we2.new f(c6688we2.f23200a, this.f27059b, this.f27058a, this.f27060c, countDownLatch, countDownLatch2);
            C6688we c6688we3 = C6688we.this;
            h hVar = c6688we3.new h(c6688we3.f23200a, this.f27059b, this.f27058a, this.f27060c, countDownLatch);
            C6688we.this.f27052d.put("RunHttp", dVar);
            C6688we.this.f27052d.put("RunLocal", fVar);
            g gVar = new g(C6688we.this.f27052d, null);
            dVar.m25303a(gVar);
            fVar.m25303a(gVar);
            if (C6688we.this.f27054f != null) {
                C6688we.this.f27054f.mo21093b(dVar);
                C6688we.this.f27054f.mo21090a(fVar);
                C6688we.this.f27054f.mo21090a(hVar);
            }
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                AbstractC6556rm.m24193a(e);
            }
            m25291a(dVar, fVar, hVar);
        }

        private c(ConfigResponseModel configResponseModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
            AdTraceModel adTraceModelM86978deepCopy = adTraceModel.m86978deepCopy();
            this.f27058a = adTraceModelM86978deepCopy;
            adTraceModelM86978deepCopy.bindInitConfigInfo(C6688we.this.f27053e);
            adTraceModelM86978deepCopy.setRequestStartTs(System.currentTimeMillis());
            this.f27059b = configResponseModel;
            this.f27060c = abstractC6138da;
            this.f27061d = (InterfaceC6571s9) C6478p.m23550a().m25701b(C6688we.this.f23200a);
        }

        /* JADX INFO: renamed from: a */
        private void m25292a(List list) {
            this.f27061d.mo23826a(EnumC6681w7.EVENT_REPORT_REQUEST_SUCCESS_CODE, this.f27058a);
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = list;
            C6688we.this.f27050b.sendMessage(messageObtain);
        }

        /* JADX INFO: renamed from: a */
        private void m25290a(EnumC6424n1 enumC6424n1) {
            this.f27058a.setRequestFailInfo(enumC6424n1);
            this.f27061d.mo23826a(EnumC6681w7.EVENT_REPORT_REQUEST_FAIL_CODE, this.f27058a);
            Message messageObtain = Message.obtain();
            messageObtain.what = 0;
            messageObtain.obj = enumC6424n1;
            C6688we.this.f27050b.sendMessage(messageObtain);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d extends e {

        /* JADX INFO: renamed from: j */
        private final CountDownLatch f27063j;

        /* JADX INFO: renamed from: k */
        private AbstractC6573sb f27064k;

        /* JADX INFO: renamed from: com.beizi.fusion.we$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6573sb {
            public a(long j) {
                super(j);
            }

            @Override // com.beizi.fusion.AbstractC6573sb
            /* JADX INFO: renamed from: b */
            public void mo23473b() {
                d.this.m25302a(EnumC6424n1.ERROR_REQUEST_TIME_OUT);
                d.this.f27064k.m24478a();
                d.this.mo25308f();
                d.this.f27063j.countDown();
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.we$d$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b extends AbstractC6772xp {
            public b(Context context) {
                super(context);
            }

            @Override // com.beizi.fusion.AbstractC6772xp
            /* JADX INFO: renamed from: a */
            public void mo19394a(AdResponseModel adResponseModel, EnumC6424n1[] enumC6424n1Arr) {
                d.this.m25295a(adResponseModel, enumC6424n1Arr[0]);
            }

            @Override // com.beizi.fusion.AbstractC6772xp
            /* JADX INFO: renamed from: b */
            public void mo19395b(InterfaceC6491pc interfaceC6491pc) {
                d.this.m25302a(EnumC6424n1.ERROR_REQUEST_FAILED);
                d.this.f27063j.countDown();
                d.this.mo25308f();
            }
        }

        public d(Context context, ConfigResponseModel configResponseModel, AdTraceModel adTraceModel, AbstractC6138da abstractC6138da, CountDownLatch countDownLatch, CountDownLatch countDownLatch2) {
            super(context, configResponseModel, adTraceModel, abstractC6138da, countDownLatch);
            this.f27063j = countDownLatch2;
            m25296a(abstractC6138da);
        }

        @Override // com.beizi.fusion.C6688we.e
        /* JADX INFO: renamed from: e */
        public boolean mo25300e() {
            return false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6688we.this.m25271a(this.f27070c)) {
                mo25308f();
                return;
            }
            if (!C6688we.this.f27053e.m24841y() || TextUtils.isEmpty(C6688we.f27049h)) {
                AbstractC6573sb abstractC6573sb = this.f27064k;
                if (abstractC6573sb != null) {
                    abstractC6573sb.m24479c();
                }
                String strM24035a = AbstractC6531qo.m24035a(C6688we.this.mo19384a(this.f27069b), C6688we.this.f27053e.m24842z());
                C6675w1 c6675w1 = new C6675w1(this.f27068a);
                c6675w1.m25140a(this.f27070c, C6688we.this.f27053e, C6688we.this.f27051c, this.f27074g.getRequestTracSessionID(), this.f27074g.getStrategyMD5());
                C6688we.this.mo19385a(strM24035a, c6675w1, new b(this.f27068a));
                return;
            }
            try {
                AdResponseModel adResponseModel = new AdResponseModel(AbstractC6495pg.m23793c(AbstractC6086be.m20132a(this.f27068a.getAssets().open(C6688we.f27049h))));
                C6688we.this.m25267a(adResponseModel);
                m25294a(adResponseModel);
                m25304a(C6688we.this.m25263a(adResponseModel, this.f27070c, this.f27074g));
                m25306c();
                mo25308f();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        /* JADX INFO: renamed from: b */
        private void m25299b(AdResponseModel adResponseModel) {
            C6211g c6211g;
            if (adResponseModel == null || adResponseModel.getExtraResponse() == null) {
                return;
            }
            ResponseExtModel extraResponse = adResponseModel.getExtraResponse();
            if (!extraResponse.isUpdateConfig() || (c6211g = (C6211g) C6239h.m21589a().m25701b(this.f27068a)) == null || c6211g.m21269c() >= extraResponse.getUpdateTime()) {
                return;
            }
            c6211g.m21273h();
        }

        /* JADX INFO: renamed from: a */
        private void m25296a(AbstractC6138da abstractC6138da) {
            if (abstractC6138da != null) {
                this.f27064k = new a(abstractC6138da.m20688h() > 0 ? abstractC6138da.m20688h() : 5000L);
            }
        }

        /* JADX INFO: renamed from: a */
        private void m25294a(AdResponseModel adResponseModel) {
            if (adResponseModel == null || adResponseModel.getExtraResponse() == null) {
                return;
            }
            this.f27074g.setSwitch4VInfo(adResponseModel.getExtraResponse().getSwitchBack());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25295a(AdResponseModel adResponseModel, EnumC6424n1 enumC6424n1) {
            if (adResponseModel != null) {
                C6688we.this.m25267a(adResponseModel);
                m25294a(adResponseModel);
                if (!this.f27075h) {
                    List listM25263a = C6688we.this.m25263a(adResponseModel, this.f27070c, this.f27074g);
                    if (listM25263a != null && !listM25263a.isEmpty()) {
                        m25304a(listM25263a);
                        m25306c();
                    }
                } else {
                    C5986a c5986a = (C5986a) C6071b.m20058a().m25701b(this.f27068a);
                    if (c5986a != null) {
                        c5986a.m19375a(this.f27070c.m20687g(), adResponseModel);
                    }
                }
            } else {
                m25302a(enumC6424n1);
            }
            mo25308f();
            m25299b(adResponseModel);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static abstract class e implements Runnable {

        /* JADX INFO: renamed from: a */
        protected Context f27068a;

        /* JADX INFO: renamed from: b */
        protected ConfigResponseModel f27069b;

        /* JADX INFO: renamed from: c */
        protected AbstractC6138da f27070c;

        /* JADX INFO: renamed from: d */
        protected CountDownLatch f27071d;

        /* JADX INFO: renamed from: e */
        private g f27072e;

        /* JADX INFO: renamed from: f */
        private Object f27073f;

        /* JADX INFO: renamed from: g */
        protected AdTraceModel f27074g;

        /* JADX INFO: renamed from: h */
        protected volatile boolean f27075h = false;

        /* JADX INFO: renamed from: i */
        private EnumC6424n1 f27076i;

        public e(Context context, ConfigResponseModel configResponseModel, AdTraceModel adTraceModel, AbstractC6138da abstractC6138da, CountDownLatch countDownLatch) {
            this.f27068a = context;
            this.f27069b = configResponseModel;
            this.f27074g = adTraceModel;
            this.f27070c = abstractC6138da;
            this.f27071d = countDownLatch;
        }

        /* JADX INFO: renamed from: a */
        public void m25303a(g gVar) {
            this.f27072e = gVar;
        }

        /* JADX INFO: renamed from: b */
        public Object m25305b() {
            return this.f27073f;
        }

        /* JADX INFO: renamed from: c */
        public void m25306c() {
            if (this.f27072e != null) {
                this.f27072e.m25314a(mo25300e() ? "RunHttp" : "RunLocal");
            }
        }

        /* JADX INFO: renamed from: d */
        public synchronized void mo25307d() {
            this.f27075h = true;
            mo25308f();
        }

        /* JADX INFO: renamed from: e */
        public abstract boolean mo25300e();

        /* JADX INFO: renamed from: f */
        public void mo25308f() {
            CountDownLatch countDownLatch = this.f27071d;
            if (countDownLatch != null) {
                countDownLatch.countDown();
                this.f27071d = null;
            }
        }

        /* JADX INFO: renamed from: a */
        public synchronized void m25304a(Object obj) {
            if (this.f27075h) {
                return;
            }
            this.f27073f = obj;
        }

        /* JADX INFO: renamed from: a */
        public void m25302a(EnumC6424n1 enumC6424n1) {
            this.f27076i = enumC6424n1;
        }

        /* JADX INFO: renamed from: a */
        public EnumC6424n1 m25301a() {
            return this.f27076i;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f extends e {

        /* JADX INFO: renamed from: j */
        private final CountDownLatch f27077j;

        /* JADX INFO: renamed from: k */
        private final AdCacheModel f27078k;

        /* JADX INFO: renamed from: l */
        private final C5986a f27079l;

        /* JADX INFO: renamed from: m */
        private List f27080m;

        public f(Context context, ConfigResponseModel configResponseModel, AdTraceModel adTraceModel, AbstractC6138da abstractC6138da, CountDownLatch countDownLatch, CountDownLatch countDownLatch2) {
            super(context, configResponseModel, adTraceModel, abstractC6138da, countDownLatch);
            this.f27077j = countDownLatch2;
            this.f27078k = C6688we.this.m25274b(configResponseModel);
            this.f27079l = (C5986a) C6071b.m20058a().m25701b(this.f27068a);
        }

        /* JADX INFO: renamed from: g */
        private long m25311g() {
            long localWaitTime = this.f27078k.getLocalWaitTime();
            long jM20688h = this.f27070c.m20688h() - this.f27078k.getAdvanceTime();
            if (jM20688h > 0 && localWaitTime >= 0) {
                localWaitTime = Math.min(localWaitTime, jM20688h);
            }
            if (localWaitTime < 200) {
                return 0L;
            }
            return localWaitTime;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public void m25312h() {
            this.f27079l.m19376a(this.f27080m);
        }

        @Override // com.beizi.fusion.C6688we.e
        /* JADX INFO: renamed from: d */
        public synchronized void mo25307d() {
            m25304a((Object) null);
            super.mo25307d();
            this.f27077j.countDown();
        }

        @Override // com.beizi.fusion.C6688we.e
        /* JADX INFO: renamed from: e */
        public boolean mo25300e() {
            return true;
        }

        @Override // com.beizi.fusion.C6688we.e
        /* JADX INFO: renamed from: f */
        public void mo25308f() {
            super.mo25308f();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6688we.this.m25271a(this.f27070c)) {
                mo25308f();
                return;
            }
            if (!C6688we.this.m25270a(this.f27078k)) {
                mo25308f();
                return;
            }
            long jM25311g = m25311g();
            if (jM25311g > 0) {
                try {
                    this.f27077j.await(jM25311g, TimeUnit.MILLISECONDS);
                } catch (InterruptedException unused) {
                }
            }
            if (!this.f27075h) {
                List listM19374a = this.f27079l.m19374a(this.f27070c);
                this.f27080m = listM19374a;
                List listM25266a = C6688we.this.m25266a(m25309a(listM19374a), this.f27070c, this.f27074g);
                if (listM25266a != null && !listM25266a.isEmpty()) {
                    m25304a((Object) listM25266a);
                    m25306c();
                }
            }
            mo25308f();
        }

        /* JADX INFO: renamed from: a */
        private List m25309a(List list) {
            JSONObject jSONObjectM23793c;
            if (list == null || list.isEmpty()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AdvertCacheDBModel advertCacheDBModel = (AdvertCacheDBModel) it.next();
                if (advertCacheDBModel != null && !TextUtils.isEmpty(advertCacheDBModel.getCacheData()) && (jSONObjectM23793c = AbstractC6495pg.m23793c(advertCacheDBModel.getCacheData())) != null) {
                    AdItemModel adItemModel = new AdItemModel(jSONObjectM23793c);
                    if (!adItemModel.hasParseException()) {
                        arrayList.add(adItemModel);
                    }
                }
            }
            return arrayList;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class g {

        /* JADX INFO: renamed from: a */
        private final Object f27082a;

        /* JADX INFO: renamed from: b */
        private final Map f27083b;

        public /* synthetic */ g(Map map, a aVar) {
            this(map);
        }

        private g(Map map) {
            this.f27082a = new Object();
            this.f27083b = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25314a(String str) {
            e eVar;
            synchronized (this.f27082a) {
                try {
                    Map map = this.f27083b;
                    if (map != null && (eVar = (e) map.get(str)) != null) {
                        eVar.mo25307d();
                        this.f27083b.clear();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.we$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class h extends e {
        public h(Context context, ConfigResponseModel configResponseModel, AdTraceModel adTraceModel, AbstractC6138da abstractC6138da, CountDownLatch countDownLatch) {
            super(context, configResponseModel, adTraceModel, abstractC6138da, countDownLatch);
        }

        /* JADX INFO: renamed from: a */
        private boolean m25315a(AdResponseModel adResponseModel) {
            EnumC6127d enumC6127dM20682b;
            if (adResponseModel != null) {
                S2SAdVerifyModel s2SAdVerify = adResponseModel.getS2SAdVerify();
                String strM20510b = null;
                String s2sAdType = s2SAdVerify != null ? s2SAdVerify.getS2sAdType() : null;
                AbstractC6138da abstractC6138da = this.f27070c;
                if (abstractC6138da != null && (enumC6127dM20682b = abstractC6138da.m20682b()) != null) {
                    strM20510b = enumC6127dM20682b.m20510b();
                }
                if (!TextUtils.isEmpty(s2sAdType) && !TextUtils.isEmpty(strM20510b) && s2sAdType != null && s2sAdType.equals(strM20510b)) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.beizi.fusion.C6688we.e
        /* JADX INFO: renamed from: e */
        public boolean mo25300e() {
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            C6473om c6473omM20686f = this.f27070c.m20686f();
            if (c6473omM20686f != null) {
                AdResponseModel adResponseModelM23540b = c6473omM20686f.m23540b();
                if (adResponseModelM23540b.hasParseException()) {
                    m25302a(EnumC6424n1.ERROR_RESPONSE_PARSE_FAILED);
                } else if (m25315a(adResponseModelM23540b)) {
                    List listM25263a = C6688we.this.m25263a(adResponseModelM23540b, this.f27070c, this.f27074g);
                    if (listM25263a == null || listM25263a.isEmpty()) {
                        m25302a(EnumC6424n1.ERROR_NO_FILL);
                    } else {
                        m25304a(listM25263a);
                    }
                } else {
                    m25302a(EnumC6424n1.ERROR_S2S_EXPRESS_TYPE_ERROR);
                }
            }
            mo25308f();
        }
    }

    public C6688we(Context context, EnumC6127d enumC6127d) {
        super(context);
        this.f27050b = new b(context, null);
        this.f27052d = new ArrayMap();
        this.f27051c = enumC6127d;
        this.f27054f = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f23200a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public AdCacheModel m25274b(ConfigResponseModel configResponseModel) {
        StrategyModel strategyModel;
        if (configResponseModel == null || (strategyModel = (StrategyModel) AbstractC6356l5.m22695a(configResponseModel.getStrategyList(), this.f27055g.m20687g(), new a())) == null) {
            return null;
        }
        return strategyModel.getAdCache();
    }

    @Override // com.beizi.fusion.InterfaceC6278ia
    /* JADX INFO: renamed from: a */
    public void mo22091a(InterfaceC6602tc interfaceC6602tc) {
        this.f27050b.m25288a(interfaceC6602tc);
    }

    @Override // com.beizi.fusion.InterfaceC6278ia
    /* JADX INFO: renamed from: a */
    public void mo22092a(C6645v c6645v, ConfigResponseModel configResponseModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        this.f27053e = c6645v;
        this.f27055g = abstractC6138da;
        c cVar = new c(this, configResponseModel, abstractC6138da, adTraceModel, null);
        InterfaceC6251hb interfaceC6251hb = this.f27054f;
        if (interfaceC6251hb != null) {
            interfaceC6251hb.mo21098f(cVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m25271a(AbstractC6138da abstractC6138da) {
        return (abstractC6138da == null || abstractC6138da.m20686f() == null) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    private List m25278b(List list, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AdItemModel adItemModel = (AdItemModel) it.next();
            AdTraceModel adTraceModelM86978deepCopy = adTraceModel.m86978deepCopy();
            adTraceModelM86978deepCopy.bindBidModelInfo(adItemModel);
            arrayList.add(InterfaceC6603td.a.m24636a(this.f23200a, adItemModel, abstractC6138da, adTraceModelM86978deepCopy));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25267a(AdResponseModel adResponseModel) {
        C6507q0 c6507q0;
        if (adResponseModel == null || adResponseModel.getExtraResponse() == null || (c6507q0 = (C6507q0) C6534r0.m24054a().m25701b(this.f23200a)) == null) {
            return;
        }
        c6507q0.m23838a(adResponseModel.getExtraResponse().getBlackList());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List m25263a(AdResponseModel adResponseModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        return m25266a(m25277b(adResponseModel), abstractC6138da, adTraceModel);
    }

    /* JADX INFO: renamed from: b */
    private List m25277b(AdResponseModel adResponseModel) {
        if (adResponseModel != null) {
            return adResponseModel.getAdItemList();
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public List m25266a(List list, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        return m25278b(list, abstractC6138da, adTraceModel);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public boolean m25270a(AdCacheModel adCacheModel) {
        return adCacheModel != null && adCacheModel.getEnable() == 1;
    }
}
