package io.noties.prism4j;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes8.dex */
public class Prism4j {
    private final GrammarLocator grammarLocator;

    public interface Grammar {
        @NotNull
        String name();

        @NotNull
        List<Token> tokens();
    }

    public interface Node {
        boolean isSyntax();

        int textLength();
    }

    public interface Pattern {
        @Nullable
        String alias();

        boolean greedy();

        @Nullable
        Grammar inside();

        boolean lookbehind();

        @NotNull
        java.util.regex.Pattern regex();
    }

    public interface Syntax extends Node {
        @Nullable
        String alias();

        @NotNull
        List<? extends Node> children();

        boolean greedy();

        @NotNull
        String matchedString();

        boolean tokenized();

        @NotNull
        String type();
    }

    public interface Text extends Node {
        @NotNull
        String literal();
    }

    public interface Token {
        @NotNull
        String name();

        @NotNull
        List<Pattern> patterns();
    }

    public interface Visitor {
        void visit(@NotNull List<? extends Node> list);
    }

    @NotNull
    public static Grammar grammar(@NotNull String str, @NotNull List<Token> list) {
        return new GrammarImpl(str, list);
    }

    @NotNull
    public static Grammar grammar(@NotNull String str, Token... tokenArr) {
        return new GrammarImpl(str, ArrayUtils.toList(tokenArr));
    }

    @NotNull
    public static Token token(@NotNull String str, @NotNull List<Pattern> list) {
        return new TokenImpl(str, list);
    }

    @NotNull
    public static Token token(@NotNull String str, Pattern... patternArr) {
        return new TokenImpl(str, ArrayUtils.toList(patternArr));
    }

    @NotNull
    public static Pattern pattern(@NotNull java.util.regex.Pattern pattern) {
        return new PatternImpl(pattern, false, false, null, null);
    }

    @NotNull
    public static Pattern pattern(@NotNull java.util.regex.Pattern pattern, boolean z) {
        return new PatternImpl(pattern, z, false, null, null);
    }

    @NotNull
    public static Pattern pattern(@NotNull java.util.regex.Pattern pattern, boolean z, boolean z2) {
        return new PatternImpl(pattern, z, z2, null, null);
    }

    @NotNull
    public static Pattern pattern(@NotNull java.util.regex.Pattern pattern, boolean z, boolean z2, @Nullable String str) {
        return new PatternImpl(pattern, z, z2, str, null);
    }

    @NotNull
    public static Pattern pattern(@NotNull java.util.regex.Pattern pattern, boolean z, boolean z2, @Nullable String str, @Nullable Grammar grammar) {
        return new PatternImpl(pattern, z, z2, str, grammar);
    }

    public Prism4j(@NotNull GrammarLocator grammarLocator) {
        this.grammarLocator = grammarLocator;
    }

    @NotNull
    public List<Node> tokenize(@NotNull String str, @NotNull Grammar grammar) {
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(new TextImpl(str));
        matchGrammar(str, arrayList, grammar, 0, 0, false, null);
        return arrayList;
    }

    @Nullable
    public Grammar grammar(@NotNull String str) {
        return this.grammarLocator.grammar(this, str);
    }

