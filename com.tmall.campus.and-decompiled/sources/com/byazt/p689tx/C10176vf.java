package com.byazt.p689tx;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p090x.C3793d;
import com.byazt.p483kk.C8654t;
import com.byazt.p540nf.InterfaceC9133dt;
import com.byazt.p567om.C9313a;
import com.byazt.p590po.C9508vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.tx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_GET_MINIWUA_FAILED, 16})
public class C10176vf {

    /* JADX INFO: renamed from: vf */
    public final Map<String, C9508vf> f45995vf = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public Map<String, C9508vf> m49666vf() {
        return this.f45995vf;
    }

    /* JADX INFO: renamed from: vf */
    public void m49667vf(String str, C9508vf c9508vf) {
        this.f45995vf.put(str, c9508vf);
    }

    /* JADX INFO: renamed from: vf */
    public C9508vf m49664vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.f45995vf.get(str);
    }

    /* JADX INFO: renamed from: vf */
    public String m49665vf(Context context, Map<String, Object> map, String str) {
        C8654t.m40036vf(context);
        C9508vf c9508vfM49664vf = m49664vf(str);
        if (c9508vfM49664vf != null) {
            return c9508vfM49664vf.getBiddingToken(null, null);
        }
        InterfaceC9133dt interfaceC9133dtM49662a = m49662a(str);
        if (interfaceC9133dtM49662a == null) {
            return null;
        }
        return interfaceC9133dtM49662a.getBiddingToken(context, map);
    }

    /* JADX INFO: renamed from: a */
    public Map<String, Object> m49663a(Context context, Map<String, Object> map, String str) {
        C8654t.m40036vf(context);
        C9508vf c9508vfM49664vf = m49664vf(str);
        if (c9508vfM49664vf != null) {
            HashMap map2 = new HashMap();
            map2.put("buyerId", c9508vfM49664vf.getBiddingToken(context, map));
            map2.put(C3793d.f5678D, c9508vfM49664vf.getSdkInfo(context, map));
            return map2;
        }
        InterfaceC9133dt interfaceC9133dtM49662a = m49662a(str);
        if (interfaceC9133dtM49662a == null) {
            return null;
        }
        return interfaceC9133dtM49662a.getBiddingTokenMap(context, map);
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC9133dt m49662a(String str) {
        return C9313a.m43996vf().m44000vf(str);
    }
}
