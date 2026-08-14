package com.taobao.android.dinamicx.videoc.adapter;

import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.videoc.expose.core.IExposure;
import com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerViewExposeCallback implements RecyclerViewZone.OnRecyclerViewExposeCallback<Integer, WeakReference<View>> {
    public static final int ORIENTATION_IDLE = 0;
    public static final int ORIENTATION_SCROLL_TO_BOTTOM = 1;
    public static final int ORIENTATION_SCROLL_TO_TOP = -1;
    private final boolean disableAttachStateChangeExpose;
    private final boolean disableScrollExpose;
    private final boolean isScrollIdleBatchTriggerExpose;
    private final boolean isScrollIdleTriggerExpose;
    private final String mBizType;
    private int mLastDx;
    private int mLastDy;
    private final IDXVideoController<ViewExposeData, IDXVideoListener> mVideoController;

    public DXRecyclerViewExposeCallback(@Nullable IDXVideoController<ViewExposeData, IDXVideoListener> iDXVideoController, String str) {
        this(iDXVideoController, false, false, false, false, str);
    }

    public DXRecyclerViewExposeCallback(@Nullable IDXVideoController<ViewExposeData, IDXVideoListener> iDXVideoController, boolean z, boolean z2, boolean z3, boolean z4, String str) {
        this.mLastDx = 0;
        this.mLastDy = 0;
        this.mVideoController = iDXVideoController;
        this.disableScrollExpose = z;
        this.disableAttachStateChangeExpose = z2;
        this.isScrollIdleTriggerExpose = z3;
        this.isScrollIdleBatchTriggerExpose = z4;
        this.mBizType = str;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone.OnRecyclerViewExposeCallback
    public void onScrollExpose(IExposure<Integer, WeakReference<View>> iExposure, String str, RecyclerView recyclerView, int i, int i2) {
        this.mLastDx = i;
        this.mLastDy = i2;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone.OnRecyclerViewExposeCallback
    public void onScrollStateChangeExpose(IExposure<Integer, WeakReference<View>> iExposure, String str, RecyclerView recyclerView, int i) {
        if (!this.disableScrollExpose && i == 0) {
            if (this.isScrollIdleTriggerExpose) {
                if (this.isScrollIdleBatchTriggerExpose) {
                    batchTriggerExposeByOrientation(iExposure, str);
                    return;
                } else {
                    iExposure.triggerExposeAtOnce(str);
                    return;
                }
            }
            iExposure.exposeCache();
        }
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone.OnRecyclerViewExposeCallback
    public void onChildAttachExpose(IExposure<Integer, WeakReference<View>> iExposure, String str, RecyclerView recyclerView, View view) {
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        WeakReference<View> weakReference = new WeakReference<>(view);
        iExposure.storeExposeData(Integer.valueOf(childAdapterPosition), weakReference);
        if (this.disableAttachStateChangeExpose) {
            return;
        }
        iExposure.expose(Integer.valueOf(childAdapterPosition), weakReference, str);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.impl.RecyclerViewZone.OnRecyclerViewExposeCallback
    public void onChildDetachExpose(IExposure<Integer, WeakReference<View>> iExposure, String str, RecyclerView recyclerView, View view) {
        View viewFindViewByPosition;
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition == -1) {
            if (this.mVideoController != null) {
                for (Integer num : iExposure.removeAllExposeData().keySet()) {
                    if (DXConfigCenter.getFixVideoControlFindViewPositionCrash()) {
                        try {
                            viewFindViewByPosition = recyclerView.getLayoutManager().findViewByPosition(num.intValue());
                        } catch (Throwable th) {
                            DXExceptionUtil.printStack(th);
                            DXError dXError = new DXError(this.mBizType);
                            dXError.dxErrorInfoList = new ArrayList();
                            dXError.dxErrorInfoList.add(new DXError.DXErrorInfo(DXMonitorConstant.DX_VIDEO_CONTROL, DXMonitorConstant.DX_VIDEO_CONTROL_FIND_VIEW_POSITION_CRASH, DXError.DX_ERROR_VIDEOC_FIND_VIEW_POSITION));
                            DXAppMonitor.trackerError(dXError);
                            viewFindViewByPosition = null;
                        }
                    } else {
                        viewFindViewByPosition = recyclerView.getLayoutManager().findViewByPosition(num.intValue());
                    }
                    if (viewFindViewByPosition == null || recyclerView.getChildAdapterPosition(viewFindViewByPosition) != num.intValue()) {
                        iExposure.cancelExpose(num, str, false);
                    } else {
                        iExposure.storeExposeData(num, new WeakReference<>(viewFindViewByPosition));
                    }
                }
                this.mVideoController.clearVideos(str);
                if (this.isScrollIdleBatchTriggerExpose) {
                    batchTriggerExposeByOrientation(iExposure, str);
                    return;
                } else {
                    iExposure.triggerExpose(str);
                    return;
                }
            }
            return;
        }
        iExposure.removeExposeData(Integer.valueOf(childAdapterPosition), str);
        if (this.disableAttachStateChangeExpose) {
            iExposure.cancelExpose(Integer.valueOf(childAdapterPosition), str, false);
            IDXVideoController<ViewExposeData, IDXVideoListener> iDXVideoController = this.mVideoController;
            if (iDXVideoController != null) {
                iDXVideoController.deleteVideo(new ViewExposeData(childAdapterPosition, -1L, new WeakReference(view)), str, false);
                return;
            }
            return;
        }
        iExposure.cancelExpose(Integer.valueOf(childAdapterPosition), str);
    }

    public int getScrollOrientation() {
        int i;
        int i2 = this.mLastDx;
        if (i2 == 0 && (i = this.mLastDy) != 0) {
            return i > 0 ? 1 : -1;
        }
        if (this.mLastDy != 0 || i2 == 0) {
            return 0;
        }
        return i2 > 0 ? 1 : -1;
    }

    public void batchTriggerExposeByOrientation(IExposure<Integer, WeakReference<View>> iExposure, String str) {
        ArrayList arrayList = new ArrayList(iExposure.snapshotExposeData().keySet());
        if (arrayList.isEmpty()) {
            return;
        }
        Collections.sort(arrayList);
        if (getScrollOrientation() == -1) {
            Collections.reverse(arrayList);
        }
        iExposure.batchTriggerExposeByExposeKeys(str, arrayList);
    }
}
