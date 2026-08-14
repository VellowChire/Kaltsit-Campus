package com.kwad.sdk.mobileid.p1166a.p1167a;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.sdk.mobileid.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15456a {
    private ConnectivityManager aoL;
    private ConnectivityManager.NetworkCallback biZ;
    private volatile boolean bja = false;

    /* JADX INFO: renamed from: com.kwad.sdk.mobileid.a.a.a$a */
    public interface a {
        /* JADX INFO: renamed from: Sl */
        void mo70343Sl();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m70360a(C15456a c15456a, boolean z) {
        c15456a.bja = true;
        return true;
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public final void m70364a(Context context, final a aVar) {
        synchronized (this) {
            try {
                this.aoL = m70362cF(context);
                try {
                    NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addTransportType(0).addCapability(12).build();
                    if (this.biZ == null) {
                        this.biZ = new ConnectivityManager.NetworkCallback() { // from class: com.kwad.sdk.mobileid.a.a.a.1
                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onAvailable(Network network) {
                                C15456a.this.aoL.bindProcessToNetwork(network);
                                if (aVar != null && !C15456a.this.bja) {
                                    aVar.mo70343Sl();
                                }
                                C15456a.m70360a(C15456a.this, true);
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onUnavailable() {
                                C15456a.this.aoL.bindProcessToNetwork(null);
                                C14994c.m68247d("MobileIdManager.RequestMobileDataOnWifiHelper", "onUnavailable unbindNetwork");
                                C15456a.this.m70363Sg();
                            }

                            @Override // android.net.ConnectivityManager.NetworkCallback
                            public final void onLost(Network network) {
                                C15456a.this.aoL.bindProcessToNetwork(null);
                                C14994c.m68247d("MobileIdManager.RequestMobileDataOnWifiHelper", "onLost unbindNetwork");
                                C15456a.this.m70363Sg();
                            }
                        };
                    }
                    if (!this.bja) {
                        this.aoL.requestNetwork(networkRequestBuild, this.biZ);
                    } else {
                        C14994c.m68247d("MobileIdManager.RequestMobileDataOnWifiHelper", "isRequestUaidToken is true unbindNetwork");
                        m70363Sg();
                    }
                } catch (Exception e) {
                    ServiceProvider.reportSdkCaughtException(e);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Sg */
    public final void m70363Sg() {
        synchronized (this) {
            ConnectivityManager.NetworkCallback networkCallback = this.biZ;
            if (networkCallback == null) {
                return;
            }
            try {
                ConnectivityManager connectivityManager = this.aoL;
                if (connectivityManager != null) {
                    connectivityManager.unregisterNetworkCallback(networkCallback);
                }
            } catch (Exception e) {
                ServiceProvider.reportSdkCaughtException(e);
            }
            this.aoL.bindProcessToNetwork(null);
            this.biZ = null;
        }
    }

    /* JADX INFO: renamed from: cF */
    private static ConnectivityManager m70362cF(Context context) {
        return (ConnectivityManager) context.getSystemService("connectivity");
    }
}
