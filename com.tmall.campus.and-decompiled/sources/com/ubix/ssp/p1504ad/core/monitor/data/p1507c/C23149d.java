package com.ubix.ssp.p1504ad.core.monitor.data.p1507c;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.ubix.ssp.p1504ad.p1509e.p1520r.C23217h;
import com.ubix.ssp.p1504ad.p1509e.p1520r.p1524t.C23231a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1528b.C23252a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1528b.C23253b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23322m;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.monitor.data.c.d */
/* JADX INFO: loaded from: classes7.dex */
public class C23149d extends AbstractC23146a {
    public C23149d(Context context) {
        super(context);
        this.f71710a = "EventDataOperation";
    }

    @Override // com.ubix.ssp.p1504ad.core.monitor.data.p1507c.AbstractC23146a
    /* JADX INFO: renamed from: a */
    public int mo78884a(Uri uri, JSONObject jSONObject) {
        try {
            if (m78883a(uri) != 0) {
                return -2;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("data", jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
            contentValues.put(ooOOO0Oo.OooOo0, Long.valueOf(System.currentTimeMillis()));
            this.f71711b.insert(uri, contentValues);
            return 0;
        } catch (Throwable th) {
            C23217h.m79523a(this.f71710a, th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public C23253b m78899a(List<C23252a> list) {
        C23253b c23253b = new C23253b();
        try {
            c23253b.ubixTxClientId = C23231a.m79598f().m79603e();
            c23253b.ubixTxOaid = C23231a.m79598f().m79605h();
            c23253b.ubixTxAndroidId = C23231a.m79598f().m79599a();
            c23253b.ubixTxAppId = C23231a.m79598f().m79600b();
            c23253b.ubixTxEnv = 0;
            c23253b.ubixTxUploadTime = System.currentTimeMillis();
            c23253b.ubixTxOsType = C23231a.m79598f().m79606i();
            c23253b.ubixTxOsVersion = C23231a.m79598f().m79607j();
            c23253b.ubixTxSdkVersion = C23231a.m79598f().m79609l();
            c23253b.ubixTxAppVersion = C23231a.m79598f().m79601c();
            c23253b.ubixTxPackageName = C23231a.m79598f().m79608k();
            c23253b.ubixTxDeviceBrand = C23231a.m79598f().m79602d();
            c23253b.ubixTxDeviceModel = C23231a.m79598f().m79604g();
            c23253b.ubixTxEvents = (C23252a[]) list.toArray(c23253b.ubixTxEvents);
        } catch (Exception e) {
            e.printStackTrace();
        }
        C23329t.m80216b(c23253b.toString());
        return c23253b;
    }

    @Override // com.ubix.ssp.p1504ad.core.monitor.data.p1507c.AbstractC23146a
    /* JADX INFO: renamed from: a */
    public void mo78887a(Uri uri, String str) {
        super.mo78887a(uri, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082 A[PHI: r1 r8 r9
  0x0082: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v11 java.lang.String) binds: [B:33:0x0080, B:25:0x0070] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r8v3 android.database.Cursor) = (r8v2 android.database.Cursor), (r8v6 android.database.Cursor) binds: [B:33:0x0080, B:25:0x0070] A[DONT_GENERATE, DONT_INLINE]
  0x0082: PHI (r9v7 java.lang.String) = (r9v6 java.lang.String), (r9v14 java.lang.String) binds: [B:33:0x0080, B:25:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0091  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r0v2 */
    @Override // com.ubix.ssp.p1504ad.core.monitor.data.p1507c.AbstractC23146a
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] mo78888a(Uri uri, int i) throws Throwable {
        Cursor cursorQuery;
        String strM80138b;
        String string;
        ?? r0 = 0;
        try {
            try {
                cursorQuery = this.f71711b.query(uri, null, null, null, "created_at ASC LIMIT " + i);
                if (cursorQuery != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        string = null;
                        while (cursorQuery.moveToNext()) {
                            if (cursorQuery.isLast()) {
                                string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                            }
                            try {
                                C23252a c23252aM78900b = m78900b(m78886a(cursorQuery.getString(cursorQuery.getColumnIndex("data"))));
                                if (c23252aM78900b != null) {
                                    arrayList.add(c23252aM78900b);
                                }
                            } catch (Exception e) {
                                C23217h.m79522a(e);
                            }
                        }
                        strM80138b = C23322m.m80128b().m80138b(AbstractC23259f.toByteArray(m78899a(arrayList)));
                    } catch (SQLiteException e2) {
                        e = e2;
                        C23217h.m79524a(this.f71710a, "Could not pull records for SensorsData out of database events. Waiting to send.", e);
                        strM80138b = null;
                        string = null;
                        if (cursorQuery != null) {
                        }
                    }
                } else {
                    strM80138b = null;
                    string = null;
                }
            } catch (Throwable th) {
                th = th;
                r0 = uri;
                if (r0 != 0) {
                    r0.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
            }
            throw th;
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (string != null) {
            return new String[]{string, strM80138b, "1"};
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C23252a m78900b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDKEvent");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("md_event");
                if (!TextUtils.isEmpty(strOptString)) {
                    return C23252a.parseFrom(C23322m.m80127a().m80131a(strOptString));
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("AppCrashed");
            if (jSONObjectOptJSONObject2 == null || TextUtils.isEmpty(jSONObjectOptJSONObject2.optString("app_crashed_reason"))) {
                return null;
            }
            return new C23252a();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
