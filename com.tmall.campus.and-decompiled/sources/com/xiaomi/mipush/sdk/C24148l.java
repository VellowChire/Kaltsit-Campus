package com.xiaomi.mipush.sdk;

import com.xiaomi.push.EnumC24356hk;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.l */
/* JADX INFO: loaded from: classes8.dex */
public class C24148l {

    /* JADX INFO: renamed from: a */
    public static HashMap<EnumC24141e, a> f76015a = new HashMap<>();

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.l$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        public String f76016a;

        /* JADX INFO: renamed from: b */
        public String f76017b;

        public a(String str, String str2) {
            this.f76016a = str;
            this.f76017b = str2;
        }
    }

    static {
        m83980a(EnumC24141e.ASSEMBLE_PUSH_HUAWEI, new a("com.xiaomi.assemble.control.HmsPushManager", "newInstance"));
        m83980a(EnumC24141e.ASSEMBLE_PUSH_FCM, new a("com.xiaomi.assemble.control.FCMPushManager", "newInstance"));
        m83980a(EnumC24141e.ASSEMBLE_PUSH_COS, new a("com.xiaomi.assemble.control.COSPushManager", "newInstance"));
        m83980a(EnumC24141e.ASSEMBLE_PUSH_FTOS, new a("com.xiaomi.assemble.control.FTOSPushManager", "newInstance"));
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24135at m83977a(EnumC24141e enumC24141e) {
        int i = C24149m.f76018a[enumC24141e.ordinal()];
        if (i == 1) {
            return EnumC24135at.UPLOAD_HUAWEI_TOKEN;
        }
        if (i == 2) {
            return EnumC24135at.UPLOAD_FCM_TOKEN;
        }
        if (i == 3) {
            return EnumC24135at.UPLOAD_COS_TOKEN;
        }
        if (i != 4) {
            return null;
        }
        return EnumC24135at.UPLOAD_FTOS_TOKEN;
    }

    /* JADX INFO: renamed from: a */
    public static a m83978a(EnumC24141e enumC24141e) {
        return f76015a.get(enumC24141e);
    }

    /* JADX INFO: renamed from: a */
    public static EnumC24356hk m83979a(EnumC24141e enumC24141e) {
        return EnumC24356hk.AggregatePushSwitch;
    }

    /* JADX INFO: renamed from: a */
    public static void m83980a(EnumC24141e enumC24141e, a aVar) {
        if (aVar != null) {
            f76015a.put(enumC24141e, aVar);
        }
    }
}
