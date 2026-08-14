package com.kwad.components.p890ad.reward.p954n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.motion.widget.Key;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.p890ad.p907e.C13101b;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.model.C13343a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15564as;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.l */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13364l extends AbstractC13371s implements View.OnClickListener {

    /* JADX INFO: renamed from: Eb */
    private ImageView f57058Eb;

    /* JADX INFO: renamed from: Ec */
    private TextView f57059Ec;

    /* JADX INFO: renamed from: Ed */
    private View f57060Ed;

    /* JADX INFO: renamed from: Ee */
    private Set<ImageView> f57061Ee = new HashSet();

    /* JADX INFO: renamed from: Ef */
    private TextView f57062Ef;

    /* JADX INFO: renamed from: Eg */
    private Animator f57063Eg;

    /* JADX INFO: renamed from: fL */
    private TextView f57064fL;

    /* JADX INFO: renamed from: fM */
    private TextView f57065fM;

    /* JADX INFO: renamed from: fN */
    private TextView f57066fN;

    /* JADX INFO: renamed from: iF */
    private ImageView f57067iF;

    /* JADX INFO: renamed from: uj */
    private C13290g f57068uj;

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Animator m61468a(ViewOnClickListenerC13364l viewOnClickListenerC13364l, View view) {
        return m61476s(view);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Animator m61469a(ViewOnClickListenerC13364l viewOnClickListenerC13364l, View view, long j, float f) {
        return m61466a(view, 100L, 8.0f);
    }

    public ViewOnClickListenerC13364l(C13290g c13290g) {
        this.f57068uj = c13290g;
    }

    /* JADX INFO: renamed from: j */
    public final void m61477j(ViewGroup viewGroup) {
        super.m61503a(viewGroup, C14385R.id.ksad_reward_live_subscribe_stub, C14385R.id.ksad_reward_live_subscribe_root);
        initView();
    }

    private void initView() {
        ViewGroup viewGroup = this.f57118wT;
        if (viewGroup == null) {
            return;
        }
        this.f57059Ec = (TextView) viewGroup.findViewById(C14385R.id.ksad_reward_live_subscribe_badge);
        this.f57058Eb = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_kwai_logo);
        this.f57067iF = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_icon);
        this.f57064fL = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_name);
        this.f57065fM = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_desc);
        this.f57066fN = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_btn_follow);
        this.f57060Ed = this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_follower_area);
        ImageView imageView = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_follower_icon1);
        ImageView imageView2 = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_follower_icon2);
        ImageView imageView3 = (ImageView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_follower_icon3);
        this.f57061Ee.add(imageView);
        this.f57061Ee.add(imageView2);
        this.f57061Ee.add(imageView3);
        this.f57062Ef = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_reward_live_subscribe_count);
        this.f57118wT.setOnClickListener(this);
        this.f57066fN.setOnClickListener(this);
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        AdTemplate adTemplate = c13370r.getAdTemplate();
        if (adTemplate != null) {
            m61471a(C13343a.m61293W(adTemplate));
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    public final void onUnbind() {
        super.onUnbind();
        Animator animator = this.f57063Eg;
        if (animator != null) {
            animator.cancel();
            this.f57063Eg = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m61471a(C13343a c13343a) {
        this.f57064fL.setText(c13343a.getTitle());
        this.f57065fM.setText(c13343a.m61300iE());
        this.f57066fN.setText(c13343a.m61297iA());
        String strM61295hA = c13343a.m61295hA();
        Drawable drawable = this.f57067iF.getResources().getDrawable(C14385R.drawable.ksad_ic_default_user_avatar);
        KSImageLoader.loadCircleIcon(this.f57067iF, strM61295hA, drawable);
        String strM59528aJ = C13101b.m59528aJ();
        if (!C15592br.isNullString(strM59528aJ)) {
            KSImageLoader.loadImage(this.f57058Eb, strM59528aJ, c13343a.m61303iu());
        }
        if (c13343a.m61298iB()) {
            this.f57060Ed.setVisibility(0);
            String strM61308iz = c13343a.m61308iz();
            if (!TextUtils.isEmpty(strM61308iz)) {
                this.f57062Ef.setText(String.format("%s已预约直播", strM61308iz));
            }
            if (c13343a.m61299iC() != null) {
                List<String> listM61299iC = c13343a.m61299iC();
                int i = 0;
                for (ImageView imageView : this.f57061Ee) {
                    if (i < listM61299iC.size()) {
                        imageView.setVisibility(0);
                        KSImageLoader.loadCircleIcon(imageView, listM61299iC.get(i), drawable);
                    }
                    i++;
                }
                return;
            }
            return;
        }
        this.f57060Ed.setVisibility(8);
    }

    /* JADX INFO: renamed from: lF */
    public final void m61478lF() {
        m61474lG();
        m61475lH();
    }

    /* JADX INFO: renamed from: lG */
    private void m61474lG() {
        this.f57059Ec.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.n.l.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13364l viewOnClickListenerC13364l = ViewOnClickListenerC13364l.this;
                viewOnClickListenerC13364l.f57063Eg = ViewOnClickListenerC13364l.m61469a(viewOnClickListenerC13364l, viewOnClickListenerC13364l.f57059Ec, 100L, 8.0f);
                ViewOnClickListenerC13364l.this.f57063Eg.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.n.l.1.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        if (ViewOnClickListenerC13364l.this.f57063Eg != null) {
                            ViewOnClickListenerC13364l.this.f57063Eg.start();
                        }
                    }
                });
                ViewOnClickListenerC13364l.this.f57063Eg.start();
            }
        }, 500L);
    }

    /* JADX INFO: renamed from: lH */
    private void m61475lH() {
        C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.n.l.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                ViewOnClickListenerC13364l viewOnClickListenerC13364l = ViewOnClickListenerC13364l.this;
                ViewOnClickListenerC13364l.m61468a(viewOnClickListenerC13364l, viewOnClickListenerC13364l.f57060Ed).start();
            }
        }, 2000L);
    }

    /* JADX INFO: renamed from: a */
    private static Animator m61466a(View view, long j, float f) {
        if (view == null) {
            return null;
        }
        AnimatorSet animatorSet = new AnimatorSet();
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.22f, 0.59f, 0.36f, 1.0f);
        view.setPivotX(0.0f);
        view.setPivotY(view.getHeight());
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(100L);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, Key.ROTATION, 0.0f, f).setDuration(j);
        float f2 = -f;
        long j2 = j * 2;
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, Key.ROTATION, f, f2).setDuration(j2);
        duration2.setInterpolator(interpolatorCreate);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, Key.ROTATION, f2, f).setDuration(j2);
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, Key.ROTATION, f, f2).setDuration(j2);
        duration4.setInterpolator(interpolatorCreate);
        animatorSet.playSequentially(objectAnimatorOfFloat, duration, duration2, duration3, duration4, ObjectAnimator.ofFloat(view, Key.ROTATION, f2, 0.0f).setDuration(j));
        return animatorSet;
    }

    /* JADX INFO: renamed from: s */
    private static Animator m61476s(View view) {
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", view.getResources().getDimension(C14385R.dimen.ksad_live_subscribe_card_count_area_trans_y)).setDuration(250L);
        duration.setInterpolator(interpolatorCreate);
        return duration;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ad */
    public final void mo61412ad(boolean z) {
        super.mo61412ad(z);
        Context context = this.f57118wT.getContext();
        if (C15564as.m71004VM()) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.f57118wT.getLayoutParams();
        layoutParams.width = context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_live_subscribe_card_width_horizontal);
        this.f57118wT.setLayoutParams(layoutParams);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f57066fN)) {
            this.f57068uj.m61046a(1, view.getContext(), 29, 1);
        } else if (view.equals(this.f57118wT)) {
            this.f57068uj.m61046a(1, view.getContext(), 53, 2);
        }
    }
}
