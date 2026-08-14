package ms.p1592bz.p1593bd.p1594c.Pgl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.volcengine.mobsecBiz.matrix.pgla;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.p1590io.encoding.Base64;
import ms.p1592bz.p1593bd.p1594c.Pgl.pblk;

/* JADX INFO: renamed from: ms.bz.bd.c.Pgl.a1 */
/* JADX INFO: loaded from: classes8.dex */
public final class C25375a1 {

    /* JADX INFO: renamed from: vf */
    private final Context f78309vf;

    public C25375a1(Context context) {
        this.f78309vf = context;
    }

    /* JADX INFO: renamed from: vf */
    private static String m86474vf(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return null;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex((String) pgla.m83695a(16777217, 0, 0L, "37550b", new byte[]{52, 52, 74, 84, 10}));
        String string = columnIndex > 0 ? cursor.getString(columnIndex) : null;
        int columnIndex2 = cursor.getColumnIndex((String) pgla.m83695a(16777217, 0, 0L, "81a346", new byte[]{42, 60, 22, 66}));
        if (columnIndex2 > 0) {
            cursor.getInt(columnIndex2);
        }
        int columnIndex3 = cursor.getColumnIndex((String) pgla.m83695a(16777217, 0, 0L, "fa1ba0", new byte[]{114, 123, 82, 31, 76, 34, 97}));
        if (columnIndex3 > 0) {
            cursor.getLong(columnIndex3);
        }
        return string;
    }

    /* JADX INFO: renamed from: vf */
    public final void m86475vf(pblk.pblb pblbVar) {
        Cursor cursorQuery;
        try {
            this.f78309vf.getPackageManager().getPackageInfo((String) pgla.m83695a(16777217, 0, 0L, "13a39e", new byte[]{35, 62, 31, 9, 11, 119, 59, 8, 37, 45, 38, Base64.padSymbol, 11, 74, 3, 60, Base64.padSymbol, 2, 53, 109, 41, 53, 1, 67, 13}), 0);
        } catch (Exception unused) {
        }
        Uri uri = Uri.parse((String) pgla.m83695a(16777217, 0, 0L, "fe0acc", new byte[]{116, 104, 77, 1, 89, 122, 113, 30, 46, 126, 116, 104, 78, 91, 81, 113, 108, 94, 116, ByteCompanionObject.MAX_VALUE, 113, 107, 90, 24, 89, 58, 106, 84, 100, InterfaceC5106c.f17082c, 126, 99, 80, 17, 87, 59}));
        try {
            cursorQuery = this.f78309vf.getContentResolver().query(uri, null, null, new String[]{(String) pgla.m83695a(16777217, 0, 0L, "fce8a6", new byte[]{120, 96, 31, 72})}, null);
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        try {
            String strM86474vf = m86474vf(cursorQuery);
            if (pblbVar != null) {
                pblbVar.mo86481vf(strM86474vf);
            }
            if (cursorQuery == null) {
                return;
            }
        } catch (Throwable unused3) {
            if (cursorQuery == null) {
                return;
            }
        }
        cursorQuery.close();
    }
}
