package com.baidu.mobads.sdk.internal.p231a;

import com.baidu.mobads.sdk.api.IOAdEvent;
import com.baidu.mobads.sdk.api.IOAdEventListener;
import java.util.Map;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.a.d */
/* JADX INFO: loaded from: classes2.dex */
class C5692d implements IOAdEventListener {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ InterfaceC5689a f21004a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ C5691c f21005b;

    public C5692d(C5691c c5691c, InterfaceC5689a interfaceC5689a) {
        this.f21005b = c5691c;
        this.f21004a = interfaceC5689a;
    }

    @Override // com.baidu.mobads.sdk.api.IOAdEventListener
    public void run(IOAdEvent iOAdEvent) {
        Map<String, Object> data;
        if (iOAdEvent == null || !C5691c.f20995h.equals(iOAdEvent.getType()) || (data = iOAdEvent.getData()) == null || data.isEmpty()) {
            return;
        }
        Object obj = data.get("e_t");
        Object obj2 = data.get("e_n");
        Object obj3 = data.get("e_a");
        if ((obj instanceof String) && (obj2 instanceof String)) {
            data.put("e_r", this.f21004a.handleEvent((String) obj, (String) obj2, obj3 instanceof Object[] ? (Object[]) obj3 : null));
        }
    }
}
