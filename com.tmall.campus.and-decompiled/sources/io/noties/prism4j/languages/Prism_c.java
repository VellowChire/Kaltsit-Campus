package io.noties.prism4j.languages;

import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import io.noties.prism4j.GrammarUtils;
import io.noties.prism4j.Prism4j;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_c {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        Prism4j.Grammar grammarExtend = GrammarUtils.extend(GrammarUtils.require(prism4j, "clike"), "c", new GrammarUtils.TokenFilter() { // from class: io.noties.prism4j.languages.Prism_c.1
            @Override // io.noties.prism4j.GrammarUtils.TokenFilter
            public boolean test(@NotNull Prism4j.Token token) {
                String strName = token.name();
                return ("class-name".equals(strName) || "boolean".equals(strName)) ? false : true;
            }
        }, Prism4j.token("keyword", Prism4j.pattern(Pattern.compile("\\b(?:_Alignas|_Alignof|_Atomic|_Bool|_Complex|_Generic|_Imaginary|_Noreturn|_Static_assert|_Thread_local|asm|typeof|inline|auto|break|case|char|const|continue|default|do|double|else|enum|extern|float|for|goto|if|int|long|register|return|short|signed|sizeof|static|struct|switch|typedef|union|unsigned|void|volatile|while)\\b"))), Prism4j.token(ProtocolConst.KEY_OPERATOR, Prism4j.pattern(Pattern.compile("-[>-]?|\\+\\+?|!=?|<<?=?|>>?=?|==?|&&?|\\|\\|?|[~^%?*\\/]"))), Prism4j.token("number", Prism4j.pattern(Pattern.compile("(?:\\b0x[\\da-f]+|(?:\\b\\d+\\.?\\d*|\\B\\.\\d+)(?:e[+-]?\\d+)?)[ful]*", 2))));
        GrammarUtils.insertBeforeToken(grammarExtend, "string", Prism4j.token(BQCCameraParam.FOCUS_TYPE_MACRO, Prism4j.pattern(Pattern.compile("(^\\s*)#\\s*[a-z]+(?:[^\\r\\n\\\\]|\\\\(?:\\r\\n|[\\s\\S]))*", 10), true, false, DXBindingXConstant.PROPERTY, Prism4j.grammar("inside", Prism4j.token("string", Prism4j.pattern(Pattern.compile("(#\\s*include\\s*)(?:<.+?>|(\"|')(?:\\\\?.)+?\\2)"), true)), Prism4j.token("directive", Prism4j.pattern(Pattern.compile("(#\\s*)\\b(?:define|defined|elif|else|endif|error|ifdef|ifndef|if|import|include|line|pragma|undef|using)\\b"), true, false, "keyword"))))), Prism4j.token("constant", Prism4j.pattern(Pattern.compile("\\b(?:__FILE__|__LINE__|__DATE__|__TIME__|__TIMESTAMP__|__func__|EOF|NULL|SEEK_CUR|SEEK_END|SEEK_SET|stdin|stdout|stderr)\\b"))));
        return grammarExtend;
    }
}
