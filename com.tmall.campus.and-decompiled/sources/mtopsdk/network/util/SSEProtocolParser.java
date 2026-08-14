package mtopsdk.network.util;

import android.util.Pair;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes8.dex */
public class SSEProtocolParser {
    private static final String[] sseProtocols = {ResponseProtocolType.f78465ID, ResponseProtocolType.EVENT, ResponseProtocolType.DATA, ResponseProtocolType.COMMENT, ResponseProtocolType.RETRY};

    public static boolean equals(byte[] bArr, byte[] bArr2, int i, int i2) {
        if (bArr == null && bArr2 == null) {
            return true;
        }
        if (bArr == null || bArr2 == null || bArr.length != i2) {
            return false;
        }
        for (int i3 = 0; i3 < bArr.length; i3++) {
            if (bArr[i3] != bArr2[i3 + i]) {
                return false;
            }
        }
        return true;
    }

    public static Pair<String, Pair<Integer, Integer>> getParsedData(byte[] bArr, Pair<Integer, Integer> pair) {
        Pair<String, Pair<Integer, Integer>> sSEProtocol = parseSSEProtocol(bArr, pair);
        if (sSEProtocol == null || sSEProtocol.second == null) {
            return null;
        }
        return sSEProtocol;
    }

    private static Pair<String, Pair<Integer, Integer>> parseSSEProtocol(byte[] bArr, Pair<Integer, Integer> pair) {
        for (String str : sseProtocols) {
            byte[] bytes = str.getBytes();
            if (((Integer) pair.second).intValue() >= bytes.length) {
                int i = 0;
                for (int i2 = 0; i2 < bytes.length && bArr[((Integer) pair.first).intValue() + i2] == bytes[i2]; i2++) {
                    i++;
                }
                if (i == str.length()) {
                    return new Pair<>(str, new Pair(Integer.valueOf(((Integer) pair.first).intValue() + bytes.length), Integer.valueOf(((Integer) pair.second).intValue() - bytes.length)));
                }
            }
        }
        return null;
    }

    public static int findNewlineIndex(byte[] bArr, int i, int i2) {
        int i3;
        if (bArr != null && bArr.length != 0 && i <= i2 && i2 <= bArr.length) {
            for (int iMax = Math.max(i, 0); iMax < i2; iMax++) {
                if (bArr[iMax] == 10 && (i3 = iMax + 1) < i2 && bArr[i3] == 10) {
                    return iMax;
                }
            }
        }
        return -1;
    }

    public static List<Pair<Integer, Integer>> splitLines(byte[] bArr, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        if (bArr != null && bArr.length != 0) {
            int i3 = 0;
            while (i3 < i2) {
                int iIndexOf = indexOf(bArr, i, i2, i3, '\n');
                if (iIndexOf == -1) {
                    iIndexOf = i2;
                }
                arrayList.add(new Pair(Integer.valueOf(i3), Integer.valueOf(iIndexOf - i3)));
                i3 = iIndexOf + 1;
            }
        }
        return arrayList;
    }

    public static int indexOf(byte[] bArr, int i, int i2, int i3, char c) {
        for (int i4 = i3 + i; i4 < i + i2; i4++) {
            if (bArr[i4] == c) {
                TBSdkLog.m86610e("mtopsdk.SSEProtocolParser", "[------indexOf] index = " + i4);
                return i4;
            }
        }
        return -1;
    }

    public static class ParserContext {
        public int chunkIndex = -1;
        public ParserToken currentToken = null;
        public int currentCursor = 0;

        /* JADX INFO: renamed from: br */
        public boolean f78466br = false;
        int currentLineStart = 0;
        public Map<String, ParserToken> tokens = new LinkedHashMap();

        public void reset() {
            this.chunkIndex = -1;
            this.currentToken = null;
            this.currentCursor = 0;
            this.currentLineStart = 0;
            this.tokens.clear();
        }
    }

    public static class ParserToken {
        public int length;
        public String name;
        public int offset;

        public ParserToken(String str, int i) {
            this.name = str;
            this.offset = i;
        }
    }

    public static void sseStreamParser(byte[] bArr, int i, int i2, ParserContext parserContext) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (bArr == null || bArr.length == 0 || i2 <= 0 || (i3 = i2 + i) > bArr.length) {
            return;
        }
        int i9 = i3 - 1;
        int i10 = parserContext.currentLineStart;
        while (i <= i9) {
            byte b = bArr[i];
            if (b != 10) {
                if (i == i9) {
                    parserContext.f78466br = false;
                }
                if (i == i10) {
                    parserContext.currentLineStart = i;
                    if (b == 105 && (i8 = i + 3) <= i9 && bArr[i + 1] == 100 && bArr[i + 2] == 58 && bArr[i8] == 32) {
                        i += 4;
                        ParserToken parserToken = new ParserToken(ResponseProtocolType.f78465ID, i);
                        parserContext.currentToken = parserToken;
                        parserContext.tokens.put(parserToken.name, parserToken);
                    } else if (b == 101 && (i7 = i + 6) <= i9 && bArr[i + 1] == 118 && bArr[i + 2] == 101 && bArr[i + 3] == 110 && bArr[i + 4] == 116 && bArr[i + 5] == 58 && bArr[i7] == 32) {
                        i += 7;
                        ParserToken parserToken2 = new ParserToken(ResponseProtocolType.EVENT, i);
                        parserContext.currentToken = parserToken2;
                        parserContext.tokens.put(parserToken2.name, parserToken2);
                    } else if (b == 100 && (i6 = i + 5) <= i9 && bArr[i + 1] == 97 && bArr[i + 2] == 116 && bArr[i + 3] == 97 && bArr[i + 4] == 58 && bArr[i6] == 32) {
                        i += 6;
                        ParserToken parserToken3 = new ParserToken(ResponseProtocolType.DATA, i);
                        parserContext.currentToken = parserToken3;
                        parserContext.tokens.put(parserToken3.name, parserToken3);
                    } else if (b == 114 && (i5 = i + 5) <= i9 && bArr[i + 1] == 101 && bArr[i + 2] == 116 && bArr[i + 3] == 114 && bArr[i + 4] == 121 && bArr[i5] == 32) {
                        i += 6;
                        ParserToken parserToken4 = new ParserToken(ResponseProtocolType.RETRY, i);
                        parserContext.currentToken = parserToken4;
                        parserContext.tokens.put(parserToken4.name, parserToken4);
                    } else if (b == 58 && (i4 = i + 1) <= i9 && bArr[i4] == 32) {
                        i += 2;
                        ParserToken parserToken5 = new ParserToken(ResponseProtocolType.COMMENT, i);
                        parserContext.currentToken = parserToken5;
                        parserContext.tokens.put(parserToken5.name, parserToken5);
                    }
                }
                i++;
            } else {
                if (i == i9) {
                    parserContext.currentCursor = i;
                    parserContext.f78466br = true;
                    return;
                }
                i10 = i + 1;
                if (bArr[i10] == 10) {
                    parserContext.chunkIndex = i;
                    parserContext.currentCursor = i;
                    ParserToken parserToken6 = parserContext.currentToken;
                    parserToken6.length = i - parserToken6.offset;
                    parserContext.tokens.put(parserToken6.name, parserToken6);
                    return;
                }
                ParserToken parserToken7 = parserContext.currentToken;
                parserToken7.length = i - parserToken7.offset;
                parserContext.tokens.put(parserToken7.name, parserToken7);
                i = i10;
            }
        }
        parserContext.currentCursor = i;
        parserContext.chunkIndex = -1;
    }
}
