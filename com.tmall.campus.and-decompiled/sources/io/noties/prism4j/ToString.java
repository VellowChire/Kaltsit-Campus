package io.noties.prism4j;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import io.noties.prism4j.Prism4j;
import java.util.HashSet;
import java.util.Set;
import kotlin.text.Typography;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
abstract class ToString {

    public interface Cache {
        void markVisited(@NotNull Object obj);

        boolean visited(@NotNull Object obj);
    }

    @NotNull
    public static String toString(@NotNull Prism4j.Grammar grammar) {
        StringBuilder sb = new StringBuilder();
        toString(sb, new CacheImpl(), grammar);
        return sb.toString();
    }

    @NotNull
    public static String toString(@NotNull Prism4j.Token token) {
        StringBuilder sb = new StringBuilder();
        toString(sb, new CacheImpl(), token);
        return sb.toString();
    }

    @NotNull
    public static String toString(@NotNull Prism4j.Pattern pattern) {
        StringBuilder sb = new StringBuilder();
        toString(sb, new CacheImpl(), pattern);
        return sb.toString();
    }

    private ToString() {
    }

    private static void toString(@NotNull StringBuilder sb, @NotNull Cache cache, @NotNull Prism4j.Grammar grammar) {
        sb.append("Grammar{id=0x");
        sb.append(Integer.toHexString(System.identityHashCode(grammar)));
        sb.append(",name=\"");
        sb.append(grammar.name());
        sb.append(Typography.quote);
        if (cache.visited(grammar)) {
            sb.append(",[...]");
        } else {
            cache.markVisited(grammar);
            sb.append(",tokens=[");
            boolean z = true;
            for (Prism4j.Token token : grammar.tokens()) {
                if (z) {
                    z = false;
                } else {
                    sb.append(DinamicTokenizer.TokenCMA);
                }
                toString(sb, cache, token);
            }
            sb.append(']');
        }
        sb.append(DinamicTokenizer.TokenRBR);
    }

    private static void toString(@NotNull StringBuilder sb, @NotNull Cache cache, @NotNull Prism4j.Token token) {
        sb.append("Token{id=0x");
        sb.append(Integer.toHexString(System.identityHashCode(token)));
        sb.append(",name=\"");
        sb.append(token.name());
        sb.append(Typography.quote);
        if (cache.visited(token)) {
            sb.append(",[...]");
        } else {
            cache.markVisited(token);
            sb.append(",patterns=[");
            boolean z = true;
            for (Prism4j.Pattern pattern : token.patterns()) {
                if (z) {
                    z = false;
                } else {
                    sb.append(DinamicTokenizer.TokenCMA);
                }
                toString(sb, cache, pattern);
            }
            sb.append(']');
        }
        sb.append(DinamicTokenizer.TokenRBR);
    }

    private static void toString(@NotNull StringBuilder sb, @NotNull Cache cache, @NotNull Prism4j.Pattern pattern) {
        sb.append("Pattern{id=0x");
        sb.append(Integer.toHexString(System.identityHashCode(pattern)));
        if (cache.visited(pattern)) {
            sb.append(",[...]");
        } else {
            cache.markVisited(pattern);
            sb.append(",regex=\"");
            sb.append(pattern.regex());
            sb.append(Typography.quote);
            if (pattern.lookbehind()) {
                sb.append(",lookbehind=true");
            }
            if (pattern.greedy()) {
                sb.append(",greedy=true");
            }
            if (pattern.alias() != null) {
                sb.append(",alias=\"");
                sb.append(pattern.alias());
                sb.append(Typography.quote);
            }
            Prism4j.Grammar grammarInside = pattern.inside();
            if (grammarInside != null) {
                sb.append(",inside=");
                toString(sb, cache, grammarInside);
            }
        }
        sb.append(DinamicTokenizer.TokenRBR);
    }

    public static class CacheImpl implements Cache {
        private final Set<Integer> cache;

        private CacheImpl() {
            this.cache = new HashSet(3);
        }

        @Override // io.noties.prism4j.ToString.Cache
        public boolean visited(@NotNull Object obj) {
            return this.cache.contains(key(obj));
        }

        @Override // io.noties.prism4j.ToString.Cache
        public void markVisited(@NotNull Object obj) {
            this.cache.add(key(obj));
        }

        @NotNull
        private static Integer key(@NotNull Object obj) {
            return Integer.valueOf(System.identityHashCode(obj));
        }
    }
}
