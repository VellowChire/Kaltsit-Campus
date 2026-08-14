package com.kwad.components.core.page;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.p973b.C13572b;
import com.kwad.components.core.p973b.ViewOnClickListenerC13571a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.playable.C13907a;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.proxy.AbstractC13919i;
import com.kwad.components.core.webview.jshandler.C14052as;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.proxy.app.BaseFragmentActivity;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.view.AdBaseFrameLayout;
import com.kwad.sdk.core.webview.KsAdWebView;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.service.ServiceProvider;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.page.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13846a extends AbstractC13919i implements ViewOnClickListenerC13571a.a, C14052as.b {
    private boolean add = true;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private AdBaseFrameLayout mRootContainer;
    private ViewOnClickListenerC13571a mTitleBarHelper;

    /* JADX INFO: renamed from: sA */
    private C13907a f59346sA;

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        C15534c.putComponentProxy(BaseFragmentActivity.FragmentActivity8.class, C13846a.class);
    }

    public static void launch(Context context, AdTemplate adTemplate) {
        C15534c.putComponentProxy(BaseFragmentActivity.FragmentActivity8.class, C13846a.class);
        Intent intent = new Intent(context, (Class<?>) BaseFragmentActivity.FragmentActivity8.class);
        intent.putExtra("key_template_json", adTemplate.toJson().toString());
        context.startActivity(intent);
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onCreate(@Nullable Bundle bundle) {
        try {
            super.onCreate(bundle);
            getActivity().setTheme(C14385R.style.Theme_AppCompat_Light_NoActionBar);
            setContentView(C14385R.layout.ksad_activity_playable);
            m64186b(getIntent());
            this.mRootContainer = (AdBaseFrameLayout) findViewById(C14385R.id.ksad_playable_activity_root);
            KsAdWebView ksAdWebView = (KsAdWebView) findViewById(C14385R.id.ksad_playable_webview);
            m64187tM();
            C13907a c13907a = new C13907a(ksAdWebView);
            this.f59346sA = c13907a;
            c13907a.m64506a(this.mAdTemplate, this.mRootContainer, this.mApkDownloadHelper);
            this.f59346sA.m64505a(this);
            this.f59346sA.m64512vy();
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: tM */
    private void m64187tM() {
        ViewOnClickListenerC13571a viewOnClickListenerC13571a = new ViewOnClickListenerC13571a(this.mRootContainer);
        this.mTitleBarHelper = viewOnClickListenerC13571a;
        viewOnClickListenerC13571a.m62980a(this);
        this.mTitleBarHelper.m62981a(new C13572b(""));
    }

    /* JADX INFO: renamed from: b */
    private void m64186b(Intent intent) {
        String stringExtra = intent.getStringExtra("key_template_json");
        if (TextUtils.isEmpty(stringExtra)) {
            return;
        }
        try {
            this.mAdTemplate = new AdTemplate();
            this.mAdTemplate.parseJson(new JSONObject(stringExtra));
            this.mApkDownloadHelper = new C13609d(this.mAdTemplate);
        } catch (Exception e) {
            C14994c.printStackTraceOnly(e);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onDestroy() {
        try {
            super.onDestroy();
            this.f59346sA.m64508b(this);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i, com.kwad.sdk.api.proxy.IActivityProxy
    public void onResume() {
        super.onResume();
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onStart() {
        super.onStart();
        try {
            if (Build.VERSION.SDK_INT >= 35) {
                getWindow().getDecorView().setSystemUiVisibility(getWindow().getDecorView().getSystemUiVisibility() | 8192);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onPause() {
        super.onPause();
    }

    @Override // com.kwad.sdk.api.proxy.IActivityProxy
    public void onRestart() {
        super.onRestart();
    }

    @Override // com.kwad.components.core.proxy.AbstractC13919i
    public String getPageName() {
        return "AdPlayableActivityProxy";
    }

    @Override // com.kwad.components.core.webview.jshandler.C14052as.b
    /* JADX INFO: renamed from: a */
    public final void mo59366a(C14052as.a aVar) {
        C13907a c13907a;
        C14994c.m68247d("AdPlayableActivityProxy", "updatePageStatus status: " + aVar);
        if (aVar.status != 1 || (c13907a = this.f59346sA) == null) {
            return;
        }
        c13907a.m64509e(PlayableSource.UNKNOWN_TRYPLAY_ENTRY_SOURCE);
    }

    @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
    /* JADX INFO: renamed from: w */
    public final void mo62985w(View view) {
        onBackPressed();
    }

    @Override // com.kwad.components.core.p973b.ViewOnClickListenerC13571a.a
    /* JADX INFO: renamed from: x */
    public final void mo62986x(View view) {
        C14552c.m67143b(this.mAdTemplate, new C14554b().m67227ed(6), (JSONObject) null);
        finish();
    }
}
