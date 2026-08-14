package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.anythink.core.common.p202v.C5180ak;

/* JADX INFO: loaded from: classes2.dex */
public class CloseImageView extends ImageView implements InterfaceC4774a {

    /* JADX INFO: renamed from: a */
    private final String f14208a;

    /* JADX INFO: renamed from: b */
    private float f14209b;

    /* JADX INFO: renamed from: c */
    private Rect f14210c;

    /* JADX INFO: renamed from: d */
    private float f14211d;

    public CloseImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f14208a = getClass().getSimpleName();
        this.f14209b = 1.0f;
    }

    @Override // com.anythink.core.common.inner.p136ui.InterfaceC4774a
    public void setClickAreaScaleFactor(float f) {
        this.f14209b = f;
        if (f <= 0.0f) {
            this.f14209b = 1.0f;
        }
        float f2 = this.f14209b;
        if (f2 < 1.0f) {
            post(new Runnable() { // from class: com.anythink.core.common.inner.ui.CloseImageView.1
                @Override // java.lang.Runnable
                public final void run() {
                    CloseImageView.this.f14210c = new Rect();
                    CloseImageView closeImageView = CloseImageView.this;
                    closeImageView.getHitRect(closeImageView.f14210c);
                    int iWidth = ((int) (CloseImageView.this.f14210c.width() * (CloseImageView.this.f14209b - 1.0f))) / 2;
                    int iHeight = ((int) (CloseImageView.this.f14210c.height() * (CloseImageView.this.f14209b - 1.0f))) / 2;
                    CloseImageView.this.f14210c.top -= iHeight;
                    CloseImageView.this.f14210c.bottom += iHeight;
                    CloseImageView.this.f14210c.left -= iWidth;
                    CloseImageView.this.f14210c.right += iWidth;
                }
            });
        } else if (f2 > 1.0f) {
            C5180ak.m14360a(this, f2);
        }
    }

    @Override // android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        float f = this.f14209b;
        if (f > 1.0f) {
            C5180ak.m14360a(this, f);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int action;
        Rect rect;
        if (this.f14209b >= 1.0f || (!((action = motionEvent.getAction()) == 0 || action == 5) || (rect = this.f14210c) == null || rect.contains(getLeft() + ((int) motionEvent.getX()), getTop() + ((int) motionEvent.getY())))) {
            return super.onTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // com.anythink.core.common.inner.p136ui.InterfaceC4774a
    public void setClickViewAlpha(double d) {
        if (this.f14211d < 1.0f && d >= 0.0d && d <= 1.0d) {
            float f = (float) d;
            try {
                this.f14211d = f;
                setAlpha(f);
            } catch (Throwable unused) {
            }
        }
    }
}
