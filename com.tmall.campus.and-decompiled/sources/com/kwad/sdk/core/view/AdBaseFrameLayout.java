package com.kwad.sdk.core.view;

import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.utils.C15557al;
import com.kwad.sdk.widget.InterfaceC15648g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public class AdBaseFrameLayout extends FrameLayout implements InterfaceC15218e, InterfaceC15648g {
    private static final C15557al.a baL = new C15557al.a();
    private List<View.OnTouchListener> baJ;
    private C15217d baK;

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSaveInstanceState(SparseArray<Parcelable> sparseArray) {
    }

    @Override // android.view.View
    public void saveHierarchyState(SparseArray<Parcelable> sparseArray) {
    }

    public AdBaseFrameLayout(Context context) {
        super(context);
        this.baJ = new ArrayList();
        this.baK = new C15217d();
    }

    public AdBaseFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.baJ = new ArrayList();
        this.baK = new C15217d();
    }

    public AdBaseFrameLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.baJ = new ArrayList();
        this.baK = new C15217d();
    }

    @Override // com.kwad.sdk.core.view.InterfaceC15218e
    @NonNull
    public C15217d getWindowFocusChangeHelper() {
        return this.baK;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        C14994c.m68247d("KsAdBaseFrameLayout", this + ": onWindowFocusChanged hasWindowFocus: " + z);
        this.baK.m69459j(this, z);
    }

    @UiThread
    /* JADX INFO: renamed from: a */
    public final void m69425a(View.OnTouchListener onTouchListener) {
        if (this.baJ.contains(onTouchListener)) {
            return;
        }
        this.baJ.add(onTouchListener);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.baJ.isEmpty()) {
            Iterator<View.OnTouchListener> it = this.baJ.iterator();
            while (it.hasNext()) {
                it.next().onTouch(this, motionEvent);
            }
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            C15557al.a aVar = baL;
            aVar.m70965H(getWidth(), getHeight());
            aVar.m70970j(motionEvent.getX(), motionEvent.getY());
        } else if (action == 1) {
            baL.m70971k(motionEvent.getX(), motionEvent.getY());
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15648g
    @MainThread
    public C15557al.a getTouchCoords() {
        return baL;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray<Parcelable> sparseArray) {
        try {
            super.dispatchRestoreInstanceState(sparseArray);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            C15535d.gatherException(th);
        }
    }
}
