package com.byazt.p336dv;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.byazt.p343ed.AbstractC7621a;
import com.byazt.p353ep.C7671i;
import com.byazt.p575oy.C9390c;
import com.byazt.p670ta.C10096vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.dv.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 754, 16})
public class C7567vf {
    /* JADX INFO: renamed from: vf */
    private static ContentResolver m32370vf(Context context) {
        if (context == null) {
            try {
                context = C9390c.getContext();
            } catch (Throwable unused) {
                return null;
            }
        }
        return context.getContentResolver();
    }

    /* JADX INFO: renamed from: vf */
    private static String m32372vf(String str) {
        String str2;
        if (!AbstractC7621a.m32999vf(str)) {
            str2 = "ttopensdk.db";
        } else {
            str2 = "ttopensdk2.db";
        }
        return C7671i.f32713a + "/t_db/" + str2 + "/";
    }

    public static void insert(Context context, String str, ContentValues contentValues) {
        if (contentValues == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverM32370vf = m32370vf(context);
            if (contentResolverM32370vf != null) {
                contentResolverM32370vf.insert(m32371vf(Uri.parse(m32372vf(str) + str), str), contentValues);
            }
        } catch (Throwable unused) {
        }
    }

    public static int delete(Context context, String str, String str2, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            ContentResolver contentResolverM32370vf = m32370vf(context);
            if (contentResolverM32370vf != null) {
                return contentResolverM32370vf.delete(m32371vf(Uri.parse(m32372vf(str) + str), str), str2, strArr);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static int update(Context context, String str, ContentValues contentValues, String str2, String[] strArr) {
        if (contentValues != null && !TextUtils.isEmpty(str)) {
            try {
                ContentResolver contentResolverM32370vf = m32370vf(context);
                if (contentResolverM32370vf != null) {
                    return contentResolverM32370vf.update(m32371vf(Uri.parse(m32372vf(str) + str), str), contentValues, str2, strArr);
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static Cursor query(Context context, String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ContentResolver contentResolverM32370vf = m32370vf(context);
            if (contentResolverM32370vf != null) {
                return contentResolverM32370vf.query(m32371vf(Uri.parse(m32372vf(str) + str), str), strArr, str2, strArr2, str5);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public static void m32373vf(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            ContentResolver contentResolverM32370vf = m32370vf(context);
            if (contentResolverM32370vf != null) {
                contentResolverM32370vf.getType(m32371vf(Uri.parse(m32372vf(str2) + "unknown/execSQL?sql=" + Uri.encode(str)), str2));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m32369a(String str) {
        return TextUtils.equals(str, "setting_global_info") || TextUtils.equals(str, "setting_base_info") || TextUtils.equals(str, "setting_rit");
    }

    /* JADX INFO: renamed from: vf */
    public static Uri m32371vf(Uri uri, String str) {
        String strValueOf;
        if (uri == null) {
            return uri;
        }
        try {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (m32369a(str)) {
                strValueOf = "1";
            } else {
                strValueOf = String.valueOf(C10096vf.m49112i());
            }
            builderBuildUpon.appendQueryParameter("layerType", strValueOf);
            return builderBuildUpon.build();
        } catch (Throwable unused) {
            return uri;
        }
    }
}
