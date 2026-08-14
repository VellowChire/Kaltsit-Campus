package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.common.analyse.model.IBaseEventReportModel;
import com.beizi.fusion.asnp.common.analyse.model.IStringEventEnum;

/* JADX INFO: renamed from: com.beizi.fusion.dm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6150dm extends IBaseEventReportModel {

    /* JADX INFO: renamed from: a */
    private f f23613a;

    /* JADX INFO: renamed from: b */
    private b f23614b;

    /* JADX INFO: renamed from: c */
    private i f23615c;

    /* JADX INFO: renamed from: d */
    private d f23616d;

    /* JADX INFO: renamed from: e */
    private h f23617e;

    /* JADX INFO: renamed from: f */
    private a f23618f;

    /* JADX INFO: renamed from: g */
    private g f23619g;

    /* JADX INFO: renamed from: h */
    private c f23620h;

    /* JADX INFO: renamed from: i */
    private final String f23621i;

    /* JADX INFO: renamed from: j */
    private final String f23622j;

    /* JADX INFO: renamed from: k */
    private final String f23623k;

    /* JADX INFO: renamed from: l */
    private final String f23624l;

    /* JADX INFO: renamed from: m */
    private final String f23625m;

    /* JADX INFO: renamed from: n */
    private final String f23626n;

    /* JADX INFO: renamed from: com.beizi.fusion.dm$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class b extends AbstractC6684wa {

        /* JADX INFO: renamed from: a */
        private final String f23650a;

        /* JADX INFO: renamed from: b */
        private final String f23651b;

        /* JADX INFO: renamed from: c */
        private final String f23652c;

        /* JADX INFO: renamed from: d */
        private final String f23653d;

        /* JADX INFO: renamed from: e */
        private final String f23654e;

        public b(Context context) {
            this.f23650a = AbstractC6008al.m19542d(context);
            this.f23651b = AbstractC6008al.m19540c(context);
            this.f23652c = context.getPackageName();
            this.f23653d = AbstractC6008al.m19536a(context) + "";
            this.f23654e = AbstractC6008al.m19538b(context) + "";
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class c extends AbstractC6684wa {

        /* JADX INFO: renamed from: a */
        private final String f23655a;

        public c(String str) {
            this.f23655a = str;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class d extends AbstractC6684wa {

        /* JADX INFO: renamed from: a */
        private final String f23656a;

        /* JADX INFO: renamed from: c */
        private final String f23658c = AbstractC6379m0.m22881d();

        /* JADX INFO: renamed from: d */
        private final String f23659d = AbstractC6379m0.m22880c();

        /* JADX INFO: renamed from: b */
        private final String f23657b = AbstractC6379m0.m22877a();

        /* JADX INFO: renamed from: e */
        private final String f23660e = AbstractC6379m0.m22879b();

        /* JADX INFO: renamed from: f */
        private final String f23661f = AbstractC6379m0.m22882e();

        /* JADX INFO: renamed from: g */
        private final String f23662g = AbstractC6379m0.m22883f();

        /* JADX INFO: renamed from: h */
        private final String f23663h = AbstractC6379m0.m22877a();

        public d(Context context) {
            this.f23656a = AbstractC6379m0.m22878a(context);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class e extends AbstractC6684wa {
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class f extends AbstractC6684wa {

        /* JADX INFO: renamed from: a */
        private final String f23664a;

        /* JADX INFO: renamed from: b */
        private final String f23665b;

        /* JADX INFO: renamed from: c */
        private final String f23666c;

        /* JADX INFO: renamed from: d */
        private final String f23667d;

        /* JADX INFO: renamed from: e */
        private final String f23668e;

        /* JADX INFO: renamed from: f */
        private final String f23669f;

        /* JADX INFO: renamed from: g */
        private final String f23670g;

        /* JADX INFO: renamed from: h */
        private final String f23671h;

        /* JADX INFO: renamed from: i */
        private final String f23672i;

        /* JADX INFO: renamed from: j */
        private final String f23673j;

        /* JADX INFO: renamed from: k */
        private final String f23674k;

        /* JADX INFO: renamed from: l */
        private final String f23675l;

        /* JADX INFO: renamed from: m */
        private final String f23676m;

        /* JADX INFO: renamed from: n */
        private final String f23677n;

        /* JADX INFO: renamed from: o */
        private final String f23678o;

        /* JADX INFO: renamed from: p */
        private final String f23679p;

        /* JADX INFO: renamed from: q */
        private final String f23680q;

        /* JADX INFO: renamed from: r */
        private final String f23681r;

        /* JADX INFO: renamed from: s */
        private final String f23682s;

        /* JADX INFO: renamed from: t */
        private final String f23683t;

        /* JADX INFO: renamed from: u */
        private final String f23684u;

        /* JADX INFO: renamed from: v */
        private final String f23685v;

        /* JADX INFO: renamed from: w */
        private final String f23686w;

        /* JADX INFO: renamed from: x */
        private final String f23687x;

        /* JADX INFO: renamed from: y */
        private final String f23688y;

        /* JADX INFO: renamed from: z */
        private final String f23689z;

        public f(InterfaceC5999ac interfaceC5999ac) {
            this.f23664a = interfaceC5999ac.getOAID();
            this.f23665b = interfaceC5999ac.mo19500m();
            this.f23666c = interfaceC5999ac.getOAID();
            this.f23667d = interfaceC5999ac.mo19500m();
            this.f23668e = interfaceC5999ac.mo19489b();
            this.f23669f = interfaceC5999ac.mo19512y() + "";
            this.f23670g = interfaceC5999ac.mo19492e();
            this.f23671h = interfaceC5999ac.mo19495h();
            this.f23672i = interfaceC5999ac.mo19494g();
            this.f23673j = interfaceC5999ac.mo19501n();
            this.f23674k = interfaceC5999ac.mo19499l();
            this.f23675l = interfaceC5999ac.mo19503p() + "";
            this.f23676m = interfaceC5999ac.mo19509v() + "";
            this.f23677n = interfaceC5999ac.mo19496i() + "";
            this.f23678o = interfaceC5999ac.mo19490c() + "";
            this.f23679p = interfaceC5999ac.mo19481B() + "";
            this.f23680q = interfaceC5999ac.mo19497j();
            this.f23681r = interfaceC5999ac.mo19491d();
            this.f23682s = interfaceC5999ac.mo19485F();
            this.f23683t = interfaceC5999ac.mo19483D();
            this.f23684u = interfaceC5999ac.mo19506s();
            this.f23685v = interfaceC5999ac.mo19504q();
            this.f23686w = interfaceC5999ac.mo19480A();
            this.f23687x = interfaceC5999ac.mo19505r();
            this.f23688y = interfaceC5999ac.mo19486a() + "";
            this.f23689z = interfaceC5999ac.mo19484E();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class g extends AbstractC6684wa implements InterfaceC6657vb {

        /* JADX INFO: renamed from: a */
        private final String f23690a;

        /* JADX INFO: renamed from: b */
        private final String f23691b;

        /* JADX INFO: renamed from: c */
        private String f23692c;

        /* JADX INFO: renamed from: d */
        private final String f23693d;

        /* JADX INFO: renamed from: e */
        private final String f23694e;

        public g(ConfigResponseModel configResponseModel) {
            this.f23690a = configResponseModel.getUpdateMD5();
            this.f23691b = configResponseModel.getRequestUrlMD5();
            this.f23693d = "";
            this.f23694e = configResponseModel.getStatisticsMD5();
        }

        /* JADX INFO: renamed from: a */
        public g m20779a() {
            return new g(this);
        }

        /* JADX INFO: renamed from: a */
        public void m20780a(String str) {
            this.f23692c = str;
        }

        private g(g gVar) {
            this.f23690a = gVar.f23690a;
            this.f23691b = gVar.f23691b;
            this.f23692c = gVar.f23692c;
            this.f23693d = gVar.f23693d;
            this.f23694e = gVar.f23694e;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$h */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class h extends AbstractC6684wa implements InterfaceC6657vb {

        /* JADX INFO: renamed from: a */
        private final String f23695a;

        /* JADX INFO: renamed from: b */
        private final String f23696b;

        public h(String str, String str2) {
            this.f23695a = str;
            this.f23696b = str2;
        }

        /* JADX INFO: renamed from: a */
        public h m20781a() {
            return new h(this.f23695a, this.f23696b);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$i */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class i extends AbstractC6684wa {

        /* JADX INFO: renamed from: a */
        private final String f23697a;

        /* JADX INFO: renamed from: b */
        private final String f23698b;

        /* JADX INFO: renamed from: c */
        private final String f23699c;

        /* JADX INFO: renamed from: d */
        private final String f23700d;

        /* JADX INFO: renamed from: e */
        private final String f23701e;

        /* JADX INFO: renamed from: f */
        private final String f23702f;

        public i(C6645v c6645v) {
            this.f23697a = c6645v.m24839w();
            boolean zM24821d = c6645v.m24821d();
            this.f23698b = c6645v.m24830m();
            this.f23699c = c6645v.m24828k();
            this.f23700d = (zM24821d ? 1 : 0) + "";
            this.f23701e = m20782a(c6645v);
            this.f23702f = c6645v.m24822e();
        }

        /* JADX INFO: renamed from: a */
        public String m20782a(C6645v c6645v) {
            return AbstractC6495pg.m23773a(c6645v.m24836s());
        }
    }

    public C6150dm(IStringEventEnum iStringEventEnum) {
        super(iStringEventEnum);
        this.f23623k = "";
        this.f23624l = getEventCode();
        this.f23625m = "NSDK";
        String str = System.currentTimeMillis() + "";
        this.f23621i = str;
        this.f23626n = str;
        this.f23622j = AbstractC6530qn.m24026c();
    }

    /* JADX INFO: renamed from: a */
    public void m20773a(e eVar) {
    }

    /* JADX INFO: renamed from: a */
    public void m20774a(f fVar) {
        this.f23613a = fVar;
    }

    /* JADX INFO: renamed from: a */
    public void m20770a(b bVar) {
        this.f23614b = bVar;
    }

    @Override // com.beizi.fusion.asnp.common.analyse.model.IBaseEventReportModel
    public C6150dm deepCopy() {
        C6150dm c6150dm = new C6150dm(this.event);
        f fVar = this.f23613a;
        if (fVar != null) {
            c6150dm.f23613a = fVar;
        }
        b bVar = this.f23614b;
        if (bVar != null) {
            c6150dm.f23614b = bVar;
        }
        i iVar = this.f23615c;
        if (iVar != null) {
            c6150dm.f23615c = iVar;
        }
        d dVar = this.f23616d;
        if (dVar != null) {
            c6150dm.f23616d = dVar;
        }
        h hVar = this.f23617e;
        if (hVar != null) {
            c6150dm.f23617e = hVar.m20781a();
        }
        a aVar = this.f23618f;
        if (aVar != null) {
            c6150dm.f23618f = aVar.m20778a();
        }
        g gVar = this.f23619g;
        if (gVar != null) {
            c6150dm.f23619g = gVar.m20779a();
        }
        c cVar = this.f23620h;
        if (cVar != null) {
            c6150dm.f23620h = cVar;
        }
        return c6150dm;
    }

    /* JADX INFO: renamed from: a */
    public void m20777a(i iVar) {
        this.f23615c = iVar;
    }

    /* JADX INFO: renamed from: a */
    public void m20772a(d dVar) {
        this.f23616d = dVar;
    }

    /* JADX INFO: renamed from: a */
    public void m20776a(h hVar) {
        this.f23617e = hVar;
    }

    /* JADX INFO: renamed from: a */
    public void m20769a(a aVar) {
        this.f23618f = aVar;
    }

    /* JADX INFO: renamed from: a */
    public void m20775a(g gVar) {
        this.f23619g = gVar;
    }

    /* JADX INFO: renamed from: a */
    public void m20771a(c cVar) {
        this.f23620h = cVar;
    }

    /* JADX INFO: renamed from: com.beizi.fusion.dm$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static final class a extends AbstractC6684wa implements InterfaceC6657vb {

        /* JADX INFO: renamed from: a */
        private final String f23627a;

        /* JADX INFO: renamed from: b */
        private final String f23628b;

        /* JADX INFO: renamed from: c */
        private final String f23629c;

        /* JADX INFO: renamed from: d */
        private final String f23630d;

        /* JADX INFO: renamed from: e */
        private final String f23631e;

        /* JADX INFO: renamed from: f */
        private final String f23632f;

        /* JADX INFO: renamed from: g */
        private final String f23633g;

        /* JADX INFO: renamed from: h */
        private final String f23634h;

        /* JADX INFO: renamed from: i */
        private final String f23635i;

        /* JADX INFO: renamed from: j */
        private final String f23636j;

        /* JADX INFO: renamed from: k */
        private final String f23637k;

        /* JADX INFO: renamed from: l */
        private final String f23638l;

        /* JADX INFO: renamed from: m */
        private final String f23639m;

        /* JADX INFO: renamed from: n */
        private final String f23640n;

        /* JADX INFO: renamed from: o */
        private final String f23641o;

        /* JADX INFO: renamed from: p */
        private final String f23642p;

        /* JADX INFO: renamed from: q */
        private final String f23643q;

        /* JADX INFO: renamed from: r */
        private final String f23644r;

        /* JADX INFO: renamed from: s */
        private final String f23645s;

        /* JADX INFO: renamed from: t */
        private final String f23646t;

        /* JADX INFO: renamed from: u */
        private final String f23647u;

        /* JADX INFO: renamed from: v */
        private final String f23648v;

        /* JADX INFO: renamed from: w */
        private final String f23649w;

        public a(AdTraceModel adTraceModel) {
            String str;
            String str2;
            this.f23649w = adTraceModel.getComplain();
            this.f23648v = adTraceModel.getCreateID();
            this.f23647u = adTraceModel.getRequestCount() + "";
            this.f23646t = adTraceModel.getPrice() + "";
            this.f23645s = adTraceModel.getWinPrice();
            this.f23644r = adTraceModel.getBidResult();
            this.f23643q = adTraceModel.getCurrency();
            this.f23642p = adTraceModel.getAdType().m20511c();
            this.f23641o = adTraceModel.getMaxTimeout() + "";
            this.f23640n = adTraceModel.getMaterialID();
            this.f23639m = adTraceModel.getOrderID();
            this.f23638l = adTraceModel.getErrorMessage();
            if (adTraceModel.getErrorCode() != -1) {
                str = adTraceModel.getErrorCode() + "";
            } else {
                str = "";
            }
            this.f23637k = str;
            if (adTraceModel.getInteractiveType() == -1) {
                str2 = "";
            } else {
                str2 = adTraceModel.getInteractiveType() + "";
            }
            this.f23636j = str2;
            this.f23635i = adTraceModel.getInteractionID();
            this.f23634h = adTraceModel.getSchemeID();
            this.f23633g = adTraceModel.getPrice() + "";
            this.f23632f = adTraceModel.getDspID();
            this.f23631e = adTraceModel.getAdType().m20511c();
            this.f23630d = adTraceModel.getSpaceID();
            this.f23629c = adTraceModel.getCurrentTripTime() + "";
            this.f23627a = adTraceModel.getRequestTracSessionID();
            this.f23628b = adTraceModel.getCacheRequestTraceSessionID();
        }

        /* JADX INFO: renamed from: a */
        public a m20778a() {
            return new a(this);
        }

        private a(a aVar) {
            this.f23627a = aVar.f23627a;
            this.f23628b = aVar.f23628b;
            this.f23629c = aVar.f23629c;
            this.f23630d = aVar.f23630d;
            this.f23631e = aVar.f23631e;
            this.f23632f = aVar.f23632f;
            this.f23633g = aVar.f23633g;
            this.f23634h = aVar.f23634h;
            this.f23635i = aVar.f23635i;
            this.f23636j = aVar.f23636j;
            this.f23637k = aVar.f23637k;
            this.f23638l = aVar.f23638l;
            this.f23639m = aVar.f23639m;
            this.f23640n = aVar.f23640n;
            this.f23641o = aVar.f23641o;
            this.f23642p = aVar.f23642p;
            this.f23643q = aVar.f23643q;
            this.f23644r = aVar.f23644r;
            this.f23645s = aVar.f23645s;
            this.f23646t = aVar.f23646t;
            this.f23647u = aVar.f23647u;
            this.f23648v = aVar.f23648v;
            this.f23649w = aVar.f23649w;
        }
    }
}
