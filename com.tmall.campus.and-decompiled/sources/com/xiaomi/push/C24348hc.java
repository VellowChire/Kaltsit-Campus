package com.xiaomi.push;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.C24482bp;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.push.hc */
/* JADX INFO: loaded from: classes8.dex */
public class C24348hc {
    /* JADX INFO: renamed from: a */
    public static HashMap<String, ArrayList<C24355hj>> m85126a(Context context, List<C24355hj> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        HashMap<String, ArrayList<C24355hj>> map = new HashMap<>();
        for (C24355hj c24355hj : list) {
            m85129a(context, c24355hj);
            ArrayList<C24355hj> arrayList = map.get(c24355hj.m85168c());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                map.put(c24355hj.m85168c(), arrayList);
            }
            arrayList.add(c24355hj);
        }
        return map;
    }

    /* JADX INFO: renamed from: a */
    public static void m85127a(Context context, InterfaceC24350he interfaceC24350he, HashMap<String, ArrayList<C24355hj>> map) {
        for (Map.Entry<String, ArrayList<C24355hj>> entry : map.entrySet()) {
            try {
                ArrayList<C24355hj> value = entry.getValue();
                if (value != null && value.size() != 0) {
                    interfaceC24350he.mo85137a(value, value.get(0).m85175e(), entry.getKey());
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85128a(Context context, InterfaceC24350he interfaceC24350he, List<C24355hj> list) {
        HashMap<String, ArrayList<C24355hj>> mapM85126a = m85126a(context, list);
        if (mapM85126a != null && mapM85126a.size() != 0) {
            m85127a(context, interfaceC24350he, mapM85126a);
            return;
        }
        AbstractC24090b.m83710a("TinyData TinyDataCacheUploader.uploadTinyData itemsUploading == null || itemsUploading.size() == 0  ts:" + System.currentTimeMillis());
    }

    /* JADX INFO: renamed from: a */
    public static void m85129a(Context context, C24355hj c24355hj) {
        if (c24355hj.f76976a) {
            c24355hj.m85152a("push_sdk_channel");
        }
        if (TextUtils.isEmpty(c24355hj.m85172d())) {
            c24355hj.m85177f(C24482bp.m86204a());
        }
        c24355hj.m85162b(System.currentTimeMillis());
        if (TextUtils.isEmpty(c24355hj.m85175e())) {
            c24355hj.m85174e(context.getPackageName());
        }
        if (TextUtils.isEmpty(c24355hj.m85168c())) {
            c24355hj.m85174e(c24355hj.m85175e());
        }
    }
}
