package com.xiaomi.mipush.sdk;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.service.C24457ar;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.f */
/* JADX INFO: loaded from: classes8.dex */
public class C24142f implements AbstractPushManager {

    /* JADX INFO: renamed from: a */
    public static volatile C24142f f76003a;

    /* JADX INFO: renamed from: a */
    public Context f76004a;

    /* JADX INFO: renamed from: a */
    public PushConfiguration f76005a;

    /* JADX INFO: renamed from: a */
    public boolean f76007a = false;

    /* JADX INFO: renamed from: a */
    public Map<EnumC24141e, AbstractPushManager> f76006a = new HashMap();

    public C24142f(Context context) {
        this.f76004a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static C24142f m83957a(Context context) {
        if (f76003a == null) {
            synchronized (C24142f.class) {
                try {
                    if (f76003a == null) {
                        f76003a = new C24142f(context);
                    }
                } finally {
                }
            }
        }
        return f76003a;
    }

    /* JADX INFO: renamed from: a */
    public AbstractPushManager m83960a(EnumC24141e enumC24141e) {
        return this.f76006a.get(enumC24141e);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x01a7  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m83961a() {
        AbstractPushManager abstractPushManagerM83960a;
        AbstractPushManager abstractPushManagerM83960a2;
        AbstractPushManager abstractPushManagerM83960a3;
        AbstractPushManager abstractPushManagerM83960a4;
        PushConfiguration pushConfiguration = this.f76005a;
        if (pushConfiguration != null) {
            if (pushConfiguration.getOpenHmsPush()) {
                StringBuilder sb = new StringBuilder();
                sb.append("ASSEMBLE_PUSH : ");
                sb.append(" HW user switch : " + this.f76005a.getOpenHmsPush() + " HW online switch : " + C24145i.m83971a(this.f76004a, EnumC24141e.ASSEMBLE_PUSH_HUAWEI) + " HW isSupport : " + EnumC24122af.HUAWEI.equals(C24150n.m83981a(this.f76004a)));
                AbstractC24090b.m83710a(sb.toString());
            }
            if (this.f76005a.getOpenHmsPush()) {
                Context context = this.f76004a;
                EnumC24141e enumC24141e = EnumC24141e.ASSEMBLE_PUSH_HUAWEI;
                if (C24145i.m83971a(context, enumC24141e) && EnumC24122af.HUAWEI.equals(C24150n.m83981a(this.f76004a))) {
                    if (!m83965a(enumC24141e)) {
                        m83964a(enumC24141e, C24125aj.m83839a(this.f76004a, enumC24141e));
                    }
                    AbstractC24090b.m83717c("hw manager add to list");
                } else {
                    EnumC24141e enumC24141e2 = EnumC24141e.ASSEMBLE_PUSH_HUAWEI;
                    if (m83965a(enumC24141e2) && (abstractPushManagerM83960a = m83960a(enumC24141e2)) != null) {
                        m83963a(enumC24141e2);
                        abstractPushManagerM83960a.unregister();
                    }
                }
            }
            if (this.f76005a.getOpenFCMPush()) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("ASSEMBLE_PUSH : ");
                sb2.append(" FCM user switch : " + this.f76005a.getOpenFCMPush() + " FCM online switch : " + C24145i.m83971a(this.f76004a, EnumC24141e.ASSEMBLE_PUSH_FCM) + " FCM isSupport : " + C24150n.m83983a(this.f76004a));
                AbstractC24090b.m83710a(sb2.toString());
            }
            if (this.f76005a.getOpenFCMPush()) {
                Context context2 = this.f76004a;
                EnumC24141e enumC24141e3 = EnumC24141e.ASSEMBLE_PUSH_FCM;
                if (C24145i.m83971a(context2, enumC24141e3) && C24150n.m83983a(this.f76004a)) {
                    if (!m83965a(enumC24141e3)) {
                        m83964a(enumC24141e3, C24125aj.m83839a(this.f76004a, enumC24141e3));
                    }
                    AbstractC24090b.m83717c("fcm manager add to list");
                } else {
                    EnumC24141e enumC24141e4 = EnumC24141e.ASSEMBLE_PUSH_FCM;
                    if (m83965a(enumC24141e4) && (abstractPushManagerM83960a2 = m83960a(enumC24141e4)) != null) {
                        m83963a(enumC24141e4);
                        abstractPushManagerM83960a2.unregister();
                    }
                }
            }
            if (this.f76005a.getOpenCOSPush()) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append("ASSEMBLE_PUSH : ");
                sb3.append(" COS user switch : " + this.f76005a.getOpenCOSPush() + " COS online switch : " + C24145i.m83971a(this.f76004a, EnumC24141e.ASSEMBLE_PUSH_COS) + " COS isSupport : " + C24150n.m83984b(this.f76004a));
                AbstractC24090b.m83710a(sb3.toString());
            }
            if (this.f76005a.getOpenCOSPush()) {
                Context context3 = this.f76004a;
                EnumC24141e enumC24141e5 = EnumC24141e.ASSEMBLE_PUSH_COS;
                if (C24145i.m83971a(context3, enumC24141e5) && C24150n.m83984b(this.f76004a)) {
                    m83964a(enumC24141e5, C24125aj.m83839a(this.f76004a, enumC24141e5));
                } else {
                    EnumC24141e enumC24141e6 = EnumC24141e.ASSEMBLE_PUSH_COS;
                    if (m83965a(enumC24141e6) && (abstractPushManagerM83960a3 = m83960a(enumC24141e6)) != null) {
                        m83963a(enumC24141e6);
                        abstractPushManagerM83960a3.unregister();
                    }
                }
            }
            if (this.f76005a.getOpenFTOSPush()) {
                Context context4 = this.f76004a;
                EnumC24141e enumC24141e7 = EnumC24141e.ASSEMBLE_PUSH_FTOS;
                if (C24145i.m83971a(context4, enumC24141e7) && C24150n.m83985c(this.f76004a)) {
                    m83964a(enumC24141e7, C24125aj.m83839a(this.f76004a, enumC24141e7));
                    return;
                }
            }
            EnumC24141e enumC24141e8 = EnumC24141e.ASSEMBLE_PUSH_FTOS;
            if (!m83965a(enumC24141e8) || (abstractPushManagerM83960a4 = m83960a(enumC24141e8)) == null) {
                return;
            }
            m83963a(enumC24141e8);
            abstractPushManagerM83960a4.unregister();
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83962a(PushConfiguration pushConfiguration) {
        this.f76005a = pushConfiguration;
        this.f76007a = C24457ar.m86099a(this.f76004a).m86107a(EnumC24356hk.AggregatePushSwitch.m85185a(), true);
        if (this.f76005a.getOpenHmsPush() || this.f76005a.getOpenFCMPush() || this.f76005a.getOpenCOSPush()) {
            C24457ar.m86099a(this.f76004a).m86105a(new C24143g(this, 101, "assemblePush"));
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83963a(EnumC24141e enumC24141e) {
        this.f76006a.remove(enumC24141e);
    }

    /* JADX INFO: renamed from: a */
    public void m83964a(EnumC24141e enumC24141e, AbstractPushManager abstractPushManager) {
        if (abstractPushManager != null) {
            if (this.f76006a.containsKey(enumC24141e)) {
                this.f76006a.remove(enumC24141e);
            }
            this.f76006a.put(enumC24141e, abstractPushManager);
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m83965a(EnumC24141e enumC24141e) {
        return this.f76006a.containsKey(enumC24141e);
    }

    /* JADX INFO: renamed from: b */
    public boolean m83966b(EnumC24141e enumC24141e) {
        int i = C24144h.f76009a[enumC24141e.ordinal()];
        boolean openCOSPush = false;
        if (i == 1) {
            PushConfiguration pushConfiguration = this.f76005a;
            if (pushConfiguration != null) {
                return pushConfiguration.getOpenHmsPush();
            }
            return false;
        }
        if (i == 2) {
            PushConfiguration pushConfiguration2 = this.f76005a;
            if (pushConfiguration2 != null) {
                return pushConfiguration2.getOpenFCMPush();
            }
            return false;
        }
        if (i == 3) {
            PushConfiguration pushConfiguration3 = this.f76005a;
            if (pushConfiguration3 != null) {
                openCOSPush = pushConfiguration3.getOpenCOSPush();
            }
        } else if (i != 4) {
            return false;
        }
        PushConfiguration pushConfiguration4 = this.f76005a;
        return pushConfiguration4 != null ? pushConfiguration4.getOpenFTOSPush() : openCOSPush;
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void register() {
        AbstractC24090b.m83710a("ASSEMBLE_PUSH : assemble push register");
        if (this.f76006a.size() <= 0) {
            m83961a();
        }
        if (this.f76006a.size() > 0) {
            for (AbstractPushManager abstractPushManager : this.f76006a.values()) {
                if (abstractPushManager != null) {
                    abstractPushManager.register();
                }
            }
            C24145i.m83970a(this.f76004a);
        }
    }

    @Override // com.xiaomi.mipush.sdk.AbstractPushManager
    public void unregister() {
        AbstractC24090b.m83710a("ASSEMBLE_PUSH : assemble push unregister");
        for (AbstractPushManager abstractPushManager : this.f76006a.values()) {
            if (abstractPushManager != null) {
                abstractPushManager.unregister();
            }
        }
        this.f76006a.clear();
    }
}
