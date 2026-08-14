package p007cj.mobile;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: loaded from: classes.dex */
public final class _oz implements _eg {

    /* JADX INFO: renamed from: _a */
    public final Context f2310_a;

    public _oz(Context context) {
        this.f2310_a = context;
    }

    @Override // p007cj.mobile._eg
    /* JADX INFO: renamed from: _a */
    public final void mo371_a(_a4 _a4Var) {
        String string;
        string = "";
        try {
            try {
                Cursor cursorQuery = this.f2310_a.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
                if (cursorQuery != null) {
                    string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : "";
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (_a4Var != null) {
                _a4Var.mo379_a(string);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
