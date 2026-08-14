package com.byazt.p325di;

import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;

/* JADX INFO: renamed from: com.byazt.di.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.IMAGE_LIST_SIZE_CODE, 16})
public class C7515vf {

    /* JADX INFO: renamed from: vf */
    public static volatile InterfaceC7511a f31861vf;

    /* JADX INFO: renamed from: vf */
    public static InterfaceC7511a m32144vf(InterfaceC7877i interfaceC7877i) {
        if (f31861vf == null) {
            synchronized (InterfaceC7511a.class) {
                try {
                    if (f31861vf == null) {
                        f31861vf = new C7514t(new C7516w(interfaceC7877i), interfaceC7877i);
                    }
                } finally {
                }
            }
        }
        return f31861vf;
    }
}
