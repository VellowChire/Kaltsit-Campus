package com.kwad.components.core.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.widget.C15651j;

/* JADX INFO: loaded from: classes5.dex */
@SuppressLint({"AppCompatCustomView"})
public class KSCornerButton extends Button {
    private C15651j mViewRCHelper;

    public KSCornerButton(Context context) {
        super(context);
        m65434a(context, null);
    }

    public KSCornerButton(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        m65434a(context, attributeSet);
    }

    public KSCornerButton(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        m65434a(context, attributeSet);
    }

    @RequiresApi(api = 21)
    public KSCornerButton(Context context, @Nullable AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        m65434a(context, attributeSet);
    }

    /* JADX INFO: renamed from: a */
    private void m65434a(Context context, @Nullable AttributeSet attributeSet) {
        C15651j.a aVar = new C15651j.a();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C14385R.styleable.ksad_KSCornerImageView);
        aVar.m71528cH(typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KSCornerImageView_ksad_leftTopCorner, true));
        aVar.m71529cI(typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KSCornerImageView_ksad_topRightCorner, true));
        aVar.m71530cJ(typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KSCornerImageView_ksad_rightBottomCorner, true));
        aVar.m71531cK(typedArrayObtainStyledAttributes.getBoolean(C14385R.styleable.ksad_KSCornerImageView_ksad_bottomLeftCorner, true));
        typedArrayObtainStyledAttributes.recycle();
        C15651j c15651j = new C15651j(aVar);
        this.mViewRCHelper = c15651j;
        c15651j.initAttrs(context, attributeSet);
    }

    public void setRadius(float f) {
        this.mViewRCHelper.setRadius(f);
        postInvalidate();
    }

    @NonNull
    public C15651j.a getCornerConf() {
        return this.mViewRCHelper.getCornerConf();
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.mViewRCHelper.onSizeChanged(i, i2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        this.mViewRCHelper.beforeDraw(canvas);
        super.draw(canvas);
        this.mViewRCHelper.afterDraw(canvas);
    }

    @Override // android.view.View
    public void dispatchDraw(Canvas canvas) {
        this.mViewRCHelper.beforeDispatchDraw(canvas);
        super.dispatchDraw(canvas);
        this.mViewRCHelper.afterDispatchDraw(canvas);
    }
}
