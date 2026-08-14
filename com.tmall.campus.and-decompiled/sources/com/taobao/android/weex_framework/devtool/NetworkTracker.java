package com.taobao.android.weex_framework.devtool;

import androidx.annotation.Nullable;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.inspector.NetworkRequest;
import com.taobao.android.riverlogger.inspector.NetworkResponse;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex.inspector.WeexInspector;
import com.taobao.android.weex_framework.common.MUSRequest;
import com.taobao.android.weex_framework.common.MUSResponse;
import com.taobao.android.weex_framework.module.builtin.stream.Status;
import com.taobao.android.weex_framework.module.builtin.stream.WXStreamModule;
import com.taobao.android.weex_framework.util.WeexLog;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class NetworkTracker {
    private String _traceId;
    private String _url;
    public String zcacheInfo;
    private int _instanceId = -1;
    private NetworkResourceType _resourceType = NetworkResourceType.Other;
    private com.taobao.android.riverlogger.inspector.NetworkTracker _tracker = null;
    private int _dataLength = 0;
    private int _chunkCount = 0;
    private boolean _hasReportResponse = false;
    private final boolean _enabled = WeexInspector.recordNetwork();

    public void willBeSent(MUSRequest mUSRequest) {
        if (mUSRequest == null) {
            return;
        }
        String str = mUSRequest.traceId;
        this._traceId = str;
        this._url = mUSRequest.url;
        MUSRequest.RequestContext requestContext = mUSRequest.requestContext;
        if (requestContext != null) {
            this._instanceId = requestContext.instanceId;
            this._resourceType = requestContext.resourceType;
        }
        RVLBuilder rVLBuilderAppend = WeexLog.m78540i(this._instanceId, "Network", "request", str).append("url", mUSRequest.url).append("method", mUSRequest.method).append(ProtocolConst.VAL_POSITION_HEADER, mUSRequest.params);
        String str2 = mUSRequest.body;
        if (str2 != null) {
            rVLBuilderAppend.append("bodySize", Integer.valueOf(str2.length()));
        }
        rVLBuilderAppend.done();
        if (this._enabled) {
            if (this._tracker == null) {
                this._tracker = new com.taobao.android.riverlogger.inspector.NetworkTracker(WeexInspector.getSessionId(this._instanceId), this._traceId);
            }
            this._tracker.type = this._resourceType.value;
            NetworkRequest networkRequest = new NetworkRequest(this._url);
            networkRequest.method = mUSRequest.method;
            networkRequest.headers = mUSRequest.params;
            String str3 = mUSRequest.body;
            if (str3 != null) {
                networkRequest.postData = str3.getBytes();
            }
            this._tracker.requestWillBeSent(networkRequest);
        }
    }

    public void loadingFinished(@Nullable MUSResponse mUSResponse) {
        int i;
        if (mUSResponse == null) {
            loadingFailed(-1001, "response is null");
            return;
        }
        if (!this._hasReportResponse) {
            boolean zEquals = "cache".equals(mUSResponse.extendParams.get("requestType"));
            if (zEquals) {
                servedFromCache();
            }
            try {
                i = Integer.parseInt(mUSResponse.statusCode);
            } catch (NumberFormatException unused) {
                i = 200;
            }
            responseReceived(i, zEquals, mUSResponse.headers);
            dataReceived(mUSResponse.originalData);
        }
        loadingFinished();
    }

    public void servedFromCache() {
        com.taobao.android.riverlogger.inspector.NetworkTracker networkTracker;
        if (!this._enabled || (networkTracker = this._tracker) == null) {
            return;
        }
        networkTracker.requestServedFromCache();
    }

    public void responseReceived(int i, boolean z, @Nullable Map<String, List<String>> map) {
        this._hasReportResponse = true;
        WeexLog.log(((i < 200 || i > 304) && i != 307) ? RVLLevel.Warn : RVLLevel.Info, this._instanceId, "Network", "response", this._traceId).append("url", this._url).append("statusCode", Integer.valueOf(i)).append(ProtocolConst.VAL_POSITION_HEADER, map).append("zcacheInfo", this.zcacheInfo).done();
        if (!this._enabled || this._tracker == null) {
            return;
        }
        NetworkResponse networkResponse = new NetworkResponse(this._url);
        networkResponse.status = i;
        networkResponse.fromDiskCache = z;
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                networkResponse.putHeader(entry.getKey(), entry.getValue().get(0));
            }
        }
        JSONObject jSONObject = new JSONObject();
        networkResponse.otherInfo = jSONObject;
        try {
            jSONObject.put(WXStreamModule.STATUS_TEXT, Status.getStatusText(String.valueOf(i)));
        } catch (JSONException unused) {
        }
        this._tracker.responseReceived(networkResponse);
    }

    public void dataReceived(byte[] bArr) {
        com.taobao.android.riverlogger.inspector.NetworkTracker networkTracker;
        if (bArr == null) {
            return;
        }
        this._dataLength += bArr.length;
        this._chunkCount++;
        if (!this._enabled || (networkTracker = this._tracker) == null) {
            return;
        }
        networkTracker.dataReceived(bArr);
    }

    public void loadingFinished() {
        com.taobao.android.riverlogger.inspector.NetworkTracker networkTracker;
        WeexLog.m78540i(this._instanceId, "Network", "finished", this._traceId).append("dataSize", Integer.valueOf(this._dataLength)).append("chunkCount", Integer.valueOf(this._chunkCount)).done();
        if (!this._enabled || (networkTracker = this._tracker) == null) {
            return;
        }
        networkTracker.loadingFinished(this._dataLength, 0L);
    }

    public void loadingFailed(int i, String str) {
        com.taobao.android.riverlogger.inspector.NetworkTracker networkTracker;
        WeexLog.m78538e(this._instanceId, "Network", "finished", this._traceId).error(i, str).append("dataSize", Integer.valueOf(this._dataLength)).append("chunkCount", Integer.valueOf(this._chunkCount)).done();
        if (!this._enabled || (networkTracker = this._tracker) == null) {
            return;
        }
        networkTracker.loadingFailed(str);
    }
}
