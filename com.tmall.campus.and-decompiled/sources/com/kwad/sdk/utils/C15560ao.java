package com.kwad.sdk.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15320b;

/* JADX INFO: renamed from: com.kwad.sdk.utils.ao */
/* JADX INFO: loaded from: classes5.dex */
public final class C15560ao {
    private static String bpE;
    private static boolean bpF;

    /* JADX INFO: renamed from: dx */
    public static String m70983dx(Context context) {
        Cursor cursorQuery;
        if (!TextUtils.isEmpty(bpE) || bpF || !C15578bd.m71077Wb()) {
            return bpE;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.xiaomi.market.provider.DirectMailProvider"), null, null, null, null);
            try {
                bpE = m70986j(cursorQuery);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            cursorQuery = null;
        }
        C15320b.closeQuietly(cursorQuery);
        bpF = TextUtils.isEmpty(bpE);
        return bpE;
    }

    /* JADX INFO: renamed from: j */
    private static String m70986j(Cursor cursor) {
        int columnIndex;
        if (cursor == null || cursor.isClosed()) {
            C14994c.m68254i("MiMarketHelper", "cursor is null");
            return "";
        }
        cursor.moveToFirst();
        int columnIndex2 = cursor.getColumnIndex("support");
        if ((columnIndex2 > 0 && cursor.getInt(columnIndex2) == 0) || (columnIndex = cursor.getColumnIndex("detailStyle")) <= 0) {
            return "";
        }
        return cursor.getString(columnIndex);
    }

    /* JADX INFO: renamed from: dy */
    public static boolean m70984dy(Context context) {
        Cursor cursorQuery;
        boolean zM70987k = false;
        if (!C15578bd.m71077Wb()) {
            return false;
        }
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.xiaomi.market.provider.DirectMailProvider"), null, null, null, null);
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        try {
            zM70987k = m70987k(cursorQuery);
        } catch (Throwable unused2) {
            try {
                C14994c.m68249e("MiMarketHelper", "isSupportMiMarket2 failed");
            } finally {
                C15320b.closeQuietly(cursorQuery);
            }
        }
        if (!zM70987k && C15578bd.m71077Wb()) {
            C14994c.m68254i("MiMarketHelper", "is Miui but not support MiMarket2.0");
        }
        return zM70987k;
    }

    /* JADX INFO: renamed from: k */
    private static boolean m70987k(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            C14994c.m68254i("MiMarketHelper", "isSupportMiMarket2: cursor is null");
            return false;
        }
        cursor.moveToFirst();
        int columnIndex = cursor.getColumnIndex("support");
        if (columnIndex >= 0) {
            return cursor.getString(columnIndex).equals("true");
        }
        return false;
    }

    /* JADX INFO: renamed from: hP */
    public static boolean m70985hP(String str) {
        return str.startsWith("market://details") || str.startsWith("mimarket://details");
    }
}
