package io.noties.markwon.syntax;

import androidx.annotation.NonNull;
import io.noties.prism4j.GrammarLocator;
import io.noties.prism4j.Prism4j;
import io.noties.prism4j.TextImpl;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class FixPrism4j extends Prism4j {
    public FixPrism4j(GrammarLocator grammarLocator) {
        super(grammarLocator);
    }

    @Override // io.noties.prism4j.Prism4j
    @NonNull
    public List<Prism4j.Node> tokenize(@NonNull String str, @NonNull Prism4j.Grammar grammar) {
        try {
            return super.tokenize(str, grammar);
        } catch (Throwable unused) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new TextImpl(str));
            return arrayList;
        }
    }
}
