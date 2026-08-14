package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.C24138b;
import com.xiaomi.push.C24379ig;
import com.xiaomi.push.C24385im;
import com.xiaomi.push.EnumC24286ev;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class MiPushClient4Hybrid {
    public static Map<String, C24138b.a> dataMap = new HashMap();
    public static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static void onReceiveRegisterResult(Context context, C24379ig c24379ig) {
        ArrayList arrayList;
        C24138b.a aVar;
        String strM85606b = c24379ig.m85606b();
        if (c24379ig.m85600a() == 0 && (aVar = dataMap.get(strM85606b)) != null) {
            aVar.m83945a(c24379ig.f77561e, c24379ig.f77562f);
            C24138b.m83918a(context).m83924a(strM85606b, aVar);
        }
        if (TextUtils.isEmpty(c24379ig.f77561e)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add(c24379ig.f77561e);
        }
        PushMessageHelper.generateCommandMessage(EnumC24286ev.COMMAND_REGISTER.f76528a, arrayList, c24379ig.f77551a, c24379ig.f77560d, null);
    }

    public static void onReceiveUnregisterResult(Context context, C24385im c24385im) {
        PushMessageHelper.generateCommandMessage(EnumC24286ev.COMMAND_UNREGISTER.f76528a, null, c24385im.f77684a, c24385im.f77692d, null);
        c24385im.m85717a();
    }
}
