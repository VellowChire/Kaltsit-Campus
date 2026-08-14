package io.noties.prism4j.languages;

import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import io.noties.prism4j.Prism4j;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_brainfuck {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        return Prism4j.grammar("brainfuck", Prism4j.token("pointer", Prism4j.pattern(Pattern.compile("<|>"), false, false, "keyword")), Prism4j.token("increment", Prism4j.pattern(Pattern.compile("\\+"), false, false, "inserted")), Prism4j.token("decrement", Prism4j.pattern(Pattern.compile("-"), false, false, "deleted")), Prism4j.token("branching", Prism4j.pattern(Pattern.compile("\\[|\\]"), false, false, "important")), Prism4j.token(ProtocolConst.KEY_OPERATOR, Prism4j.pattern(Pattern.compile("[.,]"))), Prism4j.token("comment", Prism4j.pattern(Pattern.compile("\\S+"))));
    }
}
