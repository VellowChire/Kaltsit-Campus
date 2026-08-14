package com.heytap.mcssdk.p839e;

import android.content.Context;
import com.heytap.mcssdk.p840f.C12368f;
import com.heytap.msp.push.callback.IDataMessageCallBackService;
import com.heytap.msp.push.mode.BaseMode;
import com.heytap.msp.push.mode.DataMessage;

/* JADX INFO: renamed from: com.heytap.mcssdk.e.b */
/* JADX INFO: loaded from: classes4.dex */
public class C12361b implements InterfaceC12362c {
    @Override // com.heytap.mcssdk.p839e.InterfaceC12362c
    /* JADX INFO: renamed from: a */
    public void mo55991a(final Context context, BaseMode baseMode, final IDataMessageCallBackService iDataMessageCallBackService) {
        if (baseMode != null && baseMode.getType() == 4103) {
            final DataMessage dataMessage = (DataMessage) baseMode;
            if (iDataMessageCallBackService != null) {
                C12368f.m56010b(new Runnable() { // from class: com.heytap.mcssdk.e.b.1
                    @Override // java.lang.Runnable
                    public void run() {
                        iDataMessageCallBackService.processMessage(context, dataMessage);
                    }
                });
            }
        }
    }
}
