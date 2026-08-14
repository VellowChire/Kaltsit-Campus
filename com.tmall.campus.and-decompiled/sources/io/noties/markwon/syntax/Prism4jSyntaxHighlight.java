package io.noties.markwon.syntax;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.prism4j.Prism4j;

/* JADX INFO: loaded from: classes8.dex */
public class Prism4jSyntaxHighlight implements SyntaxHighlight {
    private final String fallback;
    private final Prism4j prism4j;
    private final Prism4jTheme theme;

    @NonNull
    public CharSequence highlightNoLanguageInfo(@NonNull String str) {
        return str;
    }

    @NonNull
    public static Prism4jSyntaxHighlight create(@NonNull Prism4j prism4j, @NonNull Prism4jTheme prism4jTheme) {
        return new Prism4jSyntaxHighlight(prism4j, prism4jTheme, null);
    }

    @NonNull
    public static Prism4jSyntaxHighlight create(@NonNull Prism4j prism4j, @NonNull Prism4jTheme prism4jTheme, @Nullable String str) {
        return new Prism4jSyntaxHighlight(prism4j, prism4jTheme, str);
    }

    public Prism4jSyntaxHighlight(@NonNull Prism4j prism4j, @NonNull Prism4jTheme prism4jTheme, @Nullable String str) {
        this.prism4j = prism4j;
        this.theme = prism4jTheme;
        this.fallback = str;
    }

    @Override // io.noties.markwon.syntax.SyntaxHighlight
    @NonNull
    public CharSequence highlight(@Nullable String str, @NonNull String str2, StringBuilder sb) {
        if (str2.isEmpty()) {
            return str2;
        }
        if (str == null) {
            return highlightNoLanguageInfo(str2);
        }
        return highlightWithLanguageInfo(str, str2, sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.CharSequence] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.CharSequence] */
    @NonNull
    public CharSequence highlightWithLanguageInfo(@NonNull String str, @NonNull String str2, StringBuilder sb) {
        Prism4j.Grammar grammar = this.prism4j.grammar(str);
        if (grammar == null && !TextUtils.isEmpty(this.fallback)) {
            str = this.fallback;
            grammar = this.prism4j.grammar(str);
        }
        if (grammar != null) {
            str2 = highlight(str, grammar, (String) str2);
        }
        sb.append(str);
        return str2;
    }

    @NonNull
    public CharSequence highlight(@NonNull String str, @NonNull Prism4j.Grammar grammar, @NonNull String str2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        new Prism4jSyntaxVisitor(str, this.theme, spannableStringBuilder).visit(this.prism4j.tokenize(str2, grammar));
        return spannableStringBuilder;
    }

    @NonNull
    public Prism4j prism4j() {
        return this.prism4j;
    }

    @NonNull
    public Prism4jTheme theme() {
        return this.theme;
    }

    @Nullable
    public String fallback() {
        return this.fallback;
    }
}
