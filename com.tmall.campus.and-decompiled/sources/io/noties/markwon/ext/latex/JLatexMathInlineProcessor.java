package io.noties.markwon.ext.latex;

import androidx.annotation.Nullable;
import io.noties.markwon.inlineparser.InlineProcessor;
import java.util.regex.Pattern;
import org.commonmark.node.Node;

/* JADX INFO: loaded from: classes8.dex */
class JLatexMathInlineProcessor extends InlineProcessor {

    /* JADX INFO: renamed from: RE */
    private static final Pattern f78213RE = Pattern.compile("(\\${2}|\\${1})([\\s\\S]+?)\\1");

    @Override // io.noties.markwon.inlineparser.InlineProcessor
    public char specialCharacter() {
        return '$';
    }

    @Override // io.noties.markwon.inlineparser.InlineProcessor
    @Nullable
    public Node parse() {
        String strMatch = match(f78213RE);
        if (strMatch == null) {
            return null;
        }
        int i = strMatch.startsWith("$$") ? 2 : 1;
        JLatexMathNode jLatexMathNode = new JLatexMathNode();
        jLatexMathNode.latex(strMatch.substring(i, strMatch.length() - i));
        return jLatexMathNode;
    }
}
