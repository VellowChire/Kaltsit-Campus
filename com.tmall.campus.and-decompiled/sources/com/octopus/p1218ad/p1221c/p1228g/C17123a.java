package com.octopus.p1218ad.p1221c.p1228g;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.alipay.sdk.p048m.p053c.C3661e;
import com.octopus.p1218ad.p1221c.InterfaceC17106c;

/* JADX INFO: renamed from: com.octopus.ad.c.g.a */
/* JADX INFO: compiled from: NubiaDeviceIdSupplier.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17123a implements InterfaceC17106c {
    @Override // com.octopus.p1218ad.p1221c.InterfaceC17106c
    /* JADX INFO: renamed from: a */
    public String mo74128a(Context context) {
        if (context == null) {
            return null;
        }
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(C3661e.f4944a), null, null, null, null);
        if (cursorQuery != null) {
            string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("device_ids_grndid")) : null;
            cursorQuery.close();
        }
        return string;
    }
}
