package com.kuaishou.weapon.p887p0;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.media.RingtoneManager;
import android.net.Uri;
import android.provider.MediaStore;
import java.util.zip.CRC32;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bp */
/* JADX INFO: loaded from: classes5.dex */
public class C12939bp {

    /* JADX INFO: renamed from: a */
    public static final String f54301a = "7";

    /* JADX INFO: renamed from: b */
    public static final String f54302b = "6";

    /* JADX INFO: renamed from: c */
    public static final String f54303c = "5";

    /* JADX INFO: renamed from: d */
    public static final String f54304d = "4";

    /* JADX INFO: renamed from: e */
    public static final String f54305e = "3";

    /* JADX INFO: renamed from: f */
    public static final String f54306f = "2";

    /* JADX INFO: renamed from: g */
    public static final String f54307g = "1";

    /* JADX WARN: Removed duplicated region for block: B:64:0x02a4  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONArray m58335a(Context context) throws Throwable {
        Cursor cursor;
        Cursor cursor2;
        CRC32 crc32;
        ContentResolver contentResolver;
        Cursor cursorQuery;
        String str;
        String str2;
        String str3;
        String str4;
        Uri uri;
        String str5;
        Object obj;
        Object obj2;
        JSONArray jSONArray;
        JSONArray jSONArray2;
        JSONArray jSONArray3 = new JSONArray();
        try {
            try {
                crc32 = new CRC32();
                contentResolver = context.getContentResolver();
                cursorQuery = contentResolver.query(RingtoneManager.getActualDefaultRingtoneUri(context.getApplicationContext(), 1), null, null, null, null);
            } catch (Throwable th) {
                th = th;
                cursor = null;
            }
            try {
                try {
                    if (cursorQuery.moveToNext()) {
                        JSONObject jSONObject = new JSONObject();
                        crc32.update(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_data")).getBytes());
                        jSONObject.put("5", Long.toHexString(crc32.getValue()));
                        jSONObject.put("4", cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date_added")));
                        jSONObject.put("3", cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date_modified")));
                        jSONObject.put("2", "1");
                        jSONObject.put("1", "0");
                        jSONArray3.put(jSONObject);
                    }
                    cursorQuery.close();
                    Cursor cursorQuery2 = contentResolver.query(RingtoneManager.getActualDefaultRingtoneUri(context.getApplicationContext(), 2), null, null, null, null);
                    if (cursorQuery2.moveToNext()) {
                        JSONObject jSONObject2 = new JSONObject();
                        str2 = "_data";
                        crc32.update(cursorQuery2.getString(cursorQuery2.getColumnIndexOrThrow(str2)).getBytes());
                        jSONObject2.put("5", Long.toHexString(crc32.getValue()));
                        jSONObject2.put("4", cursorQuery2.getInt(cursorQuery2.getColumnIndexOrThrow("date_added")));
                        jSONObject2.put("3", cursorQuery2.getInt(cursorQuery2.getColumnIndexOrThrow("date_modified")));
                        str = "2";
                        jSONObject2.put(str, "1");
                        jSONObject2.put("1", "1");
                        jSONArray3.put(jSONObject2);
                    } else {
                        str = "2";
                        str2 = "_data";
                    }
                    cursorQuery2.close();
                    String str6 = str;
                    str3 = str2;
                    Cursor cursorQuery3 = contentResolver.query(RingtoneManager.getActualDefaultRingtoneUri(context.getApplicationContext(), 4), null, null, null, null);
                    if (cursorQuery3.moveToNext()) {
                        JSONObject jSONObject3 = new JSONObject();
                        crc32.update(cursorQuery3.getString(cursorQuery3.getColumnIndexOrThrow(str3)).getBytes());
                        jSONObject3.put("5", Long.toHexString(crc32.getValue()));
                        jSONObject3.put("4", cursorQuery3.getInt(cursorQuery3.getColumnIndexOrThrow("date_added")));
                        jSONObject3.put("3", cursorQuery3.getInt(cursorQuery3.getColumnIndexOrThrow("date_modified")));
                        str4 = str6;
                        jSONObject3.put(str4, "1");
                        jSONObject3.put("1", str4);
                        jSONArray3.put(jSONObject3);
                    } else {
                        str4 = str6;
                    }
                    cursorQuery3.close();
                    uri = MediaStore.Audio.Media.INTERNAL_CONTENT_URI;
                    str5 = str4;
                    Cursor cursorQuery4 = contentResolver.query(uri, null, "is_ringtone= ? ", new String[]{"1"}, "date_added");
                    if (cursorQuery4.moveToNext()) {
                        JSONObject jSONObject4 = new JSONObject();
                        crc32.update(cursorQuery4.getString(cursorQuery4.getColumnIndexOrThrow(str3)).getBytes());
                        jSONObject4.put("5", Long.toHexString(crc32.getValue()));
                        jSONObject4.put("4", cursorQuery4.getInt(cursorQuery4.getColumnIndexOrThrow("date_added")));
                        jSONObject4.put("3", cursorQuery4.getInt(cursorQuery4.getColumnIndexOrThrow("date_modified")));
                        obj = "0";
                        jSONObject4.put(str5, obj);
                        jSONObject4.put("1", obj);
                        jSONArray3.put(jSONObject4);
                    } else {
                        obj = "0";
                    }
                    cursorQuery4.close();
                    obj2 = obj;
                    try {
                        cursorQuery = contentResolver.query(uri, null, "is_notification= ? ", new String[]{"1"}, "date_added");
                        try {
                            if (cursorQuery.moveToNext()) {
                                JSONObject jSONObject5 = new JSONObject();
                                crc32.update(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str3)).getBytes());
                                jSONObject5.put("5", Long.toHexString(crc32.getValue()));
                                jSONObject5.put("4", cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date_added")));
                                jSONObject5.put("3", cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date_modified")));
                                jSONObject5.put(str5, obj2);
                                jSONObject5.put("1", "1");
                                jSONArray = jSONArray3;
                                try {
                                    jSONArray.put(jSONObject5);
                                } catch (Exception unused) {
                                    jSONArray3 = jSONArray;
                                    cursor2 = cursorQuery;
                                    if (cursor2 != null) {
                                        cursor2.close();
                                    }
                                    return jSONArray3;
                                }
                            } else {
                                jSONArray = jSONArray3;
                            }
                            cursorQuery.close();
                            try {
                                jSONArray2 = jSONArray;
                            } catch (Exception unused2) {
                                jSONArray3 = jSONArray;
                            }
                        } catch (Exception unused3) {
                            jSONArray3 = jSONArray3;
                        }
                    } catch (Exception unused4) {
                        jSONArray3 = jSONArray3;
                    }
                } catch (Exception unused5) {
                }
            } catch (Throwable th2) {
                th = th2;
                cursor = cursorQuery;
                if (cursor != null) {
                    cursor.close();
                }
                throw th;
            }
        } catch (Exception unused6) {
        }
        try {
            cursorQuery = contentResolver.query(uri, null, "is_alarm= ? ", new String[]{"1"}, "date_added");
            try {
                if (cursorQuery.moveToNext()) {
                    JSONObject jSONObject6 = new JSONObject();
                    crc32.update(cursorQuery.getString(cursorQuery.getColumnIndexOrThrow(str3)).getBytes());
                    jSONObject6.put("5", Long.toHexString(crc32.getValue()));
                    jSONObject6.put("4", cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date_added")));
                    jSONObject6.put("3", cursorQuery.getInt(cursorQuery.getColumnIndexOrThrow("date_modified")));
                    jSONObject6.put(str5, obj2);
                    jSONObject6.put("1", str5);
                    jSONArray3 = jSONArray2;
                    jSONArray3.put(jSONObject6);
                } else {
                    jSONArray3 = jSONArray2;
                }
                cursorQuery.close();
            } catch (Exception unused7) {
                jSONArray3 = jSONArray2;
                cursor2 = cursorQuery;
                if (cursor2 != null) {
                }
            }
        } catch (Exception unused8) {
            jSONArray3 = jSONArray2;
            cursor2 = null;
            if (cursor2 != null) {
            }
        }
        return jSONArray3;
    }
}
