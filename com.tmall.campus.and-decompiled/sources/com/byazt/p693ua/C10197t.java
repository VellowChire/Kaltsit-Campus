package com.byazt.p693ua;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.anythink.core.common.p119f.C4576a;
import com.byazt.p336dv.C7567vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ua.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 949, 15})
public class C10197t {

    /* JADX INFO: renamed from: vf */
    public static volatile C10197t f46130vf;

    /* JADX INFO: renamed from: a */
    public Uri f46131a;

    /* JADX INFO: renamed from: vf */
    public static C10197t m49818vf() {
        if (f46130vf == null) {
            synchronized (C10197t.class) {
                try {
                    if (f46130vf == null) {
                        f46130vf = new C10197t();
                    }
                } finally {
                }
            }
        }
        return f46130vf;
    }

    private C10197t() {
        if (C8155a.getContext() != null) {
            this.f46131a = C7567vf.m32371vf(Uri.parse("content://" + C8155a.getContext().getPackageName() + ".TTMultiProvider/gromore_prime_rit_adn_perform"), "gromore_prime_rit_adn_perform");
        }
    }

    public void insert(String str, String str2, String str3, String str4) {
        if (C8155a.getContext() == null || this.f46131a == null) {
            return;
        }
        ContentResolver contentResolver = C8155a.getContext().getContentResolver();
        ContentValues contentValues = new ContentValues();
        contentValues.put(MediationConstant.EXTRA_ADN_NAME, str);
        contentValues.put(MediationConstant.KEY_GM_PRIME_RIT, str2);
        contentValues.put("adn_rit", str3);
        contentValues.put("ad_action", str4);
        contentValues.put(C4576a.a.f12001m, Long.valueOf(System.currentTimeMillis()));
        contentResolver.insert(this.f46131a, contentValues);
    }

    public List<C10196a> query(String str, String str2, long j, long j2) {
        String str3;
        String[] strArr;
        if (C8155a.getContext() == null || this.f46131a == null) {
            return null;
        }
        ContentResolver contentResolver = C8155a.getContext().getContentResolver();
        String[] strArr2 = {str, str2, String.valueOf(j), String.valueOf(j2)};
        if (!TextUtils.isEmpty(str)) {
            str3 = "adn_name=? AND prime_rit=? AND time_stamp>=? AND time_stamp<?";
            strArr = strArr2;
        } else {
            strArr = new String[]{str2, String.valueOf(j), String.valueOf(j2)};
            str3 = "prime_rit=? AND time_stamp>=? AND time_stamp<?";
        }
        Cursor cursorQuery = contentResolver.query(this.f46131a, null, str3, strArr, null);
        if (cursorQuery == null) {
            return null;
        }
        LinkedList linkedList = new LinkedList();
        while (cursorQuery.moveToNext()) {
            try {
                String string = cursorQuery.getString(cursorQuery.getColumnIndex(MediationConstant.EXTRA_ADN_NAME));
                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex(MediationConstant.KEY_GM_PRIME_RIT));
                String string3 = cursorQuery.getString(cursorQuery.getColumnIndex("adn_rit"));
                String string4 = cursorQuery.getString(cursorQuery.getColumnIndex("ad_action"));
                long j3 = cursorQuery.getLong(cursorQuery.getColumnIndex(C4576a.a.f12001m));
                C10196a c10196a = new C10196a();
                c10196a.m49814t(string);
                c10196a.m49817vf(string2);
                c10196a.m49812a(string3);
                c10196a.m49813dt(string4);
                c10196a.m49816vf(j3);
                linkedList.add(c10196a);
            } finally {
                cursorQuery.close();
            }
        }
        return linkedList;
    }

    /* JADX INFO: renamed from: vf */
    public void m49819vf(String str, long j) {
        if (C8155a.getContext() == null || this.f46131a == null || j <= 0) {
            return;
        }
        try {
            C8155a.getContext().getContentResolver().delete(this.f46131a, "prime_rit=? AND time_stamp<?", new String[]{str, String.valueOf(j)});
        } catch (IllegalStateException unused) {
        }
    }
}
