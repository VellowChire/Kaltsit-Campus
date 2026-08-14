package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import java.text.SimpleDateFormat;

/* JADX INFO: renamed from: com.xiaomi.push.cm */
/* JADX INFO: loaded from: classes8.dex */
public class C24227cm {

    /* JADX INFO: renamed from: a */
    public static String f76224a;

    /* JADX INFO: renamed from: a */
    public static SimpleDateFormat f76225a;

    static {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy/MM/dd");
        f76225a = simpleDateFormat;
        f76224a = simpleDateFormat.format(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX INFO: renamed from: a */
    public static C24355hj m84305a(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C24355hj c24355hj = new C24355hj();
        c24355hj.m85171d("category_push_stat");
        c24355hj.m85152a("push_sdk_stat_channel");
        c24355hj.m85151a(1L);
        c24355hj.m85163b(str);
        c24355hj.m85154a(true);
        c24355hj.m85162b(System.currentTimeMillis());
        c24355hj.m85179g(C24212bv.m84222a(context).m84226a());
        c24355hj.m85174e("com.xiaomi.xmsf");
        c24355hj.m85177f("");
        c24355hj.m85167c("push_stat");
        return c24355hj;
    }
}
