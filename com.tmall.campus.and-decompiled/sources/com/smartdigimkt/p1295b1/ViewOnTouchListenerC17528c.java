package com.smartdigimkt.p1295b1;

import android.view.MotionEvent;
import android.view.View;
import com.smartdigimkt.sdk.basead.express.web.BaseWebView;

/* JADX INFO: renamed from: com.smartdigimkt.b1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnTouchListenerC17528c implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ BaseWebView f65090a;

    public ViewOnTouchListenerC17528c(BaseWebView baseWebView) {
        this.f65090a = baseWebView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f65090a.lastTouchTime = System.currentTimeMillis();
        }
        View.OnTouchListener onTouchListener = this.f65090a.f68977d;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }
}
