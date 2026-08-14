package com.byazt.p817zn;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.zn.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 417})
public class C11123h {
    /* JADX INFO: renamed from: vf */
    public static String m54355vf(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        return map.get(TextUtils.isEmpty(map.get("content-type")) ? "Content-Type" : "content-type");
    }
}
