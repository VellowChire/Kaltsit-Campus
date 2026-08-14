package com.anythink.odopt.p222a.p223a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.odopt.p222a.InterfaceC5547a;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.m */
/* JADX INFO: loaded from: classes2.dex */
public final class C5564m {

    /* JADX INFO: renamed from: a */
    private Context f20254a;

    public C5564m(Context context) {
        this.f20254a = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m17109a(InterfaceC5547a interfaceC5547a) {
        String message;
        String string = null;
        try {
            Cursor cursorQuery = this.f20254a.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            if (cursorQuery != null && !cursorQuery.isClosed()) {
                cursorQuery.moveToFirst();
                int columnIndex = cursorQuery.getColumnIndex("value");
                if (columnIndex > 0) {
                    string = cursorQuery.getString(columnIndex);
                }
            }
            interfaceC5547a.mo17049a(string, false);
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
            interfaceC5547a.mo17048a(message);
        }
    }
}
