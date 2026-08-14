package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.taobao.android.weex_framework.util.AtomString;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.l1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25409l1 {

    /* JADX INFO: renamed from: a */
    public static int f78333a;

    /* JADX INFO: renamed from: vf */
    public static int f78334vf;

    /* JADX INFO: renamed from: vf */
    public static String m86491vf(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService(AtomString.ATOM_EXT_window)).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            f78334vf = point.x;
            f78333a = point.y;
        } catch (Throwable unused) {
        }
        return f78334vf + AtomString.ATOM__star_ + f78333a;
    }
}
