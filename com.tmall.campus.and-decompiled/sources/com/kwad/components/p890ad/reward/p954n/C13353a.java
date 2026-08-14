package com.kwad.components.p890ad.reward.p954n;

import android.content.Context;
import com.alibaba.wireless.security.SecExceptionCode;
import com.kwad.components.p890ad.reward.C13290g;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13353a implements InterfaceC13354b {
    private Context mContext;

    /* JADX INFO: renamed from: uj */
    private C13290g f56957uj;

    public C13353a(Context context, C13290g c13290g) {
        this.f56957uj = c13290g;
        this.mContext = context;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
    /* JADX INFO: renamed from: if */
    public final void mo61391if() {
        this.f56957uj.m61046a(1, this.mContext, 1, 1);
    }

    @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
    /* JADX INFO: renamed from: jE */
    public void mo61392jE() {
        this.f56957uj.m61046a(1, this.mContext, 13, 2);
    }

    @Override // com.kwad.components.p890ad.reward.p954n.InterfaceC13354b
    /* JADX INFO: renamed from: jF */
    public void mo61393jF() {
        this.f56957uj.m61046a(1, this.mContext, SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, 2);
    }
}
