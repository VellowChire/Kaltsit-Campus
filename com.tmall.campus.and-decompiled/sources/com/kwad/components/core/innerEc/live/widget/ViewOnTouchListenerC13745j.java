package com.kwad.components.core.innerEc.live.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.j */
/* JADX INFO: loaded from: classes5.dex */
public final class ViewOnTouchListenerC13745j implements View.OnTouchListener {

    /* JADX INFO: renamed from: MT */
    private GestureDetector f59295MT;

    /* JADX INFO: renamed from: Zq */
    @NonNull
    private final LiveCommentsView f59300Zq;

    /* JADX INFO: renamed from: Zr */
    @NonNull
    private final C13744i f59301Zr;

    /* JADX INFO: renamed from: Zt */
    private float f59303Zt;

    /* JADX INFO: renamed from: Zu */
    private boolean f59304Zu;

    /* JADX INFO: renamed from: Zx */
    @Nullable
    private a f59307Zx;
    private final Activity mActivity;

    /* JADX INFO: renamed from: Zs */
    @NonNull
    private final Set<Object> f59302Zs = new HashSet();

    /* JADX INFO: renamed from: Zv */
    private boolean f59305Zv = true;

    /* JADX INFO: renamed from: Zw */
    private boolean f59306Zw = true;

    /* JADX INFO: renamed from: Zy */
    private Runnable f59308Zy = new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.j.1
        @Override // java.lang.Runnable
        public final void run() {
            ViewOnTouchListenerC13745j.this.f59306Zw = true;
        }
    };

    /* JADX INFO: renamed from: Zz */
    @NonNull
    private final int[] f59309Zz = new int[2];

    /* JADX INFO: renamed from: ZA */
    private int f59296ZA = 0;

    /* JADX INFO: renamed from: ZB */
    private float f59297ZB = 0.0f;

    /* JADX INFO: renamed from: ZC */
    private float f59298ZC = 0.0f;

    /* JADX INFO: renamed from: ZD */
    private final Runnable f59299ZD = new Runnable() { // from class: com.kwad.components.core.innerEc.live.widget.j.2
        @Override // java.lang.Runnable
        public final void run() {
            ViewOnTouchListenerC13745j.m63867b(ViewOnTouchListenerC13745j.this, false);
        }
    };

    /* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.j$a */
    public static final class a {
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ int m63861a(ViewOnTouchListenerC13745j viewOnTouchListenerC13745j, float f) {
        int i = (int) (viewOnTouchListenerC13745j.f59296ZA + f);
        viewOnTouchListenerC13745j.f59296ZA = i;
        return i;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ boolean m63867b(ViewOnTouchListenerC13745j viewOnTouchListenerC13745j, boolean z) {
        viewOnTouchListenerC13745j.f59304Zu = false;
        return false;
    }

    /* JADX INFO: renamed from: sX */
    public final void m63874sX() {
        if (this.f59307Zx != null) {
            Iterator<Object> it = this.f59302Zs.iterator();
            while (it.hasNext()) {
                it.next();
            }
            this.f59307Zx = null;
        }
    }

    /* JADX INFO: renamed from: sY */
    public final void m63875sY() {
        if (!this.f59306Zw || this.f59307Zx == null) {
            return;
        }
        Iterator<Object> it = this.f59302Zs.iterator();
        while (it.hasNext()) {
            it.next();
        }
        this.f59307Zx = null;
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public ViewOnTouchListenerC13745j(@NonNull C13744i c13744i, @NonNull LiveCommentsView liveCommentsView, @NonNull Activity activity) {
        this.f59301Zr = c13744i;
        this.mActivity = activity;
        this.f59300Zq = liveCommentsView;
        liveCommentsView.setOnTouchListener(this);
        this.f59295MT = new GestureDetector(activity, new GestureDetector.SimpleOnGestureListener() { // from class: com.kwad.components.core.innerEc.live.widget.j.3
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
                ViewOnTouchListenerC13745j.m63861a(ViewOnTouchListenerC13745j.this, f2);
                return super.onScroll(motionEvent, motionEvent2, f, f2);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent motionEvent) {
                if (motionEvent == null) {
                    return true;
                }
                Iterator it = ViewOnTouchListenerC13745j.this.f59302Zs.iterator();
                while (it.hasNext()) {
                    it.next();
                }
                ViewOnTouchListenerC13745j.this.f59306Zw = false;
                C15599by.m71278b(ViewOnTouchListenerC13745j.this.f59308Zy);
                C15599by.m71276a(ViewOnTouchListenerC13745j.this.f59308Zy, ViewOnTouchListenerC13745j.this, 1000L);
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final void onLongPress(MotionEvent motionEvent) {
                super.onLongPress(motionEvent);
                if (!ViewOnTouchListenerC13745j.this.f59295MT.isLongpressEnabled() || motionEvent.getY() <= ViewOnTouchListenerC13745j.this.f59300Zq.getCustomFadingEdgeTop()) {
                    return;
                }
                ViewOnTouchListenerC13745j.this.m63874sX();
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
                if (ViewOnTouchListenerC13745j.this.f59305Zv && !ViewOnTouchListenerC13745j.this.mActivity.isFinishing() && motionEvent.getY() > ViewOnTouchListenerC13745j.this.f59300Zq.getCustomFadingEdgeTop()) {
                    ViewOnTouchListenerC13745j.this.m63875sY();
                }
                return true;
            }
        });
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f59303Zt = motionEvent.getRawY();
            m63865aN(true);
            m63864aM(true);
            Iterator<Object> it = this.f59302Zs.iterator();
            while (it.hasNext()) {
                it.next();
            }
            this.f59297ZB = motionEvent.getY();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            m63865aN(false);
            ViewConfiguration.getLongPressTimeout();
            m63864aM(false);
            Iterator<Object> it2 = this.f59302Zs.iterator();
            while (it2.hasNext()) {
                it2.next();
            }
            if (motionEvent.getAction() == 1) {
                m63873ta();
            }
            m63872h(motionEvent);
        } else if (motionEvent.getAction() == 2) {
            if (Math.abs(motionEvent.getRawY() - this.f59303Zt) > 10.0f) {
                m63864aM(false);
            }
            this.f59298ZC = motionEvent.getY() - this.f59297ZB;
        }
        return this.f59295MT.onTouchEvent(motionEvent);
    }

    /* JADX INFO: renamed from: sZ */
    public final boolean m63876sZ() {
        return this.f59304Zu;
    }

    /* JADX INFO: renamed from: aM */
    private void m63864aM(boolean z) {
        this.f59295MT.setIsLongpressEnabled(z);
    }

    /* JADX INFO: renamed from: aN */
    private void m63865aN(boolean z) {
        if (z) {
            C15599by.m71278b(this.f59299ZD);
            this.f59304Zu = true;
        } else {
            C15599by.runOnUiThreadDelay(this.f59299ZD, 1000L);
        }
    }

    /* JADX INFO: renamed from: ta */
    private void m63873ta() {
        float scaledTouchSlop = ViewConfiguration.get(this.mActivity) != null ? r0.getScaledTouchSlop() : 0.0f;
        if (this.f59296ZA == 0 || Math.abs(r1) <= scaledTouchSlop) {
            return;
        }
        if (this.f59296ZA > 0) {
            int[] iArr = this.f59309Zz;
            iArr[0] = iArr[0] + 1;
        } else {
            int[] iArr2 = this.f59309Zz;
            iArr2[1] = iArr2[1] + 1;
        }
        this.f59296ZA = 0;
    }

    /* JADX INFO: renamed from: h */
    private void m63872h(@NonNull MotionEvent motionEvent) {
        if (!this.f59301Zr.f59291Zm || motionEvent.getAction() == 1) {
            float f = this.f59298ZC;
            if (f == 0.0f) {
                return;
            }
            if (f < 0.0f) {
                Iterator<Object> it = this.f59302Zs.iterator();
                while (it.hasNext()) {
                    it.next();
                }
            } else {
                Iterator<Object> it2 = this.f59302Zs.iterator();
                while (it2.hasNext()) {
                    it2.next();
                }
            }
        }
    }
}
