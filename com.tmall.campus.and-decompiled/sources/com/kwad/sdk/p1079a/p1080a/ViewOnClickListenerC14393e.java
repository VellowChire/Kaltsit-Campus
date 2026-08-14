package com.kwad.sdk.p1079a.p1080a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.commercial.p1088a.C14466a;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15594bt;
import com.kwad.sdk.wrapper.C15668m;
import com.taobao.android.dinamicx.DXError;

/* JADX INFO: renamed from: com.kwad.sdk.a.a.e */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC14393e implements View.OnClickListener {
    private final boolean aHo;
    private final boolean aHp;
    private View aHq;
    private ImageView aHr;
    private TextView aHs;
    private Button aHt;
    private int aHu;
    private int aHv;
    private boolean aHw;
    private final AdInfo mAdInfo;

    @NonNull
    private final AdTemplate mAdTemplate;

    @NonNull
    private final Context mContext;

    @NonNull
    private View mRootView = m66364Ht();

    public ViewOnClickListenerC14393e(@NonNull Context context, @NonNull AdTemplate adTemplate, boolean z, boolean z2, boolean z3) {
        this.mContext = context;
        this.mAdTemplate = adTemplate;
        this.mAdInfo = C15136e.m69168eO(adTemplate);
        this.aHo = z;
        this.aHp = z2;
        this.aHw = z3;
        m66370oa();
    }

    @SuppressLint({"InflateParams"})
    /* JADX INFO: renamed from: Ht */
    private View m66364Ht() {
        if (this.aHo && this.aHp) {
            this.mRootView = C15668m.inflate(this.mContext, C14385R.layout.ksad_install_tips_bottom, null);
        } else {
            this.mRootView = C15668m.inflate(this.mContext, C14385R.layout.ksad_install_tips, null);
        }
        ViewCompat.setElevation(this.mRootView, this.mContext.getResources().getDimension(C14385R.dimen.ksad_install_tips_card_elevation));
        this.aHq = this.mRootView.findViewById(C14385R.id.ksad_install_tips_close);
        this.aHr = (ImageView) this.mRootView.findViewById(C14385R.id.ksad_install_tips_icon);
        this.aHs = (TextView) this.mRootView.findViewById(C14385R.id.ksad_install_tips_content);
        this.aHt = (Button) this.mRootView.findViewById(C14385R.id.ksad_install_tips_install);
        return this.mRootView;
    }

    /* JADX INFO: renamed from: oa */
    private void m66370oa() {
        this.aHt.setText(this.aHo ? "安装" : "打开");
        this.aHq.setOnClickListener(this);
        this.aHt.setOnClickListener(this);
        KSImageLoader.loadAppIcon(this.aHr, C15132a.m68948cv(C15136e.m69168eO(this.mAdTemplate)), this.mAdTemplate, 8);
        String strM68792aB = C15132a.m68792aB(C15136e.m69168eO(this.mAdTemplate));
        if (strM68792aB.length() >= 8) {
            strM68792aB = strM68792aB.substring(0, 7) + "...";
        }
        this.aHs.setText(this.mContext.getString(this.aHo ? C14385R.string.ksad_install_tips : C14385R.string.ksad_launch_tips, strM68792aB));
    }

    /* JADX INFO: renamed from: b */
    public final void m66371b(FrameLayout frameLayout) {
        if (this.mRootView.getParent() != null) {
            return;
        }
        if (this.aHo && this.aHp) {
            m66369d(frameLayout);
        } else {
            m66368c(frameLayout);
        }
        this.mRootView.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.a.a.e.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC14393e.this.dismiss();
            }
        }, 10000L);
    }

    /* JADX INFO: renamed from: c */
    private void m66368c(FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams;
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(C14385R.dimen.ksad_install_tips_card_height);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(C14385R.dimen.ksad_install_tips_card_margin);
        this.aHu = dimensionPixelSize + dimensionPixelSize2;
        ViewGroup.LayoutParams layoutParams2 = this.mRootView.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, dimensionPixelSize);
        }
        layoutParams.gravity = 48;
        layoutParams.leftMargin = dimensionPixelSize2;
        layoutParams.rightMargin = dimensionPixelSize2;
        layoutParams.topMargin = dimensionPixelSize2;
        this.mRootView.setTranslationY(-this.aHu);
        frameLayout.addView(this.mRootView, layoutParams);
        show();
    }

    /* JADX INFO: renamed from: d */
    private void m66369d(FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams;
        int screenWidth = C15594bt.getScreenWidth(this.mContext);
        int dimensionPixelSize = this.mContext.getResources().getDimensionPixelSize(C14385R.dimen.ksad_install_tips_bottom_margin_left);
        int dimensionPixelSize2 = this.mContext.getResources().getDimensionPixelSize(C14385R.dimen.ksad_install_tips_bottom_margin_bottom);
        int dimensionPixelOffset = this.mContext.getResources().getDimensionPixelOffset(C14385R.dimen.ksad_install_tips_bottom_height);
        this.aHv = screenWidth - dimensionPixelSize;
        ViewGroup.LayoutParams layoutParams2 = this.mRootView.getLayoutParams();
        if (layoutParams2 instanceof FrameLayout.LayoutParams) {
            layoutParams = (FrameLayout.LayoutParams) layoutParams2;
        } else {
            layoutParams = new FrameLayout.LayoutParams(-1, dimensionPixelOffset);
        }
        layoutParams.gravity = 80;
        layoutParams.leftMargin = dimensionPixelSize;
        layoutParams.rightMargin = 0;
        layoutParams.bottomMargin = dimensionPixelSize2;
        this.mRootView.setTranslationX(this.aHv);
        frameLayout.addView(this.mRootView, layoutParams);
        show();
    }

    public final void dismiss() {
        if (this.mRootView.getParent() == null) {
            return;
        }
        final ViewGroup viewGroup = (ViewGroup) this.mRootView.getParent();
        Animator animatorM66365I = m66365I(this.mRootView);
        animatorM66365I.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.sdk.a.a.e.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                viewGroup.removeView(ViewOnClickListenerC14393e.this.mRootView);
            }
        });
        animatorM66365I.start();
        C14391c.m66332Hl().m66355Hq();
    }

    /* JADX INFO: renamed from: I */
    private Animator m66365I(View view) {
        ObjectAnimator objectAnimatorOfFloat;
        if (this.aHo && this.aHp) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_X, 0.0f, this.aHv);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, -this.aHu);
        }
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.0f, 0.42f, 0.85f, 0.64f));
        objectAnimatorOfFloat.setDuration(260L);
        return objectAnimatorOfFloat;
    }

    private void show() {
        ObjectAnimator objectAnimatorOfFloat;
        if (this.aHo && this.aHp) {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mRootView, (Property<View, Float>) View.TRANSLATION_X, this.aHv, 0.0f);
        } else {
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.mRootView, (Property<View, Float>) View.TRANSLATION_Y, -this.aHu, 0.0f);
        }
        objectAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.25f, 0.1f, 0.27f, 0.87f));
        objectAnimatorOfFloat.setDuration(300L);
        objectAnimatorOfFloat.start();
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        dismiss();
        if (view.getId() == C14385R.id.ksad_install_tips_install) {
            if (this.aHo) {
                if (this.aHw) {
                    C14554b c14554b = new C14554b();
                    c14554b.m67229ee(29);
                    c14554b.m67238el(23);
                    C14552c.m67173e(this.mAdTemplate, null, c14554b);
                } else {
                    C14552c.m67199s(this.mAdTemplate, 45);
                }
                C15566au.m71032a(C15132a.m68773J(this.mAdInfo), new C15566au.a() { // from class: com.kwad.sdk.a.a.e.3
                    @Override // com.kwad.sdk.utils.C15566au.a
                    /* JADX INFO: renamed from: qD */
                    public final void mo63326qD() {
                        C14552c.m67183l(ViewOnClickListenerC14393e.this.mAdTemplate, 1);
                        C14466a.m66742bG(ViewOnClickListenerC14393e.this.mAdTemplate);
                    }

                    @Override // com.kwad.sdk.utils.C15566au.a
                    /* JADX INFO: renamed from: d */
                    public final void mo63325d(Throwable th) {
                        C14466a.m66746j(ViewOnClickListenerC14393e.this.mAdTemplate, DXError.DX_ERROR_CODE_AST_EVENT_HANDLER_NOT_FOUND, Log.getStackTraceString(th));
                    }
                });
                return;
            }
            if (C15566au.m71038az(this.mContext, C15132a.m68795aE(this.mAdInfo))) {
                C14552c.m67157cq(this.mAdTemplate);
            }
            C14552c.m67198r(this.mAdTemplate, 47);
            return;
        }
        if (view.getId() == C14385R.id.ksad_install_tips_close) {
            if (this.aHo) {
                if (this.aHw) {
                    C14554b c14554b2 = new C14554b();
                    c14554b2.m67229ee(69);
                    c14554b2.m67238el(23);
                    c14554b2.m67242ep(1);
                    C14552c.m67173e(this.mAdTemplate, null, c14554b2);
                    return;
                }
                C14552c.m67199s(this.mAdTemplate, 46);
                return;
            }
            C14552c.m67198r(this.mAdTemplate, 48);
        }
    }
}
