package com.kwad.components.core.p1033r;

import androidx.annotation.NonNull;
import com.kwad.components.core.webview.tachikoma.C14157d;
import com.kwad.components.core.webview.tachikoma.TKRenderFailReason;
import com.kwad.components.core.webview.tachikoma.p1044c.C14154x;
import com.kwad.components.core.webview.tachikoma.p1045d.C14160c;
import com.kwad.components.core.webview.tachikoma.p1045d.DialogFragmentC14162e;
import com.kwad.sdk.commercial.model.WebCloseStatus;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1138c.InterfaceC15242c;

/* JADX INFO: renamed from: com.kwad.components.core.r.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13937c extends C14160c {
    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        interfaceC14529t.mo65540c(m64614wu());
    }

    /* JADX INFO: renamed from: wu */
    private C14157d m64614wu() {
        return new C14157d() { // from class: com.kwad.components.core.r.c.1
            @Override // com.kwad.components.core.webview.tachikoma.p1043b.AbstractC14127w, com.kwad.sdk.core.webview.p1138c.InterfaceC15240a
            /* JADX INFO: renamed from: a */
            public final void mo59961a(String str, @NonNull InterfaceC15242c interfaceC15242c) {
                super.mo59961a(str, interfaceC15242c);
                C14154x c14154x = new C14154x();
                c14154x.auz = C13935a.m64598wm().m64611wt() + 1;
                interfaceC15242c.mo64925b(c14154x);
            }
        };
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.C14160c, com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59191a(WebCloseStatus webCloseStatus) {
        super.mo59191a(webCloseStatus);
        if (webCloseStatus.interactSuccess) {
            DialogFragmentC14162e dialogFragmentC14162e = this.auC.asx;
            if (dialogFragmentC14162e != null) {
                dialogFragmentC14162e.dismiss();
                return;
            }
            return;
        }
        this.auC.mActivity.finish();
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.C14160c, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59189a(TKRenderFailReason tKRenderFailReason) {
        super.mo59189a(tKRenderFailReason);
    }
}
