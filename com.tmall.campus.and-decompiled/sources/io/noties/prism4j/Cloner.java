package io.noties.prism4j;

import io.noties.prism4j.Prism4j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
abstract class Cloner {
    @NotNull
    public abstract Prism4j.Grammar clone(@NotNull Prism4j.Grammar grammar);

    @NotNull
    public abstract Prism4j.Pattern clone(@NotNull Prism4j.Pattern pattern);

    @NotNull
    public abstract Prism4j.Token clone(@NotNull Prism4j.Token token);

    @NotNull
    public static Cloner create() {
        return new Impl();
    }

    public static class Impl extends Cloner {

        public interface Context {
            @Nullable
            Prism4j.Grammar grammar(@NotNull Prism4j.Grammar grammar);

            @Nullable
            Prism4j.Pattern pattern(@NotNull Prism4j.Pattern pattern);

            void save(@NotNull Prism4j.Grammar grammar, @NotNull Prism4j.Grammar grammar2);

            void save(@NotNull Prism4j.Pattern pattern, @NotNull Prism4j.Pattern pattern2);

            void save(@NotNull Prism4j.Token token, @NotNull Prism4j.Token token2);

            @Nullable
            Prism4j.Token token(@NotNull Prism4j.Token token);
        }

        @Override // io.noties.prism4j.Cloner
        @NotNull
        public Prism4j.Grammar clone(@NotNull Prism4j.Grammar grammar) {
            return clone(new ContextImpl(), grammar);
        }

        @Override // io.noties.prism4j.Cloner
        @NotNull
        public Prism4j.Token clone(@NotNull Prism4j.Token token) {
            return clone(new ContextImpl(), token);
        }

        @Override // io.noties.prism4j.Cloner
        @NotNull
        public Prism4j.Pattern clone(@NotNull Prism4j.Pattern pattern) {
            return clone(new ContextImpl(), pattern);
        }

        @NotNull
        private Prism4j.Grammar clone(@NotNull Context context, @NotNull Prism4j.Grammar grammar) {
            Prism4j.Grammar grammar2 = context.grammar(grammar);
            if (grammar2 != null) {
                return grammar2;
            }
            List<Prism4j.Token> list = grammar.tokens();
            ArrayList arrayList = new ArrayList(list.size());
            GrammarImpl grammarImpl = new GrammarImpl(grammar.name(), arrayList);
            context.save(grammar, grammarImpl);
            Iterator<Prism4j.Token> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(clone(context, it.next()));
            }
            return grammarImpl;
        }

        @NotNull
        private Prism4j.Token clone(@NotNull Context context, @NotNull Prism4j.Token token) {
            Prism4j.Token token2 = context.token(token);
            if (token2 != null) {
                return token2;
            }
            List<Prism4j.Pattern> listPatterns = token.patterns();
            ArrayList arrayList = new ArrayList(listPatterns.size());
            TokenImpl tokenImpl = new TokenImpl(token.name(), arrayList);
            context.save(token, tokenImpl);
            Iterator<Prism4j.Pattern> it = listPatterns.iterator();
            while (it.hasNext()) {
                arrayList.add(clone(context, it.next()));
            }
            return tokenImpl;
        }

        @NotNull
        private Prism4j.Pattern clone(@NotNull Context context, @NotNull Prism4j.Pattern pattern) {
            Prism4j.Pattern pattern2 = context.pattern(pattern);
            if (pattern2 != null) {
                return pattern2;
            }
            Prism4j.Grammar grammarInside = pattern.inside();
            PatternImpl patternImpl = new PatternImpl(pattern.regex(), pattern.lookbehind(), pattern.greedy(), pattern.alias(), grammarInside != null ? clone(context, grammarInside) : null);
            context.save(pattern, patternImpl);
            return patternImpl;
        }

        public static class ContextImpl implements Context {
            private final Map<Integer, Object> cache;

            private ContextImpl() {
                this.cache = new HashMap(3);
            }

            @Override // io.noties.prism4j.Cloner.Impl.Context
            @Nullable
            public Prism4j.Grammar grammar(@NotNull Prism4j.Grammar grammar) {
                return (Prism4j.Grammar) this.cache.get(Integer.valueOf(key(grammar)));
            }

            @Override // io.noties.prism4j.Cloner.Impl.Context
            @Nullable
            public Prism4j.Token token(@NotNull Prism4j.Token token) {
                return (Prism4j.Token) this.cache.get(Integer.valueOf(key(token)));
            }

            @Override // io.noties.prism4j.Cloner.Impl.Context
            @Nullable
            public Prism4j.Pattern pattern(@NotNull Prism4j.Pattern pattern) {
                return (Prism4j.Pattern) this.cache.get(Integer.valueOf(key(pattern)));
            }

            @Override // io.noties.prism4j.Cloner.Impl.Context
            public void save(@NotNull Prism4j.Grammar grammar, @NotNull Prism4j.Grammar grammar2) {
                this.cache.put(Integer.valueOf(key(grammar)), grammar2);
            }

            @Override // io.noties.prism4j.Cloner.Impl.Context
            public void save(@NotNull Prism4j.Token token, @NotNull Prism4j.Token token2) {
                this.cache.put(Integer.valueOf(key(token)), token2);
            }

            @Override // io.noties.prism4j.Cloner.Impl.Context
            public void save(@NotNull Prism4j.Pattern pattern, @NotNull Prism4j.Pattern pattern2) {
                this.cache.put(Integer.valueOf(key(pattern)), pattern2);
            }

            private static int key(@NotNull Object obj) {
                return System.identityHashCode(obj);
            }
        }
    }
}
