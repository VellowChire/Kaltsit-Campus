package com.byazt.p373fp;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.fp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 736, 16})
public class C7868vf {

    /* JADX INFO: renamed from: vf */
    public String f33695vf = "GesThrough_";

    /* JADX INFO: renamed from: a */
    public List<MotionEvent> f33693a = new ArrayList();

    /* JADX INFO: renamed from: t */
    public Set<String> f33694t = Collections.synchronizedSet(new HashSet());

    /* JADX INFO: renamed from: vf */
    public void m34696vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        if (abstractViewOnTouchListenerC8137t == null || motionEvent == null || this.f33693a == null) {
            return;
        }
        m34694vf(abstractViewOnTouchListenerC8137t.m36677g(), abstractViewOnTouchListenerC8137t.m36693n(), motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    public void m34694vf(View view, String str, MotionEvent motionEvent) {
        if (view == null || motionEvent == null || this.f33693a == null) {
            return;
        }
        this.f33695vf = "GesThrough_".concat(String.valueOf(str));
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[0];
        int i2 = iArr[1];
        if (motionEvent.getAction() == 0) {
            m34692vf();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.offsetLocation(i, i2);
        this.f33693a.add(motionEventObtain);
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34697vf(MotionEvent motionEvent) {
        if (motionEvent == null || this.f33694t == null) {
            return false;
        }
        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
        return this.f33694t.contains(motionEvent.getDownTime() + "_" + pointerId);
    }

    /* JADX INFO: renamed from: vf */
    public void m34695vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (this.f33693a.isEmpty() || this.f33694t == null || abstractViewOnTouchListenerC8137t == null || abstractViewOnTouchListenerC8137t.m36677g() == null || abstractViewOnTouchListenerC8137t.m36677g().getRootView() == null) {
            return;
        }
        m34693vf(abstractViewOnTouchListenerC8137t.m36677g());
    }

    /* JADX INFO: renamed from: vf */
    public void m34693vf(View view) {
        if (this.f33693a.isEmpty() || this.f33694t == null || view == null || view.getRootView() == null) {
            return;
        }
        final View rootView = view.getRootView();
        this.f33693a.size();
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.fp.vf.1
            @Override // java.lang.Runnable
            public void run() {
                for (MotionEvent motionEvent : C7868vf.this.f33693a) {
                    if (motionEvent != null) {
                        int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                        C7868vf.this.f33694t.add(motionEvent.getDownTime() + "_" + pointerId);
                        rootView.dispatchTouchEvent(motionEvent);
                        motionEvent.recycle();
                    }
                }
                C7868vf.this.m34692vf();
            }
        }, 300L);
    }

    /* JADX INFO: renamed from: vf */
    public void m34692vf() {
        List<MotionEvent> list = this.f33693a;
        if (list != null) {
            list.clear();
        }
    }
}
