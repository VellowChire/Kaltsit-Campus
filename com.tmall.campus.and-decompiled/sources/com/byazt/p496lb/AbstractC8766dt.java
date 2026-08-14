package com.byazt.p496lb;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.byazt.p265ar.C7045vf;
import com.byazt.p650sf.C9914vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidgetImp;
import com.byazt.p758wy.InterfaceC10625i;
import com.byazt.p823zt.C11196i;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.lb.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 75, 71})
public abstract class AbstractC8766dt implements InterfaceC10625i {

    /* JADX INFO: renamed from: a */
    public C7045vf f38888a;

    /* JADX INFO: renamed from: t */
    public View f38890t;

    /* JADX INFO: renamed from: dt */
    public Set<ScheduledFuture<?>> f38889dt = new HashSet();

    /* JADX INFO: renamed from: vf */
    public List<ObjectAnimator> f38891vf = mo40758vf();

    /* JADX INFO: renamed from: vf */
    public abstract List<ObjectAnimator> mo40758vf();

    public AbstractC8766dt(View view, C7045vf c7045vf) {
        this.f38890t = view;
        this.f38888a = c7045vf;
    }

    /* JADX INFO: renamed from: t */
    public void m40756t() {
        List<ObjectAnimator> list = this.f38891vf;
        if (list == null) {
            return;
        }
        for (final ObjectAnimator objectAnimator : list) {
            objectAnimator.start();
            if (this.f38888a.m27204cz() > 0.0d) {
                objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.byazt.lb.dt.1
                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationCancel(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationStart(Animator animator) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public void onAnimationRepeat(Animator animator) {
                        objectAnimator.pause();
                        vf vfVar = AbstractC8766dt.this.new vf(objectAnimator);
                        ScheduledFuture<?> scheduledFutureM54934vf = C11196i.m54934vf(vfVar, (long) (AbstractC8766dt.this.f38888a.m27204cz() * 1000.0d), TimeUnit.MILLISECONDS);
                        vfVar.m40759vf(scheduledFutureM54934vf);
                        AbstractC8766dt.this.f38889dt.add(scheduledFutureM54934vf);
                    }
                });
            }
        }
    }

    @Override // com.byazt.p758wy.InterfaceC10625i
    /* JADX INFO: renamed from: a */
    public void mo40753a() {
        List<ObjectAnimator> list = this.f38891vf;
        if (list == null) {
            return;
        }
        for (ObjectAnimator objectAnimator : list) {
            objectAnimator.cancel();
            objectAnimator.removeAllUpdateListeners();
        }
        Iterator<ScheduledFuture<?>> it = this.f38889dt.iterator();
        while (it.hasNext()) {
            it.next().cancel(true);
        }
    }

    /* JADX INFO: renamed from: vf */
    public ObjectAnimator m40757vf(final ObjectAnimator objectAnimator) {
        objectAnimator.setStartDelay((long) (this.f38888a.m27212h() * 1000.0d));
        if (this.f38888a.m27220lg() > 0) {
            objectAnimator.setRepeatCount(this.f38888a.m27220lg() - 1);
        } else {
            objectAnimator.setRepeatCount(-1);
        }
        if (!"normal".equals(this.f38888a.m27224qa())) {
            if ("alternate".equals(this.f38888a.m27224qa()) || "alternate-reverse".equals(this.f38888a.m27224qa())) {
                objectAnimator.setRepeatMode(2);
            } else {
                objectAnimator.setRepeatMode(1);
            }
        }
        if (MUSConstants.EASE_IN_OUT.equals(this.f38888a.m27218ju())) {
            objectAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        } else if (MUSConstants.EASE_IN.equals(this.f38888a.m27224qa())) {
            objectAnimator.setInterpolator(new AccelerateInterpolator());
        } else if (MUSConstants.EASE_OUT.equals(this.f38888a.m27224qa())) {
            objectAnimator.setInterpolator(new DecelerateInterpolator());
        } else {
            objectAnimator.setInterpolator(new LinearInterpolator());
        }
        objectAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.byazt.lb.dt.2
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (valueAnimator.getCurrentPlayTime() > 0) {
                    AbstractC8766dt.this.f38890t.setVisibility(0);
                    if (AbstractC8766dt.this.f38890t.getParent() instanceof DynamicBaseWidgetImp) {
                        ((View) AbstractC8766dt.this.f38890t.getParent()).setVisibility(0);
                    }
                    objectAnimator.removeAllUpdateListeners();
                }
            }
        });
        return objectAnimator;
    }

    /* JADX INFO: renamed from: com.byazt.lb.dt$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 75, 111})
    public class vf implements Runnable {

        /* JADX INFO: renamed from: a */
        public ScheduledFuture<?> f38896a;

        /* JADX INFO: renamed from: vf */
        public ObjectAnimator f38898vf;

        public vf(ObjectAnimator objectAnimator) {
            this.f38898vf = objectAnimator;
        }

        /* JADX INFO: renamed from: vf */
        public void m40759vf(ScheduledFuture<?> scheduledFuture) {
            this.f38896a = scheduledFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C9914vf.m47892vf().m47896t() != null) {
                C9914vf.m47892vf().m47896t().mo44659a().post(new Runnable() { // from class: com.byazt.lb.dt.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        vf.this.f38898vf.resume();
                    }
                });
                if (this.f38896a != null) {
                    AbstractC8766dt.this.f38889dt.remove(this.f38896a);
                }
            }
        }
    }
}
