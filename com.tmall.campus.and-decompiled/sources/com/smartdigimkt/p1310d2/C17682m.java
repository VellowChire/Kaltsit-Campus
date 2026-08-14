package com.smartdigimkt.p1310d2;

import android.view.MotionEvent;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.sdk.basead.p1406ui.guidetoclickv2.FullOrientationG2CV2View;

/* JADX INFO: renamed from: com.smartdigimkt.d2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C17682m implements InterfaceC17672h0 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullOrientationG2CV2View f65526a;

    public C17682m(FullOrientationG2CV2View fullOrientationG2CV2View) {
        this.f65526a = fullOrientationG2CV2View;
    }

    @Override // com.smartdigimkt.p1310d2.InterfaceC17672h0
    /* JADX INFO: renamed from: a */
    public final boolean mo76615a(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f65526a.f69684l = motionEvent.getX();
            this.f65526a.f69685m = motionEvent.getY();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX() - this.f65526a.f69684l;
                float y = motionEvent.getY();
                FullOrientationG2CV2View fullOrientationG2CV2View = this.f65526a;
                float f = y - fullOrientationG2CV2View.f69685m;
                fullOrientationG2CV2View.f69686n += Math.abs(x);
                this.f65526a.f69687o += Math.abs(f);
                this.f65526a.f69684l = motionEvent.getX();
                this.f65526a.f69685m = motionEvent.getY();
                return false;
            }
            if (action != 3) {
                return false;
            }
        }
        FullOrientationG2CV2View fullOrientationG2CV2View2 = this.f65526a;
        if (fullOrientationG2CV2View2.f69686n + fullOrientationG2CV2View2.f69687o <= fullOrientationG2CV2View2.f69688p) {
            return false;
        }
        InterfaceC17953e interfaceC17953e = fullOrientationG2CV2View2.f69657e;
        if (interfaceC17953e != null) {
            interfaceC17953e.mo76567a(11, 21);
        }
        return true;
    }
}
