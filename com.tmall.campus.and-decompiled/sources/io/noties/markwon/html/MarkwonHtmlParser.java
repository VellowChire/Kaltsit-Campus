package io.noties.markwon.html;

import androidx.annotation.NonNull;
import io.noties.markwon.html.HtmlTag;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MarkwonHtmlParser {

    public interface FlushAction<T> {
        void apply(@NonNull List<T> list);
    }

    public abstract void flushBlockTags(int i, @NonNull FlushAction<HtmlTag.Block> flushAction);

    public abstract void flushInlineTags(int i, @NonNull FlushAction<HtmlTag.Inline> flushAction);

    public abstract <T extends Appendable & CharSequence> void processFragment(@NonNull T t, @NonNull String str);

    public abstract void reset();
}
