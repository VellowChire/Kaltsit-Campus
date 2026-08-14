package com.byazt.p611qp;

import android.content.Context;

/* JADX INFO: renamed from: com.byazt.qp.fo */
/* JADX INFO: loaded from: classes3.dex */
public interface InterfaceC9635fo {

    /* JADX INFO: renamed from: com.byazt.qp.fo$vf */
    public interface vf {
        void cancel(InterfaceC9639ju interfaceC9639ju, int i);

        void onVideoPreloadFail(InterfaceC9639ju interfaceC9639ju, int i, String str);

        void onVideoPreloadSuccess(InterfaceC9639ju interfaceC9639ju, int i);
    }

    void execVideoPreload(Context context, InterfaceC9639ju interfaceC9639ju, vf vfVar);
}
