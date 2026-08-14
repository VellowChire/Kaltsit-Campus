package com.meizu.cloud.pushsdk.p1195d;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.p1186c.p1189c.InterfaceC16589a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.AbstractC16629a;
import com.meizu.cloud.pushsdk.p1195d.p1197b.EnumC16632b;
import com.meizu.cloud.pushsdk.p1195d.p1197b.InterfaceC16636f;
import com.meizu.cloud.pushsdk.p1195d.p1197b.p1198a.C16630a;
import com.meizu.cloud.pushsdk.p1195d.p1201e.AbstractC16645a;
import com.meizu.cloud.pushsdk.p1195d.p1201e.C16648c;
import com.meizu.cloud.pushsdk.p1195d.p1201e.p1202a.C16646a;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16651c;
import com.meizu.cloud.pushsdk.p1195d.p1203f.C16653e;
import com.meizu.cloud.pushsdk.p1195d.p1203f.EnumC16650b;
import com.meizu.cloud.pushsdk.util.MzSystemUtils;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.d.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16625a {

    /* JADX INFO: renamed from: a */
    public static AbstractC16645a f61865a;

    /* JADX INFO: renamed from: b */
    public static BroadcastReceiver f61866b;

    /* JADX INFO: renamed from: a */
    public static AbstractC16645a m72783a(Context context, InterfaceC16589a interfaceC16589a, InterfaceC16636f interfaceC16636f) {
        if (f61865a == null) {
            synchronized (C16625a.class) {
                try {
                    if (f61865a == null) {
                        AbstractC16645a abstractC16645aM72785a = m72785a(m72789b(context, interfaceC16589a, interfaceC16636f), (C16648c) null, context);
                        f61865a = abstractC16645aM72785a;
                        m72788a(context, abstractC16645aM72785a);
                    }
                } finally {
                }
            }
        }
        return f61865a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC16645a m72784a(Context context, boolean z) {
        if (f61865a == null) {
            synchronized (C16625a.class) {
                try {
                    if (f61865a == null) {
                        f61865a = m72785a(m72789b(context, null, null), (C16648c) null, context);
                    }
                } finally {
                }
            }
        }
        DebugLogger.m72307i("PushAndroidTracker", "can upload subject " + z);
        if (z) {
            f61865a.m72887a(m72786a(context));
        }
        return f61865a;
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC16645a m72785a(AbstractC16629a abstractC16629a, C16648c c16648c, Context context) {
        return new C16646a(new AbstractC16645a.a(abstractC16629a, "PushAndroidTracker", context.getPackageCodePath(), context, C16646a.class).m72891a(EnumC16650b.VERBOSE).m72892a(Boolean.FALSE).m72890a(c16648c).m72889a(4));
    }

    /* JADX INFO: renamed from: a */
    public static C16648c m72786a(Context context) {
        return new C16648c.a().m72915a(context).m72916a();
    }

    /* JADX INFO: renamed from: a */
    public static String m72787a() {
        String str = MzSystemUtils.isOverseas() ? PushConstants.URL_ABROAD_STATICS_DOMAIN : PushConstants.URL_STATICS_DOMAIN;
        DebugLogger.m72305e("QuickTracker", "current statics domain is " + str);
        return str;
    }

    /* JADX INFO: renamed from: a */
    public static void m72788a(Context context, final AbstractC16645a abstractC16645a) {
        if (f61866b != null) {
            return;
        }
        f61866b = new BroadcastReceiver() { // from class: com.meizu.cloud.pushsdk.d.a.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (C16653e.m72934a(context2)) {
                    C16651c.m72924a("QuickTracker", "restart track event: %s", "online true");
                    abstractC16645a.m72884a();
                }
            }
        };
        context.registerReceiver(f61866b, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC16629a m72789b(Context context, InterfaceC16589a interfaceC16589a, InterfaceC16636f interfaceC16636f) {
        AbstractC16629a.a aVarM72808a = new AbstractC16629a.a(m72787a(), context, C16630a.class).m72811a(interfaceC16636f).m72809a(interfaceC16589a).m72808a(1);
        EnumC16632b enumC16632b = EnumC16632b.DefaultGroup;
        return new C16630a(aVarM72808a.m72810a(enumC16632b).m72812b(enumC16632b.m72829a()).m72813c(2));
    }
}
