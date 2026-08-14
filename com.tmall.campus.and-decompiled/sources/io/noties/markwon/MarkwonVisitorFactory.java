package io.noties.markwon;

import androidx.annotation.NonNull;
import io.noties.markwon.MarkwonVisitor;

/* JADX INFO: loaded from: classes8.dex */
abstract class MarkwonVisitorFactory {
    @NonNull
    public abstract MarkwonVisitor create();

    @NonNull
    public static MarkwonVisitorFactory create(@NonNull final MarkwonVisitor.Builder builder, @NonNull final MarkwonConfiguration markwonConfiguration) {
        return new MarkwonVisitorFactory() { // from class: io.noties.markwon.MarkwonVisitorFactory.1
            @Override // io.noties.markwon.MarkwonVisitorFactory
            @NonNull
            public MarkwonVisitor create() {
                return builder.build(markwonConfiguration, new RenderPropsImpl());
            }
        };
    }
}
