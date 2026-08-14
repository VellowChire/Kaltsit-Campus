package com.ubixnow.ooooo;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.text.TextUtils;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import com.ubixnow.core.api.UMNConfigUserInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: compiled from: EventDataOperation.java */
/* JADX INFO: loaded from: classes8.dex */
public class ooOOO00O extends oO0O0Oo0 {
    public ooOOO00O(Context context) {
        super(context);
        this.OooO00o = "EventDataOperation";
    }

    @Override // com.ubixnow.ooooo.oO0O0Oo0
    public int OooO00o(Uri uri, JSONObject jSONObject) {
        try {
            if (OooO00o(uri) != 0) {
                return -2;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("data", jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
            contentValues.put(ooOOO0Oo.OooOo0, Long.valueOf(System.currentTimeMillis()));
            this.OooO0O0.insert(uri, contentValues);
            return 0;
        } catch (Throwable th) {
            oOo0000O.OooO00o(this.OooO00o, th.getMessage());
            return 0;
        }
    }

    public ooo0Oo0 OooO0O0(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("SDKEvent");
            if (jSONObjectOptJSONObject != null) {
                String strOptString = jSONObjectOptJSONObject.optString("md_event");
                if (!TextUtils.isEmpty(strOptString)) {
                    return ooo0Oo0.OooO00o(oO00O0oO.OooO00o().OooO00o(strOptString));
                }
            }
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("AppCrashed");
            if (jSONObjectOptJSONObject2 == null) {
                return null;
            }
            String strOptString2 = jSONObjectOptJSONObject2.optString("app_crashed_reason");
            if (TextUtils.isEmpty(strOptString2)) {
                return null;
            }
            if (oO00o00O.OooO00o) {
                oO00o00O.OooO0O0("----app_crashed_reason----:", strOptString2);
            }
            ooo0Oo0 ooo0oo0 = new ooo0Oo0();
            ooo0oo0.OooO0o0 = o0O0o.o000O0oo;
            ooo0oo0.OooOOo = "700000";
            ooo0oo0.OooO0OO = jSONObjectOptJSONObject2.optLong("app_crashed_time");
            if (!TextUtils.isEmpty(jSONObjectOptJSONObject2.optString(o0O0o.o000o0o))) {
                ooo0oo0.OooOOOo = jSONObjectOptJSONObject2.optString(o0O0o.o000o0o);
            }
            if (!TextUtils.isEmpty(jSONObjectOptJSONObject2.optString(o0O0o.o000Oo0O))) {
                ooo0oo0.OooOO0 = jSONObjectOptJSONObject2.optString(o0O0o.o000Oo0O);
            }
            ooo0oo0.OooOOoo = strOptString2;
            ooo0oo0.OooO0Oo = UUID.randomUUID().toString().replace("-", "");
            if (!TextUtils.isEmpty(jSONObjectOptJSONObject2.optString("app_crashed_type"))) {
                ooo0oo0.OoooOOo = jSONObjectOptJSONObject2.optString("app_crashed_type");
            }
            HashMap map = new HashMap();
            map.put("oaid", C23661v.OooO00o().OooO0O0);
            map.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, C23661v.OooO00o().OooOO0O);
            map.put(Constants.KEY_CONN_TYPE, C23661v.OooO00o().OooOOo0 + "");
            map.put("model", C23661v.OooO00o().OooO0Oo);
            ooo0oo0.OooOo0O = map;
            return ooo0oo0;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.ubixnow.ooooo.oO0O0Oo0
    public int OooO00o(Uri uri, ContentValues contentValues) {
        try {
            if (OooO00o(uri) != 0) {
                return -2;
            }
            this.OooO0O0.insert(uri, contentValues);
            return 0;
        } catch (Exception e) {
            oOo0000O.OooO00o(e);
            return 0;
        }
    }

    public C23652o OooO00o(List<ooo0Oo0> list) {
        C23661v c23661vOooO00o = C23661v.OooO00o().OooO00o(false);
        C23652o c23652o = new C23652o();
        try {
            c23652o.OooO0OO = c23661vOooO00o.OooOo0 + "";
            String str = C23662w.OooOo0o;
            if (str == null) {
                str = "";
            }
            c23652o.OooO0Oo = str;
            c23652o.OooO0oO = 0;
            c23652o.OooO0o = (ooo0Oo0[]) list.toArray(c23652o.OooO0o);
            c23652o.OooO0o0 = System.currentTimeMillis();
            c23652o.OooO0oo = c23661vOooO00o.OooO0oo + "";
            c23652o.OooO = c23661vOooO00o.OooOO0 + "";
            c23652o.OooOO0 = o0000O0.OooO0O0;
            c23652o.OooOO0O = c23661vOooO00o.OooOo0O + "";
            c23652o.OooOOO = c23661vOooO00o.OooOo0o + "";
            c23652o.OooOO0o = c23661vOooO00o.OooOO0o + "";
            c23652o.OooOOO0 = c23661vOooO00o.OooO0Oo + "";
            c23652o.OooOOOO = c23661vOooO00o.OooO0OO + "";
            c23652o.OooOOo0 = c23661vOooO00o.OooO0O0;
            UMNConfigUserInfo uMNConfigUserInfo = o0000O0O.OooO0o0;
            if (uMNConfigUserInfo != null) {
                c23652o.OooOOoo = uMNConfigUserInfo.getUserId();
                c23652o.OooOo0O = o0000O0O.OooO0o0.getAge() + "";
                c23652o.OooOo0o = o0000O0O.OooO0o0.getGender() + "";
                c23652o.OooOo00 = o0000O0O.OooO0o0.getChannel();
                c23652o.OooOo0 = o0000O0O.OooO0o0.getSubChannel();
                c23652o.OooOo = o0000O0O.OooO0o0.getSubScriber() + "";
                c23652o.OooOoO0 = o0000O0O.OooO0o0.getPubSegmentId();
                try {
                    if (o0000O0O.OooO0o0.getCustomUserInfo() != null && o0000O0O.OooO0o0.getCustomUserInfo().size() > 0) {
                        c23652o.OooOoO = new JSONObject((Map<?, ?>) o0000O0O.OooO0o0.getCustomUserInfo()).toString();
                    }
                } catch (Exception e) {
                    oO00o00O.OooO00o(e);
                }
            }
            if (oO00o00O.OooO00o) {
                try {
                    oO00o00O.OooO0OO(oO00o00O.OooO0OO("b10"), o0OO000o.OooO00o(oO00o00O.OooO0OO("b9"), new String[]{c23652o.OooO0OO, c23652o.OooO0Oo, String.valueOf(c23652o.OooO0oO), String.valueOf(c23652o.OooO0o0), c23652o.OooO0oo, c23652o.OooO, c23652o.OooOO0, c23652o.OooOO0O, c23652o.OooOO0o, c23652o.OooOOO0, c23652o.OooOOO, c23652o.OooOOOO, c23652o.OooOOo0, c23652o.OooOOoo, c23652o.OooOo00, c23652o.OooOo0, c23652o.OooOo0O, c23652o.OooOo0o, c23652o.OooOo, c23652o.OooOoO0, oO000Oo0.OooO0OO(c23652o.OooOoO)}));
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        } catch (Exception e3) {
            oO00o00O.OooO00o(e3);
        }
        return c23652o;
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
    /* JADX WARN: Type inference failed for: r7v0, types: [com.ubixnow.ooooo.oO0O0Oo0, com.ubixnow.ooooo.ooOOO00O] */
    @Override // com.ubixnow.ooooo.oO0O0Oo0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String[] OooO00o(Uri uri, int i) throws Throwable {
        Cursor cursorQuery;
        String strOooO0O0;
        String string;
        ?? r0 = 0;
        try {
            try {
                cursorQuery = this.OooO0O0.query(uri, null, null, null, "created_at ASC LIMIT " + i);
                if (cursorQuery != null) {
                    try {
                        ArrayList arrayList = new ArrayList();
                        string = null;
                        while (cursorQuery.moveToNext()) {
                            if (cursorQuery.isLast()) {
                                string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                            }
                            try {
                                ooo0Oo0 ooo0oo0OooO0O0 = OooO0O0(OooO00o(cursorQuery.getString(cursorQuery.getColumnIndex("data"))));
                                if (ooo0oo0OooO0O0 != null) {
                                    arrayList.add(ooo0oo0OooO0O0);
                                }
                            } catch (Exception e) {
                                oOo0000O.OooO00o(e);
                            }
                        }
                        strOooO0O0 = oO00O0oO.OooO0O0().OooO0O0(oO0o0o.OooO00o(OooO00o(arrayList)));
                    } catch (SQLiteException e2) {
                        e = e2;
                        oOo0000O.OooO0O0(this.OooO00o, "Could not pull records for SensorsData out of database events. Waiting to send.", e);
                        strOooO0O0 = null;
                        string = null;
                        if (cursorQuery != null) {
                        }
                    }
                } else {
                    strOooO0O0 = null;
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
            return new String[]{string, strOooO0O0, "1"};
        }
        return null;
    }

    @Override // com.ubixnow.ooooo.oO0O0Oo0
    public void OooO00o(Uri uri, String str) {
        super.OooO00o(uri, str);
    }
}
