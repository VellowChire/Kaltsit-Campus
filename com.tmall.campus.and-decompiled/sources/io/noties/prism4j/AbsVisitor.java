package io.noties.prism4j;

import io.noties.prism4j.Prism4j;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbsVisitor implements Prism4j.Visitor {
    public abstract void visitSyntax(@NotNull Prism4j.Syntax syntax);

    public abstract void visitText(@NotNull Prism4j.Text text);

    @Override // io.noties.prism4j.Prism4j.Visitor
    public void visit(@NotNull List<? extends Prism4j.Node> list) {
        for (Prism4j.Node node : list) {
            if (node.isSyntax()) {
                visitSyntax((Prism4j.Syntax) node);
            } else {
                visitText((Prism4j.Text) node);
            }
        }
    }
}
