package com.smartdigimkt.p1309d1;

import android.webkit.WebView;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18082k;
import com.smartdigimkt.p1378o2.InterfaceC18397b;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.sdk.basead.p1406ui.web.WebProgressBarView;

/* JADX INFO: renamed from: com.smartdigimkt.d1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class C17643c implements InterfaceC18397b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC17649i f65442a;

    public C17643c(DialogC17649i dialogC17649i) {
        this.f65442a = dialogC17649i;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void callbackClickResult(C18082k c18082k) {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final AbstractC18074c getBaseAdContent() {
        return null;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final C18016a getBaseAdRequestInfo() {
        return null;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final String getOriginalUrl() {
        return "";
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final WebProgressBarView getWebProgressBarView() {
        return null;
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebFinish() {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebPageFinish(WebView webView, String str) {
        DialogC17649i dialogC17649i = this.f65442a;
        String str2 = dialogC17649i.f65448a;
        if (dialogC17649i.f65470w) {
            return;
        }
        dialogC17649i.f65470w = true;
        DialogC17649i.m76611a(dialogC17649i);
        DialogC17649i dialogC17649i2 = this.f65442a;
        AbstractC19029h.m77932a("1", dialogC17649i2.f65449b, dialogC17649i2.f65450c);
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebPageLoadError(WebView webView, String str) {
        DialogC17649i dialogC17649i = this.f65442a;
        if (dialogC17649i.f65470w) {
            return;
        }
        dialogC17649i.f65470w = true;
        dialogC17649i.f65452e.setVisibility(0);
        dialogC17649i.f65467t.setVisibility(8);
        DialogC17649i dialogC17649i2 = this.f65442a;
        AbstractC19029h.m77932a("2", dialogC17649i2.f65449b, dialogC17649i2.f65450c);
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void onWebPageStart(WebView webView, String str) {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final void recordRedirectUrl(String str) {
    }

    @Override // com.smartdigimkt.p1378o2.InterfaceC18397b
    public final boolean supportDeeplinkJump() {
        return true;
    }
}
