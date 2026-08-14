package com.octopus.p1218ad.p1221c.p1231j;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.c.j.a */
/* JADX INFO: compiled from: DataBaseOperation.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17133a {

    /* JADX INFO: renamed from: a */
    private Context f62916a;

    public C17133a(Context context) {
        this.f62916a = context;
    }

    /* JADX INFO: renamed from: a */
    public boolean m74219a(int i, String str, ContentValues[] contentValuesArr) {
        Uri uri;
        if (i == 6) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDBLACK_" + str);
        } else if (i != 7) {
            uri = null;
        } else {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/STATISTICS_" + str);
        }
        if (uri == null) {
            return false;
        }
        try {
            int iBulkInsert = this.f62916a.getContentResolver().bulkInsert(uri, contentValuesArr);
            C17177f.m74449a("VMS_SDK_DB", "insert:" + iBulkInsert);
            return iBulkInsert != 0;
        } catch (Exception unused) {
            C17177f.m74453d("VMS_SDK_DB", "return insert is error");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String m74218a(int i, String str) {
        Uri uri;
        Uri uri2;
        String string = null;
        if (i == 0) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAID");
        } else if (i == 1) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/VAID_" + str);
        } else if (i == 2) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/AAID_" + str);
        } else if (i == 3) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/UDID");
        } else if (i == 4) {
            uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/OAIDSTATUS_" + str);
        } else {
            if (i != 5) {
                uri2 = null;
                if (uri2 != null) {
                    return null;
                }
                try {
                    Cursor cursorQuery = this.f62916a.getContentResolver().query(uri2, null, null, null, null);
                    if (cursorQuery == null) {
                        C17177f.m74449a("VMS_SDK_DB", "return cursor is null,return");
                    } else if (cursorQuery.moveToNext()) {
                        string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                } catch (Exception unused) {
                    C17177f.m74453d("VMS_SDK_DB", "return cursor is error");
                } catch (Throwable th) {
                    throw th;
                }
                return string;
            }
            uri = Uri.parse("content://com.vivo.abe.exidentifier/guid");
        }
        uri2 = uri;
        if (uri2 != null) {
        }
    }
}
