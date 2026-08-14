package com.byazt.p496lb;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.animation.BounceInterpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.p265ar.C7045vf;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.lb.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 73})
public class C8770i extends AbstractC8766dt {
    public C8770i(View view, C7045vf c7045vf) {
        super(view, c7045vf);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.byazt.p496lb.AbstractC8766dt
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public List<ObjectAnimator> mo40758vf() {
        byte b;
        ArrayList arrayList = new ArrayList();
        String strM27223ot = this.f38888a.m27223ot();
        switch (strM27223ot.hashCode()) {
            case 3029889:
                b = !strM27223ot.equals(ProtocolConst.VAL_CORNER_TYPE_BOTH) ? (byte) -1 : (byte) 0;
                break;
            case 3387192:
                if (strM27223ot.equals("none")) {
                    b = 3;
                    break;
                }
                break;
            case 483313230:
                if (strM27223ot.equals("forwards")) {
                    b = 1;
                    break;
                }
                break;
            case 1356771568:
                if (strM27223ot.equals("backwards")) {
                    b = 2;
                    break;
                }
                break;
        }
        if (b == 0) {
            m40766vf(arrayList);
        } else if (b == 1) {
            m40764dt(arrayList);
        } else if (b == 2) {
            m40763a(arrayList);
        } else {
            m40765t(arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private void m40766vf(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationY", 0.0f, -C11201y.m54956vf(C8046dt.getContext(), this.f38888a.m27203c())).setDuration(((int) (this.f38888a.m27209fo() * 1000.0d)) / 2);
        duration.setInterpolator(new LinearInterpolator());
        duration.setRepeatMode(2);
        C7045vf c7045vf = this.f38888a;
        c7045vf.m27236w(c7045vf.m27220lg() * 2);
        list.add(m40757vf(duration));
    }

    /* JADX INFO: renamed from: a */
    private void m40763a(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationY", 0.0f, -C11201y.m54956vf(C8046dt.getContext(), this.f38888a.m27203c())).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.byazt.lb.i.1
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C8770i.this.f38890t.setTranslationY(0.0f);
            }
        });
        list.add(m40757vf(duration));
    }

    /* JADX INFO: renamed from: t */
    private void m40765t(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationY", 0.0f, -C11201y.m54956vf(C8046dt.getContext(), this.f38888a.m27203c())).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        duration.addListener(new Animator.AnimatorListener() { // from class: com.byazt.lb.i.2
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                C8770i.this.f38890t.setTranslationY(0.0f);
            }
        });
        list.add(m40757vf(duration));
    }

    /* JADX INFO: renamed from: dt */
    private void m40764dt(List<ObjectAnimator> list) {
        ObjectAnimator duration = ObjectAnimator.ofFloat(this.f38890t, "translationY", 0.0f, -C11201y.m54956vf(C8046dt.getContext(), this.f38888a.m27203c())).setDuration((int) (this.f38888a.m27209fo() * 1000.0d));
        duration.setInterpolator(new BounceInterpolator());
        list.add(m40757vf(duration));
    }
}
