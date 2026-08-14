package io.noties.prism4j;

import io.noties.prism4j.Prism4j;
import java.util.List;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class TokenImpl implements Prism4j.Token {
    private final String name;
    private final List<Prism4j.Pattern> patterns;

    public TokenImpl(@NotNull String str, @NotNull List<Prism4j.Pattern> list) {
        this.name = str;
        this.patterns = list;
    }

    @Override // io.noties.prism4j.Prism4j.Token
    @NotNull
    public String name() {
        return this.name;
    }

    @Override // io.noties.prism4j.Prism4j.Token
    @NotNull
    public List<Prism4j.Pattern> patterns() {
        return this.patterns;
    }

    public String toString() {
        return ToString.toString(this);
    }
}
