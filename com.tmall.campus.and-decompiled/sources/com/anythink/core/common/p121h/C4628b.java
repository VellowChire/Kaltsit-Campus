package com.anythink.core.common.p121h;

import com.anythink.core.api.ATAdInfo;
import com.anythink.core.api.ATRequestingInfo;
import java.util.List;

/* JADX INFO: renamed from: com.anythink.core.common.h.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C4628b extends ATRequestingInfo {

    /* JADX INFO: renamed from: a */
    protected List<ATAdInfo> f12678a;

    /* JADX INFO: renamed from: b */
    protected List<ATAdInfo> f12679b;

    public C4628b(List<ATAdInfo> list, List<ATAdInfo> list2) {
        this.f12678a = list;
        this.f12679b = list2;
    }

    @Override // com.anythink.core.api.ATRequestingInfo
    public final List<ATAdInfo> getBiddingAttemptAdInfoList() {
        return this.f12679b;
    }

    @Override // com.anythink.core.api.ATRequestingInfo
    public final List<ATAdInfo> getLoadingAdInfoList() {
        return this.f12678a;
    }
}
