package com.byazt.ydj;

import androidx.annotation.Nullable;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ydj.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 71})
public class C10888dt {
    /* JADX INFO: renamed from: vf */
    public static <T> boolean m53115vf(@Nullable T[] tArr) {
        return tArr == null || tArr.length == 0;
    }

    /* JADX INFO: renamed from: vf */
    public static <T> boolean m53116vf(@Nullable T[] tArr, T t) {
        return m53114a(tArr, t) != -1;
    }

    /* JADX INFO: renamed from: a */
    public static <T> int m53114a(@Nullable T[] tArr, T t) {
        if (tArr == null) {
            return -1;
        }
        for (int i = 0; i < tArr.length; i++) {
            T t2 = tArr[i];
            if (t2 == t || (t2 != null && t2.equals(t))) {
                return i;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: vf */
    public static <T> boolean m53117vf(@Nullable T[] tArr, T[] tArr2) {
        if (tArr2 == null) {
            return true;
        }
        for (T t : tArr2) {
            if (!m53116vf(tArr, t)) {
                return false;
            }
        }
        return true;
    }
}
