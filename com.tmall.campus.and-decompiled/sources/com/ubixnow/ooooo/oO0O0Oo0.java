package com.ubixnow.ooooo;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.china.p097a.C4422c;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: compiled from: DataOperation.java */
/* JADX INFO: loaded from: classes8.dex */
public abstract class oO0O0Oo0 {
    public String OooO00o = "---EventDataOperation";
    public ContentResolver OooO0O0;
    private final File OooO0OO;
    private Context OooO0Oo;

    public oO0O0Oo0(Context context) {
        this.OooO0Oo = context;
        this.OooO0O0 = context.getContentResolver();
        this.OooO0OO = context.getDatabasePath(ooOOO0Oo.OooO0o);
    }

    public abstract int OooO00o(Uri uri, ContentValues contentValues);

    public abstract int OooO00o(Uri uri, JSONObject jSONObject);

    /* JADX WARN: Removed duplicated region for block: B:16:0x0029 A[PHI: r0
  0x0029: PHI (r0v3 android.database.Cursor) = (r0v2 android.database.Cursor), (r0v4 android.database.Cursor) binds: [B:15:0x0027, B:12:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int OooO00o(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.OooO0O0.query(uri, new String[]{"_id"}, str, strArr2, str2);
            } catch (Exception e) {
                oOo0000O.OooO00o(e);
                if (cursorQuery != null) {
                }
            }
            if (cursorQuery != null) {
                int count = cursorQuery.getCount();
                cursorQuery.close();
                return count;
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public abstract String[] OooO00o(Uri uri, int i);

    public int OooO0O0(Uri uri) {
        return OooO00o(uri, null, null, null, null);
    }

    public void OooO00o(Uri uri, String str) {
        try {
            if (ooOOO0Oo.OooOoO.equals(str)) {
                this.OooO0O0.delete(uri, null, null);
            } else {
                this.OooO0O0.delete(uri, "_id <= ?", new String[]{str});
            }
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
    }

    public String OooO00o(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            int iLastIndexOf = str.lastIndexOf("\t");
            if (iLastIndexOf > -1) {
                String strReplaceFirst = str.substring(iLastIndexOf).replaceFirst("\t", "");
                str = str.substring(0, iLastIndexOf);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(strReplaceFirst)) {
                    if (!strReplaceFirst.equals(String.valueOf(str.hashCode()))) {
                    }
                }
                return "";
            }
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
        }
        return str;
    }

    public int OooO00o(Uri uri) {
        if (OooO00o()) {
            oOo0000O.OooO0O0(this.OooO00o, "There is not enough space left on the device to store events, so will delete 100 oldest events");
            String[] strArrOooO00o = OooO00o(uri, 100);
            if (strArrOooO00o == null) {
                return -2;
            }
            OooO00o(uri, strArrOooO00o[0]);
            if (OooO0O0(uri) <= 0) {
                return -2;
            }
        }
        return 0;
    }

    private long OooO00o(Context context) {
        try {
            return oO0O00O.OooO00o(context).OooO0OO();
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return C4422c.f10210z;
        }
    }

    private boolean OooO00o() {
        return this.OooO0OO.exists() && this.OooO0OO.length() >= OooO00o(this.OooO0Oo);
    }
}
