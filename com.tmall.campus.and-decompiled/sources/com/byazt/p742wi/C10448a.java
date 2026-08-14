package com.byazt.p742wi;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p536na.C9080dt;
import com.byazt.p536na.C9082mj;
import com.byazt.p545nl.C9158vf;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9552ju;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import kotlin.jvm.internal.LongCompanionObject;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wi.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 107, 63})
public class C10448a {

    /* JADX INFO: renamed from: t */
    public static final a[] f47523t;

    /* JADX INFO: renamed from: w */
    public static final AbstractC10455vf[] f47525w;

    /* JADX INFO: renamed from: dt */
    public final C9080dt f47526dt;

    /* JADX INFO: renamed from: i */
    public final vf f47527i;

    /* JADX INFO: renamed from: mj */
    public String f47528mj;

    /* JADX INFO: renamed from: vf */
    public static final int[] f47524vf = {1};

    /* JADX INFO: renamed from: a */
    public static final HashMap<String, AbstractC10455vf> f47522a = new HashMap<>();

    static {
        m51012vf(new C10451g());
        m51012vf(new C10456w(true));
        m51012vf(new C10450fo());
        m51012vf(new C10457y());
        AbstractC10455vf[] abstractC10455vfArr = {new C10454t(), new C10452i(null, false, null), new C10449dt("", new JSONObject())};
        f47525w = abstractC10455vfArr;
        for (int i = 0; i < 3; i++) {
            m51012vf(abstractC10455vfArr[i]);
        }
        f47523t = new a[]{new a(), new a(), new a()};
    }

