package com.kwad.components.core.page;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.live.p999i.C13716c;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.WebPageActivity;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15578bd;
import com.kwad.sdk.utils.C15599by;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(WebPageActivity.class)
@Keep
public class WebPageActivityProxy extends AbstractC13916f {
    private static final String TAG = "WebPageActivityProxy";
    private int mLandingPageType;
    private C13870f mMerchantLandingPageView;
    private String mPageTitle;
    private String mPageUrl;
    private ViewGroup mRootContainer;

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int getLayoutId() {
        return 0;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public boolean needAdaptionScreen() {
        return false;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public int onSetActivityTheme() {
        return -1;
    }

    public static void launch(Context context, AdWebViewActivityProxy.C13832a c13832a) {
        C14994c.m68247d(TAG, "launch: pageUrl: " + c13832a.m64168tT() + ", context: " + context);
        if (context == null || TextUtils.isEmpty(c13832a.m64168tT())) {
            return;
        }
        try {
            C15534c.putComponentProxy(WebPageActivity.class, WebPageActivityProxy.class);
            Intent intent = new Intent(context, (Class<?>) WebPageActivity.class);
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            intent.putExtra(AdWebViewActivityProxy.KEY_PAGE_TITLE, c13832a.m64167tS());
            intent.putExtra(AdWebViewActivityProxy.KEY_LANDING_PAGE_TYPE, c13832a.m64169tU());
            intent.putExtra(AdWebViewActivityProxy.KEY_PAGE_URL, c13832a.m64168tT());
            C14994c.m68247d(TAG, "launch: startActivity: " + c13832a.m64168tT());
            context.startActivity(intent);
        } catch (Throwable th) {
            C14994c.m68247d(TAG, "launch: startActivity error " + th.getMessage());
            C14994c.printStackTraceOnly(th);
            if (C15472o.m70427Gs().m70445Fu()) {
                ServiceProvider.reportSdkCaughtException(th);
                return;
            }
            throw th;
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        setWebPagePageUI();
    }

    private void setWebPagePageUI() {
        C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.page.WebPageActivityProxy.1
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[1];
                boolean zM63754a = C13716c.m63754a(WebPageActivityProxy.this.getActivity(), WebPageActivityProxy.this.getWindow(), iArr);
                int i = iArr[0];
                C14994c.m68249e(WebPageActivityProxy.TAG, "jky web page postOnUiThread isNavBarVisible: " + zM63754a);
                View viewFindViewById = WebPageActivityProxy.this.findViewById(R.id.content);
                Rect rect = new Rect();
                viewFindViewById.getWindowVisibleDisplayFrame(rect);
                int iM66657g = C14445a.m66657g(WebPageActivityProxy.this.getActivity());
                boolean z = iM66657g >= rect.bottom;
                C14994c.m68249e(WebPageActivityProxy.TAG, "jky web page postOnUiThread getWindowVisibleDisplayFrame rect: " + rect + ", screenHeight: " + iM66657g + " ,needSetPadding: " + z);
                if (!C15578bd.m71078Wc() && z) {
                    int iM66663l = C14445a.m66663l(WebPageActivityProxy.this.getActivity());
                    C14994c.m68247d(WebPageActivityProxy.TAG, "naviBarHeight = " + iM66663l + ", naviBarHeightFromViewHeight: " + i);
                    viewFindViewById.setPadding(0, 0, 0, Math.max(i, iM66663l));
                } else if (!z) {
                    viewFindViewById.setPadding(0, 0, 0, 0);
                }
                WebPageActivityProxy.this.getWindow().setNavigationBarColor(-16777216);
            }
        });
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initData() {
        this.mPageTitle = getIntent().getStringExtra(AdWebViewActivityProxy.KEY_PAGE_TITLE);
        this.mLandingPageType = getIntent().getIntExtra(AdWebViewActivityProxy.KEY_LANDING_PAGE_TYPE, 0);
        this.mPageUrl = getIntent().getStringExtra(AdWebViewActivityProxy.KEY_PAGE_URL);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public void initView() {
        setContentView(C14385R.layout.ksad_activity_merchant);
        initContentView();
    }

    private void initContentView() {
        C14994c.m68247d(TAG, "initContentView call mLandingPageType: " + this.mLandingPageType);
        this.mRootContainer = (ViewGroup) findViewById(C14385R.id.ksad_land_page_root);
        AdWebViewActivityProxy.C13832a c13832aM64184ua = new AdWebViewActivityProxy.C13832a.a().m64179aY(this.mPageTitle).m64180aZ(this.mPageUrl).m64182bv(this.mLandingPageType).m64184ua();
        C13870f c13870f = new C13870f(this.mContext);
        c13870f.m64314c(this.mContext, c13832aM64184ua);
        c13870f.m64313b(getActivity());
        this.mMerchantLandingPageView = c13870f;
        this.mRootContainer.addView(c13870f);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C13868e.m64302b(getWindow());
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return "WebPage";
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        super.onDestroy();
    }
}
