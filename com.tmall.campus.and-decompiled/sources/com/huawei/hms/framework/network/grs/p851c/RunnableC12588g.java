package com.huawei.hms.framework.network.grs.p851c;

import android.content.Context;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.common.NetworkUtil;
import com.huawei.hms.framework.common.hianalytics.HianalyticsHelper;
import com.huawei.hms.framework.network.grs.p851c.p853b.C12580a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.framework.network.grs.c.g */
/* JADX INFO: loaded from: classes5.dex */
public class RunnableC12588g implements Runnable {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ long f53218a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ Context f53219b;

    /* JADX INFO: renamed from: c */
    final /* synthetic */ ArrayList f53220c;

    /* JADX INFO: renamed from: d */
    final /* synthetic */ JSONArray f53221d;

    public RunnableC12588g(long j, Context context, ArrayList arrayList, JSONArray jSONArray) {
        this.f53218a = j;
        this.f53219b = context;
        this.f53220c = arrayList;
        this.f53221d = jSONArray;
    }

    @Override // java.lang.Runnable
    public void run() {
        C12580a c12580a = new C12580a();
        c12580a.put("total_time", this.f53218a);
        c12580a.put("network_type", NetworkUtil.getNetworkType(this.f53219b));
        Iterator it = this.f53220c.iterator();
        while (true) {
            if (it.hasNext()) {
                C12587f c12587f = (C12587f) it.next();
                if (c12587f.m56597m()) {
                    c12580a.put(C12589h.m56600b(c12587f));
                    it.remove();
                    break;
                }
            } else if (this.f53220c.size() > 0) {
                C12587f c12587f2 = (C12587f) this.f53220c.get(r1.size() - 1);
                c12580a.put(C12589h.m56600b(c12587f2));
                this.f53220c.remove(c12587f2);
            }
        }
        if (this.f53220c.size() > 0) {
            Iterator it2 = this.f53220c.iterator();
            while (it2.hasNext()) {
                this.f53221d.put(new JSONObject((Map<?, ?>) C12589h.m56600b((C12587f) it2.next())));
            }
        }
        if (this.f53221d.length() > 0) {
            c12580a.put("failed_info", this.f53221d.toString());
        }
        Logger.m56453d("HaReportHelper", "grssdk report data to aiops is: %s", new JSONObject((Map<?, ?>) c12580a.get()));
        HianalyticsHelper.getInstance().onEvent(c12580a.get(), "networkkit_grs");
    }
}
