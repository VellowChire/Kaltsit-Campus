package com.anythink.core.common.p191u.p200c;

import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p121h.C4679u;
import com.anythink.core.p215e.C5263b;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.u.c.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5156a {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0033  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m14025a(C5263b c5263b, C4679u c4679u) {
        Integer num;
        Map<String, Integer> map;
        if (C4569s.m8182b().m8225B()) {
            return true;
        }
        Map<String, Map<String, Integer>> mapM15241am = c5263b.m15241am();
        if (mapM15241am == null || (map = mapM15241am.get(c4679u.f13533c)) == null) {
            num = null;
        } else {
            String str = c4679u.f13518S;
            if (TextUtils.isEmpty(str)) {
                num = 0;
            } else {
                num = map.get(str);
                if (num == null) {
                }
            }
        }
        if (num != null) {
            if (num.intValue() <= 0) {
                return true;
            }
            c4679u.f13531af = num.intValue();
        }
        return false;
    }
}
