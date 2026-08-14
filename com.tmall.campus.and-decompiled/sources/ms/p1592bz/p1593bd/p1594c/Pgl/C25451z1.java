package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.volcengine.mobsecBiz.matrix.pgla;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.z1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25451z1 {

    /* JADX INFO: renamed from: vf */
    private final Context f78439vf;

    public C25451z1(Context context) {
        this.f78439vf = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e A[EXC_TOP_SPLITTER, PHI: r1
  0x005e: PHI (r1v6 java.lang.String) = (r1v2 java.lang.String), (r1v8 java.lang.String) binds: [B:8:0x004d, B:14:0x0067] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m86606vf() {
        Cursor cursorQuery = this.f78439vf.getContentResolver().query(Uri.parse((String) pgla.m83695a(16777217, 0, 0L, "2f664b", new byte[]{32, 107, 75, 86, 14, 123, 37, 29, 40, 41, 32, 107, 72, 12, 29, 124, 39, 72, 41, 112, 46, 119, 11, 107, 15, 69, 35, 72, 113, 111, 39, 97, 87, 13, 34, 113, 52, 73, 115, 111, 37, 109, InterfaceC5106c.f17081b, 80, 34, 113, 126, 104, 70, 79, 7})), null, null, null, null);
        String string = null;
        if (cursorQuery != null) {
            try {
                try {
                    if (cursorQuery.moveToNext()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex((String) pgla.m83695a(16777217, 0, 0L, "dac80a", new byte[]{99, 98, 28, 89, 10})));
                    }
                } finally {
                    try {
                        cursorQuery.close();
                    } catch (Throwable unused) {
                    }
                }
            } catch (Throwable unused2) {
                pgla.m83695a(16777217, 0, 0L, "14b615", new byte[]{54, 57});
            }
            if (cursorQuery != null) {
            }
        } else if (cursorQuery != null) {
        }
        return string;
    }
}
