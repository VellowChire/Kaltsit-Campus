package ms.p1592bz.p1593bd.p1594c.Pgl;

import java.util.Arrays;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.b1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25379b1 extends RuntimeException {
    public C25379b1(String str, String[] strArr, String[] strArr2) {
        super("Could not find '" + str + "'. Looked for: " + Arrays.toString(strArr) + ", but only found: " + Arrays.toString(strArr2) + ".");
    }
}
