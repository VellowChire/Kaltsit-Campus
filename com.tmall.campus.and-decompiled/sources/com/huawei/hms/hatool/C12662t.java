package com.huawei.hms.hatool;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: renamed from: com.huawei.hms.hatool.t */
/* JADX INFO: loaded from: classes5.dex */
public class C12662t {

    /* JADX INFO: renamed from: a */
    public List<C12656q> f53414a;

    /* JADX INFO: renamed from: b */
    public String f53415b;

    /* JADX INFO: renamed from: c */
    public String f53416c;

    /* JADX INFO: renamed from: d */
    public String f53417d;

    public C12662t(List<C12656q> list, String str, String str2, String str3) {
        this.f53414a = list;
        this.f53415b = str;
        this.f53416c = str2;
        this.f53417d = str3;
    }

    /* JADX INFO: renamed from: a */
    public void m56995a() {
        if (!"_default_config_tag".equals(this.f53416c)) {
            m56996a(this.f53414a, this.f53416c, this.f53415b);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (C12656q c12656q : this.f53414a) {
            String strM56966c = c12656q.m56966c();
            if (TextUtils.isEmpty(strM56966c) || "oper".equals(strM56966c)) {
                arrayList4.add(c12656q);
            } else if ("maint".equals(strM56966c)) {
                arrayList.add(c12656q);
            } else if ("preins".equals(strM56966c)) {
                arrayList2.add(c12656q);
            } else if ("diffprivacy".equals(strM56966c)) {
                arrayList3.add(c12656q);
            }
        }
        m56996a(arrayList4, "oper", "_default_config_tag");
        m56996a(arrayList, "maint", "_default_config_tag");
        m56996a(arrayList2, "preins", "_default_config_tag");
        m56996a(arrayList3, "diffprivacy", "_default_config_tag");
    }

    /* JADX INFO: renamed from: a */
    public final void m56996a(List<C12656q> list, String str, String str2) {
        if (list.isEmpty()) {
            return;
        }
        int size = (list.size() / 500) + 1;
        for (int i = 0; i < size; i++) {
            int i2 = i * 500;
            List<C12656q> listSubList = list.subList(i2, Math.min(list.size(), i2 + 500));
            String strReplace = UUID.randomUUID().toString().replace("-", "");
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jM56715b = ((long) AbstractC12617c.m56715b(str2, str)) * 86400000;
            ArrayList arrayList = new ArrayList();
            for (C12656q c12656q : listSubList) {
                if (!C12655p0.m56961a(c12656q.m56964b(), jCurrentTimeMillis, jM56715b)) {
                    arrayList.add(c12656q);
                }
            }
            if (arrayList.size() > 0) {
                new C12664u(str2, str, this.f53417d, arrayList, strReplace).m57002a();
            } else {
                C12672y.m57059e("hmsSdk", "No data to report handler");
            }
        }
    }
}
