package com.smartdigimkt.p1396r1;

import android.view.MotionEvent;
import android.view.View;
import com.smartdigimkt.p1359l1.InterfaceC18164a;
import com.smartdigimkt.sdk.basead.p1406ui.BaseBannerATView;

/* JADX INFO: renamed from: com.smartdigimkt.r1.c0 */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnTouchListenerC18589c0 implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseBannerATView f68545a;

    public ViewOnTouchListenerC18589c0(BaseBannerATView baseBannerATView) {
        this.f68545a = baseBannerATView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC18164a interfaceC18164a;
        if (motionEvent.getAction() != 0 || (interfaceC18164a = this.f68545a.f69064C) == null) {
            return true;
        }
        interfaceC18164a.onAdClosed();
        return true;
    }
}
