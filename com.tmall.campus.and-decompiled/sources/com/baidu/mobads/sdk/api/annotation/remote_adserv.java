package com.baidu.mobads.sdk.api.annotation;

import com.baidu.mobads.sdk.api.AdservRemoteLoaderImpl;
import com.baidu.mobads.sdk.api.RouteInfo;
import com.baidu.mobads.sdk.internal.C5748c;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class remote_adserv {
    public static HashMap<String, RouteInfo> getRoutesMap() {
        HashMap<String, RouteInfo> map = new HashMap<>();
        map.put(C5748c.a.f21378a, RouteInfo.build(AdservRemoteLoaderImpl.class, C5748c.a.f21378a));
        return map;
    }
}
