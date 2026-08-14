package com.beizi.fusion;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.link.LinkModel;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.LandingPageWebView;
import com.beizi.fusion.asnp.adn.p237ad.p238ad.nativead.render.view.asnp.prefab.ScopeExpressContainer;

/* JADX INFO: renamed from: com.beizi.fusion.j1 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6296j1 extends AbstractC6305ja {

    /* JADX INFO: renamed from: com.beizi.fusion.j1$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f24641a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ViewGroup f24642b;

        public a(View view, ViewGroup viewGroup) {
            this.f24641a = view;
            this.f24642b = viewGroup;
        }

        @Override // java.lang.Runnable
        public void run() {
            LandingPageWebView landingPageWebView = new LandingPageWebView(this.f24641a.getContext());
            LinkModel link = C6296j1.this.f23358b != null ? C6296j1.this.f23358b.getLink() : null;
            if (link == null || TextUtils.isEmpty(link.getLandingPageURL())) {
                return;
            }
            this.f24642b.addView(landingPageWebView, new ViewGroup.LayoutParams(-1, -1));
            landingPageWebView.setAllowDeeplinkDirect(!link.shouldWebIntercept());
            landingPageWebView.loadUrl(link.getLandingPageURL());
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m22196b(LinkModel linkModel) {
        if (linkModel == null) {
            return false;
        }
        C6321jq c6321jqM22460a = C6321jq.m22460a(this.f23359c);
        if (c6321jqM22460a.m22463a(linkModel.getWxOriginalId(), linkModel.getWxProgramPath(), linkModel.getWxExtraData())) {
            return true;
        }
        return c6321jqM22460a.m22466b(linkModel.getWxNativeCanvas());
    }

    @Override // com.beizi.fusion.AbstractC6305ja
    /* JADX INFO: renamed from: a */
    public void mo21284a(LinkModel linkModel, View view, int i) {
        if (linkModel == null || view == null || view.getContext() == null || m22196b(linkModel) || i == InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER.getEventCode()) {
            return;
        }
        m22197a(view.getContext(), linkModel);
    }

    /* JADX INFO: renamed from: a */
    public Bundle mo21989a(LinkModel linkModel) {
        return new Bundle();
    }

    /* JADX INFO: renamed from: a */
    public void m22197a(Context context, LinkModel linkModel) {
        m22194a(context, linkModel.getLandingPageURL(), mo21989a(linkModel));
    }

    /* JADX INFO: renamed from: a */
    private void m22194a(Context context, String str, Bundle bundle) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        AbstractC6818zf.m26316a(context, str, bundle);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public void m22198a(View view) {
        ScopeExpressContainer expressRoot;
        ViewGroup viewGroupM19763g;
        if (view instanceof ScopeExpressContainer) {
            expressRoot = (ScopeExpressContainer) view;
        } else {
            expressRoot = view instanceof InterfaceC6309je ? ((InterfaceC6309je) view).getExpressRoot() : null;
        }
        if (expressRoot == null || (viewGroupM19763g = ScopeExpressContainer.C6040d.m19763g(expressRoot)) == null) {
            return;
        }
        viewGroupM19763g.post(new a(view, viewGroupM19763g));
    }
}
