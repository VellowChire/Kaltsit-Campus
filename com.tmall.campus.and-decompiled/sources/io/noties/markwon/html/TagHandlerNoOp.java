package io.noties.markwon.html;

import androidx.annotation.NonNull;
import io.noties.markwon.MarkwonVisitor;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;

/* JADX INFO: loaded from: classes8.dex */
public class TagHandlerNoOp extends TagHandler {
    private final Collection<String> tags;

    @Override // io.noties.markwon.html.TagHandler
    public void handle(@NonNull MarkwonVisitor markwonVisitor, @NonNull MarkwonHtmlRenderer markwonHtmlRenderer, @NonNull HtmlTag htmlTag) {
    }

    @NonNull
    public static TagHandlerNoOp create(@NonNull String str) {
        return new TagHandlerNoOp(Collections.singleton(str));
    }

    @NonNull
    public static TagHandlerNoOp create(@NonNull String... strArr) {
        return new TagHandlerNoOp(Arrays.asList(strArr));
    }

    public TagHandlerNoOp(Collection<String> collection) {
        this.tags = collection;
    }

    @Override // io.noties.markwon.html.TagHandler
    @NonNull
    public Collection<String> supportedTags() {
        return this.tags;
    }
}
