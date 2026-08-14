package com.kwad.components.core.page.p1025d.p1026a;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.p973b.ViewOnClickListenerC13571a;
import com.kwad.components.core.page.p1022a.InterfaceC13848b;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.core.page.d.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13860f extends AbstractC13855a {
    private boolean aeA;
    private ViewOnClickListenerC13571a mTitleBarHelper;

    /* JADX INFO: renamed from: com.kwad.components.core.page.d.a.f$a */
    public interface a {
        /* JADX INFO: renamed from: bx */
        void mo64217bx(int i);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.core.page.p1025d.p1026a.AbstractC13855a, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        C13856b c13856b = this.adZ;
        this.aeA = TextUtils.equals(c13856b.mPageUrl, C15132a.m68815aY(C15136e.m69168eO(c13856b.mAdTemplate)));
        m64256uf();
    }

    private String getTitle() {
        if (!TextUtils.isEmpty(this.adZ.mPageTitle)) {
            return this.adZ.mPageTitle;
        }
        List<AdInfo> list = this.adZ.mAdTemplate.adInfoList;
        if (list != null && list.size() > 0 && this.adZ.mAdTemplate.adInfoList.get(0) != null) {
            return C15132a.m68945cs(C15136e.m69168eO(this.adZ.mAdTemplate));
        }
        return "详情页面";
    }

    /* JADX INFO: renamed from: uf */
    private void m64256uf() {
        ViewOnClickListenerC13571a viewOnClickListenerC13571a = new ViewOnClickListenerC13571a(this.adZ.mRootContainer);
        this.mTitleBarHelper = viewOnClickListenerC13571a;
        viewOnClickListenerC13571a.m62981a(new C13572b(getTitle()));
        this.mTitleBarHelper.m62982ak(true);
        this.mTitleBarHelper.m62980a(new ViewOnClickListenerC13571a.a() { // from class: com.kwad.components.core.page.d.a.f.1
            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: w */
            public final void mo62985w(View view) {
                C13860f.this.m64251B(view);
            }

            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: x */
            public final void mo62986x(View view) {
                C13860f.this.m64252C(view);
            }
        });
        ViewGroup viewGroupM62984ib = this.mTitleBarHelper.m62984ib();
        AdTemplate adTemplate = this.adZ.mAdTemplate;
        int i = 0;
        if (!adTemplate.mIsForceJumpLandingPage && !C15132a.m68910cL(adTemplate) && !C15133b.m69026dP(C15136e.m69168eO(this.adZ.mAdTemplate))) {
            i = 8;
        }
        viewGroupM62984ib.setVisibility(i);
        this.adZ.m64219a(new a() { // from class: com.kwad.components.core.page.d.a.f.2
            @Override // com.kwad.components.core.page.p1025d.p1026a.C13860f.a
            /* JADX INFO: renamed from: bx */
            public final void mo64217bx(int i2) {
                C13860f.this.mTitleBarHelper.m62984ib().setVisibility(i2 == 1 ? 0 : 8);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m64251B(View view) {
        C13856b c13856b = this.adZ;
        if (c13856b != null) {
            c13856b.m64222a(this.aeA, view);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public void m64252C(View view) {
        InterfaceC13848b interfaceC13848b = this.adZ.aeb;
        if (interfaceC13848b != null) {
            interfaceC13848b.mo64154tR();
        }
    }
}
