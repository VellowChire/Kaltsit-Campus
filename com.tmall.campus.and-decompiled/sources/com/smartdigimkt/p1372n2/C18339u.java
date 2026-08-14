package com.smartdigimkt.p1372n2;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.smartdigimkt.p1348j2.InterfaceC18106a;

/* JADX INFO: renamed from: com.smartdigimkt.n2.u */
/* JADX INFO: loaded from: classes6.dex */
public final class C18339u {

    /* JADX INFO: renamed from: b */
    public int f67977b;

    /* JADX INFO: renamed from: c */
    public int f67978c;

    /* JADX INFO: renamed from: e */
    public InterfaceC18106a f67980e;

    /* JADX INFO: renamed from: a */
    public int f67976a = -1;

    /* JADX INFO: renamed from: d */
    public boolean f67979d = false;

    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m77354a(MotionEvent motionEvent) {
        InterfaceC18106a interfaceC18106a;
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f67977b = (int) motionEvent.getY();
            this.f67978c = (int) motionEvent.getX();
            this.f67976a = motionEvent.getPointerId(0);
            this.f67979d = false;
        } else if (action == 1) {
            if (this.f67979d && (interfaceC18106a = this.f67980e) != null) {
                interfaceC18106a.mo77194a(13, 13);
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f67976a);
            this.f67978c = (int) motionEvent.getX(iFindPointerIndex2);
            this.f67977b = (int) motionEvent.getY(iFindPointerIndex2);
            this.f67979d = false;
            this.f67976a = -1;
        } else if (action == 2) {
            int i = this.f67976a;
            if (i != -1 && (iFindPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                int y = (int) motionEvent.getY(iFindPointerIndex);
                int x = (int) motionEvent.getX(iFindPointerIndex);
                int iAbs = Math.abs(y - this.f67977b);
                int iAbs2 = Math.abs(x - this.f67978c);
                if (iAbs > 10 || iAbs2 > 10) {
                    this.f67979d = true;
                }
            }
        } else if (action == 3) {
        }
        return this.f67979d;
    }

    /* JADX INFO: renamed from: a */
    public final void m77353a(View view, MotionEvent motionEvent) {
        InterfaceC18106a interfaceC18106a;
        int iFindPointerIndex;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f67977b = (int) motionEvent.getY();
            this.f67978c = (int) motionEvent.getX();
            this.f67976a = motionEvent.getPointerId(0);
            this.f67979d = false;
            return;
        }
        if (action == 1) {
            if (this.f67979d && (interfaceC18106a = this.f67980e) != null) {
                interfaceC18106a.mo77194a(13, 13);
            }
            int iFindPointerIndex2 = motionEvent.findPointerIndex(this.f67976a);
            this.f67978c = (int) motionEvent.getX(iFindPointerIndex2);
            this.f67977b = (int) motionEvent.getY(iFindPointerIndex2);
            this.f67979d = false;
            this.f67976a = -1;
            return;
        }
        if (action == 2 && (iFindPointerIndex = motionEvent.findPointerIndex(this.f67976a)) != -1) {
            int x = (int) motionEvent.getX(iFindPointerIndex);
            int y = (int) motionEvent.getY(iFindPointerIndex);
            int iAbs = Math.abs(x - this.f67978c);
            if (Math.abs(y - this.f67977b) > 10 || iAbs > 10) {
                this.f67979d = true;
                ViewParent parent = view.getParent();
                if (parent != null) {
                    parent.requestDisallowInterceptTouchEvent(true);
                }
            }
        }
    }
}
