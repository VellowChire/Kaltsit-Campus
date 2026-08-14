package com.beizi.fusion;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: renamed from: com.beizi.fusion.em */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6177em {
    /* JADX INFO: renamed from: a */
    public static void m21088a(List list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            AbstractC6440nh.m23342a("ReportEventUtil", "ReportEventUtil:" + str);
            if (!TextUtils.isEmpty(str)) {
                new AsyncTaskC6273i5(AbstractC6587sp.m24538a(str, "", "", "", "", "", "", "")).executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
            }
        }
    }
}
