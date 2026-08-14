package com.kwad.components.core.page.splitLandingPage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p1037t.C13981x;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.page.p1025d.C13862b;
import com.kwad.components.core.page.p1025d.C13863c;
import com.kwad.components.core.page.recycle.C13878e;
import com.kwad.components.core.page.splitLandingPage.p1028a.C13882a;
import com.kwad.components.core.page.splitLandingPage.view.C13884a;
import com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView;
import com.kwad.components.core.proxy.C13918h;
import com.kwad.components.core.widget.FeedVideoView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.page.splitLandingPage.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13881a extends C13918h {
    private FeedVideoView adf;
    private LinearLayout adg;
    private SplitScrollWebView afv;
    private Presenter afw;
    private C13884a afx;
    private C13862b afy;
    private boolean afz;
    private AdTemplate mAdTemplate;
    private C13609d mApkDownloadHelper;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m64338a(C13881a c13881a, boolean z) {
        c13881a.afz = false;
        return false;
    }

    /* JADX INFO: renamed from: aZ */
    public static C13881a m64339aZ(AdTemplate adTemplate) {
        C13881a c13881a = new C13881a();
        Bundle bundle = new Bundle();
        bundle.putString("key_photo", adTemplate.toJson().toString());
        bundle.putBoolean("key_report", adTemplate.mPvReported);
        c13881a.setArguments(bundle);
        return c13881a;
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        String string = getArguments().getString("key_photo");
        AdTemplate adTemplate = new AdTemplate();
        if (string != null) {
            try {
                adTemplate.parseJson(new JSONObject(string));
            } catch (JSONException e) {
                C14994c.printStackTrace(e);
            }
        }
        this.mAdTemplate = adTemplate;
        adTemplate.mPvReported = getArguments().getBoolean("key_report", false);
        this.mAdTemplate.mAdWebVideoPageShowing = true;
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onDestroy() {
        super.onDestroy();
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate != null) {
            adTemplate.mAdWebVideoPageShowing = false;
        }
    }

    /* JADX INFO: renamed from: A */
    private void m64336A(View view) {
        this.adg = (LinearLayout) view.findViewById(C14385R.id.ksad_web_tip_bar);
        TextView textView = (TextView) view.findViewById(C14385R.id.ksad_web_tip_bar_textview);
        ((ImageView) view.findViewById(C14385R.id.ksad_web_tip_close_btn)).setOnClickListener(new View.OnClickListener() { // from class: com.kwad.components.core.page.splitLandingPage.a.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                C13881a.this.adg.setVisibility(8);
            }
        });
        AdInfo adInfoM69168eO = C15136e.m69168eO(this.mAdTemplate);
        boolean zM68850bF = C15132a.m68850bF(adInfoM69168eO);
        String strM68846bB = C15132a.m68846bB(adInfoM69168eO);
        if (zM68850bF) {
            this.adg.setVisibility(0);
            textView.setText(strM68846bB);
            textView.setSelected(true);
            return;
        }
        this.adg.setVisibility(8);
    }

    public final void setApkDownloadHelper(C13609d c13609d) {
        this.mApkDownloadHelper = c13609d;
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.p1159l.p1160a.InterfaceC15386b
    public final boolean onBackPressed() {
        SplitScrollWebView splitScrollWebView = this.afv;
        if (splitScrollWebView != null && splitScrollWebView.canGoBack()) {
            this.afv.goBack();
            return true;
        }
        if (m64346uN()) {
            return true;
        }
        FeedVideoView feedVideoView = this.adf;
        if (feedVideoView != null) {
            return feedVideoView.m65430zU();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: uN */
    public boolean m64346uN() {
        SplitScrollWebView splitScrollWebView = this.afv;
        if (splitScrollWebView == null || splitScrollWebView.getTranslationY() != 0.0f || this.afz) {
            return false;
        }
        this.afv.setDisableAnimation(false);
        this.afz = true;
        SplitScrollWebView splitScrollWebView2 = this.afv;
        Animator animatorM64763a = C13981x.m64763a((View) splitScrollWebView2, (Interpolator) null, 0.0f, splitScrollWebView2.getTranslationY() + this.adf.getHeight());
        AnimatorSet animatorSet = new AnimatorSet();
        if (C14969e.m68133Jk() == 2 && this.afx.isVisible()) {
            this.afx.m64361uP();
            animatorSet.playSequentially(this.afx.m64360aV(false), animatorM64763a);
        } else {
            animatorSet.play(animatorM64763a);
        }
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.page.splitLandingPage.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                C13881a.this.m64347uO();
                C13881a.this.adf.m65428uT();
                C13881a.m64338a(C13881a.this, false);
            }
        });
        animatorSet.start();
        return true;
    }

    /* JADX INFO: renamed from: l */
    private void m64345l(ViewGroup viewGroup) {
        Presenter presenter = new Presenter();
        this.afw = presenter;
        presenter.m70398N(viewGroup);
        C13863c c13863c = new C13863c();
        c13863c.m70398N(this.afv);
        C13862b c13862b = new C13862b();
        this.afy = c13862b;
        c13862b.m70398N(this.adf);
        this.afw.m70401a(c13863c);
        this.afw.m70401a(this.afy);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: uO */
    public void m64347uO() {
        this.afy.m70403oe();
        this.afy.m70398N(this.adf);
        this.afy.m70404q(new C13878e(this.mAdTemplate, this.mApkDownloadHelper, null));
    }

    /* JADX INFO: renamed from: uP */
    public final void m64348uP() {
        this.adf.m65427uP();
    }

    @Override // com.kwad.components.core.proxy.C13918h
    /* JADX INFO: renamed from: rI */
    public final int mo63501rI() {
        return C14385R.layout.ksad_split_land_page;
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.adf = (FeedVideoView) findViewById(C14385R.id.ksad_split_land_ad_feed_video);
        this.afv = (SplitScrollWebView) findViewById(C14385R.id.ksad_video_webView);
        m64336A(view);
        m64345l(this.f59381oC);
        initView();
    }

    private void initView() {
        C13878e c13878e = new C13878e(this.mAdTemplate, this.mApkDownloadHelper, null);
        this.afw.m70404q(c13878e);
        C13884a c13884a = new C13884a(this.mContext, new C13882a(c13878e.adTemplate, c13878e.f59370QS));
        this.afx = c13884a;
        c13884a.m64359a(new C13884a.a() { // from class: com.kwad.components.core.page.splitLandingPage.a.3
            @Override // com.kwad.components.core.page.splitLandingPage.view.C13884a.a
            /* JADX INFO: renamed from: uQ */
            public final boolean mo64349uQ() {
                return C13881a.this.m64346uN();
            }
        });
        this.adf.post(new AbstractRunnableC15583bi() { // from class: com.kwad.components.core.page.splitLandingPage.a.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C13881a.this.afv.setTranslationY(C13881a.this.afv.getTranslationY() + C13881a.this.adf.getHeight());
            }
        });
        this.afv.setSplitScrollWebViewListener(new SplitScrollWebView.InterfaceC13883a() { // from class: com.kwad.components.core.page.splitLandingPage.a.5
            @Override // com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView.InterfaceC13883a
            /* JADX INFO: renamed from: uR */
            public final boolean mo64351uR() {
                if (!C13881a.this.afx.m64362uS() && C14969e.m68133Jk() == 2) {
                    return false;
                }
                AnimatorSet animatorSet = new AnimatorSet();
                Animator animatorM64763a = C13981x.m64763a(C13881a.this.afv, (Interpolator) null, C13881a.this.afv.getTranslationY(), 0.0f);
                if (C14969e.m68133Jk() == 2) {
                    if (!C13881a.this.adf.isComplete()) {
                        animatorSet.playSequentially(animatorM64763a, C13881a.this.afx.m64360aV(true));
                    } else {
                        animatorSet.playTogether(animatorM64763a);
                    }
                } else if (C14969e.m68133Jk() == 1) {
                    animatorSet.playTogether(animatorM64763a);
                }
                animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.core.page.splitLandingPage.a.5.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        C13881a.this.adf.m65427uP();
                        if (C14969e.m68133Jk() != 2 || C13881a.this.adf.isComplete()) {
                            return;
                        }
                        C13881a.this.afx.m64363uT();
                    }
                });
                animatorSet.start();
                return true;
            }

            @Override // com.kwad.components.core.page.splitLandingPage.view.SplitScrollWebView.InterfaceC13883a
            /* JADX INFO: renamed from: g */
            public final void mo64350g(float f) {
                C13881a.this.afv.setTranslationY(C13881a.this.afv.getTranslationY() - f);
            }
        });
    }
}
