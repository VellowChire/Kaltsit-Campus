package io.noties.prism4j.languages;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.prism4j.GrammarUtils;
import io.noties.prism4j.Prism4j;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_kotlin {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        Prism4j.Grammar grammarExtend = GrammarUtils.extend(GrammarUtils.require(prism4j, "clike"), "kotlin", new GrammarUtils.TokenFilter() { // from class: io.noties.prism4j.languages.Prism_kotlin.1
            @Override // io.noties.prism4j.GrammarUtils.TokenFilter
            public boolean test(@NotNull Prism4j.Token token) {
                return !"class-name".equals(token.name());
            }
        }, Prism4j.token("keyword", Prism4j.pattern(Pattern.compile("(^|[^.])\\b(?:abstract|actual|annotation|as|break|by|catch|class|companion|const|constructor|continue|crossinline|data|do|dynamic|else|enum|expect|external|final|finally|for|fun|get|if|import|in|infix|init|inline|inner|interface|internal|is|lateinit|noinline|null|object|open|operator|out|override|package|private|protected|public|reified|return|sealed|set|super|suspend|tailrec|this|throw|to|try|typealias|val|var|vararg|when|where|while)\\b"), true)), Prism4j.token(AtomString.ATOM_function, Prism4j.pattern(Pattern.compile("\\w+(?=\\s*\\()")), Prism4j.pattern(Pattern.compile("(\\.)\\w+(?=\\s*\\{)"), true)), Prism4j.token("number", Prism4j.pattern(Pattern.compile("\\b(?:0[xX][\\da-fA-F]+(?:_[\\da-fA-F]+)*|0[bB][01]+(?:_[01]+)*|\\d+(?:_\\d+)*(?:\\.\\d+(?:_\\d+)*)?(?:[eE][+-]?\\d+(?:_\\d+)*)?[fFL]?)\\b"))), Prism4j.token(ProtocolConst.KEY_OPERATOR, Prism4j.pattern(Pattern.compile("\\+[+=]?|-[-=>]?|==?=?|!(?:!|==?)?|[\\/*%<>]=?|[?:]:?|\\.\\.|&&|\\|\\||\\b(?:and|inv|or|shl|shr|ushr|xor)\\b"))));
        GrammarUtils.insertBeforeToken(grammarExtend, "string", Prism4j.token("raw-string", Prism4j.pattern(Pattern.compile("(\"\"\"|''')[\\s\\S]*?\\1"), false, false, "string")));
        GrammarUtils.insertBeforeToken(grammarExtend, "keyword", Prism4j.token("annotation", Prism4j.pattern(Pattern.compile("\\B@(?:\\w+:)?(?:[A-Z]\\w*|\\[[^\\]]+\\])"), false, false, "builtin")));
        GrammarUtils.insertBeforeToken(grammarExtend, AtomString.ATOM_function, Prism4j.token("label", Prism4j.pattern(Pattern.compile("\\w+@|@\\w+"), false, false, AtomString.ATOM_symbol)));
        ArrayList arrayList = new ArrayList(grammarExtend.tokens().size() + 1);
        arrayList.add(Prism4j.token("delimiter", Prism4j.pattern(Pattern.compile("^\\$\\{|\\}$"), false, false, "variable")));
        arrayList.addAll(grammarExtend.tokens());
        Prism4j.Grammar grammar = Prism4j.grammar("inside", Prism4j.token("interpolation", Prism4j.pattern(Pattern.compile("\\$\\{[^}]+\\}"), false, false, null, Prism4j.grammar("inside", arrayList)), Prism4j.pattern(Pattern.compile("\\$\\w+"), false, false, "variable")));
        Prism4j.Token tokenFindToken = GrammarUtils.findToken(grammarExtend, "string");
        Prism4j.Token tokenFindToken2 = GrammarUtils.findToken(grammarExtend, "raw-string");
        if (tokenFindToken != null && tokenFindToken2 != null) {
            Prism4j.Pattern pattern = tokenFindToken.patterns().get(0);
            Prism4j.Pattern pattern2 = tokenFindToken2.patterns().get(0);
            tokenFindToken.patterns().add(Prism4j.pattern(pattern.regex(), pattern.lookbehind(), pattern.greedy(), pattern.alias(), grammar));
            tokenFindToken2.patterns().add(Prism4j.pattern(pattern2.regex(), pattern2.lookbehind(), pattern2.greedy(), pattern2.alias(), grammar));
            tokenFindToken.patterns().remove(0);
            tokenFindToken2.patterns().remove(0);
            return grammarExtend;
        }
        throw new RuntimeException("Unexpected state, cannot find `string` and/or `raw-string` tokens inside kotlin grammar");
    }
}
