package com.beizi.fusion;

import android.content.Context;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.AdItemModel;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.trace.AdTraceModel;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: renamed from: com.beizi.fusion.a1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5988a1 implements InterfaceC6362lb {

    /* JADX INFO: renamed from: a */
    protected final InterfaceC6334kb f22738a;

    /* JADX INFO: renamed from: com.beizi.fusion.a1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class a implements InterfaceC6255hf, InterfaceC6113cd, InterfaceC6788yd {

        /* JADX INFO: renamed from: a */
        private InterfaceC6631ud f22739a;

        /* JADX INFO: renamed from: b */
        private InterfaceC6659vd f22740b;

        /* JADX INFO: renamed from: c */
        private InterfaceC6760xd f22741c;

        /* JADX INFO: renamed from: a */
        public void m19431a(InterfaceC6631ud interfaceC6631ud) {
            this.f22739a = interfaceC6631ud;
        }

        @Override // com.beizi.fusion.InterfaceC6224gc
        /* JADX INFO: renamed from: b */
        public void mo19435b() {
            InterfaceC6631ud interfaceC6631ud = this.f22739a;
            if (interfaceC6631ud != null) {
                interfaceC6631ud.mo20658b();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6255hf
        /* JADX INFO: renamed from: d */
        public void mo19436d() {
            InterfaceC6760xd interfaceC6760xd = this.f22741c;
            if (interfaceC6760xd != null) {
                interfaceC6760xd.mo20659d();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6255hf
        /* JADX INFO: renamed from: e */
        public void mo19437e() {
            InterfaceC6760xd interfaceC6760xd = this.f22741c;
            if (interfaceC6760xd != null) {
                interfaceC6760xd.mo20660e();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6113cd
        /* JADX INFO: renamed from: f */
        public void mo19438f() {
        }

        @Override // com.beizi.fusion.InterfaceC6255hf
        /* JADX INFO: renamed from: g */
        public void mo19439g() {
            InterfaceC6760xd interfaceC6760xd = this.f22741c;
            if (interfaceC6760xd != null) {
                interfaceC6760xd.mo20662g();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6113cd
        public void onAdClicked() {
            InterfaceC6659vd interfaceC6659vd = this.f22740b;
            if (interfaceC6659vd != null) {
                interfaceC6659vd.onAdClicked();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6224gc
        public void onAdClosed() {
            InterfaceC6631ud interfaceC6631ud = this.f22739a;
            if (interfaceC6631ud != null) {
                interfaceC6631ud.onAdClosed();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6224gc
        public void onAdShown() {
            InterfaceC6631ud interfaceC6631ud = this.f22739a;
            if (interfaceC6631ud != null) {
                interfaceC6631ud.onAdShown();
            }
        }

        /* JADX INFO: renamed from: a */
        public void m19432a(InterfaceC6659vd interfaceC6659vd) {
            this.f22740b = interfaceC6659vd;
        }

        /* JADX INFO: renamed from: a */
        public void m19433a(InterfaceC6760xd interfaceC6760xd) {
            this.f22741c = interfaceC6760xd;
        }

        @Override // com.beizi.fusion.InterfaceC6255hf
        /* JADX INFO: renamed from: a */
        public void mo19429a() {
            InterfaceC6760xd interfaceC6760xd = this.f22741c;
            if (interfaceC6760xd != null) {
                interfaceC6760xd.mo20655a();
            }
        }

        @Override // com.beizi.fusion.InterfaceC6255hf
        /* JADX INFO: renamed from: a */
        public void mo19430a(int i) {
            InterfaceC6760xd interfaceC6760xd = this.f22741c;
            if (interfaceC6760xd != null) {
                interfaceC6760xd.mo20656a(i);
            }
        }

        @Override // com.beizi.fusion.InterfaceC6788yd
        /* JADX INFO: renamed from: a */
        public void mo19434a(String str) {
            if (this.f22739a != null) {
                throw null;
            }
        }
    }

    public AbstractC5988a1(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel) {
        this.f22738a = mo19423a(context, adItemModel, abstractC6138da, adTraceModel);
    }

    /* JADX INFO: renamed from: a */
    public abstract InterfaceC6334kb mo19423a(Context context, AdItemModel adItemModel, AbstractC6138da abstractC6138da, AdTraceModel adTraceModel);

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: b */
    public void mo19424b() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb != null) {
            interfaceC6334kb.mo22561b();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: e */
    public Map mo19425e() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null ? interfaceC6334kb.mo22562e() : Collections.EMPTY_MAP;
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: f */
    public InterfaceC6462ob mo19426f() {
        return this.f22738a.mo22563f();
    }

    @Override // com.beizi.fusion.InterfaceC6362lb
    /* JADX INFO: renamed from: j */
    public boolean mo19427j() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        return interfaceC6334kb != null && interfaceC6334kb.mo22564j();
    }

    /* JADX INFO: renamed from: k */
    public final void m19428k() {
        InterfaceC6334kb interfaceC6334kb = this.f22738a;
        if (interfaceC6334kb instanceof AbstractC6803z0) {
            ((AbstractC6803z0) interfaceC6334kb).m26220p();
        }
    }
}
