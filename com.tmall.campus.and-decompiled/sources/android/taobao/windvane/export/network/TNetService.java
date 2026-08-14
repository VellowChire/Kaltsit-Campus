package android.taobao.windvane.export.network;

import android.os.Handler;
import android.taobao.windvane.extra.p001uc.AliRequestAdapter;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import androidx.annotation.NonNull;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import com.taobao.tao.Globals;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class TNetService {
    public void asyncSend(@NonNull Request request, RequestCallback requestCallback, Handler handler) {
        RequestImpl requestImpl = new RequestImpl(request.getUrl());
        requestImpl.setFollowRedirects(false);
        requestImpl.setRetryTime(AliRequestAdapter.retryTimes);
        requestImpl.setConnectTimeout(AliRequestAdapter.connectTimeout);
        requestImpl.setReadTimeout(AliRequestAdapter.readTimeout);
        requestImpl.setCookieEnabled(WVUCWebView.isNeedCookie(request.getUrl()));
        requestImpl.setMethod(request.getMethod());
        if (request.getHeaders() != null) {
            for (Map.Entry<String, String> entry : request.getHeaders().entrySet()) {
                requestImpl.addHeader(entry.getKey(), entry.getValue());
            }
        }
        new DegradableNetwork(Globals.getApplication()).asyncSend(requestImpl, request.getUrl(), handler, new C00471(requestCallback));
    }

    /* JADX INFO: renamed from: android.taobao.windvane.export.network.TNetService$1 */
    public class C00471 implements NetworkCallBack$FinishListener, NetworkCallBack$ResponseCodeListener, NetworkCallBack$ProgressListener {
        public final /* synthetic */ RequestCallback val$callback;

        public C00471(RequestCallback requestCallback) {
            this.val$callback = requestCallback;
        }

        @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
        public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
            RequestCallback requestCallback = this.val$callback;
            if (requestCallback == null) {
                return false;
            }
            requestCallback.onResponse(i, map);
            this.val$callback.onNetworkResponse(i, map);
            return false;
        }

        @Override // anetwork.channel.NetworkCallBack$ProgressListener
        public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
            if (networkEvent$ProgressEvent == null) {
                return;
            }
            byte[] bytedata = networkEvent$ProgressEvent.getBytedata();
            int size = networkEvent$ProgressEvent.getSize();
            if (this.val$callback == null || bytedata == null) {
                return;
            }
            this.val$callback.onReceiveData(Arrays.copyOf(bytedata, size));
        }

        @Override // anetwork.channel.NetworkCallBack$FinishListener
        public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
            if (networkEvent$FinishEvent == null) {
                return;
            }
            int httpCode = networkEvent$FinishEvent.getHttpCode();
            if (httpCode < 0) {
                String desc = networkEvent$FinishEvent.getDesc();
                RequestCallback requestCallback = this.val$callback;
                if (requestCallback != null) {
                    requestCallback.onError(httpCode, desc);
                    return;
                }
                return;
            }
            RequestCallback requestCallback2 = this.val$callback;
            if (requestCallback2 != null) {
                requestCallback2.onFinish();
            }
        }
    }
}
