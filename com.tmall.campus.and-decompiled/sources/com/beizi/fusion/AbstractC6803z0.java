package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.InterfaceC6280ic;
import com.beizi.fusion.InterfaceC6627u9;
import com.beizi.fusion.InterfaceC6812z9;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.bid.BiddingModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.AssetModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.ImageModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.asset.type.VideoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.down.DownloadInfoModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.land.LandingOptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.income.optimize.OptimizeModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.render.RenderModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.report.ReportModel3;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.z0 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6803z0 implements InterfaceC6334kb {

    /* JADX INFO: renamed from: a */
    protected final Context f27860a;

    /* JADX INFO: renamed from: b */
    protected final AdItemModel f27861b;

    /* JADX INFO: renamed from: c */
    protected final AbstractC6138da f27862c;

    /* JADX INFO: renamed from: d */
    protected final AdTraceModel f27863d;

    /* JADX INFO: renamed from: e */
    protected final InterfaceC6197fd f27864e;

    /* JADX INFO: renamed from: f */
    protected final InterfaceC6812z9 f27865f = mo25325m();

    /* JADX INFO: renamed from: g */
    protected final InterfaceC6571s9 f27866g;

    /* JADX INFO: renamed from: h */
    private final C6507q0 f27867h;

    /* JADX INFO: renamed from: i */
    private final c f27868i;

    /* JADX INFO: renamed from: j */
    private final BiddingModel3 f27869j;

    /* JADX INFO: renamed from: k */
    private InterfaceC6224gc f27870k;

    /* JADX INFO: renamed from: l */
    private InterfaceC6113cd f27871l;

    /* JADX INFO: renamed from: m */
    private InterfaceC6255hf f27872m;

    /* JADX INFO: renamed from: n */
    private InterfaceC6788yd f27873n;

    /* JADX INFO: renamed from: o */
    protected InterfaceC6655v9 f27874o;

    /* JADX INFO: renamed from: p */
    private InterfaceC6627u9 f27875p;

    /* JADX INFO: renamed from: q */
    private C6608ti f27876q;

    /* JADX INFO: renamed from: r */
    private C6662vg f27877r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC6390mb f27878s;

    /* JADX INFO: renamed from: t */
    private f f27879t;

    /* JADX INFO: renamed from: u */
    protected C6131d3 f27880u;

    /* JADX INFO: renamed from: com.beizi.fusion.z0$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6812z9 {

        /* JADX INFO: renamed from: b */
        private C6784y9 f27882b;

        /* JADX INFO: renamed from: a */
        private boolean f27881a = false;

        /* JADX INFO: renamed from: c */
        private final InterfaceC6627u9.a f27883c = new a();

        /* JADX INFO: renamed from: com.beizi.fusion.z0$b$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6627u9.a {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6627u9.a
            /* JADX INFO: renamed from: a */
            public void mo24727a() {
                if (!AbstractC6803z0.this.f27863d.isCallbackExposure() && AbstractC6803z0.this.f27870k != null) {
                    AbstractC6803z0.this.f27863d.setCallbackExposure();
                    AbstractC6803z0.this.f27870k.mo19435b();
                }
                if (AbstractC6803z0.this.f27871l != null) {
                    AbstractC6803z0.this.f27871l.onAdClicked();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6627u9.a
            /* JADX INFO: renamed from: b */
            public void mo24728b() {
            }
        }

        public b() {
        }

        @Override // com.beizi.fusion.InterfaceC6812z9
        /* JADX INFO: renamed from: d */
        public void mo26226d(InterfaceC6813za interfaceC6813za) {
            View viewMo22557a = AbstractC6803z0.this.mo22557a();
            if (viewMo22557a instanceof ScopeExpressContainer) {
                ((ScopeExpressContainer) viewMo22557a).removeFromParent();
            }
            if (AbstractC6803z0.this.f27870k != null) {
                AbstractC6803z0.this.f27870k.onAdClosed();
                if (AbstractC6803z0.this.f27861b.isIndependentAd()) {
                    AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
                    abstractC6803z0.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_CLOSE_CODE, abstractC6803z0.f27863d);
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6812z9
        /* JADX INFO: renamed from: f */
        public void mo26227f(InterfaceC6813za interfaceC6813za) {
            String strM19747a;
            AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
            AbstractC6651v5.m24953a(abstractC6803z0.f27860a, abstractC6803z0.f27862c, System.currentTimeMillis());
            View viewMo22557a = AbstractC6803z0.this.mo22557a();
            if (viewMo22557a instanceof ScopeExpressContainer) {
                strM19747a = ScopeExpressContainer.C6040d.m19747a((ScopeExpressContainer) viewMo22557a);
                AbstractC6803z0.this.f27863d.setComplain(strM19747a);
            } else {
                strM19747a = "";
            }
            AbstractC6803z0 abstractC6803z02 = AbstractC6803z0.this;
            abstractC6803z02.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_COMPLAIN_CODE, abstractC6803z02.f27863d);
            if (AbstractC6803z0.this.f27873n != null) {
                AbstractC6803z0.this.f27873n.mo19434a(strM19747a);
            }
            mo26226d(InterfaceC6812z9.a.AD_CLOSE);
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6784y9 c6784y9) {
            this.f27882b = c6784y9;
        }

        @Override // com.beizi.fusion.InterfaceC6812z9
        /* JADX INFO: renamed from: a */
        public void mo26225a(InterfaceC6813za interfaceC6813za, View view) {
            AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
            InterfaceC6571s9 interfaceC6571s9 = abstractC6803z0.f27866g;
            EnumC6681w7 enumC6681w7 = EnumC6681w7.EVENT_REPORT_CLICK_CODE;
            interfaceC6571s9.mo23826a(enumC6681w7, abstractC6803z0.f27863d);
            C6784y9 c6784y9 = this.f27882b;
            if (c6784y9 instanceof C6167ec) {
                ((C6167ec) c6784y9).m21042a(AbstractC6803z0.this.f27863d.m86978deepCopy());
            }
            if (AbstractC6803z0.this.f27875p != null) {
                AbstractC6803z0.this.f27875p.mo21131a(interfaceC6813za, view, AbstractC6803z0.this.f27863d, this.f27883c);
                if (!this.f27881a) {
                    this.f27881a = true;
                    AbstractC6803z0.this.f27867h.m23839a(AbstractC6803z0.this.f27862c.m20687g(), enumC6681w7);
                    AbstractC6803z0 abstractC6803z02 = AbstractC6803z0.this;
                    abstractC6803z02.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_CALL_CLICK_CODE, abstractC6803z02.f27863d);
                }
            }
            if (AbstractC6803z0.this.f27862c.m20682b() == EnumC6127d.SPLASH) {
                mo26226d(InterfaceC6812z9.a.AD_CLOSE);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6812z9
        /* JADX INFO: renamed from: a */
        public void mo26224a(InterfaceC6812z9.a aVar) {
            if (InterfaceC6812z9.a.AD_CLOSE == aVar) {
                if (AbstractC6803z0.this.f27861b.isIndependentAd()) {
                    AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
                    abstractC6803z0.f27874o.mo21975a(aVar, abstractC6803z0.f27863d, abstractC6803z0.m26218n());
                    return;
                }
                return;
            }
            AbstractC6803z0 abstractC6803z02 = AbstractC6803z0.this;
            abstractC6803z02.f27874o.mo21975a(aVar, abstractC6803z02.f27863d, abstractC6803z02.m26218n());
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z0$c */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class c implements InterfaceC6462ob {
        private c() {
        }

        @Override // com.beizi.fusion.InterfaceC6462ob
        /* JADX INFO: renamed from: a */
        public void mo23497a(Map map) {
            AbstractC6803z0.this.m26217b(map);
        }

        @Override // com.beizi.fusion.InterfaceC6462ob
        /* JADX INFO: renamed from: b */
        public void mo23498b(Map map) {
            AbstractC6803z0.this.m26215a(map);
        }

        @Override // com.beizi.fusion.InterfaceC6462ob
        public int getECPM() {
            return AbstractC6803z0.this.m26219o();
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z0$f */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class f {

        /* JADX INFO: renamed from: a */
        private final List f27893a;

        /* JADX INFO: renamed from: b */
        private final List f27894b;

        /* JADX INFO: renamed from: c */
        private final List f27895c;

        /* JADX INFO: renamed from: com.beizi.fusion.z0$f$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Context f27896a;

            public a(Context context) {
                this.f27896a = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                AbstractC6351l0.m22631a(this.f27896a.getApplicationContext(), f.this.f27893a, f.this.f27894b, f.this.f27895c);
            }
        }

        private f(NativeModel nativeModel) {
            this.f27893a = new ArrayList();
            this.f27894b = new ArrayList();
            this.f27895c = new ArrayList();
            m26233a(nativeModel);
        }

        /* JADX INFO: renamed from: a */
        private void m26233a(NativeModel nativeModel) {
            if (nativeModel != null) {
                DownloadInfoModel downloadInfo = nativeModel.getDownloadInfo();
                if (downloadInfo != null) {
                    this.f27893a.add(downloadInfo.getIconUrl());
                }
                List<RenderModel> render = nativeModel.getRender();
                if (render != null) {
                    for (RenderModel renderModel : render) {
                        if (renderModel != null && renderModel.getViewModel() != null) {
                            String imageURL = renderModel.getViewModel().getImageURL();
                            if (!TextUtils.isEmpty(imageURL)) {
                                this.f27894b.add(imageURL);
                            }
                        }
                    }
                }
                List<AssetModel> asset = nativeModel.getAsset();
                if (asset != null) {
                    for (AssetModel assetModel : asset) {
                        if (assetModel != null) {
                            ImageModel image = assetModel.getImage();
                            if (image != null && !TextUtils.isEmpty(image.getUrl())) {
                                this.f27893a.add(image.getUrl());
                            }
                            if (image != null && !TextUtils.isEmpty(image.getPlaceHolder())) {
                                this.f27893a.add(image.getPlaceHolder());
                            }
                            VideoModel video = assetModel.getVideo();
                            if (video != null && !TextUtils.isEmpty(video.getUrl())) {
                                this.f27895c.add(video.getUrl());
                            }
                        }
                    }
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public void m26232a(Context context) {
            ((InterfaceC6251hb) C6207fn.m21236a().m25701b(context)).mo21098f(new a(context));
        }
    }

    public AbstractC6803z0(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        this.f27860a = context;
        this.f27861b = adItemModel;
        this.f27869j = adItemModel.getBiddingModel();
        this.f27862c = abstractC6138da;
        this.f27863d = adTraceModel;
        this.f27864e = new e();
        this.f27868i = new c();
        this.f27866g = (InterfaceC6571s9) C6478p.m23550a().m25701b(context);
        this.f27867h = (C6507q0) C6534r0.m24054a().m25701b(context);
        m26207d(adItemModel);
        m26205c(adItemModel);
        NativeModel nativeModelM26213a = m26213a(adItemModel);
        m26198a(nativeModelM26213a);
        this.f27878s = (InterfaceC6390mb) C6650v4.m24948a().m25701b(context);
        m26203b(nativeModelM26213a);
    }

    /* JADX INFO: renamed from: l */
    private boolean m26212l() {
        C6645v c6645vM21260a;
        C6211g c6211g = (C6211g) C6239h.m21589a().m25701b(this.f27860a);
        if (c6211g == null || (c6645vM21260a = c6211g.m21260a()) == null) {
            return true;
        }
        return c6645vM21260a.m24840x();
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: j */
    public boolean mo22564j() {
        return System.currentTimeMillis() < this.f27861b.getExpired();
    }

    /* JADX INFO: renamed from: m */
    public InterfaceC6812z9 mo25325m() {
        return new b();
    }

    /* JADX INFO: renamed from: n */
    public String m26218n() {
        return this.f27861b.getAdnTraceTag();
    }

    /* JADX INFO: renamed from: o */
    public int m26219o() {
        BiddingModel3 biddingModel3 = this.f27869j;
        return (int) (biddingModel3 != null ? biddingModel3.getPrice() : 0.0d);
    }

    /* JADX INFO: renamed from: p */
    public final void m26220p() {
        InterfaceC6812z9 interfaceC6812z9 = this.f27865f;
        if (interfaceC6812z9 != null) {
            interfaceC6812z9.mo26226d(InterfaceC6812z9.a.AD_CLOSE);
        }
    }

    /* JADX INFO: renamed from: q */
    public d m26221q() {
        return new d();
    }

    /* JADX INFO: renamed from: r */
    public g m26222r() {
        return new g();
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z0$e */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class e implements InterfaceC6197fd {
        private e() {
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6168ed c6168ed) {
        }

        @Override // com.beizi.fusion.InterfaceC6197fd
        /* JADX INFO: renamed from: a */
        public void mo21185a(View view, InterfaceC6197fd.a aVar) {
            ScopeExpressContainer scopeExpressContainer;
            InterfaceC6366lf interfaceC6366lfM19762f;
            if (AbstractC6803z0.this.f27877r != null) {
                AbstractC6803z0.this.f27877r.m25014a();
            }
            if (AbstractC6803z0.this.f27871l != null) {
                AbstractC6803z0.this.f27871l.mo19438f();
            }
            if (AbstractC6803z0.this.f27876q != null) {
                AbstractC6803z0.this.f27876q.m24663e();
            }
            AbstractC6803z0.this.f27863d.setInteractiveType(aVar.getEventCode());
            if (view instanceof ScopeExpressContainer) {
                scopeExpressContainer = (ScopeExpressContainer) view;
            } else {
                scopeExpressContainer = view != null ? (ScopeExpressContainer) view.getTag(AbstractC6234gm.m21572a(AbstractC6803z0.this.f27860a, "scope_root_container")) : null;
            }
            if (scopeExpressContainer != null && (interfaceC6366lfM19762f = ScopeExpressContainer.C6040d.m19762f(scopeExpressContainer)) != null) {
                interfaceC6366lfM19762f.mo20787a(scopeExpressContainer);
                interfaceC6366lfM19762f.mo20788a(view, aVar.getEventCode());
            }
            if (aVar == InterfaceC6197fd.a.LANDING_PAGE_ENDCARD_INTERACTIVE_TRIGGER) {
                AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
                abstractC6803z0.f27874o.mo21975a(InterfaceC6812z9.a.AD_CLICK, abstractC6803z0.f27863d, abstractC6803z0.m26218n());
                AbstractC6803z0 abstractC6803z02 = AbstractC6803z0.this;
                abstractC6803z02.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_CLICK_CODE, abstractC6803z02.f27863d);
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z0$g */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class g implements InterfaceC6338kf {
        public g() {
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6310jf c6310jf) {
        }

        @Override // com.beizi.fusion.InterfaceC6338kf
        /* JADX INFO: renamed from: b */
        public void mo22567b(InterfaceC6813za interfaceC6813za, int i) {
            if (AbstractC6803z0.this.f27872m != null) {
                AbstractC6803z0.this.f27872m.mo19429a();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6338kf
        /* JADX INFO: renamed from: c */
        public void mo22568c(InterfaceC6813za interfaceC6813za) {
            if (AbstractC6803z0.this.f27872m != null) {
                AbstractC6803z0.this.f27872m.mo19437e();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6338kf
        /* JADX INFO: renamed from: e */
        public void mo22569e(InterfaceC6813za interfaceC6813za) {
            if (AbstractC6803z0.this.f27872m != null) {
                AbstractC6803z0.this.f27872m.mo19436d();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6338kf
        /* JADX INFO: renamed from: i */
        public void mo22570i(InterfaceC6813za interfaceC6813za) {
            if (AbstractC6803z0.this.f27872m != null) {
                AbstractC6803z0.this.f27872m.mo19439g();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6338kf
        /* JADX INFO: renamed from: j */
        public void mo22571j(InterfaceC6813za interfaceC6813za) {
            if (AbstractC6803z0.this.f27872m != null) {
                AbstractC6803z0.this.f27872m.mo19439g();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6338kf
        /* JADX INFO: renamed from: a */
        public void mo22566a(InterfaceC6813za interfaceC6813za, int i) {
            if (AbstractC6803z0.this.f27872m != null) {
                AbstractC6803z0.this.f27872m.mo19430a(i);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m26205c(AdItemModel adItemModel) {
        InterfaceC6627u9 interfaceC6627u9 = (InterfaceC6627u9) C6212g0.m21275a().m25701b(this.f27860a);
        this.f27875p = interfaceC6627u9;
        if (adItemModel != null) {
            interfaceC6627u9.mo21130a(adItemModel.getReport());
        }
    }

    /* JADX INFO: renamed from: d */
    private void m26207d(AdItemModel adItemModel) {
        InterfaceC6655v9 interfaceC6655v9 = (InterfaceC6655v9) C6295j0.m22190a().m25701b(this.f27860a);
        this.f27874o = interfaceC6655v9;
        interfaceC6655v9.mo21974a(adItemModel);
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: b */
    public void mo22561b() {
        this.f27879t = null;
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: e */
    public Map mo22562e() {
        return C6589t.m24543a().m24549a(this.f27860a, this.f27862c, this.f27863d, this.f27861b);
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: f */
    public InterfaceC6462ob mo22563f() {
        return this.f27868i;
    }

    /* JADX INFO: renamed from: com.beizi.fusion.z0$d */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class d implements InterfaceC6280ic {

        /* JADX INFO: renamed from: a */
        private boolean f27887a = false;

        /* JADX INFO: renamed from: b */
        private boolean f27888b = false;

        /* JADX INFO: renamed from: c */
        private final InterfaceC6627u9.a f27889c = new a();

        /* JADX INFO: renamed from: com.beizi.fusion.z0$d$a */
        /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
        public class a implements InterfaceC6627u9.a {
            public a() {
            }

            @Override // com.beizi.fusion.InterfaceC6627u9.a
            /* JADX INFO: renamed from: a */
            public void mo24727a() {
                AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
                abstractC6803z0.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_CALL_EXPOSURE_CODE, abstractC6803z0.f27863d);
                AbstractC6803z0.this.f27863d.setCallbackExposure();
                if (AbstractC6803z0.this.f27870k != null) {
                    AbstractC6803z0.this.f27870k.mo19435b();
                }
            }

            @Override // com.beizi.fusion.InterfaceC6627u9.a
            /* JADX INFO: renamed from: b */
            public void mo24728b() {
                d.this.f27888b = true;
            }
        }

        public d() {
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6252hc c6252hc) {
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: b */
        public void mo19745b(InterfaceC6813za interfaceC6813za, View view) {
            if (this.f27888b || AbstractC6803z0.this.f27875p == null || AbstractC6803z0.this.f27870k == null) {
                return;
            }
            AbstractC6803z0.this.f27875p.mo21131a(interfaceC6813za, view, AbstractC6803z0.this.f27863d, this.f27889c);
            if (AbstractC6803z0.this.f27876q != null) {
                AbstractC6803z0.this.f27876q.m24655a(AbstractC6803z0.this.mo22557a());
            }
            C6131d3 c6131d3 = AbstractC6803z0.this.f27880u;
            if (c6131d3 != null) {
                c6131d3.m20531b();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: c */
        public void mo19746c(InterfaceC6813za interfaceC6813za, View view) {
            if (AbstractC6803z0.this.f27876q != null) {
                AbstractC6803z0.this.f27876q.m24662d();
            }
            if (AbstractC6803z0.this.f27863d.getShownTimestamp() == 0) {
                AbstractC6803z0.this.f27863d.recordShownTimestamp();
            }
            if (AbstractC6803z0.this.f27863d.isCallbackShown() || AbstractC6803z0.this.f27870k == null) {
                return;
            }
            AbstractC6803z0.this.f27863d.setCallbackShown();
            AbstractC6803z0.this.f27870k.onAdShown();
            AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
            abstractC6803z0.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_SHOW_CODE, abstractC6803z0.f27863d);
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: a */
        public void mo19742a(View view) {
            if (AbstractC6803z0.this.f27876q != null) {
                AbstractC6803z0.this.f27876q.m24661c();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6280ic
        /* JADX INFO: renamed from: b */
        public void mo19744b(View view) {
            if (this.f27887a) {
                return;
            }
            this.f27887a = true;
            InterfaceC6366lf interfaceC6366lfM26196a = AbstractC6803z0.this.m26196a(view);
            if (interfaceC6366lfM26196a != null) {
                interfaceC6366lfM26196a.mo20787a(view);
            }
            AbstractC6803z0.this.f27863d.recordExposureTimestamp();
            C6507q0 c6507q0 = AbstractC6803z0.this.f27867h;
            String strM20687g = AbstractC6803z0.this.f27862c.m20687g();
            EnumC6681w7 enumC6681w7 = EnumC6681w7.EVENT_REPORT_EXPOSURE_CODE;
            c6507q0.m23839a(strM20687g, enumC6681w7);
            AbstractC6803z0 abstractC6803z0 = AbstractC6803z0.this;
            abstractC6803z0.f27874o.mo21975a(InterfaceC6280ic.a.AD_EXPOSURE, abstractC6803z0.f27863d, abstractC6803z0.m26218n());
            AbstractC6803z0 abstractC6803z02 = AbstractC6803z0.this;
            abstractC6803z02.f27866g.mo23826a(enumC6681w7, abstractC6803z02.f27863d);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m26198a(NativeModel nativeModel) {
        f fVar = new f(nativeModel);
        this.f27879t = fVar;
        fVar.m26232a(this.f27860a.getApplicationContext());
    }

    /* JADX INFO: renamed from: b */
    public void m26217b(Map map) {
        if (map != null) {
            BiddingModel3 biddingModel3 = this.f27869j;
            String winURL = biddingModel3 != null ? biddingModel3.getWinURL() : "";
            if (TextUtils.isEmpty(winURL)) {
                return;
            }
            String str = (String) map.get("winPrice");
            String str2 = (String) map.get("secHighPrice");
            String str3 = (String) map.get("adnId");
            C6678w4 c6678w4 = new C6678w4(str, str2, "", str3, (String) map.get("expectPrice"), (String) map.get("auctionPrice"));
            AbstractC6556rm.m24197d("NativeImpl", "上报竞价结果... 竞价成功 竞成价格:" + str + " 次高价: " + str2 + " adn " + str3);
            this.f27863d.setWinPrice(str);
            this.f27863d.setBidResult("1");
            m26200a(winURL, c6678w4);
        }
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: a */
    public void mo22559a(InterfaceC6224gc interfaceC6224gc) {
        this.f27870k = interfaceC6224gc;
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: a */
    public void mo22558a(InterfaceC6113cd interfaceC6113cd) {
        this.f27871l = interfaceC6113cd;
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: a */
    public void mo22560a(InterfaceC6255hf interfaceC6255hf) {
        this.f27872m = interfaceC6255hf;
    }

    /* JADX INFO: renamed from: a */
    public void m26215a(Map map) {
        if (map != null) {
            BiddingModel3 biddingModel3 = this.f27869j;
            String loseURL = biddingModel3 != null ? biddingModel3.getLoseURL() : "";
            if (TextUtils.isEmpty(loseURL)) {
                return;
            }
            String str = (String) map.get("winPrice");
            String str2 = (String) map.get("lossReason");
            String str3 = (String) map.get("secHighPrice");
            String str4 = (String) map.get("adnId");
            C6678w4 c6678w4 = new C6678w4(str, str3, str2, str4, (String) map.get("expectPrice"), (String) map.get("auctionPrice"));
            AbstractC6556rm.m24197d("NativeImpl", "上报竞价结果... 竞价失败 竞成价格:" + str + " 原因: " + str2 + " adn " + str4);
            this.f27863d.setWinPrice(str);
            this.f27863d.setBidResult("0");
            m26200a(loseURL, c6678w4);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m26203b(NativeModel nativeModel) {
        if (nativeModel != null && nativeModel.getIncome() != null) {
            m26201a(nativeModel.getIncome().getOptimizeModelList());
            m26199a(nativeModel.getIncome().getLandingOptimizeModel());
            C6131d3 c6131d3 = new C6131d3(this.f27860a, nativeModel.getIncome().getInvoke());
            this.f27880u = c6131d3;
            c6131d3.m20530a(this.f27864e);
            return;
        }
        C6131d3 c6131d32 = new C6131d3(this.f27860a, 0);
        this.f27880u = c6131d32;
        c6131d32.m20530a(this.f27864e);
    }

    /* JADX INFO: renamed from: a */
    private void m26199a(LandingOptimizeModel landingOptimizeModel) {
        if (landingOptimizeModel == null || !AbstractC6500pl.m23798a(landingOptimizeModel.getRandom())) {
            return;
        }
        C6662vg c6662vg = new C6662vg(this.f27860a, landingOptimizeModel);
        this.f27877r = c6662vg;
        c6662vg.m25016a(this.f27864e);
    }

    /* JADX INFO: renamed from: b */
    public ReportModel3 m26216b(AdItemModel adItemModel) {
        if (adItemModel != null) {
            return adItemModel.getReport();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private void m26201a(List list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        boolean z = false;
        OptimizeModel optimizeModel = (OptimizeModel) list.get(0);
        InterfaceC6390mb interfaceC6390mb = this.f27878s;
        if (interfaceC6390mb != null && interfaceC6390mb.mo23003a("4dcfae5406670c0ebd29c13c287229d7", AbstractC6379m0.m22882e(), 8)) {
            z = true;
        }
        if (optimizeModel == null || !z) {
            return;
        }
        C6183f.m21125a(this.f27860a).m21127a("4dcfae5406670c0ebd29c13c287229d7");
        C6608ti c6608ti = new C6608ti(this.f27860a, optimizeModel);
        this.f27876q = c6608ti;
        c6608ti.m24657a(this.f27864e);
    }

    /* JADX INFO: renamed from: a */
    private void m26200a(String str, C6678w4 c6678w4) {
        new C6010an(this.f27860a, true).m21480a(AbstractC6639ul.m24778a(str, c6678w4.getMacrosReplaceMap()), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public InterfaceC6366lf m26196a(View view) {
        if (view != 0) {
            ScopeExpressContainer expressRoot = view instanceof InterfaceC6309je ? ((InterfaceC6309je) view).getExpressRoot() : null;
            if (view instanceof ScopeExpressContainer) {
                expressRoot = (ScopeExpressContainer) view;
            }
            if (expressRoot != null) {
                return ScopeExpressContainer.C6040d.m19762f(expressRoot);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public NativeModel m26213a(AdItemModel adItemModel) {
        if (adItemModel != null) {
            return adItemModel.getNativeModel();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6815zc m26214a(Object obj, String str, String str2) {
        InterfaceC6815zc interfaceC6815zcM19520a = AbstractC6003ag.m19520a(this.f27860a, str, m26212l());
        if (interfaceC6815zcM19520a != null) {
            if (interfaceC6815zcM19520a instanceof InterfaceC6000ad) {
                this.f27863d.addSensorRecorder(((InterfaceC6000ad) interfaceC6815zcM19520a).mo19514c());
            }
            interfaceC6815zcM19520a.mo21101a(obj, this.f27862c.m20682b());
            NativeModel nativeModelM26213a = m26213a(this.f27861b);
            if (nativeModelM26213a != null) {
                InterfaceC6196fc interfaceC6196fcMo25321a = mo25321a(str2, nativeModelM26213a.getLink() != null ? nativeModelM26213a.getLink().getInteractType() : -1, nativeModelM26213a, m26218n());
                C6608ti c6608ti = this.f27876q;
                if (c6608ti != null) {
                    c6608ti.m24656a(interfaceC6196fcMo25321a, obj);
                }
                C6131d3 c6131d3 = this.f27880u;
                if (c6131d3 != null) {
                    c6131d3.m20529a(interfaceC6196fcMo25321a, obj);
                }
                C6662vg c6662vg = this.f27877r;
                if (c6662vg != null) {
                    c6662vg.m25015a(interfaceC6196fcMo25321a, obj);
                }
                if (interfaceC6196fcMo25321a != null) {
                    interfaceC6815zcM19520a.mo21062a(interfaceC6196fcMo25321a);
                    if (interfaceC6815zcM19520a instanceof InterfaceC6785ya) {
                        InterfaceC6785ya interfaceC6785ya = (InterfaceC6785ya) interfaceC6815zcM19520a;
                        if (interfaceC6785ya.mo20438d() != null) {
                            interfaceC6785ya.mo20438d().mo21045a(this.f27864e);
                        }
                    }
                }
            }
        }
        return interfaceC6815zcM19520a;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC6196fc mo25321a(String str, int i, NativeModel nativeModel, String str2) {
        InterfaceC6757xa interfaceC6757xaMo20438d;
        InterfaceC6196fc interfaceC6196fcM21132a = AbstractC6185f1.m21132a(str, i);
        if (interfaceC6196fcM21132a != null) {
            interfaceC6196fcM21132a.mo20437a(this.f27860a, nativeModel, str2);
            if ((interfaceC6196fcM21132a instanceof InterfaceC6785ya) && (interfaceC6757xaMo20438d = ((InterfaceC6785ya) interfaceC6196fcM21132a).mo20438d()) != null) {
                interfaceC6757xaMo20438d.mo21045a(this.f27865f);
            }
        }
        return interfaceC6196fcM21132a;
    }
}
