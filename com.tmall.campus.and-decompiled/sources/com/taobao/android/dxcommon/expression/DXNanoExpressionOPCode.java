package com.taobao.android.dxcommon.expression;

/* JADX INFO: loaded from: classes6.dex */
public class DXNanoExpressionOPCode {
    public static final byte INVALID = 0;
    public static final byte MAX_COUNT = 51;
    public static final byte OP_AS = 36;
    public static final byte OP_AS_OR_NULL = 37;
    public static final byte OP_BIN_ADD = 7;
    public static final byte OP_BIN_DIV = 10;
    public static final byte OP_BIN_MOD = 11;
    public static final byte OP_BIN_MUL = 9;
    public static final byte OP_BIN_SUB = 8;
    public static final byte OP_BOOL_AND = 20;
    public static final byte OP_BOOL_EQUAL = 18;
    public static final byte OP_BOOL_LARGER = 14;
    public static final byte OP_BOOL_LARGER_OR_EQUAL = 15;
    public static final byte OP_BOOL_LESS = 16;
    public static final byte OP_BOOL_LESS_OR_EQUAL = 17;
    public static final byte OP_BOOL_NOT = 22;
    public static final byte OP_BOOL_NOT_EQUAL = 19;
    public static final byte OP_BOOL_OR = 21;
    public static final byte OP_CALL_FUNC = 40;
    public static final byte OP_CALL_INNER_FUNC = 43;
    public static final byte OP_CALL_MEGA = 42;
    public static final byte OP_CALL_MEGA_CALLBACK = 50;
    public static final byte OP_COPY_VAR = 4;
    public static final byte OP_GET_BY_DOT = 6;
    public static final byte OP_GET_BY_INDEX = 5;
    public static final byte OP_GET_CONST = 2;
    public static final byte OP_GET_INNER_FUNC = 45;
    public static final byte OP_GET_OPT_JUMP = 35;
    public static final byte OP_GET_VAR = 1;
    public static final byte OP_GOTO = 33;
    public static final byte OP_GOTO_IF_FALSE = 12;
    public static final byte OP_GOTO_IF_TRUE = 13;
    public static final byte OP_IS = 38;
    public static final byte OP_IS_NOT = 39;
    public static final byte OP_LOAD = 49;
    public static final byte OP_MINIFY_CALL_FUNC = 41;
    public static final byte OP_MINIFY_CALL_INNER_FUNC = 44;
    public static final byte OP_POP_VAR = 3;
    private static final Object[][] OP_PROP;
    public static final byte OP_PUSH_DOUBLE_64 = 29;
    public static final byte OP_PUSH_FALSE = 24;
    public static final byte OP_PUSH_INT_16 = 26;
    public static final byte OP_PUSH_INT_32 = 27;
    public static final byte OP_PUSH_INT_64 = 28;
    public static final byte OP_PUSH_INT_8 = 25;
    public static final byte OP_PUSH_NULL = 30;
    public static final byte OP_PUSH_TRUE = 23;
    public static final byte OP_PUSH_UNDEFINED = 31;
    public static final byte OP_RETURN = 46;
    public static final byte OP_RETURN_VOID = 47;
    public static final byte OP_STORE = 48;
    public static final byte OP_TYPEOF = 34;
    public static final byte OP_UNARY_MIN = 32;
    public static final int PROP_INDEX_OP_ARGC = 2;
    public static final int PROP_INDEX_OP_ARG_SIZE = 3;
    public static final int PROP_INDEX_OP_NAME = 0;
    public static final int PROP_INDEX_OP_SIZE = 1;
    public static final int PROP_INDEX_OP_STACK_DELTA = 4;

