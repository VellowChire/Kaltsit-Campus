package com.alibaba.motu.tbrest;

import android.app.Application;
import com.alibaba.motu.tbrest.rest.RestReqSend;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class ApmRestLauncher implements Serializable {
    private static volatile boolean init = false;

    public void init(Application application, HashMap<String, Object> map) {
        if (init) {
            return;
        }
        init = true;
        ApmManager.addApmEventListener(new ApmListener());
    }

    public static class ApmListener implements IApmEventListener {
        public ApmListener() {
        }

        @Override // com.taobao.application.common.IApmEventListener
        public void onEvent(int i) {
            if (i == 1) {
                RestReqSend.sendAllCacheData();
            }
        }
    }
}
