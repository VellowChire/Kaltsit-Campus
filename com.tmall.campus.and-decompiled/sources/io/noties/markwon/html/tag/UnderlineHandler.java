package io.noties.markwon.html.tag;

import android.text.style.UnderlineSpan;
import androidx.annotation.NonNull;
import com.fluid.afm.span.AntUnderlineSupportMulLinesSpan;
import com.fluid.afm.styles.UnderlineStyle;
import com.kuaishou.weapon.p887p0.C13009t;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.SpannableBuilder;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.MarkwonHtmlRenderer;
import io.noties.markwon.html.TagHandler;
import java.util.Arrays;
import java.util.Collection;

/* JADX INFO: loaded from: classes8.dex */
public class UnderlineHandler extends TagHandler {
    @Override // io.noties.markwon.html.TagHandler
    public void handle(@NonNull MarkwonVisitor markwonVisitor, @NonNull MarkwonHtmlRenderer markwonHtmlRenderer, @NonNull HtmlTag htmlTag) {
        if (htmlTag.isBlock()) {
            TagHandler.visitChildren(markwonVisitor, markwonHtmlRenderer, htmlTag.getAsBlock());
        }
        UnderlineStyle underlineStyle = markwonVisitor.configuration().theme().underlineStyle();
        if (underlineStyle != null && underlineStyle.getColor() != 0 && underlineStyle.getHeight() > 0) {
            SpannableBuilder.setSpans(markwonVisitor.builder(), new AntUnderlineSupportMulLinesSpan(underlineStyle.getColor(), underlineStyle.getHeight()), htmlTag.start(), htmlTag.end());
        } else {
            SpannableBuilder.setSpans(markwonVisitor.builder(), new UnderlineSpan(), htmlTag.start(), htmlTag.end());
        }
    }

    @Override // io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return Arrays.asList(C13009t.f54748i, "ins");
    }
}
