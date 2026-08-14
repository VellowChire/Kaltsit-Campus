package io.noties.prism4j.languages;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.prism4j.GrammarUtils;
import io.noties.prism4j.Prism4j;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_javascript {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        Prism4j.Grammar grammarExtend = GrammarUtils.extend(GrammarUtils.require(prism4j, "clike"), "javascript", Prism4j.token("keyword", Prism4j.pattern(Pattern.compile("\\b(?:as|async|await|break|case|catch|class|const|continue|debugger|default|delete|do|else|enum|export|extends|finally|for|from|function|get|if|implements|import|in|instanceof|interface|let|new|null|of|package|private|protected|public|return|set|static|super|switch|this|throw|try|typeof|var|void|while|with|yield)\\b"))), Prism4j.token("number", Prism4j.pattern(Pattern.compile("\\b(?:0[xX][\\dA-Fa-f]+|0[bB][01]+|0[oO][0-7]+|NaN|Infinity)\\b|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:[Ee][+-]?\\d+)?"))), Prism4j.token(AtomString.ATOM_function, Prism4j.pattern(Pattern.compile("[_$a-z\\xA0-\\uFFFF][$\\w\\xA0-\\uFFFF]*(?=\\s*\\()", 2))), Prism4j.token(ProtocolConst.KEY_OPERATOR, Prism4j.pattern(Pattern.compile("-[-=]?|\\+[+=]?|!=?=?|<<?=?|>>?>?=?|=(?:==?|>)?|&[&=]?|\\|[|=]?|\\*\\*?=?|\\/=?|~|\\^=?|%=?|\\?|\\.{3}"))));
        GrammarUtils.insertBeforeToken(grammarExtend, "keyword", Prism4j.token("regex", Prism4j.pattern(Pattern.compile("((?:^|[^$\\w\\xA0-\\uFFFF.\"'\\])\\s])\\s*)\\/(\\[[^\\]\\r\\n]+]|\\\\.|[^/\\\\\\[\\r\\n])+\\/[gimyu]{0,5}(?=\\s*($|[\\r\\n,.;})\\]]))"), true, true)), Prism4j.token("function-variable", Prism4j.pattern(Pattern.compile("[_$a-z\\xA0-\\uFFFF][$\\w\\xA0-\\uFFFF]*(?=\\s*=\\s*(?:function\\b|(?:\\([^()]*\\)|[_$a-z\\xA0-\\uFFFF][$\\w\\xA0-\\uFFFF]*)\\s*=>))", 2), false, false, AtomString.ATOM_function)), Prism4j.token("constant", Prism4j.pattern(Pattern.compile("\\b[A-Z][A-Z\\d_]*\\b"))));
        Prism4j.Token token = Prism4j.token("interpolation", new Prism4j.Pattern[0]);
        GrammarUtils.insertBeforeToken(grammarExtend, "string", Prism4j.token("template-string", Prism4j.pattern(Pattern.compile("`(?:\\\\[\\s\\S]|\\$\\{[^}]+\\}|[^\\\\`])*`"), false, true, null, Prism4j.grammar("inside", token, Prism4j.token("string", Prism4j.pattern(Pattern.compile("[\\s\\S]+")))))));
        ArrayList arrayList = new ArrayList(grammarExtend.tokens().size() + 1);
        arrayList.add(Prism4j.token("interpolation-punctuation", Prism4j.pattern(Pattern.compile("^\\$\\{|\\}$"), false, false, "punctuation")));
        arrayList.addAll(grammarExtend.tokens());
        token.patterns().add(Prism4j.pattern(Pattern.compile("\\$\\{[^}]+\\}"), false, false, null, Prism4j.grammar("inside", arrayList)));
        Prism4j.Grammar grammar = prism4j.grammar("markup");
        if (grammar != null) {
            GrammarUtils.insertBeforeToken(grammar, "tag", Prism4j.token("script", Prism4j.pattern(Pattern.compile("(<script[\\s\\S]*?>)[\\s\\S]*?(?=<\\/script>)", 2), true, true, "language-javascript", grammarExtend)));
        }
        return grammarExtend;
    }
}
