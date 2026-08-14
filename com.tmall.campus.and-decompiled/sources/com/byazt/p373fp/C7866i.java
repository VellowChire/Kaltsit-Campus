package com.byazt.p373fp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.beizi.fusion.widget.ScrollClickView;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p537nb.C9101qa;
import com.byazt.p537nb.InterfaceC9095jq;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.byazt.fp.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 736, 73})
public class C7866i {

    /* JADX INFO: renamed from: fo */
    public C9101qa f33672fo;

    /* JADX INFO: renamed from: g */
    public C9101qa f33673g;

    /* JADX INFO: renamed from: h */
    public boolean f33674h;

    /* JADX INFO: renamed from: ju */
    public boolean f33676ju;

    /* JADX INFO: renamed from: l */
    public Context f33677l;

    /* JADX INFO: renamed from: lg */
    public boolean f33678lg;

    /* JADX INFO: renamed from: qa */
    public C7868vf f33680qa;

    /* JADX INFO: renamed from: z */
    public String f33685z;

    /* JADX INFO: renamed from: vf */
    public int f33682vf = 0;

    /* JADX INFO: renamed from: a */
    public int f33670a = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: t */
    public int f33681t = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f33671dt = new AtomicBoolean(true);

    /* JADX INFO: renamed from: i */
    public float f33675i = Float.MIN_VALUE;

    /* JADX INFO: renamed from: w */
    public float f33683w = Float.MIN_VALUE;

    /* JADX INFO: renamed from: mj */
    public Map<Integer, Float> f33679mj = new HashMap();

    /* JADX INFO: renamed from: y */
    public Map<Integer, Float> f33684y = new HashMap();

    public C7866i(Context context, C9101qa c9101qa, boolean z, boolean z2, boolean z3) {
        this.f33677l = context;
        this.f33673g = c9101qa;
        this.f33676ju = z;
        this.f33674h = z2;
        this.f33678lg = z3;
        m34680t();
    }

    public C7866i(Context context, C9101qa c9101qa, C9101qa c9101qa2, boolean z, boolean z2, boolean z3) {
        this.f33677l = context;
        this.f33673g = c9101qa;
        this.f33672fo = c9101qa2;
        this.f33676ju = z;
        this.f33674h = z2;
        this.f33678lg = z3;
        m34680t();
    }

    /* JADX INFO: renamed from: t */
    private void m34680t() {
        if (this.f33674h) {
            this.f33680qa = new C7868vf();
        }
        C9101qa c9101qa = this.f33673g;
        if (c9101qa == null) {
            return;
        }
        this.f33682vf = c9101qa.m42687t().optInt("slideThreshold");
        this.f33685z = this.f33673g.m42687t().optString("slideDirection");
        this.f33670a = this.f33673g.m42687t().optInt("frequency", Integer.MAX_VALUE);
        this.f33681t = this.f33673g.m42687t().optInt("effectiveDuration", Integer.MAX_VALUE);
        this.f33671dt.get();
    }

