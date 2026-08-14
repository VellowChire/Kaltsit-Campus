package io.noties.markwon.html;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.MarkwonVisitor;

/* JADX INFO: loaded from: classes8.dex */
public abstract class MarkwonHtmlRenderer {
    public abstract void render(@NonNull MarkwonVisitor markwonVisitor, @NonNull MarkwonHtmlParser markwonHtmlParser);

    @Nullable
    public abstract TagHandler tagHandler(@NonNull String str);
}
