package com.smartdigimkt.p1437y;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import com.smartdigimkt.p1442y4.AbstractC19235a0;

/* JADX INFO: renamed from: com.smartdigimkt.y.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19206a {

    /* JADX INFO: renamed from: a */
    public static final String f70791a = AbstractC19235a0.m78242a("dggRsoxvIodjv");

    /* JADX INFO: renamed from: b */
    public static final String f70792b = AbstractC19235a0.m78242a("ghhsOlqn");

    /* JADX INFO: renamed from: c */
    public static final String f70793c = AbstractC19235a0.m78242a("snjQdph");

    /* JADX INFO: renamed from: d */
    public static final String f70794d = AbstractC19235a0.m78242a("frqwhqw=22frp1klkrqru1lg1urxwhu1urxwhufrqwhqwsurylghu2ghhsolqnVwduwBurxwhDxwkrulw|@frp1klkrqru1ppv1dgv1uhprwh");

    /* JADX INFO: renamed from: a */
    public static boolean m78168a(Context context, String str) {
        Cursor cursorQuery;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver == null) {
                return false;
            }
            try {
                cursorQuery = contentResolver.query(Uri.parse(f70794d), null, str, null, null, null);
            } catch (Throwable th) {
                th.getMessage();
                return false;
            }
            if (cursorQuery == null) {
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return false;
            }
            try {
                Bundle extras = cursorQuery.getExtras();
                if (extras == null) {
                    cursorQuery.close();
                    return false;
                }
                if (extras.getInt("code") == 0) {
                    cursorQuery.close();
                    return true;
                }
                extras.getString("msg");
                cursorQuery.close();
                return false;
            } finally {
            }
            th.getMessage();
            return false;
        } catch (Throwable th2) {
            th2.getMessage();
            return false;
        }
    }
}
