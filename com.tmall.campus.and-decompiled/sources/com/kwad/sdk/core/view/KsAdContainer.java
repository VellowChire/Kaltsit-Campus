package com.kwad.sdk.core.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.RelativeLayout;
import androidx.annotation.MainThread;
import com.kwad.sdk.utils.C15557al;

/* JADX INFO: loaded from: classes5.dex */
public class KsAdContainer extends RelativeLayout {
    protected C15557al.a baL;

    public KsAdContainer(Context context) {
        super(context);
        this.baL = new C15557al.a();
    }

    public KsAdContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.baL = new C15557al.a();
    }

    public KsAdContainer(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.baL = new C15557al.a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            C15557al.a aVar = new C15557al.a(getWidth(), getHeight());
            this.baL = aVar;
            aVar.m70970j(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            this.baL.m70971k(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @MainThread
    public C15557al.a getTouchCoords() {
        return this.baL;
    }
}
