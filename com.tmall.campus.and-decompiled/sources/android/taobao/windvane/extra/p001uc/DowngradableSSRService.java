package android.taobao.windvane.extra.p001uc;

import android.os.Handler;
import android.taobao.windvane.monitor.AppMonitorUtil;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.alibaba.fastjson.JSONObject;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.IssrRequestCallback;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrAdapter;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import com.taobao.tao.Globals;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class DowngradableSSRService implements IssrService {
    public static final JSONObject args = new JSONObject();
    public final IssrService mService = SsrAdapter.getService();

    @Override // com.taobao.mtop.IssrService
    public boolean asyncSend(SsrRequest ssrRequest, final IssrRequestCallback issrRequestCallback, Handler handler) {
        return this.mService.asyncSend(ssrRequest, new IssrRequestCallback() { // from class: android.taobao.windvane.extra.uc.DowngradableSSRService.1
            @Override // com.taobao.mtop.IssrRequestCallback
            public void onResponse(SsrRequest ssrRequest2, int i, Map<String, List<String>> map) {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onResponse(ssrRequest2, i, map);
                }
                try {
                    DowngradableSSRService.args.put("responseCode", (Object) Integer.valueOf(i));
                } catch (Exception unused) {
                }
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onReceiveData(SsrRequest ssrRequest2, byte[] bArr) {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onReceiveData(ssrRequest2, bArr);
                }
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onError(SsrRequest ssrRequest2, SsrResponse ssrResponse) {
                if (ssrResponse != null && ssrRequest2 != null) {
                    try {
                        DowngradableSSRService.args.put("errorCode", (Object) Integer.valueOf(ssrResponse.code));
                        DowngradableSSRService.args.put(MediationConstant.KEY_ERROR_MSG, (Object) ssrResponse.message);
                        AppMonitorUtil.commitFail("mtopSSRFinish", ssrResponse.code, DowngradableSSRService.args.toJSONString(), ssrRequest2.url);
                    } catch (Exception unused) {
                    }
                }
                RVLLog.build(RVLLevel.Error, "DowngradableSSRService").event("mtopSSRFinish").appendExt(DowngradableSSRService.args).done();
                if (ssrRequest2 != null && ssrResponse != null && ssrResponse.code == 417) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", (Object) ssrRequest2.url);
                    AppMonitorUtil.commitSuccess("mtopSSRDowngrade", jSONObject.toJSONString());
                    RVLLog.log(RVLLevel.Error, "DowngradableSSRService", "downgrade network to normal request");
                    RequestImpl requestImpl = new RequestImpl(ssrRequest2.url);
                    requestImpl.setFollowRedirects(false);
                    requestImpl.setRetryTime(AliRequestAdapter.retryTimes);
                    requestImpl.setConnectTimeout(AliRequestAdapter.connectTimeout);
                    requestImpl.setReadTimeout(AliRequestAdapter.readTimeout);
                    requestImpl.setCookieEnabled(WVUCWebView.isNeedCookie(ssrRequest2.url));
                    requestImpl.setMethod(ssrRequest2.method);
                    Map<String, String> map = ssrRequest2.headers;
                    if (map != null) {
                        for (Map.Entry<String, String> entry : map.entrySet()) {
                            requestImpl.addHeader(entry.getKey(), entry.getValue());
                        }
                    }
                    new DegradableNetwork(Globals.getApplication()).asyncSend(requestImpl, ssrRequest2.url, null, new AnonymousClass1(ssrRequest2));
                    return;
                }
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onError(ssrRequest2, ssrResponse);
                }
            }

            /* JADX INFO: renamed from: android.taobao.windvane.extra.uc.DowngradableSSRService$1$1, reason: invalid class name */
            public class AnonymousClass1 implements NetworkCallBack$FinishListener, NetworkCallBack$ResponseCodeListener, NetworkCallBack$ProgressListener {
                public final /* synthetic */ SsrRequest val$ssrRequest;

                public AnonymousClass1(SsrRequest ssrRequest) {
                    this.val$ssrRequest = ssrRequest;
                }

                @Override // anetwork.channel.NetworkCallBack$FinishListener
                public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
                    if (networkEvent$FinishEvent == null) {
                        return;
                    }
                    int httpCode = networkEvent$FinishEvent.getHttpCode();
                    if (httpCode < 0) {
                        String desc = networkEvent$FinishEvent.getDesc();
                        RVLLog.log(RVLLevel.Error, "DowngradableSSRService", "error code = " + httpCode + ", desc=" + desc + ", url = " + this.val$ssrRequest.url);
                        IssrRequestCallback issrRequestCallback = issrRequestCallback;
                        if (issrRequestCallback != null) {
                            issrRequestCallback.onError(this.val$ssrRequest, new SsrResponse.Builder().code(httpCode).message(desc).build());
                            return;
                        }
                        return;
                    }
                    IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                    if (issrRequestCallback2 != null) {
                        issrRequestCallback2.onFinish(this.val$ssrRequest);
                    }
                }

                @Override // anetwork.channel.NetworkCallBack$ProgressListener
                public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
                    IssrRequestCallback issrRequestCallback;
                    if (networkEvent$ProgressEvent == null || (issrRequestCallback = issrRequestCallback) == null) {
                        return;
                    }
                    issrRequestCallback.onReceiveData(this.val$ssrRequest, Arrays.copyOf(networkEvent$ProgressEvent.getBytedata(), networkEvent$ProgressEvent.getSize()));
                }

                @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
                public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
                    IssrRequestCallback issrRequestCallback = issrRequestCallback;
                    if (issrRequestCallback == null) {
                        return false;
                    }
                    issrRequestCallback.onResponse(this.val$ssrRequest, i, map);
                    return false;
                }
            }

            @Override // com.taobao.mtop.IssrRequestCallback
            public void onFinish(SsrRequest ssrRequest2) {
                IssrRequestCallback issrRequestCallback2 = issrRequestCallback;
                if (issrRequestCallback2 != null) {
                    issrRequestCallback2.onFinish(ssrRequest2);
                }
                if (ssrRequest2 != null) {
                    try {
                        AppMonitorUtil.commitSuccess("mtopSSRFinish", ssrRequest2.url);
                    } catch (Exception unused) {
                        return;
                    }
                }
                RVLLog.build(RVLLevel.Error, "DowngradableSSRService").event("mtopSSRFinish").appendExt(DowngradableSSRService.args).done();
            }
        }, handler);
    }
}
