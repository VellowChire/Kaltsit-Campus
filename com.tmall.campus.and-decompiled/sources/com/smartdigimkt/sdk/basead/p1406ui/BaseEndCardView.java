package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.InterfaceC18597d0;
import com.smartdigimkt.p1423v3.AbstractC19107d;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseEndCardView extends RelativeLayout {

    /* JADX INFO: renamed from: a */
    public final AbstractC18074c f69068a;

    /* JADX INFO: renamed from: b */
    public final C18016a f69069b;

    /* JADX INFO: renamed from: c */
    public final AbstractC18075d f69070c;

    /* JADX INFO: renamed from: d */
    public boolean f69071d;
    public InterfaceC18597d0 mListener;

    public BaseEndCardView(Context context, AbstractC18074c abstractC18074c, C18016a c18016a) {
        super(context);
        super.setWillNotDraw(false);
        this.f69068a = abstractC18074c;
        this.f69069b = c18016a;
        this.f69070c = c18016a.f66605r;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo77740a();

    @Override // android.view.View
    public void draw(Canvas canvas) {
        try {
            if (this.f69071d) {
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
                AbstractC19107d.m78051a(canvas, width, height, rectF);
                canvas.restoreToCount(iSaveLayer);
                return;
            }
        } catch (Exception unused) {
        }
        super.draw(canvas);
    }

    public Drawable getBgDrawable() {
        return null;
    }

    public void setNeedArc(boolean z) {
        this.f69071d = z;
        if (Looper.getMainLooper() == Looper.myLooper()) {
            invalidate();
        } else {
            postInvalidate();
        }
    }
}
