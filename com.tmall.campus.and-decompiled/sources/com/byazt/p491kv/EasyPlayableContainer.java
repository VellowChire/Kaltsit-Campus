package com.byazt.p491kv;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.byazt.p271az.AbstractC7087ju;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7108qa;
import com.byazt.p426hy.C8190vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 306, 1656})
public class EasyPlayableContainer extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final C7108qa f38595a;

    /* JADX INFO: renamed from: dt */
    public int f38596dt;

    /* JADX INFO: renamed from: i */
    public AbstractC7087ju f38597i;

    /* JADX INFO: renamed from: t */
    public final C7088k f38598t;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8722mj f38599vf;

    public EasyPlayableContainer(@NonNull Context context, InterfaceC8722mj interfaceC8722mj, C7108qa c7108qa, C7088k c7088k, AbstractC7087ju abstractC7087ju) {
        super(context);
        this.f38596dt = 0;
        this.f38599vf = interfaceC8722mj;
        this.f38595a = c7108qa;
        this.f38598t = c7088k;
        this.f38597i = abstractC7087ju;
    }

    public void setIfStayTop(int i) {
        this.f38596dt = i;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m40356vf() {
        return this.f38596dt == 1;
    }

    /* JADX INFO: renamed from: vf */
    public static void m40355vf(ViewGroup viewGroup) {
        int childCount = viewGroup.getChildCount();
        boolean z = false;
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof EasyPlayableContainer) {
                EasyPlayableContainer easyPlayableContainer = (EasyPlayableContainer) childAt;
                if (easyPlayableContainer.m40356vf()) {
                    easyPlayableContainer.bringToFront();
                    z = true;
                }
            }
        }
        if (z) {
            viewGroup.invalidate();
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f38595a != null) {
            float fM54235dt = C11112ab.m54235dt(getContext(), motionEvent.getX());
            float fM54235dt2 = C11112ab.m54235dt(getContext(), motionEvent.getY());
            if (this.f38595a.m28749vf(fM54235dt, fM54235dt2)) {
                return super.onInterceptTouchEvent(motionEvent);
            }
            if (motionEvent.getAction() == 0) {
                new C8190vf(this.f38598t, this.f38597i).m37181vf(this.f38598t, fM54235dt, fM54235dt2, 1);
            }
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f38595a != null) {
            if (this.f38595a.m28749vf(C11112ab.m54235dt(getContext(), motionEvent.getX()), C11112ab.m54235dt(getContext(), motionEvent.getY()))) {
                return super.onTouchEvent(motionEvent);
            }
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC8722mj interfaceC8722mj = this.f38599vf;
        if (interfaceC8722mj != null) {
            interfaceC8722mj.mo38862a();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC8722mj interfaceC8722mj = this.f38599vf;
        if (interfaceC8722mj != null) {
            interfaceC8722mj.mo38865t();
        }
    }
}
