package com.kwad.components.p890ad.reward.p954n;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.TextView;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.g */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13359g extends AbstractC13371s implements View.OnClickListener {

    /* JADX INFO: renamed from: kO */
    private TextView f56988kO;

    /* JADX INFO: renamed from: uj */
    private C13290g f56989uj;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.n.g$a */
    public interface a {
        /* JADX INFO: renamed from: iS */
        void mo61430iS();
    }

    public ViewOnClickListenerC13359g(C13290g c13290g) {
        this.f56989uj = c13290g;
    }

    /* JADX INFO: renamed from: h */
    public final void m61429h(ViewGroup viewGroup) {
        super.m61503a(viewGroup, C14385R.id.ksad_card_tips_view, C14385R.id.ksad_card_tips_root);
        if (this.f56988kO == null) {
            this.f56988kO = (TextView) this.f57118wT.findViewById(C14385R.id.ksad_card_tips_title);
        }
        this.f57118wT.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m61428a(final a aVar, long j) {
        final Animator animatorM61427r = m61427r(this.f57118wT);
        if (animatorM61427r == null) {
            aVar.mo61430iS();
        } else {
            animatorM61427r.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.n.g.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    super.onAnimationCancel(animator);
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo61430iS();
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.mo61430iS();
                    }
                }
            });
            this.f57118wT.postDelayed(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.n.g.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    animatorM61427r.start();
                }
            }, 500L);
        }
    }

    /* JADX INFO: renamed from: r */
    private static Animator m61427r(View view) {
        if (view == null) {
            return null;
        }
        int dimensionPixelSize = view.getContext().getResources().getDimensionPixelSize(C14385R.dimen.ksad_live_card_tips_animation_y);
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 0.58f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "translationY", -dimensionPixelSize).setDuration(500L);
        duration.setInterpolator(interpolatorCreate);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f).setDuration(2500L);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "translationY", 0.0f).setDuration(500L);
        duration3.setInterpolator(interpolatorCreate);
        animatorSet.playSequentially(duration, duration2, duration3);
        return animatorSet;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        String str;
        TextView textView;
        super.mo60932a(c13370r);
        AdTemplate adTemplate = c13370r.getAdTemplate();
        if (adTemplate == null || (str = C15133b.m69035dU(adTemplate).title) == null || (textView = this.f56988kO) == null) {
            return;
        }
        textView.setText(str);
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13371s, com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.f57118wT;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        if (view.equals(this.f57118wT)) {
            C13290g c13290g = this.f56989uj;
            c13290g.m61046a(1, c13290g.mContext, 1, 1);
        }
    }
}
