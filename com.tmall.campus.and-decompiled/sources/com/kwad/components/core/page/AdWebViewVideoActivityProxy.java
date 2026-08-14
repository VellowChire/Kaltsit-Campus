package com.kwad.components.core.page;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.p1037t.C13961d;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.p973b.ViewOnClickListenerC13571a;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.splitLandingPage.C13881a;
import com.kwad.components.core.page.widget.DialogC13885a;
import com.kwad.components.core.proxy.AbstractC13919i;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.core.KsAdSdkDynamicImpl;
import com.kwad.sdk.api.proxy.app.AdWebViewActivity;
import com.kwad.sdk.api.proxy.app.BaseFragmentActivity;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.widget.DownloadProgressBar;
import com.kwad.sdk.wrapper.C15668m;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
@KsAdSdkDynamicImpl(AdWebViewActivity.class)
@Keep
public class AdWebViewVideoActivityProxy extends AbstractC13919i {
    private static final String KEY_AD_RESULT_CACHE_IDX = "key_ad_result_cache_idx";
    public static final String KEY_REPORTED = "key_reported";
    public static boolean showingAdWebViewVideoActivity = false;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private C13849b mFragment;
    private Dialog mKsExitInterceptDialog;
    private DownloadProgressBar mProgressbar;
    private C13881a mSplitLandingPage;
    private ViewOnClickListenerC13571a mTitleBarHelper;
    private ViewGroup mWebDownloadContainer;

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(BaseFragmentActivity.FragmentActivity3.class, AdWebViewVideoActivityProxy.class);
    }

    public static void launch(Context context, AdTemplate adTemplate) {
        if (context == null || adTemplate == null) {
            return;
        }
        Intent intent = new Intent(context, (Class<?>) BaseFragmentActivity.FragmentActivity3.class);
        if (!(context instanceof Activity)) {
            intent.setFlags(268435456);
        }
        intent.putExtra("key_ad_result_cache_idx", C13579f.m63023oU().m63027l(adTemplate.createAdResultData()));
        intent.putExtra(KEY_REPORTED, adTemplate.mPvReported);
        context.startActivity(intent);
        Activity activityFromContext = C15668m.getActivityFromContext(context);
        if (activityFromContext != null) {
            activityFromContext.overridePendingTransition(0, 0);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPreCreate(@Nullable Bundle bundle) {
        super.onPreCreate(bundle);
        try {
            getIntent().removeExtra("key_template");
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(Bundle bundle) {
        try {
            super.onCreate(bundle);
            setContentView(C14385R.layout.ksad_activity_ad_video_webview);
            showingAdWebViewVideoActivity = true;
            try {
                this.mAdTemplate = C13579f.m63023oU().m63025d(getIntent().getIntExtra("key_ad_result_cache_idx", 0), true).getFirstAdTemplate();
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
            AdTemplate adTemplate = this.mAdTemplate;
            if (adTemplate != null) {
                adTemplate.mPvReported = getIntent().getBooleanExtra(KEY_REPORTED, false);
                initView();
            } else {
                finish();
            }
        } catch (Throwable th2) {
            ServiceProvider.reportSdkCaughtException(th2);
        }
    }

    private void initView() {
        String strM68945cs;
        this.mProgressbar = (DownloadProgressBar) findViewById(C14385R.id.ksad_web_download_progress);
        this.mWebDownloadContainer = (ViewGroup) findViewById(C14385R.id.ksad_web_download_container);
        final AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        if (C15132a.m68802aL(adInfoM69168eO)) {
            this.mWebDownloadContainer.setVisibility(0);
            this.mApkDownloadHelper = new C13609d(this.mAdTemplate, new AbstractC15004a() { // from class: com.kwad.components.core.page.AdWebViewVideoActivityProxy.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    AdWebViewVideoActivityProxy.this.mProgressbar.setProgress(100.0f);
                    AdWebViewVideoActivityProxy.this.mProgressbar.setText(C15132a.m68801aK(adInfoM69168eO));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    AdWebViewVideoActivityProxy.this.mProgressbar.setProgress(i);
                    AdWebViewVideoActivityProxy.this.mProgressbar.setText(C15132a.m68987eF(i));
                }

                @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                public final void onPaused(int i) {
                    AdWebViewVideoActivityProxy.this.mProgressbar.setProgress(i);
                    AdWebViewVideoActivityProxy.this.mProgressbar.setText(C15132a.m68988eG(i));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    AdWebViewVideoActivityProxy.this.mProgressbar.setProgress(100.0f);
                    AdWebViewVideoActivityProxy.this.mProgressbar.setText(C15132a.m68907cK(AdWebViewVideoActivityProxy.this.mAdTemplate));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    AdWebViewVideoActivityProxy.this.mProgressbar.setProgress(100.0f);
                    AdWebViewVideoActivityProxy.this.mProgressbar.setText(C15132a.m68822af(adInfoM69168eO));
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    AdWebViewVideoActivityProxy.this.mProgressbar.setProgress(100.0f);
                    AdWebViewVideoActivityProxy.this.mProgressbar.setText(C15132a.m68801aK(adInfoM69168eO));
                }
            });
            this.mProgressbar.setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.AdWebViewVideoActivityProxy.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C14552c.m67123a(AdWebViewVideoActivityProxy.this.mAdTemplate, 50, (C15557al.a) null);
                    C13606a.m63178a(AdWebViewVideoActivityProxy.this.getAdClickConfig(true));
                }
            });
        } else {
            this.mWebDownloadContainer.setVisibility(8);
        }
        List<AdInfo> list = this.mAdTemplate.adInfoList;
        if (list != null && list.size() > 0 && this.mAdTemplate.adInfoList.get(0) != null) {
            strM68945cs = C15132a.m68945cs(C15136e.m69168eO(this.mAdTemplate));
        } else {
            strM68945cs = "详情页面";
        }
        ViewOnClickListenerC13571a viewOnClickListenerC13571a = new ViewOnClickListenerC13571a((ViewGroup) findViewById(C14385R.id.ksad_kwad_web_title_bar));
        this.mTitleBarHelper = viewOnClickListenerC13571a;
        viewOnClickListenerC13571a.m62980a(new ViewOnClickListenerC13571a.a() { // from class: com.kwad.components.core.page.AdWebViewVideoActivityProxy.3
            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: w */
            public final void mo62985w(View view) {
                AdWebViewVideoActivityProxy.this.onBackPressed();
            }

            @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
            /* JADX INFO: renamed from: x */
            public final void mo62986x(View view) {
                AdWebViewVideoActivityProxy.this.finish();
            }
        });
        this.mTitleBarHelper.m62981a(new C13572b(strM68945cs));
        C15564as.m71006dD(getActivity());
        C13961d.m64689a(getActivity(), 0, true);
        int i = C14385R.id.ksad_recycler_container;
        if (C14969e.m68133Jk() != 0) {
            C13881a c13881aM64339aZ = C13881a.m64339aZ(this.mAdTemplate);
            this.mSplitLandingPage = c13881aM64339aZ;
            c13881aM64339aZ.setApkDownloadHelper(this.mApkDownloadHelper);
            getSupportFragmentManager().beginTransaction().replace(i, this.mSplitLandingPage).commitAllowingStateLoss();
            return;
        }
        C13849b c13849bM64193aX = C13849b.m64193aX(this.mAdTemplate);
        this.mFragment = c13849bM64193aX;
        c13849bM64193aX.setApkDownloadHelper(this.mApkDownloadHelper);
        getSupportFragmentManager().beginTransaction().replace(i, this.mFragment).commitAllowingStateLoss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public C13606a.a getAdClickConfig(boolean z) {
        return new C13606a.a(getActivity()).m63221as(z).m63226ax(true).m63222at(false).m63206aJ(this.mAdTemplate).m63224av(false);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
        showingAdWebViewVideoActivity = true;
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        showingAdWebViewVideoActivity = false;
        overridePendingTransition(0, 0);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            Dialog dialog = this.mKsExitInterceptDialog;
            if (dialog != null && dialog.isShowing()) {
                this.mKsExitInterceptDialog.dismiss();
            }
            super.onDestroy();
            showingAdWebViewVideoActivity = false;
            C13609d c13609d = this.mApkDownloadHelper;
            if (c13609d != null) {
                c13609d.clear();
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    private boolean isFormAdExitInterceptEnable() {
        if (this.mAdTemplate == null) {
            return false;
        }
        if (C14969e.m68126JU() && this.mAdTemplate.mIsFromContent) {
            return true;
        }
        return C14969e.m68127JV() && !this.mAdTemplate.mIsFromContent;
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i
    public String getPageName() {
        return "AdWebViewVideoActivityProxy";
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onBackPressed() {
        C13881a c13881a = this.mSplitLandingPage;
        if (c13881a == null || !c13881a.onBackPressed()) {
            C13881a c13881a2 = this.mSplitLandingPage;
            if (c13881a2 != null) {
                c13881a2.m64348uP();
            }
            C13849b c13849b = this.mFragment;
            if (c13849b == null || !c13849b.onBackPressed()) {
                showWaitDialog();
            } else {
                super.onBackPressed();
            }
        }
    }

    private void showWaitDialog() {
        if (isFormAdExitInterceptEnable()) {
            showDialog();
        } else {
            finish();
        }
    }

    private void showDialog() {
        if (this.mKsExitInterceptDialog == null) {
            this.mKsExitInterceptDialog = buildDialog();
        }
        C14552c.m67139b(this.mAdTemplate, 103, (JSONObject) null);
        this.mKsExitInterceptDialog.show();
    }

    private DialogC13885a buildDialog() {
        return new DialogC13885a(getActivity(), new DialogC13885a.a() { // from class: com.kwad.components.core.page.AdWebViewVideoActivityProxy.4
            @Override // com.kwad.components.core.page.widget.DialogC13885a.a
            /* JADX INFO: renamed from: a */
            public final void mo60444a(DialogInterface dialogInterface) {
                C14552c.m67200t(AdWebViewVideoActivityProxy.this.mAdTemplate, 104);
                dialogInterface.dismiss();
            }

            @Override // com.kwad.components.core.page.widget.DialogC13885a.a
            /* JADX INFO: renamed from: b */
            public final void mo60445b(DialogInterface dialogInterface) {
                AdWebViewVideoActivityProxy.super.onBackPressed();
                C14552c.m67200t(AdWebViewVideoActivityProxy.this.mAdTemplate, 105);
            }

            @Override // com.kwad.components.core.page.widget.DialogC13885a.a
            /* JADX INFO: renamed from: c */
            public final void mo60446c(DialogInterface dialogInterface) {
                C14552c.m67200t(AdWebViewVideoActivityProxy.this.mAdTemplate, 106);
                dialogInterface.dismiss();
            }
        });
    }
}
