package com.huawei.hms.support.api.transport;

import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.support.api.client.ApiClient;

/* JADX INFO: loaded from: classes5.dex */
public interface DatagramTransport {

    /* JADX INFO: renamed from: com.huawei.hms.support.api.transport.DatagramTransport$a */
    public interface InterfaceC12743a {
        /* JADX INFO: renamed from: a */
        void mo57309a(int i, IMessageEntity iMessageEntity);
    }

    void post(ApiClient apiClient, InterfaceC12743a interfaceC12743a);

    void send(ApiClient apiClient, InterfaceC12743a interfaceC12743a);
}
