package p007cj.mobile.p013jt.core.p014ui.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import p007cj.mobile.p013jt.common.log.C2168a;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.widget.w */
/* JADX INFO: loaded from: classes.dex */
public final class C2625w extends FrameLayout {
    public C2625w(Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            C2168a.m1336a("------dispatch outer down x", motionEvent.getRawX() + "  dispatch outer down y " + motionEvent.getRawY());
        } else if (action == 1) {
            C2168a.m1336a("------dispatch outer up x", motionEvent.getRawX() + "  dispatch outer up y " + motionEvent.getRawY());
        } else if (action == 2) {
            C2168a.m1336a("------dispatch outer move x", motionEvent.getRawX() + "  dispatch outer move y " + motionEvent.getRawY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public C2625w(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public C2625w(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
