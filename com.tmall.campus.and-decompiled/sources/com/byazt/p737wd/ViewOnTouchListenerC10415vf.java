package com.byazt.p737wd;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.byazt.wd.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 16})
public class ViewOnTouchListenerC10415vf implements View.OnTouchListener {

    /* JADX INFO: renamed from: t */
    public static int f47381t = 10;

    /* JADX INFO: renamed from: a */
    public float f47382a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC8421y f47383dt;

    /* JADX INFO: renamed from: i */
    public int f47386i;

    /* JADX INFO: renamed from: vf */
    public float f47388vf;

    /* JADX INFO: renamed from: w */
    public RectF f47389w = new RectF();

    /* JADX INFO: renamed from: mj */
    public long f47387mj = 0;

    /* JADX INFO: renamed from: y */
    public final int f47390y = 200;

    /* JADX INFO: renamed from: g */
    public final int f47385g = 3;

    /* JADX INFO: renamed from: fo */
    public SoftReference<ViewGroup> f47384fo = new SoftReference<>(null);

    public ViewOnTouchListenerC10415vf(InterfaceC8421y interfaceC8421y, int i, final ViewGroup viewGroup) {
        this.f47386i = f47381t;
        this.f47383dt = interfaceC8421y;
        if (i > 0) {
            this.f47386i = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.byazt.wd.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    ViewOnTouchListenerC10415vf.this.f47384fo = new SoftReference(viewGroup);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private RectF m50877vf(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new RectF(iArr[0], iArr[1], r2 + view.getWidth(), iArr[1] + view.getHeight());
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC8421y interfaceC8421y;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47389w = m50877vf(this.f47384fo.get());
            this.f47388vf = motionEvent.getRawX();
            this.f47382a = motionEvent.getRawY();
            this.f47387mj = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f47389w;
            if (rectF != null && !rectF.contains(this.f47388vf, this.f47382a)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.f47388vf);
            float fAbs2 = Math.abs(rawY - this.f47382a);
            int i = this.f47386i;
            if (fAbs >= i && fAbs2 >= i) {
                InterfaceC8421y interfaceC8421y2 = this.f47383dt;
                if (interfaceC8421y2 != null) {
                    interfaceC8421y2.mo38487vf();
                }
            } else if ((System.currentTimeMillis() - this.f47387mj < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (interfaceC8421y = this.f47383dt) != null) {
                interfaceC8421y.mo38487vf();
            }
        }
        return true;
    }
}
