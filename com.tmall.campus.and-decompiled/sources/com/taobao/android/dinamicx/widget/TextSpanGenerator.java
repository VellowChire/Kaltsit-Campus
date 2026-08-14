package com.taobao.android.dinamicx.widget;

import android.graphics.Color;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public class TextSpanGenerator implements XQRichTextView.SpanGenerator {
    private static final String STYLE = "style";
    private static final String S_BOLD = "bold";
    private static final String S_COLOR = "color";
    private static final String S_ITALIC = "italic";
    private static final String S_SIZE = "size";
    private static final String S_STRIKE_THROUGH = "strikeThrough";
    private static final String S_TAILENDENT = "tailIndent";

    @Override // com.taobao.android.dinamicx.widget.XQRichTextView.SpanGenerator
    public XQRichTextView.Span generateStyleSpan(XQRichTextView xQRichTextView, JSONObject jSONObject, String str, String str2, boolean z) {
        XQRichTextView.Span span = new XQRichTextView.Span();
        int length = str.length() - str2.length();
        span.start = length;
        span.end = length + str2.length();
        Object sizeSpan = getSizeSpan(xQRichTextView, jSONObject, z);
        if (sizeSpan != null) {
            span.spans.add(sizeSpan);
        }
        Object colorSpan = getColorSpan(xQRichTextView, jSONObject);
        if (colorSpan != null) {
            span.spans.add(colorSpan);
        }
        Object boldSpan = getBoldSpan(xQRichTextView, jSONObject);
        if (boldSpan != null) {
            span.spans.add(boldSpan);
        }
        Object italicSpan = getItalicSpan(xQRichTextView, jSONObject);
        if (italicSpan != null) {
            span.spans.add(italicSpan);
        }
        Object strikeThroughSpan = getStrikeThroughSpan(jSONObject);
        if (strikeThroughSpan != null) {
            span.spans.add(strikeThroughSpan);
        }
        if (span.spans.size() > 0) {
            return span;
        }
        return null;
    }

    private Object getColorSpan(XQRichTextView xQRichTextView, JSONObject jSONObject) {
        int textColor = xQRichTextView != null ? xQRichTextView.getTextColor() : -16777216;
        if (jSONObject != null) {
            try {
                textColor = parseColor(jSONObject.getString("color"), textColor);
            } catch (Throwable unused) {
            }
        }
        return new ForegroundColorSpan(textColor);
    }

    private Object getSizeSpan(XQRichTextView xQRichTextView, JSONObject jSONObject, boolean z) {
        boolean z2;
        int iDip2px;
        float textSize = xQRichTextView != null ? xQRichTextView.getTextSize() : 0.0f;
        int i = 0;
        if (jSONObject != null) {
            try {
                textSize = Float.parseFloat(jSONObject.getString("size"));
                z2 = true;
            } catch (Throwable unused) {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        int i2 = (int) textSize;
        if (z) {
            iDip2px = DXScreenTool.ap2px(xQRichTextView.getEngine(), xQRichTextView.getDXRuntimeContext().getContext(), textSize);
        } else if (z2) {
            iDip2px = DXScreenTool.dip2px(xQRichTextView.getDXRuntimeContext().getContext(), textSize);
        } else {
            i = i2;
            return new AbsoluteSizeSpan(i);
        }
        i = iDip2px;
        return new AbsoluteSizeSpan(i);
    }

    private Object getBoldSpan(XQRichTextView xQRichTextView, JSONObject jSONObject) {
        boolean z = false;
        if (xQRichTextView != null && xQRichTextView.getTextStyle() == 1) {
            z = true;
        }
        if (jSONObject != null) {
            z = Boolean.parseBoolean(jSONObject.getString("bold"));
        }
        if (z) {
            return new StyleSpan(1);
        }
        return null;
    }

    private Object getItalicSpan(XQRichTextView xQRichTextView, JSONObject jSONObject) {
        boolean z = false;
        if (xQRichTextView != null && xQRichTextView.getTextStyle() == 2) {
            z = true;
        }
        if (jSONObject != null) {
            z = Boolean.parseBoolean(jSONObject.getString("italic"));
        }
        if (z) {
            return new StyleSpan(2);
        }
        return null;
    }

    private Object getStrikeThroughSpan(JSONObject jSONObject) {
        if (jSONObject != null && Boolean.parseBoolean(jSONObject.getString(S_STRIKE_THROUGH))) {
            return new StrikethroughSpan();
        }
        return null;
    }

    public int parseColor(String str, int i) {
        if (str == null || str.length() <= 0) {
            return i;
        }
        String lowerCase = str.toLowerCase(Locale.SIMPLIFIED_CHINESE);
        StringBuilder sb = new StringBuilder("#");
        for (int i2 = 1; i2 < 9 && i2 < lowerCase.length(); i2++) {
            char cCharAt = lowerCase.charAt(i2);
            if ((cCharAt >= '0' && cCharAt <= '9') || (cCharAt >= 'a' && cCharAt <= 'f')) {
                sb.append(cCharAt);
            }
        }
        String string = sb.toString();
        return (string.length() == 7 || string.length() == 9) ? Color.parseColor(string) : i;
    }

    public boolean getTailIndent(JSONObject jSONObject) {
        if (jSONObject != null) {
            return Boolean.parseBoolean(jSONObject.getString(S_TAILENDENT));
        }
        return false;
    }
}
