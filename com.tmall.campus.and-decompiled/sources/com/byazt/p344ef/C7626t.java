package com.byazt.p344ef;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.init.MediationConfigUserInfoForSegment;

/* JADX INFO: renamed from: com.byazt.ef.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 748, 15})
public class C7626t {
    /* JADX INFO: renamed from: vf */
    public static final SparseArray<Object> m33016vf(MediationConfigUserInfoForSegment mediationConfigUserInfoForSegment) {
        C7714t c7714tM33658vf = C7714t.m33658vf();
        if (mediationConfigUserInfoForSegment == null) {
            return null;
        }
        c7714tM33658vf.m33666vf(265007, mediationConfigUserInfoForSegment.getCustomInfos());
        c7714tM33658vf.m33667vf(265001, mediationConfigUserInfoForSegment.getUserId());
        c7714tM33658vf.m33667vf(265002, mediationConfigUserInfoForSegment.getChannel());
        c7714tM33658vf.m33667vf(265003, mediationConfigUserInfoForSegment.getSubChannel());
        c7714tM33658vf.m33664vf(265004, mediationConfigUserInfoForSegment.getAge());
        c7714tM33658vf.m33667vf(265005, mediationConfigUserInfoForSegment.getGender());
        c7714tM33658vf.m33667vf(265006, mediationConfigUserInfoForSegment.getUserValueGroup());
        return c7714tM33658vf.m33661a().sparseArray();
    }
}
