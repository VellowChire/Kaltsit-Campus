package com.taobao.android.dinamicx.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.widget.DXButterFastTextWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativeButterFastText extends DXNativeFastText {
    private DXButterFastTextWidgetNode widgetNode;

    public DXNativeButterFastText(Context context) {
        this(context, null);
    }

    public DXNativeButterFastText(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DXNativeButterFastText(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeFastText, android.view.View
    public void onMeasure(int i, int i2) {
        DXButterFastTextWidgetNode dXButterFastTextWidgetNode = this.widgetNode;
        if (dXButterFastTextWidgetNode == null) {
            super.onMeasure(i, i2);
        } else {
            dXButterFastTextWidgetNode.onMeasure(i, i2);
            setMeasuredDimension(this.widgetNode.getMeasuredWidthAndState(), this.widgetNode.getMeasuredHeightAndState());
        }
    }

    @Override // com.taobao.android.dinamicx.view.DXNativeFastText, android.view.View
    public void onDraw(Canvas canvas) {
        this.staticLayout = this.widgetNode.getStaticLayout();
        setTranslateY(this.widgetNode.getFastTranslateY());
        setTranslateX(this.widgetNode.getFastTranslateX());
        super.onDraw(canvas);
    }

    public void setWidgetNode(DXButterFastTextWidgetNode dXButterFastTextWidgetNode) {
        this.widgetNode = dXButterFastTextWidgetNode;
    }
}
