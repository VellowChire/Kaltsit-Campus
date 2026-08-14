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
public class ActionBarAppPortrait extends LinearLayout implements InterfaceC15645d {

    /* JADX INFO: renamed from: FL */
    private AppScoreView f57771FL;

    /* JADX INFO: renamed from: FM */
    private TextProgressBar f57772FM;

    /* JADX INFO: renamed from: FN */
    private View f57773FN;

    /* JADX INFO: renamed from: FQ */
    private InterfaceC13473a f57774FQ;

    /* JADX INFO: renamed from: en */
    private KsAppDownloadListener f57775en;

    /* JADX INFO: renamed from: ev */
    private TextView f57776ev;

    /* JADX INFO: renamed from: gQ */
    private ImageView f57777gQ;

    /* JADX INFO: renamed from: gS */
    private TextView f57778gS;

    /* JADX INFO: renamed from: ia */
    private TextView f57779ia;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait$a */
    public interface InterfaceC13473a {
        /* JADX INFO: renamed from: P */
        void mo61997P(boolean z);
    }

    public ActionBarAppPortrait(Context context) {
        this(context, null);
    }

    public ActionBarAppPortrait(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionBarAppPortrait(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        initView();
    }

    private void initView() {
        C15668m.inflate(getContext(), C14385R.layout.ksad_video_actionbar_app_portrait, this);
        this.f57777gQ = (ImageView) findViewById(C14385R.id.ksad_app_icon);
        this.f57776ev = (TextView) findViewById(C14385R.id.ksad_app_title);
        this.f57779ia = (TextView) findViewById(C14385R.id.ksad_app_desc);
        this.f57771FL = (AppScoreView) findViewById(C14385R.id.ksad_app_score);
        this.f57778gS = (TextView) findViewById(C14385R.id.ksad_app_download_count);
        TextProgressBar textProgressBar = (TextProgressBar) findViewById(C14385R.id.ksad_app_download_btn);
        this.f57772FM = textProgressBar;
        textProgressBar.setTextDimen(C14445a.m66635a(getContext(), 16.0f));
        this.f57772FM.setTextColor(-1);
        this.f57773FN = findViewById(C14385R.id.ksad_download_bar_cover);
    }

    /* JADX INFO: renamed from: a */
    public final void m62212a(@NonNull AdTemplate adTemplate, @Nullable C13609d c13609d, InterfaceC13473a interfaceC13473a) {
        this.mAdTemplate = adTemplate;
        AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
        this.mAdInfo = adInfoM69168eO;
        this.f57774FQ = interfaceC13473a;
        this.mApkDownloadHelper = c13609d;
        KSImageLoader.loadAppIcon(this.f57777gQ, C15132a.m68948cv(adInfoM69168eO), adTemplate, 12);
        this.f57776ev.setText(C15132a.m68945cs(this.mAdInfo));
        m62211lM();
        this.f57772FM.m64365e(C15132a.m68801aK(this.mAdInfo), 0);
        C13609d c13609d2 = this.mApkDownloadHelper;
        if (c13609d2 != null) {
            c13609d2.m63299b(getAppDownloadListener());
        }
        setClickable(true);
        new GestureDetectorOnGestureListenerC15649h(this, this);
        new GestureDetectorOnGestureListenerC15649h(this.f57773FN, this);
    }

    /* JADX INFO: renamed from: lM */
    private void m62211lM() {
        String strM68796aF = C15132a.m68796aF(this.mAdInfo);
        boolean z = !TextUtils.isEmpty(strM68796aF);
        float fM68797aG = C15132a.m68797aG(this.mAdInfo);
        boolean z2 = fM68797aG >= 3.0f;
        if (z && z2) {
            ((LinearLayout.LayoutParams) this.f57776ev.getLayoutParams()).bottomMargin = C14445a.m66635a(getContext(), 1.0f);
            ((LinearLayout.LayoutParams) this.f57771FL.getLayoutParams()).bottomMargin = C14445a.m66635a(getContext(), 1.0f);
            this.f57778gS.setText(strM68796aF);
            this.f57778gS.setVisibility(0);
            this.f57771FL.setVisibility(0);
            this.f57771FL.setScore(fM68797aG);
            this.f57779ia.setVisibility(8);
            return;
        }
        if (z) {
            this.f57778gS.setText(strM68796aF);
            this.f57778gS.setVisibility(0);
            this.f57771FL.setVisibility(8);
            this.f57779ia.setVisibility(8);
            return;
        }
        if (z2) {
            this.f57778gS.setVisibility(8);
            this.f57771FL.setScore(fM68797aG);
            this.f57771FL.setVisibility(0);
            this.f57779ia.setVisibility(8);
            return;
        }
        this.f57779ia.setText(C15132a.m68791aA(this.mAdInfo));
        this.f57778gS.setVisibility(8);
        this.f57771FL.setVisibility(8);
        this.f57779ia.setVisibility(0);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.f57775en == null) {
            this.f57775en = new AbstractC15004a() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    ActionBarAppPortrait.this.f57772FM.m64365e(C15132a.m68801aK(ActionBarAppPortrait.this.mAdInfo), 0);
                    ActionBarAppPortrait.this.f57773FN.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    ActionBarAppPortrait.this.f57772FM.m64365e(C15132a.m68987eF(i), i);
                    ActionBarAppPortrait.this.f57773FN.setVisibility(8);
                }

                @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                public final void onPaused(int i) {
                    ActionBarAppPortrait.this.f57772FM.m64365e(C15132a.m68988eG(i), i);
                    ActionBarAppPortrait.this.f57773FN.setVisibility(8);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    ActionBarAppPortrait.this.f57772FM.m64365e(C15132a.m68907cK(ActionBarAppPortrait.this.mAdTemplate), 0);
                    ActionBarAppPortrait.this.f57773FN.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    ActionBarAppPortrait.this.f57772FM.m64365e(C15132a.m68801aK(ActionBarAppPortrait.this.mAdInfo), 0);
                    ActionBarAppPortrait.this.f57773FN.setVisibility(0);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    ActionBarAppPortrait.this.f57772FM.m64365e(C15132a.m68822af(ActionBarAppPortrait.this.mAdInfo), 0);
                    ActionBarAppPortrait.this.f57773FN.setVisibility(0);
                }
            };
        }
        return this.f57775en;
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m62209d(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.mAdTemplate, f, f2, f3, f4)) {
            m62209d(view, false);
        }
    }

    /* JADX INFO: renamed from: d */
    private void m62209d(View view, final boolean z) {
        int i = view == this.f57773FN ? 1 : 2;
        C13606a.m63178a(new C13606a.a(view.getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63208aL(1).m63209aM(i).m63221as(view == this.f57772FM).m63210aN(i).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.reward.widget.actionbar.ActionBarAppPortrait.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                if (ActionBarAppPortrait.this.f57774FQ != null) {
                    ActionBarAppPortrait.this.f57774FQ.mo61997P(z);
                }
            }
        }));
    }
}
