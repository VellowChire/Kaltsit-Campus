package io.noties.prism4j.languages;

import com.taobao.android.weex_framework.util.AtomString;
import io.noties.prism4j.GrammarUtils;
import io.noties.prism4j.Prism4j;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_css_extras {
    @Nullable
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        Prism4j.Grammar grammar = prism4j.grammar("css");
        if (grammar != null) {
            Prism4j.Token tokenFindToken = GrammarUtils.findToken(grammar, "selector");
            if (tokenFindToken != null) {
                Prism4j.Pattern pattern = Prism4j.pattern(Pattern.compile("[^{}\\s][^{}]*(?=\\s*\\{)"), false, false, null, Prism4j.grammar("inside", Prism4j.token("pseudo-element", Prism4j.pattern(Pattern.compile(":(?:after|before|first-letter|first-line|selection)|::[-\\w]+"))), Prism4j.token("pseudo-class", Prism4j.pattern(Pattern.compile(":[-\\w]+(?:\\(.*\\))?"))), Prism4j.token(AtomString.ATOM_class, Prism4j.pattern(Pattern.compile("\\.[-:.\\w]+"))), Prism4j.token("id", Prism4j.pattern(Pattern.compile("#[-:.\\w]+"))), Prism4j.token("attribute", Prism4j.pattern(Pattern.compile("\\[[^\\]]+\\]")))));
                tokenFindToken.patterns().clear();
                tokenFindToken.patterns().add(pattern);
            }
            GrammarUtils.insertBeforeToken(grammar, AtomString.ATOM_function, Prism4j.token("hexcode", Prism4j.pattern(Pattern.compile("#[\\da-f]{3,8}", 2))), Prism4j.token("entity", Prism4j.pattern(Pattern.compile("\\\\[\\da-f]{1,8}", 2))), Prism4j.token("number", Prism4j.pattern(Pattern.compile("[\\d%.]+"))));
        }
        return null;
    }
}
