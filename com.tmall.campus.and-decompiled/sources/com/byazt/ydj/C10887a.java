package com.byazt.ydj;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.ydj.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1917, 63})
public class C10887a {

    /* JADX INFO: renamed from: vf */
    public static String f49485vf;

    /* JADX INFO: renamed from: vf */
    public static String m53112vf(Context context) {
        if (f49485vf == null) {
            String[] strArrM53189vf = C10895t.m53189vf(new File(context.getApplicationInfo().sourceDir));
            String str = strArrM53189vf[0];
            f49485vf = str;
            if (TextUtils.isEmpty(str)) {
                ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "getHostIdentity failed. Reason: " + strArrM53189vf[2]);
            }
        }
        return f49485vf;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m53113vf() {
        try {
            return (Zeus.getAppApplication().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
