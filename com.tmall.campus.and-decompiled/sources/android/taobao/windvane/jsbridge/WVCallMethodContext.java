package android.taobao.windvane.jsbridge;

import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.taobao.windvane.webview.IWVWebView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class WVCallMethodContext implements InterfaceC0121ID {
    public Object classinstance;
    public IJsApiFailedCallBack failedCallBack;
    public Method method;
    public String methodName;
    public String objectName;
    public String params;
    public IJsApiSucceedCallBack succeedCallBack;
    public IWVWebView webview;
    public String token = "";
    public String pid = "";
    public String uid = "";
    public volatile boolean forceRunOnUIThread = true;

    public WVCallMethodContext() {
        updateCurId();
    }

    public String getTraceID() {
        return getCurId() + "-" + this.token;
    }

    public void updateCurId() {
        this.uid = "" + InterfaceC0121ID.f9id.addAndGet(1);
    }

    @Override // android.taobao.windvane.p003id.InterfaceC0121ID
    public String getCurId() {
        return "Bridge_" + this.uid;
    }

    public String getPId() {
        return this.pid;
    }

    public void setPid(String str) {
        this.pid = str;
    }
}
