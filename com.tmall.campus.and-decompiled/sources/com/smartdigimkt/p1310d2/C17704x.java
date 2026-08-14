package com.smartdigimkt.p1310d2;

import android.view.MotionEvent;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GestureG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.x */
/* JADX INFO: loaded from: classes6.dex */
public final class C17704x implements InterfaceC17672h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GestureG2CV2View f65557a;

    public C17704x(GestureG2CV2View gestureG2CV2View) {
        this.f65557a = gestureG2CV2View;
    }

    @Override // com.smartdigimkt.p1310d2.InterfaceC17672h0
    /* JADX INFO: renamed from: a */
    public final boolean mo76615a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f65557a.f69706o = motionEvent.getX();
            return true;
        }
        if (action == 1) {
            GestureG2CV2View gestureG2CV2View = this.f65557a;
            if (gestureG2CV2View.f69707p <= gestureG2CV2View.f69708q) {
                return false;
            }
            InterfaceC17953e interfaceC17953e = gestureG2CV2View.f69657e;
            if (interfaceC17953e != null) {
                interfaceC17953e.mo76567a(11, 15);
            }
            return true;
        }
        if (action != 2) {
            return false;
        }
        float x = motionEvent.getX();
        GestureG2CV2View gestureG2CV2View2 = this.f65557a;
        gestureG2CV2View2.f69707p += Math.abs(x - gestureG2CV2View2.f69706o);
        this.f65557a.f69706o = motionEvent.getX();
        return false;
    }
}
