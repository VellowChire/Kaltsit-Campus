package com.byazt.p489kr;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.annotation.UiThread;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 463, 464})
public class RefreshableBannerView extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public boolean f38518a;

    /* JADX INFO: renamed from: dt */
    public final Rect f38519dt;

    /* JADX INFO: renamed from: i */
    public final ViewTreeObserver.OnScrollChangedListener f38520i;

    /* JADX INFO: renamed from: t */
    public boolean f38521t;

    /* JADX INFO: renamed from: vf */
    public boolean f38522vf;

    /* JADX INFO: renamed from: w */
    public InterfaceC8693vf f38523w;

    /* JADX INFO: renamed from: com.byazt.kr.RefreshableBannerView$vf */
    public interface InterfaceC8693vf {
        /* JADX INFO: renamed from: vf */
        void mo31657vf(boolean z);
    }

    public RefreshableBannerView(Context context) {
        super(context);
        this.f38522vf = true;
        this.f38518a = true;
        this.f38521t = true;
        this.f38519dt = new Rect();
        this.f38520i = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.byazt.kr.RefreshableBannerView.1
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public void onScrollChanged() {
                RefreshableBannerView refreshableBannerView = RefreshableBannerView.this;
                refreshableBannerView.f38518a = refreshableBannerView.getGlobalVisibleRect(refreshableBannerView.f38519dt);
                RefreshableBannerView refreshableBannerView2 = RefreshableBannerView.this;
                refreshableBannerView2.m40296vf(refreshableBannerView2.f38518a);
            }
        };
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.f38520i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnScrollChangedListener(this.f38520i);
    }

    @UiThread
    /* JADX INFO: renamed from: vf */
    public void m40298vf(View view) {
        view.setTranslationX(getWidth());
        addView(view);
        ObjectAnimator.ofFloat(view, "translationX", 0.0f).setDuration(250L).start();
        if (getChildCount() > 1) {
            ObjectAnimator duration = ObjectAnimator.ofFloat(getChildAt(0), "translationX", -getWidth()).setDuration(250L);
            duration.addListener(new AnimatorListenerAdapter() { // from class: com.byazt.kr.RefreshableBannerView.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (RefreshableBannerView.this.getChildCount() > 1) {
                        RefreshableBannerView.this.removeViewAt(0);
                        C8651a.m40009vf("TMe", "--==-- after remove, view count: " + RefreshableBannerView.this.getChildCount());
                    }
                }
            });
            duration.start();
        }
    }

    @Override // android.view.View
    public void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        boolean z = i == 0;
        this.f38522vf = z;
        m40296vf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m40296vf(boolean z) {
        boolean z2 = this.f38522vf && this.f38518a;
        if (z) {
            if (!z2 || this.f38521t) {
                return;
            }
            this.f38521t = true;
            InterfaceC8693vf interfaceC8693vf = this.f38523w;
            if (interfaceC8693vf != null) {
                interfaceC8693vf.mo31657vf(true);
                return;
            }
            return;
        }
        if (z2 || !this.f38521t) {
            return;
        }
        this.f38521t = false;
        InterfaceC8693vf interfaceC8693vf2 = this.f38523w;
        if (interfaceC8693vf2 != null) {
            interfaceC8693vf2.mo31657vf(false);
        }
    }

    public void setVisibilityChangeListener(InterfaceC8693vf interfaceC8693vf) {
        this.f38523w = interfaceC8693vf;
    }
}
