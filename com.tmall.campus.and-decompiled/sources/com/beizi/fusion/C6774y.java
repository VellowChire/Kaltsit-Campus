package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.InitTraceModel;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: renamed from: com.beizi.fusion.y */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6774y implements InterfaceC6599t9 {

    /* JADX INFO: renamed from: b */
    private final Context f27604b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC6333ka f27605c;

    /* JADX INFO: renamed from: d */
    private final InitTraceModel f27606d;

    /* JADX INFO: renamed from: e */
    private final C6211g f27607e;

    /* JADX INFO: renamed from: f */
    private C6645v f27608f;

    /* JADX INFO: renamed from: a */
    private final String f27603a = "ASNPInitializeImpl";

    /* JADX INFO: renamed from: g */
    private b f27609g = b.STANDBY;

    /* JADX INFO: renamed from: com.beizi.fusion.y$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public enum b {
        STANDBY,
        INITIALING,
        SUCCESS,
        FAILED
    }

    /* JADX INFO: renamed from: com.beizi.fusion.y$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6630uc {

        /* JADX INFO: renamed from: a */
        private InterfaceC6574sc f27615a;

        /* JADX INFO: renamed from: a */
        private void m25769a(EnumC6681w7 enumC6681w7, InitTraceModel initTraceModel) {
            if (enumC6681w7 == null || initTraceModel == null) {
                return;
            }
            AbstractC6556rm.m24192a("ASNPInitializeImpl", "上报初始化事件.  " + enumC6681w7 + " 耗时 " + initTraceModel.getRoundTripTime());
            ((InterfaceC6571s9) C6478p.m23550a().m25701b(C6774y.this.f27604b)).mo23827a(enumC6681w7, initTraceModel);
        }

        private c(InterfaceC6574sc interfaceC6574sc) {
            this.f27615a = interfaceC6574sc;
        }

        @Override // com.beizi.fusion.InterfaceC6630uc
        /* JADX INFO: renamed from: a */
        public void mo24729a() {
            AbstractC6556rm.m24192a("ASNPInitializeImpl", "初始化成功...");
            C6774y.this.f27609g = b.SUCCESS;
            m25769a(EnumC6681w7.EVENT_REPORT_INIT_CODE, C6774y.this.f27606d.m86979deepCopy());
            C6774y.this.f27606d.setInitEndTs(System.currentTimeMillis());
            m25769a(EnumC6681w7.EVENT_REPORT_INIT_SUCCESS_CODE, C6774y.this.f27606d.m86979deepCopy());
            InterfaceC6574sc interfaceC6574sc = this.f27615a;
            if (interfaceC6574sc != null) {
                interfaceC6574sc.mo20279a();
                this.f27615a = null;
            }
        }

        @Override // com.beizi.fusion.InterfaceC6630uc
        /* JADX INFO: renamed from: a */
        public void mo24730a(EnumC6673w enumC6673w) {
            AbstractC6556rm.m24192a("ASNPInitializeImpl", "初始化失败..." + enumC6673w.m25125b() + TextNode.PADDING_TEXT + enumC6673w.m25126c());
            C6774y.this.f27609g = b.FAILED;
            m25769a(EnumC6681w7.EVENT_REPORT_INIT_CODE, C6774y.this.f27606d.m86979deepCopy());
            C6774y.this.f27606d.setInitEndTs(System.currentTimeMillis());
            m25769a(EnumC6681w7.EVENT_REPORT_INIT_FAIL_CODE, C6774y.this.f27606d.m86979deepCopy());
            InterfaceC6574sc interfaceC6574sc = this.f27615a;
            if (interfaceC6574sc != null) {
                interfaceC6574sc.mo20280a(enumC6673w.m25125b(), enumC6673w.m25126c());
            }
        }
    }

    public C6774y(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f27604b = applicationContext;
        InitTraceModel initTraceModel = new InitTraceModel();
        this.f27606d = initTraceModel;
        this.f27605c = new C6746x(context);
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(applicationContext);
        this.f27607e = c6211g;
        c6211g.m21262a(initTraceModel);
    }

    /* JADX INFO: renamed from: c */
    private void m25755c() {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f27604b)).mo21098f(new Runnable() { // from class: com.beizi.fusion.y$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m25762i();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    private void m25757d() {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f27604b)).mo21098f(new Runnable() { // from class: com.beizi.fusion.y$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m25763j();
            }
        });
    }

    /* JADX INFO: renamed from: e */
    private void m25758e() {
        ((InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f27604b)).mo21098f(new Runnable() { // from class: com.beizi.fusion.y$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m25764k();
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private void m25759f() {
        ((InterfaceC6336kd) C6229gh.m21489a().m25701b(this.f27604b)).mo21202a(EnumC6154e.ASNP_AES);
    }

    /* JADX INFO: renamed from: g */
    private void m25760g() {
        C6645v c6645v = this.f27608f;
        if (c6645v != null) {
            C6292ip.m22165a().m22171a(this.f27604b, c6645v.m24838v(), this.f27608f.m24835r(), this.f27608f.m24832o());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public /* synthetic */ void m25761h() {
        AbstractC6351l0.m22630a(this.f27604b.getApplicationContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m25762i() {
        ((InterfaceC6571s9) C6478p.m23550a().m25701b(this.f27604b)).mo23824a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public /* synthetic */ void m25763j() {
        ((C6447no) C6744wp.m25561a().m25701b(this.f27604b)).m23440d();
        ((C6507q0) C6534r0.m24054a().m25701b(this.f27604b)).m23843e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void m25764k() {
        ((C5986a) C6071b.m20058a().m25701b(this.f27604b)).m19377b();
    }

    /* JADX INFO: renamed from: l */
    private void m25765l() {
        ((InterfaceC6492pd) C6155e0.m20794a().m25701b(this.f27604b)).mo20513a("plugins_all");
    }

    /* JADX INFO: renamed from: m */
    private void m25766m() {
        C6183f.m21125a(this.f27604b).m21128b();
    }

    /* JADX INFO: renamed from: n */
    private void m25767n() {
        C6322k.m22470a(this.f27604b).m22472a();
    }

    /* JADX INFO: renamed from: b */
    private void m25753b() {
        Runnable runnable = new Runnable() { // from class: com.beizi.fusion.y$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m25761h();
            }
        };
        InterfaceC6251hb interfaceC6251hb = (InterfaceC6251hb) C6207fn.m21236a().m25701b(this.f27604b);
        if (interfaceC6251hb != null) {
            interfaceC6251hb.mo21090a(runnable);
        }
    }

    /* JADX INFO: renamed from: c */
    private void m25756c(C6645v c6645v) {
        C6211g c6211g = this.f27607e;
        if (c6211g != null) {
            c6211g.m21265a(c6645v);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6599t9
    /* JADX INFO: renamed from: a */
    public void mo24630a(C6645v c6645v, InterfaceC6574sc interfaceC6574sc) {
        if (m25751a(c6645v.m24822e(), interfaceC6574sc)) {
            return;
        }
        AbstractC6556rm.m24191a(this.f27604b);
        this.f27609g = b.INITIALING;
        this.f27608f = c6645v;
        m25759f();
        m25760g();
        this.f27606d.setInitStartTs(System.currentTimeMillis());
        m25756c(c6645v);
        m25755c();
        m25749a(c6645v.m24831n());
        m25748a(c6645v);
        m25767n();
        m25766m();
        m25758e();
        m25750a(c6645v.m24819b());
        m25753b();
        m25757d();
        m25754b(c6645v);
        m25765l();
        m25747a(interfaceC6574sc);
    }

    /* JADX INFO: renamed from: b */
    private void m25754b(C6645v c6645v) {
        C6422n c6422n = (C6422n) C6450o.m23450a().m25701b(this.f27604b);
        if (c6422n == null || c6422n.m23151b() == null || c6645v == null) {
            return;
        }
        c6422n.m23151b().mo19487a(c6645v.m24830m());
        c6422n.m23151b().mo19488a(AbstractC6561s.m24340a(c6645v.m24833p(), "isCanUseSimOperator", false), AbstractC6561s.m24339a(c6645v.m24833p(), "simOperator"));
    }

    /* JADX INFO: renamed from: a */
    private boolean m25751a(String str, InterfaceC6574sc interfaceC6574sc) {
        b bVar = this.f27609g;
        if (bVar != b.STANDBY && bVar != b.FAILED) {
            if (bVar == b.SUCCESS) {
                if (interfaceC6574sc != null) {
                    C6645v c6645v = this.f27608f;
                    if (c6645v != null && c6645v.m24822e().equals(str)) {
                        interfaceC6574sc.mo20281b();
                    } else {
                        EnumC6673w enumC6673w = EnumC6673w.ERROR_INIT_WITH_DIFFERENT_APP_ID;
                        interfaceC6574sc.mo20280a(enumC6673w.m25125b(), enumC6673w.m25126c());
                    }
                }
                return true;
            }
            if (bVar == b.INITIALING && interfaceC6574sc != null) {
                interfaceC6574sc.mo20282c();
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private void m25749a(String str) {
        if (TextUtils.isEmpty(str)) {
            C6615tp.m24674a().m24675a(this.f27604b);
        } else {
            C6615tp.m24674a().m24676a(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m25748a(C6645v c6645v) {
        C6540r6.m24091a().m24092a(c6645v != null ? c6645v.m24827j() : "", c6645v == null || c6645v.m24820c());
    }

    /* JADX INFO: renamed from: a */
    private void m25750a(boolean z) {
        InterfaceC6392md interfaceC6392md = (InterfaceC6392md) C6340kh.m22573a().m25701b(this.f27604b);
        if (z) {
            interfaceC6392md.mo22771b();
        }
        interfaceC6392md.mo22769a(this.f27608f.m24829l());
        C6645v c6645v = this.f27608f;
        interfaceC6392md.mo22770a(AbstractC6561s.m24340a(c6645v != null ? c6645v.m24833p() : null, "open_location_frequency", false));
        C6645v c6645v2 = this.f27608f;
        interfaceC6392md.mo22772b(AbstractC6561s.m24340a(c6645v2 != null ? c6645v2.m24833p() : null, "limit_location_frequency", false));
    }

    /* JADX INFO: renamed from: a */
    private void m25747a(InterfaceC6574sc interfaceC6574sc) {
        this.f27605c.mo22555a(new c(interfaceC6574sc));
        this.f27605c.mo22556a(this.f27608f);
    }

    @Override // com.beizi.fusion.InterfaceC6599t9
    /* JADX INFO: renamed from: a */
    public boolean mo24631a() {
        return this.f27609g == b.SUCCESS;
    }
}
