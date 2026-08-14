package io.noties.prism4j.languages;

import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.prism4j.GrammarUtils;
import io.noties.prism4j.Prism4j;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public abstract class Prism_css {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        Prism4j.Grammar grammarFindFirstInsideGrammar;
        Prism4j.Grammar grammar = Prism4j.grammar("css", Prism4j.token("comment", Prism4j.pattern(Pattern.compile("\\/\\*[\\s\\S]*?\\*\\/"))), Prism4j.token("atrule", Prism4j.pattern(Pattern.compile("@[\\w-]+?.*?(?:;|(?=\\s*\\{))", 2), false, false, null, Prism4j.grammar("inside", Prism4j.token("rule", Prism4j.pattern(Pattern.compile("@[\\w-]+")))))), Prism4j.token("url", Prism4j.pattern(Pattern.compile("url\\((?:([\"'])(?:\\\\(?:\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1|.*?)\\)", 2))), Prism4j.token("selector", Prism4j.pattern(Pattern.compile("[^{}\\s][^{};]*?(?=\\s*\\{)"))), Prism4j.token("string", Prism4j.pattern(Pattern.compile("(\"|')(?:\\\\(?:\\r\\n|[\\s\\S])|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), Prism4j.token(DXBindingXConstant.PROPERTY, Prism4j.pattern(Pattern.compile("[-_a-z\\xA0-\\uFFFF][-\\w\\xA0-\\uFFFF]*(?=\\s*:)", 2))), Prism4j.token("important", Prism4j.pattern(Pattern.compile("\\B!important\\b", 2))), Prism4j.token(AtomString.ATOM_function, Prism4j.pattern(Pattern.compile("[-a-z0-9]+(?=\\()", 2))), Prism4j.token("punctuation", Prism4j.pattern(Pattern.compile("[(){};:]"))));
        Prism4j.Grammar grammarFindFirstInsideGrammar2 = GrammarUtils.findFirstInsideGrammar(grammar.tokens().get(1));
        if (grammarFindFirstInsideGrammar2 != null) {
            for (Prism4j.Token token : grammar.tokens()) {
                if (!"atrule".equals(token.name())) {
                    grammarFindFirstInsideGrammar2.tokens().add(token);
                }
            }
        }
        Prism4j.Grammar grammar2 = prism4j.grammar("markup");
        if (grammar2 != null) {
            GrammarUtils.insertBeforeToken(grammar2, "tag", Prism4j.token("style", Prism4j.pattern(Pattern.compile("(<style[\\s\\S]*?>)[\\s\\S]*?(?=<\\/style>)", 2), true, true, "language-css", grammar)));
            Prism4j.Token tokenFindToken = GrammarUtils.findToken(grammar2, "tag");
            if (tokenFindToken != null) {
                grammarFindFirstInsideGrammar = GrammarUtils.findFirstInsideGrammar(tokenFindToken);
                if (grammarFindFirstInsideGrammar != null) {
                    grammarFindFirstInsideGrammar = GrammarUtils.clone(grammarFindFirstInsideGrammar);
                }
            } else {
                grammarFindFirstInsideGrammar = null;
            }
            GrammarUtils.insertBeforeToken(grammar2, "tag/attr-value", Prism4j.token("style-attr", Prism4j.pattern(Pattern.compile("\\s*style=(\"|')(?:\\\\[\\s\\S]|(?!\\1)[^\\\\])*\\1", 2), false, false, "language-css", Prism4j.grammar("inside", Prism4j.token("attr-name", Prism4j.pattern(Pattern.compile("^\\s*style", 2), false, false, null, grammarFindFirstInsideGrammar)), Prism4j.token("punctuation", Prism4j.pattern(Pattern.compile("^\\s*=\\s*['\"]|['\"]\\s*$"))), Prism4j.token("attr-value", Prism4j.pattern(Pattern.compile(".+", 2), false, false, null, grammar))))));
        }
        return grammar;
    }

    private Prism_css() {
    }
}
