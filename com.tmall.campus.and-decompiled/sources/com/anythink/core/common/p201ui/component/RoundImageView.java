package com.anythink.core.common.p201ui.component;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import com.anythink.core.common.p202v.C5180ak;
import com.anythink.core.common.p202v.C5202p;
import com.anythink.core.common.res.image.RecycleImageView;

/* JADX INFO: loaded from: classes2.dex */
public class RoundImageView extends RecycleImageView {

    /* JADX INFO: renamed from: a */
    int f17452a;

    /* JADX INFO: renamed from: b */
    boolean f17453b;

    public RoundImageView(Context context) {
        super(context);
        this.f17452a = C5202p.m14640a(getContext(), 5.0f);
    }

    public RoundImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f17452a = C5202p.m14640a(getContext(), 5.0f);
    }

    public RoundImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.f17452a = C5202p.m14640a(getContext(), 5.0f);
    }

    public void setNeedRadiu(boolean z) {
        this.f17453b = z;
    }

    public void setRadiusInDip(int i) {
        this.f17452a = C5202p.m14640a(getContext(), i);
    }

    @Override // com.anythink.core.common.res.image.RecycleImageView, android.view.View
    public void dispatchDraw(Canvas canvas) {
        try {
            if (this.f17453b) {
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                super.dispatchDraw(canvas);
                canvas.translate(getPaddingLeft(), getPaddingTop());
                C5180ak.m14357a(canvas, getWidth() - (getPaddingLeft() * 2), getHeight() - (getPaddingTop() * 2), this.f17452a);
                canvas.restoreToCount(iSaveLayer);
                return;
            }
        } catch (Exception unused) {
        }
        super.dispatchDraw(canvas);
    }

    @Override // com.anythink.core.common.res.image.RecycleImageView, android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        try {
            if (this.f17453b) {
                int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
                super.onDraw(canvas);
                canvas.translate(getPaddingLeft(), getPaddingTop());
                C5180ak.m14357a(canvas, getWidth() - (getPaddingLeft() * 2), getHeight() - (getPaddingTop() * 2), this.f17452a);
                canvas.restoreToCount(iSaveLayer);
                return;
            }
        } catch (Exception unused) {
        }
        super.onDraw(canvas);
    }
}
