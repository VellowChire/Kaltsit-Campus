package com.huawei.hms.api;

import android.os.RemoteException;
import android.text.TextUtils;
import com.huawei.hms.core.aidl.C12548a;
import com.huawei.hms.core.aidl.C12549b;
import com.huawei.hms.core.aidl.C12552e;
import com.huawei.hms.core.aidl.IMessageEntity;
import com.huawei.hms.core.aidl.InterfaceC12550c;
import com.huawei.hms.core.aidl.ResponseHeader;
import com.huawei.hms.support.api.transport.DatagramTransport;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes5.dex */
public class IPCCallback extends InterfaceC12550c.a {

    /* JADX INFO: renamed from: a */
    private final Class<? extends IMessageEntity> f53001a;

    /* JADX INFO: renamed from: b */
    private final DatagramTransport.InterfaceC12743a f53002b;

    public IPCCallback(Class<? extends IMessageEntity> cls, DatagramTransport.InterfaceC12743a interfaceC12743a) {
        this.f53001a = cls;
        this.f53002b = interfaceC12743a;
    }

    @Override // com.huawei.hms.core.aidl.InterfaceC12550c
    public void call(C12549b c12549b) throws RemoteException {
        IMessageEntity iMessageEntityNewResponseInstance;
        if (c12549b == null || TextUtils.isEmpty(c12549b.f53107a)) {
            HMSLog.m57337e("IPCCallback", "In call, URI cannot be empty.");
            throw new RemoteException();
        }
        C12552e c12552eM56409a = C12548a.m56409a(c12549b.m56415c());
        if (c12549b.m56414b() > 0) {
            iMessageEntityNewResponseInstance = newResponseInstance();
            if (iMessageEntityNewResponseInstance != null) {
                c12552eM56409a.m56425a(c12549b.m56412a(), iMessageEntityNewResponseInstance);
            }
        } else {
            iMessageEntityNewResponseInstance = null;
        }
        if (c12549b.f53108b == null) {
            this.f53002b.mo57309a(0, iMessageEntityNewResponseInstance);
            return;
        }
        ResponseHeader responseHeader = new ResponseHeader();
        c12552eM56409a.m56425a(c12549b.f53108b, responseHeader);
        this.f53002b.mo57309a(responseHeader.getStatusCode(), iMessageEntityNewResponseInstance);
    }

    public IMessageEntity newResponseInstance() {
        Class<? extends IMessageEntity> cls = this.f53001a;
        if (cls == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException e) {
            HMSLog.m57337e("IPCCallback", "In newResponseInstance, instancing exception." + e.getMessage());
            return null;
        }
    }
}
