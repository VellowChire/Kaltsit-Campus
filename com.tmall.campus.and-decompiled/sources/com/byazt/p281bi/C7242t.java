package com.byazt.p281bi;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.lrx.SSWebView;
import com.byazt.p592pr.AbstractC9516vf;
import com.byazt.p592pr.C9518y;
import com.byazt.p592pr.InterfaceC9515t;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.bi.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, 15})
public class C7242t {

    /* JADX INFO: renamed from: a */
    public AbstractC9516vf f30359a;

    /* JADX INFO: renamed from: vf */
    public C9518y f30360vf;

    /* JADX INFO: renamed from: vf */
    public C9518y m29915vf(Context context, SSWebView sSWebView, InterfaceC9515t interfaceC9515t, AbstractC9516vf abstractC9516vf, Set<String> set, C9518y.vf vfVar) {
        if (this.f30360vf == null) {
            C9518y c9518yM45540vf = C9518y.m45540vf(context, sSWebView, interfaceC9515t, abstractC9516vf, set, vfVar, true);
            this.f30360vf = c9518yM45540vf;
            c9518yM45540vf.m45561dt(false);
        }
        this.f30359a = abstractC9516vf;
        return this.f30360vf;
    }
}
