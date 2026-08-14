package com.tmall.campus.p1499ui.widget.flowlayout;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tmall.campus.p1499ui.R$styleable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class FlowLayout extends ViewGroup {
    public final List<List<View>> mAllViews;
    public final List<Integer> mLineHeight;
    public int maxWidth;

    public FlowLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.maxWidth = -1;
        this.mAllViews = new ArrayList();
        this.mLineHeight = new ArrayList();
        initTypedArray(context, attributeSet);
    }

    public FlowLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FlowLayout(Context context) {
        this(context, null);
    }

    public final void initTypedArray(Context context, AttributeSet attributeSet) {
        this.maxWidth = (int) context.obtainStyledAttributes(attributeSet, R$styleable.FlowLayout).getDimension(R$styleable.FlowLayout_max_width, -1.0f);
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        int i3;
        int iMin;
        int size = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        int childCount = getChildCount();
        int i4 = 0;
        int iMax = 0;
        int iMin2 = 0;
        int i5 = 0;
        int iMax2 = 0;
        while (i4 < childCount) {
            View childAt = getChildAt(i4);
            measureChild(childAt, i, i2);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int i6 = size2;
            int measuredWidth = childAt.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            int measuredHeight = childAt.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
            if (this.maxWidth != -1 ? (i3 = iMin2 + measuredWidth) > (size - getPaddingLeft()) - getPaddingRight() || i3 > this.maxWidth : iMin2 + measuredWidth > (size - getPaddingLeft()) - getPaddingRight()) {
                int i7 = this.maxWidth;
                if (i7 == -1) {
                    iMax = Math.max(iMax, iMin2);
                } else {
                    iMax = Math.max(iMax, Math.min(iMin2, i7));
                }
                i5 += iMax2;
                iMax2 = measuredHeight;
                iMin2 = measuredWidth;
            } else {
                int i8 = this.maxWidth;
                iMin2 = i8 == -1 ? iMin2 + measuredWidth : Math.min(iMin2 + measuredWidth, i8);
                iMax2 = Math.max(iMax2, measuredHeight);
            }
            if (i4 == childCount - 1) {
                if (this.maxWidth == -1) {
                    iMin = Math.max(iMin2, iMax);
                } else {
                    iMin = Math.min(Math.max(iMin2, iMax), this.maxWidth);
                }
                i5 += iMax2;
                iMax = iMin;
            }
            i4++;
            size2 = i6;
        }
        int i9 = size2;
        if (mode != 1073741824) {
            size = getPaddingRight() + iMax + getPaddingLeft();
        }
        setMeasuredDimension(size, mode2 == 1073741824 ? i9 : i5 + getPaddingTop() + getPaddingBottom());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        this.mAllViews.clear();
        this.mLineHeight.clear();
        int width = getWidth();
        ArrayList arrayList = new ArrayList();
        int childCount = getChildCount();
        int iMax = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) childAt.getLayoutParams();
            int measuredWidth = childAt.getMeasuredWidth();
            int measuredHeight = childAt.getMeasuredHeight();
            if (measuredWidth + i5 + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin > (width - getPaddingLeft()) - getPaddingRight()) {
                this.mLineHeight.add(Integer.valueOf(iMax));
                this.mAllViews.add(arrayList);
                iMax = marginLayoutParams.bottomMargin + marginLayoutParams.topMargin + measuredHeight;
                arrayList = new ArrayList();
                i5 = 0;
            }
            i5 += measuredWidth + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin;
            iMax = Math.max(iMax, measuredHeight + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin);
            arrayList.add(childAt);
        }
        this.mLineHeight.add(Integer.valueOf(iMax));
        this.mAllViews.add(arrayList);
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int size = this.mAllViews.size();
        for (int i7 = 0; i7 < size; i7++) {
            List<View> list = this.mAllViews.get(i7);
            int iIntValue = this.mLineHeight.get(i7).intValue();
            for (int i8 = 0; i8 < list.size(); i8++) {
                View view = list.get(i8);
                if (view.getVisibility() != 8) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                    int i9 = marginLayoutParams2.leftMargin + paddingLeft;
                    int i10 = marginLayoutParams2.topMargin + paddingTop;
                    view.layout(i9, i10, view.getMeasuredWidth() + i9, view.getMeasuredHeight() + i10);
                    paddingLeft += view.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
                }
            }
            paddingLeft = getPaddingLeft();
            paddingTop += iIntValue;
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }
}
