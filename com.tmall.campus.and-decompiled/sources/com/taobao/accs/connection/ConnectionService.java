package com.taobao.accs.connection;

import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.utl.ALog;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ConnectionService {
    private static final String TAG = "ConnectionService";
    protected IConnection conn;
    protected boolean isProxyConnection;

    public abstract IConnection getConnection(String str, AccsClientConfig accsClientConfig);

    public abstract boolean isProxyConnection();

    public void onBackground() {
    }

    public void onChannelConnectionChanged(boolean z) {
    }

    public void onForeground() {
    }

    public void reset() {
        ALog.m78456e(TAG, DXBindingXConstant.RESET, new Object[0]);
        this.conn = null;
    }
}
