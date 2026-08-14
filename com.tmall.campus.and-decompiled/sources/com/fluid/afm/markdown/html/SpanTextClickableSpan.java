package com.fluid.afm.markdown.html;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.utils.MDLogger;

/* JADX INFO: loaded from: classes4.dex */
public class SpanTextClickableSpan extends URLSpan {
    private static final String TAG = "SpanTextClickableSpan";
    private final ClickableTextType clickableTextType;
    private final String entityId;
    private final ElementClickEventCallback mElementClickEventCallback;
    private final String url;

    public enum ClickableTextType {
        TYPE_POI,
        TYPE_RELATED_ENTITY
    }

    public SpanTextClickableSpan(ClickableTextType clickableTextType, String str, String str2, ElementClickEventCallback elementClickEventCallback) {
        super(str);
        this.clickableTextType = clickableTextType;
        this.url = str;
        this.entityId = str2;
        this.mElementClickEventCallback = elementClickEventCallback;
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        textPaint.setColor(textPaint.linkColor);
        textPaint.setUnderlineText(false);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(@NonNull View view) {
        MDLogger.m55712d(TAG, "onClick...type:" + this.clickableTextType + ",entityId=" + this.entityId + ",url=" + this.url);
        ElementClickEventCallback elementClickEventCallback = this.mElementClickEventCallback;
        if (elementClickEventCallback == null || !elementClickEventCallback.onTextClickableSpanClicked(view, this.url, this.entityId, this.clickableTextType)) {
            super.onClick(view);
        }
    }
}
