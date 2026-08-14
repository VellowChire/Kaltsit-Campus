package com.kwad.components.p890ad.draw.view.playcard;

import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.p890ad.draw.view.DrawDownloadProgressBar;
import com.kwad.components.p890ad.widget.AppScoreView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAppDownloadListener;
import com.kwad.sdk.core.download.p1111a.AbstractC15004a;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.wrapper.C15668m;

/* JADX INFO: loaded from: classes5.dex */
public class DrawCardApp extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: en */
    private KsAppDownloadListener f55323en;

    /* JADX INFO: renamed from: gA */
    private ViewGroup f55324gA;

    /* JADX INFO: renamed from: gB */
    private AppScoreView f55325gB;

    /* JADX INFO: renamed from: gC */
    private TextView f55326gC;

    /* JADX INFO: renamed from: gD */
    private TextView f55327gD;

    /* JADX INFO: renamed from: gE */
    private KsLogoView f55328gE;

    /* JADX INFO: renamed from: gF */
    private DrawDownloadProgressBar f55329gF;

    /* JADX INFO: renamed from: gG */
    private ValueAnimator f55330gG;

    /* JADX INFO: renamed from: gw */
    private InterfaceC13095a f55331gw;

    /* JADX INFO: renamed from: gx */
    private ImageView f55332gx;

    /* JADX INFO: renamed from: gy */
    private ImageView f55333gy;

    /* JADX INFO: renamed from: gz */
    private TextView f55334gz;
    private AdInfo mAdInfo;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;
    private int mHeight;

    /* JADX INFO: renamed from: com.kwad.components.ad.draw.view.playcard.DrawCardApp$a */
    public interface InterfaceC13095a {
        /* JADX INFO: renamed from: bg */
        void mo59338bg();

        /* JADX INFO: renamed from: bh */
        void mo59339bh();
    }

    public DrawCardApp(Context context) {
        super(context);
        m59501B(context);
    }

    public DrawCardApp(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m59501B(context);
    }

    public DrawCardApp(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m59501B(context);
    }

    /* JADX INFO: renamed from: B */
    private void m59501B(Context context) {
        C15668m.inflate(context, C14385R.layout.ksad_draw_card_app, this);
        this.f55332gx = (ImageView) findViewById(C14385R.id.ksad_card_app_close);
        this.f55333gy = (ImageView) findViewById(C14385R.id.ksad_card_app_icon);
        this.f55334gz = (TextView) findViewById(C14385R.id.ksad_card_app_name);
        this.f55324gA = (ViewGroup) findViewById(C14385R.id.ksad_card_app_score_container);
        this.f55325gB = (AppScoreView) findViewById(C14385R.id.ksad_card_app_score);
        this.f55326gC = (TextView) findViewById(C14385R.id.ksad_card_app_download_count);
        this.f55327gD = (TextView) findViewById(C14385R.id.ksad_card_app_desc);
        this.f55328gE = (KsLogoView) findViewById(C14385R.id.ksad_card_logo);
        DrawDownloadProgressBar drawDownloadProgressBar = (DrawDownloadProgressBar) findViewById(C14385R.id.ksad_card_app_download_btn);
        this.f55329gF = drawDownloadProgressBar;
        drawDownloadProgressBar.setTextSize(16);
        this.mHeight = C14445a.m66635a(context, 156.0f);
    }

    /* JADX INFO: renamed from: a */
    public final void m59509a(@NonNull AdTemplate adTemplate, InterfaceC13095a interfaceC13095a) {
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.f55331gw = interfaceC13095a;
        this.mApkDownloadHelper = new C13609d(this.mAdTemplate, getAppDownloadListener());
        KSImageLoader.loadAppIcon(this.f55333gy, C15132a.m68948cv(this.mAdInfo), adTemplate, 11);
        this.f55334gz.setText(C15132a.m68792aB(this.mAdInfo));
        String strM68796aF = C15132a.m68796aF(this.mAdInfo);
        float fM68797aG = C15132a.m68797aG(this.mAdInfo);
        boolean z = fM68797aG >= 3.0f;
        if (z) {
            this.f55325gB.setScore(fM68797aG);
            this.f55325gB.setVisibility(0);
        }
        boolean z2 = !TextUtils.isEmpty(strM68796aF);
        if (z2) {
            this.f55326gC.setText(strM68796aF);
            this.f55326gC.setVisibility(0);
        }
        if (z || z2) {
            this.f55324gA.setVisibility(0);
        } else {
            this.f55324gA.setVisibility(8);
        }
        this.f55328gE.m65454bl(this.mAdTemplate);
        this.f55327gD.setText(C15132a.m68791aA(this.mAdInfo));
        this.f55332gx.setOnClickListener(this);
        this.f55329gF.setOnClickListener(this);
        setOnClickListener(this);
    }

    private KsAppDownloadListener getAppDownloadListener() {
        if (this.f55323en == null) {
            this.f55323en = new AbstractC15004a() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardApp.1
                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onIdle() {
                    DrawCardApp.this.f55329gF.m59407e(C15132a.m68801aK(DrawCardApp.this.mAdInfo), DrawCardApp.this.f55329gF.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onProgressUpdate(int i) {
                    DrawCardApp.this.f55329gF.m59407e(i + "%", i);
                }

                @Override // com.kwad.sdk.core.download.p1111a.AbstractC15004a
                public final void onPaused(int i) {
                    super.onPaused(i);
                    DrawCardApp.this.f55329gF.m59407e(C15132a.m68777Nx(), i);
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFinished() {
                    DrawCardApp.this.f55329gF.m59407e(C15132a.m68907cK(DrawCardApp.this.mAdTemplate), DrawCardApp.this.f55329gF.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onDownloadFailed() {
                    DrawCardApp.this.f55329gF.m59407e(C15132a.m68801aK(DrawCardApp.this.mAdInfo), DrawCardApp.this.f55329gF.getMax());
                }

                @Override // com.kwad.sdk.api.KsAppDownloadListener
                public final void onInstalled() {
                    DrawCardApp.this.f55329gF.m59407e(C15132a.m68822af(DrawCardApp.this.mAdInfo), DrawCardApp.this.f55329gF.getMax());
                }
            };
        }
        return this.f55323en;
    }

    public final void release() {
        m59504br();
        this.mApkDownloadHelper = null;
    }

    /* JADX INFO: renamed from: bZ */
    public final void m59510bZ() {
        m59508d(0, this.mHeight);
    }

    /* JADX INFO: renamed from: ca */
    private void m59506ca() {
        m59508d(this.mHeight, 0);
    }

    /* JADX INFO: renamed from: d */
    private void m59508d(int i, int i2) {
        m59504br();
        ValueAnimator valueAnimatorM64765b = C13981x.m64765b(this, i, i2);
        this.f55330gG = valueAnimatorM64765b;
        valueAnimatorM64765b.setInterpolator(new DecelerateInterpolator(2.0f));
        this.f55330gG.setDuration(300L);
        this.f55330gG.start();
    }

    /* JADX INFO: renamed from: br */
    private void m59504br() {
        ValueAnimator valueAnimator = this.f55330gG;
        if (valueAnimator != null) {
            valueAnimator.removeAllListeners();
            this.f55330gG.cancel();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.f55332gx) {
            m59506ca();
            InterfaceC13095a interfaceC13095a = this.f55331gw;
            if (interfaceC13095a != null) {
                interfaceC13095a.mo59338bg();
                return;
            }
            return;
        }
        C13606a.m63178a(new C13606a.a(getContext()).m63206aJ(this.mAdTemplate).m63229b(this.mApkDownloadHelper).m63221as(view == this.f55329gF).m63210aN(view == this.f55329gF ? 1 : 2).m63200a(new C13606a.b() { // from class: com.kwad.components.ad.draw.view.playcard.DrawCardApp.2
            @Override // com.kwad.components.core.p976e.p980d.C13606a.b
            public final void onAdClicked() {
                if (DrawCardApp.this.f55331gw != null) {
                    DrawCardApp.this.f55331gw.mo59339bh();
                }
            }
        }));
    }
}
