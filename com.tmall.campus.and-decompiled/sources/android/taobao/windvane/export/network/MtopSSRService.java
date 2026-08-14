package android.taobao.windvane.export.network;

import android.os.Handler;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.extra.p001uc.APIContextHelper;
import android.taobao.windvane.extra.p001uc.ChunkCacheRequestCallback;
import android.taobao.windvane.extra.p001uc.MtopSsrServiceFactory;
import android.taobao.windvane.util.CommonUtils;
import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MtopSSRService {
    public void asyncSend(@NonNull Request request, final RequestCallback requestCallback, Handler handler) {
        IssrService issrServiceCreateSsrService = MtopSsrServiceFactory.createSsrService();
        if (issrServiceCreateSsrService == null) {
            RVLLog.log(RVLLevel.Error, "Themis/Performance/RequestPrefetch", "service is null");
            return;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableAddClientContextHeader) {
            request.addHeaderIfAbsent("tb-client-context", CommonUtils.getClientContext());
            String aPICallRecords = APIContextHelper.getAPICallRecords(request.getUrl());
            if (aPICallRecords != null) {
                if (wVCommonConfigData.enableEncodeAPIInfo) {
                    try {
                        aPICallRecords = URLEncoder.encode(aPICallRecords, "UTF-8");
                    } catch (Exception e) {
                        RVLLog.build(RVLLevel.Error, "Themis/Performance/RequestPrefetch").event("encodeAPIContext").append("msg", e.getMessage()).done();
                    }
                }
                request.addHeaderIfAbsent("api-context", aPICallRecords);
            }
        }
        issrServiceCreateSsrService.asyncSend(new SsrRequest.Builder().url(request.getUrl()).headers(request.getHeaders()).method(request.getMethod()).build(), new ChunkCacheRequestCallback() { // from class: android.taobao.windvane.export.network.MtopSSRService.1
            @Override // android.taobao.windvane.extra.p001uc.ChunkCacheRequestCallback
            public void onCustomCallback(int i, Object... objArr) {
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onCustomCallback(i, objArr);
                }
            }

            @Override // android.taobao.windvane.extra.p001uc.ChunkCacheRequestCallback
            public void onNetworkResponse(int i, Map<String, List<String>> map) {
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onNetworkResponse(i, map);
                }
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onResponse(SsrRequest ssrRequest, int i, Map<String, List<String>> map) {
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onResponse(i, map);
                }
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onReceiveData(SsrRequest ssrRequest, byte[] bArr) {
                if (bArr == null || requestCallback == null) {
                    return;
                }
                requestCallback.onReceiveData(Arrays.copyOf(bArr, bArr.length));
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onError(SsrRequest ssrRequest, SsrResponse ssrResponse) {
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 == null || ssrResponse == null) {
                    return;
                }
                requestCallback2.onError(ssrResponse.code, ssrResponse.message);
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onFinish(SsrRequest ssrRequest) {
                RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onFinish();
                }
            }
        }, handler);
    }
}
