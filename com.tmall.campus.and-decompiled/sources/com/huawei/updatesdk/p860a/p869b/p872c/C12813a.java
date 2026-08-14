package com.huawei.updatesdk.p860a.p869b.p872c;

import com.huawei.updatesdk.p860a.p869b.p872c.p873c.C12818d;
import com.huawei.updatesdk.service.appmgr.bean.C12860a;
import com.huawei.updatesdk.service.appmgr.bean.C12861b;
import com.huawei.updatesdk.service.appmgr.bean.C12863d;
import com.huawei.updatesdk.service.appmgr.bean.C12864e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.updatesdk.a.b.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C12813a {

    /* JADX INFO: renamed from: a */
    private static final Map<String, Class> f54001a;

    static {
        HashMap map = new HashMap();
        f54001a = map;
        map.put(C12863d.APIMETHOD, C12864e.class);
        map.put(C12860a.APIMETHOD, C12861b.class);
    }

    /* JADX INFO: renamed from: a */
    public static C12818d m57730a(String str) throws InstantiationException {
        Class cls = f54001a.get(str);
        if (cls != null) {
            return (C12818d) cls.newInstance();
        }
        throw new InstantiationException("ResponseBean class not found, method:" + str);
    }
}
