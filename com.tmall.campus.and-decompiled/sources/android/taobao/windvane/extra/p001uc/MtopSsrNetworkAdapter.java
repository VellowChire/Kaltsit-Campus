package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.extra.p001uc.interfaces.EventHandler;
import android.taobao.windvane.extra.p001uc.interfaces.INetwork;
import android.taobao.windvane.extra.p001uc.interfaces.IRequest;
import android.taobao.windvane.monitor.AppMonitorUtil;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrRequest;
import com.taobao.mtop.SsrResponse;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes.dex */
public class MtopSsrNetworkAdapter implements INetwork {
    public final INetwork mDowngradeNetwork;
    public MtopRequestListener mMtopRequestListener;
    public WVUCWebView mWebView;
    public long mRequestId = 0;
    public String mParentId = "";

    public interface MtopRequestListener {
        void beforeRequest(long j, String str, Map<String, String> map);

        void onFinish(long j, String str, long j2, boolean z);

        void onResponse(long j, String str, int i, Map<String, List<String>> map);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public int getNetworkType() {
        return 1;
    }

    public MtopSsrNetworkAdapter(@NonNull INetwork iNetwork, WVUCWebView wVUCWebView) {
        this.mDowngradeNetwork = iNetwork;
        this.mWebView = wVUCWebView;
        setRequestListener(new MtopRequestListener() { // from class: android.taobao.windvane.extra.uc.MtopSsrNetworkAdapter.1
            @Override // android.taobao.windvane.extra.uc.MtopSsrNetworkAdapter.MtopRequestListener
            public void beforeRequest(long j, String str, Map<String, String> map) {
                RVLLog.build(RVLLevel.Info, "WindVane/NetworkSSR").event("request", String.valueOf(j)).parentId(MtopSsrNetworkAdapter.this.mParentId).append("url", str).append(ProtocolConst.VAL_POSITION_HEADER, map).done();
            }

            @Override // android.taobao.windvane.extra.uc.MtopSsrNetworkAdapter.MtopRequestListener
            public void onResponse(long j, String str, int i, Map<String, List<String>> map) {
                RVLLevel rVLLevel = (i < 200 || i > 300) ? RVLLevel.Warn : RVLLevel.Info;
                JSONObject jSONObject = new JSONObject();
                if (map != null) {
                    for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                        if (entry.getValue() != null && entry.getValue().size() > 0) {
                            JSONArray jSONArray = new JSONArray();
                            Iterator<String> it = entry.getValue().iterator();
                            while (it.hasNext()) {
                                jSONArray.put(it.next());
                            }
                            if (entry.getKey() != null) {
                                jSONObject.put(entry.getKey(), (Object) jSONArray);
                            }
                        } else {
                            jSONObject.put(entry.getKey(), (Object) entry.getValue());
                        }
                    }
                }
                RVLLog.build(rVLLevel, "WindVane/NetworkSSR").event("response", String.valueOf(j)).parentId(MtopSsrNetworkAdapter.this.mParentId).append("url", str).append("statusCode", Integer.valueOf(i)).append(ProtocolConst.VAL_POSITION_HEADER, jSONObject).done();
            }

            @Override // android.taobao.windvane.extra.uc.MtopSsrNetworkAdapter.MtopRequestListener
            public void onFinish(long j, String str, long j2, boolean z) {
                RVLLog.build(RVLLevel.Info, "WindVane/NetworkSSR").event(DXAtomicFTData.FT_ACTION_FINISH, String.valueOf(j)).parentId(MtopSsrNetworkAdapter.this.mParentId).append("url", str).append("dataSize", Long.valueOf(j2)).append("isSuccess", Boolean.valueOf(z)).done();
            }
        });
    }

    public void setParentId(String str) {
        this.mParentId = str;
    }

