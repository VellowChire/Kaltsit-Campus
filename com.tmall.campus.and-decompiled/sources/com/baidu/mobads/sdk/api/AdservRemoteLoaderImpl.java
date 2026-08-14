package com.baidu.mobads.sdk.api;

import com.baidu.mobads.sdk.internal.C5707an;
import com.baidu.mobads.sdk.internal.C5748c;
import com.baidu.mobads.sdk.internal.C5795f;
import com.baidu.mobads.sdk.internal.InterfaceC5810u;
import dalvik.system.DexClassLoader;

/* JADX INFO: loaded from: classes2.dex */
@Route(path = C5748c.a.f21378a)
public class AdservRemoteLoaderImpl implements InterfaceC5810u {
    @Override // com.baidu.mobads.sdk.internal.InterfaceC5810u
    public void startLoadRemotePhp(double d, C5707an.b bVar) {
        C5795f.m18543a().m18546a(d, bVar);
    }

    @Override // com.baidu.mobads.sdk.internal.InterfaceC5810u
    public DexClassLoader getClassLoaderFromJar(String str, String str2, String str3, ClassLoader classLoader) {
        return C5795f.m18543a().m18544a(str, str2, str3, classLoader);
    }
}