    static {
        Object[][] objArr = {new Object[]{"INVALID", 0, 0, new int[0], 0}, new Object[]{"OP_GET_VAR", 2, 1, new int[]{2}, 1}, new Object[]{"OP_GET_CONST", 2, 1, new int[]{2}, 1}, new Object[]{"OP_POP_VAR", 0, 0, new int[0], -1}, new Object[]{"OP_COPY_VAR", 0, 0, new int[0], 1}, new Object[]{"OP_GET_BY_INDEX", 0, 0, new int[0], -1}, new Object[]{"OP_GET_BY_DOT", 2, 1, new int[]{2}, 0}, new Object[]{"OP_BIN_ADD", 0, 0, new int[0], -1}, new Object[]{"OP_BIN_SUB", 0, 0, new int[0], -1}, new Object[]{"OP_BIN_MUL", 0, 0, new int[0], -1}, new Object[]{"OP_BIN_DIV", 0, 0, new int[0], -1}, new Object[]{"OP_BIN_MOD", 0, 0, new int[0], -1}, new Object[]{"OP_GOTO_IF_FALSE", 3, 1, new int[]{3}, -1}, new Object[]{"OP_GOTO_IF_TRUE", 3, 1, new int[]{3}, -1}, new Object[]{"OP_BOOL_LARGER", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_LARGER_OR_EQUAL", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_LESS", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_LESS_OR_EQUAL", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_EQUAL", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_NOT_EQUAL", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_AND", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_OR", 0, 0, new int[0], -1}, new Object[]{"OP_BOOL_NOT", 0, 0, new int[0], 0}, new Object[]{"OP_PUSH_TRUE", 0, 0, new int[0], 1}, new Object[]{"OP_PUSH_FALSE", 0, 0, new int[0], 1}, new Object[]{"OP_PUSH_INT_8", 1, 1, new int[]{1}, 1}, new Object[]{"OP_PUSH_INT_16", 2, 1, new int[]{2}, 1}, new Object[]{"OP_PUSH_INT_32", 4, 1, new int[]{4}, 1}, new Object[]{"OP_PUSH_INT_64", 8, 1, new int[]{8}, 1}, new Object[]{"OP_PUSH_DOUBLE_64", 8, 1, new int[]{8}, 1}, new Object[]{"OP_PUSH_NULL", 0, 0, new int[0], 1}, new Object[]{"OP_PUSH_UNDEFINED", 0, 0, new int[0], 1}, new Object[]{"OP_UNARY_MIN", 0, 0, new int[0], 0}, new Object[]{"OP_GOTO", 3, 1, new int[]{3}, 0}, new Object[]{"OP_TYPEOF", 0, 0, new int[0], 0}, new Object[]{"OP_GET_OPT_JUMP", 3, 1, new int[]{3}, 0}, new Object[]{"OP_AS", 0, 0, new int[0], 0}, new Object[]{"OP_AS_OR_NULL", 0, 0, new int[0], 0}, new Object[]{"OP_IS", 0, 0, new int[0], 0}, new Object[]{"OP_IS_NOT", 0, 0, new int[0], 0}, new Object[]{"OP_CALL_FUNC", 1, 1, new int[]{1}, 0}, new Object[]{"OP_MINIFY_CALL_FUNC", -1, 4, new int[]{2, 1, 2, -1}, 0}, new Object[]{"OP_CALL_MEGA", 9, 3, new int[]{1, 4, 4}, -1}, new Object[]{"OP_CALL_INNER_FUNC", 1, 1, new int[]{1}, 0}, new Object[]{"OP_MINIFY_CALL_INNER_FUNC", 1, 1, new int[]{1}, 0}, new Object[]{"OP_GET_INNER_FUNC", 4, 1, new int[]{4}, 0}, new Object[]{"OP_RETURN", 0, 0, new int[0], -1}, new Object[]{"OP_RETURN_VOID", 0, 0, new int[0], 0}, new Object[]{"OP_STORE", 2, 1, new int[]{2}, -1}, new Object[]{"OP_LOAD", 2, 1, new int[]{2}, 1}, new Object[]{"OP_CALL_MEGA_CALLBACK", 1, 1, new int[]{1}, 0}};
        OP_PROP = objArr;
        if (objArr.length != 51) {
            throw new IllegalStateException("OP_PROP cnt error");
        }
        for (int i = 0; i < 51; i++) {
            try {
                Object[][] objArr2 = OP_PROP;
                int iIntValue = ((Integer) objArr2[i][1]).intValue();
                int iIntValue2 = ((Integer) objArr2[i][2]).intValue();
                int[] iArr = (int[]) objArr2[i][3];
                if (iArr.length != iIntValue2) {
                    throw new IllegalStateException();
                }
                if (iIntValue != -1) {
                    int i2 = 0;
                    for (int i3 = 0; i3 < iIntValue2; i3++) {
                        i2 += iArr[i3];
                    }
                    if (i2 != iIntValue) {
                        throw new IllegalStateException("size error" + i);
                    }
                }
            } catch (Exception e) {
                throw new IllegalStateException("OP Init error:" + e);
            }
        }
    }

    public static int getVarStackDelta(int i, int i2, int i3, int i4) {
        if (i >= 51 || i < 0) {
            throw new IllegalArgumentException(String.format("Code %d not a op", Integer.valueOf(i)));
        }
        return ((Integer) OP_PROP[i][4]).intValue();
    }

    public static int[] getOpArgsSize(int i) {
        if (i >= 51 || i < 0) {
            throw new IllegalArgumentException(String.format("Code %d not a op", Integer.valueOf(i)));
        }
        return (int[]) OP_PROP[i][3];
    }

    public static String getOpName(int i) {
        return (String) OP_PROP[i][0];
    }

    public static int getOpCode(byte[] bArr, int i) {
        if (i >= bArr.length) {
            throw new IllegalArgumentException("getOpSize pos Overflow");
        }
        int i2 = bArr[i] & 255;
        if (i2 < 51) {
            return i2;
        }
        throw new IllegalArgumentException(String.format("Code %02x not a op", Byte.valueOf(bArr[i])));
    }

    public static int getOpSize(byte[] bArr, int i) {
        return ((Integer) OP_PROP[getOpCode(bArr, i)][1]).intValue();
    }

    public static int getOpSize(int i) {
        return ((Integer) OP_PROP[i][1]).intValue();
    }

    public static int getOpArgc(byte[] bArr, int i) {
        return ((Integer) OP_PROP[getOpCode(bArr, i)][2]).intValue();
    }

    public static int getOpArgc(int i) {
        return ((Integer) OP_PROP[i][2]).intValue();
    }
}
