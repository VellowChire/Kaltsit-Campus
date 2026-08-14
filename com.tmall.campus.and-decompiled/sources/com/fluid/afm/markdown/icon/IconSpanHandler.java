package com.fluid.afm.markdown.icon;

import android.widget.TextView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import io.noties.markwon.MarkwonVisitor;
import io.noties.markwon.SpannableBuilder;
import io.noties.markwon.html.HtmlTag;
import io.noties.markwon.html.MarkwonHtmlRenderer;
import io.noties.markwon.html.TagHandler;
import java.util.Collection;
import java.util.Collections;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes4.dex */
public class IconSpanHandler extends TagHandler {
    private final TextView mTextView;

    public IconSpanHandler(TextView textView) {
        this.mTextView = textView;
    }

    @Override // io.noties.markwon.html.TagHandler
    public void handle(MarkwonVisitor markwonVisitor, MarkwonHtmlRenderer markwonHtmlRenderer, HtmlTag htmlTag) {
        IconSpan iconSpan = new IconSpan(this.mTextView, htmlTag.attributes().get("src"));
        if (htmlTag.end() > htmlTag.start()) {
            SpannableBuilder.setSpans(markwonVisitor.builder(), new Object[]{iconSpan}, htmlTag.start(), htmlTag.end());
        } else {
            markwonVisitor.builder().spannableStringBuilder().insert(htmlTag.start(), (CharSequence) String.valueOf(Typography.nbsp));
            SpannableBuilder.setSpans(markwonVisitor.builder(), new Object[]{iconSpan}, htmlTag.start(), htmlTag.start() + 1);
        }
    }

    @Override // io.noties.markwon.html.TagHandler
    public Collection<String> supportedTags() {
        return Collections.singleton(RemoteMessageConst.Notification.ICON);
    }
}
