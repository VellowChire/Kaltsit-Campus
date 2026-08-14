package com.octopus.p1218ad.internal.p1260c;

import android.text.TextUtils;
import com.octopus.p1218ad.internal.C17298i;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;
import java.util.List;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.n */
/* JADX INFO: compiled from: ReportEventUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17246n {
    /* JADX INFO: renamed from: a */
    public static void m75135a(List<String> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            C17177f.m74449a("ReportEventUtil", "ReportEventUtil:" + str);
            if (!TextUtils.isEmpty(str)) {
                new C17298i(str).m75079b();
            }
        }
    }
}
