package com.smartdigimkt.p1369n;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.smartdigimkt.p1363m.C18195b;

/* JADX INFO: renamed from: com.smartdigimkt.n.w */
/* JADX INFO: loaded from: classes6.dex */
public final class C18295w {

    /* JADX INFO: renamed from: a */
    public final Context f67865a;

    public C18295w(Context context) {
        this.f67865a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m77330a(C18195b c18195b) {
        String message;
        String string = null;
        try {
            Cursor cursorQuery = this.f67865a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.moveToFirst();
                int columnIndex = cursorQuery.getColumnIndex("value");
                if (columnIndex > 0) {
                    string = cursorQuery.getString(columnIndex);
                }
            }
            c18195b.mo77270a(string, false);
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
            }
            message = "Empty";
        } catch (Throwable th) {
            message = th.getMessage();
        }
        if (TextUtils.isEmpty(string)) {
            c18195b.mo77269a(message);
        }
    }
}
