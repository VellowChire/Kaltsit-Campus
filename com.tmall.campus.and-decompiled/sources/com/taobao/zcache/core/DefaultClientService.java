package com.taobao.zcache.core;

import androidx.annotation.NonNull;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import com.taobao.zcache.IZCacheClientListener;
import com.taobao.zcache.IZCacheClientService;

/* JADX INFO: loaded from: classes7.dex */
public class DefaultClientService implements IZCacheClientService {
    @Override // com.taobao.zcache.IZCacheClientService
    public void addClientEventListener(@NonNull final IZCacheClientListener iZCacheClientListener) {
        try {
            ApmManager.addApmEventListener(new IApmEventListener() { // from class: com.taobao.zcache.core.DefaultClientService.1
                @Override // com.taobao.application.common.IApmEventListener
                public void onEvent(int i) {
                    if (i != 1) {
                        if (i == 2) {
                            iZCacheClientListener.clientActived();
                            return;
                        } else if (i != 50) {
                            return;
                        }
                    }
                    iZCacheClientListener.clientDeactived();
                }
            });
        } catch (NoClassDefFoundError unused) {
        }
    }
}
