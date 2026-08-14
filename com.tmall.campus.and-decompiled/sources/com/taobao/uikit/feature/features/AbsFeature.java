package com.taobao.uikit.feature.features;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbsFeature<T extends View> {
    public T mHost;

    public abstract void constructor(Context context, AttributeSet attributeSet, int i);

    public AbsFeature() {
        constructor(null, null, 0);
    }

    public void setHost(T t) {
        this.mHost = t;
    }

    public T getHost() {
        return this.mHost;
    }
}
