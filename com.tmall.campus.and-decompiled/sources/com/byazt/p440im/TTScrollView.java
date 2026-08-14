package com.byazt.p440im;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 148, 2434})
public class TTScrollView extends ScrollView {

    /* JADX INFO: renamed from: a */
    public boolean f36874a;

    /* JADX INFO: renamed from: dt */
    public boolean f36875dt;

    /* JADX INFO: renamed from: t */
    public InterfaceC8377vf f36876t;

    /* JADX INFO: renamed from: vf */
    public int f36877vf;

    /* JADX INFO: renamed from: com.byazt.im.TTScrollView$vf */
    public interface InterfaceC8377vf {
        /* JADX INFO: renamed from: vf */
        void mo38346vf(boolean z);
    }

    public TTScrollView(Context context) {
        super(context);
        this.f36874a = false;
        this.f36875dt = false;
    }

    @Override // android.widget.ScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.f36874a) {
            return;
        }
        try {
            this.f36874a = true;
            View childAt = ((ViewGroup) getChildAt(0)).getChildAt(1);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            layoutParams.height = getHeight();
            childAt.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            C8826qa.m41125dt("TTScrollView", "onLayout error" + th.toString());
        }
    }

    public void setListener(InterfaceC8377vf interfaceC8377vf) {
        this.f36876t = interfaceC8377vf;
    }

    @Override // android.widget.ScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC8377vf interfaceC8377vf;
        boolean z = true;
        if (motionEvent.getAction() == 1 && getScrollY() < this.f36877vf) {
            if (getScrollY() > this.f36877vf / 2) {
                post(new Runnable() { // from class: com.byazt.im.TTScrollView.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TTScrollView tTScrollView = TTScrollView.this;
                        tTScrollView.smoothScrollTo(0, tTScrollView.f36877vf);
                    }
                });
            } else {
                if (getScrollY() > 0) {
                    post(new Runnable() { // from class: com.byazt.im.TTScrollView.2
                        @Override // java.lang.Runnable
                        public void run() {
                            TTScrollView.this.smoothScrollTo(0, 0);
                        }
                    });
                } else if (getScrollY() != 0) {
                }
                interfaceC8377vf = this.f36876t;
                if (interfaceC8377vf != null && z != this.f36875dt) {
                    interfaceC8377vf.mo38346vf(z);
                }
                this.f36875dt = z;
            }
            z = false;
            interfaceC8377vf = this.f36876t;
            if (interfaceC8377vf != null) {
                interfaceC8377vf.mo38346vf(z);
            }
            this.f36875dt = z;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.f36877vf = getChildAt(0).getMeasuredHeight();
        post(new Runnable() { // from class: com.byazt.im.TTScrollView.3
            @Override // java.lang.Runnable
            public void run() {
                TTScrollView tTScrollView = TTScrollView.this;
                tTScrollView.smoothScrollTo(0, tTScrollView.f36877vf);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public boolean m38345vf() {
        return this.f36875dt;
    }
}
