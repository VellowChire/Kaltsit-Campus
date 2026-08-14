package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.C6211g;
import com.beizi.fusion.InterfaceC6336kd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.basic.ADNConfigResponse;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.cfg.root.ConfigResponseModel;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.beizi.fusion.x */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6746x extends AbstractC6083bb implements InterfaceC6333ka {

    /* JADX INFO: renamed from: b */
    private final C6211g f27482b;

    /* JADX INFO: renamed from: c */
    private C6645v f27483c;

    /* JADX INFO: renamed from: d */
    private final e f27484d;

    /* JADX INFO: renamed from: e */
    private final d f27485e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC6435nc f27486f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC6251hb f27487g;

    /* JADX INFO: renamed from: com.beizi.fusion.x$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6435nc {

        /* JADX INFO: renamed from: a */
        private final c f27488a;

        /* JADX INFO: renamed from: b */
        private boolean f27489b;

        private b() {
            this.f27488a = new a(false);
            this.f27489b = false;
        }

        /* JADX INFO: renamed from: com.beizi.fusion.x$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends c {
            public a(boolean z) {
                super(z);
            }

            @Override // com.beizi.fusion.C6746x.c
            /* JADX INFO: renamed from: a */
            public void mo25586a(EnumC6673w enumC6673w) {
                b.this.f27489b = false;
                super.mo25586a(enumC6673w);
            }

            @Override // com.beizi.fusion.C6746x.c
            /* JADX INFO: renamed from: a */
            public void mo25585a() {
                b.this.f27489b = false;
                super.mo25585a();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6435nc
        /* JADX INFO: renamed from: a */
        public void mo23322a() {
            if (this.f27489b || C6746x.this.f27487g == null) {
                return;
            }
            AbstractC6556rm.m24192a("ASNPInitRouter", "请求强制更新Global配置...");
            this.f27489b = true;
            C6746x.this.f27487g.mo21097e(this.f27488a);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final AbstractC6573sb f27492a;

        /* JADX INFO: renamed from: b */
        private boolean f27493b;

        /* JADX INFO: renamed from: com.beizi.fusion.x$c$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a extends AbstractC6573sb {

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C6746x f27495c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(long j, C6746x c6746x) {
                super(j);
                this.f27495c = c6746x;
            }

            @Override // com.beizi.fusion.AbstractC6573sb
            /* JADX INFO: renamed from: b */
            public void mo23473b() {
                c.this.mo25586a(EnumC6673w.ERROR_CONFIG_REQUEST_TIMEOUT);
                c.this.f27492a.m24478a();
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.x$c$b */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class b implements InterfaceC6628ua {
            @Override // com.beizi.fusion.InterfaceC6628ua
            /* JADX INFO: renamed from: a */
            public void mo20066a(int i, InputStream inputStream) {
                try {
                    EnumC6673w[] enumC6673wArr = new EnumC6673w[1];
                    ConfigResponseModel configResponseModelM25592a = m25592a(new String(((InterfaceC6336kd) C6229gh.m21489a().m25701b(C6746x.this.f23200a)).mo21203a(AbstractC6086be.m20136b(inputStream), "101,1001", InterfaceC6336kd.a.NOT_APPEND, true)), enumC6673wArr);
                    if (configResponseModelM25592a != null) {
                        C6746x.this.f27482b.m21261a(configResponseModelM25592a, true, false);
                        c.this.mo25585a();
                        return;
                    }
                    c cVar = c.this;
                    EnumC6673w enumC6673w = enumC6673wArr[0];
                    if (enumC6673w == null) {
                        enumC6673w = EnumC6673w.ERROR_CONFIG_PARSE_FAIL;
                    }
                    cVar.mo25586a(enumC6673w);
                } catch (IOException e) {
                    AbstractC6556rm.m24193a(e);
                    c.this.mo25586a(EnumC6673w.ERROR_CONFIG_RESPONSE_ERROR);
                }
            }

            private b() {
            }

            @Override // com.beizi.fusion.InterfaceC6628ua
            /* JADX INFO: renamed from: a */
            public void mo19408a(InterfaceC6491pc interfaceC6491pc) {
                AbstractC6556rm.m24195b("ASNPInitRouter", "服务器请求失败 " + interfaceC6491pc.mo23403b() + TextNode.PADDING_TEXT + interfaceC6491pc.mo23402a());
                c.this.mo25586a(EnumC6673w.ERROR_CONFIG_RESPONSE_ERROR);
            }

            /* JADX INFO: renamed from: a */
            private ConfigResponseModel m25592a(String str, EnumC6673w[] enumC6673wArr) {
                if (!TextUtils.isEmpty(str)) {
                    ADNConfigResponse aDNConfigResponse = new ADNConfigResponse(AbstractC6495pg.m23793c(str));
                    if (aDNConfigResponse.isResponseValid()) {
                        ConfigResponseModel data = aDNConfigResponse.getData();
                        if (!data.hasParseException()) {
                            return data;
                        }
                        if (enumC6673wArr != null && enumC6673wArr.length > 0) {
                            enumC6673wArr[0] = EnumC6673w.ERROR_CONFIG_PARSE_FAIL;
                        }
                        return null;
                    }
                }
                if (enumC6673wArr != null && enumC6673wArr.length > 0) {
                    enumC6673wArr[0] = EnumC6673w.ERROR_CONFIG_RESPONSE_ERROR;
                }
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public void m25591c() {
            this.f27493b = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f27492a.m24479c();
            C6746x.this.mo19385a(AbstractC6531qo.m24035a(m25587a(C6746x.this.f27482b.m21258a(false)), C6746x.this.f27483c.m24842z()), new C6808z5(C6746x.this.f23200a, C6746x.this.f27483c.m24822e()), new b());
        }

        private c(boolean z) {
            this.f27493b = z;
            this.f27492a = new a(10000L, C6746x.this);
        }

        /* JADX INFO: renamed from: b */
        private String m25590b() {
            return C6215g3.m21309c(((C6746x.this.f27483c == null || !C6746x.this.f27483c.m24842z()) ? "aHR0cDovL3Nkay1hcGkuYWRuLXBsdXMuY29tLmNuL2FwaS92My9jZmcvZ2V0Q29uZmln" : "aHR0cHM6Ly9zZGstYXBpLmFkbi1wbHVzLmNvbS5jbi9hcGkvdjMvY2ZnL2dldENvbmZpZw==").getBytes());
        }

        /* JADX INFO: renamed from: a */
        public void mo25585a() {
            AbstractC6573sb abstractC6573sb = this.f27492a;
            if (abstractC6573sb != null) {
                abstractC6573sb.m24478a();
            }
            if (this.f27493b) {
                C6746x.this.m25569b();
            }
        }

        /* JADX INFO: renamed from: a */
        public void mo25586a(EnumC6673w enumC6673w) {
            AbstractC6573sb abstractC6573sb = this.f27492a;
            if (abstractC6573sb != null) {
                abstractC6573sb.m24478a();
            }
            if (this.f27493b) {
                C6746x.this.m25566a(enumC6673w);
            }
        }

        /* JADX INFO: renamed from: a */
        private String m25587a(ConfigResponseModel configResponseModel) {
            if (configResponseModel != null && configResponseModel.getRequestUrl() != null) {
                String configURL = configResponseModel.getRequestUrl().getConfigURL();
                if (!TextUtils.isEmpty(configURL)) {
                    return configURL;
                }
            }
            return m25590b();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        private final c f27498a;

        /* JADX INFO: renamed from: b */
        private final g f27499b;

        /* JADX INFO: renamed from: a */
        private boolean m25593a() {
            if (C6746x.this.f27482b != null) {
                return C6746x.this.f27482b.m21272f();
            }
            return false;
        }

        /* JADX INFO: renamed from: b */
        private void m25594b() {
            this.f27499b.m25606d();
        }

        /* JADX INFO: renamed from: c */
        private void m25595c() {
            this.f27498a.run();
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C6294j.m22183c(C6746x.this.f23200a)) {
                m25595c();
                return;
            }
            m25594b();
            if (m25593a()) {
                C6746x.this.m25569b();
                return;
            }
            if (C6746x.this.f27482b == null) {
                C6746x.this.m25566a(EnumC6673w.ERROR_UNEXPECTED);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (!C6746x.this.f27482b.m21271d()) {
                m25595c();
                return;
            }
            if (C6746x.this.f27482b.m21268b(jCurrentTimeMillis)) {
                m25595c();
            } else {
                if (!C6746x.this.f27482b.m21270c(jCurrentTimeMillis)) {
                    C6746x.this.m25569b();
                    return;
                }
                this.f27498a.m25591c();
                m25595c();
                C6746x.this.m25569b();
            }
        }

        private d() {
            this.f27498a = new c(true);
            this.f27499b = new g(new f(new c(false)));
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class e {

        /* JADX INFO: renamed from: a */
        private InterfaceC6630uc f27501a;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public void m25599b() {
            InterfaceC6630uc interfaceC6630uc = this.f27501a;
            if (interfaceC6630uc != null) {
                interfaceC6630uc.mo24729a();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m25600a() {
        }

        private e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25596a(InterfaceC6630uc interfaceC6630uc) {
            this.f27501a = interfaceC6630uc;
        }

        /* JADX INFO: renamed from: a */
        public void m25601a(EnumC6673w enumC6673w) {
            InterfaceC6630uc interfaceC6630uc = this.f27501a;
            if (interfaceC6630uc != null) {
                interfaceC6630uc.mo24730a(enumC6673w);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f implements Runnable {

        /* JADX INFO: renamed from: a */
        private final c f27502a;

        @Override // java.lang.Runnable
        public void run() {
            if (((C6211g) C6239h.m21589a().m25701b(C6746x.this.f23200a)).m21259a(System.currentTimeMillis()) != C6211g.a.VALID) {
                if (C6072b0.m20061a().m20062a(C6746x.this.f23200a) || C6072b0.m20061a().m20064b(C6746x.this.f23200a)) {
                    this.f27502a.run();
                }
            }
        }

        private f(c cVar) {
            this.f27502a = cVar;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.x$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g extends AbstractC6142de {

        /* JADX INFO: renamed from: d */
        private final InterfaceC6463oc f27504d;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public void m25606d() {
            if (C6746x.this.f27482b != null) {
                C6746x.this.f27482b.m21264a(this.f27504d);
            }
        }

        private g(Runnable runnable) {
            super(runnable);
            this.f27504d = new a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m25602a(ConfigResponseModel configResponseModel) {
            if (configResponseModel == null || configResponseModel.getUpdate() == null) {
                return;
            }
            int checkInterval = configResponseModel.getUpdate().getCheckInterval();
            if (checkInterval > 0) {
                long j = checkInterval;
                m21040a(j, j, TimeUnit.MILLISECONDS);
            } else {
                m21040a(60000L, 60000L, TimeUnit.MILLISECONDS);
            }
        }

        /* JADX INFO: renamed from: com.beizi.fusion.x$g$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6463oc {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6463oc
            /* JADX INFO: renamed from: a */
            public void mo19381a(ConfigResponseModel configResponseModel, C6211g.a aVar, boolean z) {
                g.this.m21041c();
                g.this.m25602a(configResponseModel);
                if (z) {
                    AbstractC6479p0.m23562b(C6746x.this.f23200a, AbstractC6479p0.m23560b(), "asnpCfgPattern", "101,1001");
                    String strM25607a = m25607a(configResponseModel, "101,1001");
                    if (TextUtils.isEmpty(strM25607a)) {
                        return;
                    }
                    AbstractC6479p0.m23562b(C6746x.this.f23200a, AbstractC6479p0.m23560b(), "asnpConfigV3", strM25607a);
                }
            }

            /* JADX INFO: renamed from: a */
            private String m25607a(ConfigResponseModel configResponseModel, String str) {
                if (configResponseModel != null) {
                    return ((InterfaceC6336kd) C6229gh.m21489a().m25701b(C6746x.this.f23200a)).mo21204b(configResponseModel.toJsonString(), str, InterfaceC6336kd.a.STEP_BY_STEP, false);
                }
                return "";
            }
        }
    }

    public C6746x(Context context) {
        super(context);
        this.f27482b = (C6211g) C6239h.m21589a().m25701b(this.f23200a);
        this.f27485e = new d();
        this.f27484d = new e();
        this.f27486f = new b();
        this.f27487g = (InterfaceC6251hb) C6207fn.m21236a().m25701b(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25569b() {
        m25572c();
        this.f27484d.m25599b();
    }

    /* JADX INFO: renamed from: c */
    private void m25572c() {
        this.f27484d.m25600a();
    }

    /* JADX INFO: renamed from: d */
    private void m25574d() {
        this.f27482b.m21263a(this.f27486f);
    }

    @Override // com.beizi.fusion.InterfaceC6333ka
    /* JADX INFO: renamed from: a */
    public void mo22555a(InterfaceC6630uc interfaceC6630uc) {
        this.f27484d.m25596a(interfaceC6630uc);
    }

    @Override // com.beizi.fusion.InterfaceC6333ka
    /* JADX INFO: renamed from: a */
    public void mo22556a(C6645v c6645v) {
        this.f27483c = c6645v;
        m25574d();
        m25565a();
    }

    /* JADX INFO: renamed from: a */
    private void m25565a() {
        InterfaceC6251hb interfaceC6251hb = this.f27487g;
        if (interfaceC6251hb != null) {
            interfaceC6251hb.mo21097e(this.f27485e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25566a(EnumC6673w enumC6673w) {
        this.f27484d.m25601a(enumC6673w);
    }
}
