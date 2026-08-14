package com.byazt.p496lb;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.byazt.p265ar.C7045vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 88})
public class C8767fo extends AbstractC8766dt {

    /* JADX INFO: renamed from: dt */
    public vf f38900dt;

    /* JADX INFO: renamed from: i */
    public float f38901i;

    /* JADX INFO: renamed from: w */
    public float f38902w;

    public C8767fo(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> mo40758vf() {
        int i;
        String str;
        View view = this.f38890t;
        if ((view instanceof ImageView) && (view.getParent() instanceof DynamicBaseWidget)) {
            this.f38890t = (View) this.f38890t.getParent();
        }
        this.f38890t.setAlpha(0.0f);
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "alpha", 0.0f, 1.0f).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        this.f38900dt = new vf(this.f38890t);
        final int i2 = this.f38890t.getLayoutParams().height;
        this.f38901i = i2;
        this.f38902w = this.f38890t.getLayoutParams().width;
        if ("left".equals(this.f38888a.m27230vf()) || "right".equals(this.f38888a.m27230vf())) {
            i = (int) this.f38902w;
            str = "width";
        } else {
            str = "height";
            i = i2;
        }
        ObjectAnimator duration2 = ObjectAnimator.ofInt(this.f38900dt, str, 0, i).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        ArrayList arrayList = new ArrayList();
        arrayList.add(m40757vf(duration));
        arrayList.add(m40757vf(duration2));
        ((ObjectAnimator) arrayList.get(0)).addListener(new Animator.AnimatorListener() { // from class: com.byazt.lb.fo.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator, boolean z) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C8767fo.this.f38900dt.m40762vf(i2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: renamed from: com.byazt.lb.fo$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 75, MediaPlayer.MEDIA_PLAYER_OPTION_OPEN_VOICE_IN_PREPARE})
    public class vf {

        /* JADX INFO: renamed from: a */
        public View f38905a;

        public vf(View view) {
            this.f38905a = view;
        }

        /* JADX INFO: renamed from: vf */
        public void m40762vf(int i) {
            if ("top".equals(C8767fo.this.f38888a.m27230vf())) {
                if (C8767fo.this.f38890t instanceof ViewGroup) {
                    for (int i2 = 0; i2 < ((ViewGroup) C8767fo.this.f38890t).getChildCount(); i2++) {
                        ((ViewGroup) C8767fo.this.f38890t).getChildAt(i2).setTranslationY(i - C8767fo.this.f38901i);
                    }
                }
                C8767fo c8767fo = C8767fo.this;
                c8767fo.f38890t.setTranslationY(c8767fo.f38901i - i);
                return;
            }
            ViewGroup.LayoutParams layoutParams = this.f38905a.getLayoutParams();
            layoutParams.height = i;
            this.f38905a.setLayoutParams(layoutParams);
            this.f38905a.requestLayout();
        }
    }
}
