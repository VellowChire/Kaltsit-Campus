package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.anythink.core.common.p202v.C5180ak;

/* JADX INFO: loaded from: classes2.dex */
public class CloseFrameLayout extends FrameLayout implements InterfaceC4774a {

    /* JADX INFO: renamed from: a */
    private static final String f14203a = "CloseFrameLayout";

    /* JADX INFO: renamed from: b */
    private float f14204b;

    /* JADX INFO: renamed from: c */
    private Rect f14205c;

    /* JADX INFO: renamed from: d */
    private float f14206d;

    public CloseFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14204b = 1.0f;
    }

    @Override // com.anythink.core.common.inner.p136ui.InterfaceC4774a
    public void setClickAreaScaleFactor(float f) {
        this.f14204b = f;
        if (f <= 0.0f) {
            this.f14204b = 1.0f;
        }
        float f2 = this.f14204b;
        if (f2 < 1.0f) {
            post(new Runnable() { // from class: com.anythink.core.common.inner.ui.CloseFrameLayout.1
                @Override // java.lang.Runnable
                public final void run() {
                    CloseFrameLayout.this.f14205c = new Rect();
                    CloseFrameLayout closeFrameLayout = CloseFrameLayout.this;
                    closeFrameLayout.getHitRect(closeFrameLayout.f14205c);
                    int iWidth = ((int) (CloseFrameLayout.this.f14205c.width() * (CloseFrameLayout.this.f14204b - 1.0f))) / 2;
                    int iHeight = ((int) (CloseFrameLayout.this.f14205c.height() * (CloseFrameLayout.this.f14204b - 1.0f))) / 2;
                    CloseFrameLayout.this.f14205c.top -= iHeight;
                    CloseFrameLayout.this.f14205c.bottom += iHeight;
                    CloseFrameLayout.this.f14205c.left -= iWidth;
                    CloseFrameLayout.this.f14205c.right += iWidth;
                }
            });
        } else if (f2 > 1.0f) {
            C5180ak.m14360a(this, f2);
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float f = this.f14204b;
        if (f > 1.0f) {
            C5180ak.m14360a(this, f);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        Rect rect;
        if (this.f14204b >= 1.0f || (!((action = motionEvent.getAction()) == 0 || action == 5) || (rect = this.f14205c) == null || rect.contains(getLeft() + ((int) motionEvent.getX()), getTop() + ((int) motionEvent.getY())))) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.anythink.core.common.inner.p136ui.InterfaceC4774a
    public void setClickViewAlpha(double d) {
        if (this.f14206d < 1.0f && d >= 0.0d && d <= 1.0d) {
            float f = (float) d;
            try {
                this.f14206d = f;
                setAlpha(f);
            } catch (Throwable unused) {
            }
        }
    }
}
