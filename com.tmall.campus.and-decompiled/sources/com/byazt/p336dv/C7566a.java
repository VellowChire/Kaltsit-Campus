package com.byazt.p336dv;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.hel.C8116dt;
import com.byazt.p343ed.C7622dt;
import com.byazt.p343ed.C7623t;
import com.byazt.p343ed.C7624vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dv.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 754, 63})
public class C7566a implements C8116dt.vf {

    /* JADX INFO: renamed from: vf */
    public Context f32118vf;

    @Override // com.byazt.hel.C8116dt.vf
    public void init() {
    }

    @Override // com.byazt.hel.C8116dt.vf
    public void injectContext(Context context) {
        this.f32118vf = context;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getTableName() {
        return "t_db";
    }

    /* JADX INFO: renamed from: vf */
    private boolean m32368vf(Uri uri) {
        return uri == null || TextUtils.isEmpty(uri.getPath());
    }

    private Context getContext() {
        Context context = this.f32118vf;
        return context == null ? C9390c.getContext() : context;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Cursor query(Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        if (m32368vf(uri)) {
            return null;
        }
        String[] strArrSplit = uri.getPath().split("/");
        if (strArrSplit == null || strArrSplit.length < 4) {
            return null;
        }
        String str3 = strArrSplit[2];
        String str4 = strArrSplit[3];
        C7622dt c7622dtM32367vf = m32367vf(str3);
        if (c7622dtM32367vf != null) {
            return c7622dtM32367vf.query(str4, strArr, str, strArr2, null, null, str2);
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private C7622dt m32367vf(String str) {
        if ("ttopensdk.db".equals(str)) {
            return C7623t.m33008vf(getContext()).m33000vf();
        }
        if ("ttopensdk2.db".equals(str)) {
            return C7624vf.m33009vf(getContext()).m33000vf();
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public String getType(Uri uri) {
        String[] strArrSplit;
        if (!m32368vf(uri) && (strArrSplit = uri.getPath().split("/")) != null && strArrSplit.length >= 5) {
            String str = strArrSplit[2];
            String str2 = strArrSplit[4];
            C7622dt c7622dtM32367vf = m32367vf(str);
            if (c7622dtM32367vf != null) {
                if ("execSQL".equals(str2)) {
                    String queryParameter = uri.getQueryParameter("sql");
                    if (!TextUtils.isEmpty(queryParameter)) {
                        c7622dtM32367vf.m33007vf(Uri.decode(queryParameter));
                    }
                } else if ("transactionBegin".equals(str2)) {
                    c7622dtM32367vf.m33005t();
                } else if ("transactionSetSuccess".equals(str2)) {
                    c7622dtM32367vf.m33003dt();
                } else if ("transactionEnd".equals(str2)) {
                    c7622dtM32367vf.m33004i();
                }
            }
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public Uri insert(Uri uri, ContentValues contentValues) throws Exception {
        String[] strArrSplit;
        if (!m32368vf(uri) && (strArrSplit = uri.getPath().split("/")) != null && strArrSplit.length >= 4) {
            String str = strArrSplit[2];
            String str2 = strArrSplit[3];
            C7622dt c7622dtM32367vf = m32367vf(str);
            if (c7622dtM32367vf != null) {
                c7622dtM32367vf.insert(str2, null, contentValues);
            }
        }
        return null;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int delete(Uri uri, String str, String[] strArr) throws Exception {
        String[] strArrSplit;
        if (!m32368vf(uri) && (strArrSplit = uri.getPath().split("/")) != null && strArrSplit.length >= 4) {
            String str2 = strArrSplit[2];
            String str3 = strArrSplit[3];
            C7622dt c7622dtM32367vf = m32367vf(str2);
            if (c7622dtM32367vf != null) {
                c7622dtM32367vf.delete(str3, str, strArr);
            }
        }
        return 0;
    }

    @Override // com.byazt.hel.C8116dt.vf
    public int update(Uri uri, ContentValues contentValues, String str, String[] strArr) throws Exception {
        String[] strArrSplit;
        if (!m32368vf(uri) && (strArrSplit = uri.getPath().split("/")) != null && strArrSplit.length >= 4) {
            String str2 = strArrSplit[2];
            String str3 = strArrSplit[3];
            C7622dt c7622dtM32367vf = m32367vf(str2);
            if (c7622dtM32367vf != null) {
                c7622dtM32367vf.update(str3, contentValues, str, strArr);
            }
        }
        return 0;
    }
}
