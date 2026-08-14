package com.byazt.xlv;

import androidx.annotation.NonNull;
import com.byazt.hwu.C8185t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlv.C10757i;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.xlv.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1009, 15})
public class C10758t implements C10757i.vf {
    @Override // com.byazt.xlv.C10757i.vf
    /* JADX INFO: renamed from: vf */
    public boolean mo52797vf(String str, int i) {
        String strM37075a = C8185t.m37075a(str, i);
        ZeusLogger.m55328d(ZeusLogger.TAG_INSTALL, "full DexOpt:".concat(String.valueOf(strM37075a)));
        String strM37084t = C8185t.m37084t(str, i);
        StringBuilder sb = new StringBuilder();
        sb.append(strM37084t);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("compFully");
        sb.append(C10755a.m52771a(strM37075a));
        String string = sb.toString();
        String str3 = strM37084t + str2 + C10755a.m52774vf(strM37075a);
        if (!m52801a(strM37075a, string)) {
            return false;
        }
        m52802vf(string, str3);
        boolean zM52776vf = C10755a.m52776vf(str3);
        ZeusLogger.m55330i(ZeusLogger.TAG_INSTALL, "full DexOpt result:".concat(String.valueOf(zM52776vf)));
        return zM52776vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m52802vf(String str, String str2) {
        File file = new File(str);
        if (file.exists()) {
            file.renameTo(new File(str2));
        }
        File file2 = new File(str.replace(".odex", ".vdex"));
        if (file2.exists()) {
            file2.renameTo(new File(str2.replace(".odex", ".vdex")));
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m52801a(@NonNull String str, @NonNull String str2) {
        try {
            return C10759vf.m52804vf(C10755a.m52777vf(str, str2, C10755a.f49185a));
        } catch (Exception unused) {
            return false;
        }
    }
}
