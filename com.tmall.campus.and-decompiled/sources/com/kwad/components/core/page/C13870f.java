package com.kwad.components.core.page;

import android.app.Activity;
import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.p1005n.AbstractC13776d;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.page.p1023b.C13850a;
import com.kwad.components.core.page.p1025d.p1026a.C13856b;
import com.kwad.components.offline.api.core.adInnerEc.ExternalExitListener;
import com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.page.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C13870f extends AbstractC13776d<C13856b> implements YodaWebPageListener {
    private static final Set<WeakReference<C13870f>> adE = new HashSet();
    private AdWebViewActivityProxy.C13832a adC;
    private ExternalExitListener adD;
    private WebView ade;
    private AdTemplate mAdTemplate;
    private Context mContext;
    private String mPageTitle;
    private String mPageUrl;

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: a */
    public final void mo59078a(@NonNull ViewGroup viewGroup) {
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final void initData() {
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onPageFinished() {
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: tq */
    public final ViewGroup mo63966tq() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public static void m64310a(WebView webView, C13572b c13572b) {
        C13870f c13870fM64309a = m64309a(webView);
        if (c13870fM64309a != null) {
            c13870fM64309a.m64311b(c13572b);
        }
    }

    /* JADX INFO: renamed from: a */
    private static C13870f m64309a(WebView webView) {
        C13870f c13870f;
        WebView webView2;
        if (webView == null) {
            return null;
        }
        for (WeakReference<C13870f> weakReference : adE) {
            if (weakReference != null && weakReference.get() != null && (c13870f = weakReference.get()) != null && (webView2 = c13870f.ade) != null && webView.equals(webView2)) {
                return c13870f;
            }
        }
        return null;
    }

    public C13870f(@NonNull Context context) {
        super(context);
    }

    /* JADX INFO: renamed from: c */
    public final void m64314c(Context context, AdWebViewActivityProxy.C13832a c13832a) {
        this.adC = c13832a;
        this.mContext = context;
        this.mAdTemplate = c13832a.getAdTemplate();
        this.mPageUrl = c13832a.m64168tT();
        this.mPageTitle = c13832a.m64167tS();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final int getLayoutId() {
        return C14385R.layout.ksad_merchant_landing_view;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: ub, reason: merged with bridge method [inline-methods] */
    public C13856b mo59082an() {
        C13856b c13856b = new C13856b();
        c13856b.mContext = this.mContext;
        c13856b.mAdTemplate = this.mAdTemplate;
        c13856b.adC = this.adC;
        c13856b.mPageTitle = this.mPageTitle;
        c13856b.mPageUrl = this.mPageUrl;
        c13856b.mRootContainer = this.f59332oC;
        c13856b.aea = this.ade;
        return c13856b;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    @NonNull
    public final Presenter onCreatePresenter() {
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13850a());
        return presenter;
    }

    /* JADX INFO: renamed from: b */
    private void m64311b(C13572b c13572b) {
        T t = this.abm;
        if (t == 0 || ((C13856b) t).aeg == null) {
            return;
        }
        ((C13856b) t).aeg.m62981a(c13572b);
    }

    /* JADX INFO: renamed from: b */
    public final void m64313b(Activity activity) {
        FrameLayout frameLayout = (FrameLayout) this.f59332oC.findViewById(C14385R.id.ksad_merchant_web_container);
        WebView webViewM63448a = C13637f.m63448a(activity, this, this.adD);
        this.ade = webViewM63448a;
        if (webViewM63448a != null) {
            frameLayout.addView(webViewM63448a, -1, -1);
        }
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onReceivedError() {
        C14994c.m68256w("MerchantLandingPageView", "onReceivedError");
        C13753a.m63924m(this.mAdTemplate, this.mPageUrl);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onPagePause() {
        C14994c.m68256w("MerchantLandingPageView", "onPagePause");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onPageResume() {
        C14994c.m68256w("MerchantLandingPageView", "onPageFinished");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onBackground() {
        C14994c.m68256w("MerchantLandingPageView", "onBackground");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onForeground() {
        C14994c.m68256w("MerchantLandingPageView", "onForeground");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onLeave() {
        C14994c.m68256w("MerchantLandingPageView", "onLeave");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onReentry() {
        C14994c.m68256w("MerchantLandingPageView", "onReentry");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onVisibleChange(boolean z) {
        C14994c.m68256w("MerchantLandingPageView", "onVisibleChange " + z);
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final void onLoadPage() {
        C14994c.m68256w("MerchantLandingPageView", "onLoadPage");
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        C14994c.m68256w("MerchantLandingPageView", "onKey " + i + TextNode.PADDING_TEXT + keyEvent.getAction());
        return false;
    }

    @Override // com.kwad.components.offline.api.core.adInnerEc.YodaWebPageListener
    public final boolean overrideUrlLoading(WebView webView, String str) {
        C14994c.m68256w("MerchantLandingPageView", "overrideUrlLoading url:" + str);
        return true;
    }

    public final void setExternalExitListener(ExternalExitListener externalExitListener) {
        this.adD = externalExitListener;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: af */
    public final void mo59666af() {
        WebView webView = this.ade;
        if (webView != null) {
            webView.destroy();
            this.ade = null;
        }
        ((C13856b) this.abm).aea = null;
        this.mContext = null;
        super.mo59666af();
    }
}
