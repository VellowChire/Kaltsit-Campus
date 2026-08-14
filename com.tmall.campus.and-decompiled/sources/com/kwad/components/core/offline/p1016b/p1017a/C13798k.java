package com.kwad.components.core.offline.p1016b.p1017a;

import android.content.Context;
import com.kwad.components.offline.api.core.network.INetworkChangeListener;
import com.kwad.components.offline.api.core.network.INetworkManager;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15599by;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13798k implements INetworkManager {
    private List<INetworkChangeListener> abH = new CopyOnWriteArrayList();
    private NetworkMonitor.InterfaceC14533a abI;

    @Override // com.kwad.components.offline.api.core.network.INetworkManager
    public final int getNetworkType(Context context) {
        return C15562aq.m70993dB(context);
    }

    @Override // com.kwad.components.offline.api.core.network.INetworkManager
    public final void addNetworkChangeListener(Context context, INetworkChangeListener iNetworkChangeListener) {
        if (iNetworkChangeListener != null) {
            m64018aE(context);
            this.abH.add(iNetworkChangeListener);
        }
    }

    @Override // com.kwad.components.offline.api.core.network.INetworkManager
    public final void removeNetworkChangeListener(Context context, INetworkChangeListener iNetworkChangeListener) {
        this.abH.remove(iNetworkChangeListener);
    }

    /* JADX INFO: renamed from: aE */
    private void m64018aE(final Context context) {
        if (this.abI != null) {
            return;
        }
        this.abI = new NetworkMonitor.InterfaceC14533a() { // from class: com.kwad.components.core.offline.b.a.k.1
            @Override // com.kwad.sdk.core.NetworkMonitor.InterfaceC14533a
            /* JADX INFO: renamed from: a */
            public final void mo63292a(NetworkMonitor.NetworkState networkState) {
                C15599by.postOnUiThread(new Runnable() { // from class: com.kwad.components.core.offline.b.a.k.1.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        int networkType = C13798k.this.getNetworkType(context);
                        Iterator it = C13798k.this.abH.iterator();
                        while (it.hasNext()) {
                            ((INetworkChangeListener) it.next()).networkChange(networkType);
                        }
                    }
                });
            }
        };
        NetworkMonitor.getInstance().m67022a(context, this.abI);
    }
}
