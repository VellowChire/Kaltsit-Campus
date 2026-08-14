package com.byazt.p330dp;

import android.text.TextUtils;
import com.byazt.gpz.C8041t;
import com.byazt.p358ex.C7718a;
import com.byazt.p358ex.C7719dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.C9742i;
import com.byazt.rfk.InterfaceC9740a;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1213, 16})
public class C7544vf {
    /* JADX INFO: renamed from: vf */
    public static void m32223vf(Map<String, Object> map, String str) {
        C8041t c8041t;
        List<C7718a> list;
        if (map == null || TextUtils.isEmpty(str)) {
            return;
        }
        InterfaceC9740a context = C9742i.m46974vf(1).getContext(str);
        if (!(context instanceof C8041t) || (list = (c8041t = (C8041t) context).f34764w) == null || list.isEmpty()) {
            return;
        }
        map.put("node_line", C7719dt.m33703vf(list));
        map.put("node_line_detail", C7719dt.m33693a(list));
        map.put("unexpected_type", Integer.valueOf(c8041t.f43821fo));
        if (!TextUtils.isEmpty(c8041t.m46979vf())) {
            map.put("ad_show_id", c8041t.m46979vf());
        }
        if (TextUtils.isEmpty(c8041t.f34763vf)) {
            return;
        }
        map.put("ad_load_id", c8041t.f34763vf);
    }
}
