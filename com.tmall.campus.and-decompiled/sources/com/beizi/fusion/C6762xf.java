package com.beizi.fusion;

import android.content.Context;
import android.view.View;
import com.beizi.fusion.InterfaceC6169ee;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: renamed from: com.beizi.fusion.xf */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6762xf extends AbstractC6803z0 implements InterfaceC6759xc {

    /* JADX INFO: renamed from: v */
    private final InterfaceC6169ee f27574v;

    /* JADX INFO: renamed from: w */
    private final InterfaceC6254he f27575w;

    /* JADX INFO: renamed from: x */
    private InterfaceC6198fe f27576x;

    /* JADX INFO: renamed from: y */
    private ScopeExpressContainer f27577y;

    public C6762xf(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        super(context, adItemModel, abstractC6138da, adTraceModel);
        this.f27574v = InterfaceC6169ee.a.m21050a(context, abstractC6138da);
        this.f27575w = new b();
    }

    @Override // com.beizi.fusion.InterfaceC6759xc
    /* JADX INFO: renamed from: k */
    public void mo25706k() {
        InterfaceC6169ee interfaceC6169ee = this.f27574v;
        if (interfaceC6169ee != null) {
            if (this.f27861b == null) {
                m25711a(EnumC6661vf.INVALID_MEDIA_STRUCT);
                return;
            }
            if ((interfaceC6169ee instanceof InterfaceC6785ya) && ((InterfaceC6785ya) interfaceC6169ee).mo20438d() != null) {
                ((InterfaceC6785ya) this.f27574v).mo20438d().mo21045a(this.f27575w);
            }
            if (!this.f27574v.mo20493a(this.f27861b)) {
                m25711a(EnumC6661vf.RENDER_PREPARED_ERROR);
            } else {
                this.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_RENDER_CODE, this.f27863d);
                this.f27574v.mo20495c();
            }
        }
    }

    /* JADX INFO: renamed from: com.beizi.fusion.xf$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class b implements InterfaceC6254he {

        /* JADX INFO: renamed from: a */
        private boolean f27578a;

        private b() {
            this.f27578a = false;
        }

        @Override // com.beizi.fusion.InterfaceC5998ab
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void mo19479a(C6226ge c6226ge) {
        }

        @Override // com.beizi.fusion.InterfaceC6254he
        /* JADX INFO: renamed from: f */
        public void mo21823f() {
            if (this.f27578a) {
                return;
            }
            this.f27578a = true;
            C6762xf.this.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_RENDER_FAIL_CODE, C6762xf.this.f27863d);
            C6762xf.this.m25711a(EnumC6661vf.NULL_EXPRESS_VIEW);
        }

        @Override // com.beizi.fusion.InterfaceC6254he
        /* JADX INFO: renamed from: a */
        public void mo21822a(InterfaceC6111cb interfaceC6111cb) {
            InterfaceC6309je interfaceC6309jeMo19553d = interfaceC6111cb.mo19553d();
            if (interfaceC6309jeMo19553d instanceof InterfaceC6085bd) {
                InterfaceC6085bd interfaceC6085bd = (InterfaceC6085bd) interfaceC6309jeMo19553d;
                InterfaceC6815zc interfaceC6815zcM26214a = C6762xf.this.m26214a(interfaceC6111cb.mo19553d(), interfaceC6085bd.getInteractionType(), interfaceC6085bd.getActionType());
                if (interfaceC6815zcM26214a != null) {
                    interfaceC6085bd.bindInteractionForm(interfaceC6815zcM26214a);
                }
            }
        }

        @Override // com.beizi.fusion.InterfaceC6254he
        /* JADX INFO: renamed from: a */
        public void mo21821a() {
            C6762xf.this.f27866g.mo23826a(EnumC6681w7.EVENT_REPORT_RENDER_SUCCESS_CODE, C6762xf.this.f27863d);
            View viewMo22557a = C6762xf.this.mo22557a();
            if (viewMo22557a instanceof ScopeExpressContainer) {
                ScopeExpressContainer scopeExpressContainer = (ScopeExpressContainer) viewMo22557a;
                C6762xf.this.f27863d.setRecorder(ScopeExpressContainer.C6040d.m19762f(scopeExpressContainer));
                C6762xf c6762xf = C6762xf.this;
                ScopeExpressContainer.C6040d.m19752a(scopeExpressContainer, c6762xf.m26216b(c6762xf.f27861b), C6762xf.this.m26221q(), C6762xf.this.m26222r());
                scopeExpressContainer.setVideoConfig(C6762xf.this.f27862c);
                C6762xf.this.m25715b(viewMo22557a);
            }
        }
    }

    @Override // com.beizi.fusion.AbstractC6803z0, com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: b */
    public void mo22561b() {
        super.mo22561b();
        ScopeExpressContainer scopeExpressContainer = this.f27577y;
        if (scopeExpressContainer != null) {
            scopeExpressContainer.onViewDestroy();
            this.f27577y.removeFromParent();
        }
        InterfaceC6169ee interfaceC6169ee = this.f27574v;
        if (interfaceC6169ee != null) {
            interfaceC6169ee.mo20494b();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6334kb
    /* JADX INFO: renamed from: a */
    public View mo22557a() {
        InterfaceC6169ee interfaceC6169ee = this.f27574v;
        if (interfaceC6169ee != null) {
            return interfaceC6169ee.mo20492a();
        }
        return null;
    }

    @Override // com.beizi.fusion.InterfaceC6759xc
    /* JADX INFO: renamed from: a */
    public void mo25705a(InterfaceC6198fe interfaceC6198fe) {
        this.f27576x = interfaceC6198fe;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m25711a(EnumC6661vf enumC6661vf) {
        InterfaceC6198fe interfaceC6198fe = this.f27576x;
        if (interfaceC6198fe != null) {
            interfaceC6198fe.mo21188a(enumC6661vf);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m25715b(View view) {
        if (view instanceof ScopeExpressContainer) {
            this.f27577y = (ScopeExpressContainer) view;
        }
        InterfaceC6198fe interfaceC6198fe = this.f27576x;
        if (interfaceC6198fe != null) {
            interfaceC6198fe.mo21187a(view);
        }
    }
}
