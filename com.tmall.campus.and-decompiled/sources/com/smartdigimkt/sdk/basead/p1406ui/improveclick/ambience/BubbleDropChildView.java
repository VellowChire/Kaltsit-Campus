package com.smartdigimkt.sdk.basead.p1406ui.improveclick.ambience;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1336h2.C18012d;
import com.smartdigimkt.p1336h2.InterfaceC18015g;
import com.smartdigimkt.p1421v1.C19102b;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.redpacket.RedPacketView;

/* JADX INFO: loaded from: classes6.dex */
public class BubbleDropChildView extends RedPacketView {

    /* JADX INFO: renamed from: p */
    public InterfaceC18015g f69806p;

    /* JADX INFO: renamed from: q */
    public boolean f69807q;

    public BubbleDropChildView(Context context) {
        super(context);
    }

    public void initSetting(InterfaceC18015g interfaceC18015g) {
        this.f69558a = 0.25d;
        this.f69559b = 0.33000001311302185d;
        this.f69807q = false;
        this.f69806p = interfaceC18015g;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC18015g interfaceC18015g;
        InterfaceC17953e interfaceC17953e;
        int action = motionEvent.getAction();
        if (action == 0) {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            for (C19102b c19102b : this.f69561d) {
                float f = c19102b.f70375e;
                if (f <= x && x <= f + c19102b.f70372b) {
                    float f2 = c19102b.f70376f;
                    if (f2 <= y && y <= f2 + c19102b.f70373c) {
                        this.f69807q = true;
                        return true;
                    }
                }
            }
        } else if (action == 1) {
            if (this.f69807q && (interfaceC18015g = this.f69806p) != null && (interfaceC17953e = ((C18012d) interfaceC18015g).f66585a.f69799a) != null) {
                interfaceC17953e.mo76567a(17, 49);
            }
            this.f69807q = false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public BubbleDropChildView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BubbleDropChildView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
