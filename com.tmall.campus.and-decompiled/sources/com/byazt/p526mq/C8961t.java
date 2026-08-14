package com.byazt.p526mq;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.byazt.p295cb.C7321l;
import com.byazt.p390gk.C7985t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.mq.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 778, 15})
public class C8961t {

    /* JADX INFO: renamed from: a */
    public static volatile C8961t f39801a;

    /* JADX INFO: renamed from: vf */
    public SQLiteDatabase f39802vf;

    /* JADX INFO: renamed from: vf */
    public static C8961t m41956vf() {
        if (f39801a == null) {
            synchronized (C8961t.class) {
                try {
                    if (f39801a == null) {
                        f39801a = new C8961t();
                    }
                } finally {
                }
            }
        }
        return f39801a;
    }

    private C8961t() {
        try {
            this.f39802vf = new C8960a(C7321l.getContext()).getWritableDatabase();
        } catch (Throwable th) {
            C7985t.m35686vf().mo30835vf(th, "ClickEventHelper");
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m41957a() {
        return C8187vf.m37100t().m37116vf("click_event_switch", 0) == 1;
    }

    /* JADX INFO: renamed from: t */
    public boolean m41959t() {
        return C8187vf.m37100t().m37116vf("click_event_switch", 0) == 2;
    }

    /* JADX INFO: renamed from: vf */
    public void m41960vf(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.f39802vf;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("req_id");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put(MediationConstant.EXTRA_ADID, Long.valueOf(j));
            contentValues.put("req_id", strOptString);
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            this.f39802vf.insert("click_event", null, contentValues);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        m41955t(j, str);
    }

    /* JADX INFO: renamed from: a */
    public boolean m41958a(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.f39802vf;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return false;
        }
        Cursor cursorQuery = null;
        try {
            try {
                String strOptString = new JSONObject(str).optString("req_id");
                if (TextUtils.isEmpty(strOptString)) {
                    return false;
                }
                cursorQuery = this.f39802vf.query("click_event", C8960a.f39800vf, "time > ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString}, null, null, null, null);
                boolean z = cursorQuery.getCount() > 0;
                cursorQuery.close();
                return z;
            } catch (Exception e) {
                C8826qa.m41139vf(e);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private void m41955t(long j, String str) {
        SQLiteDatabase sQLiteDatabase = this.f39802vf;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen() || j <= 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            String strOptString = new JSONObject(str).optString("req_id");
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            this.f39802vf.delete("click_event", "time < ? AND ad_id = ? AND req_id = ?", new String[]{String.valueOf(System.currentTimeMillis() - 1209600000), String.valueOf(j), strOptString});
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
