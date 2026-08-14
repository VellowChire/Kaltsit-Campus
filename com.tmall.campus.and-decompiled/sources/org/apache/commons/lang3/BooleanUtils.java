package org.apache.commons.lang3;

/* JADX INFO: loaded from: classes8.dex */
public class BooleanUtils {
    public static int compare(boolean z, boolean z2) {
        if (z == z2) {
            return 0;
        }
        return z ? 1 : -1;
    }
}
