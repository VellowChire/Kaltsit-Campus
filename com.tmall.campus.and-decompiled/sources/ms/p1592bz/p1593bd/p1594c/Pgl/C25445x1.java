package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.os.Build;
import ms.p1592bz.p1593bd.p1594c.Pgl.C25397h1;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.x1 */
/* JADX INFO: loaded from: classes8.dex */
final class C25445x1 implements C25397h1.pblb {
    /* JADX INFO: renamed from: vf */
    public final String[] m86601vf() {
        String[] strArr = Build.SUPPORTED_ABIS;
        if (strArr.length > 0) {
            return strArr;
        }
        String str = Build.CPU_ABI2;
        return (str == null || str.length() == 0) ? new String[]{Build.CPU_ABI} : new String[]{Build.CPU_ABI, str};
    }
}
