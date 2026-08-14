package com.kwad.components.core.webview.tachikoma.p1045d;

import android.app.Activity;
import com.kwad.components.core.webview.tachikoma.AbstractC14179k;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.components.core.webview.tachikoma.p1047f.InterfaceC14170c;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.sdk.components.InterfaceC14521l;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.mvp.AbstractC15470a;
import com.kwad.sdk.widget.InterfaceC15648g;

/* JADX INFO: renamed from: com.kwad.components.core.webview.tachikoma.d.b */
/* JADX INFO: loaded from: classes5.dex */
public class C14159b extends AbstractC15470a {

    /* JADX INFO: renamed from: Cd */
    public String f59499Cd;

    /* JADX INFO: renamed from: Cj */
    public long f59500Cj;
    public InterfaceC14170c akL;
    public StyleTemplate akN;
    public DialogFragmentC14162e asx;
    public InterfaceC15648g auD;
    public InterfaceC14521l auE;
    public AbstractC14179k auF;
    public boolean auG;
    public DialogFragmentC14162e.a auH;
    public Activity mActivity;
    public AdResultData mAdResultData;

    /* JADX INFO: renamed from: a */
    public final void m65200a(AdResultData adResultData) {
        this.mAdResultData = adResultData;
        this.mAdTemplate = C15134c.m69145r(adResultData);
    }

    @Override // com.kwad.sdk.mvp.AbstractC15470a
    public void release() {
        this.asx = null;
        this.mActivity = null;
        this.auD = null;
    }
}
