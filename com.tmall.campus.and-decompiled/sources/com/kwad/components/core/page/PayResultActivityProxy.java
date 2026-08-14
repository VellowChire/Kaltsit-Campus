package com.kwad.components.core.page;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13961d;
import com.kwad.components.core.page.AdWebViewActivityProxy;
import com.kwad.components.core.proxy.AbstractC13916f;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.PayResultActivity;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(PayResultActivity.class)
@Keep
public class PayResultActivityProxy extends AbstractC13916f {
    private static final String TAG = "PayResultActivityProxy";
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
        return true;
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
            C15534c.putComponentProxy(PayResultActivity.class, PayResultActivityProxy.class);
            Intent intent = new Intent(context, (Class<?>) PayResultActivity.class);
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
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C13961d.m64689a(getActivity(), 0, true);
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
        getActivity().getWindow().getDecorView().setSystemUiVisibility(0);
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

    @Override // com.kwad.components.core.proxy.AbstractC13916f
    public String getPageName() {
        return "PayResult";
    }

    @Override // com.kwad.components.core.proxy.AbstractC13916f, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        super.onDestroy();
    }
}
