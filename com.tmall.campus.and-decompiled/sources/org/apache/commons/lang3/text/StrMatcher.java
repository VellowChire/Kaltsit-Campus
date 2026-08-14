package org.apache.commons.lang3.text;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.Arrays;
import kotlin.text.Typography;
import org.apache.commons.lang3.ArraySorter;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public abstract class StrMatcher {
    public static final StrMatcher COMMA_MATCHER = new CharMatcher(DinamicTokenizer.TokenCMA);
    public static final StrMatcher TAB_MATCHER = new CharMatcher('\t');
    public static final StrMatcher SPACE_MATCHER = new CharMatcher(' ');
    public static final StrMatcher SPLIT_MATCHER = new CharSetMatcher(" \t\n\r\f".toCharArray());
    public static final StrMatcher TRIM_MATCHER = new TrimMatcher();
    public static final StrMatcher SINGLE_QUOTE_MATCHER = new CharMatcher(DinamicTokenizer.TokenSQ);
    public static final StrMatcher DOUBLE_QUOTE_MATCHER = new CharMatcher(Typography.quote);
    public static final StrMatcher QUOTE_MATCHER = new CharSetMatcher("'\"".toCharArray());
    public static final StrMatcher NONE_MATCHER = new NoMatcher();

    public static final class NoMatcher extends StrMatcher {
        @Override // org.apache.commons.lang3.text.StrMatcher
        public int isMatch(char[] cArr, int i, int i2, int i3) {
            return 0;
        }
    }

    public abstract int isMatch(char[] cArr, int i, int i2, int i3);

    public static StrMatcher commaMatcher() {
        return COMMA_MATCHER;
    }

    public static StrMatcher tabMatcher() {
        return TAB_MATCHER;
    }

    public static StrMatcher splitMatcher() {
        return SPLIT_MATCHER;
    }

    public static StrMatcher trimMatcher() {
        return TRIM_MATCHER;
    }

    public static StrMatcher doubleQuoteMatcher() {
        return DOUBLE_QUOTE_MATCHER;
    }

    public static StrMatcher noneMatcher() {
        return NONE_MATCHER;
    }

    public int isMatch(char[] cArr, int i) {
        return isMatch(cArr, i, 0, cArr.length);
    }

    public static final class CharSetMatcher extends StrMatcher {
        public final char[] chars;

        public CharSetMatcher(char[] cArr) {
            this.chars = ArraySorter.sort((char[]) cArr.clone());
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        public int isMatch(char[] cArr, int i, int i2, int i3) {
            return Arrays.binarySearch(this.chars, cArr[i]) >= 0 ? 1 : 0;
        }
    }

    public static final class CharMatcher extends StrMatcher {

        /* JADX INFO: renamed from: ch */
        public final char f78482ch;

        public CharMatcher(char c) {
            this.f78482ch = c;
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        public int isMatch(char[] cArr, int i, int i2, int i3) {
            return this.f78482ch == cArr[i] ? 1 : 0;
        }
    }

    public static final class TrimMatcher extends StrMatcher {
        @Override // org.apache.commons.lang3.text.StrMatcher
        public int isMatch(char[] cArr, int i, int i2, int i3) {
            return cArr[i] <= ' ' ? 1 : 0;
        }
    }
}
