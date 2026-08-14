package com.taobao.android.dinamicx.videoc.adapter;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes6.dex */
public class ViewExposeData {
    private final long exposeTime;
    private boolean forceRefresh = false;
    private final int index;

    @NonNull
    private final WeakReference<View> viewRef;

    public ViewExposeData(int i, long j, @NonNull WeakReference<View> weakReference) {
        this.index = i;
        this.exposeTime = j;
        this.viewRef = weakReference;
    }

    public int getIndex() {
        return this.index;
    }

    public long getExposeTime() {
        return this.exposeTime;
    }

    @Nullable
    public View getView() {
        return this.viewRef.get();
    }

    public boolean isForceRefresh() {
        return this.forceRefresh;
    }

    public void setForceRefresh(boolean z) {
        this.forceRefresh = z;
    }
}
