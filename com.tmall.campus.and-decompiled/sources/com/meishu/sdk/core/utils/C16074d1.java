package com.meishu.sdk.core.utils;

import android.text.TextUtils;
import com.meishu.sdk.activity.C15897a;
import com.meishu.sdk.core.AdSdk;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.d1 */
/* JADX INFO: compiled from: RewardTempUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16074d1 {

    /* JADX INFO: renamed from: a */
    public static String f60172a;

    /* JADX INFO: renamed from: b */
    public static final List<String> f60173b = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.d1$a */
    /* JADX INFO: compiled from: RewardTempUtil.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m71846a(boolean z);
    }

    /* JADX INFO: renamed from: a */
    public static File m71843a() {
        try {
            File file = new File(AdSdk.getContext().getFilesDir(), "rwd_temps");
            if (!file.exists()) {
                file.mkdirs();
            }
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m71845b(String str) {
        try {
            String strM71844a = m71844a(str);
            if (TextUtils.isEmpty(strM71844a)) {
                return;
            }
            File file = new File(m71843a(), strM71844a);
            if (file.exists()) {
                return;
            }
            List<String> list = f60173b;
            if (list.contains(str)) {
                return;
            }
            list.add(str);
            File file2 = new File(m71843a(), strM71844a + "_temp");
            if (file2.exists()) {
                file2.delete();
            }
            C16063a0.m71818a(str, (InterfaceC16134y) new C16071c1(str, null, file2, file), false);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m71844a(String str) throws Exception {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sbM71655a = C15897a.m71655a("([?&])");
        if (TextUtils.isEmpty(f60172a)) {
            f60172a = new String(C16083g1.m71890a("bXNfdXVpZA=="));
        }
        sbM71655a.append(f60172a);
        sbM71655a.append("=[^&]*");
        String string = sbM71655a.toString();
        StringBuilder sbM71655a2 = C15897a.m71655a(AtomString.ATOM_EXT_$1);
        if (TextUtils.isEmpty(f60172a)) {
            f60172a = new String(C16083g1.m71890a("bXNfdXVpZA=="));
        }
        sbM71655a2.append(f60172a);
        sbM71655a2.append("=ABC");
        String strReplaceAll = str.replaceAll(string, sbM71655a2.toString());
        if (TextUtils.isEmpty(strReplaceAll)) {
            return null;
        }
        return C16079f0.m71881a(strReplaceAll, "");
    }
}
