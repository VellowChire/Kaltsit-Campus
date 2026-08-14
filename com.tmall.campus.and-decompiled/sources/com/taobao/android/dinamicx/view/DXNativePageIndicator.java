package com.taobao.android.dinamicx.view;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class DXNativePageIndicator extends LinearLayout {
    private final int IMAGE_VIEW_TYPE;
    private int currentIndex;
    private boolean isLineDisplayType;
    private int itemMargin;
    private int itemRoundDiameter;
    private int itemSelectedBorderColor;
    private int itemSelectedBorderWidth;
    private int itemUnSelectedBorderColor;
    private int itemUnSelectedBorderWidth;
    private int lineItemHeight;
    private int lineItemWidth;
    final RecycledViewPool recycledPool;
    private GradientDrawable selectedDrawable;
    private GradientDrawable unselectedDrawable;

    public DXNativePageIndicator(Context context) {
        super(context);
        this.currentIndex = -1;
        this.recycledPool = new RecycledViewPool();
        this.IMAGE_VIEW_TYPE = 1;
        init();
    }

    public DXNativePageIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.currentIndex = -1;
        this.recycledPool = new RecycledViewPool();
        this.IMAGE_VIEW_TYPE = 1;
        init();
    }

    public DXNativePageIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.currentIndex = -1;
        this.recycledPool = new RecycledViewPool();
        this.IMAGE_VIEW_TYPE = 1;
        init();
    }

    private void init() {
        setOrientation(0);
        setGravity(17);
    }

    private boolean isLineDisplayTypeDrawableInValid(GradientDrawable gradientDrawable) {
        return (!this.isLineDisplayType || gradientDrawable == null || gradientDrawable.getIntrinsicWidth() == this.lineItemWidth) ? false : true;
    }

    public void setSelectedDrawable(int i) {
        GradientDrawable gradientDrawable = this.selectedDrawable;
        if (gradientDrawable == null || isLineDisplayTypeDrawableInValid(gradientDrawable)) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(!this.isLineDisplayType ? 1 : 0);
            gradientDrawable2.setColor(i);
            boolean z = this.isLineDisplayType;
            gradientDrawable2.setSize(z ? this.lineItemWidth : this.itemRoundDiameter, z ? this.lineItemHeight : this.itemRoundDiameter);
            gradientDrawable2.setCornerRadius((this.isLineDisplayType ? this.lineItemHeight : this.itemRoundDiameter) / 2.0f);
            gradientDrawable2.setStroke(this.itemSelectedBorderWidth, this.itemSelectedBorderColor);
            this.selectedDrawable = gradientDrawable2;
            return;
        }
        this.selectedDrawable.setColor(i);
    }

    public void setUnselectedDrawable(int i) {
        GradientDrawable gradientDrawable = this.unselectedDrawable;
        if (gradientDrawable == null || isLineDisplayTypeDrawableInValid(gradientDrawable)) {
            GradientDrawable gradientDrawable2 = new GradientDrawable();
            gradientDrawable2.setShape(!this.isLineDisplayType ? 1 : 0);
            gradientDrawable2.setColor(i);
            boolean z = this.isLineDisplayType;
            gradientDrawable2.setSize(z ? this.lineItemWidth : this.itemRoundDiameter, z ? this.lineItemHeight : this.itemRoundDiameter);
            gradientDrawable2.setCornerRadius((this.isLineDisplayType ? this.lineItemHeight : this.itemRoundDiameter) / 2.0f);
            gradientDrawable2.setStroke(this.itemUnSelectedBorderWidth, this.itemUnSelectedBorderColor);
            this.unselectedDrawable = gradientDrawable2;
            return;
        }
        this.unselectedDrawable.setColor(i);
    }

    public void setSelectedView(int i) {
        if (this.currentIndex != i && i < getChildCount()) {
            int i2 = this.currentIndex;
            if (i2 != -1) {
                ((ImageView) getChildAt(i2)).setImageDrawable(this.unselectedDrawable);
            }
            ImageView imageView = (ImageView) getChildAt(i);
            if (imageView != null) {
                imageView.setImageDrawable(this.selectedDrawable);
            } else {
                DXError dXError = new DXError("dinamicx");
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_RENDER, DXMonitorConstant.RENDER_FLATTEN_CRASH, DXError.DXERROR_RENDER_PAGE_INDICATOR_CRASH_ERROR);
                dXErrorInfo.reason = "this.getChildCount(): " + getChildCount() + " index: " + i + " currentIndex: " + this.currentIndex;
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
            }
            this.currentIndex = i;
        }
    }

    public void addChildViews(int i, int i2) {
        if (i < 0) {
            i = 0;
        }
        if (getChildCount() > i) {
            for (int childCount = getChildCount() - 1; childCount >= i; childCount--) {
                recycleView(childCount);
            }
        }
        int i3 = 0;
        while (i3 < i) {
            ImageView imageView = i3 < getChildCount() ? (ImageView) getChildAt(i3) : null;
            if (imageView == null) {
                imageView = (ImageView) this.recycledPool.getRecycledView(1);
                if (imageView == null) {
                    imageView = new ImageView(getContext());
                }
                addView(imageView);
            }
            if (i3 == i2) {
                imageView.setImageDrawable(this.selectedDrawable);
                this.currentIndex = i2;
            } else {
                imageView.setImageDrawable(this.unselectedDrawable);
            }
            boolean z = this.isLineDisplayType;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(z ? this.lineItemWidth : this.itemRoundDiameter, z ? this.lineItemHeight : this.itemRoundDiameter);
            if (i3 != i - 1) {
                layoutParams.rightMargin = this.itemMargin;
            } else {
                layoutParams.rightMargin = 0;
            }
            imageView.setLayoutParams(layoutParams);
            i3++;
        }
    }

    public void setItemSmall(int i) {
        if (i >= getChildCount()) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 1.0f, 0.5f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 1.0f, 0.5f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(50L);
        animatorSet.start();
    }

    public void setItemNormal(int i) {
        if (i >= getChildCount()) {
            return;
        }
        ImageView imageView = (ImageView) getChildAt(i);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "scaleY", 0.5f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, "scaleX", 0.5f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2);
        animatorSet.setDuration(50L);
        animatorSet.start();
    }

    public void setLineDisplayType(boolean z) {
        this.isLineDisplayType = z;
    }

    public void setItemLineDisplayTypeSize(int i, int i2, int i3) {
        if (!this.isLineDisplayType || i <= 0 || i2 <= 0 || i3 <= 0) {
            return;
        }
        this.lineItemWidth = Math.max(0, (i2 - ((i - 1) * this.itemMargin)) / i);
        this.lineItemHeight = i3;
    }

    public int getCurrentIndex() {
        return this.currentIndex;
    }

    public void setItemRoundDiameter(int i) {
        this.itemRoundDiameter = i;
    }

    public int getItemRoundDiameter() {
        return this.itemRoundDiameter;
    }

    public void setItemMargin(int i) {
        this.itemMargin = i;
    }

    public int getItemMargin() {
        return this.itemMargin;
    }

    public GradientDrawable getSelectedDrawable() {
        return this.selectedDrawable;
    }

    public GradientDrawable getUnselectedDrawable() {
        return this.unselectedDrawable;
    }

    private void recycleView(int i) {
        if (i >= super.getChildCount()) {
            return;
        }
        View childAt = super.getChildAt(i);
        super.removeViewAt(i);
        this.recycledPool.putRecycledView(1, childAt);
    }

    public static class RecycledViewPool {
        private static final int DEFAULT_MAX_SCRAP = 10;
        private SparseArray<ArrayList<View>> mScrap = new SparseArray<>();
        private SparseIntArray mMaxScrap = new SparseIntArray();

        public void clear() {
            this.mScrap.clear();
        }

        public void setMaxRecycledViews(int i, int i2) {
            this.mMaxScrap.put(i, i2);
            ArrayList<View> arrayList = this.mScrap.get(i);
            if (arrayList != null) {
                while (arrayList.size() > i2) {
                    arrayList.remove(arrayList.size() - 1);
                }
            }
        }

        public View getRecycledView(int i) {
            ArrayList<View> arrayList = this.mScrap.get(i);
            if (arrayList == null || arrayList.isEmpty()) {
                return null;
            }
            int size = arrayList.size() - 1;
            View view = arrayList.get(size);
            arrayList.remove(size);
            return view;
        }

        public int size() {
            int size = 0;
            for (int i = 0; i < this.mScrap.size(); i++) {
                ArrayList<View> arrayListValueAt = this.mScrap.valueAt(i);
                if (arrayListValueAt != null) {
                    size += arrayListValueAt.size();
                }
            }
            return size;
        }

        public void putRecycledView(int i, View view) {
            ArrayList<View> scrapHeapForType = getScrapHeapForType(i);
            if (this.mMaxScrap.get(i) <= scrapHeapForType.size()) {
                return;
            }
            scrapHeapForType.add(view);
        }

        private ArrayList<View> getScrapHeapForType(int i) {
            ArrayList<View> arrayList = this.mScrap.get(i);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.mScrap.put(i, arrayList);
                if (this.mMaxScrap.indexOfKey(i) < 0) {
                    this.mMaxScrap.put(i, 10);
                }
            }
            return arrayList;
        }
    }

    public int getItemSelectedBorderColor() {
        return this.itemSelectedBorderColor;
    }

    public void setItemSelectedBorderColor(int i) {
        this.itemSelectedBorderColor = i;
    }

    public int getItemSelectedBorderWidth() {
        return this.itemSelectedBorderWidth;
    }

    public void setItemSelectedBorderWidth(int i) {
        this.itemSelectedBorderWidth = i;
    }

    public int getItemUnSelectedBorderColor() {
        return this.itemUnSelectedBorderColor;
    }

    public void setItemUnSelectedBorderColor(int i) {
        this.itemUnSelectedBorderColor = i;
    }

    public int getItemUnSelectedBorderWidth() {
        return this.itemUnSelectedBorderWidth;
    }

    public void setItemUnSelectedBorderWidth(int i) {
        this.itemUnSelectedBorderWidth = i;
    }
}
