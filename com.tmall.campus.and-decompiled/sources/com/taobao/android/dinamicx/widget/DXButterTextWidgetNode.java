package com.taobao.android.dinamicx.widget;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.DXElderCenter;
import com.taobao.android.dinamicx.DXEngineConfig;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.view.DXNativeTextView;

/* JADX INFO: loaded from: classes6.dex */
public class DXButterTextWidgetNode extends DXTextViewWidgetNode {
    private DXNativeTextView textView;

    public DXButterTextWidgetNode(Context context) {
        super(context);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public View onCreateView(Context context) {
        DXNativeTextView dXNativeTextView = new DXNativeTextView(context);
        dXNativeTextView.setTextColor(getTextColor());
        dXNativeTextView.setTextSize(0, getTextSize());
        setNativeTextStyle(dXNativeTextView, getTextStyle());
        setNativeMaxLines(dXNativeTextView, getMaxLines());
        setNativeTextGravity(dXNativeTextView, getTextGravity());
        setNativeTextIncludeFontPadding(dXNativeTextView, true);
        this.textView = dXNativeTextView;
        return dXNativeTextView;
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onClone(DXWidgetNode dXWidgetNode, boolean z) {
        super.onClone(dXWidgetNode, z);
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void measureWithButter(int i, int i2) {
        if (TextUtils.isEmpty(getText()) && getLayoutHeight() == -2) {
            this.textView.measure(i, View.MeasureSpec.makeMeasureSpec(0, 1073741824));
        } else {
            this.textView.measure(i, i2);
        }
        setMeasuredDimension(this.textView.getMeasuredWidthAndState(), this.textView.getMeasuredHeightAndState());
    }

    @Override // com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx_smooth_butter.IButterNode
    public void layoutWithButter(int i, int i2, int i3, int i4) {
        this.textView.layout(i, i2, i3, i4);
    }

    public static class Builder implements IDXBuilderWidgetNode {
        @Override // com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
        public DXWidgetNode build(@Nullable Object obj) {
            return new DXButterTextWidgetNode((Context) obj);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode, com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode
    public DXWidgetNode build(@Nullable Object obj) {
        return new DXButterTextWidgetNode((Context) obj);
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetIntAttribute(long j, int i) {
        if (5737767606580872653L == j) {
            setTextColor(i);
            this.textView.setTextColor(tryFetchDarkModeColor("textColor", 0, i));
            return;
        }
        if (-1564827143683948874L == j) {
            setTextGravity(i);
            setNativeTextGravity(this.textView, i);
            return;
        }
        if (4685059187929305417L == j) {
            setMaxLines(i);
            this.textView.setMaxLines(getMaxLines());
            return;
        }
        if (4685059378591825230L == j) {
            setMaxWidth(i);
            this.textView.setMaxWidth(getMaxWidth());
        } else if (1650157837879951391L == j) {
            setLineBreakMode(i);
            setNativeEllipsize(this.textView, getLineBreakMode());
        } else if (j == DXHashConstant.DXTEXTVIEW_INCLUDEFONTPADDING_ANDROID) {
            setIncludeFontPadding_Android(i != 0);
            setNativeTextIncludeFontPadding(this.textView, isIncludeFontPadding_Android());
        } else {
            super.onSetIntAttribute(j, i);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onSetStringAttribute(long j, String str) {
        if (38178040921L == j) {
            setText(str);
            setNativeText(this.textView, getText());
        } else {
            super.onSetStringAttribute(j, str);
        }
    }

    @Override // com.taobao.android.dinamicx.widget.DXTextViewWidgetNode, com.taobao.android.dinamicx.widget.DXWidgetNode
    public void onRenderView(Context context, View view) {
        DXRuntimeContext dXRuntimeContext;
        DXEngineConfig config;
        if (!TextUtils.isEmpty(getFont())) {
            setNativeTextFont(this.textView, getFont(), getTextStyle());
        } else if (getTextStyle() != -1) {
            setNativeTextStyle(this.textView, getTextStyle());
        }
        setNativeTextFlags(this.textView, getTextFlags());
        if (isEnableTextSizeStrategy() && (dXRuntimeContext = getDXRuntimeContext()) != null && (config = dXRuntimeContext.getEngineContext().getConfig()) != null && config.isEnableTextSizeStrategy()) {
            setTextSize(DXElderCenter.adjustedConvertTextSize(dXRuntimeContext, getTextSize()));
        }
        this.textView.setTextSize(0, getTextSize());
        setAutoSizeTextTypeUniformWithConfiguration(this.textView, isAutoSizeMinTextSize(), isAutoSizeMaxTextSize());
    }
}
