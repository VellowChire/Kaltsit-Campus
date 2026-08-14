package com.smartdigimkt.p1330g2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;

/* JADX INFO: renamed from: com.smartdigimkt.g2.s */
/* JADX INFO: loaded from: classes6.dex */
public final class C17969s extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RunnableC17970t f66509a;

    public C17969s(RunnableC17970t runnableC17970t) {
        this.f66509a = runnableC17970t;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        int iIndexOfChild;
        super.onAnimationRepeat(animator);
        try {
            C17973w c17973w = this.f66509a.f66510a;
            if (c17973w.f66514j == null || !c17973w.m76947a()) {
                return;
            }
            AbstractC19107d.m78052a(this.f66509a.f66510a.f66514j);
            C17973w c17973w2 = this.f66509a.f66510a;
            RelativeLayout relativeLayout = (RelativeLayout) c17973w2.f66466d.findViewById(AbstractC19247k.m78322a(c17973w2.f66463a, "myoffer_end_card_id", "id"));
            if (relativeLayout != null) {
                relativeLayout.addView(this.f66509a.f66510a.f66514j);
            } else {
                C17973w c17973w3 = this.f66509a.f66510a;
                View view = c17973w3.f66469g;
                if (view == null || c17973w3.f66466d.indexOfChild(view) <= 0) {
                    iIndexOfChild = -1;
                } else {
                    C17973w c17973w4 = this.f66509a.f66510a;
                    iIndexOfChild = c17973w4.f66466d.indexOfChild(c17973w4.f66469g);
                }
                C17973w c17973w5 = this.f66509a.f66510a;
                c17973w5.f66466d.addView(c17973w5.f66514j, iIndexOfChild);
            }
            this.f66509a.f66510a.f66514j.setAlpha(0.2f);
            this.f66509a.f66510a.f66514j.setVisibility(0);
            this.f66509a.f66510a.f66513i.setVisibility(8);
        } catch (Throwable unused) {
        }
    }
}
