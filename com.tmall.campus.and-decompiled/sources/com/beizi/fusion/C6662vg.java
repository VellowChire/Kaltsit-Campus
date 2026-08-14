package com.beizi.fusion;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.beizi.fusion.AbstractC6318jn;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.land.LandingOptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import com.beizi.fusion.asnp.adn.p237ad.widget.activity.ASNPLandingPageActivity;

/* JADX INFO: renamed from: com.beizi.fusion.vg */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6662vg {

    /* JADX INFO: renamed from: d */
    private final Context f26797d;

    /* JADX INFO: renamed from: e */
    private final LandingOptimizeModel f26798e;

    /* JADX INFO: renamed from: f */
    private InterfaceC6197fd f26799f;

    /* JADX INFO: renamed from: g */
    private InterfaceC6196fc f26800g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC6815zc f26801h;

    /* JADX INFO: renamed from: j */
    private FrameLayout f26803j;

    /* JADX INFO: renamed from: k */
    private e f26804k;

    /* JADX INFO: renamed from: a */
    private final int f26794a = 0;

    /* JADX INFO: renamed from: b */
    private final int f26795b = 1;

    /* JADX INFO: renamed from: c */
    private final int f26796c = 2;

    /* JADX INFO: renamed from: i */
    private int f26802i = 0;

    /* JADX INFO: renamed from: l */
    private boolean f26805l = false;

    /* JADX INFO: renamed from: m */
    private long f26806m = 0;

    /* JADX INFO: renamed from: com.beizi.fusion.vg$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6662vg.this.f26801h instanceof C6171eg) {
                C6662vg.this.f26805l = true;
                ((C6171eg) C6662vg.this.f26801h).m21064b(InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vg$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6519qc {
        public c() {
        }

        @Override // com.beizi.fusion.InterfaceC6519qc
        /* JADX INFO: renamed from: a */
        public void mo19796a() {
        }

        @Override // com.beizi.fusion.InterfaceC6519qc
        /* JADX INFO: renamed from: b */
        public void mo19797b() {
            C6662vg.this.m24997a(1);
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vg$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (C6662vg.this.f26801h instanceof C6171eg) {
                C6662vg.this.f26805l = true;
                ((C6171eg) C6662vg.this.f26801h).m21064b(InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vg$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public interface e {
        /* JADX INFO: renamed from: a */
        void mo25017a();

        /* JADX INFO: renamed from: a */
        void mo25018a(Context context, String str, boolean z);

        /* JADX INFO: renamed from: a */
        void mo25019a(FrameLayout frameLayout);

        /* JADX INFO: renamed from: b */
        void mo25020b();

        /* JADX INFO: renamed from: c */
        void mo25021c();

        /* JADX INFO: renamed from: d */
        void mo25022d();

        /* JADX INFO: renamed from: e */
        void mo25023e();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vg$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class f extends AbstractC6308jd {
        private f() {
        }

        @Override // com.beizi.fusion.AbstractC6308jd
        /* JADX INFO: renamed from: a */
        public void mo22418a(ASNPLandingPageActivity aSNPLandingPageActivity) {
            super.mo22418a(aSNPLandingPageActivity);
            if (aSNPLandingPageActivity != null) {
                aSNPLandingPageActivity.m19947a(C6662vg.this.f26804k);
            }
            C6072b0.m20061a().m20063b().mo19420a(this);
        }

        public /* synthetic */ f(C6662vg c6662vg, a aVar) {
            this();
        }
    }

    public C6662vg(Context context, LandingOptimizeModel landingOptimizeModel) {
        this.f26797d = context;
        this.f26798e = landingOptimizeModel;
        this.f26801h = AbstractC6003ag.m19520a(context, "invoke", false);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int m25013h(C6662vg c6662vg) {
        int i = c6662vg.f26802i;
        c6662vg.f26802i = i + 1;
        return i;
    }

    /* JADX INFO: renamed from: b */
    private boolean m25007b(int i) {
        LandingOptimizeModel landingOptimizeModel = this.f26798e;
        return landingOptimizeModel != null && landingOptimizeModel.getAutoOpen() == 1 && this.f26798e.getAutoOpenType() == i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25005b(FrameLayout frameLayout) {
        if (TextUtils.isEmpty(this.f26798e.getUrl())) {
            return;
        }
        FrameLayout frameLayout2 = new FrameLayout(this.f26797d);
        this.f26803j = frameLayout2;
        frameLayout2.setBackgroundColor(Color.parseColor("#66000000"));
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        int iM22449a = AbstractC6318jn.a.m22449a(this.f26797d, 30.0f);
        this.f26803j.setLayoutParams(layoutParams);
        this.f26803j.setPadding(iM22449a, 0, iM22449a, 0);
        this.f26803j.addView(m24996a(this.f26798e.getUrl()));
        if (this.f26798e.getShowMask() == 1) {
            this.f26803j.setOnClickListener(new b());
        }
        if (frameLayout != null) {
            frameLayout.addView(this.f26803j);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25016a(InterfaceC6197fd interfaceC6197fd) {
        this.f26799f = interfaceC6197fd;
    }

    /* JADX INFO: renamed from: a */
    public void m25015a(InterfaceC6196fc interfaceC6196fc, Object obj) {
        if (interfaceC6196fc instanceof AbstractC6305ja) {
            this.f26800g = interfaceC6196fc;
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.vg$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements e {
        public a() {
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: a */
        public void mo25017a() {
            if (C6662vg.this.f26805l && C6662vg.this.f26806m > 0 && C6662vg.this.f26798e.getAgainOpen() == 1 && System.currentTimeMillis() - C6662vg.this.f26806m < C6662vg.this.f26798e.getAgainOpenTime() && (C6662vg.this.f26801h instanceof C6171eg)) {
                ((C6171eg) C6662vg.this.f26801h).m21064b(InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER);
            }
            C6662vg.this.f26806m = 0L;
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: b */
        public void mo25020b() {
            if (C6662vg.this.f26805l && C6662vg.this.f26806m <= 0) {
                C6662vg.m25013h(C6662vg.this);
                if (C6662vg.this.f26798e == null || C6662vg.this.f26798e.getRepeatOpen() != 1 || C6662vg.this.f26802i >= C6662vg.this.f26798e.getRepeatOpenCount()) {
                    C6662vg.this.m25004b();
                }
            }
            C6662vg.this.f26805l = false;
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: c */
        public void mo25021c() {
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: d */
        public void mo25022d() {
            C6662vg.this.m24997a(2);
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: e */
        public void mo25023e() {
            if (C6662vg.this.f26805l) {
                C6662vg.this.m25004b();
                C6662vg.this.f26806m = System.currentTimeMillis();
            }
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: a */
        public void mo25019a(FrameLayout frameLayout) {
            C6662vg.this.m24998a(frameLayout);
            C6662vg.this.m25005b(frameLayout);
        }

        @Override // com.beizi.fusion.C6662vg.e
        /* JADX INFO: renamed from: a */
        public void mo25018a(Context context, String str, boolean z) {
            if (z) {
                if (C6662vg.this.f26801h instanceof C6171eg) {
                    C6662vg.this.f26805l = true;
                    ((C6171eg) C6662vg.this.f26801h).m21059a(context, str);
                    return;
                }
                return;
            }
            if (C6662vg.this.f26801h instanceof C6171eg) {
                C6662vg.this.f26805l = true;
                ((C6171eg) C6662vg.this.f26801h).m21059a(context, str);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m25014a() {
        C6072b0.m20061a().m20063b().mo19422b(new f(this, null));
        this.f26804k = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24998a(FrameLayout frameLayout) {
        this.f26801h.mo24075a((Object) null);
        this.f26801h.mo21101a(frameLayout, null);
        this.f26801h.mo21062a(this.f26800g);
        InterfaceC6815zc interfaceC6815zc = this.f26801h;
        if (interfaceC6815zc instanceof InterfaceC6785ya) {
            ((InterfaceC6785ya) interfaceC6815zc).mo20438d().mo21045a(this.f26799f);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m24997a(int i) {
        if (m25007b(i)) {
            InterfaceC6815zc interfaceC6815zc = this.f26801h;
            if (interfaceC6815zc instanceof C6171eg) {
                this.f26805l = true;
                ((C6171eg) interfaceC6815zc).m21064b(InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private ImageView m24996a(String str) {
        ImageView imageView = new ImageView(this.f26797d);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 17));
        m24997a(0);
        AbstractC6494pf.m23768a(this.f26797d).mo23333b(str).mo23329a(new c()).mo23332a(imageView);
        imageView.setOnClickListener(new d());
        return imageView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25004b() {
        ScopeExpressContainer.C6040d.m19748a(this.f26803j);
    }
}
