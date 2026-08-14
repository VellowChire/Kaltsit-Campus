package com.byazt.wdj;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.byazt.hel.C8116dt;
import com.byazt.p353ep.C7671i;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.pny.C9504i;
import com.byazt.pny.C9506vf;

/* JADX INFO: renamed from: com.byazt.wdj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2436, 16})
public class C10418vf implements C8116dt.vf {

    /* JADX INFO: renamed from: vf */
    public Context f47405vf;

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) {
        return 0;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) {
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) {
        return 0;
    }

    /* JADX INFO: renamed from: i */
    private static ContentResolver m50883i() {
        try {
            if (C9390c.getContext() != null) {
                return C9390c.getContext().getContentResolver();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50887vf(String str) {
        return m50888vf(str, "checkFrequency");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50880a(String str) {
        return m50888vf(str, "checkAggFrequency");
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50888vf(String str, String str2) {
        if (C9390c.getContext() == null) {
            return false;
        }
        try {
            ContentResolver contentResolverM50883i = m50883i();
            if (contentResolverM50883i != null) {
                return "true".equals(contentResolverM50883i.getType(Uri.parse(m50889w() + str2 + "?rit=" + String.valueOf(str))));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50886vf() {
        return m50885t("isSilent");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50879a() {
        return m50885t("isAggSilent");
    }

    /* JADX INFO: renamed from: t */
    public static boolean m50885t(String str) {
        if (C9390c.getContext() == null) {
            return false;
        }
        try {
            ContentResolver contentResolverM50883i = m50883i();
            if (contentResolverM50883i != null) {
                return "true".equals(contentResolverM50883i.getType(Uri.parse(m50889w() + str)));
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    public static String m50884t() {
        return m50882dt("maxRit");
    }

    /* JADX INFO: renamed from: dt */
    public static String m50881dt() {
        return m50882dt("maxAggRit");
    }

    /* JADX INFO: renamed from: dt */
    public static String m50882dt(String str) {
        if (C9390c.getContext() == null) {
            return null;
        }
        try {
            ContentResolver contentResolverM50883i = m50883i();
            if (contentResolverM50883i != null) {
                return contentResolverM50883i.getType(Uri.parse(m50889w() + str));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private static String m50889w() {
        return C7671i.f32713a + "/t_frequent/";
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
        this.f47405vf = context;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return "t_frequent";
    }

    private Context getContext() {
        Context context = this.f47405vf;
        return context == null ? C9390c.getContext() : context;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        String str = uri.getPath().split("/")[2];
        if ("checkFrequency".equals(str)) {
            return C9504i.m45456vf().m45449vf(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isSilent".equals(str)) {
            return C9504i.m45456vf().m45446dt() ? "true" : "false";
        }
        if ("maxRit".equals(str)) {
            return C9504i.m45456vf().m45447i();
        }
        if ("checkAggFrequency".equals(str)) {
            return C9506vf.m45463vf().m45449vf(uri.getQueryParameter("rit")) ? "true" : "false";
        }
        if ("isAggSilent".equals(str)) {
            return C9506vf.m45463vf().m45446dt() ? "true" : "false";
        }
        if ("maxAggRit".equals(str)) {
            return C9506vf.m45463vf().m45447i();
        }
        return null;
    }
}