    private void matchGrammar(@NotNull String str, @NotNull List<Node> list, @NotNull Grammar grammar, int i, int i2, boolean z, @Nullable Token token) {
        Token next;
        Iterator<Token> it;
        Iterator<Pattern> it2;
        int i3;
        int i4;
        String strSubstring;
        int i5;
        int i6;
        Matcher matcher;
        boolean z2;
        int i7;
        String strGroup;
        int i8;
        int i9;
        int i10;
        List<Node> listSingletonList;
        int i11;
        int i12;
        java.util.regex.Pattern pattern;
        int i13;
        int length = str.length();
        Iterator<Token> it3 = grammar.tokens().iterator();
        while (it3.hasNext() && (next = it3.next()) != token) {
            Iterator<Pattern> it4 = next.patterns().iterator();
            while (it4.hasNext()) {
                Pattern next2 = it4.next();
                boolean zLookbehind = next2.lookbehind();
                boolean zGreedy = next2.greedy();
                java.util.regex.Pattern patternRegex = next2.regex();
                int i14 = 0;
                int i15 = i;
                int iTextLength = i2;
                int i16 = 0;
                while (i15 < list.size()) {
                    if (list.size() > length) {
                        throw new RuntimeException("Prism4j internal error. Number of entry nodes is greater that the text length.\nNodes: " + list + "\nText: " + str);
                    }
                    Node node = list.get(i15);
                    if (isSyntaxNode(node)) {
                        i12 = 1;
                        i11 = i14;
                        i3 = length;
                        it = it3;
                        it2 = it4;
                    } else {
                        String strLiteral = ((Text) node).literal();
                        if (zGreedy && i15 != list.size() - 1) {
                            Matcher matcher2 = patternRegex.matcher(str);
                            matcher2.region(iTextLength, length);
                            if (!matcher2.find()) {
                                break;
                            }
                            int iStart = matcher2.start();
                            if (zLookbehind) {
                                iStart += matcher2.group(1).length();
                            }
                            int iStart2 = matcher2.start() + matcher2.group(i14).length();
                            int size = list.size();
                            i4 = i16;
                            int iTextLength2 = iTextLength;
                            int i17 = iTextLength2;
                            int i18 = i15;
                            while (i15 < size) {
                                if (iTextLength2 >= iStart2) {
                                    if (isSyntaxNode(list.get(i15))) {
                                        break;
                                    }
                                    i13 = size;
                                    if (isGreedyNode(list.get(i15 - 1))) {
                                        break;
                                    }
                                } else {
                                    i13 = size;
                                }
                                iTextLength2 += list.get(i15).textLength();
                                if (iStart >= iTextLength2) {
                                    i18++;
                                    i17 = iTextLength2;
                                }
                                i15++;
                                size = i13;
                            }
                            if (isSyntaxNode(list.get(i18))) {
                                i15 = i18;
                                iTextLength = i17;
                                i3 = length;
                                it = it3;
                                it2 = it4;
                                i16 = i4;
                                i12 = 1;
                                i11 = 0;
                            } else {
                                i5 = -i17;
                                i6 = i15 - i18;
                                i15 = i18;
                                strSubstring = str.substring(i17, iTextLength2);
                                iTextLength = i17;
                                matcher = matcher2;
                                z2 = true;
                            }
                        } else {
                            i4 = i16;
                            strSubstring = strLiteral;
                            i5 = 0;
                            i6 = 1;
                            matcher = patternRegex.matcher(strLiteral);
                            z2 = false;
                        }
                        if (z2 || matcher.find()) {
                            if (zLookbehind) {
                                String strGroup2 = matcher.group(1);
                                int length2 = strGroup2 != null ? strGroup2.length() : 0;
                                i3 = length;
                                i7 = length2;
                            } else {
                                i3 = length;
                                i7 = i4;
                            }
                            int iStart3 = matcher.start() + i5 + i7;
                            if (i7 > 0) {
                                strGroup = matcher.group().substring(i7);
                            } else {
                                strGroup = matcher.group();
                            }
                            java.util.regex.Pattern pattern2 = patternRegex;
                            int length3 = iStart3 + strGroup.length();
                            for (int i19 = 0; i19 < i6; i19++) {
                                list.remove(i15);
                            }
                            if (iStart3 != 0) {
                                String strSubstring2 = strSubstring.substring(0, iStart3);
                                i9 = i15 + 1;
                                int length4 = iTextLength + strSubstring2.length();
                                list.add(i15, new TextImpl(strSubstring2));
                                i10 = length4;
                                i8 = i9;
                            } else {
                                i8 = i15;
                                i9 = i8;
                                i10 = iTextLength;
                            }
                            Grammar grammarInside = next2.inside();
                            boolean z3 = grammarInside != null;
                            if (z3) {
                                listSingletonList = tokenize(strGroup, grammarInside);
                            } else {
                                listSingletonList = Collections.singletonList(new TextImpl(strGroup));
                            }
                            int i20 = i8 + 1;
                            int i21 = i7;
                            i11 = 0;
                            it = it3;
                            i12 = 1;
                            String str2 = strSubstring;
                            it2 = it4;
                            int i22 = i6;
                            list.add(i8, new SyntaxImpl(next.name(), listSingletonList, next2.alias(), strGroup, zGreedy, z3));
                            if (length3 < str2.length()) {
                                list.add(i20, new TextImpl(str2.substring(length3)));
                            }
                            if (i22 != 1) {
                                pattern = pattern2;
                                matchGrammar(str, list, grammar, i9, i10, true, next);
                            } else {
                                pattern = pattern2;
                            }
                            if (z) {
                                break;
                            }
                            i15 = i9;
                            iTextLength = i10;
                            i16 = i21;
                            iTextLength += list.get(i15).textLength();
                            i15 += i12;
                            patternRegex = pattern;
                            length = i3;
                            i14 = i11;
                            it4 = it2;
                            it3 = it;
                        } else {
                            if (z) {
                                break;
                            }
                            i3 = length;
                            it = it3;
                            it2 = it4;
                            i16 = i4;
                            i12 = 1;
                            i11 = 0;
                        }
                    }
                    pattern = patternRegex;
                    iTextLength += list.get(i15).textLength();
                    i15 += i12;
                    patternRegex = pattern;
                    length = i3;
                    i14 = i11;
                    it4 = it2;
                    it3 = it;
                }
                i3 = length;
                it = it3;
                it2 = it4;
                length = i3;
                it4 = it2;
                it3 = it;
            }
        }
    }

    private static boolean isSyntaxNode(@NotNull Node node) {
        return node.isSyntax();
    }

    private static boolean isGreedyNode(@NotNull Node node) {
        return node.isSyntax() && ((Syntax) node).greedy();
    }
}
