package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1310d2.InterfaceC17669g0;
import com.smartdigimkt.p1310d2.InterfaceC17672h0;
import com.smartdigimkt.p1341i1.C18046k;
import com.smartdigimkt.p1372n2.C18333o;
import com.smartdigimkt.p1396r1.InterfaceC18601d4;

/* JADX INFO: loaded from: classes6.dex */
public class OwnNativeATView extends FrameLayout implements InterfaceC17669g0 {

    /* JADX INFO: renamed from: a */
    public C18333o f69323a;

    /* JADX INFO: renamed from: b */
    public InterfaceC18601d4 f69324b;

    /* JADX INFO: renamed from: c */
    public InterfaceC17672h0 f69325c;

    public OwnNativeATView(@NonNull Context context) {
        super(context);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        C18333o c18333o;
        int action = motionEvent.getAction();
        if (action == 0) {
            C18333o c18333o2 = this.f69323a;
            if (c18333o2 != null) {
                c18333o2.m77349a((int) motionEvent.getRawX(), (int) motionEvent.getRawY(), (int) motionEvent.getX(), (int) motionEvent.getY());
            }
        } else if ((action == 1 || action == 3) && (c18333o = this.f69323a) != null) {
            int rawX = (int) motionEvent.getRawX();
            int rawY = (int) motionEvent.getRawY();
            int x = (int) motionEvent.getX();
            int y = (int) motionEvent.getY();
            c18333o.f67943c = rawX;
            c18333o.f67944d = rawY;
            c18333o.f67947g = x;
            c18333o.f67948h = y;
            c18333o.f67950j = System.currentTimeMillis();
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public C17628a getAdClickRecord(int i) {
        C18333o c18333o = this.f69323a;
        if (c18333o != null) {
            return c18333o.m77347a(0, i);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        synchronized (this) {
            try {
                try {
                    InterfaceC17672h0 interfaceC17672h0 = this.f69325c;
                    if (interfaceC17672h0 != null) {
                        if (interfaceC17672h0.mo76615a(motionEvent)) {
                            return true;
                        }
                    }
                } catch (Throwable unused) {
                }
                return super.onTouchEvent(motionEvent);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            InterfaceC18601d4 interfaceC18601d4 = this.f69324b;
            if (interfaceC18601d4 != null) {
                ((C18046k) interfaceC18601d4).f66675a.m77043a(110);
                return;
            }
            return;
        }
        InterfaceC18601d4 interfaceC18601d42 = this.f69324b;
        if (interfaceC18601d42 != null) {
            ((C18046k) interfaceC18601d42).f66675a.m77043a(111);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (Build.VERSION.SDK_INT < 28) {
            if (z) {
                InterfaceC18601d4 interfaceC18601d4 = this.f69324b;
                if (interfaceC18601d4 != null) {
                    ((C18046k) interfaceC18601d4).f66675a.m77043a(110);
                    return;
                }
                return;
            }
            InterfaceC18601d4 interfaceC18601d42 = this.f69324b;
            if (interfaceC18601d42 != null) {
                ((C18046k) interfaceC18601d42).f66675a.m77043a(111);
            }
        }
    }

    public void releaseAllCallback() {
        this.f69325c = null;
        this.f69323a = null;
        this.f69324b = null;
    }

    @Override // com.smartdigimkt.p1310d2.InterfaceC17669g0
    public void setCallback(InterfaceC17672h0 interfaceC17672h0) {
        synchronized (this) {
            this.f69325c = interfaceC17672h0;
        }
    }

    public void setClickRecordHelper(C18333o c18333o) {
        this.f69323a = c18333o;
    }

    public void setLifeCallback(InterfaceC18601d4 interfaceC18601d4) {
        this.f69324b = interfaceC18601d4;
    }

    public OwnNativeATView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OwnNativeATView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
