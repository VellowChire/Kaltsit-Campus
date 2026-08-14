package com.byazt.wft;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.byazt.p336dv.C7567vf;
import com.byazt.p364fe.C7762a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wft.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 832, 15})
public class C10438t {

    /* JADX INFO: renamed from: a */
    public static boolean f47465a = false;

    /* JADX INFO: renamed from: dt */
    public static long f47466dt = 0;

    /* JADX INFO: renamed from: t */
    public static Map<Integer, String> f47467t = null;

    /* JADX INFO: renamed from: vf */
    public static String f47468vf = "SettingRitRepertoryImpl";

    /* JADX INFO: renamed from: vf */
    public static boolean m50963vf() {
        return f47465a;
    }

    /* JADX INFO: renamed from: a */
    public static void m50949a() {
        f47465a = true;
    }

    /* JADX INFO: renamed from: t */
    public static String m50955t() {
        return "CREATE TABLE IF NOT EXISTS setting_rit (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT UNIQUE,value TEXT,slot TEXT,config TEXT,preview_ads TEXT)";
    }

    /* JADX INFO: renamed from: vf */
    public static String m50958vf(int i, String str) {
        if (f47467t == null || System.currentTimeMillis() - f47466dt > 2000) {
            f47466dt = System.currentTimeMillis();
            f47467t = m50952dt();
        }
        Map<Integer, String> map = f47467t;
        if (map != null && !map.containsKey(Integer.valueOf(i))) {
            return str;
        }
        try {
            String strM41161t = C8831vf.m41161t(map.get(Integer.valueOf(i)));
            return "null".equals(strM41161t) ? "" : strM41161t;
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: dt */
    private static Map<Integer, String> m50952dt() {
        HashMap map = new HashMap();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = C7567vf.query(C9390c.getContext(), "setting_global_info", new String[]{"_id", "value"}, null, null, null, null, null);
                if (cursorQuery == null) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return map;
                }
                while (cursorQuery.moveToNext()) {
                    try {
                        int i = cursorQuery.getInt(cursorQuery.getColumnIndex("_id"));
                        String string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
                        Integer numValueOf = Integer.valueOf(i);
                        if (string == null) {
                            string = "";
                        }
                        map.put(numValueOf, string);
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                if (0 != 0) {
                }
                return map;
            }
            cursorQuery.close();
            return map;
        } catch (Throwable th) {
            if (0 != 0) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, String> m50959vf(String str) throws JSONException {
        JSONObject jSONObjectM50948a = m50948a(str);
        HashMap map = null;
        if (jSONObjectM50948a == null) {
            return null;
        }
        String strOptString = jSONObjectM50948a.optString("ext");
        if (TextUtils.isEmpty(strOptString)) {
            return null;
        }
        try {
            HashMap map2 = new HashMap();
            try {
                JSONObject jSONObjectOptJSONObject = new JSONObject(strOptString).optJSONObject("headers");
                if (jSONObjectOptJSONObject == null) {
                    return null;
                }
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map2.put(next, jSONObjectOptJSONObject.optString(next));
                }
                return map2;
            } catch (Exception unused) {
                map = map2;
                return map;
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m50948a(String str) throws JSONException {
        String string;
        int columnIndex;
        if (!m50963vf()) {
            return null;
        }
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
        try {
            if (cursorQuery.moveToNext() && (columnIndex = cursorQuery.getColumnIndex(WeexContainerFragment.KEY_CONFIG)) >= 0) {
                string = cursorQuery.getString(columnIndex);
            } else {
                string = "";
            }
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(C8831vf.m41161t(string));
            }
        } finally {
            try {
            } finally {
                try {
                    cursorQuery.close();
                } catch (Throwable unused) {
                }
            }
        }
        try {
            cursorQuery.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m50962vf(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectM50948a = m50948a(str);
        if (jSONObjectM50948a == null) {
            return;
        }
        String strOptString = jSONObjectM50948a.optString(oO00OOOo.OooO0OO);
        String strOptString2 = jSONObjectM50948a.optString(InnoMain.INNO_KEY_CID);
        String strOptString3 = jSONObjectM50948a.optString("ext");
        if (!TextUtils.isEmpty(strOptString)) {
            jSONObject.put(MediationConstant.EXTRA_ADID, strOptString);
        }
        if (!TextUtils.isEmpty(strOptString2)) {
            jSONObject.put("creative_id", strOptString2);
        }
        if (TextUtils.isEmpty(strOptString3)) {
            return;
        }
        jSONObject.put("ext", strOptString3);
    }

    /* JADX INFO: renamed from: a */
    public static void m50951a(JSONObject jSONObject, String str) throws JSONException {
        JSONObject jSONObjectM50956t;
        if ((jSONObject == null && TextUtils.isEmpty(str)) || (jSONObjectM50956t = m50956t(str)) == null) {
            return;
        }
        if (jSONObjectM50956t.has("preview_ads_save_time") && System.currentTimeMillis() - jSONObjectM50956t.optLong("preview_ads_save_time") > C12930bg.f54279s) {
            m50953dt(str);
            return;
        }
        if (jSONObjectM50956t.has("image_mode")) {
            jSONObject.put("image_mode", jSONObjectM50956t.optString("image_mode"));
        }
        if (jSONObjectM50956t.has("preview_extra")) {
            jSONObject.put("preview_extra", jSONObjectM50956t.optString("preview_extra"));
        }
        if (jSONObjectM50956t.has("preview_ads")) {
            jSONObject.put("preview_ads", jSONObjectM50956t.optJSONObject("preview_ads"));
        }
    }

    /* JADX INFO: renamed from: t */
    public static JSONObject m50956t(String str) throws JSONException {
        String string;
        int columnIndex;
        if (!m50963vf()) {
            return null;
        }
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery == null || cursorQuery.getCount() <= 0) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            return null;
        }
        try {
            if (cursorQuery.moveToNext() && (columnIndex = cursorQuery.getColumnIndex("preview_ads")) >= 0) {
                string = cursorQuery.getString(columnIndex);
            } else {
                string = "";
            }
            if (!TextUtils.isEmpty(string)) {
                return new JSONObject(C8831vf.m41161t(string));
            }
        } finally {
            try {
            } finally {
                try {
                    cursorQuery.close();
                } catch (Throwable unused) {
                }
            }
        }
        try {
            cursorQuery.close();
        } catch (Throwable unused2) {
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    public static void m50953dt(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("preview_ads", "");
            C7567vf.update(C9390c.getContext(), "setting_rit", contentValues, "rit=?", new String[]{str});
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m50961vf(String str, JSONObject jSONObject) {
        if (!m50963vf() || TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        boolean z = cursorQuery != null && cursorQuery.getCount() > 0;
        if (cursorQuery != null) {
            try {
                cursorQuery.close();
            } catch (Throwable unused) {
            }
        }
        JSONObject jSONObjectM41167vf = C8831vf.m41167vf(jSONObject);
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", str);
        contentValues.put("value", jSONObjectM41167vf.toString());
        if (z) {
            C7567vf.update(C9390c.getContext(), "setting_rit", contentValues, "rit=?", new String[]{str});
        } else {
            C7567vf.insert(C9390c.getContext(), "setting_rit", contentValues);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m50960vf(C7762a c7762a) {
        if (m50963vf()) {
            String strMo28810dt = c7762a.mo28810dt();
            if (m50954i(strMo28810dt)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("img_width", c7762a.mo28828w());
                    jSONObject.put("img_height", c7762a.mo28820mj());
                    jSONObject.put("express_width", c7762a.mo28830y());
                    jSONObject.put("express_height", c7762a.mo28813g());
                    jSONObject.put("ad_count", c7762a.mo28818l());
                } catch (JSONException e) {
                    C8826qa.m41139vf(e);
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit", strMo28810dt);
                contentValues.put("slot", C8831vf.m41160a(jSONObject.toString()));
                C7567vf.update(C9390c.getContext(), "setting_rit", contentValues, "rit=?", new String[]{strMo28810dt});
            }
        }
    }

    public static void delete(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7567vf.delete(C9390c.getContext(), "setting_rit", "rit=?", new String[]{str});
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX INFO: renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean m50954i(String str) {
        boolean z;
        Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "setting_rit", null, "rit=?", new String[]{str}, null, null, null);
        if (cursorQuery != null) {
            try {
                z = cursorQuery.getCount() > 0;
            } finally {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public static void m50950a(int i, String str) {
        if (m50963vf()) {
            if (TextUtils.isEmpty(str)) {
                str = "null";
            }
            try {
                C7567vf.m32373vf(C9390c.getContext(), "INSERT OR REPLACE INTO setting_base_info (_id, value) VALUES (" + i + ", '" + C8831vf.m41160a(str) + "')", "setting_base_info");
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public static void m50957t(int i, String str) {
        if (m50963vf()) {
            if (TextUtils.isEmpty(str)) {
                str = "null";
            }
            Cursor cursorQuery = C7567vf.query(C9390c.getContext(), "setting_global_info", null, "_id=?", new String[]{String.valueOf(i)}, null, null, null);
            boolean z = cursorQuery != null && cursorQuery.getCount() > 0;
            if (cursorQuery != null) {
                try {
                    cursorQuery.close();
                } catch (Exception unused) {
                }
            }
            String strM41160a = C8831vf.m41160a(str);
            ContentValues contentValues = new ContentValues();
            contentValues.put("_id", Integer.valueOf(i));
            contentValues.put("value", strM41160a);
            if (z) {
                C7567vf.update(C9390c.getContext(), "setting_global_info", contentValues, "_id=?", new String[]{String.valueOf(i)});
            } else {
                C7567vf.insert(C9390c.getContext(), "setting_global_info", contentValues);
            }
        }
    }
}
