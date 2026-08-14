package com.kwad.components.p890ad.reward.p939b;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.alibaba.fastjson.asm.Opcodes;
import com.kwad.components.p890ad.reward.p938a.C13256b;
import com.kwad.components.p890ad.reward.p954n.AbstractC13356d;
import com.kwad.components.p890ad.reward.p954n.C13370r;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdProductInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.response.model.CouponInfo;
import com.kwad.sdk.p1084c.p1085a.C14445a;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import com.kwad.sdk.wrapper.C15668m;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnClickListenerC13258a extends AbstractC13356d implements View.OnClickListener {

    /* JADX INFO: renamed from: fM */
    private TextView f56519fM;

    /* JADX INFO: renamed from: kO */
    private TextView f56520kO;
    private final ViewGroup mRootContainer;

    /* JADX INFO: renamed from: uG */
    private int[] f56521uG;

    /* JADX INFO: renamed from: uH */
    private View f56522uH;

    /* JADX INFO: renamed from: uI */
    private ImageView f56523uI;

    /* JADX INFO: renamed from: uJ */
    private TextView f56524uJ;

    /* JADX INFO: renamed from: uK */
    private Button f56525uK;

    /* JADX INFO: renamed from: uL */
    @Nullable
    private b f56526uL;

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.b.a$b */
    public interface b {
        /* JADX INFO: renamed from: if */
        void mo60939if();

        /* JADX INFO: renamed from: ig */
        void mo60940ig();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Animator m60920a(ViewOnClickListenerC13258a viewOnClickListenerC13258a, View view) {
        return m60929n(view);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Animator m60921a(ViewOnClickListenerC13258a viewOnClickListenerC13258a, ImageView imageView, long j) {
        return m60919a(imageView, j);
    }

    public ViewOnClickListenerC13258a(Context context, @Nullable ViewGroup viewGroup, @Nullable int[] iArr) {
        this.f56521uG = iArr;
        ViewGroup viewGroup2 = (ViewGroup) C15668m.m71590a(context, C14385R.layout.ksad_reward_coupon_dialog, viewGroup, false);
        this.mRootContainer = viewGroup2;
        m60927f(viewGroup2);
    }

    /* JADX INFO: renamed from: a */
    public final void m60931a(@Nullable b bVar) {
        this.f56526uL = bVar;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.mRootContainer;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        m60923a(a.m60934U(c13370r.getAdTemplate()));
        this.mRootContainer.post(new AnonymousClass1(c13370r, C13256b.m60904hU()));
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.b.a$1, reason: invalid class name */
    public class AnonymousClass1 extends AbstractRunnableC15583bi {

        /* JADX INFO: renamed from: uM */
        final /* synthetic */ C13370r f56527uM;

        /* JADX INFO: renamed from: uN */
        final /* synthetic */ long f56528uN;

        public AnonymousClass1(C13370r c13370r, long j) {
            this.f56527uM = c13370r;
            this.f56528uN = j;
        }

        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
        public final void doTask() {
            ViewOnClickListenerC13258a viewOnClickListenerC13258a = ViewOnClickListenerC13258a.this;
            final Animator animatorM60920a = ViewOnClickListenerC13258a.m60920a(viewOnClickListenerC13258a, viewOnClickListenerC13258a.f56522uH);
            animatorM60920a.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.b.a.1.1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    animatorM60920a.removeListener(this);
                    C14552c.m67139b(AnonymousClass1.this.f56527uM.getAdTemplate(), Opcodes.RET, (JSONObject) null);
                    ViewOnClickListenerC13258a viewOnClickListenerC13258a2 = ViewOnClickListenerC13258a.this;
                    ViewOnClickListenerC13258a.m60921a(viewOnClickListenerC13258a2, viewOnClickListenerC13258a2.f56523uI, AnonymousClass1.this.f56528uN).start();
                    C15599by.m71276a(new Runnable() { // from class: com.kwad.components.ad.reward.b.a.1.1.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewOnClickListenerC13258a.this.m60928ic();
                        }
                    }, null, AnonymousClass1.this.f56528uN);
                }
            });
            animatorM60920a.start();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m60923a(a aVar) {
        if (aVar == null) {
            return;
        }
        TextView textView = this.f56520kO;
        if (textView != null) {
            textView.setText(aVar.getTitle());
        }
        TextView textView2 = this.f56524uJ;
        if (textView2 != null) {
            textView2.setText(aVar.m60936Q(this.mRootContainer.getContext()));
        }
        TextView textView3 = this.f56519fM;
        if (textView3 != null) {
            textView3.setText(aVar.m60937id());
        }
        Button button = this.f56525uK;
        if (button != null) {
            button.setText(aVar.m60938ie());
        }
    }

    /* JADX INFO: renamed from: f */
    private void m60927f(ViewGroup viewGroup) {
        this.f56522uH = viewGroup.findViewById(C14385R.id.ksad_coupon_dialog_card);
        this.f56523uI = (ImageView) viewGroup.findViewById(C14385R.id.ksad_coupon_dialog_bg);
        this.f56520kO = (TextView) viewGroup.findViewById(C14385R.id.ksad_coupon_dialog_title);
        this.f56524uJ = (TextView) viewGroup.findViewById(C14385R.id.ksad_coupon_dialog_content);
        this.f56519fM = (TextView) viewGroup.findViewById(C14385R.id.ksad_coupon_dialog_desc);
        Button button = (Button) viewGroup.findViewById(C14385R.id.ksad_coupon_dialog_btn_action);
        this.f56525uK = button;
        button.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        b bVar;
        if (!view.equals(this.f56525uK) || (bVar = this.f56526uL) == null) {
            return;
        }
        bVar.mo60939if();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: ic */
    public void m60928ic() {
        final Animator animatorM60930o = m60930o(this.f56522uH);
        animatorM60930o.addListener(new AnimatorListenerAdapter() { // from class: com.kwad.components.ad.reward.b.a.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                animatorM60930o.removeListener(this);
                if (ViewOnClickListenerC13258a.this.f56526uL != null) {
                    ViewOnClickListenerC13258a.this.f56526uL.mo60940ig();
                }
            }
        });
        animatorM60930o.start();
    }

    /* JADX INFO: renamed from: n */
    private static Animator m60929n(View view) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(300L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX INFO: renamed from: a */
    private static Animator m60919a(ImageView imageView, long j) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", imageView.getAlpha(), 0.0f);
        objectAnimatorOfFloat.setDuration(j);
        return objectAnimatorOfFloat;
    }

    /* JADX INFO: renamed from: o */
    private Animator m60930o(View view) {
        ObjectAnimator objectAnimatorOfFloat;
        ObjectAnimator objectAnimatorOfFloat2;
        int[] iArrM66632L;
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.89f, 0.02f, 0.72f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.0f);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.0f);
        objectAnimatorOfFloat3.setInterpolator(interpolatorCreate);
        objectAnimatorOfFloat4.setInterpolator(interpolatorCreate);
        int[] iArr = this.f56521uG;
        if (iArr == null || iArr.length < 2 || (iArrM66632L = C14445a.m66632L(view)) == null) {
            objectAnimatorOfFloat = null;
            objectAnimatorOfFloat2 = null;
        } else {
            Interpolator interpolatorCreate2 = PathInterpolatorCompat.create(0.33f, 0.0f, 0.83f, 1.0f);
            objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", this.f56521uG[0] - iArrM66632L[0]);
            objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", this.f56521uG[1] - iArrM66632L[1]);
            objectAnimatorOfFloat.setInterpolator(interpolatorCreate2);
            objectAnimatorOfFloat2.setInterpolator(interpolatorCreate2);
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 1.0f);
        objectAnimatorOfFloat5.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat6.setDuration(200L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playSequentially(objectAnimatorOfFloat5, objectAnimatorOfFloat6);
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.setDuration(500L);
        if (objectAnimatorOfFloat != null) {
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, animatorSet, objectAnimatorOfFloat, objectAnimatorOfFloat2);
        } else {
            animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4, animatorSet);
        }
        return animatorSet2;
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.b.a$a */
    public static class a {
        private CharSequence title;

        /* JADX INFO: renamed from: uT */
        private CharSequence f56535uT;

        /* JADX INFO: renamed from: uU */
        private CharSequence f56536uU;

        /* JADX INFO: renamed from: uV */
        private CharSequence f56537uV;

        private a(@NonNull CouponInfo couponInfo) {
            this.title = couponInfo.displayTitle;
            this.f56535uT = couponInfo.displayValue;
            if (!TextUtils.isEmpty(couponInfo.displayBase)) {
                this.f56536uU = String.format("满%s可用", couponInfo.displayBase);
            } else {
                this.f56536uU = "";
            }
            this.f56537uV = couponInfo.displayActionWords;
        }

        public final CharSequence getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: Q */
        public final CharSequence m60936Q(Context context) {
            AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(context.getResources().getDimensionPixelSize(C14385R.dimen.ksad_coupon_dialog_value_prefix_text_size));
            SpannableString spannableString = new SpannableString("¥" + ((Object) this.f56535uT));
            spannableString.setSpan(absoluteSizeSpan, 0, 1, 17);
            return spannableString;
        }

        /* JADX INFO: renamed from: id */
        public final CharSequence m60937id() {
            return this.f56536uU;
        }

        /* JADX INFO: renamed from: ie */
        public final CharSequence m60938ie() {
            return this.f56537uV;
        }

        @Nullable
        /* JADX INFO: renamed from: U */
        public static a m60934U(AdTemplate adTemplate) {
            List<CouponInfo> list;
            AdProductInfo adProductInfoM68963dc = C15132a.m68963dc(C15136e.m69168eO(adTemplate));
            if (adProductInfoM68963dc == null || (list = adProductInfoM68963dc.couponList) == null || list.size() <= 0) {
                return null;
            }
            return m60935a(adProductInfoM68963dc.couponList.get(0));
        }

        @Nullable
        /* JADX INFO: renamed from: a */
        private static a m60935a(CouponInfo couponInfo) {
            if (couponInfo == null) {
                return null;
            }
            return new a(couponInfo);
        }
    }
}
