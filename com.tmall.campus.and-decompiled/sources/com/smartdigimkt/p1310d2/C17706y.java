package com.smartdigimkt.p1310d2;

import android.view.MotionEvent;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.GestureNewG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.y */
/* JADX INFO: loaded from: classes6.dex */
public final class C17706y implements InterfaceC17672h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ GestureNewG2CV2View f65559a;

    public C17706y(GestureNewG2CV2View gestureNewG2CV2View) {
        this.f65559a = gestureNewG2CV2View;
    }

    @Override // com.smartdigimkt.p1310d2.InterfaceC17672h0
    /* JADX INFO: renamed from: a */
    public final boolean mo76615a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f65559a.f69716n = motionEvent.getX();
            return true;
        }
        if (action == 1) {
            GestureNewG2CV2View gestureNewG2CV2View = this.f65559a;
            if (gestureNewG2CV2View.f69717o <= gestureNewG2CV2View.f69718p) {
                return false;
            }
            InterfaceC17953e interfaceC17953e = gestureNewG2CV2View.f69657e;
            if (interfaceC17953e != null) {
                interfaceC17953e.mo76567a(11, 46);
            }
            return true;
        }
        if (action != 2) {
            return false;
        }
        float x = motionEvent.getX();
        GestureNewG2CV2View gestureNewG2CV2View2 = this.f65559a;
        gestureNewG2CV2View2.f69717o += Math.abs(x - gestureNewG2CV2View2.f69716n);
        this.f65559a.f69716n = motionEvent.getX();
        return false;
    }
}
