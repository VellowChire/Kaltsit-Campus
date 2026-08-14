package com.kwad.sdk.widget;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.kwad.sdk.widget.h */
/* JADX INFO: loaded from: classes5.dex */
public final class GestureDetectorOnGestureListenerC15649h implements GestureDetector.OnGestureListener, View.OnTouchListener {

    /* JADX INFO: renamed from: MT */
    private GestureDetector f59727MT;

    /* JADX INFO: renamed from: iH */
    private InterfaceC15645d f59728iH;
    private View mView;

    /* JADX INFO: renamed from: qp */
    private MotionEvent f59729qp;

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onDown(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final void onShowPress(MotionEvent motionEvent) {
    }

    public GestureDetectorOnGestureListenerC15649h(Context context, @NonNull View view, InterfaceC15645d interfaceC15645d) {
        this.mView = view;
        view.setOnTouchListener(this);
        this.f59727MT = new GestureDetector(context, this);
        this.f59728iH = interfaceC15645d;
    }

    public GestureDetectorOnGestureListenerC15649h(View view, InterfaceC15645d interfaceC15645d) {
        if (view == null) {
            return;
        }
        this.mView = view;
        view.setOnTouchListener(this);
        this.f59727MT = new GestureDetector(view.getContext(), this);
        this.f59728iH = interfaceC15645d;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f59729qp != null && motionEvent.getAction() == 1 && m71516b(this.f59729qp, motionEvent)) {
            return m71515a(view, motionEvent);
        }
        boolean zOnTouchEvent = this.f59727MT.onTouchEvent(motionEvent);
        motionEvent.getAction();
        if (zOnTouchEvent) {
            return true;
        }
        return m71515a(view, motionEvent);
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        InterfaceC15645d interfaceC15645d = this.f59728iH;
        if (interfaceC15645d == null) {
            return false;
        }
        interfaceC15645d.mo59076a(this.mView);
        return true;
    }

    /* JADX INFO: renamed from: a */
    private boolean m71515a(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        boolean z = false;
        if (action == 0) {
            this.f59729qp = MotionEvent.obtain(motionEvent);
        } else if (action == 1) {
            MotionEvent motionEvent2 = this.f59729qp;
            if (motionEvent2 != null && m71516b(motionEvent2, motionEvent)) {
                InterfaceC15645d interfaceC15645d = this.f59728iH;
                if (interfaceC15645d != null) {
                    interfaceC15645d.mo59077a(view, this.f59729qp.getX(), this.f59729qp.getY(), motionEvent.getX(), motionEvent.getY());
                }
                z = true;
            }
            this.f59729qp = null;
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m71516b(MotionEvent motionEvent, MotionEvent motionEvent2) {
        return ((Math.abs(motionEvent.getX() - motionEvent2.getX()) > 20.0f ? 1 : (Math.abs(motionEvent.getX() - motionEvent2.getX()) == 20.0f ? 0 : -1)) > 0) || ((Math.abs(motionEvent.getY() - motionEvent2.getY()) > 20.0f ? 1 : (Math.abs(motionEvent.getY() - motionEvent2.getY()) == 20.0f ? 0 : -1)) > 0);
    }
}
