package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.fullspan.SpanWrapper;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.TaoLog;
import com.p1574uc.webview.base.klog.ILogger;
import com.p1574uc.webview.export.extension.GlobalSettings;
import com.p1574uc.webview.export.extension.SettingKeys;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes.dex */
public class UCLog extends ILogger {
    public static final boolean DEBUG = EnvUtil.isAppDebug();
    public static volatile boolean isInit = false;
    public final SpanWrapper mSpanWrapper = new SpanWrapper();

    public static final class Holder {
        public static final UCLog sInstance = new UCLog();
    }

    public static final UCLog getInstance() {
        return Holder.sInstance;
    }

    public void init(boolean z) {
        boolean z2;
        if (!z) {
            try {
                z2 = DEBUG;
            } catch (Throwable th) {
                TaoLog.m20e("UCLog", "init fail", th, new Object[0]);
                return;
            }
        }
        GlobalSettings.set(SettingKeys.EnableKLog, z2);
        GlobalSettings.set(SettingKeys.SdkEnableLogToLogCat, DEBUG);
        ILogger.Instance.set(z2 ? this : null);
        isInit = true;
        TLog.loge("WindVane", "UCLog", "init success");
    }

    public SpanWrapper getSpanWrapper() {
        return this.mSpanWrapper;
    }

    @Override // com.p1574uc.webview.base.klog.ILogger
    /* JADX INFO: renamed from: d */
    public void mo11d(String str, String str2, Throwable th) {
        log(str, str2, th);
    }

    @Override // com.p1574uc.webview.base.klog.ILogger
    /* JADX INFO: renamed from: i */
    public void mo13i(String str, String str2, Throwable th) {
        log(str, str2, th);
    }

    @Override // com.p1574uc.webview.base.klog.ILogger
    /* JADX INFO: renamed from: w */
    public void mo14w(String str, String str2, Throwable th) {
        log(str, str2, th);
    }

    @Override // com.p1574uc.webview.base.klog.ILogger
    /* JADX INFO: renamed from: e */
    public void mo12e(String str, String str2, Throwable th) {
        log(str, str2, th);
    }

    public final void log(String str, String str2, Throwable th) {
        if (WVCommonConfig.commonConfig.enableUCTlog) {
            if (th == null) {
                TLog.loge("WindVane", str, str2);
            } else {
                TLog.loge("WindVane", str, str2, th);
            }
        }
    }
}
