package com.baidu.mobads.sdk.internal;

import com.baidu.mobads.sdk.api.RouteInfo;
import java.lang.reflect.Method;
import java.util.HashMap;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.as */
/* JADX INFO: loaded from: classes2.dex */
public class C5712as extends RouteInfo {

    /* JADX INFO: renamed from: a */
    private InterfaceC5822y f21106a;

    public C5712as(String str) {
        setPath(str);
        m18031b();
    }

    /* JADX INFO: renamed from: a */
    public Object m18032a() {
        return this.f21106a;
    }

    /* JADX INFO: renamed from: b */
    private void m18031b() {
        RouteInfo routeInfo;
        try {
            Method declaredMethod = Class.forName(C5823z.f21876at + getPath()).getDeclaredMethod("getRoutesMap", new Class[0]);
            declaredMethod.setAccessible(true);
            HashMap map = (HashMap) declaredMethod.invoke(null, new Object[0]);
            if (map == null || map.size() <= 0 || (routeInfo = (RouteInfo) map.get(getPath())) == null) {
                return;
            }
            this.f21106a = (InterfaceC5822y) routeInfo.getDestination().getConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Throwable unused) {
        }
    }
}
