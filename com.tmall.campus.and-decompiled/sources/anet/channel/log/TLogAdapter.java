package anet.channel.log;

import anet.channel.util.ALog;
import com.taobao.tlog.adapter.AdapterForTLog;

/* JADX INFO: loaded from: classes.dex */
public class TLogAdapter implements ALog.ILog {
    public final int convertTLogLevel(char c) {
        if (c == 'D') {
            return 1;
        }
        if (c == 'E') {
            return 4;
        }
        if (c == 'I') {
            return 2;
        }
        if (c != 'V') {
            return c != 'W' ? 5 : 3;
        }
        return 0;
    }

    @Override // anet.channel.util.ALog.ILog
    /* JADX INFO: renamed from: d */
    public void mo348d(String str, String str2) {
        AdapterForTLog.logd(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* JADX INFO: renamed from: i */
    public void mo351i(String str, String str2) {
        AdapterForTLog.logi(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* JADX INFO: renamed from: w */
    public void mo352w(String str, String str2) {
        AdapterForTLog.logw(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* JADX INFO: renamed from: w */
    public void mo353w(String str, String str2, Throwable th) {
        AdapterForTLog.logw(str, str2, th);
    }

    @Override // anet.channel.util.ALog.ILog
    /* JADX INFO: renamed from: e */
    public void mo349e(String str, String str2) {
        AdapterForTLog.loge(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* JADX INFO: renamed from: e */
    public void mo350e(String str, String str2, Throwable th) {
        AdapterForTLog.loge(str, str2, th);
    }

    @Override // anet.channel.util.ALog.ILog
    public boolean isPrintLog(int i) {
        return i >= convertTLogLevel(AdapterForTLog.getLogLevel().charAt(0));
    }

    @Override // anet.channel.util.ALog.ILog
    public boolean isValid() {
        return AdapterForTLog.isValid();
    }
}
