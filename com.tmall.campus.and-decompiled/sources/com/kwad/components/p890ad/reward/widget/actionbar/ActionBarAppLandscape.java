package com.kwad.components.p890ad.reward.widget.actionbar;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.widget.TextProgressBar;
import com.kwad.components.p890ad.widget.AppScoreView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.widget.GestureDetectorOnGestureListenerC15649h;
import com.kwad.sdk.widget.InterfaceC15645d;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class ActionBarAppLandscape extends LinearLayout implements InterfaceC15645d {

    /* JADX INFO: renamed from: FL */
    private AppScoreView f57759FL;

    /* JADX INFO: renamed from: FM */
    private TextProgressBar f57760FM;

    /* JADX INFO: renamed from: FN */
    private View f57761FN;

    /* JADX INFO: renamed from: FO */
    private InterfaceC13470a f57762FO;

    /* JADX INFO: renamed from: en */
    private KsAppDownloadListener f57763en;

    /* JADX INFO: renamed from: ev */
    private TextView f57764ev;

    /* JADX INFO: renamed from: gQ */
    private ImageView f57765gQ;

    /* JADX INFO: renamed from: gS */
    private TextView f57766gS;

    /* JADX INFO: renamed from: ia */
    private TextView f57767ia;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape$a */
    public interface InterfaceC13470a {
        /* JADX INFO: renamed from: P */
        void mo61996P(boolean z);
    }

    public ActionBarAppLandscape(Context context) {
        this(context, null);
    }

    public ActionBarAppLandscape(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionBarAppLandscape(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        C15668m.inflate(getContext(), C14385R.layout.ksad_video_actionbar_app_landscape, this);
        this.f57765gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f57764ev = (TextView) findViewById(C14385R.id.ksad_app_title);
        this.f57767ia = (TextView) findViewById(C14385R.id.ksad_app_desc);
        this.f57759FL = (AppScoreView) findViewById(C14385R.id.ksad_app_score);
        this.f57766gS = (TextView) findViewById(C14385R.id.ksad_app_download_count);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(C14385R.id.ksad_app_download_btn);
        this.f57760FM = textProgressBar;
        textProgressBar.setTextDimen(C14445a.m66635a(getContext(), 16.0f));
        this.f57760FM.setTextColor(-1);
        this.f57761FN = findViewById(C14385R.id.ksad_download_bar_cover);
    }

    /* JADX INFO: renamed from: a */
    public final void m62204a(@NonNull AdTemplate adTemplate, @Nullable C13609d c13609d, InterfaceC13470a interfaceC13470a) {
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f57762FO = interfaceC13470a;
        this.mApkDownloadHelper = c13609d;
        KSImageLoader.loadAppIcon(this.f57765gQ, C15132a.m68948cv(adInfoM69168eO), adTemplate, 12);
        this.f57764ev.setText(C15132a.m68945cs(this.mAdInfo));
        m62203lM();
        this.f57760FM.m64365e(C15132a.m68801aK(this.mAdInfo), 0);
        C13609d c13609d2 = this.mApkDownloadHelper;
        if (c13609d2 != null) {
            c13609d2.m63299b(getAppDownloadListener());
        }
        setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this, this);
        new GestureDetectorOnGestureListenerC15649h(this.f57761FN, this);
    }

    /* JADX INFO: renamed from: lM */
    private void m62203lM() {
        float fM68797aG = C15132a.m68797aG(this.mAdInfo);
        boolean z = fM68797aG >= 3.0f;
        if (z) {
            this.f57759FL.setScore(fM68797aG);
            this.f57759FL.setVisibility(0);
        }
        String strM68796aF = C15132a.m68796aF(this.mAdInfo);
        boolean zIsEmpty = true ^ TextUtils.isEmpty(strM68796aF);
        if (zIsEmpty) {
            this.f57766gS.setText(strM68796aF);
            this.f57766gS.setVisibility(0);
        }
        if (zIsEmpty || z) {
            this.f57767ia.setVisibility(8);
            return;
        }
        this.f57767ia.setText(C15132a.m68791aA(this.mAdInfo));
        this.f57759FL.setVisibility(8);
        this.f57766gS.setVisibility(8);
        this.f57767ia.setVisibility(0);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.f57763en == null) {
            this.f57763en = new AbstractC15004a() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    ActionBarAppLandscape.this.f57760FM.m64365e(C15132a.m68801aK(ActionBarAppLandscape.this.mAdInfo), 0);
                    ActionBarAppLandscape.this.f57761FN.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    ActionBarAppLandscape.this.f57760FM.m64365e(C15132a.m68987eF(i), i);
                    ActionBarAppLandscape.this.f57761FN.setVisibility(8);
                }

                @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                public final void onPaused(int i) {
                    ActionBarAppLandscape.this.f57760FM.m64365e(C15132a.m68988eG(i), i);
                    ActionBarAppLandscape.this.f57761FN.setVisibility(8);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    ActionBarAppLandscape.this.f57760FM.m64365e(C15132a.m68907cK(ActionBarAppLandscape.this.mAdTemplate), 0);
                    ActionBarAppLandscape.this.f57761FN.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    ActionBarAppLandscape.this.f57760FM.m64365e(C15132a.m68801aK(ActionBarAppLandscape.this.mAdInfo), 0);
                    ActionBarAppLandscape.this.f57761FN.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    ActionBarAppLandscape.this.f57760FM.m64365e(C15132a.m68822af(ActionBarAppLandscape.this.mAdInfo), 0);
                    ActionBarAppLandscape.this.f57761FN.setVisibility(0);
                }
            };
        }
        return this.f57763en;
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62201d(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m62201d(view, false);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m62201d(View view, final boolean z) {
        C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(view == this.f57760FM).m63210aN(view == this.f57761FN ? 1 : 2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppLandscape.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                if (ActionBarAppLandscape.this.f57762FO != null) {
                    ActionBarAppLandscape.this.f57762FO.mo61996P(z);
                }
            }
        }));
    }
}
