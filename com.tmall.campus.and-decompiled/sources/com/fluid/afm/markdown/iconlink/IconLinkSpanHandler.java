package com.fluid.afm.markdown.iconlink;

import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.URLSpan;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.markdown.ElementClickEventCallback;
import com.fluid.afm.utils.MDLogger;
import com.fluid.afm.utils.ParseUtil;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.SpannableBuilder;
import io.noties.markwon.html.CssInlineStyleParser;
import io.noties.markwon.html.CssProperty;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.MarkwonHtmlRenderer;
import io.noties.markwon.html.TagHandler;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class IconLinkSpanHandler extends TagHandler {
    private final TextView mTextView;
    private final ElementClickEventCallback mnClickLCallback;

    public IconLinkSpanHandler(TextView textView, @Nullable ElementClickEventCallback elementClickEventCallback) {
        this.mTextView = textView;
        this.mnClickLCallback = elementClickEventCallback;
    }

    @Override // io.noties.markwon.html.TagHandler
    public void handle(MarkwonVisitor markwonVisitor, MarkwonHtmlRenderer markwonHtmlRenderer, HtmlTag htmlTag) {
        int i;
        int i2;
        float f;
        String str = htmlTag.attributes().get("style");
        float dp = 0.0f;
        if (TextUtils.isEmpty(str)) {
            i = 0;
            i2 = 0;
            f = 0.0f;
        } else {
            int colorWithRGBA = 0;
            int colorWithRGBA2 = 0;
            for (CssProperty cssProperty : CssInlineStyleParser.create().parse(str)) {
                String strKey = cssProperty.key();
                strKey.hashCode();
                switch (strKey) {
                    case "font-size":
                        dp = ParseUtil.parseDp(this.mTextView.getContext(), cssProperty.value(), 0);
                        break;
                    case "color":
                        colorWithRGBA = ParseUtil.parseColorWithRGBA(cssProperty.value());
                        break;
                    case "background-color":
                        colorWithRGBA2 = ParseUtil.parseColorWithRGBA(cssProperty.value());
                        break;
                    default:
                        MDLogger.m55716i("unexpected CSS property: %s", cssProperty.key());
                        break;
                }
            }
            i2 = colorWithRGBA;
            f = dp;
            i = colorWithRGBA2;
        }
        String str2 = htmlTag.attributes().get("src");
        final String str3 = htmlTag.attributes().get("link");
        IconLinkSpan iconLinkSpan = new IconLinkSpan(this.mTextView, markwonVisitor.configuration().imageDestinationProcessor().process(str2), i, i2, f, str3);
        if (!TextUtils.isEmpty(str3)) {
            SpannableBuilder.setSpans(markwonVisitor.builder(), new Object[]{iconLinkSpan, new URLSpan(str3) { // from class: com.fluid.afm.markdown.iconlink.IconLinkSpanHandler.1
                @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
                public void onClick(@NonNull View view) {
                    if (IconLinkSpanHandler.this.mnClickLCallback != null) {
                        HashMap map = new HashMap(2);
                        map.put("link", str3);
                        map.put("source", ElementClickEventCallback.SOURCE_TYPE_ICON_LINK);
                        if (IconLinkSpanHandler.this.mnClickLCallback.onLinkClicked(map)) {
                            return;
                        }
                    }
                    super.onClick(view);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    textPaint.bgColor = 0;
                    textPaint.setUnderlineText(false);
                }
            }}, htmlTag.start(), htmlTag.end());
        } else {
            SpannableBuilder.setSpans(markwonVisitor.builder(), new Object[]{iconLinkSpan}, htmlTag.start(), htmlTag.end());
        }
    }

    @Override // io.noties.markwon.html.TagHandler
    public Collection<String> supportedTags() {
        return Collections.singleton(ElementClickEventCallback.SOURCE_TYPE_ICON_LINK);
    }
}
