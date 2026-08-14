package p007cj.mobile.p013jt.core.p014ui;

import android.content.Context;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.widget.FrameLayout;

/* JADX INFO: renamed from: cj.mobile.jt.core.ui.a */
/* JADX INFO: loaded from: classes.dex */
public final class C2550a extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C2551b f3929a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2550a(C2551b c2551b, Context context) {
        super(context);
        this.f3929a = c2551b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getKeyCode() == 4) {
            KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
            if (keyDispatcherState == null) {
                return super.dispatchKeyEvent(keyEvent);
            }
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                keyDispatcherState.startTracking(keyEvent, this);
                return true;
            }
            if (keyEvent.getAction() == 1 && keyDispatcherState.isTracking(keyEvent) && !keyEvent.isCanceled()) {
                this.f3929a.getClass();
                return true;
            }
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int x = (int) motionEvent.getX();
        int y = (int) motionEvent.getY();
        if (motionEvent.getAction() != 0 || (x > 0 && x < getWidth() && y > 0 && y < getHeight() && motionEvent.getAction() != 4)) {
            return super.onTouchEvent(motionEvent);
        }
        return true;
    }
}
