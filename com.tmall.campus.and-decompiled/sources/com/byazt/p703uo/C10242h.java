package com.byazt.p703uo;

import android.annotation.SuppressLint;
import android.view.MotionEvent;
import android.view.View;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;

/* JADX INFO: renamed from: com.byazt.uo.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 106, 417})
public class C10242h {

    /* JADX INFO: renamed from: dt */
    public float f46319dt;

    /* JADX INFO: renamed from: i */
    public float f46322i;

    /* JADX INFO: renamed from: mj */
    public int f46323mj;

    /* JADX INFO: renamed from: vf */
    public final vf f46325vf;

    /* JADX INFO: renamed from: w */
    public int f46326w;

    /* JADX INFO: renamed from: z */
    public boolean f46328z;

    /* JADX INFO: renamed from: a */
    public boolean f46318a = false;

    /* JADX INFO: renamed from: t */
    public boolean f46324t = false;

    /* JADX INFO: renamed from: y */
    public boolean f46327y = true;

    /* JADX INFO: renamed from: g */
    public boolean f46321g = false;

    /* JADX INFO: renamed from: fo */
    public final View.OnTouchListener f46320fo = new View.OnTouchListener() { // from class: com.byazt.uo.h.1
        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (C10242h.this.f46325vf.mo50015lg()) {
                return C10242h.this.f46318a || !C10242h.this.f46324t;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                C10242h c10242h = C10242h.this;
                c10242h.f46328z = c10242h.m50007vf(motionEvent);
                C10242h.this.f46319dt = x;
                C10242h.this.f46322i = y;
                C10242h.this.f46326w = (int) x;
                C10242h.this.f46323mj = (int) y;
                C10242h.this.f46327y = true;
                if (C10242h.this.f46325vf != null && C10242h.this.f46324t && !C10242h.this.f46318a) {
                    C10242h.this.f46325vf.mo50016vf(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - C10242h.this.f46326w) > 20.0f || Math.abs(y - C10242h.this.f46323mj) > 20.0f) {
                    C10242h.this.f46327y = false;
                }
                if (!C10242h.this.f46318a) {
                    C10242h.this.f46327y = true;
                }
                C10242h.this.f46321g = false;
                C10242h.this.f46319dt = 0.0f;
                C10242h.this.f46322i = 0.0f;
                C10242h.this.f46326w = 0;
                if (C10242h.this.f46325vf != null) {
                    C10242h.this.f46325vf.mo50016vf(view, C10242h.this.f46327y);
                }
                C10242h.this.f46328z = false;
            } else if (action != 2) {
                if (action == 3) {
                    C10242h.this.f46328z = false;
                }
            } else if (C10242h.this.f46318a && !C10242h.this.f46328z) {
                float f = x - C10242h.this.f46319dt;
                float f2 = y - C10242h.this.f46322i;
                float fAbs = Math.abs(f);
                float fAbs2 = Math.abs(f2);
                if (!C10242h.this.f46321g) {
                    if (fAbs <= 20.0f && fAbs2 <= 20.0f) {
                        return true;
                    }
                    C10242h.this.f46321g = true;
                }
                if (C10242h.this.f46325vf != null) {
                    C10242h.this.f46325vf.mo50014h();
                }
                C10242h.this.f46319dt = x;
                C10242h.this.f46322i = y;
            }
            return C10242h.this.f46318a || !C10242h.this.f46324t;
        }
    };

    /* JADX INFO: renamed from: com.byazt.uo.h$vf */
    public interface vf {
        /* JADX INFO: renamed from: h */
        void mo50014h();

        /* JADX INFO: renamed from: lg */
        boolean mo50015lg();

        /* JADX INFO: renamed from: vf */
        void mo50016vf(View view, boolean z);
    }

    public C10242h(vf vfVar) {
        this.f46325vf = vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m50012vf(View view) {
        if (view != null) {
            view.setOnTouchListener(this.f46320fo);
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m50013vf(boolean z) {
        this.f46324t = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public boolean m50007vf(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int iM54234dt = C11112ab.m54234dt(C9390c.getContext().getApplicationContext());
        int iM54244i = C11112ab.m54244i(C9390c.getContext().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = iM54234dt;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = iM54244i;
        return rawY <= 0.01f * f2 || rawY >= f2 * 0.99f;
    }
}
