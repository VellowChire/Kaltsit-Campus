package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.smartdigimkt.p1396r1.InterfaceC18584b3;
import com.smartdigimkt.p1396r1.RunnableC18631h2;
import com.smartdigimkt.p1423v3.RunnableC19106c;

/* JADX INFO: loaded from: classes6.dex */
public class CloseImageView extends ImageView implements InterfaceC18584b3 {

    /* JADX INFO: renamed from: a */
    public float f69185a;

    /* JADX INFO: renamed from: b */
    public Rect f69186b;

    /* JADX INFO: renamed from: c */
    public float f69187c;

    public CloseImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f69185a = 1.0f;
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        View view;
        super.onLayout(z, i, i2, i3, i4);
        float f = this.f69185a;
        if (f <= 1.0f || (view = (View) getParent()) == null) {
            return;
        }
        view.post(new RunnableC19106c(this, f, view));
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        Rect rect;
        if (this.f69185a >= 1.0f || (!((action = motionEvent.getAction()) == 0 || action == 5) || (rect = this.f69186b) == null || rect.contains(getLeft() + ((int) motionEvent.getX()), getTop() + ((int) motionEvent.getY())))) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18584b3
    public void setClickAreaScaleFactor(float f) {
        View view;
        this.f69185a = f;
        if (f <= 0.0f) {
            this.f69185a = 1.0f;
        }
        float f2 = this.f69185a;
        if (f2 < 1.0f) {
            post(new RunnableC18631h2(this));
        } else {
            if (f2 <= 1.0f || (view = (View) getParent()) == null) {
                return;
            }
            view.post(new RunnableC19106c(this, f2, view));
        }
    }

    @Override // com.smartdigimkt.p1396r1.InterfaceC18584b3
    public void setClickViewAlpha(double d) {
        if (this.f69187c < 1.0f && d >= 0.0d && d <= 1.0d) {
            float f = (float) d;
            try {
                this.f69187c = f;
                setAlpha(f);
            } catch (Throwable unused) {
            }
        }
    }
}
