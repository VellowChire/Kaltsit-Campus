package com.heytap.mcssdk;

import android.content.Context;
import android.content.Intent;
import com.heytap.mcssdk.p838d.AbstractC12358c;
import com.heytap.mcssdk.p839e.InterfaceC12362c;
import com.heytap.mcssdk.p840f.C12365c;
import com.heytap.mcssdk.p840f.C12368f;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import java.util.List;

/* JADX INFO: renamed from: com.heytap.mcssdk.c */
/* JADX INFO: loaded from: classes4.dex */
public class C12353c {
    /* JADX INFO: renamed from: a */
    public static void m55932a(final Context context, final Intent intent, final IDataMessageCallBackService iDataMessageCallBackService) {
        if (context == null) {
            C12365c.m56000e("context is null , please check param of parseIntent()");
            return;
        }
        if (intent == null) {
            C12365c.m56000e("intent is null , please check param of parseIntent()");
        } else if (iDataMessageCallBackService == null) {
            C12365c.m56000e("callback is null , please check param of parseIntent()");
        } else {
            C12368f.m56009a(new Runnable() { // from class: com.heytap.mcssdk.c.1
                @Override // java.lang.Runnable
                public void run() {
                    List<BaseMode> listM55989a = AbstractC12358c.m55989a(context, intent);
                    if (listM55989a == null) {
                        return;
                    }
                    for (BaseMode baseMode : listM55989a) {
                        if (baseMode != null) {
                            for (InterfaceC12362c interfaceC12362c : C12355d.m55946k().m55977p()) {
                                if (interfaceC12362c != null) {
                                    interfaceC12362c.mo55991a(context, baseMode, iDataMessageCallBackService);
                                }
                            }
                        }
                    }
                }
            });
        }
    }
}
