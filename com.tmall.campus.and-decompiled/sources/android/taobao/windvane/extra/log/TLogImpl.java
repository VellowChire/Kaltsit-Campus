package android.taobao.windvane.extra.log;

import android.taobao.windvane.util.log.ILog;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes.dex */
public class TLogImpl implements ILog {
    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: d */
    public void mo4d(String str, String str2) {
        TLog.logd("WindVane", str, str2);
    }

    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: e */
    public void mo5e(String str, String str2) {
        TLog.loge("WindVane", str, str2);
    }

    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: e */
    public void mo6e(String str, String str2, Throwable th) {
        TLog.loge("WindVane", str, str2, th);
    }

    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: i */
    public void mo7i(String str, String str2) {
        TLog.logi("WindVane", str, str2);
    }

    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: v */
    public void mo8v(String str, String str2) {
        TLog.logv("WindVane", str, str2);
    }

    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: w */
    public void mo9w(String str, String str2) {
        TLog.logw("WindVane", str, str2);
    }

    @Override // android.taobao.windvane.util.log.ILog
    /* JADX INFO: renamed from: w */
    public void mo10w(String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append("\n");
        sb.append(th != null ? th.getMessage() : "throwable is null");
        TLog.logw("WindVane", str, sb.toString());
    }
}
