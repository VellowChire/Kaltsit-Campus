package com.xiaomi.mipush.sdk;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.HashMap;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ao */
/* JADX INFO: loaded from: classes8.dex */
public class HandlerC24130ao extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24129an f75966a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC24130ao(C24129an c24129an, Looper looper) {
        super(looper);
        this.f75966a = c24129an;
    }

    @Override // android.os.Handler
    public void dispatchMessage(Message message) {
        C24129an c24129an;
        HashMap<String, String> mapM83969a;
        C24129an c24129an2;
        if (message.what != 19) {
            return;
        }
        String str = (String) message.obj;
        int i = message.arg1;
        synchronized (C24121ae.class) {
            try {
                if (C24121ae.m83825a(this.f75966a.f75954a).m83830a(str)) {
                    if (C24121ae.m83825a(this.f75966a.f75954a).m83826a(str) < 10) {
                        EnumC24135at enumC24135at = EnumC24135at.DISABLE_PUSH;
                        if (enumC24135at.ordinal() == i && "syncing".equals(C24121ae.m83825a(this.f75966a.f75954a).m83827a(enumC24135at))) {
                            c24129an2 = this.f75966a;
                        } else {
                            enumC24135at = EnumC24135at.ENABLE_PUSH;
                            if (enumC24135at.ordinal() == i && "syncing".equals(C24121ae.m83825a(this.f75966a.f75954a).m83827a(enumC24135at))) {
                                c24129an2 = this.f75966a;
                            } else {
                                EnumC24135at enumC24135at2 = EnumC24135at.UPLOAD_HUAWEI_TOKEN;
                                if (enumC24135at2.ordinal() == i && "syncing".equals(C24121ae.m83825a(this.f75966a.f75954a).m83827a(enumC24135at2))) {
                                    c24129an = this.f75966a;
                                    mapM83969a = C24145i.m83969a(c24129an.f75954a, EnumC24141e.ASSEMBLE_PUSH_HUAWEI);
                                } else {
                                    enumC24135at2 = EnumC24135at.UPLOAD_FCM_TOKEN;
                                    if (enumC24135at2.ordinal() == i && "syncing".equals(C24121ae.m83825a(this.f75966a.f75954a).m83827a(enumC24135at2))) {
                                        c24129an = this.f75966a;
                                        mapM83969a = C24145i.m83969a(c24129an.f75954a, EnumC24141e.ASSEMBLE_PUSH_FCM);
                                    } else {
                                        enumC24135at2 = EnumC24135at.UPLOAD_COS_TOKEN;
                                        if (enumC24135at2.ordinal() == i && "syncing".equals(C24121ae.m83825a(this.f75966a.f75954a).m83827a(enumC24135at2))) {
                                            c24129an = this.f75966a;
                                            mapM83969a = C24145i.m83969a(c24129an.f75954a, EnumC24141e.ASSEMBLE_PUSH_COS);
                                        } else {
                                            enumC24135at2 = EnumC24135at.UPLOAD_FTOS_TOKEN;
                                            if (enumC24135at2.ordinal() == i && "syncing".equals(C24121ae.m83825a(this.f75966a.f75954a).m83827a(enumC24135at2))) {
                                                c24129an = this.f75966a;
                                                mapM83969a = C24145i.m83969a(c24129an.f75954a, EnumC24141e.ASSEMBLE_PUSH_FTOS);
                                            }
                                            C24121ae.m83825a(this.f75966a.f75954a).m83831b(str);
                                        }
                                    }
                                }
                                c24129an.m83886a(str, enumC24135at2, false, (HashMap<String, String>) mapM83969a);
                                C24121ae.m83825a(this.f75966a.f75954a).m83831b(str);
                            }
                        }
                        c24129an2.m83886a(str, enumC24135at, true, (HashMap<String, String>) null);
                        C24121ae.m83825a(this.f75966a.f75954a).m83831b(str);
                    } else {
                        C24121ae.m83825a(this.f75966a.f75954a).m83832c(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
