package android.taobao.windvane.extra.core;

import androidx.annotation.Nullable;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;

/* JADX INFO: loaded from: classes.dex */
public class WVRunningCoreInfo {
    public static volatile IRunningCoreInfo sRunningCoreInfo;

    public static void setRunningCoreInfo(IRunningCoreInfo iRunningCoreInfo) {
        sRunningCoreInfo = iRunningCoreInfo;
    }

    @Nullable
    public static String getCoreVersion() {
        ICoreVersion iCoreVersionCoreVersion;
        IRunningCoreInfo iRunningCoreInfo = sRunningCoreInfo;
        if (iRunningCoreInfo == null || (iCoreVersionCoreVersion = iRunningCoreInfo.coreVersion()) == null) {
            return null;
        }
        return iCoreVersionCoreVersion.version();
    }
}
