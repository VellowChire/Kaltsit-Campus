package com.kwad.sdk.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import com.kuaishou.weapon.p887p0.C12995g;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class NetworkMonitor {
    private static volatile boolean aKO = false;
    private final List<InterfaceC14533a> aKP;
    private final WeakHashMap<InterfaceC14533a, AdTemplate> aKQ;
    private final Map<InterfaceC14533a, AdTemplate> aKR;
    private boolean aKS;
    private final BroadcastReceiver aKT;

    public enum NetworkState {
        NETWORK_NONE,
        NETWORK_MOBILE,
        NETWORK_WIFI
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.NetworkMonitor$a */
    public interface InterfaceC14533a {
        /* JADX INFO: renamed from: a */
        void mo63292a(NetworkState networkState);
    }

    public /* synthetic */ NetworkMonitor(byte b) {
        this();
    }

    private NetworkMonitor() {
        this.aKP = new CopyOnWriteArrayList();
        WeakHashMap<InterfaceC14533a, AdTemplate> weakHashMap = new WeakHashMap<>();
        this.aKQ = weakHashMap;
        this.aKR = Collections.synchronizedMap(weakHashMap);
        this.aKS = false;
        this.aKT = new BroadcastReceiver() { // from class: com.kwad.sdk.core.NetworkMonitor.1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(@NonNull Context context, Intent intent) {
                ConnectivityManager connectivityManager;
                try {
                    if (ContextCompat.checkSelfPermission(context, C12995g.f54641b) != 0 || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
                        return;
                    }
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        NetworkMonitor.this.m67020b(NetworkState.NETWORK_NONE);
                        return;
                    }
                    if (1 == activeNetworkInfo.getType()) {
                        NetworkMonitor.this.m67020b(NetworkState.NETWORK_WIFI);
                    } else if (activeNetworkInfo.getType() == 0) {
                        NetworkMonitor.this.m67020b(NetworkState.NETWORK_MOBILE);
                    } else {
                        NetworkMonitor.this.m67020b(NetworkState.NETWORK_NONE);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
    }

    public static NetworkMonitor getInstance() {
        return Holder.INSTANCE.getInstance();
    }

    /* JADX INFO: renamed from: a */
    public final void m67022a(Context context, @NonNull InterfaceC14533a interfaceC14533a) {
        m67021bK(context);
        if (this.aKP.contains(interfaceC14533a)) {
            return;
        }
        this.aKP.add(interfaceC14533a);
    }

    /* JADX INFO: renamed from: a */
    public final void m67023a(Context context, @NonNull InterfaceC14533a interfaceC14533a, AdTemplate adTemplate) {
        m67021bK(context);
        this.aKR.put(interfaceC14533a, adTemplate);
    }

    /* JADX INFO: renamed from: a */
    public final void m67024a(InterfaceC14533a interfaceC14533a) {
        if (interfaceC14533a == null) {
            return;
        }
        this.aKP.remove(interfaceC14533a);
    }

    /* JADX INFO: renamed from: bK */
    private synchronized void m67021bK(Context context) {
        if (aKO || context == null) {
            return;
        }
        try {
            context.getApplicationContext().registerReceiver(this.aKT, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
            aKO = true;
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m67020b(NetworkState networkState) {
        Iterator<InterfaceC14533a> it = this.aKP.iterator();
        while (it.hasNext()) {
            it.next().mo63292a(networkState);
        }
    }

    public enum Holder {
        INSTANCE;

        private final NetworkMonitor mInstance = new NetworkMonitor(0);

        Holder() {
        }

        public final NetworkMonitor getInstance() {
            return this.mInstance;
        }
    }
}
