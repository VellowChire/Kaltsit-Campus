package com.heytap.mcssdk.p838d;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.C12355d;
import com.heytap.mcssdk.p840f.C12363a;
import com.heytap.mcssdk.p840f.C12365c;
import com.heytap.msp.push.mode.BaseMode;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.heytap.mcssdk.d.c */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC12358c implements InterfaceC12359d {
    /* JADX INFO: renamed from: a */
    public static List<BaseMode> m55989a(Context context, Intent intent) {
        int i;
        BaseMode baseModeMo55986a;
        if (intent == null) {
            return null;
        }
        try {
            i = Integer.parseInt(C12363a.m55996b(intent.getStringExtra("type")));
        } catch (Exception e) {
            C12365c.m56000e("MessageParser--getMessageByIntent--Exception:" + e.getMessage());
            i = 4096;
        }
        C12365c.m55999b("MessageParser--getMessageByIntent--type:" + i);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC12359d interfaceC12359d : C12355d.m55946k().m55976o()) {
            if (interfaceC12359d != null && (baseModeMo55986a = interfaceC12359d.mo55986a(context, i, intent)) != null) {
                arrayList.add(baseModeMo55986a);
            }
        }
        return arrayList;
    }
}
