package io.noties.prism4j;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import io.noties.prism4j.Prism4j;
import java.util.List;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class SyntaxImpl implements Prism4j.Syntax {
    private final String alias;
    private final List<? extends Prism4j.Node> children;
    private final boolean greedy;
    private final String matchedString;
    private final boolean tokenized;
    private final String type;

    @Override // io.noties.prism4j.Prism4j.Node
    public final boolean isSyntax() {
        return true;
    }

    public SyntaxImpl(@NotNull String str, @NotNull List<? extends Prism4j.Node> list, @Nullable String str2, @NotNull String str3, boolean z, boolean z2) {
        this.type = str;
        this.children = list;
        this.alias = str2;
        this.matchedString = str3;
        this.greedy = z;
        this.tokenized = z2;
    }

    @Override // io.noties.prism4j.Prism4j.Node
    public int textLength() {
        return this.matchedString.length();
    }

    @Override // io.noties.prism4j.Prism4j.Syntax
    @NotNull
    public String type() {
        return this.type;
    }

    @Override // io.noties.prism4j.Prism4j.Syntax
    @NotNull
    public List<? extends Prism4j.Node> children() {
        return this.children;
    }

    @Override // io.noties.prism4j.Prism4j.Syntax
    @Nullable
    public String alias() {
        return this.alias;
    }

    @Override // io.noties.prism4j.Prism4j.Syntax
    @NotNull
    public String matchedString() {
        return this.matchedString;
    }

    @Override // io.noties.prism4j.Prism4j.Syntax
    public boolean greedy() {
        return this.greedy;
    }

    @Override // io.noties.prism4j.Prism4j.Syntax
    public boolean tokenized() {
        return this.tokenized;
    }

    public String toString() {
        return "SyntaxImpl{type='" + this.type + DinamicTokenizer.TokenSQ + ", children=" + this.children + ", alias='" + this.alias + DinamicTokenizer.TokenSQ + ", matchedString='" + this.matchedString + DinamicTokenizer.TokenSQ + ", greedy=" + this.greedy + ", tokenized=" + this.tokenized + DinamicTokenizer.TokenRBR;
    }
}
