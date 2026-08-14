package io.noties.markwon.syntax;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.android.weex_framework.common.MUSConstants;
import io.noties.prism4j.GrammarLocator;
import io.noties.prism4j.Prism4j;
import io.noties.prism4j.languages.Prism_brainfuck;
import io.noties.prism4j.languages.Prism_c;
import io.noties.prism4j.languages.Prism_clike;
import io.noties.prism4j.languages.Prism_clojure;
import io.noties.prism4j.languages.Prism_cpp;
import io.noties.prism4j.languages.Prism_csharp;
import io.noties.prism4j.languages.Prism_css;
import io.noties.prism4j.languages.Prism_css_extras;
import io.noties.prism4j.languages.Prism_dart;
import io.noties.prism4j.languages.Prism_git;
import io.noties.prism4j.languages.Prism_go;
import io.noties.prism4j.languages.Prism_groovy;
import io.noties.prism4j.languages.Prism_java;
import io.noties.prism4j.languages.Prism_javascript;
import io.noties.prism4j.languages.Prism_json;
import io.noties.prism4j.languages.Prism_kotlin;
import io.noties.prism4j.languages.Prism_latex;
import io.noties.prism4j.languages.Prism_makefile;
import io.noties.prism4j.languages.Prism_markdown;
import io.noties.prism4j.languages.Prism_markup;
import io.noties.prism4j.languages.Prism_python;
import io.noties.prism4j.languages.Prism_scala;
import io.noties.prism4j.languages.Prism_sql;
import io.noties.prism4j.languages.Prism_swift;
import io.noties.prism4j.languages.Prism_yaml;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes8.dex */
public class BaseCodeGrammar implements GrammarLocator {
    private static final Prism4j.Grammar NULL = new Prism4j.Grammar() { // from class: io.noties.markwon.syntax.BaseCodeGrammar.1
        @Override // io.noties.prism4j.Prism4j.Grammar
        @NonNull
        public String name() {
            return null;
        }

        @Override // io.noties.prism4j.Prism4j.Grammar
        @NonNull
        public List<Prism4j.Token> tokens() {
            return null;
        }
    };
    private final Map<String, Prism4j.Grammar> cache = new HashMap(3);

    @Override // io.noties.prism4j.GrammarLocator
    @Nullable
    public Prism4j.Grammar grammar(@NonNull Prism4j prism4j, @NonNull String str) {
        String strRealLanguageName = realLanguageName(str);
        Prism4j.Grammar grammar = this.cache.get(strRealLanguageName);
        if (grammar != null) {
            if (NULL == grammar) {
                return null;
            }
            return grammar;
        }
        Prism4j.Grammar grammarObtainGrammar = obtainGrammar(prism4j, strRealLanguageName);
        if (grammarObtainGrammar == null) {
            this.cache.put(strRealLanguageName, NULL);
        } else {
            this.cache.put(strRealLanguageName, grammarObtainGrammar);
            triggerModify(prism4j, strRealLanguageName);
        }
        return grammarObtainGrammar;
    }

    @NonNull
    public String realLanguageName(@NonNull String str) {
        str.hashCode();
        switch (str) {
            case "dotnet":
                return "csharp";
            case "mathml":
            case "svg":
            case "xml":
            case "html":
                return "markup";
            case "js":
                return "javascript";
            case "jsonp":
                return "json";
            default:
                return str;
        }
    }

    @Nullable
    public Prism4j.Grammar obtainGrammar(@NonNull Prism4j prism4j, @NonNull String str) {
        str.hashCode();
        switch (str) {
            case "csharp":
                return Prism_csharp.create(prism4j);
            case "groovy":
                return Prism_groovy.create(prism4j);
            case "kotlin":
                return Prism_kotlin.create(prism4j);
            case "css-extras":
                return Prism_css_extras.create(prism4j);
            case "markup":
                return Prism_markup.create(prism4j);
            case "python":
                return Prism_python.create(prism4j);
            case "brainfuck":
                return Prism_brainfuck.create(prism4j);
            case "c":
                return Prism_c.create(prism4j);
            case "go":
                return Prism_go.create(prism4j);
            case "cpp":
                return Prism_cpp.create(prism4j);
            case "css":
                return Prism_css.create(prism4j);
            case "git":
                return Prism_git.create(prism4j);
            case "sql":
                return Prism_sql.create(prism4j);
            case "dart":
                return Prism_dart.create(prism4j);
            case "java":
                return Prism_java.create(prism4j);
            case "json":
                return Prism_json.create(prism4j);
            case "yaml":
                return Prism_yaml.create(prism4j);
            case "makefile":
                return Prism_makefile.create(prism4j);
            case "clike":
                return Prism_clike.create(prism4j);
            case "latex":
                return Prism_latex.create(prism4j);
            case "scala":
                return Prism_scala.create(prism4j);
            case "swift":
                return Prism_swift.create(prism4j);
            case "javascript":
                return Prism_javascript.create(prism4j);
            case "markdown":
                return Prism_markdown.create(prism4j);
            case "clojure":
                return Prism_clojure.create(prism4j);
            default:
                return null;
        }
    }

    public void triggerModify(@NonNull Prism4j prism4j, @NonNull String str) {
        str.hashCode();
        if (str.equals("markup")) {
            prism4j.grammar("css");
            prism4j.grammar("javascript");
        } else if (str.equals("css")) {
            prism4j.grammar("css-extras");
        }
    }

    @Override // io.noties.prism4j.GrammarLocator
    @NonNull
    public Set<String> languages() {
        HashSet hashSet = new HashSet(25);
        hashSet.add("brainfuck");
        hashSet.add("c");
        hashSet.add("clike");
        hashSet.add("clojure");
        hashSet.add("cpp");
        hashSet.add("csharp");
        hashSet.add("css");
        hashSet.add("css-extras");
        hashSet.add("dart");
        hashSet.add("git");
        hashSet.add(MUSConstants.ReturnTypes.f71281GO);
        hashSet.add("groovy");
        hashSet.add(LogType.JAVA_TYPE);
        hashSet.add("javascript");
        hashSet.add("json");
        hashSet.add("kotlin");
        hashSet.add("latex");
        hashSet.add("makefile");
        hashSet.add("markdown");
        hashSet.add("markup");
        hashSet.add("python");
        hashSet.add("scala");
        hashSet.add("sql");
        hashSet.add("swift");
        hashSet.add("yaml");
        return hashSet;
    }
}
