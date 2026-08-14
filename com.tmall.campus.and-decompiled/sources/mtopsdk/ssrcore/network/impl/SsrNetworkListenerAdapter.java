package mtopsdk.ssrcore.network.impl;

import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import mtopsdk.network.Call;
import mtopsdk.network.NetworkCallback;
import mtopsdk.network.domain.Response;
import mtopsdk.network.util.ANetworkConverter;

/* JADX INFO: loaded from: classes8.dex */
public class SsrNetworkListenerAdapter implements NetworkCallBack$ResponseCodeListener, NetworkCallBack$FinishListener, NetworkCallBack$ProgressListener {
    Call call;
    Map<String, List<String>> headers;
    NetworkCallback networkCallback;
    String seqNo;
    int statusCode;

    public SsrNetworkListenerAdapter(Call call, NetworkCallback networkCallback, String str) {
        this.call = call;
        this.networkCallback = networkCallback;
        this.seqNo = str;
    }

    @Override // anetwork.channel.NetworkCallBack$FinishListener
    public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
        this.networkCallback.onResponse(this.call, new Response.Builder().request(this.call.request()).code(this.statusCode).message(networkEvent$FinishEvent.getDesc()).headers(this.headers).stat(ANetworkConverter.convertNetworkStats(networkEvent$FinishEvent.getStatisticData())).build());
    }

    @Override // anetwork.channel.NetworkCallBack$ProgressListener
    public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
        if (networkEvent$ProgressEvent == null || networkEvent$ProgressEvent.getBytedata() == null || !(this.networkCallback instanceof SsrNetworkCallbackAdapter)) {
            return;
        }
        ((SsrNetworkCallbackAdapter) this.networkCallback).onReceiveData(Arrays.copyOf(networkEvent$ProgressEvent.getBytedata(), networkEvent$ProgressEvent.getSize()));
    }

    @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
    public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        this.statusCode = i;
        this.headers = map;
        NetworkCallback networkCallback = this.networkCallback;
        if (!(networkCallback instanceof SsrNetworkCallbackAdapter)) {
            return true;
        }
        ((SsrNetworkCallbackAdapter) networkCallback).onResponseCode(i, map);
        return true;
    }
}
