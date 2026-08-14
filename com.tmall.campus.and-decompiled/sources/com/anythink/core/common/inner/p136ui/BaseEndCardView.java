package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.widget.RelativeLayout;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.AbstractC4683y;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5180ak;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseEndCardView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    protected String f14096a;

    /* JADX INFO: renamed from: b */
    protected AbstractC4681w f14097b;

    /* JADX INFO: renamed from: c */
    protected C4682x f14098c;

    /* JADX INFO: renamed from: d */
    protected AbstractC4683y f14099d;

    /* JADX INFO: renamed from: e */
    private boolean f14100e;
    public InterfaceC4734a mListener;

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseEndCardView$a */
    public interface InterfaceC4734a {
        /* JADX INFO: renamed from: a */
        void mo11055a();

        /* JADX INFO: renamed from: b */
        void mo11056b();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.inner.ui.BaseEndCardView$b */
    public interface InterfaceC4735b extends InterfaceC4734a {
        /* JADX INFO: renamed from: c */
        void m11057c();
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo11053a();

    /* JADX INFO: renamed from: b */
    public Drawable mo11054b() {
        return null;
    }

    public BaseEndCardView(Context context, AbstractC4681w abstractC4681w, C4682x c4682x) {
        super(context);
        this.f14096a = getClass().getSimpleName();
        super.setWillNotDraw(false);
        this.f14097b = abstractC4681w;
        this.f14098c = c4682x;
        this.f14099d = c4682x.f13661t;
    }

    public void setNeedArc(boolean z) {
        this.f14100e = z;
        postInvalidate();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            if (this.f14100e) {
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                super.draw(canvas);
                int width = getWidth();
                int height = getHeight();
                int width2 = getWidth();
                int i = width2 / 2;
                float height2 = getHeight();
                int i2 = (int) (1.0f * height2);
                RectF rectF = new RectF();
                rectF.left = i - i2;
                rectF.top = r4 - (i2 * 2);
                rectF.right = i + i2;
                rectF.bottom = height2;
                C5180ak.m14358a(canvas, width, height, rectF);
                canvas.restoreToCount(iSaveLayer);
                return;
            }
        } catch (Exception unused) {
        }
        super.draw(canvas);
    }

    /* JADX INFO: renamed from: a */
    private static RectF m11052a(int i, int i2) {
        int i3 = i / 2;
        float f = i2;
        int i4 = (int) (1.0f * f);
        RectF rectF = new RectF();
        rectF.left = i3 - i4;
        rectF.top = i2 - (i4 * 2);
        rectF.right = i3 + i4;
        rectF.bottom = f;
        return rectF;
    }
}
