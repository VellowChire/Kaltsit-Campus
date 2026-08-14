package com.taobao.android.dinamicx.videoc.adapter;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.videoc.core.IDXVideoController;
import com.taobao.android.dinamicx.videoc.core.listener.IDXVideoListener;
import com.taobao.android.dinamicx.videoc.expose.core.listener.ExposureLifecycle;
import com.taobao.android.dinamicx.videoc.utils.ViewUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class DXVideoExposureLifecycle implements ExposureLifecycle<Integer, WeakReference<View>> {
    private final boolean isDeleteVideoInvalid;
    private final IDXVideoController<ViewExposeData, IDXVideoListener> mDxVideoController;
    private final float mViewAreaPercent;

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnBeforeDataExposeListener
    public boolean onBeforeExposeData(Integer num, WeakReference<View> weakReference, String str) {
        return false;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnValidateExposeDataListener
    public /* bridge */ /* synthetic */ boolean onValidateExposeData(Object obj, Object obj2, String str, Map map) {
        return onValidateExposeData((Integer) obj, (WeakReference<View>) obj2, str, (Map<Integer, WeakReference<View>>) map);
    }

    public DXVideoExposureLifecycle(IDXVideoController<ViewExposeData, IDXVideoListener> iDXVideoController, float f, boolean z) {
        this.mDxVideoController = iDXVideoController;
        this.mViewAreaPercent = Math.min(f, 1.0f);
        this.isDeleteVideoInvalid = z;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnDataExposeListener
    public void onDataExpose(Integer num, WeakReference<View> weakReference, String str) {
        this.mDxVideoController.appendVideo(new ViewExposeData(num.intValue(), System.nanoTime(), weakReference), str);
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnDataExposeListener
    public void onBatchDataExpose(@NonNull List<Pair<Integer, WeakReference<View>>> list, String str) {
        ArrayList arrayList = new ArrayList();
        for (Pair<Integer, WeakReference<View>> pair : list) {
            Object obj = pair.first;
            if (obj != null && pair.second != null) {
                arrayList.add(new ViewExposeData(((Integer) obj).intValue(), System.nanoTime(), (WeakReference) pair.second));
            }
        }
        this.mDxVideoController.batchAppendVideo(arrayList, str);
    }

    public boolean onValidateExposeData(Integer num, WeakReference<View> weakReference, String str, Map<Integer, WeakReference<View>> map) {
        IDXVideoController<ViewExposeData, IDXVideoListener> iDXVideoController;
        View view = weakReference.get();
        if (view == null) {
            return false;
        }
        boolean zCalculateViewRectVisiblePercent = ViewUtils.calculateViewRectVisiblePercent(view, this.mViewAreaPercent);
        if (this.isDeleteVideoInvalid && !zCalculateViewRectVisiblePercent && (iDXVideoController = this.mDxVideoController) != null) {
            iDXVideoController.deleteVideo(new ViewExposeData(num.intValue(), -1L, weakReference), str);
        }
        return zCalculateViewRectVisiblePercent;
    }

    @Override // com.taobao.android.dinamicx.videoc.expose.core.listener.OnAfterCancelDataExposeListener
    public void onAfterCancelDataExpose(Integer num, WeakReference<View> weakReference, String str) {
        this.mDxVideoController.deleteVideo(new ViewExposeData(num.intValue(), -1L, weakReference), str);
    }
}
