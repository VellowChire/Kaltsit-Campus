package com.kwad.components.core.p1034s.p1035a;

import com.kwad.components.core.p1005n.C13771a;
import com.kwad.components.core.webview.tachikoma.AbstractC14179k;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.components.InterfaceC14523n;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.view.AdBaseFrameLayout;

/* JADX INFO: renamed from: com.kwad.components.core.s.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C13955b extends C13771a {
    public StyleTemplate akN;
    public InterfaceC14523n akQ;
    public AbstractC14179k akR;
    public AdResultData mAdResultData;
    public AdBaseFrameLayout mRootContainer;

    /* JADX INFO: renamed from: a */
    public final void m64664a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    public C13955b(C13954a c13954a) {
        super(c13954a);
    }
}
