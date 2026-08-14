package io.noties.prism4j.languages;

import io.noties.prism4j.Prism4j;
import java.util.regex.Pattern;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public class Prism_git {
    @NotNull
    public static Prism4j.Grammar create(@NotNull Prism4j prism4j) {
        return Prism4j.grammar("git", Prism4j.token("comment", Prism4j.pattern(Pattern.compile("^#.*", 8))), Prism4j.token("deleted", Prism4j.pattern(Pattern.compile("^[-–].*", 8))), Prism4j.token("inserted", Prism4j.pattern(Pattern.compile("^\\+.*", 8))), Prism4j.token("string", Prism4j.pattern(Pattern.compile("(\"|')(?:\\\\.|(?!\\1)[^\\\\\\r\\n])*\\1", 8))), Prism4j.token("command", Prism4j.pattern(Pattern.compile("^.*\\$ git .*$", 8), false, false, null, Prism4j.grammar("inside", Prism4j.token("parameter", Prism4j.pattern(Pattern.compile("\\s--?\\w+", 8)))))), Prism4j.token("coord", Prism4j.pattern(Pattern.compile("^@@.*@@$", 8))), Prism4j.token("commit_sha1", Prism4j.pattern(Pattern.compile("^commit \\w{40}$", 8))));
    }
}
