package com.fluid.afm.inline;

import io.noties.markwon.inlineparser.InlineProcessor;
import io.noties.markwon.node.OiintNode;
import java.util.regex.Pattern;
import org.commonmark.node.Node;
import org.commonmark.node.Text;

/* JADX INFO: loaded from: classes4.dex */
public class OiintInlineProcessor extends InlineProcessor {
    private static final Pattern PATTERN = Pattern.compile("^\\$\\\\oiint\\$");

    @Override // io.noties.markwon.inlineparser.InlineProcessor
    public char specialCharacter() {
        return '$';
    }

    @Override // io.noties.markwon.inlineparser.InlineProcessor
    public Node parse() {
        Pattern pattern = PATTERN;
        String strMatch = match(pattern);
        if (strMatch == null || !pattern.matcher(strMatch).find()) {
            return null;
        }
        OiintNode oiintNode = new OiintNode();
        oiintNode.appendChild(new Text("∯"));
        return oiintNode;
    }
}
