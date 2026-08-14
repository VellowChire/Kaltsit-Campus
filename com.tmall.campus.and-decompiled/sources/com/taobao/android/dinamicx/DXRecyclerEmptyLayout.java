package com.taobao.android.dinamicx;

import android.content.Context;
import android.view.View;
import com.taobao.android.dinamicx.view.DXRecyclerEmptyView;
import com.taobao.android.dinamicx.widget.DXLayout;

/* JADX INFO: loaded from: classes6.dex */
public class DXRecyclerEmptyLayout extends DXLayout {
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        return new DXRecyclerEmptyView(context);
    }
}
