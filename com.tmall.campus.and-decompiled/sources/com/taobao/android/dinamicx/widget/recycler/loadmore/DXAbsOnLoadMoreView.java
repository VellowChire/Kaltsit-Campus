package com.taobao.android.dinamicx.widget.recycler.loadmore;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXAbsOnLoadMoreView extends FrameLayout implements DXOnLoadMoreListener {
    @Override // com.taobao.android.dinamicx.widget.recycler.loadmore.DXOnLoadMoreListener
    public abstract void onLoadMoreStatusUpdate(int i, JSONObject jSONObject);

    public DXAbsOnLoadMoreView(Context context) {
        super(context);
    }

    public DXAbsOnLoadMoreView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DXAbsOnLoadMoreView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
