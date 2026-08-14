package com.byazt.p791yk;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.yk.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1012, 73})
public class C10919i {

    /* JADX INFO: renamed from: a */
    public final int f49555a;

    /* JADX INFO: renamed from: dt */
    public final boolean f49556dt;

    /* JADX INFO: renamed from: t */
    public final String f49557t;

    /* JADX INFO: renamed from: vf */
    public final boolean f49558vf;

    public C10919i(boolean z, int i, String str, boolean z2) {
        this.f49558vf = z;
        this.f49555a = i;
        this.f49557t = str;
        this.f49556dt = z2;
    }

    public String toString() {
        return "AdEventUploadResult{mSuccess=" + this.f49558vf + ", mStatusCode=" + this.f49555a + ", mMsg='" + this.f49557t + DinamicTokenizer.TokenSQ + ", mIsDataError=" + this.f49556dt + DinamicTokenizer.TokenRBR;
    }
}
