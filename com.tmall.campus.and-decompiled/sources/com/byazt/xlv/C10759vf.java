package com.byazt.xlv;

import com.byazt.hwu.C8184i;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10894mj;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.Arrays;

/* JADX INFO: renamed from: com.byazt.xlv.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1009, 16})
public class C10759vf {
    /* JADX INFO: renamed from: vf */
    public static boolean m52804vf(String[] strArr) {
        if (strArr.length <= 0) {
            return false;
        }
        try {
            Process processExec = Runtime.getRuntime().exec(strArr);
            InputStream errorStream = processExec.getErrorStream();
            InputStream inputStream = processExec.getInputStream();
            m52803vf(errorStream);
            m52803vf(inputStream);
            if (processExec.waitFor() == 0) {
                return true;
            }
            ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "exec dex2oat failed : " + Arrays.toString(strArr));
            return false;
        } catch (IOException e) {
            C7565w.m32366vf(e);
            return false;
        } catch (InterruptedException e2) {
            C7565w.m32366vf(e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static void m52803vf(final InputStream inputStream) {
        C8184i.m37069a(new Runnable() { // from class: com.byazt.xlv.vf.1
            @Override // java.lang.Runnable
            public void run() {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            return;
                        } else {
                            ZeusLogger.m55328d(ZeusLogger.TAG_INSTALL, "exec cmd info : ".concat(line));
                        }
                    } catch (IOException e) {
                        ZeusLogger.errReport(ZeusLogger.TAG_INSTALL, "execCmd consumeInputStream failed : ".concat(String.valueOf(e)));
                        return;
                    } finally {
                        C10894mj.m53181vf(bufferedReader);
                    }
                }
            }
        });
    }
}
