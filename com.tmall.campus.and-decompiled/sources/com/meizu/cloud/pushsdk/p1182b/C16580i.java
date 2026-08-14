package com.meizu.cloud.pushsdk.p1182b;

import com.meizu.cloud.pushsdk.p1182b.p1184b.C16567a;
import com.meizu.cloud.pushsdk.p1182b.p1184b.C16570d;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.b.i */
/* JADX INFO: loaded from: classes5.dex */
public class C16580i {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static String m72445a(String str) {
        C16570d c16570dM72416a = C16567a.m72410a("android.os.SystemProperties").m72412a("get", String.class).m72416a(str);
        if (c16570dM72416a.f61565a) {
            return (String) c16570dM72416a.f61566b;
        }
        return null;
    }
}
