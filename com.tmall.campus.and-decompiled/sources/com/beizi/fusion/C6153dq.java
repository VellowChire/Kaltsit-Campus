package com.beizi.fusion;

import android.view.MotionEvent;
import android.view.View;
import com.beizi.fusion.InterfaceC6197fd;
import com.beizi.fusion.InterfaceC6366lf;

/* JADX INFO: renamed from: com.beizi.fusion.dq */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
class C6153dq implements InterfaceC6366lf {

    /* JADX INFO: renamed from: a */
    private final InterfaceC6366lf.b f23708a = new InterfaceC6366lf.b();

    @Override // com.beizi.fusion.InterfaceC6366lf
    /* JADX INFO: renamed from: a */
    public void mo20786a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f23708a.m22753o();
            this.f23708a.m22738b(motionEvent.getX(), motionEvent.getY());
            this.f23708a.m22735a(motionEvent.getRawX(), motionEvent.getRawY());
        } else {
            if (action != 1) {
                return;
            }
            this.f23708a.m22754p();
            this.f23708a.m22742d(motionEvent.getX(), motionEvent.getY());
            this.f23708a.m22740c(motionEvent.getRawX(), motionEvent.getRawY());
        }
    }

    @Override // com.beizi.fusion.InterfaceC6366lf
    /* JADX INFO: renamed from: a */
    public void mo20788a(View view, int i) {
        if (i == InterfaceC6197fd.a.LANDING_PAGE_INTERACTIVE_TRIGGER.getEventCode() || i == InterfaceC6197fd.a.INVOKE_INTERACTIVE_TRIGGER.getEventCode()) {
            this.f23708a.m22753o();
            int[] iArrM21782a = AbstractC6247h7.m21782a(view);
            this.f23708a.m22738b(iArrM21782a[0], iArrM21782a[1]);
            this.f23708a.m22735a(iArrM21782a[0], iArrM21782a[1]);
            this.f23708a.m22742d(iArrM21782a[0], iArrM21782a[1]);
            this.f23708a.m22740c(iArrM21782a[0], iArrM21782a[1]);
            this.f23708a.m22754p();
        }
    }

    @Override // com.beizi.fusion.InterfaceC6366lf
    /* JADX INFO: renamed from: a */
    public void mo20787a(View view) {
        this.f23708a.m22736a(view);
    }

    @Override // com.beizi.fusion.InterfaceC6366lf
    /* JADX INFO: renamed from: a */
    public void mo20789a(View view, View view2, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f23708a.m22753o();
            float[] fArrM20784a = m20784a(view, view2, new float[]{motionEvent.getX(), motionEvent.getY(), motionEvent.getRawX(), motionEvent.getRawY()});
            if (fArrM20784a == null || fArrM20784a.length != 4) {
                return;
            }
            this.f23708a.m22738b(fArrM20784a[0], fArrM20784a[1]);
            this.f23708a.m22735a(fArrM20784a[2], fArrM20784a[3]);
            return;
        }
        if (action != 1) {
            return;
        }
        this.f23708a.m22754p();
        float[] fArrM20784a2 = m20784a(view, view2, new float[]{motionEvent.getX(), motionEvent.getY(), motionEvent.getRawX(), motionEvent.getRawY()});
        if (fArrM20784a2 == null || fArrM20784a2.length != 4) {
            return;
        }
        this.f23708a.m22738b(fArrM20784a2[0], fArrM20784a2[1]);
        this.f23708a.m22735a(fArrM20784a2[2], fArrM20784a2[3]);
    }

    /* JADX INFO: renamed from: a */
    private float[] m20784a(View view, View view2, float[] fArr) {
        if (view == null || view2 == null || fArr == null || fArr.length != 4) {
            return fArr;
        }
        view.getLocationOnScreen(new int[2]);
        int width = view.getWidth();
        int height = view.getHeight();
        float f = (int) ((((double) fArr[0]) * 100.0d) / ((double) width));
        float f2 = (int) ((((double) fArr[1]) * 100.0d) / ((double) height));
        int width2 = view2.getWidth();
        int height2 = view2.getHeight();
        view2.getLocationOnScreen(new int[2]);
        float f3 = (width2 * f) / 100.0f;
        float f4 = (height2 * f2) / 100.0f;
        return new float[]{f3, f4, r6[0] + f3, r6[1] + f4};
    }

    @Override // com.beizi.fusion.InterfaceC6366lf
    /* JADX INFO: renamed from: a */
    public InterfaceC6366lf.b mo20785a() {
        return this.f23708a;
    }
}
