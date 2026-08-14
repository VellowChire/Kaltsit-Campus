package android.taobao.windvane.monitor;

/* JADX INFO: loaded from: classes.dex */
public class WVJsMonitor implements WVJSBrdigeMonitorInterface {
    @Override // android.taobao.windvane.monitor.WVJSBrdigeMonitorInterface
    public void onJsBridgeReturn(String str, String str2, String str3, String str4, String str5) {
        AppMonitorUtil.commitJsBridgeReturn(str, str3, str4, str5);
    }

    @Override // android.taobao.windvane.monitor.WVJSBrdigeMonitorInterface
    public void commitParamParseError(String str, String str2, String str3, String str4) {
        AppMonitorUtil.commitParamParseError(str, str2, str3, str4);
    }
}
