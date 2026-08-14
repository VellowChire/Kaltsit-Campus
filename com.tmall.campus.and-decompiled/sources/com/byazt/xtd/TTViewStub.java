package com.byazt.xtd;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 510, 1167})
public final class TTViewStub extends View {

    /* JADX INFO: renamed from: a */
    public InterfaceC10846vf f49385a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC10844vf f49386dt;

    /* JADX INFO: renamed from: t */
    public Context f49387t;

    /* JADX INFO: renamed from: vf */
    public WeakReference<View> f49388vf;

    /* JADX INFO: renamed from: com.byazt.xtd.TTViewStub$vf */
    public interface InterfaceC10844vf {
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
    }

    @Override // android.view.View
    @SuppressLint({"MissingSuperCall"})
    public void draw(Canvas canvas) {
    }

    public TTViewStub(Context context, InterfaceC10846vf interfaceC10846vf) {
        super(context);
        this.f49387t = context;
        this.f49385a = interfaceC10846vf;
        setVisibility(8);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        WeakReference<View> weakReference = this.f49388vf;
        if (weakReference != null) {
            View view = weakReference.get();
            if (view != null) {
                view.setVisibility(i);
                return;
            }
            throw new IllegalStateException("setVisibility called on un-referenced view");
        }
        super.setVisibility(i);
        if (i == 0 || i == 4) {
            m52988vf();
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        setMeasuredDimension(0, 0);
    }

    /* JADX INFO: renamed from: vf */
    public View m52988vf() {
        ViewParent parent = getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            InterfaceC10846vf interfaceC10846vf = this.f49385a;
            if (interfaceC10846vf != null) {
                View viewInflate = interfaceC10846vf.inflate(this.f49387t);
                m52987vf(viewInflate, (ViewGroup) parent);
                this.f49388vf = new WeakReference<>(viewInflate);
                return viewInflate;
            }
            throw new IllegalArgumentException("ViewStub must have a valid layoutResource");
        }
        throw new IllegalStateException("ViewStub must have a non-null ViewGroup viewParent");
    }

    /* JADX INFO: renamed from: vf */
    private void m52987vf(View view, ViewGroup viewGroup) {
        int iIndexOfChild = viewGroup.indexOfChild(this);
        viewGroup.removeViewInLayout(this);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            viewGroup.addView(view, iIndexOfChild, layoutParams);
        } else {
            viewGroup.addView(view, iIndexOfChild);
        }
    }

    public void setOnInflateListener(InterfaceC10844vf interfaceC10844vf) {
        this.f49386dt = interfaceC10844vf;
    }
}
