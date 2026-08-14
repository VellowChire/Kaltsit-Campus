package android.taobao.windvane.connect;

import android.taobao.windvane.thread.WVThreadPool;
import android.taobao.windvane.util.TaoLog;

/* JADX INFO: loaded from: classes.dex */
public class ConnectManager {
    public static ConnectManager mConnectManager;

    public static synchronized ConnectManager getInstance() {
        try {
            if (mConnectManager == null) {
                mConnectManager = new ConnectManager();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mConnectManager;
    }

    public void connect(String str, HttpConnectListener<HttpResponse> httpConnectListener) {
        connect(str, httpConnectListener, null);
    }

    public void connect(final String str, final HttpConnectListener<HttpResponse> httpConnectListener, String str2) {
        if (str == null) {
            return;
        }
        WVThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.connect.ConnectManager.1
            @Override // java.lang.Runnable
            public void run() {
                TaoLog.m17d("WVThreadPool", "Task has been executed");
                try {
                    new HttpConnector().syncConnect(new HttpRequest(str), httpConnectListener);
                } catch (Exception e) {
                    TaoLog.m17d("WVThreadPool", "Task exception:" + e.getMessage());
                }
            }
        }, str2);
    }
}
