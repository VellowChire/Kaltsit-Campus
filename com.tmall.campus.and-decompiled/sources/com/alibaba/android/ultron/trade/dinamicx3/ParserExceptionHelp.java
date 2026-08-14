package com.alibaba.android.ultron.trade.dinamicx3;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class ParserExceptionHelp {
    @Nullable
    public static String dealOperationList(@Nullable Object[] objArr, int i, @Nullable Class[] clsArr) {
        Class cls;
        if (objArr == null || objArr.length == 0) {
            return "operationList is null or 0";
        }
        if (i <= 0) {
            int iAbs = Math.abs(i);
            if (objArr.length != iAbs) {
                return "operationList expected length is " + iAbs + ", but is " + objArr.length;
            }
        } else if (objArr.length < i) {
            return "operationList expected length is more then " + i + ", but is " + objArr.length;
        }
        if (clsArr == null || clsArr.length <= 0) {
            return null;
        }
        for (int i2 = 0; i2 < clsArr.length; i2++) {
            Object obj = objArr[i2];
            if (obj != null && (cls = clsArr[i2]) != null && !cls.isInstance(obj)) {
                return "operationList`s item type is wrong. Number " + i2 + " is " + objArr[i2].getClass() + ", but expected type is " + clsArr[i2];
            }
            Object obj2 = objArr[i2];
            if (obj2 == null && clsArr[i2] != null) {
                return "operationList`s item type is wrong. Number " + i2 + " is null, but expected type is " + clsArr[i2];
            }
            if (obj2 != null && clsArr[i2] == null) {
                return "operationList`s item type is wrong. Number " + i2 + " is " + objArr[i2].getClass() + ", but expected type is null";
            }
        }
        return null;
    }
}
