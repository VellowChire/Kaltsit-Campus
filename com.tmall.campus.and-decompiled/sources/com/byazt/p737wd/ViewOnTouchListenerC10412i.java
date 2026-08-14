package com.byazt.p737wd;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.wd.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 73})
public class ViewOnTouchListenerC10412i implements View.OnTouchListener {

    /* JADX INFO: renamed from: dt */
    public float f47352dt;

    /* JADX INFO: renamed from: g */
    public boolean f47353g;

    /* JADX INFO: renamed from: i */
    public float f47354i;

    /* JADX INFO: renamed from: mj */
    public InterfaceC8421y f47355mj;

    /* JADX INFO: renamed from: w */
    public boolean f47358w;

    /* JADX INFO: renamed from: y */
    public int f47359y;

    /* JADX INFO: renamed from: vf */
    public Map<Integer, Float> f47357vf = new HashMap();

    /* JADX INFO: renamed from: a */
    public Map<Integer, Float> f47351a = new HashMap();

    /* JADX INFO: renamed from: t */
    public Map<Integer, Boolean> f47356t = new HashMap();

    public ViewOnTouchListenerC10412i(InterfaceC8421y interfaceC8421y, int i, boolean z) {
        this.f47355mj = interfaceC8421y;
        this.f47359y = i;
        this.f47353g = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d2  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m50874vf(MotionEvent motionEvent) {
        InterfaceC8421y interfaceC8421y;
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                Boolean bool = this.f47356t.get(Integer.valueOf(pointerId));
                if (bool == null || !bool.booleanValue()) {
                    m50873vf(pointerId);
                    return false;
                }
                Float f = this.f47357vf.get(Integer.valueOf(pointerId));
                Float f2 = this.f47351a.get(Integer.valueOf(pointerId));
                if (f != null && f2 != null) {
                    int iM54951a = C11201y.m54951a(C8046dt.getContext(), Math.abs(f2.floatValue() - f.floatValue()));
                    if (f2.floatValue() - f.floatValue() < 0.0f && iM54951a > this.f47359y && (interfaceC8421y = this.f47355mj) != null) {
                        interfaceC8421y.mo38487vf();
                    }
                }
                m50873vf(pointerId);
            } else if (actionMasked == 2) {
                for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                    int pointerId2 = motionEvent.getPointerId(i);
                    float y = motionEvent.getY(i);
                    Float f3 = this.f47357vf.get(Integer.valueOf(pointerId2));
                    if (f3 != null) {
                        this.f47351a.put(Integer.valueOf(pointerId2), Float.valueOf(y));
                        if (Math.abs(y - f3.floatValue()) > 10.0f) {
                            this.f47356t.put(Integer.valueOf(pointerId2), Boolean.TRUE);
                        }
                    }
                }
            } else if (actionMasked == 3) {
                m50872vf();
            } else if (actionMasked == 5) {
                this.f47357vf.put(Integer.valueOf(pointerId), Float.valueOf(motionEvent.getY(actionIndex)));
                this.f47356t.put(Integer.valueOf(pointerId), Boolean.FALSE);
            } else if (actionMasked == 6) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m50871a(MotionEvent motionEvent) {
        InterfaceC8421y interfaceC8421y;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47352dt = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.f47354i = y;
                if (Math.abs(y - this.f47352dt) > 10.0f) {
                    this.f47358w = true;
                }
            }
        } else {
            if (!this.f47358w) {
                return false;
            }
            int iM54951a = C11201y.m54951a(C8046dt.getContext(), Math.abs(this.f47354i - this.f47352dt));
            if (this.f47354i - this.f47352dt < 0.0f && iM54951a > this.f47359y && (interfaceC8421y = this.f47355mj) != null) {
                interfaceC8421y.mo38487vf();
                this.f47352dt = 0.0f;
                this.f47354i = 0.0f;
                this.f47358w = false;
            }
        }
        return true;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f47353g) {
            return m50874vf(motionEvent);
        }
        return m50871a(motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private void m50873vf(int i) {
        this.f47357vf.remove(Integer.valueOf(i));
        this.f47351a.remove(Integer.valueOf(i));
        this.f47356t.remove(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: vf */
    private void m50872vf() {
        this.f47357vf.clear();
        this.f47351a.clear();
        this.f47356t.clear();
    }
}
