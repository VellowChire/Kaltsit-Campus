package com.huawei.hms.base.log;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: com.huawei.hms.base.log.d */
/* JADX INFO: compiled from: LogCatNode.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12535d implements InterfaceC12533b {

    /* JADX INFO: renamed from: a */
    public InterfaceC12533b f53103a;

    @Override // com.huawei.hms.base.log.InterfaceC12533b
    /* JADX INFO: renamed from: a */
    public void mo56390a(Context context, String str) {
        InterfaceC12533b interfaceC12533b = this.f53103a;
        if (interfaceC12533b != null) {
            interfaceC12533b.mo56390a(context, str);
        }
    }

    @Override // com.huawei.hms.base.log.InterfaceC12533b
    /* JADX INFO: renamed from: a */
    public void mo56391a(String str, int i, String str2, String str3) {
        Log.println(i, "HMSSDK_" + str2, str3);
        InterfaceC12533b interfaceC12533b = this.f53103a;
        if (interfaceC12533b != null) {
            interfaceC12533b.mo56391a(str, i, str2, str3);
        }
    }
}
