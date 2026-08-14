package io.noties.markwon.html.tag;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.utils.MDLogger;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.html.CssInlineStyleParser;
import io.noties.markwon.html.CssProperty;
import io.noties.markwon.html.HtmlTag;
import java.util.Collection;
import java.util.Collections;
import org.commonmark.node.Link;

/* JADX INFO: loaded from: classes8.dex */
public class LinkHandler extends SimpleTagHandler {
    @Override // io.noties.markwon.html.tag.SimpleTagHandler
    @Nullable
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull HtmlTag htmlTag) {
        SpanFactory spanFactory = markwonConfiguration.spansFactory().get(Link.class);
        if (spanFactory == null) {
            return null;
        }
        String str = htmlTag.attributes().get("href");
        if (!TextUtils.isEmpty(str)) {
            CoreProps.LINK_DESTINATION.set(renderProps, str);
        }
        String str2 = htmlTag.attributes().get("style");
        if (!TextUtils.isEmpty(str2)) {
            for (CssProperty cssProperty : CssInlineStyleParser.create().parse(str2)) {
                String strKey = cssProperty.key();
                strKey.hashCode();
                switch (strKey) {
                    case "color":
                        CoreProps.COLOR.set(renderProps, cssProperty.value());
                        break;
                    case "text-decoration":
                        CoreProps.LINK_TEXT_DECORATION.set(renderProps, cssProperty.value());
                        break;
                    case "font-weight":
                        CoreProps.FONT_WEIGHT.set(renderProps, cssProperty.value());
                        break;
                    default:
                        MDLogger.m55716i("unexpected CSS property: %s", cssProperty.key());
                        break;
                }
            }
        }
        CoreProps.SOURCE.set(renderProps, htmlTag.name());
        return spanFactory.getSpans(markwonConfiguration, renderProps);
    }

    @Override // io.noties.markwon.html.tag.SimpleTagHandler, io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Collections.singleton("a");
    }
}
