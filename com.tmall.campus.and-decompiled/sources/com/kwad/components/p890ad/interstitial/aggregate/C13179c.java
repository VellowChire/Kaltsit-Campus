package com.kwad.components.p890ad.interstitial.aggregate;

import android.content.Context;
import android.util.AttributeSet;
import com.kwad.components.core.webview.tachikoma.p1047f.AbstractC14174g;
import com.kwad.components.p890ad.interstitial.p929h.C13206c;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.aggregate.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13179c extends C13206c {
    public C13179c(Context context) {
        this(context, null);
    }

    private C13179c(Context context, AttributeSet attributeSet) {
        super(context, null);
        setTkLoadListenerAdapter(new AbstractC14174g() { // from class: com.kwad.components.ad.interstitial.aggregate.c.1
            @Override // com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14169b
            /* JADX INFO: renamed from: x */
            public final void mo60054x(String str) {
                if ("tk_interstitial".equals(str)) {
                    C13178b c13178b = new C13178b(C13179c.this.mContext);
                    c13178b.mo60194a(C13179c.this.mAdResultData, C13179c.this.f56116lx, C13179c.this.f56114ce, C13179c.this.f56115ls, 0, false);
                    C13179c.this.f56124oC.removeAllViews();
                    C13179c.this.f56124oC.addView(c13178b);
                }
            }
        });
    }

    @Override // com.kwad.components.p890ad.interstitial.p929h.C13206c
    /* JADX INFO: renamed from: a */
    public final void mo60204a(AdResultData adResultData, int i) {
        List<AdTemplate> adTemplateList = adResultData.getAdTemplateList();
        if (adTemplateList != null && i < adTemplateList.size()) {
            this.mAdTemplate = adTemplateList.get(i);
        } else {
            this.mAdTemplate = C15134c.m69145r(adResultData);
        }
        this.mAdResultData = adResultData;
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
    }
}
