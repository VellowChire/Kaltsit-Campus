package io.noties.markwon.html.tag;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;
import io.noties.markwon.core.CoreProps;
import io.noties.markwon.html.HtmlTag;
import java.util.Arrays;
import java.util.Collection;
import org.commonmark.node.Heading;

/* JADX INFO: loaded from: classes8.dex */
public class HeadingHandler extends SimpleTagHandler {
    @Override // io.noties.markwon.html.tag.SimpleTagHandler
    @Nullable
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull HtmlTag htmlTag) {
        int i;
        SpanFactory spanFactory = markwonConfiguration.spansFactory().get(Heading.class);
        if (spanFactory == null) {
            return null;
        }
        try {
            i = Integer.parseInt(htmlTag.name().substring(1));
        } catch (NumberFormatException e) {
            e.printStackTrace();
            i = 0;
        }
        if (i < 1 || i > 6) {
            return null;
        }
        CoreProps.HEADING_LEVEL.set(renderProps, Integer.valueOf(i));
        return spanFactory.getSpans(markwonConfiguration, renderProps);
    }

    @Override // io.noties.markwon.html.tag.SimpleTagHandler, io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Arrays.asList(AtomString.ATOM_EXT_h1, AtomString.ATOM_EXT_h2, AtomString.ATOM_EXT_h3, AtomString.ATOM_EXT_h4, "h5", AtomString.ATOM_EXT_h6);
    }
}
