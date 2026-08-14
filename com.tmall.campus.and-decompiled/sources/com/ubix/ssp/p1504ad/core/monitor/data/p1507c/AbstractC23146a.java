package com.ubix.ssp.p1504ad.core.monitor.data.p1507c;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.china.p097a.C4422c;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23223n;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.monitor.data.c.a */
/* JADX INFO: loaded from: classes7.dex */
abstract class AbstractC23146a {

    /* JADX INFO: renamed from: a */
    String f71710a = "EventDataOperation";

    /* JADX INFO: renamed from: b */
    ContentResolver f71711b;

    /* JADX INFO: renamed from: c */
    private final File f71712c;

    /* JADX INFO: renamed from: d */
    private Context f71713d;

    public AbstractC23146a(Context context) {
        this.f71713d = context;
        this.f71711b = context.getContentResolver();
        this.f71712c = context.getDatabasePath("ubix_sdk");
    }

    /* JADX INFO: renamed from: a */
    private long m78881a(Context context) {
        try {
            return C23223n.m79567a(context).mo79578i();
        } catch (Exception e) {
            C23217h.m79522a(e);
            return C4422c.f10210z;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m78882a() {
        return this.f71712c.exists() && this.f71712c.length() >= m78881a(this.f71713d);
    }

    /* JADX INFO: renamed from: a */
    public int m78883a(Uri uri) {
        if (m78882a()) {
            C23217h.m79527b(this.f71710a, "There is not enough space left on the device to store events, so will delete 100 oldest events");
            String[] strArrMo78888a = mo78888a(uri, 100);
            if (strArrMo78888a == null) {
                return -2;
            }
            mo78887a(uri, strArrMo78888a[0]);
            if (m78889b(uri) <= 0) {
                return -2;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo78884a(Uri uri, JSONObject jSONObject);

    /* JADX INFO: renamed from: a */
    public int m78885a(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.f71711b.query(uri, strArr, str, strArr2, str2);
            } catch (Exception e) {
                C23217h.m79522a(e);
                if (cursorQuery == null) {
                    return 0;
                }
            }
            if (cursorQuery != null) {
                int count = cursorQuery.getCount();
                cursorQuery.close();
                return count;
            }
            if (cursorQuery == null) {
                return 0;
            }
            cursorQuery.close();
            return 0;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public String m78886a(String str) {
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
            C23217h.m79522a(e);
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public void mo78887a(Uri uri, String str) {
        try {
            if (ooOOO0Oo.OooOoO.equals(str)) {
                this.f71711b.delete(uri, null, null);
            } else {
                this.f71711b.delete(uri, "_id <= ?", new String[]{str});
            }
        } catch (Exception e) {
            C23217h.m79522a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract String[] mo78888a(Uri uri, int i);

    /* JADX INFO: renamed from: b */
    public int m78889b(Uri uri) {
        return m78885a(uri, null, null, null, null);
    }
}
