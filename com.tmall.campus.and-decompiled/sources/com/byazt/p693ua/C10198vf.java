package com.byazt.p693ua;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import androidx.annotation.Nullable;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p483kk.C8651a;
import com.byazt.p545nl.C9158vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;

/* JADX INFO: renamed from: com.byazt.ua.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 949, 16})
public class C10198vf extends SQLiteOpenHelper {

    /* JADX INFO: renamed from: vf */
    public static String f46132vf = "vf";

    public C10198vf(@Nullable Context context) {
        super(new C9158vf(context), "mediation_behavior.db", (SQLiteDatabase.CursorFactory) null, 1);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            m49821vf(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m49821vf(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS gromore_prime_rit_adn_perform (id INTEGER PRIMARY KEY AUTOINCREMENT, adn_name TEXT NOT NULL , prime_rit TEXT NOT NULL , adn_rit TEXT NOT NULL ,ad_action TEXT NOT NULL ,time_stamp LONG DEFAULT 0)");
    }

    /* JADX INFO: renamed from: a */
    private void m49820a(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS gromore_prime_rit_adn_perform ;");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        try {
            C8651a.m40009vf(f46132vf, "onUpgrade....Database version upgrade.....old:" + i + ",new:" + i2);
            if (i > i2) {
                m49820a(sQLiteDatabase);
                m49821vf(sQLiteDatabase);
                C8651a.m40009vf(f46132vf, "onUpgrade...Reverse installation Database reset - create table.....");
                return;
            }
            m49821vf(sQLiteDatabase);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m49824vf(ContentValues contentValues) {
        if (contentValues != null) {
            String asString = contentValues.getAsString(MediationConstant.EXTRA_ADN_NAME);
            String asString2 = contentValues.getAsString(MediationConstant.KEY_GM_PRIME_RIT);
            String asString3 = contentValues.getAsString("adn_rit");
            String asString4 = contentValues.getAsString("ad_action");
            Long asLong = contentValues.getAsLong(C4576a.a.f12001m);
            asLong.longValue();
            SQLiteDatabase writableDatabase = getWritableDatabase();
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put(MediationConstant.EXTRA_ADN_NAME, asString);
            contentValues2.put(MediationConstant.KEY_GM_PRIME_RIT, asString2);
            contentValues2.put("adn_rit", asString3);
            contentValues2.put("ad_action", asString4);
            contentValues2.put(C4576a.a.f12001m, asLong);
            if (writableDatabase != null) {
                try {
                    if (writableDatabase.isOpen()) {
                        writableDatabase.insert("gromore_prime_rit_adn_perform", null, contentValues2);
                        writableDatabase.close();
                    }
                } catch (IllegalStateException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public Cursor m49823vf(String str, String[] strArr) {
        return getReadableDatabase().query("gromore_prime_rit_adn_perform", null, str, strArr, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public void m49822a(String str, String[] strArr) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.delete("gromore_prime_rit_adn_perform", str, strArr);
        writableDatabase.close();
    }
}
