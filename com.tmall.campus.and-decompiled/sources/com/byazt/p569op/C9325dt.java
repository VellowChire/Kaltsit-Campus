package com.byazt.p569op;

import android.os.Bundle;
import com.byazt.p438ik.InterfaceC8368vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.op.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 232, 71})
public class C9325dt {
    /* JADX INFO: renamed from: vf */
    public static Bundle m44049vf(InterfaceC8368vf interfaceC8368vf) {
        Bundle bundle = new Bundle();
        if (interfaceC8368vf == null) {
            return bundle;
        }
        float fMo31515a = interfaceC8368vf.mo31515a();
        String strMo31517t = interfaceC8368vf.mo31517t();
        Map<String, Object> mapMo31516dt = interfaceC8368vf.mo31516dt();
        if (mapMo31516dt == null) {
            mapMo31516dt = new HashMap<>();
        }
        Object obj = mapMo31516dt.get(MediationConstant.KEY_EXTRA_INFO);
        if (obj instanceof Bundle) {
            Bundle bundle2 = (Bundle) obj;
            bundle2.putFloat("reward_extra_key_reward_amount", fMo31515a);
            bundle2.putString("reward_extra_key_reward_name", strMo31517t);
            return bundle2;
        }
        bundle.putString("reward_extra_key_reward_name", strMo31517t);
        bundle.putFloat("reward_extra_key_reward_amount", fMo31515a);
        Object obj2 = mapMo31516dt.get(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY);
        if (obj2 instanceof Boolean) {
            bundle.putBoolean(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, ((Boolean) obj2).booleanValue());
        }
        Object obj3 = mapMo31516dt.get("transId");
        if (obj3 instanceof String) {
            bundle.putString("transId", (String) obj3);
        }
        Object obj4 = mapMo31516dt.get("reason");
        if (obj4 instanceof Integer) {
            bundle.putInt("reason", ((Integer) obj4).intValue());
        }
        Object obj5 = mapMo31516dt.get("gromoreExtra");
        if (obj5 instanceof String) {
            bundle.putString("gromoreExtra", (String) obj5);
        }
        Object obj6 = mapMo31516dt.get("errorCode");
        if (obj6 instanceof Integer) {
            bundle.putInt("errorCode", ((Integer) obj6).intValue());
        }
        Object obj7 = mapMo31516dt.get(MediationConstant.KEY_ERROR_MSG);
        if (obj7 instanceof String) {
            bundle.putString(MediationConstant.KEY_ERROR_MSG, (String) obj7);
        }
        Object obj8 = mapMo31516dt.get(MediationConstant.KEY_ADN_NAME);
        if (!(obj8 instanceof String)) {
            return bundle;
        }
        bundle.putString(MediationConstant.KEY_ADN_NAME, (String) obj8);
        return bundle;
    }
}
