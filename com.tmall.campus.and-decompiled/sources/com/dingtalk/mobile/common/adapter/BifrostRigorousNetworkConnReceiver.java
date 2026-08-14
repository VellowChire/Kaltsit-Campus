package com.dingtalk.mobile.common.adapter;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.dingtalk.mobile.common.transport.utils.BifrostLogCatUtil;

/* JADX INFO: loaded from: classes4.dex */
public abstract class BifrostRigorousNetworkConnReceiver extends BroadcastReceiver {
    private static final int NETWORK_CHANGE = 1;
    private static final int NETWORK_NO_CHANGE = 2;
    private static final int NON_NETWORK = 0;
    private static final String TAG = "BifrostRigorousNetworkConnReceiver";
    private Context mContext;
    private Boolean lastConnected = null;
    private int netType = -1;
    private int netSubType = -1;

    public abstract void onReceivee(Context context, Intent intent);

    public BifrostRigorousNetworkConnReceiver(Context context) {
        this.mContext = context;
    }

    public void register() {
        try {
            this.mContext.registerReceiver(this, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        } catch (Exception e) {
            BifrostLogCatUtil.warn(TAG, e);
        }
    }

    public void unregister() {
        try {
            this.mContext.unregisterReceiver(this);
        } catch (Exception e) {
            BifrostLogCatUtil.warn(TAG, e);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        try {
            BifrostLogCatUtil.info("monitor", "onReceive at: " + getClass().getName() + ", Intent: " + intent);
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                int networkState = getNetworkState(context);
                if (networkState == 0) {
                    BifrostLogCatUtil.debug(TAG, "NetworkConnectivityReceiver#onReceive 网络不可用");
                    onReceivee(context, intent);
                } else if (networkState == 1) {
                    BifrostLogCatUtil.debug(TAG, "NetworkConnectivityReceiver#onReceive 网络变化");
                    onReceivee(context, intent);
                }
            }
        } catch (Throwable th) {
            BifrostLogCatUtil.error(TAG, "onReceive exception:", th);
        }
    }

    private int getNetworkState(Context context) {
        NetworkInfo activeNetworkInfo;
        Boolean bool;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable th) {
            BifrostLogCatUtil.warn(TAG, "getActiveNetworkInfo exception. " + th.toString());
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            BifrostLogCatUtil.info(TAG, "当前无网络!");
            this.lastConnected = Boolean.FALSE;
            return 0;
        }
        boolean zIsAvailable = activeNetworkInfo.isAvailable();
        boolean zIsConnected = activeNetworkInfo.isConnected();
        int type = activeNetworkInfo.getType();
        int subtype = activeNetworkInfo.getSubtype();
        String extraInfo = activeNetworkInfo.getExtraInfo();
        if (this.netType == -1 || this.netSubType == -1 || (bool = this.lastConnected) == null) {
            BifrostLogCatUtil.info(TAG, " New contivity broadcast！");
        } else if (bool.booleanValue() == zIsConnected && this.netType == type && this.netSubType == subtype) {
            BifrostLogCatUtil.info(TAG, " Old contivity broadcast！");
            return 2;
        }
        this.lastConnected = Boolean.valueOf(zIsConnected);
        this.netType = type;
        this.netSubType = subtype;
        BifrostLogCatUtil.debug(TAG, " type=[" + type + "] subType=[" + subtype + "]  available=[" + zIsAvailable + "] connected=[" + zIsConnected + "] detailedState=[" + activeNetworkInfo.getDetailedState() + "] extraInfo=[" + extraInfo + "]");
        StringBuilder sb = new StringBuilder();
        sb.append(" activeNetworkInfo hashcode=");
        sb.append(activeNetworkInfo.hashCode());
        sb.append("  activeNetworkInfo = [");
        sb.append(activeNetworkInfo.toString());
        sb.append("]\n\n\n");
        BifrostLogCatUtil.debug(TAG, sb.toString());
        return !this.lastConnected.booleanValue() ? 0 : 1;
    }
}
