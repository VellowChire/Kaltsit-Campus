package com.taobao.monitor.impl.data.calculator;

import android.view.View;
import android.widget.TextView;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.monitor.impl.common.DynamicConstants;
import com.taobao.monitor.impl.data.ViewUtils;
import java.util.LinkedList;
import java.util.Queue;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class ViewInfo {
    public static final Queue<ViewInfo> queue = new LinkedList();
    public int bottom;
    public boolean isText;
    public int left;
    public int paddingBottom;
    public int paddingLeft;
    public int paddingRight;
    public int paddingTop;
    public int right;

    /* JADX INFO: renamed from: top, reason: collision with root package name */
    public int f79126top;
    public View view;

    public void recycle() {
        Queue<ViewInfo> queue2 = queue;
        if (queue2.size() < 100) {
            this.view = null;
            queue2.add(this);
        }
    }

    public static ViewInfo obtain(View view, View view2) {
        ViewInfo viewInfoPoll = queue.poll();
        if (viewInfoPoll == null) {
            viewInfoPoll = new ViewInfo();
        }
        int[] absLocationInWindow = ViewUtils.getAbsLocationInWindow(view, view2);
        int iMax = Math.max(0, absLocationInWindow[0]);
        int iMin = Math.min(ViewUtils.screenWidth, absLocationInWindow[0] + view.getWidth());
        int iMax2 = Math.max(0, absLocationInWindow[1]);
        int iMin2 = Math.min(ViewUtils.screenHeight, absLocationInWindow[1] + view.getHeight());
        viewInfoPoll.isText = view instanceof TextView;
        viewInfoPoll.left = iMax;
        viewInfoPoll.right = iMin;
        viewInfoPoll.f79126top = iMax2;
        viewInfoPoll.bottom = iMin2;
        viewInfoPoll.paddingLeft = 10;
        viewInfoPoll.paddingTop = 10;
        viewInfoPoll.paddingRight = 10;
        viewInfoPoll.paddingBottom = 10;
        if (DynamicConstants.outputDebugInfo) {
            viewInfoPoll.view = view;
        }
        return viewInfoPoll;
    }

    public static ViewInfo obtainWithCheck(View view, View view2) {
        ViewInfo viewInfoPoll = queue.poll();
        if (viewInfoPoll == null) {
            viewInfoPoll = new ViewInfo();
        }
        Object parent = view.getParent();
        if (!(parent instanceof View)) {
            return viewInfoPoll;
        }
        View view3 = (View) parent;
        int[] absLocationInWindow = ViewUtils.getAbsLocationInWindow(view3, view2);
        int iMax = Math.max(0, absLocationInWindow[1]);
        int i = ViewUtils.screenHeight;
        int iMin = Math.min(i, absLocationInWindow[1] + view3.getHeight());
        int iMax2 = Math.max(0, absLocationInWindow[0]);
        int i2 = ViewUtils.screenWidth;
        int iMin2 = Math.min(i2, absLocationInWindow[0] + view3.getWidth());
        int[] absLocationInWindow2 = ViewUtils.getAbsLocationInWindow(view, view2);
        int iMax3 = Math.max(0, absLocationInWindow2[0]);
        int iMin3 = Math.min(i2, absLocationInWindow2[0] + view.getWidth());
        int iMax4 = Math.max(0, absLocationInWindow2[1]);
        int iMin4 = Math.min(i, absLocationInWindow2[1] + view.getHeight());
        viewInfoPoll.isText = view instanceof TextView;
        viewInfoPoll.left = Math.max(iMax3, iMax2);
        viewInfoPoll.right = Math.min(iMin3, iMin2);
        viewInfoPoll.f79126top = Math.max(iMax4, iMax);
        viewInfoPoll.bottom = Math.min(iMin4, iMin);
        viewInfoPoll.paddingLeft = 10;
        viewInfoPoll.paddingTop = 10;
        viewInfoPoll.paddingRight = 10;
        viewInfoPoll.paddingBottom = 10;
        if (iMin3 - iMax3 <= 0 || iMin4 - iMax4 <= 0) {
            viewInfoPoll.left = 0;
            viewInfoPoll.right = 0;
            viewInfoPoll.f79126top = 0;
            viewInfoPoll.bottom = 0;
            viewInfoPoll.paddingLeft = 0;
            viewInfoPoll.paddingTop = 0;
            viewInfoPoll.paddingRight = 0;
            viewInfoPoll.paddingBottom = 0;
        }
        if (DynamicConstants.outputDebugInfo) {
            viewInfoPoll.view = view;
        }
        return viewInfoPoll;
    }

    public String toString() {
        return "ViewInfo{T=" + this.f79126top + ",B=" + this.bottom + ",L=" + this.left + ",R=" + this.right + SymbolExpUtil.SYMBOL_COMMA + this.view + DinamicTokenizer.TokenRBR;
    }
}
