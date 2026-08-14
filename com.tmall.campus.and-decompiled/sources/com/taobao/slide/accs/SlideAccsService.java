package com.taobao.slide.accs;

import com.taobao.accs.base.TaoBaseService;
import com.taobao.slide.api.SlideLoad;
import com.taobao.slide.util.SLog;

/* JADX INFO: loaded from: classes6.dex */
public class SlideAccsService extends TaoBaseService {
    @Override // com.taobao.accs.base.AccsDataListener
    public void onBind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onResponse(String str, String str2, int i, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onSendData(String str, String str2, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onUnbind(String str, int i, TaoBaseService.ExtraInfo extraInfo) {
    }

    @Override // com.taobao.accs.base.AccsDataListener
    public void onData(String str, String str2, String str3, byte[] bArr, TaoBaseService.ExtraInfo extraInfo) {
        try {
            SLog.m78585i("SlideAccsService onData ", "serviseId", str, "userId", str2, "dataId", str3);
            if (!"slider".equals(str) || bArr == null || bArr.length <= 0) {
                return;
            }
            SlideLoad.getInstance().handlePush(new String(bArr));
        } catch (Throwable th) {
            SLog.m78585i("SlideAccsService", "onData", th);
        }
    }
}
