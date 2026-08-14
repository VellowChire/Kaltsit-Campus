package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import androidx.core.view.InputDeviceCompat;
import com.volcengine.mobsecBiz.matrix.pgla;
import java.io.File;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.y0 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25447y0 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static boolean m86602a(Context context, String str, String str2) {
        try {
            String[] list = context.getAssets().list(str);
            if (list.length <= 0) {
                throw null;
            }
            new File(str2).mkdirs();
            for (String str3 : list) {
                m86602a(context, str + ((String) pgla.m83695a(16777217, 0, 0L, "33cbef", new byte[]{109})) + str3, str2 + ((String) pgla.m83695a(16777217, 0, 0L, "025736", new byte[]{110})) + str3);
            }
            return true;
        } catch (Exception unused) {
            pgla.m83695a(16777217, 0, 0L, "d4d5d7", new byte[]{118, 55, 17});
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m86603vf() {
        pblz.m86568vf(65537, new C25426r0());
        pblz.m86568vf(65538, new C25429s0());
        pblz.m86568vf(65539, new C25432t0());
        pblz.m86568vf(InputDeviceCompat.SOURCE_TRACKBALL, new C25435u0());
        pblz.m86568vf(65541, new C25438v0());
        pblz.m86568vf(65542, new C25441w0());
        pblz.m86568vf(65543, new C25444x0());
        C25442w1 c25442w1 = new C25442w1();
        pblz.m86568vf(196609, c25442w1);
        pblz.m86568vf(196610, c25442w1);
        pblz.m86568vf(196611, c25442w1);
        pblx c25433t1 = pbli.m86528vf() ? new C25433t1() : new pblj();
        pblx.m86557vf(c25433t1);
        pblz.m86568vf(131073, c25433t1);
        pblz.m86568vf(131074, c25433t1);
        pgla.m83695a(16777217, 0, 0L, "e925f1", new byte[]{113, 45, 68, 79, 77, 10, 105, 31, 78, 100, 122, 58, 70, 68, 75, 102, 101, 20, 98, 118, 103, 123, 72, 82, 25});
    }
}
