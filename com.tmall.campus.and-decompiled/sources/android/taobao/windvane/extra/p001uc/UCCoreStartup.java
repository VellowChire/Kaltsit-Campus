package android.taobao.windvane.extra.p001uc;

import android.content.Context;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.remotefetch.WVUCRemoteFetcher;
import android.taobao.windvane.thread.WVThreadPool;
import android.taobao.windvane.util.TaoLog;
import com.p1574uc.webview.export.extension.U4Engine;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class UCCoreStartup {
    public static final AtomicBoolean sPreprocessAtomic = new AtomicBoolean(false);
    public static UCCoreStartup sUCCoreStartup;

    public static UCCoreStartup getInstance() {
        if (sUCCoreStartup == null) {
            synchronized (WVThreadPool.class) {
                try {
                    if (sUCCoreStartup == null) {
                        printAndroidLogE("UCCoreStartup instance enable preprocess true");
                        sUCCoreStartup = new UCCoreStartup();
                    }
                } finally {
                }
            }
        }
        return sUCCoreStartup;
    }

    public void initPreprocess() {
        if (sPreprocessAtomic.compareAndSet(false, true)) {
            try {
                printAndroidLogE("initPreprocess");
                U4Engine.createInitializer();
            } catch (Throwable th) {
                TaoLog.m19e("UCCoreStartup", "initPreprocess fail " + th.getMessage());
            }
        }
    }

    public static void printAndroidLogE(String str) {
        TaoLog.m19e("UCCoreStartup", str);
    }

    public static String ucCore7ZFilePath(Context context) {
        if (WVCore.getInstance().isUCInner()) {
            return U4Engine.getInnerCompressedFilePath(context.getApplicationInfo().nativeLibraryDir).getAbsolutePath();
        }
        return WVUCRemoteFetcher.fetchUCRemoteLocal();
    }
}
