package com.taobao.android.dinamicx.widget.recycler.expose;

import android.graphics.Rect;
import android.view.View;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;

/* JADX INFO: loaded from: classes6.dex */
public class ExposeUtils {
    public static boolean calculateViewRectVisiblePercent(View view, float f) {
        if (view == null || !view.isShown()) {
            return false;
        }
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        int iHeight = globalVisibleRect ? rect.height() : 0;
        int iWidth = globalVisibleRect ? rect.width() : 0;
        int measuredHeight = view.getMeasuredHeight();
        int measuredWidth = view.getMeasuredWidth();
        if ((measuredHeight == 0 ? measuredHeight : iHeight / measuredHeight) >= f) {
            return (measuredWidth == 0 ? (float) measuredWidth : ((float) iWidth) / ((float) measuredWidth)) >= f;
        }
        return false;
    }

    public static boolean calculateViewRectVisibleLessThanPercent(View view, float f) {
        if (view == null || !view.isShown()) {
            return false;
        }
        Rect rect = new Rect();
        boolean globalVisibleRect = view.getGlobalVisibleRect(rect);
        int iHeight = globalVisibleRect ? rect.height() : 0;
        int iWidth = globalVisibleRect ? rect.width() : 0;
        int measuredHeight = view.getMeasuredHeight();
        int measuredWidth = view.getMeasuredWidth();
        if ((measuredHeight == 0 ? measuredHeight : iHeight / measuredHeight) <= f) {
            return (measuredWidth == 0 ? (float) measuredWidth : ((float) iWidth) / ((float) measuredWidth)) <= f;
        }
        return false;
    }

    public static void loge(String str) {
        DXAppMonitor.trackerError("DinamicX", null, "native", DXMonitorConstant.NATIVE_CRASH, DXError.DX_NATIVE_CRASH_6, str);
    }
}
