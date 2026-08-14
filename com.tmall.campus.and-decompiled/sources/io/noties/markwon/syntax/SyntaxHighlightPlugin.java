package io.noties.markwon.syntax;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.prism4j.Prism4j;

/* JADX INFO: loaded from: classes8.dex */
public class SyntaxHighlightPlugin extends AbstractMarkwonPlugin {
    private final String fallbackLanguage;
    private final Prism4j prism4j;
    private final Prism4jTheme theme;

    @NonNull
    public static SyntaxHighlightPlugin create(@NonNull Prism4j prism4j, @NonNull Prism4jTheme prism4jTheme) {
        return create(prism4j, prism4jTheme, null);
    }

    @NonNull
    public static SyntaxHighlightPlugin create(@NonNull Prism4j prism4j, @NonNull Prism4jTheme prism4jTheme, @Nullable String str) {
        return new SyntaxHighlightPlugin(prism4j, prism4jTheme, str);
    }

    public SyntaxHighlightPlugin(@NonNull Prism4j prism4j, @NonNull Prism4jTheme prism4jTheme, @Nullable String str) {
        this.prism4j = prism4j;
        this.theme = prism4jTheme;
        this.fallbackLanguage = str;
    }

    public static SyntaxHighlightPlugin createDefault() {
        return create(new FixPrism4j(new BaseCodeGrammar()), Prism4jThemeDefault.create(0));
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureConfiguration(@NonNull MarkwonConfiguration.Builder builder) {
        builder.syntaxHighlight(Prism4jSyntaxHighlight.create(this.prism4j, this.theme, this.fallbackLanguage));
    }
}
