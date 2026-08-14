package com.taobao.mtop;

import android.os.Handler;
import android.os.Looper;
import com.taobao.mtop.SsrResponse;
import mtopsdk.ssrcore.util.SsrErrorConstant;

/* JADX INFO: loaded from: classes6.dex */
public class SsrDefaultService implements IssrService {
    @Override // com.taobao.mtop.IssrService
    public boolean asyncSend(final SsrRequest ssrRequest, final IssrRequestCallback issrRequestCallback, Handler handler) {
        final SsrResponse ssrResponseBuild = new SsrResponse.Builder().code(417).retCode(SsrErrorConstant.SSRE_NOT_SUPPORT).message(SsrErrorConstant.MSG_SSRE_NOT_SUPPORT).build();
        Runnable runnable = new Runnable() { // from class: com.taobao.mtop.SsrDefaultService.1
            @Override // java.lang.Runnable
            public void run() {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onError(ssrRequest, ssrResponseBuild);
                }
            }
        };
        if (handler != null) {
            handler.post(runnable);
            return false;
        }
        new Handler(Looper.getMainLooper()).post(runnable);
        return false;
    }
}
