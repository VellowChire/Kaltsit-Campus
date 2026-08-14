package com.heytap.mcssdk.p839e;

import android.content.Context;
import com.heytap.mcssdk.C12355d;
import com.heytap.mcssdk.p837c.C12354a;
import com.heytap.mcssdk.p840f.C12365c;
import com.heytap.mcssdk.p840f.C12368f;
import com.heytap.mcssdk.p840f.C12369g;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;

/* JADX INFO: renamed from: com.heytap.mcssdk.e.a */
/* JADX INFO: loaded from: classes4.dex */
public class C12360a implements InterfaceC12362c {
    @Override // com.heytap.mcssdk.p839e.InterfaceC12362c
    /* JADX INFO: renamed from: a */
    public void mo55991a(Context context, BaseMode baseMode, IDataMessageCallBackService iDataMessageCallBackService) {
        if (baseMode != null && baseMode.getType() == 4105) {
            final C12354a c12354a = (C12354a) baseMode;
            C12365c.m55999b("mcssdk-CallBackResultProcessor:" + c12354a.toString());
            C12368f.m56010b(new Runnable() { // from class: com.heytap.mcssdk.e.a.1
                @Override // java.lang.Runnable
                public void run() {
                    C12360a.this.m55992a(c12354a, C12355d.m55946k());
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m55992a(C12354a c12354a, C12355d c12355d) {
        String str;
        if (c12354a == null) {
            str = "message is null , please check param of parseCommandMessage(2)";
        } else if (c12355d == null) {
            str = "pushService is null , please check param of parseCommandMessage(2)";
        } else {
            if (c12355d.m55978q() != null) {
                int iM55938e = c12354a.m55938e();
                if (iM55938e == 12289) {
                    if (c12354a.m55942g() == 0) {
                        c12355d.m55958a(c12354a.m55940f());
                    }
                    c12355d.m55978q().onRegister(c12354a.m55942g(), c12354a.m55940f());
                    return;
                } else {
                    if (iM55938e == 12290) {
                        c12355d.m55978q().onUnRegister(c12354a.m55942g());
                        return;
                    }
                    if (iM55938e == 12298) {
                        c12355d.m55978q().onSetPushTime(c12354a.m55942g(), c12354a.m55940f());
                        return;
                    } else if (iM55938e == 12306) {
                        c12355d.m55978q().onGetPushStatus(c12354a.m55942g(), C12369g.m56011a(c12354a.m55940f()));
                        return;
                    } else {
                        if (iM55938e != 12309) {
                            return;
                        }
                        c12355d.m55978q().onGetNotificationStatus(c12354a.m55942g(), C12369g.m56011a(c12354a.m55940f()));
                        return;
                    }
                }
            }
            str = "pushService.getPushCallback() is null , please check param of parseCommandMessage(2)";
        }
        C12365c.m56000e(str);
    }
}
