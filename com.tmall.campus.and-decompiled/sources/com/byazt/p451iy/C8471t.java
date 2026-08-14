package com.byazt.p451iy;

import android.content.Context;
import com.byazt.eyk.C7723a;
import com.byazt.p611qp.InterfaceC9635fo;
import com.byazt.p611qp.InterfaceC9639ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.iy.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 58, 15})
public class C8471t {

    /* JADX INFO: renamed from: vf */
    public static final ConcurrentHashMap<String, C8470a> f37299vf = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: vf */
    public static synchronized void m38776vf(Context context, InterfaceC9639ju interfaceC9639ju, InterfaceC9635fo.vf vfVar) {
        if (interfaceC9639ju == null) {
            C7723a.m33730vf(" url、dir and hash is must property   in VideoInfoModel");
            return;
        }
        ConcurrentHashMap<String, C8470a> concurrentHashMap = f37299vf;
        C8470a c8470a = concurrentHashMap.get(interfaceC9639ju.getFileNameKey());
        if (c8470a == null) {
            c8470a = new C8470a(context, interfaceC9639ju);
            concurrentHashMap.put(interfaceC9639ju.getFileNameKey(), c8470a);
            interfaceC9639ju.getPreloadSize();
            interfaceC9639ju.getFileNameKey();
        }
        c8470a.m38774vf(vfVar);
        interfaceC9639ju.getPreloadSize();
        interfaceC9639ju.getFileNameKey();
    }

    /* JADX INFO: renamed from: vf */
    public static synchronized void m38777vf(InterfaceC9639ju interfaceC9639ju) {
        try {
            C8470a c8470aRemove = f37299vf.remove(interfaceC9639ju.getFileNameKey());
            if (c8470aRemove != null) {
                c8470aRemove.m38775vf(true);
            }
            interfaceC9639ju.getPreloadSize();
            interfaceC9639ju.getFileNameKey();
        } catch (Throwable th) {
            throw th;
        }
    }
}
