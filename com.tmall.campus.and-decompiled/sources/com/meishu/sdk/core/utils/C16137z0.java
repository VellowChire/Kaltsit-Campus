package com.meishu.sdk.core.utils;

import android.text.TextUtils;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.z0 */
/* JADX INFO: compiled from: RequestUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16137z0 extends RunnableC16036l {
    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            Process processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), SymbolExpUtil.CHARSET_UTF8));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                } else {
                    stringBuffer.append(line);
                }
            }
            bufferedReader.close();
            String lowerCase = stringBuffer.toString().toLowerCase();
            C16135y0.f60342A = lowerCase;
            if (TextUtils.isEmpty(lowerCase)) {
                return;
            }
            C16114r.m71956a().m71964b("cpuInfo", C16135y0.f60342A);
        } catch (Throwable unused) {
        }
    }
}
