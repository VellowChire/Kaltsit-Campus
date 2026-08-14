package com.tmall.campus.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.util.Log;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: NetworkReceiver.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0006J\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0016\u0010\u0019\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001f"}, m86443d2 = {"Lcom/tmall/campus/utils/NetworkReceiver;", "Landroid/content/BroadcastReceiver;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "register", "(Landroid/content/Context;)V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", AtomString.ATOM_EXT_getTime, "()J", "updateNetState", "", "getNetWorkState", "(Landroid/content/Context;)I", "", "networkType", "Ljava/lang/String;", "getNetworkType", "()Ljava/lang/String;", "setNetworkType", "(Ljava/lang/String;)V", "LAST_TYPE", "I", "lastTime", "J", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class NetworkReceiver extends BroadcastReceiver {
    public static long lastTime;

    @NotNull
    public static final NetworkReceiver INSTANCE = new NetworkReceiver();

    @NotNull
    public static volatile String networkType = "unknown";
    public static int LAST_TYPE = -3;

    private NetworkReceiver() {
    }

    public final void register(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
        context.registerReceiver(INSTANCE, intentFilter);
        updateNetState(context);
    }

    @NotNull
    public final String getNetworkType() {
        return networkType;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1875733435) {
                if (iHashCode != -1172645946) {
                    if (iHashCode != -343630553 || !action.equals("android.net.wifi.STATE_CHANGE")) {
                        return;
                    }
                } else if (!action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
                    return;
                }
            } else if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                return;
            }
            if (getTime() - lastTime < 100) {
                return;
            }
            updateNetState(context);
        }
    }

    public final long getTime() {
        return System.currentTimeMillis();
    }

    public final void updateNetState(Context context) {
        int netWorkState = getNetWorkState(context);
        if (netWorkState == 0 && LAST_TYPE != 0) {
            networkType = UtilityImpl.NET_TYPE_WIFI;
            LAST_TYPE = netWorkState;
            lastTime = System.currentTimeMillis();
            Log.d("NetworkReceiver", "networkType: " + networkType);
            return;
        }
        if (netWorkState == 1 && LAST_TYPE != 1) {
            networkType = "mobile";
            LAST_TYPE = netWorkState;
            lastTime = System.currentTimeMillis();
            Log.d("NetworkReceiver", "networkType: " + networkType);
            return;
        }
        if (netWorkState != -1 || LAST_TYPE == -1) {
            return;
        }
        networkType = "none";
        LAST_TYPE = netWorkState;
        lastTime = System.currentTimeMillis();
        Log.d("NetworkReceiver", "networkType: " + networkType);
    }

    public final int getNetWorkState(Context context) {
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            if (activeNetworkInfo.getType() == 1) {
                return 0;
            }
            if (activeNetworkInfo.getType() == 0) {
                return 1;
            }
        }
        return -1;
    }
}
