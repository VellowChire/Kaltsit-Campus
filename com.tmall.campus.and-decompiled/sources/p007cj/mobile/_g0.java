package p007cj.mobile;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class _g0 implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f1045_a;

    public _g0(Context context) {
        this.f1045_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        try {
            Context context = this.f1045_a;
            if (context == null) {
                if (_a4Var != null) {
                    _a4Var.mo379_a("");
                    return;
                }
                return;
            }
            try {
                context.getPackageManager().getPackageInfo("com.meizu.flyme.openidsdk", 0);
            } catch (Throwable th) {
                th.printStackTrace();
            }
            try {
                Cursor cursorQuery = this.f1045_a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
                if (cursorQuery != null) {
                    try {
                        if (!cursorQuery.isClosed()) {
                            cursorQuery.moveToFirst();
                            int columnIndex = cursorQuery.getColumnIndex("value");
                            string = columnIndex >= 0 ? cursorQuery.getString(columnIndex) : null;
                            int columnIndex2 = cursorQuery.getColumnIndex("code");
                            if (columnIndex2 > 0) {
                                cursorQuery.getInt(columnIndex2);
                            }
                            int columnIndex3 = cursorQuery.getColumnIndex("expired");
                            if (columnIndex3 > 0) {
                                cursorQuery.getLong(columnIndex3);
                            }
                        }
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
                if (_a4Var != null) {
                    _a4Var.mo379_a(string);
                }
                cursorQuery.close();
            } catch (Throwable th3) {
                th3.printStackTrace();
            }
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
    }
}
