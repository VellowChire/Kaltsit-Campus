package com.taobao.android.dinamic.view;

import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.DinamicViewUtils;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DAttrUtils;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DLinearLayout extends LinearLayout {
    public DLinearLayout(Context context) {
        super(context);
    }

    public DLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DLinearLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup
    public LinearLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        LinearLayout.LayoutParams layoutParams;
        Map<String, Object> map = Dinamic.getViewConstructor(DinamicConstant.D_LINEAR_LAYOUT).handleAttributeSet(attributeSet).fixedProperty;
        int[] viewSizeAndMargin = DAttrUtils.getViewSizeAndMargin(getContext(), map);
        if (map.containsKey(DAttrConstant.LL_WEIGHT)) {
            try {
                float f = Float.parseFloat((String) map.get(DAttrConstant.LL_WEIGHT));
                if (f <= 0.0f) {
                    f = 0.0f;
                }
                if (getOrientation() == 0) {
                    layoutParams = new LinearLayout.LayoutParams(0, viewSizeAndMargin[1], f);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(viewSizeAndMargin[0], 0, f);
                }
            } catch (NumberFormatException unused) {
                layoutParams = new LinearLayout.LayoutParams(viewSizeAndMargin[0], viewSizeAndMargin[1]);
            }
        } else {
            layoutParams = new LinearLayout.LayoutParams(viewSizeAndMargin[0], viewSizeAndMargin[1]);
        }
        layoutParams.setMargins(viewSizeAndMargin[2], viewSizeAndMargin[3], viewSizeAndMargin[4], viewSizeAndMargin[5]);
        layoutParams.gravity = DAttrUtils.getLayoutGravity(map);
        return layoutParams;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        DinamicViewUtils.clipCorner(this, canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        DinamicViewUtils.clipCorner(this, canvas);
        super.draw(canvas);
    }
}
