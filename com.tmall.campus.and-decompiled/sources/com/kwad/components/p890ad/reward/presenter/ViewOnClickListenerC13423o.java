package com.kwad.components.p890ad.reward.presenter;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p942e.AbstractC13273a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a;
import com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.RewardActionBarControl;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.widget.C15642a;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.o */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13423o extends C13385b implements View.OnClickListener, InterfaceC13437a {

    /* JADX INFO: renamed from: wS */
    private static long f57385wS = 300;

    /* JADX INFO: renamed from: iF */
    private ImageView f57386iF;

    /* JADX INFO: renamed from: wT */
    private ViewGroup f57387wT;

    /* JADX INFO: renamed from: wU */
    private TextView f57388wU;

    /* JADX INFO: renamed from: wV */
    private boolean f57389wV;

    /* JADX INFO: renamed from: wW */
    private float f57390wW;

    /* JADX INFO: renamed from: wX */
    private WeakReference<View> f57391wX;

    /* JADX INFO: renamed from: wY */
    private C13446r f57392wY;

    /* JADX INFO: renamed from: wZ */
    private boolean f57393wZ = false;
    private InterfaceC13279g mPlayEndPageListener = new AbstractC13273a() { // from class: com.kwad.components.ad.reward.presenter.o.1
        @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
        /* JADX INFO: renamed from: dd */
        public final void mo59968dd() {
            ViewOnClickListenerC13423o.this.hide();
        }
    };

    public ViewOnClickListenerC13423o(C13446r c13446r) {
        this.f57392wY = c13446r;
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onCreate() {
        super.onCreate();
        this.f57390wW = C13256b.m60901hR();
        this.f57389wV = !C13256b.m60903hT() && C13256b.m60902hS();
    }

    private void initView() {
        ViewGroup viewGroup = this.f57387wT;
        if (viewGroup == null) {
            return;
        }
        ImageView imageView = (ImageView) viewGroup.findViewById(C14385R.id.ksad_playabel_pre_tips_icon);
        this.f57386iF = imageView;
        imageView.setBackgroundColor(getContext().getResources().getColor(C14385R.color.ksad_playable_pre_tips_icon_bg));
        this.f57388wU = (TextView) this.f57387wT.findViewById(C14385R.id.ksad_playabel_pre_tips_text);
        this.f57387wT.setOnClickListener(this);
    }

    /* JADX INFO: renamed from: iU */
    private synchronized void m61889iU() {
        if (this.f57393wZ) {
            return;
        }
        C14552c.m67171d(this.f57143uj.mAdTemplate, (JSONObject) null, new C14554b().m67229ee(192).m67222aC(this.f57143uj.f56633sz.getPlayDuration()));
        this.f57393wZ = true;
    }

    /* JADX INFO: renamed from: J */
    public final void m61891J(boolean z) {
        ViewGroup viewGroup = this.f57387wT;
        if (viewGroup == null || viewGroup.getVisibility() == 0) {
            return;
        }
        m61889iU();
        WeakReference<View> weakReference = this.f57391wX;
        if (weakReference != null && weakReference.get() != null) {
            m61888a(this.f57391wX.get().getLayoutParams());
        }
        this.f57387wT.setVisibility(0);
        if (z) {
            this.f57387wT.postDelayed(new Runnable() { // from class: com.kwad.components.ad.reward.presenter.o.2
                @Override // java.lang.Runnable
                public final void run() {
                    ViewOnClickListenerC13423o.this.m61890iV().start();
                }
            }, 2000L);
        }
    }

    public final void hide() {
        ViewGroup viewGroup = this.f57387wT;
        if (viewGroup == null) {
            return;
        }
        viewGroup.setVisibility(8);
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        if (this.f57387wT == null) {
            ViewStub viewStub = (ViewStub) findViewById(C14385R.id.ksad_playable_pre_tips_stub);
            if (viewStub != null) {
                this.f57387wT = (ViewGroup) viewStub.inflate();
            } else {
                this.f57387wT = (ViewGroup) findViewById(C14385R.id.ksad_playable_pre_tips_root);
            }
            initView();
        }
        if (this.f57143uj.m61089ha()) {
            m61888a(new ViewGroup.LayoutParams(-1, this.f57387wT.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_js_actionbar_height)));
        } else {
            this.f57143uj.f56606sB.m61952a(this);
        }
        this.f57143uj.m61068b(this.mPlayEndPageListener);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61077c(this.mPlayEndPageListener);
        this.f57143uj.f56606sB.m61953b(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: iV */
    public Animator m61890iV() {
        ValueAnimator valueAnimatorOfArgb;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f57387wT, "translationX", getContext().getResources().getDimension(C14385R.dimen.ksad_reward_playable_pre_tips_transx));
        Drawable background = this.f57386iF.getBackground();
        if (background instanceof ColorDrawable) {
            final ColorDrawable colorDrawable = (ColorDrawable) background;
            valueAnimatorOfArgb = C15642a.ofArgb(getContext().getResources().getColor(C14385R.color.ksad_playable_pre_tips_icon_bg), getContext().getResources().getColor(C14385R.color.ksad_reward_main_color));
            valueAnimatorOfArgb.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.kwad.components.ad.reward.presenter.o.3
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    colorDrawable.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
                }
            });
        } else {
            valueAnimatorOfArgb = null;
        }
        animatorSet.playTogether(objectAnimatorOfFloat, valueAnimatorOfArgb, ObjectAnimator.ofFloat(this.f57388wU, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(f57385wS);
        return animatorSet;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewGroup viewGroup = this.f57387wT;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        C13254a.m60886gs().m60889a(PlayableSource.PENDANT_CLICK_NOT_AUTO);
        C14552c.m67173e(this.f57143uj.mAdTemplate, null, new C14554b().m67229ee(192).m67222aC(this.f57143uj.f56633sz.getPlayDuration()));
    }

    @Override // com.kwad.components.p890ad.reward.presenter.platdetail.actionbar.InterfaceC13437a
    /* JADX INFO: renamed from: a */
    public final void mo61576a(RewardActionBarControl.ShowActionBarResult showActionBarResult, View view) {
        this.f57391wX = new WeakReference<>(view);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C14994c.m68247d("RewardPlayablePreTips", "onActionBarShown: type: " + showActionBarResult + ", params.height: " + layoutParams.height + ", params.width: " + layoutParams.width);
        m61888a(layoutParams);
    }

    /* JADX INFO: renamed from: a */
    private void m61888a(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.f57387wT.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            if (layoutParams.height == -1) {
                marginLayoutParams.bottomMargin = this.f57387wT.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_playable_pre_tips_margin_bottom_without_actionbar);
            } else {
                int dimensionPixelSize = this.f57387wT.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_playable_pre_tips_margin_bottom);
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams;
                    WeakReference<View> weakReference = this.f57391wX;
                    View view = weakReference != null ? weakReference.get() : null;
                    int height = marginLayoutParams2.height;
                    if (height <= 0 && view != null) {
                        height = view.getHeight();
                    }
                    marginLayoutParams.bottomMargin = height + marginLayoutParams2.bottomMargin + dimensionPixelSize;
                } else {
                    marginLayoutParams.bottomMargin = layoutParams.height + dimensionPixelSize;
                }
            }
            this.f57387wT.setLayoutParams(marginLayoutParams);
        }
    }
}
