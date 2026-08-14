package io.noties.prism4j.languages;

import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.prism4j.GrammarUtils;
import io.noties.prism4j.Prism4j;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_scala {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        Prism4j.Grammar grammarExtend = GrammarUtils.extend(GrammarUtils.require(prism4j, LogType.JAVA_TYPE), "scala", new GrammarUtils.TokenFilter() { // from class: io.noties.prism4j.languages.Prism_scala.1
            @Override // io.noties.prism4j.GrammarUtils.TokenFilter
            public boolean test(@NotNull Prism4j.Token token) {
                String strName = token.name();
                return ("class-name".equals(strName) || AtomString.ATOM_function.equals(strName)) ? false : true;
            }
        }, Prism4j.token("keyword", Prism4j.pattern(Pattern.compile("<-|=>|\\b(?:abstract|case|catch|class|def|do|else|extends|final|finally|for|forSome|if|implicit|import|lazy|match|new|null|object|override|package|private|protected|return|sealed|self|super|this|throw|trait|try|type|val|var|while|with|yield)\\b"))), Prism4j.token("string", Prism4j.pattern(Pattern.compile("\"\"\"[\\s\\S]*?\"\"\""), false, true), Prism4j.pattern(Pattern.compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1"), false, true)), Prism4j.token("number", Prism4j.pattern(Pattern.compile("\\b0x[\\da-f]*\\.?[\\da-f]+|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e\\d+)?[dfl]?", 2))));
        grammarExtend.tokens().add(Prism4j.token(AtomString.ATOM_symbol, Prism4j.pattern(Pattern.compile("'[^\\d\\s\\\\]\\w*"))));
        GrammarUtils.insertBeforeToken(grammarExtend, "number", Prism4j.token("builtin", Prism4j.pattern(Pattern.compile("\\b(?:String|Int|Long|Short|Byte|Boolean|Double|Float|Char|Any|AnyRef|AnyVal|Unit|Nothing)\\b"))));
        return grammarExtend;
    }
}
