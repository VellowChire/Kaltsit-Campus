package com.kwad.sdk.core.p1113e.p1114a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.f */
/* JADX INFO: loaded from: classes5.dex */
public final class C15021f {
    private Context mContext;

    public C15021f(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        String oaid = "";
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.mContext.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{"oaid"}, null);
                oaid = getOaid(cursorQuery);
                C14994c.m68254i("MeizuDeviceIDHelper", "getOAID oaid:" + oaid);
            } finally {
                try {
                } finally {
                }
            }
        } catch (Exception e) {
            C14994c.m68254i("MeizuDeviceIDHelper", "getOAID service not found;");
            C14994c.printStackTrace(e);
        }
        return oaid;
    }

    private static String getOaid(Cursor cursor) {
        String string = "";
        if (cursor != null && !cursor.isClosed()) {
            cursor.moveToFirst();
            int columnIndex = cursor.getColumnIndex("value");
            if (columnIndex > 0) {
                string = cursor.getString(columnIndex);
            }
            int columnIndex2 = cursor.getColumnIndex("code");
            if (columnIndex2 > 0) {
                cursor.getInt(columnIndex2);
            }
            int columnIndex3 = cursor.getColumnIndex("expired");
            if (columnIndex3 > 0) {
                cursor.getLong(columnIndex3);
            }
        }
        return string;
    }
}
