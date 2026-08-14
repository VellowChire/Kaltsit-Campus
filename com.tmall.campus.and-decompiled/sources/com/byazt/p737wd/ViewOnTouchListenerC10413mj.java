package com.byazt.p737wd;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import java.lang.ref.SoftReference;

/* JADX INFO: renamed from: com.byazt.wd.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, 120})
public class ViewOnTouchListenerC10413mj implements View.OnTouchListener {

    /* JADX INFO: renamed from: t */
    public static int f47360t = 10;

    /* JADX INFO: renamed from: a */
    public float f47361a;

    /* JADX INFO: renamed from: dt */
    public InterfaceC8421y f47362dt;

    /* JADX INFO: renamed from: i */
    public int f47365i;

    /* JADX INFO: renamed from: vf */
    public float f47367vf;

    /* JADX INFO: renamed from: w */
    public RectF f47368w = new RectF();

    /* JADX INFO: renamed from: mj */
    public long f47366mj = 0;

    /* JADX INFO: renamed from: y */
    public final int f47369y = 200;

    /* JADX INFO: renamed from: g */
    public final int f47364g = 3;

    /* JADX INFO: renamed from: fo */
    public SoftReference<View> f47363fo = new SoftReference<>(null);

    public ViewOnTouchListenerC10413mj(InterfaceC8421y interfaceC8421y, int i, final ViewGroup viewGroup) {
        this.f47365i = f47360t;
        this.f47362dt = interfaceC8421y;
        if (i > 0) {
            this.f47365i = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() { // from class: com.byazt.wd.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    View viewFindViewById = viewGroup.findViewById(2097610746);
                    ViewOnTouchListenerC10413mj.this.f47363fo = new SoftReference(viewFindViewById);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    private RectF m50875vf(View view) {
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
        InterfaceC8421y interfaceC8421y2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47368w = m50875vf(this.f47363fo.get());
            this.f47367vf = motionEvent.getRawX();
            this.f47361a = motionEvent.getRawY();
            this.f47366mj = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.f47368w;
            if (rectF != null && !rectF.contains(this.f47367vf, this.f47361a)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float fAbs = Math.abs(rawX - this.f47367vf);
            float fAbs2 = Math.abs(rawY - this.f47361a);
            int iM54951a = C11201y.m54951a(C8046dt.getContext(), Math.abs(rawX - this.f47367vf));
            int i = f47360t;
            if (fAbs < i || fAbs2 < i) {
                if ((System.currentTimeMillis() - this.f47366mj < 200 || (fAbs < 3.0f && fAbs2 < 3.0f)) && (interfaceC8421y = this.f47362dt) != null) {
                    interfaceC8421y.mo38487vf();
                }
            } else if (rawX > this.f47367vf && iM54951a > this.f47365i && (interfaceC8421y2 = this.f47362dt) != null) {
                interfaceC8421y2.mo38487vf();
            }
        }
        return true;
    }
}
