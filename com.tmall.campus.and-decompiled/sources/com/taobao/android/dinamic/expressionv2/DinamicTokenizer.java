package com.taobao.android.dinamic.expressionv2;

import android.util.Pair;
import com.taobao.android.dinamic.log.DinamicLog;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

/* JADX INFO: loaded from: classes6.dex */
public class DinamicTokenizer {
    public static final int MAX_CONST_LEN = 255;
    public static final int MAX_MTHNAME_LEN = 255;
    public static final int MAX_VARNAME_LEN = 255;
    public static final char TokenCMA = ',';
    public static final char TokenDLR = '@';
    public static final char TokenESC = '\\';
    public static final char TokenLBR = '{';
    public static final char TokenLPR = '(';
    public static final char TokenRBR = '}';
    public static final char TokenRPR = ')';
    public static final char TokenSEM = ';';
    public static final char TokenSQ = '\'';
    public static final int kNumTokens = 14;
    public static boolean[][] state_transition_map = {new boolean[]{false, true, false, false, false, false, true, false, false, false, false, false, false, false, true}, new boolean[]{false, false, true, false, false, false, false, false, false, false, false, false, false, false, true}, new boolean[]{false, false, true, true, false, false, false, false, false, false, false, false, false, false, true}, new boolean[]{false, true, false, false, true, false, true, false, false, false, false, true, false, false, true}, new boolean[]{false, false, false, false, true, true, false, false, false, true, false, false, false, false, true}, new boolean[]{false, false, false, false, false, true, false, false, false, true, true, false, true, true, true}, new boolean[]{false, false, false, false, false, false, false, true, true, false, false, false, false, false, true}, new boolean[]{false, false, false, false, false, false, false, true, true, false, false, false, false, false, true}, new boolean[]{false, false, false, false, false, true, false, false, false, true, true, false, false, true, true}, new boolean[]{false, true, false, false, true, false, true, false, false, false, false, true, false, false, true}, new boolean[]{false, true, false, false, false, false, true, false, false, false, false, false, false, false, true}, new boolean[]{false, true, false, false, false, false, true, false, false, false, false, false, false, false, true}, new boolean[]{false, false, false, false, false, true, false, false, false, true, false, false, false, true, true}, new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, false}, new boolean[]{false, false, false, false, false, false, false, false, false, false, false, false, false, false, true}};
    public static char[] method_name_map = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
    public static char[] var_name_map = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 1, 0, 1, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

    /* JADX WARN: Removed duplicated region for block: B:45:0x00a4 A[PHI: r18
  0x00a4: PHI (r18v1 char[]) = 
  (r18v0 char[])
  (r18v0 char[])
  (r18v2 char[])
  (r18v3 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
  (r18v5 char[])
 binds: [B:91:0x01eb, B:95:0x01f9, B:88:0x01cb, B:85:0x01b3, B:82:0x01a6, B:74:0x0171, B:76:0x0177, B:78:0x017f, B:65:0x0137, B:69:0x0145, B:56:0x0100, B:60:0x010e, B:50:0x00cf, B:47:0x00b0, B:43:0x009c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<List, List> tokensWithExpr2(String str) {
        char[] cArr;
        if (str == null || str.isEmpty()) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c = charArray[0];
        if (c != '@' && c != '\'') {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        StringBuffer stringBuffer2 = new StringBuffer();
        StringBuffer stringBuffer3 = new StringBuffer();
        Stack stack = new Stack();
        int i = 0;
        char c2 = 0;
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            char c3 = 1;
            if (i < length && c2 != 14) {
                if (z) {
                    cArr = charArray;
                    z = false;
                } else {
                    char c4 = charArray[i];
                    if (c4 == ',') {
                        cArr = charArray;
                        boolean[] zArr = state_transition_map[c2];
                        c2 = '\t';
                        if (zArr[9]) {
                            if (stringBuffer2.length() > 0) {
                                if (stringBuffer2.length() <= 255) {
                                    arrayList.add(4);
                                    arrayList2.add(stringBuffer2.toString());
                                    stringBuffer2 = new StringBuffer();
                                }
                                c2 = 14;
                            }
                            arrayList.add(9);
                            arrayList2.add(TextNode.PADDING_TEXT);
                        }
                    } else if (c4 == ';') {
                        cArr = charArray;
                        if (state_transition_map[c2][10]) {
                            arrayList.add(10);
                            arrayList2.add(TextNode.PADDING_TEXT);
                            stack.push(10);
                            c2 = '\n';
                        }
                    } else if (c4 != '@') {
                        cArr = charArray;
                        if (c4 != '\\') {
                            c3 = 2;
                            if (c4 != '{') {
                                if (c4 == '}') {
                                    boolean[] zArr2 = state_transition_map[c2];
                                    c2 = 5;
                                    if (zArr2[5]) {
                                        if (stringBuffer2.length() > 0) {
                                            if (stringBuffer2.length() <= 255) {
                                                arrayList.add(4);
                                                arrayList2.add(stringBuffer2.toString());
                                                stringBuffer2 = new StringBuffer();
                                            }
                                            c2 = 14;
                                        }
                                        i2--;
                                        arrayList.add(5);
                                        arrayList2.add(TextNode.PADDING_TEXT);
                                    }
                                } else {
                                    switch (c4) {
                                        case '\'':
                                            boolean[] zArr3 = state_transition_map[c2];
                                            if (zArr3[6]) {
                                                arrayList.add(6);
                                                arrayList2.add(TextNode.PADDING_TEXT);
                                                c2 = 6;
                                            } else {
                                                c2 = '\b';
                                                if (!zArr3[8]) {
                                                    c2 = 14;
                                                } else {
                                                    if (stringBuffer3.length() > 0) {
                                                        if (stringBuffer3.length() <= 255) {
                                                            arrayList.add(7);
                                                            arrayList2.add(stringBuffer3.toString());
                                                            stringBuffer3 = new StringBuffer();
                                                        }
                                                        c2 = 14;
                                                    }
                                                    arrayList.add(8);
                                                    arrayList2.add(TextNode.PADDING_TEXT);
                                                }
                                            }
                                            break;
                                        case '(':
                                            boolean[] zArr4 = state_transition_map[c2];
                                            c2 = 11;
                                            if (zArr4[11]) {
                                                arrayList.add(11);
                                                arrayList2.add(TextNode.PADDING_TEXT);
                                                i3++;
                                                stack.push(11);
                                                break;
                                            }
                                            break;
                                        case ')':
                                            boolean[] zArr5 = state_transition_map[c2];
                                            c2 = '\f';
                                            if (zArr5[12]) {
                                                arrayList.add(12);
                                                arrayList2.add(TextNode.PADDING_TEXT);
                                                i3--;
                                                stack.push(12);
                                                break;
                                            }
                                            break;
                                        default:
                                            boolean[] zArr6 = state_transition_map[c2];
                                            if (zArr6[2] && method_name_map[c4] != 0) {
                                                stringBuffer.append(c4);
                                                c2 = c3;
                                                break;
                                            } else if (zArr6[4] && var_name_map[c4] != 0) {
                                                stringBuffer2.append(c4);
                                                c2 = 4;
                                                break;
                                            } else if (zArr6[7]) {
                                                stringBuffer3.append(c4);
                                                c2 = 7;
                                                break;
                                            }
                                            break;
                                    }
                                }
                            } else {
                                boolean[] zArr7 = state_transition_map[c2];
                                c2 = 3;
                                if (zArr7[3] && stringBuffer.length() > 0 && stringBuffer.length() <= 255) {
                                    arrayList.add(2);
                                    arrayList2.add(stringBuffer.toString());
                                    StringBuffer stringBuffer4 = new StringBuffer();
                                    i2++;
                                    arrayList.add(3);
                                    arrayList2.add(TextNode.PADDING_TEXT);
                                    stringBuffer = stringBuffer4;
                                }
                            }
                        } else if (c2 == 7 || c2 == 6) {
                            z = true;
                        }
                    } else {
                        cArr = charArray;
                        if (state_transition_map[c2][1]) {
                            arrayList.add(1);
                            arrayList2.add(TextNode.PADDING_TEXT);
                            c2 = c3;
                        }
                        c2 = 14;
                    }
                }
                i++;
                charArray = cArr;
            }
        }
        if (state_transition_map[c2][13]) {
            c2 = '\r';
        }
        if (i2 != 0 || i3 != 0) {
            return null;
        }
        int size = stack.size();
        if (size > 0 && (size & 1) == 0) {
            while (!stack.empty()) {
                if (((Integer) stack.pop()).intValue() != 10) {
                    return null;
                }
            }
        }
        if (c2 != 14) {
            return Pair.create(arrayList, arrayList2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x026b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<List, List> tokensWithExpr(String str) {
        int i;
        int i2;
        if (str == null || str.isEmpty()) {
            return null;
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        char c = charArray[0];
        char c2 = TokenDLR;
        if (c != '@' && c != '\'') {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        Stack stack = new Stack();
        int i3 = 0;
        char c3 = 0;
        boolean z = false;
        int i4 = 0;
        int i5 = 0;
        boolean z2 = true;
        while (i3 < length && c3 != 14) {
            if (z) {
                i2 = 1;
                z = false;
            } else {
                char c4 = charArray[i3];
                if (z2 && c4 == ' ') {
                    i = 0;
                    while (c4 == ' ') {
                        i3++;
                        if (i3 < length) {
                            i++;
                            c4 = charArray[i3];
                        } else if (i3 >= length) {
                            if (state_transition_map[c3][13]) {
                                c3 = '\r';
                            }
                            if (i5 == 0 || i4 != 0) {
                                return null;
                            }
                            int size = stack.size();
                            if (size > 0 && (size & 1) == 0) {
                                while (!stack.empty()) {
                                    if (((Integer) stack.pop()).intValue() != 10) {
                                        return null;
                                    }
                                }
                            }
                            if (c3 != 14) {
                                return Pair.create(arrayList, arrayList2);
                            }
                            return null;
                        }
                    }
                    if (i3 >= length) {
                    }
                } else {
                    i = 0;
                }
                if (c4 != ',') {
                    if (c4 == ';') {
                        if (state_transition_map[c3][10]) {
                            arrayList.add(10);
                            arrayList2.add(TextNode.PADDING_TEXT);
                            stack.push(10);
                            DinamicLog.print("TokenizerState.kTokenizerStateMethodSep");
                            i2 = 1;
                            c3 = '\n';
                        }
                        i2 = 1;
                    } else if (c4 != c2) {
                        if (c4 != '\\') {
                            if (c4 != '{') {
                                if (c4 == '}') {
                                    boolean[] zArr = state_transition_map[c3];
                                    c3 = 5;
                                    if (zArr[5]) {
                                        if (sb2.length() > 0) {
                                            if (sb2.length() <= 255) {
                                                arrayList.add(4);
                                                arrayList2.add(sb2.toString());
                                                sb2 = new StringBuilder();
                                                DinamicLog.print("TokenizerState.kTokenizerStateVarName");
                                            }
                                        }
                                        i5--;
                                        arrayList.add(5);
                                        arrayList2.add(TextNode.PADDING_TEXT);
                                        DinamicLog.print("TokenizerState.kTokenizerStateMethodBodyEnd");
                                        i2 = 1;
                                    }
                                    i2 = 1;
                                } else {
                                    switch (c4) {
                                        case '\'':
                                            boolean[] zArr2 = state_transition_map[c3];
                                            if (zArr2[6]) {
                                                arrayList.add(6);
                                                arrayList2.add(TextNode.PADDING_TEXT);
                                                DinamicLog.print("TokenizerState.kTokenizerStateConstBegin");
                                                i2 = 1;
                                                c3 = 6;
                                                z2 = false;
                                            } else {
                                                c3 = '\b';
                                                if (zArr2[8] && sb3.length() <= 255) {
                                                    arrayList.add(7);
                                                    arrayList2.add(sb3.toString());
                                                    StringBuilder sb4 = new StringBuilder();
                                                    DinamicLog.print("TokenizerState.kTokenizerStateConstName");
                                                    arrayList.add(8);
                                                    arrayList2.add(TextNode.PADDING_TEXT);
                                                    DinamicLog.print("TokenizerState.kTokenizerStateConstEnd");
                                                    sb3 = sb4;
                                                    i2 = 1;
                                                    z2 = true;
                                                }
                                                i2 = 1;
                                            }
                                            break;
                                        case '(':
                                            boolean[] zArr3 = state_transition_map[c3];
                                            c3 = 11;
                                            if (zArr3[11]) {
                                                arrayList.add(11);
                                                arrayList2.add(TextNode.PADDING_TEXT);
                                                i4++;
                                                stack.push(11);
                                                i2 = 1;
                                            }
                                            i2 = 1;
                                            break;
                                        case ')':
                                            boolean[] zArr4 = state_transition_map[c3];
                                            c3 = '\f';
                                            if (zArr4[12]) {
                                                arrayList.add(12);
                                                arrayList2.add(TextNode.PADDING_TEXT);
                                                i4--;
                                                stack.push(12);
                                                i2 = 1;
                                            }
                                            i2 = 1;
                                            break;
                                        default:
                                            boolean[] zArr5 = state_transition_map[c3];
                                            if (zArr5[2] && method_name_map[c4] != 0) {
                                                if (i <= 0) {
                                                    sb.append(c4);
                                                    c3 = 2;
                                                    i2 = 1;
                                                }
                                                i2 = 1;
                                            } else if (zArr5[4] && var_name_map[c4] != 0) {
                                                if (i <= 0) {
                                                    sb2.append(c4);
                                                    c3 = 4;
                                                    i2 = 1;
                                                }
                                                i2 = 1;
                                            } else {
                                                if (zArr5[7]) {
                                                    sb3.append(c4);
                                                    c3 = 7;
                                                    i2 = 1;
                                                }
                                                i2 = 1;
                                            }
                                            break;
                                    }
                                }
                            } else {
                                boolean[] zArr6 = state_transition_map[c3];
                                c3 = 3;
                                if (zArr6[3] && sb.length() > 0 && sb.length() <= 255) {
                                    arrayList.add(2);
                                    arrayList2.add(sb.toString());
                                    DinamicLog.print("TokenizerState.kTokenizerStateMethodName");
                                    StringBuilder sb5 = new StringBuilder();
                                    i5++;
                                    arrayList.add(3);
                                    arrayList2.add(TextNode.PADDING_TEXT);
                                    DinamicLog.print("TokenizerState.kTokenizerStateMethodBodyBegin");
                                    sb = sb5;
                                    i2 = 1;
                                }
                                i2 = 1;
                            }
                        } else {
                            if (c3 == 7 || c3 == 6) {
                                i2 = 1;
                                z = true;
                            }
                            i2 = 1;
                        }
                    } else if (state_transition_map[c3][1]) {
                        arrayList.add(1);
                        arrayList2.add(TextNode.PADDING_TEXT);
                        DinamicLog.print("TokenizerState.kTokenizerStateMethodBegin");
                        i2 = 1;
                        c3 = 1;
                    } else {
                        i2 = 1;
                    }
                    c3 = 14;
                } else {
                    boolean[] zArr7 = state_transition_map[c3];
                    c3 = '\t';
                    if (zArr7[9]) {
                        if (sb2.length() > 0) {
                            if (sb2.length() <= 255) {
                                arrayList.add(4);
                                arrayList2.add(sb2.toString());
                                sb2 = new StringBuilder();
                                DinamicLog.print("TokenizerState.kTokenizerStateVarName");
                            }
                        }
                        arrayList.add(9);
                        arrayList2.add(TextNode.PADDING_TEXT);
                        i2 = 1;
                    }
                    i2 = 1;
                    c3 = 14;
                }
            }
            i3 += i2;
            c2 = TokenDLR;
        }
        if (state_transition_map[c3][13]) {
        }
        if (i5 == 0) {
        }
        return null;
    }
}
