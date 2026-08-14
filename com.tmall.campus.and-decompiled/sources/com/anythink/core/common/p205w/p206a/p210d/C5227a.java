package com.anythink.core.common.p205w.p206a.p210d;

import android.text.TextUtils;
import com.anythink.core.common.p121h.C4610ai;
import com.anythink.core.common.p121h.C4612ak;
import com.anythink.core.common.p121h.C4613al;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.anythink.core.common.w.a.d.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5227a {
    /* JADX INFO: renamed from: a */
    public static String m14810a(String str, C4612ak c4612ak) {
        List<String> list;
        if (c4612ak == null) {
            return "";
        }
        List<String> listM8995a = c4612ak.m8995a();
        Map<String, List<String>> mapM9001c = c4612ak.m9001c();
        if (listM8995a != null && !listM8995a.isEmpty()) {
            for (String str2 : listM8995a) {
                if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
                    if (mapM9001c != null && !mapM9001c.isEmpty() && (list = mapM9001c.get(str2)) != null && !list.isEmpty()) {
                        for (int i = 0; i < list.size(); i++) {
                            String str3 = list.get(i);
                            if (str.contains(str3)) {
                                return str2 + "&&" + str3;
                            }
                        }
                    }
                    return str2;
                }
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private static C4612ak m14809a(C4613al c4613al, C4610ai c4610ai) {
        Map<Integer, C4612ak> mapM8985e;
        if (c4613al == null || c4610ai == null || (mapM8985e = c4610ai.m8985e()) == null) {
            return null;
        }
        return mapM8985e.get(Integer.valueOf(c4613al.m9008c()));
    }
}
