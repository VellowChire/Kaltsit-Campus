package com.taobao.android.dinamicx.widget.recycler.view;

import android.content.Context;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.customview.view.AbsSavedState;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.model.DXScreenConfig;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.util.IDXViewStateSavable;
import com.taobao.android.dinamicx.widget.recycler.RecyclerAdapter;
import com.taobao.android.dinamicx.widget.recycler.expose.ExposeHelper;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerView extends RecyclerView implements IDXViewStateSavable {
    ExposeHelper exposeHelper;
    private boolean ignoreMotionEvent;
    private boolean isNeedScrollAfterLayout;
    ArrayList<RecyclerView.OnScrollListener> mExtraScrollerListeners;
    private int offsetX;
    private int offsetY;
    private Parcelable saveInstanceState;

    public DXRecyclerView(Context context) {
        super(context);
        this.saveInstanceState = null;
        this.isNeedScrollAfterLayout = false;
        this.offsetX = 0;
        this.offsetY = 0;
    }

    public DXRecyclerView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.saveInstanceState = null;
        this.isNeedScrollAfterLayout = false;
        this.offsetX = 0;
        this.offsetY = 0;
    }

    public DXRecyclerView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.saveInstanceState = null;
        this.isNeedScrollAfterLayout = false;
        this.offsetX = 0;
        this.offsetY = 0;
    }

    public void setIgnoreMotionEvent(boolean z) {
        this.ignoreMotionEvent = z;
    }

    public boolean isIgnoreMotionEvent() {
        return this.ignoreMotionEvent;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            Parcelable parcelable = this.saveInstanceState;
            if (parcelable != null) {
                onRestoreInstanceState(parcelable);
            }
            super.onAttachedToWindow();
            if (this.exposeHelper != null) {
                DXLog.m78472d("DXRecyclerView", "exposeHelper.attach();");
                this.exposeHelper.attach();
            }
        } catch (Throwable th) {
            DXError dXError = new DXError("DinamicX");
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230008);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            if (dXError.dxErrorInfoList == null) {
                dXError.dxErrorInfoList = new ArrayList();
            }
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            if (!DXConfigCenter.dinamicRecyclerlayoutSaveinstanceBugfix()) {
                this.saveInstanceState = onSaveInstanceState();
            }
            super.onDetachedFromWindow();
            if (DXConfigCenter.dinamicRecyclerlayoutSaveinstanceBugfix()) {
                this.saveInstanceState = onSaveInstanceState();
            }
            if (this.exposeHelper != null) {
                DXLog.m78472d("DXRecyclerView", "exposeHelper.detach();");
                this.exposeHelper.detach();
            }
        } catch (Throwable th) {
            DXError dXError = new DXError("DinamicX");
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo("native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230009);
            dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
            if (dXError.dxErrorInfoList == null) {
                dXError.dxErrorInfoList = new ArrayList();
            }
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void onScrollStateChanged(int i) {
        super.onScrollStateChanged(i);
        correctSpanCountChangeError(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        try {
            super.onLayout(z, i, i2, i3, i4);
            ExposeHelper exposeHelper = this.exposeHelper;
            if (exposeHelper != null) {
                exposeHelper.exposeCache();
            }
            scrollByOffset();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
        }
    }

    public ExposeHelper getExposeHelper() {
        return this.exposeHelper;
    }

    public void setExposeHelper(ExposeHelper exposeHelper) {
        this.exposeHelper = exposeHelper;
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void addOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        super.addOnScrollListener(onScrollListener);
        if (this.mExtraScrollerListeners == null) {
            this.mExtraScrollerListeners = new ArrayList<>();
        }
        this.mExtraScrollerListeners.add(onScrollListener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void removeOnScrollListener(RecyclerView.OnScrollListener onScrollListener) {
        super.removeOnScrollListener(onScrollListener);
        ArrayList<RecyclerView.OnScrollListener> arrayList = this.mExtraScrollerListeners;
        if (arrayList != null) {
            arrayList.remove(onScrollListener);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void clearOnScrollListeners() {
        super.clearOnScrollListeners();
        ArrayList<RecyclerView.OnScrollListener> arrayList = this.mExtraScrollerListeners;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    public void onScrollStateChangedExtra(int i) {
        ArrayList<RecyclerView.OnScrollListener> arrayList = this.mExtraScrollerListeners;
        if (arrayList != null) {
            Iterator<RecyclerView.OnScrollListener> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onScrollStateChanged(this, i);
            }
            correctSpanCountChangeError(i);
        }
    }

    private void correctSpanCountChangeError(int i) {
        StaggeredGridLayoutManager staggeredGridLayoutManager;
        int spanCount;
        try {
            if (!(getLayoutManager() instanceof StaggeredGridLayoutManager) || DXScreenConfig.isPhone() || (spanCount = (staggeredGridLayoutManager = (StaggeredGridLayoutManager) getLayoutManager()).getSpanCount()) < 2) {
                return;
            }
            int[] iArr = new int[spanCount];
            staggeredGridLayoutManager.findFirstCompletelyVisibleItemPositions(iArr);
            boolean z = iArr[0] <= spanCount;
            if (i == 0 && z) {
                staggeredGridLayoutManager.invalidateSpanAssignments();
            }
        } catch (Exception unused) {
        }
    }

    public void scrollByAfterLayout(final int i, final int i2) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            post(new Runnable() { // from class: com.taobao.android.dinamicx.widget.recycler.view.DXRecyclerView.1
                @Override // java.lang.Runnable
                public void run() {
                    DXRecyclerView.this.internalScrollByAfterLayout(i, i2);
                }
            });
        } else {
            internalScrollByAfterLayout(i, i2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void internalScrollByAfterLayout(int i, int i2) {
        this.isNeedScrollAfterLayout = true;
        this.offsetX = i;
        this.offsetY = i2;
        requestLayout();
    }

    private void scrollByOffset() {
        if (this.isNeedScrollAfterLayout) {
            this.isNeedScrollAfterLayout = false;
            scrollBy(this.offsetX, this.offsetY);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        RecyclerView.Adapter adapter = getAdapter();
        if (adapter instanceof RecyclerAdapter) {
            savedState.mLoadMoreState = ((RecyclerAdapter) adapter).getLoadMoreStatus();
        }
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXSavedState", savedState.hashCode() + " onSaveInstanceState mLoadMoreState: " + savedState.mLoadMoreState);
        }
        return savedState;
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        int i;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        RecyclerView.Adapter adapter = getAdapter();
        if (DinamicXEngine.isDebug()) {
            DXLog.m78477e("DXSavedState", parcelable.hashCode() + " onRestoreInstanceState mLoadMoreState: " + savedState.mLoadMoreState);
        }
        if (!(adapter instanceof RecyclerAdapter) || (i = savedState.mLoadMoreState) == 1) {
            return;
        }
        ((RecyclerAdapter) adapter).updateStatus(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.ignoreMotionEvent) {
            return false;
        }
        return super.onTouchEvent(motionEvent);
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.Creator<SavedState>() { // from class: com.taobao.android.dinamicx.widget.recycler.view.DXRecyclerView.SavedState.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        };
        int mLoadMoreState;

        public SavedState(@NonNull Parcelable parcelable) {
            super(parcelable);
            this.mLoadMoreState = 1;
        }

        public SavedState(@NonNull Parcel parcel) {
            super(parcel);
            this.mLoadMoreState = 1;
            this.mLoadMoreState = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.mLoadMoreState);
        }
    }
}
