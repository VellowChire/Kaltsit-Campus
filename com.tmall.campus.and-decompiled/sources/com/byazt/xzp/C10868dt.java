package com.byazt.xzp;

import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.xzp.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_SIGNATURE_NONSUPPORTED_SIGN_TYPE, 71})
public class C10868dt {
    /* JADX INFO: renamed from: vf */
    public static void m53033vf(InterfaceC8368vf interfaceC8368vf, String str) {
        C8651a.m40000a("TMe_reward", "RewardUtils  ".concat(String.valueOf(str)));
        if (interfaceC8368vf != null) {
            C8651a.m40000a("TMe_reward", "rewardItem.getRewardName " + interfaceC8368vf.mo31517t());
            C8651a.m40000a("TMe_reward", "rewardItem.getAmount " + interfaceC8368vf.mo31515a());
            C8651a.m40000a("TMe_reward", "rewardItem.getCustomData() " + interfaceC8368vf.mo31516dt());
            C8651a.m40000a("TMe_reward", "rewardItem.rewardVerify() " + interfaceC8368vf.mo31518vf());
            return;
        }
        C8651a.m40000a("TMe_reward", "rewardItem is null ");
    }
}
