package com.byazt.ydj;

import android.text.TextUtils;
import android.util.Base64;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.ydj.fo */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 88})
public class C10889fo {
    /* JADX INFO: renamed from: vf */
    public static String m53119vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return Base64.encodeToString(str.getBytes(), 10);
    }

    /* JADX INFO: renamed from: a */
    public static String m53118a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return new String(Base64.decode(str, 10));
    }
}
