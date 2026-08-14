package com.meishu.sdk.core;

import com.meishu.sdk.platform.PlatformFactory;
import java.util.Map;

/* JADX INFO: renamed from: com.meishu.sdk.core.a */
/* JADX INFO: compiled from: AdCore.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15901a {

    /* JADX INFO: renamed from: a */
    public static Map<String, InterfaceC15970e> f59771a = PlatformFactory.createAll();

    /* JADX INFO: renamed from: a */
    public static InterfaceC15970e m71656a(String str) {
        return f59771a.get(str);
    }
}
