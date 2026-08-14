package com.alipay.sdk.p048m.p053c;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.alipay.sdk.p048m.p051b.InterfaceC3649b;

/* JADX INFO: renamed from: com.alipay.sdk.m.c.e */
/* JADX INFO: loaded from: classes2.dex */
public class C3661e implements InterfaceC3649b {

    /* JADX INFO: renamed from: a */
    public static final String f4944a = "content://cn.nubia.provider.deviceid.dataid/oaid";

    @Override // com.alipay.sdk.p048m.p051b.InterfaceC3649b
    /* JADX INFO: renamed from: a */
    public String mo2461a(Context context) {
        if (context == null) {
            return null;
        }
        Cursor cursorQuery = context.getContentResolver().query(Uri.parse(f4944a), null, null, null, null);
        if (cursorQuery != null) {
            string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("device_ids_grndid")) : null;
            cursorQuery.close();
        }
        return string;
    }
}
