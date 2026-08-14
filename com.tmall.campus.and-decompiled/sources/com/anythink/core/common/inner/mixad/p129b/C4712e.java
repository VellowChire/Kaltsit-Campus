package com.anythink.core.common.inner.mixad.p129b;

import android.view.View;
import com.anythink.core.api.ATNativeAdInfo;
import com.anythink.core.common.inner.p136ui.thirdparty.ThirdPartyNativeTemplateView;
import com.anythink.core.common.p145l.p149c.p150a.InterfaceC4831d;
import com.anythink.core.common.p145l.p152e.p153a.InterfaceC4837a;

/* JADX INFO: renamed from: com.anythink.core.common.inner.mixad.b.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4712e extends AbstractC4708a implements InterfaceC4831d {

    /* JADX INFO: renamed from: b */
    View f13955b;

    /* JADX INFO: renamed from: c */
    ATNativeAdInfo.AdPrepareInfo f13956c;

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4831d
    /* JADX INFO: renamed from: a */
    public final View mo10938a() {
        InterfaceC4837a interfaceC4837a = this.f13953a;
        if (interfaceC4837a != null && this.f13955b == null) {
            View view = (View) interfaceC4837a.mo10993a();
            this.f13955b = view;
            if (view instanceof ThirdPartyNativeTemplateView) {
                this.f13956c = ((ThirdPartyNativeTemplateView) view).getAdPrepareInfo();
            }
        }
        return this.f13955b;
    }

    @Override // com.anythink.core.common.p145l.p149c.p150a.InterfaceC4831d
    /* JADX INFO: renamed from: b */
    public final ATNativeAdInfo.AdPrepareInfo mo10939b() {
        return this.f13956c;
    }
}
