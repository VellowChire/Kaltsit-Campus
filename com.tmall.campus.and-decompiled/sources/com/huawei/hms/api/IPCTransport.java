package com.huawei.hms.api;

import android.os.Bundle;
import com.huawei.hms.core.aidl.C12548a;
import com.huawei.hms.core.aidl.C12549b;
import com.huawei.hms.core.aidl.C12552e;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.InterfaceC12550c;
import com.huawei.hms.core.aidl.RequestHeader;
import com.huawei.hms.support.api.client.AidlApiClient;
import com.huawei.hms.support.api.client.ApiClient;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes5.dex */
public class IPCTransport implements DatagramTransport {

    /* JADX INFO: renamed from: a */
    private final String f53003a;

    /* JADX INFO: renamed from: b */
    private final IMessageEntity f53004b;

    /* JADX INFO: renamed from: c */
    private final Class<? extends IMessageEntity> f53005c;

    /* JADX INFO: renamed from: d */
    private int f53006d;

    public IPCTransport(String str, IMessageEntity iMessageEntity, Class<? extends IMessageEntity> cls) {
        this.f53003a = str;
        this.f53004b = iMessageEntity;
        this.f53005c = cls;
    }

    /* JADX INFO: renamed from: a */
    private int m56269a(ApiClient apiClient, InterfaceC12550c interfaceC12550c) {
        if (!(apiClient instanceof HuaweiApiClientImpl)) {
            if (apiClient instanceof AidlApiClient) {
                AidlApiClient aidlApiClient = (AidlApiClient) apiClient;
                C12549b c12549b = new C12549b(this.f53003a, ProtocolNegotiate.getInstance().getVersion());
                c12549b.m56413a(C12548a.m56409a(c12549b.m56415c()).m56424a(this.f53004b, new Bundle()));
                try {
                    aidlApiClient.getService().mo56416a(c12549b, interfaceC12550c);
                    return 0;
                } catch (Exception e) {
                    HMSLog.m57337e("IPCTransport", "sync call ex:" + e);
                }
            }
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
        C12549b c12549b2 = new C12549b(this.f53003a, ProtocolNegotiate.getInstance().getVersion());
        C12552e c12552eM56409a = C12548a.m56409a(c12549b2.m56415c());
        c12549b2.m56413a(c12552eM56409a.m56424a(this.f53004b, new Bundle()));
        RequestHeader requestHeader = new RequestHeader();
        requestHeader.setAppID(apiClient.getAppID());
        requestHeader.setPackageName(apiClient.getPackageName());
        requestHeader.setSdkVersion(50200300);
        requestHeader.setApiNameList(((HuaweiApiClientImpl) apiClient).getApiNameList());
        requestHeader.setSessionId(apiClient.getSessionId());
        requestHeader.setApiLevel(this.f53006d);
        c12549b2.f53108b = c12552eM56409a.m56424a(requestHeader, new Bundle());
        try {
            HuaweiApiClientImpl huaweiApiClientImpl = (HuaweiApiClientImpl) apiClient;
            if (huaweiApiClientImpl.getService() == null) {
                HMSLog.m57337e("IPCTransport", "HuaweiApiClient is not binded to service yet.");
                return CommonCode.ErrorCode.INTERNAL_ERROR;
            }
            huaweiApiClientImpl.getService().mo56416a(c12549b2, interfaceC12550c);
            return 0;
        } catch (Exception e2) {
            HMSLog.m57337e("IPCTransport", "sync call ex:" + e2);
            return CommonCode.ErrorCode.INTERNAL_ERROR;
        }
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void post(ApiClient apiClient, DatagramTransport.InterfaceC12743a interfaceC12743a) {
        send(apiClient, interfaceC12743a);
    }

    @Override // com.huawei.hms.support.api.transport.DatagramTransport
    public final void send(ApiClient apiClient, DatagramTransport.InterfaceC12743a interfaceC12743a) {
        int iM56269a = m56269a(apiClient, new IPCCallback(this.f53005c, interfaceC12743a));
        if (iM56269a != 0) {
            interfaceC12743a.mo57309a(iM56269a, null);
        }
    }

    public IPCTransport(String str, IMessageEntity iMessageEntity, Class<? extends IMessageEntity> cls, int i) {
        this.f53003a = str;
        this.f53004b = iMessageEntity;
        this.f53005c = cls;
        this.f53006d = i;
    }
}
