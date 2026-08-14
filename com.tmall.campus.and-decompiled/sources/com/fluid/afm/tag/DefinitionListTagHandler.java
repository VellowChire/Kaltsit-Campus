package com.fluid.afm.tag;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.fluid.afm.spans.DefinitionListSpan;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.tag.SimpleTagHandler;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class DefinitionListTagHandler extends SimpleTagHandler {
    @Override // io.noties.markwon.html.tag.SimpleTagHandler
    @Nullable
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps, @NonNull HtmlTag htmlTag) {
        String strName = htmlTag.name();
        if ("dl".equals(strName)) {
            return new DefinitionListSpan();
        }
        if ("dt".equals(strName)) {
            return new DefinitionListSpan.TermSpan();
        }
        if ("dd".equals(strName)) {
            return new DefinitionListSpan.DescriptionSpan();
        }
        return null;
    }

    @Override // io.noties.markwon.html.tag.SimpleTagHandler, io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Arrays.asList("dl", "dt", "dd");
    }

    public static DefinitionListTagHandler create() {
        return new DefinitionListTagHandler();
    }
}
