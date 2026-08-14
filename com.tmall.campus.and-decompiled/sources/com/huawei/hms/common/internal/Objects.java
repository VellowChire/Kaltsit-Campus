package com.huawei.hms.common.internal;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public final class Objects {

    public static final class ToStringHelper {

        /* JADX INFO: renamed from: a */
        public final List<String> f53105a;

        /* JADX INFO: renamed from: b */
        public final Object f53106b;

        public final ToStringHelper add(String str, Object obj) {
            String str2 = (String) Preconditions.checkNotNull(str);
            String strValueOf = String.valueOf(obj);
            StringBuilder sb = new StringBuilder(str2.length() + strValueOf.length() + 1);
            sb.append(str2);
            sb.append("=");
            sb.append(strValueOf);
            this.f53105a.add(sb.toString());
            return this;
        }

        public final String toString() {
            String simpleName = this.f53106b.getClass().getSimpleName();
            StringBuilder sb = new StringBuilder(100);
            sb.append(simpleName);
            sb.append(DinamicTokenizer.TokenLBR);
            int size = this.f53105a.size();
            for (int i = 0; i < size; i++) {
                sb.append(this.f53105a.get(i));
                if (i < size - 1) {
                    sb.append(", ");
                }
            }
            sb.append(DinamicTokenizer.TokenRBR);
            return sb.toString();
        }

        public ToStringHelper(Object obj) {
            this.f53106b = Preconditions.checkNotNull(obj);
            this.f53105a = new ArrayList();
        }
    }

    public Objects() {
        throw new AssertionError("Uninstantiable");
    }

    public static boolean equal(Object obj, Object obj2) {
        if (obj == obj2) {
            return true;
        }
        return obj != null && obj.equals(obj2);
    }

    public static int hashCode(Object... objArr) {
        return Arrays.hashCode(objArr);
    }

    public static ToStringHelper toStringHelper(Object obj) {
        return new ToStringHelper(obj);
    }
}
