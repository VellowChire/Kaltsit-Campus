package com.taobao.monitor.network;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkSenderProxy implements INetworkSender {
    public static volatile NetworkSenderProxy singleton;
    public final List<INetworkSender> senderList = new ArrayList();

    public static NetworkSenderProxy instance() {
        if (singleton == null) {
            synchronized (NetworkSenderProxy.class) {
                try {
                    if (singleton == null) {
                        singleton = new NetworkSenderProxy();
                    }
                } finally {
                }
            }
        }
        return singleton;
    }

    public NetworkSenderProxy addSender(INetworkSender iNetworkSender) {
        if (iNetworkSender != null) {
            this.senderList.add(iNetworkSender);
        }
        return this;
    }

    public boolean removeSender(Class cls) {
        if (cls == null) {
            return false;
        }
        Iterator<INetworkSender> it = this.senderList.iterator();
        while (it.hasNext()) {
            INetworkSender next = it.next();
            if (next != null && next.getClass() == cls) {
                it.remove();
            }
        }
        return false;
    }

    @Override // com.taobao.monitor.network.INetworkSender
    public void send(String str, String str2, boolean z) {
        for (INetworkSender iNetworkSender : this.senderList) {
            if (iNetworkSender != null) {
                iNetworkSender.send(str, str2, z);
            }
        }
    }
}
