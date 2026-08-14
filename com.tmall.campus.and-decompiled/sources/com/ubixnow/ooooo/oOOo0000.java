package com.ubixnow.ooooo;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import com.alipay.sdk.p048m.p080p0.C3756c;
import java.util.Objects;

/* JADX INFO: compiled from: VivoImpl.java */
/* JADX INFO: loaded from: classes8.dex */
public class oOOo0000 implements oOO0O00O {
    private final Context OooO00o;

    public oOOo0000(Context context) {
        this.OooO00o = context;
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public boolean OooO00o() {
        if (Build.VERSION.SDK_INT < 28) {
            return false;
        }
        return oOO0O0O.OooO00o(C3756c.f5447c, "0").equals("1");
    }

    @Override // com.ubixnow.ooooo.oOO0O00O
    public void OooO00o(oOO0O000 ooo0o000) {
        if (this.OooO00o == null || ooo0o000 == null) {
            return;
        }
        try {
            Cursor cursorQuery = this.OooO00o.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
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
        } catch (Throwable th) {
            oOO0O0O0.OooO00o(th);
            ooo0o000.OooO00o(th);
        }
    }
}
