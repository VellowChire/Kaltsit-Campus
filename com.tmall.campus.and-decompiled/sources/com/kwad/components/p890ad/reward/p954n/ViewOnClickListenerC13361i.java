package com.kwad.components.p890ad.reward.p954n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.core.widget.KsLogoView;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.widget.KsPriceView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.utils.C15564as;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.i */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13361i extends AbstractC13356d implements View.OnClickListener {

    /* JADX INFO: renamed from: DA */
    @Nullable
    private TextView f57003DA;

    /* JADX INFO: renamed from: DB */
    @Nullable
    private KsStyledTextButton f57004DB;

    /* JADX INFO: renamed from: DC */
    @Nullable
    private TextView f57005DC;

    /* JADX INFO: renamed from: DD */
    @Nullable
    private TextView f57006DD;

    /* JADX INFO: renamed from: DE */
    @Nullable
    private View f57007DE;

    /* JADX INFO: renamed from: DF */
    @Nullable
    private ImageView f57008DF;

    /* JADX INFO: renamed from: Dy */
    private ViewGroup f57009Dy;

    /* JADX INFO: renamed from: Dz */
    @Nullable
    private KsPriceView f57010Dz;

    /* JADX INFO: renamed from: fM */
    @Nullable
    private TextView f57011fM;

    /* JADX INFO: renamed from: kO */
    @Nullable
    private TextView f57012kO;

    @Nullable
    private KsLogoView mLogoView;

    /* JADX INFO: renamed from: ov */
    @Nullable
    private KSCornerImageView f57013ov;

    /* JADX INFO: renamed from: uj */
    private C13290g f57014uj;

    /* JADX INFO: renamed from: wT */
    private ViewGroup f57015wT;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Animator m61446a(ViewOnClickListenerC13361i viewOnClickListenerC13361i, View view, float f) {
        return m61444a(view, f);
    }

    public ViewOnClickListenerC13361i(C13290g c13290g, ViewGroup viewGroup, KsLogoView ksLogoView) {
        this.f57014uj = c13290g;
        this.mLogoView = ksLogoView;
        this.f57009Dy = viewGroup;
        initView();
    }

    private void initView() {
        this.f57015wT = (ViewGroup) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_root);
        this.f57013ov = (KSCornerImageView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_icon);
        this.f57012kO = (TextView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_title);
        this.f57011fM = (TextView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_desc);
        this.f57010Dz = (KsPriceView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_price);
        this.f57003DA = (TextView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_right_label);
        this.f57004DB = (KsStyledTextButton) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_btn_buy);
        this.f57008DF = (ImageView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_light_sweep);
        this.f57007DE = this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_coupon_layout);
        this.f57005DC = (TextView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_coupon);
        this.f57006DD = (TextView) this.f57009Dy.findViewById(C14385R.id.ksad_reward_jinniu_coupon_prefix);
        this.f57015wT.setOnClickListener(this);
        KsStyledTextButton ksStyledTextButton = this.f57004DB;
        if (ksStyledTextButton != null) {
            ksStyledTextButton.setOnClickListener(this);
        }
        Context context = this.f57015wT.getContext();
        if (C15564as.m71004VM()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f57015wT.getLayoutParams();
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            layoutParams2.width = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_follow_card_width_horizontal);
            this.f57015wT.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        if (c13370r == null) {
            return;
        }
        m61449a(c13370r.getAdTemplate(), a.m61454ag(c13370r.getAdTemplate()));
        ViewGroup viewGroup = this.f57015wT;
        if (viewGroup != null) {
            viewGroup.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.n.i.1
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC13361i viewOnClickListenerC13361i = ViewOnClickListenerC13361i.this;
                    Animator animatorM61445a = viewOnClickListenerC13361i.m61445a(viewOnClickListenerC13361i.f57015wT, ViewOnClickListenerC13361i.this.f57004DB, ViewOnClickListenerC13361i.this.mLogoView);
                    if (animatorM61445a != null) {
                        animatorM61445a.start();
                    }
                }
            }, C3774b.f5560a);
            this.f57015wT.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.n.i.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (ViewOnClickListenerC13361i.this.f57004DB == null || ViewOnClickListenerC13361i.this.f57004DB.getWidth() == 0) {
                        return;
                    }
                    float width = ViewOnClickListenerC13361i.this.f57004DB.getWidth();
                    ViewOnClickListenerC13361i viewOnClickListenerC13361i = ViewOnClickListenerC13361i.this;
                    final Animator animatorM61446a = ViewOnClickListenerC13361i.m61446a(viewOnClickListenerC13361i, viewOnClickListenerC13361i.f57008DF, width);
                    if (animatorM61446a != null) {
                        animatorM61446a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.n.i.2.1

                            /* JADX INFO: renamed from: DH */
                            private int f57018DH = 1;

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                super.onAnimationEnd(animator);
                                if (this.f57018DH >= 3) {
                                    return;
                                }
                                animatorM61446a.start();
                                this.f57018DH++;
                            }
                        });
                        animatorM61446a.start();
                    }
                }
            }, 5000L);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61449a(AdTemplate adTemplate, a aVar) {
        if (aVar == null) {
            return;
        }
        KSImageLoader.loadAppIcon(this.f57013ov, aVar.m61456hA(), adTemplate, 4);
        TextView textView = this.f57012kO;
        if (textView != null) {
            textView.setText(aVar.getTitle());
        }
        TextView textView2 = this.f57011fM;
        if (textView2 != null) {
            textView2.setText(aVar.m61457hB());
        }
        KsPriceView ksPriceView = this.f57010Dz;
        if (ksPriceView != null) {
            int dimensionPixelSize = ksPriceView.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_jinniu_end_origin_text_size);
            this.f57010Dz.getConfig().m62948aE(dimensionPixelSize).m62950aG(dimensionPixelSize).m62949aF(this.f57010Dz.getResources().getColor(C14385R.color.ksad_jinniu_end_origin_color));
            this.f57010Dz.m62940d(aVar.m61459lB(), aVar.m61455eI(), true);
        }
        if (this.f57003DA != null) {
            if (!TextUtils.isEmpty(aVar.m61462lE())) {
                this.f57003DA.setText(aVar.m61462lE());
            } else if (!TextUtils.isEmpty(aVar.getRating())) {
                this.f57003DA.setText(aVar.getRating());
            } else {
                this.f57003DA.setVisibility(8);
            }
        }
        if (this.f57005DC != null && !TextUtils.isEmpty(aVar.m61460lC())) {
            this.f57005DC.setText(aVar.m61460lC());
        }
        if (this.f57004DB != null && !TextUtils.isEmpty(aVar.m61461lD())) {
            this.f57004DB.setText(aVar.m61461lD());
        }
        int i = TextUtils.isEmpty(aVar.m61460lC()) ? 8 : 0;
        View view = this.f57007DE;
        if (view != null) {
            view.setVisibility(i);
        }
        if (this.f57006DD == null || TextUtils.isEmpty(aVar.m61458it())) {
            return;
        }
        this.f57006DD.setText(aVar.m61458it());
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.f57015wT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: a */
    public Animator m61445a(final View view, View view2, final View view3) {
        final int height = view.getHeight();
        if (height <= 0 || view.getLayoutParams() == null) {
            return null;
        }
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.51f, 0.0f, 0.67f, 1.0f);
        ValueAnimator duration = ValueAnimator.ofInt(height, view.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_jinniu_card_height_full)).setDuration(500L);
        duration.setInterpolator(interpolatorCreate);
        view.getContext();
        if (C15564as.m71004VM() && view3 != null && (view3.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            final ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view3.getLayoutParams();
            final int i = marginLayoutParams.bottomMargin;
            duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.n.i.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
                    int i2 = iIntValue - height;
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = marginLayoutParams;
                    marginLayoutParams2.bottomMargin = i + i2;
                    view3.setLayoutParams(marginLayoutParams2);
                    ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = iIntValue;
                        view.setLayoutParams(layoutParams);
                    }
                }
            });
        }
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 0.0f).setDuration(200L);
        Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.86f, 0.0f, 0.83f, 1.0f);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view2, "alpha", 0.0f, 1.0f).setDuration(300L);
        duration3.setInterpolator(interpolatorCreate2);
        animatorSet.playSequentially(duration2, duration3);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(duration, animatorSet);
        return animatorSet2;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    private static Animator m61444a(View view, float f) {
        if (view == null || view.getWidth() <= 0) {
            return null;
        }
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationX", view.getResources().getDimension(C14385R.dimen.ksad_jinniu_light_sweep_width) + f).setDuration(1000L);
        duration.setInterpolator(PathInterpolatorCompat.create(0.42f, 0.0f, 1.0f, 1.0f));
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f).setDuration(1000L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(duration, duration2);
        return animatorSet;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f57015wT)) {
            this.f57014uj.m61046a(1, view.getContext(), 118, 2);
        } else if (view.equals(this.f57004DB)) {
            this.f57014uj.m61046a(1, view.getContext(), 1, 1);
        }
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n.i$a */
    public static class a {

        /* JADX INFO: renamed from: DP */
        private String f57027DP;

        /* JADX INFO: renamed from: DQ */
        @Nullable
        private String f57028DQ;

        /* JADX INFO: renamed from: DR */
        private String f57029DR;

        /* JADX INFO: renamed from: DS */
        private String f57030DS;

        /* JADX INFO: renamed from: oa */
        private String f57031oa;
        private String rating;

        /* JADX INFO: renamed from: tT */
        private String f57032tT;

        /* JADX INFO: renamed from: tU */
        private String f57033tU;
        private String title;

        /* JADX INFO: renamed from: vQ */
        private String f57034vQ;

        private a() {
        }

        /* JADX INFO: renamed from: ag */
        public static a m61454ag(AdTemplate adTemplate) {
            CouponInfo firstCouponList;
            AdInfo adInfoM69168eO = C15136e.m69168eO(adTemplate);
            AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(adInfoM69168eO);
            a aVar = new a();
            String name = adProductInfoM68963dc.getName();
            aVar.title = name;
            if (TextUtils.isEmpty(name)) {
                aVar.title = C15132a.m68794aD(adInfoM69168eO);
            }
            aVar.f57029DR = C15132a.m68801aK(adInfoM69168eO);
            aVar.f57032tT = adProductInfoM68963dc.getIcon();
            aVar.f57033tU = C15132a.m68791aA(adInfoM69168eO);
            aVar.f57027DP = adProductInfoM68963dc.getPrice();
            aVar.f57031oa = adProductInfoM68963dc.getOriginPrice();
            aVar.f57030DS = adProductInfoM68963dc.getVolume();
            aVar.rating = adProductInfoM68963dc.getRating();
            if (!adProductInfoM68963dc.isCouponListEmpty() && (firstCouponList = adProductInfoM68963dc.getFirstCouponList()) != null) {
                aVar.f57028DQ = CouponInfo.jinniuFormatCoupon(firstCouponList);
                aVar.m61453T(firstCouponList.getFormattedJinniuPrefix());
            }
            return aVar;
        }

        /* JADX INFO: renamed from: hA */
        public final String m61456hA() {
            return this.f57032tT;
        }

        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: hB */
        public final String m61457hB() {
            return this.f57033tU;
        }

        /* JADX INFO: renamed from: lB */
        public final String m61459lB() {
            return this.f57027DP;
        }

        /* JADX INFO: renamed from: eI */
        public final String m61455eI() {
            return this.f57031oa;
        }

        /* JADX INFO: renamed from: lC */
        public final String m61460lC() {
            return this.f57028DQ;
        }

        /* JADX INFO: renamed from: lD */
        public final String m61461lD() {
            return this.f57029DR;
        }

        /* JADX INFO: renamed from: lE */
        public final String m61462lE() {
            return this.f57030DS;
        }

        public final String getRating() {
            return this.rating;
        }

        /* JADX INFO: renamed from: it */
        public final String m61458it() {
            return this.f57034vQ;
        }

        /* JADX INFO: renamed from: T */
        private void m61453T(String str) {
            this.f57034vQ = str;
        }
    }
}
