package com.kwad.sdk.core.p1113e.p1114a;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.sdk.core.e.a.l */
/* JADX INFO: loaded from: classes5.dex */
public final class C15027l {
    private Context mContext;

    public C15027l(Context context) {
        this.mContext = context;
    }

    public final String getOAID() {
        String string = "";
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.mContext.getContentResolver().query(Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToNext()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    C14994c.m68254i("VivoDeviceIDHelper", "getOAID oaid:" + string);
                }
            } catch (Exception e) {
                C14994c.m68254i("VivoDeviceIDHelper", "getOAID fail");
                C14994c.printStackTraceOnly(e);
            }
            return string;
        } finally {
            C15023h.closeQuietly(cursorQuery);
        }
    }
}