    public final void setRequestListener(MtopRequestListener mtopRequestListener) {
        this.mMtopRequestListener = mtopRequestListener;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public String getVersion() {
        return "1.0";
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        return sendRequest(formatRequest(eventHandler, str, str2, z, map, map2, map3, map4, j, i, i2));
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        return new MTopSSRRequest(eventHandler, str, str2, z, map, map2, map3, map4, j, i, i2);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public boolean sendRequest(final IRequest iRequest) {
        SsrRequest ssrRequest;
        if (!(iRequest instanceof MTopSSRRequest) || (ssrRequest = ((MTopSSRRequest) iRequest).getSsrRequest()) == null) {
            return false;
        }
        IssrService issrServiceCreateSsrService = MtopSsrServiceFactory.createSsrService();
        final EventHandler eventHandler = iRequest.getEventHandler();
        if (issrServiceCreateSsrService != null && eventHandler != null) {
            final long j = this.mRequestId + 1;
            this.mRequestId = j;
            final MtopRequestListener mtopRequestListener = this.mMtopRequestListener;
            if (mtopRequestListener != null) {
                mtopRequestListener.beforeRequest(j, ssrRequest.url, ssrRequest.headers);
            }
            return issrServiceCreateSsrService.asyncSend(ssrRequest, new ChunkCacheRequestCallback() { // from class: android.taobao.windvane.extra.uc.MtopSsrNetworkAdapter.2
                public long mTotalSize = 0;

                @Override // android.taobao.windvane.extra.p001uc.ChunkCacheRequestCallback
                public void onCustomCallback(int i, Object... objArr) {
                }

                @Override // android.taobao.windvane.extra.p001uc.ChunkCacheRequestCallback
                public void onNetworkResponse(int i, Map<String, List<String>> map) {
                }

                @Override // com.taobao.mtop.IssrRequestCallback
                public void onResponse(SsrRequest ssrRequest2, int i, Map<String, List<String>> map) {
                    if (map.containsKey("x-protocol") && map.get("x-protocol").size() != 0) {
                        String str = map.get("x-protocol").get(0);
                        if (!str.equals("http") && !str.equals("https")) {
                            eventHandler.status(2, 0, i, "");
                        } else {
                            eventHandler.status(0, 0, i, "");
                        }
                    } else if (map.containsKey(":status")) {
                        eventHandler.status(2, 0, i, "");
                    } else {
                        eventHandler.status(0, 0, i, "");
                    }
                    eventHandler.headers(map);
                    MtopRequestListener mtopRequestListener2 = mtopRequestListener;
                    if (mtopRequestListener2 != null) {
                        mtopRequestListener2.onResponse(j, ssrRequest2 != null ? ssrRequest2.url : null, i, map);
                    }
                }

                @Override // com.taobao.mtop.IssrRequestCallback
                public void onReceiveData(SsrRequest ssrRequest2, byte[] bArr) {
                    eventHandler.data(bArr, bArr.length);
                    this.mTotalSize += (long) bArr.length;
                }

                @Override // com.taobao.mtop.IssrRequestCallback
                public void onError(SsrRequest ssrRequest2, SsrResponse ssrResponse) {
                    if (ssrRequest2 == null || ssrResponse == null) {
                        return;
                    }
                    int i = ssrResponse.code;
                    if (i == 417) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("url", (Object) ssrRequest2.url);
                        AppMonitorUtil.commitSuccess("mtopSSRDowngrade", jSONObject.toJSONString());
                        RVLLog.log(RVLLevel.Error, "WindVane/NetworkSSR", "downgrade network to normal request");
                        MtopSsrNetworkAdapter.this.mDowngradeNetwork.sendRequest(((MTopSSRRequest) iRequest).copyRequest(MtopSsrNetworkAdapter.this.mDowngradeNetwork));
                        return;
                    }
                    eventHandler.error(i, ssrResponse.message);
                    RVLLog.build(RVLLevel.Error, "WindVane/NetworkSSR").event("ssr request").append("url", ssrRequest2.url).error(ssrResponse.code, ssrResponse.message).done();
                    MtopRequestListener mtopRequestListener2 = mtopRequestListener;
                    if (mtopRequestListener2 != null) {
                        mtopRequestListener2.onFinish(j, ssrRequest2.url, this.mTotalSize, false);
                    }
                }

                @Override // com.taobao.mtop.IssrRequestCallback
                public void onFinish(SsrRequest ssrRequest2) {
                    eventHandler.endData();
                    MtopRequestListener mtopRequestListener2 = mtopRequestListener;
                    if (mtopRequestListener2 == null || ssrRequest2 == null) {
                        return;
                    }
                    mtopRequestListener2.onFinish(j, ssrRequest2.url, this.mTotalSize, true);
                }
            }, null);
        }
        return false;
    }
}
