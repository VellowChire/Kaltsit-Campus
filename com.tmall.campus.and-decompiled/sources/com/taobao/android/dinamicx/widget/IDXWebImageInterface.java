package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.widget.ImageView;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXWebImageInterface {
    ImageView buildView(Context context);

    void setImage(ImageView imageView, String str, DXImageWidgetNode.ImageOption imageOption);

    default ImageView buildView(Context context, boolean z) {
        return buildView(context);
    }
}
