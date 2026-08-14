package com.tmall.campus.photoselector.previewphoto;

import android.content.Context;
import android.util.AttributeSet;
import com.luck.picture.lib.widget.PreviewTitleBar;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.util.Resource;

/* JADX INFO: loaded from: classes7.dex */
public class CustomPreviewTitleBar extends PreviewTitleBar {
    public CustomPreviewTitleBar(Context context) {
        super(context);
    }

    public CustomPreviewTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        initView(context);
    }

    public CustomPreviewTitleBar(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final void initView(Context context) {
        setBackgroundColor(context.getResources().getColor(R$color.translate_white));
        this.ivLeftBack.setVisibility(8);
        this.tvTitle.setTextSize(0, Resource.getSpDimensPixelSize(R$dimen.sp_14));
        this.tvTitle.setWidth((int) Resource.getDimens(R$dimen.dp_30));
        this.tvTitle.setShadowLayer(5.0f, 2.0f, 2.0f, -16777216);
    }
}