    /* JADX INFO: renamed from: vf */
    public void m34687vf() {
        if (this.f33681t == Integer.MAX_VALUE) {
            return;
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.byazt.fp.i.1
            @Override // java.lang.Runnable
            public void run() {
                C7866i.this.f33671dt.set(false);
            }
        }, this.f33681t);
    }

    /* JADX INFO: renamed from: a */
    public void m34686a() {
        this.f33675i = Float.MIN_VALUE;
        this.f33683w = Float.MIN_VALUE;
        this.f33679mj.clear();
        this.f33684y.clear();
    }

    /* JADX INFO: renamed from: vf */
    private void m34683vf(int i) {
        this.f33679mj.remove(Integer.valueOf(i));
        this.f33684y.remove(Integer.valueOf(i));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0126  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m34679a(InterfaceC9095jq interfaceC9095jq, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, boolean z) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        int pointerId = motionEvent.getPointerId(actionIndex);
        if (actionMasked == 0) {
            this.f33679mj.put(Integer.valueOf(pointerId), Float.valueOf(motionEvent.getX(actionIndex)));
            this.f33684y.put(Integer.valueOf(pointerId), Float.valueOf(motionEvent.getY(actionIndex)));
            Objects.toString(this.f33679mj.get(Integer.valueOf(pointerId)));
            Objects.toString(this.f33684y.get(Integer.valueOf(pointerId)));
        } else {
            if (actionMasked == 1) {
                if (this.f33679mj.containsKey(Integer.valueOf(pointerId)) && this.f33684y.containsKey(Integer.valueOf(pointerId))) {
                    float fFloatValue = this.f33679mj.get(Integer.valueOf(pointerId)).floatValue();
                    float fFloatValue2 = this.f33684y.get(Integer.valueOf(pointerId)).floatValue();
                    float x = motionEvent.getX(actionIndex);
                    float y = motionEvent.getY(actionIndex);
                    if (this.f33676ju && Math.abs(x - fFloatValue) <= 10.0f && Math.abs(y - fFloatValue2) <= 10.0f && interfaceC9095jq != null) {
                        m34683vf(pointerId);
                        interfaceC9095jq.mo27537vf(this.f33672fo, abstractViewOnTouchListenerC8137t, abstractViewOnTouchListenerC8137t);
                        return true;
                    }
                    if (this.f33682vf == 0 && interfaceC9095jq != null) {
                        m34683vf(pointerId);
                        m34685vf(interfaceC9095jq, this.f33673g, abstractViewOnTouchListenerC8137t);
                        return true;
                    }
                    int iM34334a = C7798y.m34334a(this.f33677l, x - fFloatValue);
                    int iM34334a2 = C7798y.m34334a(this.f33677l, y - fFloatValue2);
                    if (TextUtils.equals(this.f33685z, ScrollClickView.DIR_UP)) {
                        iM34334a = -iM34334a2;
                    } else if (TextUtils.equals(this.f33685z, ScrollClickView.DIR_DOWN)) {
                        iM34334a = iM34334a2;
                    } else if (TextUtils.equals(this.f33685z, "left")) {
                        iM34334a = -iM34334a;
                    } else if (!TextUtils.equals(this.f33685z, "right")) {
                        iM34334a = (int) Math.abs(Math.sqrt(Math.pow(iM34334a, 2.0d) + Math.pow(iM34334a2, 2.0d)));
                    }
                    if (iM34334a < this.f33682vf) {
                        m34683vf(pointerId);
                        m34684vf(abstractViewOnTouchListenerC8137t);
                    } else if (interfaceC9095jq != null) {
                        m34683vf(pointerId);
                        m34685vf(interfaceC9095jq, this.f33673g, abstractViewOnTouchListenerC8137t);
                        return true;
                    }
                }
                return false;
            }
            if (actionMasked == 3) {
                for (int i = 0; i < motionEvent.getPointerCount(); i++) {
                    int pointerId2 = motionEvent.getPointerId(i);
                    if (this.f33679mj.containsKey(Integer.valueOf(pointerId2)) && this.f33684y.containsKey(Integer.valueOf(pointerId2))) {
                        m34683vf(pointerId2);
                    }
                }
                return false;
            }
            if (actionMasked != 5) {
                if (actionMasked == 6) {
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0030  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m34681t(InterfaceC9095jq interfaceC9095jq, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, boolean z) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f33675i = motionEvent.getX();
            this.f33683w = motionEvent.getY();
        } else if (action == 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.f33676ju && Math.abs(x - this.f33675i) <= 10.0f && Math.abs(y - this.f33683w) <= 10.0f && interfaceC9095jq != null) {
                m34686a();
                interfaceC9095jq.mo27537vf(this.f33672fo, abstractViewOnTouchListenerC8137t, abstractViewOnTouchListenerC8137t);
                return true;
            }
            if (this.f33682vf == 0 && interfaceC9095jq != null) {
                m34686a();
                m34685vf(interfaceC9095jq, this.f33673g, abstractViewOnTouchListenerC8137t);
                return true;
            }
            int iM34334a = C7798y.m34334a(this.f33677l, x - this.f33675i);
            int iM34334a2 = C7798y.m34334a(this.f33677l, y - this.f33683w);
            if (TextUtils.equals(this.f33685z, ScrollClickView.DIR_UP)) {
                iM34334a = -iM34334a2;
            } else if (TextUtils.equals(this.f33685z, ScrollClickView.DIR_DOWN)) {
                iM34334a = iM34334a2;
            } else if (TextUtils.equals(this.f33685z, "left")) {
                iM34334a = -iM34334a;
            } else if (!TextUtils.equals(this.f33685z, "right")) {
                iM34334a = (int) Math.abs(Math.sqrt(Math.pow(iM34334a, 2.0d) + Math.pow(iM34334a2, 2.0d)));
            }
            if (iM34334a < this.f33682vf) {
                m34686a();
                m34684vf(abstractViewOnTouchListenerC8137t);
                return false;
            }
            if (interfaceC9095jq != null) {
                m34686a();
                m34685vf(interfaceC9095jq, this.f33673g, abstractViewOnTouchListenerC8137t);
                return true;
            }
            m34686a();
        } else if (action == 3) {
            if (this.f33675i == Float.MIN_VALUE || this.f33683w == Float.MIN_VALUE) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            if (motionEvent.getRawY() != 0.0f || rawX != 0.0f) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34688vf(InterfaceC9095jq interfaceC9095jq, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent, boolean z) {
        C7868vf c7868vf = this.f33680qa;
        if (c7868vf != null) {
            if (c7868vf.m34697vf(motionEvent)) {
                return false;
            }
            this.f33680qa.m34696vf(abstractViewOnTouchListenerC8137t, motionEvent);
        }
        if (this.f33678lg) {
            return m34679a(interfaceC9095jq, abstractViewOnTouchListenerC8137t, motionEvent, z);
        }
        return m34681t(interfaceC9095jq, abstractViewOnTouchListenerC8137t, motionEvent, z);
    }

    /* JADX INFO: renamed from: vf */
    private void m34684vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        C7868vf c7868vf = this.f33680qa;
        if (c7868vf != null) {
            c7868vf.m34695vf(abstractViewOnTouchListenerC8137t);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m34685vf(InterfaceC9095jq interfaceC9095jq, C9101qa c9101qa, AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t) {
        if (this.f33670a <= 0) {
            m34684vf(abstractViewOnTouchListenerC8137t);
            return;
        }
        if (!this.f33671dt.get()) {
            m34684vf(abstractViewOnTouchListenerC8137t);
            return;
        }
        interfaceC9095jq.mo27537vf(c9101qa, abstractViewOnTouchListenerC8137t, abstractViewOnTouchListenerC8137t);
        int i = this.f33670a;
        if (i != Integer.MAX_VALUE) {
            this.f33670a = i - 1;
        }
    }
}
