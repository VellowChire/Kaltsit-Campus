package com.taobao.android.dinamicx.widget.refresh.header;

import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.taobao.android.dinamicx.widget.refresh.layout.DXRefreshLayout;
import com.taobao.android.dinamicx.widget.refresh.layout.constant.DXSpinnerStyle;
import com.taobao.android.dinamicx.widget.refresh.layout.listener.OnStateChangedListener;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXAbsRefreshHeader implements com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshHeader {
    protected OnStateChangedListener mOnStateChangeListener;
    protected int mRefreshColor;
    protected int mRefreshSize;
    protected String[] mRefreshTips;

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public boolean isSupportHorizontalDrag() {
        return false;
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public int onFinish(@NonNull DXRefreshLayout dXRefreshLayout, boolean z) {
        return 0;
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void onHorizontalDrag(float f, int i, int i2) {
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void onInitialized(@NonNull DXRefreshLayout.RefreshKernel refreshKernel, int i, int i2) {
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void onMoving(boolean z, float f, int i, int i2, int i3) {
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void onReleased(@NonNull DXRefreshLayout dXRefreshLayout, int i, int i2) {
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void onStartAnimator(@NonNull DXRefreshLayout dXRefreshLayout, int i, int i2) {
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    public void setPrimaryColors(int... iArr) {
    }

    @Override // com.taobao.android.dinamicx.widget.refresh.layout.api.DXRefreshComponent
    @NonNull
    public DXSpinnerStyle getSpinnerStyle() {
        return DXSpinnerStyle.Translate;
    }

    public void setRefreshTips(String[] strArr) {
        this.mRefreshTips = strArr;
    }

    public void setRefreshColor(@ColorInt int i) {
        this.mRefreshColor = i;
    }

    public void setRefreshSize(int i) {
        this.mRefreshSize = i;
    }

    public void setOnStateChangedListener(OnStateChangedListener onStateChangedListener) {
        this.mOnStateChangeListener = onStateChangedListener;
    }

    public String getRefreshPullText() {
        return getRefreshTip(0);
    }

    public String getRefreshReleaseText() {
        return getRefreshTip(1);
    }

    public String getRefreshLoadingText() {
        return getRefreshTip(2);
    }

    public String getRefreshFinishText() {
        return getRefreshTip(3);
    }

    public String getRefreshFailText() {
        return getRefreshTip(4);
    }

    public String getRefreshNoDataText() {
        return getRefreshTip(5);
    }

    public void setRefreshPullText(String str) {
        setRefreshTip(0, str);
    }

    public void setRefreshReleaseText(String str) {
        setRefreshTip(1, str);
    }

    public void setRefreshLoadingText(String str) {
        setRefreshTip(2, str);
    }

    public void setRefreshFinishText(String str) {
        setRefreshTip(3, str);
    }

    public void setRefreshFailText(String str) {
        setRefreshTip(4, str);
    }

    public void setRefreshNoDataText(String str) {
        setRefreshTip(5, str);
    }

    public String getRefreshTip(int i) {
        String[] strArr = this.mRefreshTips;
        if (strArr == null) {
            return null;
        }
        return strArr[i];
    }

    public void setRefreshTip(int i, String str) {
        if (this.mRefreshTips == null) {
            this.mRefreshTips = new String[6];
        }
        if (i >= 0) {
            String[] strArr = this.mRefreshTips;
            if (i >= strArr.length) {
                return;
            }
            strArr[i] = str;
        }
    }
}