    /* JADX INFO: renamed from: vf */
    private String m51008vf(String str, boolean z) {
        StringBuilder sb = new StringBuilder("SELECT * FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' ORDER BY ");
        sb.append(z ? "session_id," : "");
        sb.append("duration DESC LIMIT 500");
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private String m51003a(String str, boolean z) {
        StringBuilder sb = new StringBuilder("DELETE FROM page WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append(DXBindingXConstant.SINGLE_QUOTE);
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private String m51006vf(AbstractC10455vf abstractC10455vf, String str, boolean z, int i, int i2) {
        StringBuilder sb = new StringBuilder("SELECT * FROM ");
        sb.append(abstractC10455vf.mo51029dt());
        sb.append(" WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str);
        sb.append("' AND event_type='");
        sb.append(i2);
        sb.append("' ORDER BY _id LIMIT ");
        sb.append(i);
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private String m51007vf(String str, int i, String str2, boolean z, long j) {
        StringBuilder sb = new StringBuilder("DELETE FROM ");
        sb.append(str);
        sb.append(" WHERE session_id");
        sb.append(z ? "='" : "!='");
        sb.append(str2);
        sb.append("' AND event_type='");
        sb.append(i);
        sb.append("' AND _id<=");
        sb.append(j);
        return sb.toString();
    }

    /* JADX INFO: renamed from: vf */
    private String m51005vf(long j, int i) {
        return "UPDATE pack SET _fail=" + i + " WHERE _id=" + j;
    }

    public C10448a(C9080dt c9080dt) {
        this.f47527i = new vf(c9080dt.getContext(), "bd_embed_tea_agent.db", null, 30);
        this.f47526dt = c9080dt;
    }

    /* JADX INFO: renamed from: vf */
    private static void m51012vf(AbstractC10455vf abstractC10455vf) {
        f47522a.put(abstractC10455vf.mo51029dt(), abstractC10455vf);
    }

    /* JADX INFO: renamed from: com.byazt.wi.a$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 107, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_DECODER_OPENED_TIME})
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f47529a;

        /* JADX INFO: renamed from: t */
        public int f47530t;

        /* JADX INFO: renamed from: vf */
        public String f47531vf;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static void m51023a() {
            for (a aVar : C10448a.f47523t) {
                aVar.f47531vf = "";
                aVar.f47529a = 0;
                aVar.f47530t = 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: vf */
        public void m51026vf(AbstractC10455vf abstractC10455vf) {
            String strMo51030g = abstractC10455vf.mo51030g();
            if (strMo51030g == null || strMo51030g.length() <= this.f47529a) {
                return;
            }
            this.f47531vf = abstractC10455vf.mo51035y();
            this.f47529a = strMo51030g.length();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder(this.f47530t);
            sb.append("-");
            sb.append(this.f47531vf);
            sb.append("-");
            sb.append(this.f47529a);
            return sb.toString();
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m51017vf(String str) {
        C9549fo.m45786vf("needLaunch, " + this.f47528mj + ", " + str);
        if (TextUtils.equals(str, this.f47528mj)) {
            return false;
        }
        this.f47528mj = str;
        return true;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:102|4|5|(10:111|6|105|7|103|8|(8:98|12|(7:14|96|15|16|117|17|18)(7:24|119|25|(1:27)|28|(1:30)|31)|19|115|33|9|10)|123|40|(1:44))|(2:113|45)|(7:47|(3:49|107|50)|56|94|57|62|80)|53|56|94|57|62|80) */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0140, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0142, code lost:
    
        com.byazt.p600qa.C9549fo.m45783a(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:121:0x015b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized ArrayList<C10457y> m51020vf(JSONObject jSONObject) {
        ArrayList<C10457y> arrayList;
        SQLiteDatabase sQLiteDatabase;
        JSONArray[] jSONArrayArr;
        Cursor cursor;
        SQLiteDatabase sQLiteDatabase2;
        JSONObject jSONObject2;
        String str;
        long[] jArr;
        JSONObject jSONObject3;
        String str2;
        SQLiteDatabase sQLiteDatabase3;
        long[] jArr2;
        JSONObject jSONObject4;
        HashMap<String, AbstractC10455vf> map = f47522a;
        C10456w c10456w = (C10456w) map.get("launch");
        C10450fo c10450fo = (C10450fo) map.get("terminate");
        C10451g c10451g = (C10451g) map.get(UTDataCollectorNodeColumn.PAGE);
        C10457y c10457y = (C10457y) map.get("pack");
        arrayList = new ArrayList<>();
        Cursor cursor2 = null;
        try {
            jSONArrayArr = new JSONArray[3];
            long[] jArr3 = new long[3];
            SQLiteDatabase writableDatabase = this.f47527i.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                Cursor cursorRawQuery = writableDatabase.rawQuery("SELECT * FROM launch ORDER BY _id LIMIT 5", null);
                try {
                    C9082mj c9082mjM42586w = this.f47526dt.m42586w();
                    String strM42596vf = c9082mjM42586w.m42596vf();
                    boolean zM42593a = c9082mjM42586w.m42593a();
                    jSONObject2 = jSONObject;
                    long j = Long.MIN_VALUE;
                    long j2 = Long.MAX_VALUE;
                    while (cursorRawQuery.moveToNext()) {
                        try {
                            c10456w.mo51031vf(cursorRawQuery);
                            c10457y.f47564dt = c10456w.f47564dt;
                            JSONObject jSONObjectM51010vf = m51010vf(c10456w, jSONObject);
                            if (TextUtils.equals(c10456w.f47564dt, strM42596vf)) {
                                try {
                                    c10456w.f47576h = !zM42593a;
                                    jSONObject3 = jSONObjectM51010vf;
                                    str2 = strM42596vf;
                                    cursor = cursorRawQuery;
                                    sQLiteDatabase3 = writableDatabase;
                                } catch (Throwable th) {
                                    th = th;
                                    cursor = cursorRawQuery;
                                    sQLiteDatabase3 = writableDatabase;
                                }
                                try {
                                    m51014vf(jSONObjectM51010vf, c10456w, c10457y, writableDatabase, jSONArrayArr, jArr3, arrayList);
                                    jArr2 = jArr3;
                                } catch (Throwable th2) {
                                    th = th2;
                                    cursor2 = cursor;
                                    sQLiteDatabase = sQLiteDatabase3;
                                    try {
                                        C9549fo.m45783a(th);
                                        if (cursor2 != null) {
                                        }
                                        C9552ju.m45812vf(sQLiteDatabase);
                                        return arrayList;
                                    } finally {
                                    }
                                }
                            } else {
                                jSONObject3 = jSONObjectM51010vf;
                                str2 = strM42596vf;
                                cursor = cursorRawQuery;
                                sQLiteDatabase3 = writableDatabase;
                                try {
                                    long j3 = c10456w.f47570vf;
                                    if (j3 < j2) {
                                        j2 = j3;
                                    }
                                    if (j3 > j) {
                                        j = j3;
                                    }
                                    jArr2 = jArr3;
                                    m51015vf(jSONObject3, c10456w, c10457y, c10451g, c10450fo, sQLiteDatabase3, jSONArrayArr, jArr3);
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteDatabase = sQLiteDatabase3;
                                    cursor2 = cursor;
                                    C9549fo.m45783a(th);
                                    if (cursor2 != null) {
                                    }
                                    C9552ju.m45812vf(sQLiteDatabase);
                                    return arrayList;
                                }
                            }
                            jSONObject4 = jSONObject3;
                            sQLiteDatabase = sQLiteDatabase3;
                        } catch (Throwable th4) {
                            th = th4;
                            cursor = cursorRawQuery;
                            sQLiteDatabase = writableDatabase;
                        }
                        try {
                            m51016vf(jSONObject4, true, c10457y, sQLiteDatabase);
                            jSONObject2 = jSONObject4;
                            writableDatabase = sQLiteDatabase;
                            strM42596vf = str2;
                            cursorRawQuery = cursor;
                            jArr3 = jArr2;
                        } catch (Throwable th5) {
                            th = th5;
                            cursor2 = cursor;
                            C9549fo.m45783a(th);
                            if (cursor2 != null) {
                            }
                            C9552ju.m45812vf(sQLiteDatabase);
                            return arrayList;
                        }
                    }
                    str = strM42596vf;
                    cursor = cursorRawQuery;
                    jArr = jArr3;
                    sQLiteDatabase = writableDatabase;
                    if (j2 != LongCompanionObject.MAX_VALUE && j != Long.MIN_VALUE) {
                        sQLiteDatabase.execSQL("DELETE FROM launch WHERE _id>=? AND _id<=?", new String[]{String.valueOf(j2), String.valueOf(j)});
                    }
                } catch (Throwable th6) {
                    th = th6;
                    cursor = cursorRawQuery;
                    sQLiteDatabase2 = writableDatabase;
                }
            } catch (Throwable th7) {
                th = th7;
                sQLiteDatabase = writableDatabase;
            }
        } catch (Throwable th8) {
            th = th8;
            sQLiteDatabase = null;
        }
        try {
        } catch (Throwable th9) {
            th = th9;
            cursor2 = cursor;
            C9549fo.m45783a(th);
            if (cursor2 != null) {
            }
            C9552ju.m45812vf(sQLiteDatabase);
        }
        if (cursor.getCount() < 5) {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject5 = jSONObject2;
                sQLiteDatabase2 = sQLiteDatabase;
                try {
                    m51013vf(jSONObject2, c10456w, c10450fo, c10451g, c10457y, sQLiteDatabase, str, jSONArrayArr, jArr);
                    m51016vf(jSONObject5, false, c10457y, sQLiteDatabase2);
                } catch (Throwable th10) {
                    th = th10;
                    sQLiteDatabase = sQLiteDatabase2;
                    cursor2 = cursor;
                    C9549fo.m45783a(th);
                    if (cursor2 != null) {
                        try {
                            cursor2.close();
                        } catch (Throwable th11) {
                            C9549fo.m45783a(th11);
                        }
                    }
                    C9552ju.m45812vf(sQLiteDatabase);
                }
            }
            sQLiteDatabase2.setTransactionSuccessful();
            cursor.close();
            C9552ju.m45812vf(sQLiteDatabase2);
        }
        sQLiteDatabase2 = sQLiteDatabase;
        sQLiteDatabase2.setTransactionSuccessful();
        cursor.close();
        C9552ju.m45812vf(sQLiteDatabase2);
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private void m51016vf(JSONObject jSONObject, boolean z, C10457y c10457y, SQLiteDatabase sQLiteDatabase) {
        for (int i : f47524vf) {
            JSONArray[] jSONArrayArr = new JSONArray[3];
            long[] jArr = new long[3];
            int iM51004vf = m51004vf(0, sQLiteDatabase, c10457y.f47564dt, z, i, jSONArrayArr, jArr);
            if (m51018vf(jArr)) {
                int i2 = iM51004vf;
                while (true) {
                    c10457y.m51052vf(jSONObject, null, null, null, jSONArrayArr, jArr, i);
                    m51021vf(c10457y, z, sQLiteDatabase, true);
                    int iM51004vf2 = i2;
                    while (iM51004vf2 < f47525w.length) {
                        iM51004vf2 = m51004vf(iM51004vf2, sQLiteDatabase, c10457y.f47564dt, z, i, jSONArrayArr, jArr);
                        if (m51018vf(jArr)) {
                            break;
                        }
                    }
                    i2 = iM51004vf2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private JSONObject m51010vf(C10456w c10456w, JSONObject jSONObject) {
        if (TextUtils.equals(c10456w.f47578ju, this.f47526dt.m42579dt().m31062t()) && c10456w.f47579l == this.f47526dt.m42579dt().m31053a()) {
            return jSONObject;
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            C9552ju.m45801t(jSONObject2, jSONObject);
            jSONObject2.put("app_version", c10456w.f47578ju);
            jSONObject2.put("version_code", c10456w.f47579l);
            return jSONObject2;
        } catch (JSONException e) {
            C9549fo.m45783a(e);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51014vf(JSONObject jSONObject, C10456w c10456w, C10457y c10457y, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr, ArrayList<C10457y> arrayList) {
        int i;
        C10457y c10457y2;
        C9549fo.m45786vf("packCurrentData, " + c10456w.f47564dt);
        boolean zM51017vf = m51017vf(c10456w.f47564dt);
        int iM51004vf = m51004vf(0, sQLiteDatabase, c10456w.f47564dt, true, 0, jSONArrayArr, jArr);
        if (zM51017vf || m51018vf(jArr)) {
            c10457y.m51052vf(jSONObject, zM51017vf ? c10456w : null, null, null, jSONArrayArr, jArr, 0);
            if (iM51004vf >= f47525w.length) {
                C10457y c10457y3 = (C10457y) c10457y.clone();
                c10457y3.m51051fo();
                arrayList.add(c10457y3);
                i = iM51004vf;
                c10457y2 = c10457y;
            } else {
                m51021vf(c10457y, true, sQLiteDatabase, true);
                i = iM51004vf;
                c10457y2 = c10457y;
            }
        } else {
            i = iM51004vf;
            c10457y2 = c10457y;
        }
        while (i < f47525w.length) {
            int iM51004vf2 = m51004vf(i, sQLiteDatabase, c10456w.f47564dt, true, 0, jSONArrayArr, jArr);
            if (m51018vf(jArr)) {
                C10457y c10457y4 = c10457y2;
                c10457y4.m51052vf(jSONObject, m51017vf(c10456w.f47564dt) ? c10456w : null, null, null, jSONArrayArr, jArr, 0);
                m51021vf(c10457y4, true, sQLiteDatabase, true);
                i = iM51004vf2;
                c10457y2 = c10457y4;
            } else {
                i = iM51004vf2;
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m51015vf(JSONObject jSONObject, C10456w c10456w, C10457y c10457y, C10451g c10451g, C10450fo c10450fo, SQLiteDatabase sQLiteDatabase, JSONArray[] jSONArrayArr, long[] jArr) {
        boolean z;
        boolean z2;
        C9549fo.m45786vf("packHistoryData, " + c10456w.f47564dt);
        JSONArray jSONArrayM51009vf = m51009vf(c10456w, true, c10450fo, c10451g, sQLiteDatabase);
        c10456w.f47576h = jSONArrayM51009vf.length() == 0;
        int iM51004vf = m51004vf(0, sQLiteDatabase, c10456w.f47564dt, true, 0, jSONArrayArr, jArr);
        if (c10456w.f47576h) {
            c10457y.m51052vf(jSONObject, m51017vf(c10456w.f47564dt) ? c10456w : null, null, null, jSONArrayArr, jArr, 0);
            z = true;
        } else {
            z = true;
            c10457y.m51052vf(jSONObject, null, c10450fo, jSONArrayM51009vf, jSONArrayArr, jArr, 0);
        }
        C10457y c10457y2 = c10457y;
        SQLiteDatabase sQLiteDatabase2 = sQLiteDatabase;
        while (true) {
            m51021vf(c10457y2, z, sQLiteDatabase2, z);
            int iM51004vf2 = iM51004vf;
            while (iM51004vf2 < f47525w.length) {
                z2 = z;
                iM51004vf2 = m51004vf(iM51004vf2, sQLiteDatabase, c10456w.f47564dt, true, 0, jSONArrayArr, jArr);
                if (m51018vf(jArr)) {
                    break;
                } else {
                    z = z2;
                }
            }
            return;
            c10457y.m51052vf(jSONObject, null, null, null, jSONArrayArr, jArr, 0);
            c10457y2 = c10457y;
            sQLiteDatabase2 = sQLiteDatabase;
            iM51004vf = iM51004vf2;
            z = z2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0087  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m51013vf(JSONObject jSONObject, C10456w c10456w, C10450fo c10450fo, C10451g c10451g, C10457y c10457y, SQLiteDatabase sQLiteDatabase, String str, JSONArray[] jSONArrayArr, long[] jArr) {
        C10450fo c10450fo2;
        int iM51004vf;
        C9549fo.m45786vf("packLostData, " + str);
        c10456w.f47564dt = str;
        c10456w.f47574c = false;
        c10457y.f47564dt = str;
        JSONArray jSONArrayM51009vf = m51009vf(c10456w, false, c10450fo, c10451g, sQLiteDatabase);
        int iM51004vf2 = m51004vf(0, sQLiteDatabase, str, false, 0, jSONArrayArr, jArr);
        c10456w.f47576h = jSONArrayM51009vf.length() == 0;
        if (m51018vf(jArr) || !c10456w.f47576h) {
            boolean z = c10456w.f47576h;
            c10450fo2 = !z ? c10450fo : null;
            if (!z) {
                c10457y.m51052vf(jSONObject, null, c10450fo2, jSONArrayM51009vf, jSONArrayArr, jArr, 0);
                m51021vf(c10457y, false, sQLiteDatabase, true);
                iM51004vf = iM51004vf2;
            } else {
                int i = iM51004vf2;
                c10457y.m51052vf(jSONObject, null, c10450fo2, null, jSONArrayArr, jArr, 0);
                m51021vf(c10457y, false, sQLiteDatabase, true);
                iM51004vf = i;
            }
        } else {
            iM51004vf = iM51004vf2;
        }
        while (iM51004vf < f47525w.length) {
            iM51004vf = m51004vf(iM51004vf, sQLiteDatabase, str, false, 0, jSONArrayArr, jArr);
            if (m51018vf(jArr)) {
                iM51004vf2 = iM51004vf;
                c10450fo2 = null;
                int i2 = iM51004vf2;
                c10457y.m51052vf(jSONObject, null, c10450fo2, null, jSONArrayArr, jArr, 0);
                m51021vf(c10457y, false, sQLiteDatabase, true);
                iM51004vf = i2;
                while (iM51004vf < f47525w.length) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m51018vf(long[] jArr) {
        return jArr[0] > 0 || jArr[1] > 0 || jArr[2] > 0;
    }

    /* JADX INFO: renamed from: vf */
    public void m51021vf(C10457y c10457y, boolean z, SQLiteDatabase sQLiteDatabase, boolean z2) {
        boolean z3;
        if (sQLiteDatabase == null) {
            sQLiteDatabase = this.f47527i.getWritableDatabase();
            z3 = true;
        } else {
            z3 = false;
        }
        if (z3) {
            try {
                sQLiteDatabase.beginTransaction();
            } catch (Throwable th) {
                try {
                    C9549fo.m45783a(th);
                    if (z3) {
                        C9552ju.m45812vf(sQLiteDatabase);
                        return;
                    }
                    return;
                } finally {
                    if (z3) {
                        C9552ju.m45812vf(sQLiteDatabase);
                    }
                }
            }
        }
        if (z2 && sQLiteDatabase.insert("pack", null, c10457y.m51045a((ContentValues) null)) < 0) {
            if (c10457y.f47595tn != null) {
                m51017vf((String) null);
            }
            if (z3) {
                return;
            } else {
                return;
            }
        }
        long j = c10457y.f47594qa;
        if (j > 0) {
            sQLiteDatabase.execSQL(m51007vf("event", c10457y.f47565fo, c10457y.f47564dt, z, j));
        }
        long j2 = c10457y.f47588jq;
        if (j2 > 0) {
            sQLiteDatabase.execSQL(m51007vf("eventv3", c10457y.f47565fo, c10457y.f47564dt, z, j2));
        }
        long j3 = c10457y.f47592ot;
        if (j3 > 0) {
            sQLiteDatabase.execSQL(m51007vf("event_misc", c10457y.f47565fo, c10457y.f47564dt, z, j3));
        }
        if (z3) {
            sQLiteDatabase.setTransactionSuccessful();
        }
        if (z3) {
            C9552ju.m45812vf(sQLiteDatabase);
        }
    }

    /* JADX INFO: renamed from: vf */
    private int m51004vf(int i, SQLiteDatabase sQLiteDatabase, String str, boolean z, int i2, JSONArray[] jSONArrayArr, long[] jArr) {
        a.m51023a();
        int i3 = 0;
        while (i3 < i) {
            jSONArrayArr[i3] = null;
            jArr[i3] = 0;
            i3++;
        }
        int i4 = i3;
        int i5 = 200;
        while (i5 > 0 && i4 < f47525w.length) {
            m51011vf(sQLiteDatabase, str, i5, i4, z, jSONArrayArr, jArr, i2);
            int length = jSONArrayArr[i4].length();
            i5 -= length;
            f47523t[i4].f47530t = length;
            if (i5 > 0) {
                i4++;
            }
        }
        for (int i6 = i4 + 1; i6 < jSONArrayArr.length; i6++) {
            jSONArrayArr[i6] = null;
            jArr[i6] = 0;
        }
        return i4;
    }

    /* JADX INFO: renamed from: vf */
    private void m51011vf(SQLiteDatabase sQLiteDatabase, String str, int i, int i2, boolean z, JSONArray[] jSONArrayArr, long[] jArr, int i3) {
        AbstractC10455vf abstractC10455vf = f47525w[i2];
        JSONArray jSONArray = new JSONArray();
        Cursor cursor = null;
        long j = 0;
        try {
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(m51006vf(abstractC10455vf, str, z, i, i3), null);
            for (int i4 = 0; cursorRawQuery.moveToNext() && i4 <= 200; i4++) {
                try {
                    abstractC10455vf.mo51031vf(cursorRawQuery);
                    f47523t[i2].m51026vf(abstractC10455vf);
                    if (C9549fo.f42876a) {
                        C9549fo.m45787vf("queryEvent, " + abstractC10455vf, null);
                    }
                    jSONArray.put(abstractC10455vf.m51050w());
                    long j2 = abstractC10455vf.f47570vf;
                    if (j2 > j) {
                        j = j2;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = cursorRawQuery;
                    try {
                        C9549fo.m45783a(th);
                        if (cursor != null) {
                            cursor.close();
                        }
                    } finally {
                    }
                }
            }
            cursorRawQuery.close();
        } catch (Throwable th2) {
            th = th2;
        }
        jSONArrayArr[i2] = jSONArray;
        jArr[i2] = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c5 A[PHI: r12 r15 r17 r18
  0x00c5: PHI (r12v2 android.database.Cursor) = (r12v3 android.database.Cursor), (r12v6 android.database.Cursor), (r12v6 android.database.Cursor) binds: [B:46:0x00dd, B:36:0x00ba, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r15v1 long) = (r15v3 long), (r15v5 long), (r15v5 long) binds: [B:46:0x00dd, B:36:0x00ba, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r17v2 java.lang.String) = (r17v4 java.lang.String), (r17v7 java.lang.String), (r17v7 java.lang.String) binds: [B:46:0x00dd, B:36:0x00ba, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]
  0x00c5: PHI (r18v1 java.lang.String) = (r18v3 java.lang.String), (r18v5 java.lang.String), (r18v5 java.lang.String) binds: [B:46:0x00dd, B:36:0x00ba, B:37:0x00bc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private JSONArray m51009vf(C10456w c10456w, boolean z, C10450fo c10450fo, C10451g c10451g, SQLiteDatabase sQLiteDatabase) {
        Cursor cursorRawQuery;
        String str;
        String str2;
        long j;
        JSONArray jSONArray = new JSONArray();
        try {
            cursorRawQuery = sQLiteDatabase.rawQuery(m51008vf(c10456w.f47564dt, z), null);
        } catch (Throwable th) {
            th = th;
            cursorRawQuery = null;
            str = null;
        }
        try {
            HashMap map = new HashMap(8);
            boolean z2 = false;
            str = null;
            str2 = null;
            j = 0;
            while (cursorRawQuery.moveToNext()) {
                try {
                    c10451g.mo51031vf(cursorRawQuery);
                    if (C9549fo.f42876a) {
                        C9549fo.m45787vf("queryPage, " + c10451g, null);
                    }
                    Integer num = (Integer) map.get(c10451g.f47540h);
                    z2 = true;
                    if (!c10451g.m51037fo()) {
                        map.put(c10451g.f47540h, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                        long j2 = c10451g.f47543l;
                        j = j2 >= 1000 ? j + j2 : j + 1000;
                        jSONArray.put(c10451g.m51050w());
                        if (TextUtils.isEmpty(c10451g.f47538c)) {
                            continue;
                        } else {
                            String str3 = c10451g.f47538c;
                            try {
                                str = str3;
                                str2 = c10451g.f47571w;
                            } catch (Throwable th2) {
                                th = th2;
                                str = str3;
                                try {
                                    C9549fo.m45783a(th);
                                    if (cursorRawQuery != null) {
                                        cursorRawQuery.close();
                                    }
                                    String str4 = str;
                                    String str5 = str2;
                                    if (jSONArray.length() > 0) {
                                    }
                                    return jSONArray;
                                } finally {
                                }
                            }
                        }
                    } else if (num != null) {
                        int iIntValue = num.intValue() - 1;
                        Integer numValueOf = Integer.valueOf(iIntValue);
                        if (iIntValue > 0) {
                            map.put(c10451g.f47540h, numValueOf);
                        } else {
                            map.remove(c10451g.f47540h);
                        }
                    } else {
                        c10451g.f47543l = 1000L;
                        j += 1000;
                        jSONArray.put(c10451g.m51050w());
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            if (z2) {
                sQLiteDatabase.execSQL(m51003a(c10456w.f47564dt, z));
            }
        } catch (Throwable th4) {
            th = th4;
            str = null;
            str2 = str;
            j = 0;
            C9549fo.m45783a(th);
            if (cursorRawQuery != null) {
            }
            String str42 = str;
            String str52 = str2;
            if (jSONArray.length() > 0) {
            }
            return jSONArray;
        }
        cursorRawQuery.close();
        String str422 = str;
        String str522 = str2;
        if (jSONArray.length() > 0) {
            long j3 = j > 1000 ? j : 1000L;
            c10450fo.f47536l = j3;
            if (z) {
                c10450fo.f47564dt = c10456w.f47564dt;
                c10450fo.m51049vf(c10456w.f47563a + j3);
            } else {
                c10450fo.f47564dt = UUID.randomUUID().toString();
                c10450fo.m51049vf(0L);
            }
            c10450fo.f47567i = c10456w.f47567i;
            c10450fo.f47571w = c10456w.f47571w;
            c10450fo.f47568mj = c10456w.f47568mj;
            c10450fo.f47572y = c10456w.f47572y;
            c10450fo.f47535ju = c10450fo.f47563a;
            c10450fo.f47569t = C9082mj.m42588dt();
            c10450fo.f47534h = null;
            if (!TextUtils.isEmpty(c10456w.f47580lg)) {
                c10450fo.f47534h = c10456w.f47580lg;
            } else if (!TextUtils.isEmpty(str422)) {
                c10450fo.f47534h = str422;
                c10450fo.f47571w = str522;
            }
        }
        return jSONArray;
    }

    @NonNull
    /* JADX INFO: renamed from: vf */
    public ArrayList<C10457y> m51019vf() {
        Cursor cursorRawQuery;
        ArrayList<C10457y> arrayList = new ArrayList<>();
        C10457y c10457y = (C10457y) f47522a.get("pack");
        try {
            cursorRawQuery = this.f47527i.getWritableDatabase().rawQuery("SELECT * FROM pack ORDER BY _id DESC LIMIT 8", null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    c10457y = (C10457y) c10457y.clone();
                    c10457y.mo51031vf(cursorRawQuery);
                    arrayList.add(c10457y);
                } catch (Throwable th) {
                    th = th;
                    try {
                        C9549fo.m45783a(th);
                        if (cursorRawQuery != null) {
                        }
                        C9549fo.m45787vf("queryPack, " + arrayList, null);
                        return arrayList;
                    } catch (Throwable th2) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th2;
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
        }
        cursorRawQuery.close();
        C9549fo.m45787vf("queryPack, " + arrayList, null);
        return arrayList;
    }

    public void setResult(ArrayList<C10457y> arrayList, ArrayList<C10457y> arrayList2, ArrayList<C10457y> arrayList3) {
        SQLiteDatabase writableDatabase;
        SQLiteDatabase sQLiteDatabase = null;
        C9549fo.m45787vf("setResult, " + arrayList + ", " + arrayList2, null);
        Iterator<C10457y> it = arrayList2.iterator();
        while (it.hasNext()) {
            C10457y next = it.next();
            if (!arrayList3.contains(next) && Math.abs(System.currentTimeMillis() - next.f47563a) > 864000000) {
                arrayList.add(next);
                it.remove();
            }
        }
        try {
            writableDatabase = this.f47527i.getWritableDatabase();
        } catch (Throwable th) {
            th = th;
        }
        try {
            writableDatabase.beginTransaction();
            try {
                for (C10457y c10457y : arrayList) {
                    if (arrayList3.contains(c10457y)) {
                        m51021vf(c10457y, true, writableDatabase, false);
                    } else {
                        writableDatabase.execSQL("DELETE FROM pack WHERE _id=?", new String[]{String.valueOf(c10457y.f47570vf)});
                    }
                }
            } catch (Throwable th2) {
                C9549fo.m45783a(th2);
            }
            for (C10457y c10457y2 : arrayList2) {
                if (c10457y2.f47595tn != null) {
                    m51017vf((String) null);
                }
                if (!arrayList3.contains(c10457y2)) {
                    long j = c10457y2.f47570vf;
                    int i = c10457y2.f47589ju + 1;
                    c10457y2.f47589ju = i;
                    writableDatabase.execSQL(m51005vf(j, i));
                }
            }
            writableDatabase.setTransactionSuccessful();
            C9552ju.m45812vf(writableDatabase);
        } catch (Throwable th3) {
            th = th3;
            sQLiteDatabase = writableDatabase;
            try {
                C9549fo.m45783a(th);
            } finally {
                C9552ju.m45812vf(sQLiteDatabase);
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51022vf(@NonNull ArrayList<AbstractC10455vf> arrayList) {
        ArrayList arrayList2 = new ArrayList(4);
        ArrayList arrayList3 = new ArrayList(4);
        SQLiteDatabase sQLiteDatabase = null;
        try {
            SQLiteDatabase writableDatabase = this.f47527i.getWritableDatabase();
            try {
                writableDatabase.beginTransaction();
                ContentValues contentValuesM51045a = null;
                for (AbstractC10455vf abstractC10455vf : arrayList) {
                    String strMo51029dt = abstractC10455vf.mo51029dt();
                    contentValuesM51045a = abstractC10455vf.m51045a(contentValuesM51045a);
                    abstractC10455vf.f47570vf = writableDatabase.insert(strMo51029dt, null, contentValuesM51045a);
                    if ("event".equals(abstractC10455vf.mo51029dt())) {
                        arrayList3.add(abstractC10455vf);
                    } else if ("eventv3".equals(abstractC10455vf.mo51029dt())) {
                        arrayList3.add(abstractC10455vf);
                    } else if (abstractC10455vf instanceof C10456w) {
                        arrayList2.add((C10456w) abstractC10455vf);
                    }
                }
                writableDatabase.setTransactionSuccessful();
                C9552ju.m45812vf(writableDatabase);
            } catch (Throwable th) {
                th = th;
                sQLiteDatabase = writableDatabase;
                try {
                    C9549fo.m45783a(th);
                } finally {
                    C9552ju.m45812vf(sQLiteDatabase);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: renamed from: com.byazt.wi.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 107, 108})
    public static class vf extends SQLiteOpenHelper {
        public vf(@Nullable Context context, @Nullable String str, @Nullable SQLiteDatabase.CursorFactory cursorFactory, int i) {
            super(new C9158vf(context), str, cursorFactory, i);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<AbstractC10455vf> it = C10448a.f47522a.values().iterator();
                while (it.hasNext()) {
                    String strM51048t = it.next().m51048t();
                    if (strM51048t != null) {
                        sQLiteDatabase.execSQL(strM51048t);
                    }
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Throwable th) {
                try {
                    C9549fo.m45783a(th);
                } finally {
                    C9552ju.m45812vf(sQLiteDatabase);
                }
            }
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            C9549fo.m45784dt("onUpgrade, " + i + ", " + i2, null);
            try {
                sQLiteDatabase.beginTransaction();
                Iterator<AbstractC10455vf> it = C10448a.f47522a.values().iterator();
                while (it.hasNext()) {
                    sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + it.next().mo51029dt());
                }
                sQLiteDatabase.setTransactionSuccessful();
            } finally {
                try {
                } finally {
                }
            }
            onCreate(sQLiteDatabase);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            onUpgrade(sQLiteDatabase, i, i2);
        }
    }
}
