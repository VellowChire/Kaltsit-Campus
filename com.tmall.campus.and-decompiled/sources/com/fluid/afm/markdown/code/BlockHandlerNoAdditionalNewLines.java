package com.fluid.afm.markdown.code;

import androidx.annotation.NonNull;
import io.noties.markwon.MarkwonVisitor;
import org.commonmark.node.Node;

/* JADX INFO: compiled from: CodeBlockPlugin.java */
/* JADX INFO: loaded from: classes4.dex */
class BlockHandlerNoAdditionalNewLines implements MarkwonVisitor.BlockHandler {
    @Override // io.noties.markwon.MarkwonVisitor.BlockHandler
    public void blockEnd(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node node) {
    }

    @Override // io.noties.markwon.MarkwonVisitor.BlockHandler
    public void blockStart(@NonNull MarkwonVisitor markwonVisitor, @NonNull Node node) {
        markwonVisitor.ensureNewLine();
    }
}
