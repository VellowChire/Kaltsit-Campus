package com.byazt.p418hq;

import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.byazt.p283bm.InterfaceC7246dt;
import com.byazt.p537nb.C9101qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1386, 1387})
public class UGFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public Map<Integer, C9101qa> f35484a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC7246dt f35485vf;

    public UGFrameLayout(Context context) {
        super(context);
    }

    public void setEventMap(Map<Integer, C9101qa> map) {
        this.f35484a = map;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i, int i2) {
        InterfaceC7246dt interfaceC7246dt = this.f35485vf;
        if (interfaceC7246dt != null) {
            int[] iArrMo29955vf = interfaceC7246dt.mo29955vf(i, i2);
            super.onMeasure(iArrMo29955vf[0], iArrMo29955vf[1]);
        } else {
            super.onMeasure(i, i2);
        }
        InterfaceC7246dt interfaceC7246dt2 = this.f35485vf;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29949t();
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        InterfaceC7246dt interfaceC7246dt = this.f35485vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29947dt();
        }
        super.onLayout(z, i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt2 = this.f35485vf;
        if (interfaceC7246dt2 != null) {
            interfaceC7246dt2.mo29950vf(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        Map<Integer, C9101qa> map = this.f35484a;
        if (map == null || !map.containsKey(4)) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public void m36831vf(InterfaceC7246dt interfaceC7246dt) {
        this.f35485vf = interfaceC7246dt;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        InterfaceC7246dt interfaceC7246dt = this.f35485vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29948i();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        InterfaceC7246dt interfaceC7246dt = this.f35485vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29956w();
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        InterfaceC7246dt interfaceC7246dt = this.f35485vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29954vf(z);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InterfaceC7246dt interfaceC7246dt = this.f35485vf;
        if (interfaceC7246dt != null) {
            interfaceC7246dt.mo29945a(i, i2, i3, i4);
        }
    }
}
