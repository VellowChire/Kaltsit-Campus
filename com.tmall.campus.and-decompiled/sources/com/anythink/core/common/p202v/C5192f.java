package com.anythink.core.common.p202v;

import com.anythink.core.common.p121h.C4604ac;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.p215e.C5273l;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.v.f */
/* JADX INFO: loaded from: classes2.dex */
public class C5192f {

    /* JADX INFO: renamed from: a */
    private static final String f17666a = "f";

    /* JADX INFO: renamed from: a */
    public static void m14454a(C5273l c5273l, Map<String, Object> map, C4652bx c4652bx, C4604ac c4604ac) {
        if (c4604ac == null) {
            return;
        }
        double dM8840j = c4604ac.m8840j();
        if (dM8840j < 0.0d) {
            return;
        }
        int iM8841k = c4604ac.m8841k();
        boolean zM8842l = c4604ac.m8842l();
        List<Integer> listM15729m = c5273l.m15729m();
        if (listM15729m == null) {
            return;
        }
        boolean zM9827w = c4652bx.m9827w();
        int i = 2;
        boolean z = false;
        if (iM8841k == 22) {
            if ((zM9827w && listM15729m.contains(3)) || (!zM9827w && listM15729m.contains(1))) {
                z = true;
            }
        } else if (!(zM9827w && listM15729m.contains(4)) && (zM9827w || !listM15729m.contains(2))) {
            i = 5;
        } else {
            i = 5;
            z = true;
        }
        if (z) {
            int iM15610L = (int) ((dM8840j / c5273l.m15610L()) * 100.0d);
            int i2 = zM8842l ? 3 : 1;
            boolean zM8836f = c4604ac.m8836f();
            map.put("bd_a", Integer.valueOf(i));
            map.put("bd_b", Integer.valueOf(iM15610L));
            map.put("bd_c", Integer.valueOf(i2));
            map.put("bd_s", Integer.valueOf(zM8836f ? 1 : 0));
        }
    }
}
