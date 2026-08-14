package com.byazt.tck;

import android.text.TextUtils;
import com.byazt.hwu.C8185t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10894mj;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.plugin.PluginManager;
import java.io.File;
import java.io.FileFilter;

/* JADX INFO: renamed from: com.byazt.tck.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1255, 73})
public class RunnableC10102i implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        m49144vf(new File(C8185t.m37074a()));
        String strM37076dt = C8185t.m37076dt();
        if (TextUtils.isEmpty(strM37076dt)) {
            return;
        }
        m49144vf(new File(strM37076dt));
    }

    /* JADX INFO: renamed from: vf */
    private void m49144vf(File file) {
        ZeusLogger.m55330i(ZeusLogger.TAG_INIT, "ZeusScanRunnable listPluginDownloadDir, dir = ".concat(String.valueOf(file)));
        file.listFiles(new FileFilter() { // from class: com.byazt.tck.i.1
            @Override // java.io.FileFilter
            public boolean accept(File file2) {
                if (file2 == null) {
                    return false;
                }
                if (file2.getName().endsWith(".apk") || C10894mj.m53179a(file2) || file2.getName().endsWith(".7z.zip") || file2.getName().endsWith(".jar") || file2.getName().endsWith(".dex.zip")) {
                    PluginManager.getInstance().asyncInstall(null, file2);
                    return true;
                }
                if ((file2.getAbsolutePath().endsWith(".temp") || file2.getAbsolutePath().endsWith(".tp")) && System.currentTimeMillis() - file2.lastModified() < 259200000) {
                    ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "ZeusScanRunnable installPluginDir find : ".concat(String.valueOf(file2)));
                } else {
                    C10894mj.m53182vf(file2);
                    ZeusLogger.m55334w(ZeusLogger.TAG_INIT, "ZeusScanRunnable installPluginDir deleted : ".concat(String.valueOf(file2)));
                }
                return false;
            }
        });
    }
}
