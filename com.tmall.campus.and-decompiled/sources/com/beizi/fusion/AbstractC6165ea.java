package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.StrategyModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.strategy.filter.StrategyFilterModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.ea */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6165ea {

    /* JADX INFO: renamed from: a */
    protected final EnumC6127d f23815a;

    /* JADX INFO: renamed from: b */
    protected Context f23816b;

    /* JADX INFO: renamed from: c */
    protected AbstractC6138da f23817c;

    /* JADX INFO: renamed from: d */
    protected boolean f23818d = false;

    /* JADX INFO: renamed from: e */
    protected C5986a f23819e;

    /* JADX INFO: renamed from: f */
    private final c f23820f;

    /* JADX INFO: renamed from: g */
    private final C6375lo f23821g;

    /* JADX INFO: renamed from: h */
    private final C6347ko f23822h;

    /* JADX INFO: renamed from: i */
    private final C6403mo f23823i;

    /* JADX INFO: renamed from: j */
    private ConfigResponseModel f23824j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC6278ia f23825k;

    /* JADX INFO: renamed from: l */
    private boolean f23826l;

    /* JADX INFO: renamed from: m */
    private String f23827m;

    /* JADX INFO: renamed from: n */
    private Map f23828n;

    /* JADX INFO: renamed from: com.beizi.fusion.ea$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements InterfaceC6545rb {
        public a() {
        }

        @Override // com.beizi.fusion.InterfaceC6545rb
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public boolean fetch(StrategyModel strategyModel, String str) {
            return str.equals(strategyModel.getSpaceID());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ea$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {
        /* JADX INFO: renamed from: a */
        public static AbstractC6165ea m21032a(EnumC6127d enumC6127d, Context context, AbstractC6138da abstractC6138da) {
            return (enumC6127d == EnumC6127d.BANNER || enumC6127d == EnumC6127d.NATIVE) ? new C6369li(context, abstractC6138da, enumC6127d) : enumC6127d == EnumC6127d.UNIFIED ? new C6376lp(context, abstractC6138da, enumC6127d) : enumC6127d == EnumC6127d.VIDEO ? new C6262hm(context, abstractC6138da, enumC6127d) : new C6285ii(context, abstractC6138da, enumC6127d);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.ea$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6602tc {

        /* JADX INFO: renamed from: a */
        private InterfaceC6222ga f23830a;

        public /* synthetic */ c(AbstractC6165ea abstractC6165ea, a aVar) {
            this();
        }

        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m21035a(InterfaceC6222ga interfaceC6222ga) {
            this.f23830a = interfaceC6222ga;
        }

        @Override // com.beizi.fusion.InterfaceC6602tc
        /* JADX INFO: renamed from: a */
        public void mo21037a(List list) {
            AbstractC6165ea.this.f23826l = false;
            AbstractC6165ea.this.mo20643a(list);
        }

        @Override // com.beizi.fusion.InterfaceC6602tc
        /* JADX INFO: renamed from: a */
        public void mo21036a(EnumC6424n1 enumC6424n1) {
            if (enumC6424n1 != EnumC6424n1.ERROR_AD_REQUESTING) {
                AbstractC6165ea.this.f23826l = false;
            }
            InterfaceC6222ga interfaceC6222ga = this.f23830a;
            if (interfaceC6222ga != null) {
                interfaceC6222ga.mo21478a(enumC6424n1.m23155b(), enumC6424n1.m23156c());
            }
        }
    }

    public AbstractC6165ea(Context context, AbstractC6138da abstractC6138da, EnumC6127d enumC6127d) {
        this.f23817c = abstractC6138da;
        this.f23815a = enumC6127d;
        this.f23816b = context;
        this.f23821g = new C6375lo(context, abstractC6138da.m20687g());
        C6347ko c6347ko = new C6347ko();
        this.f23822h = c6347ko;
        this.f23823i = new C6403mo(context);
        c6347ko.m22617a(this.f23817c.m20688h());
        this.f23819e = (C5986a) C6071b.m20058a().m25701b(this.f23816b);
        this.f23825k = new C6688we(this.f23816b, enumC6127d);
        this.f23820f = new c(this, null);
    }

    /* JADX INFO: renamed from: e */
    private boolean m21023e() {
        Context context = this.f23816b;
        AbstractC6138da abstractC6138da = this.f23817c;
        return AbstractC6651v5.m24954a(context, abstractC6138da, m21016a(abstractC6138da.m20687g()));
    }

    /* JADX INFO: renamed from: g */
    private boolean m21024g() {
        return this.f23824j != null;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo20643a(List list);

    /* JADX INFO: renamed from: b */
    public boolean m21026b() {
        C6403mo c6403mo;
        long jRandom = (long) ((Math.random() * 100.0d) + 1.0d);
        if (this.f23815a != EnumC6127d.INTERSTITIAL || (c6403mo = this.f23823i) == null) {
            return false;
        }
        c6403mo.m23141b(jRandom);
        StrategyFilterModel strategyFilterModelM21016a = m21016a(this.f23817c.m20687g());
        if (strategyFilterModelM21016a != null) {
            return this.f23823i.m23140a(strategyFilterModelM21016a);
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC6222ga m21027c() {
        return this.f23820f.f23830a;
    }

    /* JADX INFO: renamed from: d */
    public Map m21028d() {
        return this.f23828n;
    }

    /* JADX INFO: renamed from: f */
    public boolean m21029f() {
        return this.f23818d;
    }

    /* JADX INFO: renamed from: h */
    public void m21030h() {
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f23816b);
        m21019a(c6211g != null ? c6211g.m21260a() : null);
        AbstractC6138da abstractC6138da = this.f23817c;
        if (abstractC6138da == null) {
            m21018a(EnumC6424n1.ERROR_INVALID_CONFIG);
            return;
        }
        if (TextUtils.isEmpty(abstractC6138da.m20687g())) {
            m21018a(EnumC6424n1.ERROR_INVALID_SPACE_ID);
            return;
        }
        if (this.f23826l) {
            m21018a(EnumC6424n1.ERROR_AD_REQUESTING);
            return;
        }
        if (c6211g == null) {
            AbstractC6556rm.m24195b("IBaseAdController", "unexpected error config cache is null...");
            m21018a(EnumC6424n1.ERROR_SDK_NOT_INIT);
            return;
        }
        ConfigResponseModel configResponseModelM21258a = c6211g.m21258a(true);
        this.f23824j = configResponseModelM21258a;
        if (configResponseModelM21258a == null) {
            AbstractC6556rm.m24195b("IBaseAdController", "unexpected error config copy is null...");
            m21018a(EnumC6424n1.ERROR_SDK_NOT_INIT);
            return;
        }
        AdTraceModel adTraceModelM21017a = m21017a(this.f23817c);
        if (adTraceModelM21017a == null) {
            m21018a(EnumC6424n1.ERROR_S2S_VERIFICATION_FAILED);
            return;
        }
        this.f23827m = adTraceModelM21017a.getRequestTracSessionID();
        this.f23828n = adTraceModelM21017a.getSwitch4VInfo();
        adTraceModelM21017a.setStrategyMD5(this.f23824j.getStrategyMD5(this.f23817c.m20687g()));
        ((InterfaceC6571s9) C6478p.m23550a().m25701b(this.f23816b)).mo23826a(EnumC6681w7.EVENT_REPORT_LOAD_CODE, adTraceModelM21017a);
        if (!m21024g()) {
            m21018a(EnumC6424n1.ERROR_SDK_NOT_INIT);
            return;
        }
        if (m21021a()) {
            m21018a(EnumC6424n1.ERROR_REQUEST_TOO_OFTEN);
            return;
        }
        if (m21023e()) {
            m21018a(EnumC6424n1.ERROR_AD_BEING_COMPLAINED);
        } else if (m21026b()) {
            m21018a(EnumC6424n1.ERROR_UNITE_CONTROL);
        } else {
            m21020a(c6211g.m21260a(), adTraceModelM21017a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo20641a(InterfaceC6222ga interfaceC6222ga) {
        this.f23820f.m21035a(interfaceC6222ga);
        InterfaceC6278ia interfaceC6278ia = this.f23825k;
        if (interfaceC6278ia != null) {
            interfaceC6278ia.mo22091a(this.f23820f);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21019a(C6645v c6645v) {
        if (c6645v == null || !c6645v.m24821d()) {
            return;
        }
        AbstractC6556rm.m24192a("IBaseAdController", "允许使用个性化推荐, 初始化OAID...");
        C6822zj.m26330a().m26340d(this.f23816b);
    }

    /* JADX INFO: renamed from: a */
    private AdTraceModel m21017a(AbstractC6138da abstractC6138da) {
        AdTraceModel adTraceModel = new AdTraceModel(abstractC6138da);
        C6473om c6473omM20686f = abstractC6138da.m20686f();
        if (c6473omM20686f == null) {
            return adTraceModel;
        }
        c6473omM20686f.m23539a(this.f23816b);
        String strM23541c = c6473omM20686f.m23541c();
        if (!c6473omM20686f.m23538a().equals(abstractC6138da.m20687g()) || TextUtils.isEmpty(strM23541c)) {
            return null;
        }
        adTraceModel.updateS2SRequestSerialID(strM23541c);
        return adTraceModel;
    }

    /* JADX INFO: renamed from: a */
    private void m21020a(C6645v c6645v, AdTraceModel adTraceModel) {
        AbstractC6138da abstractC6138da;
        InterfaceC6278ia interfaceC6278ia = this.f23825k;
        if (interfaceC6278ia != null && (abstractC6138da = this.f23817c) != null) {
            this.f23818d = false;
            this.f23826l = true;
            interfaceC6278ia.mo22092a(c6645v, this.f23824j, abstractC6138da, adTraceModel);
        } else {
            AbstractC6556rm.m24195b("IBaseAdController", "unexpected error iAdRouter or mAdConfig is null...");
            m21018a(EnumC6424n1.ERROR_UNEXPECTED);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m21018a(EnumC6424n1 enumC6424n1) {
        c cVar = this.f23820f;
        if (cVar != null) {
            cVar.mo21036a(enumC6424n1);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m21021a() {
        if (this.f23824j == null) {
            return false;
        }
        StrategyFilterModel strategyFilterModelM21016a = m21016a(this.f23817c.m20687g());
        return this.f23821g.m22872a(strategyFilterModelM21016a) || this.f23822h.m22618a(strategyFilterModelM21016a);
    }

    /* JADX INFO: renamed from: a */
    public void m21025a(long j) {
        C6403mo c6403mo = this.f23823i;
        if (c6403mo != null) {
            c6403mo.m23139a(j);
        }
    }

    /* JADX INFO: renamed from: a */
    private StrategyFilterModel m21016a(String str) {
        StrategyModel strategyModel;
        if (this.f23824j == null || TextUtils.isEmpty(str) || (strategyModel = (StrategyModel) AbstractC6356l5.m22695a(this.f23824j.getStrategyList(), str, new a())) == null) {
            return null;
        }
        return strategyModel.getFilter();
    }
}
