package com.fluid.afm.markdown.span;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.LineBackgroundSpan;
import android.text.style.URLSpan;
import android.view.View;
import androidx.annotation.NonNull;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.span.IClickableSpan;
import com.fluid.afm.utils.ParseUtil;
import io.noties.markwon.RenderProps;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.core.MarkwonTheme;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class LinkClickSpan extends URLSpan implements IClickableSpan, LineBackgroundSpan {
    private final int color;
    private final String decoration;
    private final boolean isBold;
    private final String link;
    private final ElementClickEventCallback linkClickCallback;
    private int mBottom;
    private int mTop;
    private final MarkwonTheme theme;

    public LinkClickSpan(String str, RenderProps renderProps, MarkwonTheme markwonTheme, ElementClickEventCallback elementClickEventCallback) {
        super(str);
        this.mTop = -1;
        this.theme = markwonTheme;
        this.link = str;
        this.linkClickCallback = elementClickEventCallback;
        this.color = ParseUtil.parseColor(CoreProps.COLOR.get(renderProps), 0).intValue();
        this.isBold = TextUtils.equals("bold", CoreProps.FONT_WEIGHT.get(renderProps));
        this.decoration = CoreProps.LINK_TEXT_DECORATION.get(renderProps);
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        if (this.linkClickCallback != null) {
            HashMap map = new HashMap(2);
            map.put("link", this.link);
            map.put("source", "link");
            if (this.linkClickCallback.onLinkClicked(map)) {
                return;
            }
        }
        super.onClick(view);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(@NonNull TextPaint textPaint) {
        textPaint.bgColor = 0;
        this.theme.applyLinkStyle(textPaint, this.color, this.isBold, this.decoration);
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public String getUrl() {
        return this.link;
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public String getType() {
        return "link";
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public int getTop() {
        return this.mTop;
    }

    @Override // com.fluid.afm.span.IClickableSpan
    public int getBottom() {
        return this.mBottom;
    }

    @Override // android.text.style.LineBackgroundSpan
    public void drawBackground(@NonNull Canvas canvas, @NonNull Paint paint, int i, int i2, int i3, int i4, int i5, @NonNull CharSequence charSequence, int i6, int i7, int i8) {
        if (this.mTop == -1) {
            this.mTop = i3;
        }
        if (i5 > this.mBottom) {
            this.mBottom = i5;
        }
    }
}
