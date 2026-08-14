package com.vivo.push.util;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.C24045e;
import com.vivo.push.p1582b.C24000x;
import java.util.HashMap;

/* JADX INFO: renamed from: com.vivo.push.util.e */
/* JADX INFO: compiled from: ClientReportUtil.java */
/* JADX INFO: loaded from: classes8.dex */
public final class C24067e {
    /* JADX INFO: renamed from: a */
    public static boolean m83604a(Context context, long j, long j2) {
        C24077o.m83645d("ClientReportUtil", "report message: " + j + ", reportType: " + j2);
        C24000x c24000x = new C24000x(j2);
        HashMap<String, String> map = new HashMap<>();
        map.put("messageID", String.valueOf(j));
        String strM83687b = C24088z.m83687b(context, context.getPackageName());
        if (!TextUtils.isEmpty(strM83687b)) {
            map.put("remoteAppId", strM83687b);
        }
        c24000x.m83438a(map);
        C24045e.m83498a().m83515a(c24000x);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m83603a(long j, HashMap<String, String> map) {
        C24000x c24000x = new C24000x(j);
        c24000x.m83438a(map);
        c24000x.m83439d();
        C24045e.m83498a().m83515a(c24000x);
        return true;
    }
}
