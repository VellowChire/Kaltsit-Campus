package com.kwad.components.p890ad.splashscreen.presenter.endcard;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.p890ad.splashscreen.C13501h;
import com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a;
import com.kwad.components.p890ad.splashscreen.presenter.C13514e;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.imageloader.core.DisplayImageOptionsCompat;
import com.kwad.sdk.core.imageloader.core.decode.DecodedResult;
import com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener;
import com.kwad.sdk.core.imageloader.utils.BlurUtils;
import com.kwad.sdk.core.p1120j.InterfaceC15067c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import java.io.InputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.splashscreen.presenter.endcard.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13518d extends C13514e implements InterfaceC15067c {

    /* JADX INFO: renamed from: JU */
    private ViewGroup f57981JU;

    /* JADX INFO: renamed from: JV */
    private ImageView f57982JV;

    /* JADX INFO: renamed from: JW */
    private SplashEndLandView f57983JW;

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
    }

    @Override // com.kwad.components.p890ad.splashscreen.presenter.C13514e, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        initView();
        this.f57954HC.f57892GP.mo65466a(this);
        C14552c.m67171d(this.f57954HC.mAdTemplate, (JSONObject) null, new C14554b().m67229ee(87).m67238el(6));
        m62490nm();
        m62491nn();
    }

    /* JADX INFO: renamed from: nm */
    private void m62490nm() {
        if (C15132a.m68802aL(C15136e.m69168eO(this.f57954HC.mAdTemplate))) {
            AbstractC13495a abstractC13495a = new AbstractC13495a(getContext(), this.f57954HC.mAdTemplate) { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.d.1
                {
                    super(adTemplate);
                }

                @Override // com.kwad.components.p890ad.splashscreen.p970e.AbstractC13495a
                /* JADX INFO: renamed from: k */
                public final void mo62306k(int i, String str) {
                    C13518d.this.m62485af(str);
                }
            };
            C13609d c13609d = this.f57954HC.mApkDownloadHelper;
            if (c13609d != null) {
                c13609d.m63299b(abstractC13495a);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: af */
    public void m62485af(String str) {
        SplashEndLandView splashEndLandView = this.f57983JW;
        if (splashEndLandView == null || str == null) {
            return;
        }
        splashEndLandView.m62463af(str);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        SplashEndLandView splashEndLandView = this.f57983JW;
        if (splashEndLandView != null) {
            splashEndLandView.m62466no();
        }
        this.f57954HC.f57892GP.mo65467b(this);
    }

    private void initView() {
        ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_splash_endcard_view_stub);
        if (viewStub != null) {
            this.f57981JU = (ViewGroup) viewStub.inflate();
        } else {
            this.f57981JU = (ViewGroup) findViewById(C14385R.id.ksad_splash_end_card_native_root);
        }
        boolean zM68982dv = C15132a.m68982dv(C15136e.m69168eO(this.f57954HC.mAdTemplate));
        if (zM68982dv) {
            this.f57981JU.post(new Runnable() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.d.2
                @Override // java.lang.Runnable
                public final void run() {
                    C13518d.this.f57981JU.getWidth();
                    C13518d.this.f57983JW.m62462a(C13518d.this.f57954HC.mAdTemplate, C13518d.this.f57954HC.mApkDownloadHelper, C14445a.px2dip(C13518d.this.getContext(), C13518d.this.f57981JU.getHeight()) / 414.0f);
                }
            });
        }
        this.f57982JV = (ImageView) findViewById(C14385R.id.ksad_splash_end_card_native_bg);
        SplashEndLandView splashEndLandView = (SplashEndLandView) findViewById(C14385R.id.ksad_splash_end_card_native_dialog_root);
        this.f57983JW = splashEndLandView;
        splashEndLandView.m62467t(zM68982dv);
        SplashEndLandView splashEndLandView2 = this.f57983JW;
        C13501h c13501h = this.f57954HC;
        splashEndLandView2.m62462a(c13501h.mAdTemplate, c13501h.mApkDownloadHelper, 1.0f);
    }

    /* JADX INFO: renamed from: nn */
    private void m62491nn() {
        this.f57981JU.setVisibility(0);
        m62483a(this.f57982JV, C15132a.m68871ba(C15136e.m69168eO(this.f57954HC.mAdTemplate)).materialUrl, this.f57954HC.mAdTemplate);
    }

    /* JADX INFO: renamed from: a */
    private static void m62483a(ImageView imageView, String str, AdTemplate adTemplate) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        KSImageLoader.loadImage(imageView, str, adTemplate, new DisplayImageOptionsCompat.Builder().setBlurRadius(20).build(), new SimpleImageLoadingListener() { // from class: com.kwad.components.ad.splashscreen.presenter.endcard.d.3
            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final void onLoadingComplete(String str2, View view, DecodedResult decodedResult) {
            }

            @Override // com.kwad.sdk.core.imageloader.core.listener.SimpleImageLoadingListener, com.kwad.sdk.core.imageloader.core.listener.ImageLoadingListener
            public final boolean onDecode(String str2, InputStream inputStream, DecodedResult decodedResult) {
                decodedResult.mBitmap = BlurUtils.stackBlur(BitmapFactory.decodeStream(inputStream), 20, false);
                return true;
            }
        });
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bz */
    public final void mo59300bz() {
        SplashEndLandView splashEndLandView = this.f57983JW;
        if (splashEndLandView != null) {
            splashEndLandView.m62465bz();
        }
    }

    @Override // com.kwad.sdk.core.p1120j.InterfaceC15067c
    /* JADX INFO: renamed from: bA */
    public final void mo59299bA() {
        SplashEndLandView splashEndLandView = this.f57983JW;
        if (splashEndLandView != null) {
            splashEndLandView.m62464bA();
        }
    }
}
