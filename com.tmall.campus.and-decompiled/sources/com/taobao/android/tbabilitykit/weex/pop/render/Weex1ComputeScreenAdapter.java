package com.taobao.android.tbabilitykit.weex.pop.render;

import android.graphics.Rect;
import com.taobao.weex.adapter.IWXComputeScreenAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class Weex1ComputeScreenAdapter implements IWXComputeScreenAdapter {
    public Rect rect = new Rect();

    public Rect computeCurrentScreenMetrics() {
        return this.rect;
    }
}
