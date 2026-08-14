package com.taobao.android.dinamic.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.taobao.android.dinamic.Dinamic;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamic.DinamicViewCreator;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class DHorizontalScrollLayout extends DFrameLayout {
    String SL_LAYOUT_TYPE_FRAME;
    String SL_LAYOUT_TYPE_LINEAR;
    String SL_SCROLLBAR_INVISIBLE;
    String SL_SCROLLBAR_VISIBLE;
    ViewGroup containerView;
    FrameLayout scrollView;

    public DHorizontalScrollLayout(Context context) {
        super(context);
        this.SL_LAYOUT_TYPE_LINEAR = MUSConstants.LINEAR;
        this.SL_LAYOUT_TYPE_FRAME = TypedValues.AttributesType.S_FRAME;
        this.SL_SCROLLBAR_INVISIBLE = DAttrConstant.VISIBILITY_INVISIBLE;
        this.SL_SCROLLBAR_VISIBLE = "visible";
    }

    public DHorizontalScrollLayout(Context context, AttributeSet attributeSet, DinamicParams dinamicParams) {
        super(context, attributeSet);
        this.SL_LAYOUT_TYPE_LINEAR = MUSConstants.LINEAR;
        this.SL_LAYOUT_TYPE_FRAME = TypedValues.AttributesType.S_FRAME;
        this.SL_SCROLLBAR_INVISIBLE = DAttrConstant.VISIBILITY_INVISIBLE;
        this.SL_SCROLLBAR_VISIBLE = "visible";
        generateChildView(attributeSet, dinamicParams);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            viewGroup.addView(view, i, layoutParams);
        }
    }

    private void generateChildView(AttributeSet attributeSet, DinamicParams dinamicParams) {
        Map<String, Object> map = Dinamic.getViewConstructor(DinamicConstant.D_HORIZONTAL_SCROLL_LAYOUT).handleAttributeSet(attributeSet).fixedProperty;
        String str = (String) map.get(DAttrConstant.SL_LAYOUT_TYPE);
        String str2 = (String) map.get(DAttrConstant.SL_SCOLLBAR);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView(getContext());
        this.scrollView = horizontalScrollView;
        horizontalScrollView.setOverScrollMode(2);
        this.scrollView.setVerticalScrollBarEnabled(false);
        if (!TextUtils.equals(str2, this.SL_SCROLLBAR_VISIBLE)) {
            this.scrollView.setHorizontalScrollBarEnabled(false);
        }
        if (TextUtils.equals(str, this.SL_LAYOUT_TYPE_FRAME)) {
            DFrameLayout dFrameLayout = (DFrameLayout) DinamicViewCreator.createView(DinamicConstant.D_FRAME_LAYOUT, getContext(), attributeSet, dinamicParams);
            this.containerView = dFrameLayout;
            this.scrollView.addView(dFrameLayout);
        } else {
            DLinearLayout dLinearLayout = (DLinearLayout) DinamicViewCreator.createView(DinamicConstant.D_LINEAR_LAYOUT, getContext(), attributeSet, dinamicParams);
            this.containerView = dLinearLayout;
            this.scrollView.addView(dLinearLayout);
        }
        super.addView(this.scrollView, -1, generateLayoutParams(attributeSet));
        map.remove(DAttrConstant.SL_LAYOUT_TYPE);
        map.remove(DAttrConstant.SL_SCOLLBAR);
    }
}
