package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C24148l;
import com.xiaomi.push.C24199bi;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.aj */
/* JADX INFO: loaded from: classes8.dex */
public class C24125aj {
    /* JADX INFO: renamed from: a */
    public static AbstractPushManager m83839a(Context context, EnumC24141e enumC24141e) {
        return m83840b(context, enumC24141e);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractPushManager m83840b(Context context, EnumC24141e enumC24141e) {
        C24148l.a aVarM83978a = C24148l.m83978a(enumC24141e);
        if (aVarM83978a == null || TextUtils.isEmpty(aVarM83978a.f76016a) || TextUtils.isEmpty(aVarM83978a.f76017b)) {
            return null;
        }
        return (AbstractPushManager) C24199bi.m84167a(aVarM83978a.f76016a, aVarM83978a.f76017b, context);
    }
}
