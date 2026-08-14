package com.alipay.sdk.p048m.p080p0;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.util.Log;

/* JADX INFO: renamed from: com.alipay.sdk.m.p0.b */
/* JADX INFO: loaded from: classes2.dex */
public class C3755b {

    /* JADX INFO: renamed from: b */
    public static final String f5430b = "VMS_IDLG_SDK_DB";

    /* JADX INFO: renamed from: c */
    public static final String f5431c = "content://com.vivo.vms.IdProvider/IdentifierId";

    /* JADX INFO: renamed from: d */
    public static final String f5432d = "value";

    /* JADX INFO: renamed from: e */
    public static final String f5433e = "OAID";

    /* JADX INFO: renamed from: f */
    public static final String f5434f = "AAID";

    /* JADX INFO: renamed from: g */
    public static final String f5435g = "VAID";

    /* JADX INFO: renamed from: h */
    public static final String f5436h = "OAIDSTATUS";

    /* JADX INFO: renamed from: i */
    public static final int f5437i = 0;

    /* JADX INFO: renamed from: j */
    public static final int f5438j = 1;

    /* JADX INFO: renamed from: k */
    public static final int f5439k = 2;

    /* JADX INFO: renamed from: l */
    public static final int f5440l = 4;

    /* JADX INFO: renamed from: a */
    public Context f5441a;

    public C3755b(Context context) {
        this.f5441a = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m2824a(int i, String str) {
        Uri uri;
        Uri uri2;
        Cursor cursorQuery;
        if (i == 0) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
        } else if (i == 1) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
        } else if (i == 2) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
        } else {
            if (i != 4) {
                uri2 = null;
                cursorQuery = this.f5441a.getContentResolver().query(uri2, null, null, null, null);
                if (cursorQuery == null) {
                    string = cursorQuery.moveToNext() ? cursorQuery.getString(cursorQuery.getColumnIndex("value")) : null;
                    cursorQuery.close();
                } else {
                    Log.d(f5430b, "return cursor is null,return");
                }
                return string;
            }
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS");
        }
        uri2 = uri;
        cursorQuery = this.f5441a.getContentResolver().query(uri2, null, null, null, null);
        if (cursorQuery == null) {
        }
        return string;
    }
}
