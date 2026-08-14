package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.taobao.android.dinamicx.view.DXNativeButterCheckBox;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterCheckBoxWidgetNode extends DXCheckBoxWidgetNode {
    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onBeginSetConstAttribute(Context context) {
    }

    public DXButterCheckBoxWidgetNode() {
        setAsyncImageLoad(true);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onEndSetConstAttribute(Context context) {
        createNativeView(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXCheckBoxWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        DXNativeButterCheckBox dXNativeButterCheckBox = this.disableDefaultStyle ? new DXNativeButterCheckBox(context, null, -1) : new DXNativeButterCheckBox(context);
        dXNativeButterCheckBox.setWidgetNode(this);
        return dXNativeButterCheckBox;
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void measureWithButter(int i, int i2) {
        AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) getNativeView();
        appCompatCheckBox.measure(i, i2);
        setMeasuredDimension(appCompatCheckBox.getMeasuredWidthAndState(), appCompatCheckBox.getMeasuredHeightAndState());
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void layoutWithButter(int i, int i2, int i3, int i4) {
        ((AppCompatCheckBox) getNativeView()).layout(i, i2, i3, i4);
    }

    @Override // com.taobao.android.dinamicx.widget.DXCheckBoxWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view instanceof AppCompatCheckBox) {
            AppCompatCheckBox appCompatCheckBox = (AppCompatCheckBox) view;
            appCompatCheckBox.setClickable(true);
            int layoutWidth = getLayoutWidth();
            int layoutHeight = getLayoutHeight();
            if (layoutWidth > 0 && layoutHeight > 0) {
                setCheckDrawable(appCompatCheckBox, layoutWidth, layoutHeight);
            }
            setChecked(appCompatCheckBox, getChecked() == 1);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXCheckBoxWidgetNode
    public void setCheckDrawable(AppCompatCheckBox appCompatCheckBox, int i, int i2) {
        super.setCheckDrawable(appCompatCheckBox, i, i2);
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXButterCheckBoxWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXCheckBoxWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXButterCheckBoxWidgetNode();
    }
}
