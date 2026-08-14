package com.byazt.xtd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8811fo;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 510, 1572})
public class LazeLayout<T extends View> extends View {

    /* JADX INFO: renamed from: a */
    public volatile Context f49371a;

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f49372dt;

    /* JADX INFO: renamed from: i */
    public AtomicBoolean f49373i;

    /* JADX INFO: renamed from: mj */
    public View.OnTouchListener f49374mj;

    /* JADX INFO: renamed from: t */
    public InterfaceC10843vf f49375t;

    /* JADX INFO: renamed from: vf */
    public volatile InterfaceC10846vf<T> f49376vf;

    /* JADX INFO: renamed from: w */
    public View.OnClickListener f49377w;

    /* JADX INFO: renamed from: y */
    public T f49378y;

    /* JADX INFO: renamed from: com.byazt.xtd.LazeLayout$vf */
    public interface InterfaceC10843vf<T extends View> {
        void onFill(T t);
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public LazeLayout(Context context, InterfaceC10846vf interfaceC10846vf, InterfaceC10843vf interfaceC10843vf) {
        super(context);
        this.f49372dt = new AtomicBoolean(false);
        this.f49373i = new AtomicBoolean(false);
        this.f49376vf = interfaceC10846vf;
        this.f49371a = context;
        this.f49375t = interfaceC10843vf;
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f49373i.set(true);
        if (this.f49372dt.get()) {
            return;
        }
        this.f49372dt.set(true);
        T t = this.f49378y;
        if (t != null) {
            m52983vf(t, getParent());
        } else {
            C8811fo.m40999t().post(new Runnable() { // from class: com.byazt.xtd.LazeLayout.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        LazeLayout lazeLayout = LazeLayout.this;
                        lazeLayout.f49378y = lazeLayout.f49376vf.inflate(LazeLayout.this.f49371a);
                        if (LazeLayout.this.f49378y == null) {
                            return;
                        }
                        LazeLayout lazeLayout2 = LazeLayout.this;
                        lazeLayout2.m52983vf(lazeLayout2.f49378y, LazeLayout.this.getParent());
                    } catch (Exception e) {
                        C8826qa.m41122a("LazeLayout", "inflate error", e);
                    }
                }
            });
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f49373i.set(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m52983vf(final T t, final ViewParent viewParent) {
        if (t == null) {
            return;
        }
        if (viewParent == null) {
            if (this.f49373i.get()) {
                C8811fo.m40999t().postDelayed(new Runnable() { // from class: com.byazt.xtd.LazeLayout.2
                    @Override // java.lang.Runnable
                    public void run() {
                        LazeLayout lazeLayout = LazeLayout.this;
                        lazeLayout.m52983vf(t, lazeLayout.getParent());
                    }
                }, 50L);
                return;
            } else {
                this.f49372dt.set(false);
                return;
            }
        }
        if (viewParent instanceof ViewGroup) {
            C8075y.m36205vf(new Runnable() { // from class: com.byazt.xtd.LazeLayout.3
                @Override // java.lang.Runnable
                public void run() {
                    if (LazeLayout.this.f49373i.get()) {
                        LazeLayout.this.m52982vf(t, (ViewGroup) viewParent);
                    } else {
                        LazeLayout.this.f49372dt.set(false);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m52982vf(T t, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        this.f49371a = null;
        this.f49376vf = null;
        ViewParent parent = t.getParent();
        if (parent != null) {
            ((ViewGroup) parent).removeView(t);
        }
        View.OnClickListener onClickListener = this.f49377w;
        if (onClickListener != null) {
            t.setOnClickListener(onClickListener);
        }
        View.OnTouchListener onTouchListener = this.f49374mj;
        if (onTouchListener != null) {
            t.setOnTouchListener(onTouchListener);
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(t, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(t, iIndexOfChild);
        }
        InterfaceC10843vf interfaceC10843vf = this.f49375t;
        if (interfaceC10843vf != null) {
            interfaceC10843vf.onFill(t);
        }
        this.f49378y = null;
    }

    /* JADX INFO: renamed from: vf */
    public void m52986vf() {
        this.f49378y = null;
        this.f49376vf = null;
        this.f49371a = null;
        this.f49375t = null;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f49377w = onClickListener;
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        this.f49374mj = onTouchListener;
    }
}
