package io.noties.markwon.syntax;

import android.text.SpannableStringBuilder;
import androidx.annotation.NonNull;
import io.noties.prism4j.AbsVisitor;
import io.noties.prism4j.Prism4j;

/* JADX INFO: loaded from: classes8.dex */
class Prism4jSyntaxVisitor extends AbsVisitor {
    private final SpannableStringBuilder builder;
    private final String language;
    private final Prism4jTheme theme;

    public Prism4jSyntaxVisitor(@NonNull String str, @NonNull Prism4jTheme prism4jTheme, @NonNull SpannableStringBuilder spannableStringBuilder) {
        this.language = str;
        this.theme = prism4jTheme;
        this.builder = spannableStringBuilder;
    }

    @Override // io.noties.prism4j.AbsVisitor
    public void visitText(@NonNull Prism4j.Text text) {
        this.builder.append((CharSequence) text.literal());
    }

    @Override // io.noties.prism4j.AbsVisitor
    public void visitSyntax(@NonNull Prism4j.Syntax syntax) {
        int length = this.builder.length();
        visit(syntax.children());
        int length2 = this.builder.length();
        if (length2 != length) {
            this.theme.apply(this.language, syntax, this.builder, length, length2);
        }
    }
}
