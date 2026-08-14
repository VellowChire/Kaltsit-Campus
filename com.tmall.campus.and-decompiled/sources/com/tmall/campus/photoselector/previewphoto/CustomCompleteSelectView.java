package com.tmall.campus.photoselector.previewphoto;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import androidx.annotation.Nullable;
import com.luck.picture.lib.widget.CompleteSelectView;
import com.tmall.campus.photoselector.R$layout;

/* JADX INFO: loaded from: classes7.dex */
public class CustomCompleteSelectView extends CompleteSelectView {
    public CustomCompleteSelectView(Context context) {
        super(context);
    }

    public CustomCompleteSelectView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CustomCompleteSelectView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // com.luck.picture.lib.widget.CompleteSelectView
    public void inflateLayout() {
        LayoutInflater.from(getContext()).inflate(R$layout.ps_custom_complete_selected_layout, this);
    }

    @Override // com.luck.picture.lib.widget.CompleteSelectView
    public void setCompleteSelectViewStyle() {
        super.setCompleteSelectViewStyle();
    }
}
