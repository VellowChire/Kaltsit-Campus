package com.anythink.odopt.p222a.p223a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* JADX INFO: renamed from: com.anythink.odopt.a.a.u */
/* JADX INFO: loaded from: classes2.dex */
public final class C5572u {

    /* JADX INFO: renamed from: b */
    private Context f20281b;

    /* JADX INFO: renamed from: c */
    private boolean f20282c = false;

    /* JADX INFO: renamed from: a */
    String f20280a = null;

    public C5572u(Context context) {
        this.f20281b = context;
    }

    /* JADX INFO: renamed from: a */
    public final String m17129a() {
        try {
            Cursor cursorQuery = this.f20281b.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
            if (cursorQuery != null) {
                string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
                cursorQuery.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return string;
    }
}
