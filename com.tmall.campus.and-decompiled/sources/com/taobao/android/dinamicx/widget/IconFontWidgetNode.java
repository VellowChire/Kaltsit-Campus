package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.view.View;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.util.DXTypefaceUtil;
import com.taobao.android.dinamicx.view.DXNativeTextView;
import com.taobao.uikit.extend.iconfont.utils.IconfontApi;

/* JADX INFO: loaded from: classes6.dex */
public class IconFontWidgetNode extends DXTextViewWidgetNode {
    public static final long DX_WIDGET_XICONFONTVIEW = -4224482009255257824L;
    public static final long DX_XICONFONTVIEW_DISABLEATTACHTYPEFACE = -7462430612507895697L;
    private boolean disableAttachTypeface;

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        if (this.disableAttachTypeface) {
            return new TNativeIconFontViewV2(context);
        }
        return new TNativeIconFontView(context);
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(Object obj) {
            return new IconFontWidgetNode();
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new IconFontWidgetNode();
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        if (view == null) {
            return;
        }
        super.onRenderView(context, view);
        if (this.disableAttachTypeface) {
            Typeface taoIconfont = DXTypefaceUtil.getTaoIconfont(context);
            if (taoIconfont != null) {
                ((DXNativeTextView) view).setTypeface(taoIconfont);
            }
            ((DXNativeTextView) view).setIncludeFontPadding(false);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (j == DX_XICONFONTVIEW_DISABLEATTACHTYPEFACE) {
            this.disableAttachTypeface = i == 1;
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (38178040921L == j && DXConfigCenter.isDinamicUikitIconfontMapping()) {
            str = IconfontApi.getIconfont(str, str);
        }
        super.onSetStringAttribute(j, str);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
        if (dXWidgetNode instanceof IconFontWidgetNode) {
            this.disableAttachTypeface = ((IconFontWidgetNode) dXWidgetNode).disableAttachTypeface;
        }
    }

    public boolean isDisableAttachTypeface() {
        return this.disableAttachTypeface;
    }

    public void setDisableAttachTypeface(boolean z) {
        this.disableAttachTypeface = z;
    }
}
