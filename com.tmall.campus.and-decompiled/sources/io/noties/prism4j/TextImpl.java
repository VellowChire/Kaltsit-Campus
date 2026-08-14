package io.noties.prism4j;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import io.noties.prism4j.Prism4j;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class TextImpl implements Prism4j.Text {
    private final String literal;

    @Override // io.noties.prism4j.Prism4j.Node
    public final boolean isSyntax() {
        return false;
    }

    public TextImpl(@NotNull String str) {
        this.literal = str;
    }

    @Override // io.noties.prism4j.Prism4j.Node
    public int textLength() {
        return this.literal.length();
    }

    @Override // io.noties.prism4j.Prism4j.Text
    @NotNull
    public String literal() {
        return this.literal;
    }

    public String toString() {
        return "TextImpl{literal='" + this.literal + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
