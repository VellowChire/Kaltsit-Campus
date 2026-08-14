package com.xiaomi.clientreport.processor;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.clientreport.data.C24091a;
import com.xiaomi.clientreport.data.PerfClientReport;
import com.xiaomi.push.C24208br;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.clientreport.processor.b */
/* JADX INFO: loaded from: classes8.dex */
public class C24103b implements IPerfProcessor {

    /* JADX INFO: renamed from: a */
    public Context f75899a;

    /* JADX INFO: renamed from: a */
    public HashMap<String, HashMap<String, C24091a>> f75900a;

    public C24103b(Context context) {
        this.f75899a = context;
    }

    /* JADX INFO: renamed from: a */
    public static String m83760a(C24091a c24091a) {
        return String.valueOf(c24091a.production) + "#" + c24091a.clientInterfaceId;
    }

    /* JADX INFO: renamed from: b */
    private String m83761b(C24091a c24091a) {
        String str;
        int i = c24091a.production;
        String str2 = c24091a.clientInterfaceId;
        if (i <= 0 || TextUtils.isEmpty(str2)) {
            str = "";
        } else {
            str = String.valueOf(i) + "#" + str2;
        }
        File externalFilesDir = this.f75899a.getExternalFilesDir("perf");
        if (externalFilesDir == null) {
            AbstractC24090b.m83718d("cannot get folder when to write perf");
            return null;
        }
        if (!externalFilesDir.exists()) {
            externalFilesDir.mkdirs();
        }
        return new File(externalFilesDir, str).getAbsolutePath();
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC24104c
    /* JADX INFO: renamed from: a */
    public void mo83750a() throws Throwable {
        C24208br.m84212a(this.f75899a, "perf", "perfUploading");
        File[] fileArrM84215a = C24208br.m84215a(this.f75899a, "perfUploading");
        if (fileArrM84215a == null || fileArrM84215a.length <= 0) {
            return;
        }
        for (File file : fileArrM84215a) {
            if (file != null) {
                List<String> listM83769a = C24106e.m83769a(this.f75899a, file.getAbsolutePath());
                file.delete();
                mo83762a(listM83769a);
            }
        }
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC24105d
    /* JADX INFO: renamed from: a */
    public void mo83752a(C24091a c24091a) {
        if ((c24091a instanceof PerfClientReport) && this.f75900a != null) {
            PerfClientReport perfClientReport = (PerfClientReport) c24091a;
            String strM83760a = m83760a((C24091a) perfClientReport);
            String strM83767a = C24106e.m83767a(perfClientReport);
            HashMap<String, C24091a> map = this.f75900a.get(strM83760a);
            if (map == null) {
                map = new HashMap<>();
            }
            PerfClientReport perfClientReport2 = (PerfClientReport) map.get(strM83767a);
            if (perfClientReport2 != null) {
                perfClientReport.perfCounts += perfClientReport2.perfCounts;
                perfClientReport.perfLatencies += perfClientReport2.perfLatencies;
            }
            map.put(strM83767a, perfClientReport);
            this.f75900a.put(strM83760a, map);
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo83762a(List<String> list) {
        throw null;
    }

    /* JADX INFO: renamed from: a */
    public void m83763a(C24091a[] c24091aArr) {
        String strM83764c = m83764c(c24091aArr[0]);
        if (TextUtils.isEmpty(strM83764c)) {
            return;
        }
        C24106e.m83771a(strM83764c, c24091aArr);
    }

    @Override // com.xiaomi.clientreport.processor.InterfaceC24105d
    /* JADX INFO: renamed from: b */
    public void mo83759b() {
        HashMap<String, HashMap<String, C24091a>> map = this.f75900a;
        if (map == null) {
            return;
        }
        if (map.size() > 0) {
            Iterator<String> it = this.f75900a.keySet().iterator();
            while (it.hasNext()) {
                HashMap<String, C24091a> map2 = this.f75900a.get(it.next());
                if (map2 != null && map2.size() > 0) {
                    C24091a[] c24091aArr = new C24091a[map2.size()];
                    map2.values().toArray(c24091aArr);
                    m83763a(c24091aArr);
                }
            }
        }
        this.f75900a.clear();
    }

    /* JADX INFO: renamed from: c */
    public final String m83764c(C24091a c24091a) {
        String strM83761b = m83761b(c24091a);
        if (TextUtils.isEmpty(strM83761b)) {
            return null;
        }
        for (int i = 0; i < 20; i++) {
            String str = strM83761b + i;
            if (C24208br.m84213a(this.f75899a, str)) {
                return str;
            }
        }
        return null;
    }

    @Override // com.xiaomi.clientreport.processor.IPerfProcessor
    public void setPerfMap(HashMap<String, HashMap<String, C24091a>> map) {
        this.f75900a = map;
    }
}
