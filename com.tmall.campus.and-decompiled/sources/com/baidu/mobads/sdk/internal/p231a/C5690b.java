package com.baidu.mobads.sdk.internal.p231a;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a.b */
/* JADX INFO: loaded from: classes2.dex */
public class C5690b {
    /* JADX INFO: renamed from: a */
    public int m17871a(Object[] objArr, int i, int i2) {
        if (objArr != null && objArr.length > i) {
            Object obj = objArr[i];
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
        }
        return i2;
    }

    /* JADX INFO: renamed from: a */
    public Object m17872a(Object[] objArr, int i, Object obj) {
        Object obj2;
        return (objArr == null || objArr.length <= i || (obj2 = objArr[i]) == null) ? obj : obj2;
    }
}
