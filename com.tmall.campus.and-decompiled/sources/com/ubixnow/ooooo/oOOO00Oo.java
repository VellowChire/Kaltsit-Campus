package com.ubixnow.ooooo;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.util.Objects;

/* JADX INFO: compiled from: MeizuImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOO00Oo implements oOO0O00O {
    private final Context OooO00o;

    public oOOO00Oo(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        Context context = this.OooO00o;
        if (context == null) {
            return false;
        }
        try {
            return context.getPackageManager().resolveContentProvider("com.meizu.flyme.openidsdk", 0) != null;
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            return false;
        }
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.OooO00o.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
            try {
                Objects.requireNonNull(cursorQuery);
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                if (string != null && string.length() != 0) {
                    oOO0O0O0.OooO00o("OAID query success: " + string);
                    ooo0o000.OooO00o(string);
                    cursorQuery.close();
                    return;
                }
                throw new oOO0O0("OAID query failed");
            } finally {
            }
        } catch (Exception e) {
            oOO0O0O0.OooO00o(e);
            ooo0o000.OooO00o(e);
        }
    }
}
