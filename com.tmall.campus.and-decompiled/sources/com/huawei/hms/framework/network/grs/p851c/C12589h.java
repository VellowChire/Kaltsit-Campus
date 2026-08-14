package com.huawei.hms.framework.network.grs.p851c;

import android.content.Context;
import com.anythink.core.p215e.C5263b;
import com.huawei.hms.framework.common.ExceptionCode;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.StringUtils;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.common.hianalytics.LinkedHashMapPack;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.h */
/* JADX INFO: loaded from: classes5.dex */
public class C12589h {
    /* JADX INFO: renamed from: a */
    public static void m56599a(ArrayList<C12587f> arrayList, long j, JSONArray jSONArray, Context context) {
        if (context == null || arrayList == null || arrayList.size() <= 0 || !HianalyticsHelper.getInstance().isEnableReportNoSeed(context)) {
            return;
        }
        HianalyticsHelper.getInstance().getReportExecutor().submit(new RunnableC12588g(j, context, arrayList, jSONArray));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static LinkedHashMap<String, String> m56600b(C12587f c12587f) {
        LinkedHashMapPack linkedHashMapPack = new LinkedHashMapPack();
        Exception excM56588d = c12587f.m56588d();
        if (excM56588d != null) {
            linkedHashMapPack.put("error_code", ExceptionCode.getErrorCodeFromException(excM56588d));
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, excM56588d.getClass().getSimpleName());
            linkedHashMapPack.put("message", StringUtils.anonymizeMessage(excM56588d.getMessage()));
        } else {
            linkedHashMapPack.put("error_code", c12587f.m56585b());
            linkedHashMapPack.put(CrashHianalyticsData.EXCEPTION_NAME, c12587f.m56587c());
        }
        try {
            linkedHashMapPack.put(C5263b.a.f18272H, new URL(c12587f.m56595k()).getHost());
        } catch (MalformedURLException e) {
            Logger.m56462w("HaReportHelper", "report host MalformedURLException", e);
        }
        linkedHashMapPack.put("req_start_time", c12587f.m56591g());
        linkedHashMapPack.put("req_end_time", c12587f.m56590f());
        linkedHashMapPack.put("req_total_time", c12587f.m56592h());
        return linkedHashMapPack.getAll();
    }
}
