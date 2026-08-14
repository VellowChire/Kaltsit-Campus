package com.byazt.p750wq;

import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.byazt.wq.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 989, 63})
public class C10499a {

    /* JADX INFO: renamed from: a */
    public static final Set<String> f47965a = new CopyOnWriteArraySet();

    /* JADX INFO: renamed from: t */
    public static volatile Map<String, Map<String, Object>> f47966t = new ConcurrentHashMap(1);

    /* JADX INFO: renamed from: vf */
    public static String f47967vf = "AdapterPl";

    /* JADX INFO: renamed from: vf */
    public static boolean m51408vf(String str) {
        Set<String> set = f47965a;
        if (set.contains(str)) {
            return true;
        }
        set.add(str);
        return false;
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, Map<String, Object>> m51407vf() {
        return f47966t;
    }
}
