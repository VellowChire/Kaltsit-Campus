package mtopsdk.network.impl;

import android.content.Context;
import anetwork.channel.Network;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.http.HttpNetwork;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MockResponse;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.util.FullTraceHelper;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.network.AbstractCallImpl;
import mtopsdk.network.NetworkCallback;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.Request;
import mtopsdk.network.domain.Response;
import mtopsdk.network.util.ANetworkConverter;

/* JADX INFO: loaded from: classes8.dex */
public class ANetworkCallImpl extends AbstractCallImpl {
    private static final String TAG = "mtopsdk.ANetworkCallImpl";
    Network mDegradalbeNetwork;
    Network mHttpNetwork;
    Network mNetwork;

    @Override // mtopsdk.network.Ext
    public boolean isNoNetworkError(int i) {
        return i == -200;
    }

    public ANetworkCallImpl(Request request, Context context) {
        super(request, context);
        if (!SwitchConfig.getInstance().isGlobalSpdySwitchOpen()) {
            if (this.mHttpNetwork == null) {
                this.mHttpNetwork = new HttpNetwork(this.mContext);
            }
            this.mNetwork = this.mHttpNetwork;
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86615i(TAG, this.seqNo, "mNetwork=HttpNetwork in ANetworkCallImpl");
                return;
            }
            return;
        }
        DegradableNetwork degradableNetwork = new DegradableNetwork(this.mContext);
        this.mDegradalbeNetwork = degradableNetwork;
        this.mNetwork = degradableNetwork;
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86615i(TAG, this.seqNo, "mNetwork=DegradableNetwork in ANetworkCallImpl");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x006b  */
    @Override // mtopsdk.network.Call
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Response execute() throws Exception {
        MockResponse mockResponse;
        Map<String, List<String>> connHeadFields;
        byte[] bytedata;
        NetworkStats networkStatsConvertNetworkStats;
        Request request = request();
        int statusCode = 0;
        String desc = null;
        if (AbstractCallImpl.isDebugApk && AbstractCallImpl.isOpenMock) {
            mockResponse = getMockResponse(request.api);
            if (mockResponse != null) {
                statusCode = mockResponse.statusCode;
                connHeadFields = mockResponse.headers;
                bytedata = mockResponse.byteData;
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86615i(TAG, this.seqNo, "[execute]get MockResponse succeed.mockResponse=" + mockResponse);
                }
                if (mockResponse != null) {
                    anetwork.channel.Response responseSyncSend = this.mNetwork.syncSend(ANetworkConverter.convertRequest(request), request.reqContext);
                    statusCode = responseSyncSend.getStatusCode();
                    desc = responseSyncSend.getDesc();
                    connHeadFields = responseSyncSend.getConnHeadFields();
                    bytedata = responseSyncSend.getBytedata();
                    networkStatsConvertNetworkStats = ANetworkConverter.convertNetworkStats(responseSyncSend.getStatisticData());
                } else {
                    networkStatsConvertNetworkStats = null;
                }
                return buildResponse(request, statusCode, desc, connHeadFields, bytedata, networkStatsConvertNetworkStats);
            }
            connHeadFields = null;
        } else {
            mockResponse = null;
            connHeadFields = null;
        }
        bytedata = connHeadFields;
        if (mockResponse != null) {
        }
        return buildResponse(request, statusCode, desc, connHeadFields, bytedata, networkStatsConvertNetworkStats);
    }

    @Override // mtopsdk.network.Call
    public void enqueue(final NetworkCallback networkCallback) {
        MockResponse mockResponse;
        Request request = request();
        if (AbstractCallImpl.isDebugApk && AbstractCallImpl.isOpenMock) {
            mockResponse = getMockResponse(request.api);
            if (mockResponse != null) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86615i(TAG, this.seqNo, "[enqueue]get MockResponse succeed.mockResponse=" + mockResponse);
                }
                final Response responseBuildResponse = buildResponse(request, mockResponse.statusCode, null, mockResponse.headers, mockResponse.byteData, null);
                String str = this.seqNo;
                MtopSDKThreadPoolExecutorFactory.submitCallbackTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.network.impl.ANetworkCallImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            networkCallback.onResponse(ANetworkCallImpl.this, responseBuildResponse);
                        } catch (Exception e) {
                            TBSdkLog.m86612e(ANetworkCallImpl.TAG, ((AbstractCallImpl) ANetworkCallImpl.this).seqNo, "[enqueue]call NetworkCallback.onResponse error.", e);
                        }
                    }
                });
                return;
            }
        } else {
            mockResponse = null;
        }
        if (mockResponse == null) {
            FullTraceHelper.beginSection("mtop_sendRequest", this.seqNo);
            this.future = this.mNetwork.asyncSend(ANetworkConverter.convertRequest(request), request.reqContext, null, new NetworkListenerAdapter(this, networkCallback, request.seqNo));
            FullTraceHelper.endSection();
        }
    }
}
