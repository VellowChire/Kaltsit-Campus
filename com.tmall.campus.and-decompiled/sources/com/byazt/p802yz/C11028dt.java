package com.byazt.p802yz;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.widget.ScrollClickView;
import com.byazt.p369fl.C7795t;
import com.byazt.p369fl.C7798y;
import com.byazt.p413hl.AbstractViewOnTouchListenerC8137t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.InterfaceC11090ju;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: com.byazt.yz.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 434, 71})
public class C11028dt extends AbstractC11027a {

    /* JADX INFO: renamed from: cz */
    public int f50519cz;

    /* JADX INFO: renamed from: h */
    public AtomicInteger f50520h;

    /* JADX INFO: renamed from: jq */
    public String f50521jq;

    /* JADX INFO: renamed from: ju */
    public int f50522ju;

    /* JADX INFO: renamed from: l */
    public float f50523l;

    /* JADX INFO: renamed from: lg */
    public int f50524lg;

    /* JADX INFO: renamed from: qa */
    public AtomicBoolean f50525qa;

    /* JADX INFO: renamed from: tn */
    public InterfaceC11090ju f50526tn;

    /* JADX INFO: renamed from: z */
    public float f50527z;

    public C11028dt(Context context) {
        super(context);
        this.f50522ju = 0;
        this.f50520h = new AtomicInteger(Integer.MAX_VALUE);
        this.f50524lg = Integer.MAX_VALUE;
        this.f50525qa = new AtomicBoolean(true);
        this.f50519cz = 0;
        this.f50521jq = ScrollClickView.DIR_UP;
    }

    @Override // com.byazt.p802yz.AbstractC11027a
    /* JADX INFO: renamed from: vf */
    public boolean mo36952vf(Object... objArr) {
        Object obj;
        Object obj2;
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Map<String, Object> map = this.f50513i;
        if (map != null) {
            Object obj3 = map.get("direction");
            String strValueOf = "all";
            if (obj3 != null && !TextUtils.isEmpty(String.valueOf(obj3))) {
                strValueOf = String.valueOf(obj3);
            }
            this.f50521jq = strValueOf;
            Object obj4 = this.f50513i.get("distance");
            if (obj4 == null) {
                this.f50522ju = 0;
            } else {
                this.f50522ju = C7795t.m34322vf(String.valueOf(obj4), 0);
            }
            if (this.f50520h.get() == Integer.MAX_VALUE && (obj2 = this.f50513i.get("frequency")) != null) {
                this.f50520h.set(C7795t.m34322vf(String.valueOf(obj2), Integer.MAX_VALUE));
            }
            if (this.f50524lg == Integer.MAX_VALUE && (obj = this.f50513i.get("effectiveDuration")) != null) {
                this.f50524lg = C7795t.m34322vf(String.valueOf(obj), Integer.MAX_VALUE);
            }
            Object obj5 = this.f50513i.get("inView");
            if (obj5 != null) {
                this.f50519cz = C7795t.m34322vf(String.valueOf(obj5), 0);
            }
            this.f50525qa.get();
        }
        MotionEvent motionEvent = (MotionEvent) objArr[0];
        m53828vf();
        InterfaceC11090ju interfaceC11090ju = this.f50526tn;
        if (interfaceC11090ju != null) {
            return interfaceC11090ju.mo45225vf(this.f50509a, motionEvent, this.f50516vf, this, this.f50521jq, this.f50522ju, this.f50520h, this.f50519cz, this.f50525qa.get());
        }
        return m53831vf(this.f50509a, motionEvent);
    }

    /* JADX INFO: renamed from: vf */
    private void m53828vf() {
        if (this.f50524lg == Integer.MAX_VALUE || this.f50509a == null || System.currentTimeMillis() - this.f50509a.m36697p() < this.f50524lg) {
            return;
        }
        this.f50525qa.set(false);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m53831vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, MotionEvent motionEvent) {
        byte b;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f50527z = motionEvent.getX();
            this.f50523l = motionEvent.getY();
        } else if (action == 1) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.f50522ju == 0 && this.f50516vf != null) {
                return m53830vf(abstractViewOnTouchListenerC8137t, x, y);
            }
            int iM34334a = C7798y.m34334a(this.f50511fo, x - this.f50527z);
            int iM34334a2 = C7798y.m34334a(this.f50511fo, y - this.f50523l);
            String str = this.f50521jq;
            switch (str.hashCode()) {
                case 3739:
                    b = !str.equals(ScrollClickView.DIR_UP) ? (byte) -1 : (byte) 0;
                    break;
                case 96673:
                    if (str.equals("all")) {
                        b = 4;
                        break;
                    }
                    break;
                case 3089570:
                    if (str.equals(ScrollClickView.DIR_DOWN)) {
                        b = 1;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        b = 2;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        b = 3;
                        break;
                    }
                    break;
            }
            if (b == 0) {
                iM34334a = -iM34334a2;
            } else if (b == 1) {
                iM34334a = iM34334a2;
            } else if (b == 2) {
                iM34334a = -iM34334a;
            } else if (b != 3) {
                iM34334a = (int) Math.abs(Math.sqrt(Math.pow(iM34334a, 2.0d) + Math.pow(iM34334a2, 2.0d)));
            }
            if (iM34334a < this.f50522ju) {
                return false;
            }
            if (this.f50516vf != null) {
                this.f50527z = 0.0f;
                this.f50523l = 0.0f;
                return m53830vf(abstractViewOnTouchListenerC8137t, x, y);
            }
        } else if (action == 3) {
            float rawX = motionEvent.getRawX();
            if (motionEvent.getRawY() != 0.0f || rawX != 0.0f) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53830vf(AbstractViewOnTouchListenerC8137t abstractViewOnTouchListenerC8137t, float f, float f2) {
        if (this.f50520h.get() <= 0 || !this.f50525qa.get()) {
            return false;
        }
        if (this.f50519cz == 1 && !m53829vf(abstractViewOnTouchListenerC8137t.m36677g(), f, f2)) {
            return false;
        }
        this.f50516vf.mo54112vf(abstractViewOnTouchListenerC8137t, this.f50517w, this.f50515t.m54126a(), this.f50515t);
        if (this.f50520h.get() != Integer.MAX_VALUE) {
            this.f50520h.decrementAndGet();
        }
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m53829vf(View view, float f, float f2) {
        return f >= 0.0f && f < ((float) view.getWidth()) && f2 >= 0.0f && f2 < ((float) view.getHeight());
    }

    /* JADX INFO: renamed from: vf */
    public void m53832vf(InterfaceC11090ju interfaceC11090ju) {
        this.f50526tn = interfaceC11090ju;
    }
}
