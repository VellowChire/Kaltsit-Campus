package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import com.xiaomi.push.C24224ch;

/* JADX INFO: renamed from: com.xiaomi.push.ce */
/* JADX INFO: loaded from: classes8.dex */
public class C24222ce extends C24224ch.e {

    /* JADX INFO: renamed from: a */
    public String f76198a;

    public C24222ce(String str, ContentValues contentValues, String str2) {
        super(str, contentValues);
        this.f76198a = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C24222ce m84292a(Context context, String str, C24355hj c24355hj) {
        byte[] bArrM85766a = C24388ip.m85766a(c24355hj);
        if (bArrM85766a == null || bArrM85766a.length <= 0) {
            return null;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("status", (Integer) 0);
        contentValues.put("messageId", "");
        contentValues.put("messageItemId", c24355hj.m85172d());
        contentValues.put("messageItem", bArrM85766a);
        contentValues.put("appId", C24212bv.m84222a(context).m84232b());
        contentValues.put("packageName", C24212bv.m84222a(context).m84226a());
        contentValues.put("createTimeStamp", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("uploadTimestamp", (Integer) 0);
        return new C24222ce(str, contentValues, "a job build to insert message to db");
    }
}
