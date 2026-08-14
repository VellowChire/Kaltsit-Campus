package android.taobao.windvane.extra.p001uc;

import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.extra.p001uc.interfaces.EventHandler;
import android.taobao.windvane.extra.p001uc.interfaces.INetwork;
import android.taobao.windvane.extra.p001uc.interfaces.IRequest;
import android.taobao.windvane.grey.GreyPageInfo;
import android.taobao.windvane.grey.GreyPageManager;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.WVHSCMonitorInterface$WVNetWorkMonitorInterface;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.monitor.WebpSampleUtil;
import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.MimeTypeEnum;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.text.TextUtils;
import anetwork.channel.Header;
import anetwork.channel.IBodyHandler;
import anetwork.channel.Network;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import anetwork.channel.Request;
import anetwork.channel.Response;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.http.HttpNetwork;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.android.dinamicx.eventchain.DXAtomicFTData;
import com.taobao.android.riverlogger.RVLBuilder;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.http.ParseException;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class AliNetworkAdapter implements INetwork, InterfaceC0121ID {
    public static String RVLOG_NETWORK_MODEL = "WindVane/Network";
    public static boolean enableAir = false;
    public int BUFFER_SIZE;
    public String bizCode;
    public boolean isReload;
    public boolean isStop;
    public boolean isUseWebpImg;
    public Network mAliNetwork;
    public Context mContext;
    public int mNetworkType;
    public int mWorkingMode;
    public HashSet<EventHandler> mainRequest;
    public String pid;
    public String uid;
    public WVUCWebView webView;

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public int getNetworkType() {
        return 1;
    }

    public final void sgRequestCheck(String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, int i) {
    }

    public AliNetworkAdapter(Context context) {
        this(context, "windvane");
    }

    public AliNetworkAdapter(Context context, String str) {
        this(context, 2, str);
    }

    public AliNetworkAdapter(Context context, String str, WVUCWebView wVUCWebView) {
        this(context, 2, str);
        this.webView = wVUCWebView;
    }

    public AliNetworkAdapter(Context context, int i, String str) {
        this.mNetworkType = -1;
        this.mWorkingMode = 1;
        this.BUFFER_SIZE = 1024;
        this.isUseWebpImg = true;
        this.bizCode = "";
        this.isReload = false;
        this.isStop = false;
        this.pid = "";
        this.uid = "";
        this.mainRequest = new HashSet<>();
        this.mContext = context;
        this.mNetworkType = i;
        this.bizCode = str;
        if (WVCommonConfig.commonConfig.ucsdk_image_strategy_rate > Math.random()) {
            this.isUseWebpImg = true;
        } else {
            this.isUseWebpImg = false;
        }
        int i2 = this.mNetworkType;
        if (i2 == 0) {
            this.mAliNetwork = new HttpNetwork(context);
        } else if (i2 == 1 || i2 == 2) {
            this.mAliNetwork = new DegradableNetwork(context);
        }
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public boolean requestURL(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        updateCurId();
        TaoLog.m22i("AliNetwork", "requestURL:" + str + " isUCProxyReq:" + z + " requestType:" + i);
        String strTryDecodeUrl = Escape.tryDecodeUrl(str);
        if (EnvUtil.isAppDebug() && enableAir) {
            map.put("x-air-grey", "true");
        }
        AliRequestAdapter aliRequestAdapter = new AliRequestAdapter(eventHandler, strTryDecodeUrl, str2, z, map, map2, map3, map4, j, i, i2, this.isUseWebpImg, this.bizCode, this.mContext);
        if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
            aliRequestAdapter.setCurId(getCurId());
        }
        aliRequestAdapter.setId(this.pid);
        if (this.isReload) {
            aliRequestAdapter.cancelPhase = ProtocolConst.KEY_RELOAD;
        }
        setRequestBodyHandler(aliRequestAdapter.getAliRequest(), aliRequestAdapter);
        eventHandler.setRequest(aliRequestAdapter);
        return sendRequestInternal(aliRequestAdapter);
    }

    public final boolean sendRequestInternal(AliRequestAdapter aliRequestAdapter) {
        Request aliRequest = aliRequestAdapter.getAliRequest();
        injectTraceContext(aliRequest);
        monitorRequest(aliRequestAdapter);
        EventHandler eventHandler = aliRequestAdapter.getEventHandler();
        TaoLog.m22i("AliNetwork", "requestURL eventId=" + aliRequestAdapter.getEventHandler().hashCode() + ", url=" + aliRequestAdapter.getUrl() + ",isSync=" + eventHandler.isSynchronous());
        int i = this.mWorkingMode;
        if (i == 0) {
            syncSendRequest(aliRequestAdapter, aliRequest, eventHandler);
        } else if (i == 1) {
            asyncSendRequest(aliRequestAdapter, aliRequest, eventHandler);
        }
        return true;
    }

    public final void asyncSendRequest(AliRequestAdapter aliRequestAdapter, Request request, EventHandler eventHandler) {
        if (request.getHeaders() != null && request.getHeaders().size() != 0) {
            JSONObject jSONObject = new JSONObject();
            for (Header header : request.getHeaders()) {
                try {
                    jSONObject.put(header.getName(), header.getValue());
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
        }
        AliNetCallback aliNetCallback = new AliNetCallback();
        aliNetCallback.setId(this);
        aliNetCallback.setEventHandler(eventHandler);
        aliNetCallback.setURL(aliRequestAdapter.getUrl());
        aliNetCallback.setRequest(aliRequestAdapter);
        aliRequestAdapter.setFutureResponse(this.mAliNetwork.asyncSend(request, aliRequestAdapter.originalUrl, null, aliNetCallback));
    }

    public final void syncSendRequest(AliRequestAdapter aliRequestAdapter, Request request, EventHandler eventHandler) {
        Response responseSyncSend = this.mAliNetwork.syncSend(request, null);
        Throwable error = responseSyncSend.getError();
        if (error != null) {
            eventHandler.error(getErrorFromException(error), error.toString());
            return;
        }
        int statusCode = responseSyncSend.getStatusCode();
        String str = responseSyncSend.getStatisticData().connectionType;
        if (!TextUtils.isEmpty(str) && str.startsWith("http2")) {
            eventHandler.status(2, 0, statusCode, "");
        } else {
            eventHandler.status(0, 0, statusCode, "");
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("AliNetwork", "status code=" + statusCode);
        }
        eventHandler.headers(responseSyncSend.getConnHeadFields());
        byte[] bytedata = responseSyncSend.getBytedata();
        if (bytedata != null) {
            eventHandler.data(bytedata, bytedata.length);
        }
        aliRequestAdapter.cancelPhase = "enddata";
        eventHandler.endData();
    }

    public final void monitorRequest(AliRequestAdapter aliRequestAdapter) {
        try {
            String url = aliRequestAdapter.getUrl();
            boolean z = url != null && TextUtils.equals(WVUrlUtil.removeQueryParam(url), WVUrlUtil.removeQueryParam(this.webView.getCachedUrl()));
            if (z) {
                this.webView.wpData.setPageCurrentStatus("requestHtml");
            } else if (url != null && url.endsWith(".js")) {
                this.webView.wpData.setPageCurrentStatus("requestJs");
            }
            if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
                RVLBuilder rVLBuilderParentId = RVLLog.build(RVLLevel.Info, RVLOG_NETWORK_MODEL).event("request", getCurId()).parentId(this.webView.pageTracker.getPageIdentifier());
                if (z) {
                    rVLBuilderParentId.append("isPage", 1);
                }
                rVLBuilderParentId.append("url", url).append("method", aliRequestAdapter.getMethod()).append(ProtocolConst.VAL_POSITION_HEADER, aliRequestAdapter.getHeaders());
                rVLBuilderParentId.done();
            }
        } catch (Throwable unused) {
        }
    }

    public final void injectTraceContext(Request request) {
        try {
            WVUCWebView wVUCWebView = this.webView;
            if (wVUCWebView != null && wVUCWebView.getSpanWrapper() != null) {
                FalcoTracer falcoTracer = FalcoGlobalTracer.get();
                if (falcoTracer != null) {
                    request.setTraceContext(falcoTracer.injectContextToMap(this.webView.getSpanWrapper().context()));
                }
            } else if (this.webView == null) {
                TaoLog.m22i("AliNetwork", "webView == null");
            } else {
                TaoLog.m22i("AliNetwork", "webView.getFalcoSpan() == null");
            }
        } catch (Throwable th) {
            TaoLog.m19e("AliNetwork", CommonUtils.getStackTrace(th));
        }
    }

    public void setId(InterfaceC0121ID interfaceC0121ID) {
        if (interfaceC0121ID == null) {
            return;
        }
        this.pid = interfaceC0121ID.getCurId();
    }

    public void updateCurId() {
        this.uid = "" + InterfaceC0121ID.f9id.addAndGet(1);
    }

    @Override // android.taobao.windvane.p003id.InterfaceC0121ID
    public String getCurId() {
        return "WVNet_" + this.uid;
    }

    public class AliNetCallback implements NetworkCallBack$FinishListener, NetworkCallBack$ResponseCodeListener, NetworkCallBack$ProgressListener {

        /* JADX INFO: renamed from: id */
        public InterfaceC0121ID f5id;
        public EventHandler mEventHandler;
        public IRequest mReq;
        public String mUrl;
        public int size = 0;
        public int total = 0;

        public AliNetCallback() {
        }

        public void setEventHandler(EventHandler eventHandler) {
            this.mEventHandler = eventHandler;
        }

        public void setURL(String str) {
            this.mUrl = str;
        }

        public void setRequest(IRequest iRequest) {
            this.mReq = iRequest;
        }

        public void setId(InterfaceC0121ID interfaceC0121ID) {
            this.f5id = interfaceC0121ID;
        }

        @Override // anetwork.channel.NetworkCallBack$ProgressListener
        public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
            TaoLog.m22i("AliNetwork", "[onDataReceived] event:" + networkEvent$ProgressEvent + "event.getSize():" + networkEvent$ProgressEvent.getSize() + ", data:" + networkEvent$ProgressEvent.getBytedata().length + " bytes");
            this.mEventHandler.data(networkEvent$ProgressEvent.getBytedata(), networkEvent$ProgressEvent.getSize());
            this.size = this.size + networkEvent$ProgressEvent.getSize();
            if (this.total == 0) {
                this.total = networkEvent$ProgressEvent.getTotal();
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:109:0x0217  */
        /* JADX WARN: Removed duplicated region for block: B:112:0x021e A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:15:0x0032, B:17:0x0058, B:18:0x0060, B:20:0x0066, B:22:0x0072, B:24:0x007e, B:25:0x008d, B:27:0x0093, B:28:0x009d, B:30:0x00a3, B:32:0x00ba, B:31:0x00ad, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:47:0x0103, B:49:0x010b, B:51:0x0111, B:52:0x0117, B:54:0x011d, B:56:0x0125, B:60:0x0135, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:75:0x016b, B:80:0x0189, B:89:0x019e, B:91:0x01a8, B:93:0x01b2, B:95:0x01be, B:97:0x01c8, B:99:0x01cf, B:101:0x01de, B:103:0x01ea, B:105:0x01f1, B:106:0x01f6, B:107:0x020b, B:100:0x01d8, B:108:0x020e, B:110:0x0218, B:112:0x021e, B:114:0x0226, B:117:0x0231, B:119:0x0239, B:120:0x024f, B:124:0x027c, B:126:0x0280, B:128:0x0286, B:130:0x028d, B:131:0x029c, B:133:0x02a4, B:123:0x0266, B:7:0x0018, B:9:0x001e, B:11:0x0027), top: B:152:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:126:0x0280 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:15:0x0032, B:17:0x0058, B:18:0x0060, B:20:0x0066, B:22:0x0072, B:24:0x007e, B:25:0x008d, B:27:0x0093, B:28:0x009d, B:30:0x00a3, B:32:0x00ba, B:31:0x00ad, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:47:0x0103, B:49:0x010b, B:51:0x0111, B:52:0x0117, B:54:0x011d, B:56:0x0125, B:60:0x0135, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:75:0x016b, B:80:0x0189, B:89:0x019e, B:91:0x01a8, B:93:0x01b2, B:95:0x01be, B:97:0x01c8, B:99:0x01cf, B:101:0x01de, B:103:0x01ea, B:105:0x01f1, B:106:0x01f6, B:107:0x020b, B:100:0x01d8, B:108:0x020e, B:110:0x0218, B:112:0x021e, B:114:0x0226, B:117:0x0231, B:119:0x0239, B:120:0x024f, B:124:0x027c, B:126:0x0280, B:128:0x0286, B:130:0x028d, B:131:0x029c, B:133:0x02a4, B:123:0x0266, B:7:0x0018, B:9:0x001e, B:11:0x0027), top: B:152:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:133:0x02a4 A[Catch: all -> 0x002f, TRY_LEAVE, TryCatch #0 {all -> 0x002f, blocks: (B:15:0x0032, B:17:0x0058, B:18:0x0060, B:20:0x0066, B:22:0x0072, B:24:0x007e, B:25:0x008d, B:27:0x0093, B:28:0x009d, B:30:0x00a3, B:32:0x00ba, B:31:0x00ad, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:47:0x0103, B:49:0x010b, B:51:0x0111, B:52:0x0117, B:54:0x011d, B:56:0x0125, B:60:0x0135, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:75:0x016b, B:80:0x0189, B:89:0x019e, B:91:0x01a8, B:93:0x01b2, B:95:0x01be, B:97:0x01c8, B:99:0x01cf, B:101:0x01de, B:103:0x01ea, B:105:0x01f1, B:106:0x01f6, B:107:0x020b, B:100:0x01d8, B:108:0x020e, B:110:0x0218, B:112:0x021e, B:114:0x0226, B:117:0x0231, B:119:0x0239, B:120:0x024f, B:124:0x027c, B:126:0x0280, B:128:0x0286, B:130:0x028d, B:131:0x029c, B:133:0x02a4, B:123:0x0266, B:7:0x0018, B:9:0x001e, B:11:0x0027), top: B:152:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0058 A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:15:0x0032, B:17:0x0058, B:18:0x0060, B:20:0x0066, B:22:0x0072, B:24:0x007e, B:25:0x008d, B:27:0x0093, B:28:0x009d, B:30:0x00a3, B:32:0x00ba, B:31:0x00ad, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:47:0x0103, B:49:0x010b, B:51:0x0111, B:52:0x0117, B:54:0x011d, B:56:0x0125, B:60:0x0135, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:75:0x016b, B:80:0x0189, B:89:0x019e, B:91:0x01a8, B:93:0x01b2, B:95:0x01be, B:97:0x01c8, B:99:0x01cf, B:101:0x01de, B:103:0x01ea, B:105:0x01f1, B:106:0x01f6, B:107:0x020b, B:100:0x01d8, B:108:0x020e, B:110:0x0218, B:112:0x021e, B:114:0x0226, B:117:0x0231, B:119:0x0239, B:120:0x024f, B:124:0x027c, B:126:0x0280, B:128:0x0286, B:130:0x028d, B:131:0x029c, B:133:0x02a4, B:123:0x0266, B:7:0x0018, B:9:0x001e, B:11:0x0027), top: B:152:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:37:0x00df A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:15:0x0032, B:17:0x0058, B:18:0x0060, B:20:0x0066, B:22:0x0072, B:24:0x007e, B:25:0x008d, B:27:0x0093, B:28:0x009d, B:30:0x00a3, B:32:0x00ba, B:31:0x00ad, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:47:0x0103, B:49:0x010b, B:51:0x0111, B:52:0x0117, B:54:0x011d, B:56:0x0125, B:60:0x0135, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:75:0x016b, B:80:0x0189, B:89:0x019e, B:91:0x01a8, B:93:0x01b2, B:95:0x01be, B:97:0x01c8, B:99:0x01cf, B:101:0x01de, B:103:0x01ea, B:105:0x01f1, B:106:0x01f6, B:107:0x020b, B:100:0x01d8, B:108:0x020e, B:110:0x0218, B:112:0x021e, B:114:0x0226, B:117:0x0231, B:119:0x0239, B:120:0x024f, B:124:0x027c, B:126:0x0280, B:128:0x0286, B:130:0x028d, B:131:0x029c, B:133:0x02a4, B:123:0x0266, B:7:0x0018, B:9:0x001e, B:11:0x0027), top: B:152:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00f9  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x0149  */
        /* JADX WARN: Removed duplicated region for block: B:67:0x0151  */
        /* JADX WARN: Removed duplicated region for block: B:68:0x0153  */
        /* JADX WARN: Removed duplicated region for block: B:71:0x015c A[Catch: all -> 0x002f, TryCatch #0 {all -> 0x002f, blocks: (B:15:0x0032, B:17:0x0058, B:18:0x0060, B:20:0x0066, B:22:0x0072, B:24:0x007e, B:25:0x008d, B:27:0x0093, B:28:0x009d, B:30:0x00a3, B:32:0x00ba, B:31:0x00ad, B:35:0x00ca, B:37:0x00df, B:39:0x00ed, B:47:0x0103, B:49:0x010b, B:51:0x0111, B:52:0x0117, B:54:0x011d, B:56:0x0125, B:60:0x0135, B:69:0x0156, B:71:0x015c, B:73:0x0162, B:75:0x016b, B:80:0x0189, B:89:0x019e, B:91:0x01a8, B:93:0x01b2, B:95:0x01be, B:97:0x01c8, B:99:0x01cf, B:101:0x01de, B:103:0x01ea, B:105:0x01f1, B:106:0x01f6, B:107:0x020b, B:100:0x01d8, B:108:0x020e, B:110:0x0218, B:112:0x021e, B:114:0x0226, B:117:0x0231, B:119:0x0239, B:120:0x024f, B:124:0x027c, B:126:0x0280, B:128:0x0286, B:130:0x028d, B:131:0x029c, B:133:0x02a4, B:123:0x0266, B:7:0x0018, B:9:0x001e, B:11:0x0027), top: B:152:0x0018 }] */
        /* JADX WARN: Removed duplicated region for block: B:76:0x017e  */
        @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
            Map<String, String> headers;
            String str;
            boolean z;
            boolean z2;
            WVCommonConfigData wVCommonConfigData;
            WVCommonConfigData wVCommonConfigData2;
            String str2;
            String str3;
            String str4;
            String strRemoveScheme;
            String strConcat;
            if ((i == 404 || i == 400) && obj != null) {
                try {
                    if (this.mReq instanceof AliRequestAdapter) {
                        WVCommonConfig.getInstance();
                        if (WVCommonConfig.commonConfig.allowResendRequest) {
                            reSendRequest(i, (String) obj);
                            return false;
                        }
                    }
                    TaoLog.m19e("AliNetwork", "onResponseCode code=" + i + ",url=" + this.mUrl);
                    JSONObject jSONObject = new JSONObject();
                    String str5 = null;
                    if (map != null) {
                        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                            if (entry.getValue() != null && entry.getValue().size() > 0) {
                                JSONArray jSONArray = new JSONArray();
                                Iterator<String> it = entry.getValue().iterator();
                                while (it.hasNext()) {
                                    jSONArray.put(it.next());
                                }
                                if (entry.getKey() != null) {
                                    jSONObject.put(entry.getKey(), jSONArray);
                                }
                            } else {
                                jSONObject.put(entry.getKey(), (Object) entry.getValue());
                            }
                            String key = entry.getKey();
                            if ("content-type".equalsIgnoreCase(key)) {
                                str5 = key;
                            }
                        }
                    }
                    addGreyPageInfo(map);
                    String strRemoveScheme2 = WVUrlUtil.removeScheme(WVUrlUtil.removeQueryParam(this.mUrl));
                    headers = this.mReq.getHeaders();
                    if (headers == null) {
                        String str6 = headers.get("Referer");
                        if (TextUtils.isEmpty(str6)) {
                            str6 = headers.get("referer");
                        }
                        str = str6;
                    } else {
                        str = "";
                    }
                    boolean z3 = true;
                    if (map != null) {
                        if (str5 == null) {
                            str5 = "Content-Type";
                        }
                        List<String> list = map.get(str5);
                        if (list != null && list.size() > 0) {
                            boolean z4 = false;
                            boolean z5 = false;
                            for (String str7 : list) {
                                if (str7 != null && str7.startsWith(MimeTypeEnum.HTML.getMimeType())) {
                                    z4 = true;
                                }
                                if (str7 != null && str7.startsWith(MimeTypeEnum.WEBP.getMimeType())) {
                                    z5 = true;
                                }
                            }
                            z2 = z4;
                            z = z5;
                        }
                        if (!z2) {
                        }
                        wVCommonConfigData = WVCommonConfig.commonConfig;
                        if (wVCommonConfigData.enableAddRiverLogger) {
                        }
                        if (z) {
                            monitorWebpResource(this.mUrl);
                        }
                        if (i >= 200) {
                            AppMonitorUtil.commitStatusCode(this.mUrl, str, String.valueOf(i), str2, UCNetworkDelegate.getInstance().getBizCodeByUrl(strRemoveScheme2));
                            str4 = "";
                            z3 = false;
                            if (wVCommonConfigData2.enableAddRiverLogger) {
                            }
                            if (AliNetworkAdapter.this.webView != null) {
                            }
                        } else {
                            AppMonitorUtil.commitStatusCode(this.mUrl, str, String.valueOf(i), str2, UCNetworkDelegate.getInstance().getBizCodeByUrl(strRemoveScheme2));
                            str4 = "";
                            z3 = false;
                            if (wVCommonConfigData2.enableAddRiverLogger) {
                            }
                            if (AliNetworkAdapter.this.webView != null) {
                            }
                        }
                    } else {
                        z = false;
                        z2 = false;
                        String str8 = !z2 ? "1" : "0";
                        wVCommonConfigData = WVCommonConfig.commonConfig;
                        if (wVCommonConfigData.enableAddRiverLogger) {
                            wVCommonConfigData2 = wVCommonConfigData;
                            str2 = str8;
                            str3 = "1";
                            monitorOnResponse(i, this.mUrl, wVCommonConfigData.enableUseLoadUrlForRefer ? getCacheUrlFromWebView() : str, z2, map);
                        } else {
                            wVCommonConfigData2 = wVCommonConfigData;
                            str2 = str8;
                            str3 = "1";
                        }
                        if (z && i == 200) {
                            monitorWebpResource(this.mUrl);
                        }
                        if ((i >= 200 || i > 304) && i != 307) {
                            AppMonitorUtil.commitStatusCode(this.mUrl, str, String.valueOf(i), str2, UCNetworkDelegate.getInstance().getBizCodeByUrl(strRemoveScheme2));
                            str4 = "";
                            z3 = false;
                        } else if (i != 302) {
                            str4 = "";
                        } else if (map != null) {
                            List<String> list2 = map.get("Location");
                            if (list2 == null) {
                                list2 = map.get("location");
                            }
                            if (list2 != null) {
                                strRemoveScheme = list2.get(0);
                                if (!TextUtils.isEmpty(strRemoveScheme)) {
                                    if (this.mUrl.contains("_afc_link=1")) {
                                        WVCommonConfig.getInstance();
                                        if (wVCommonConfigData2.fixAddUrlParam) {
                                            strConcat = WVUrlUtil.addParam(strRemoveScheme, "_afc_link", str3);
                                        } else {
                                            strConcat = strRemoveScheme.concat("&_afc_link=1");
                                        }
                                        String paramVal = WVUrlUtil.getParamVal(this.mUrl, "utparamcnt");
                                        if (!TextUtils.isEmpty(paramVal)) {
                                            WVCommonConfig.getInstance();
                                            strConcat = wVCommonConfigData2.fixAddUrlParam ? WVUrlUtil.addParam(strConcat, "utparamcnt", paramVal) : strConcat.concat("&utparamcnt=" + paramVal);
                                        }
                                        list2.add(0, strConcat);
                                    }
                                    strRemoveScheme = WVUrlUtil.removeScheme(WVUrlUtil.removeQueryParam(strRemoveScheme));
                                }
                            }
                            if (!TextUtils.isEmpty(strRemoveScheme)) {
                            }
                            str4 = strRemoveScheme;
                        } else {
                            strRemoveScheme = "";
                            if (!TextUtils.isEmpty(strRemoveScheme)) {
                                if (strRemoveScheme.equals("//err.tmall.com/error1.html") || strRemoveScheme.equals("//err.taobao.com/error1.html")) {
                                    AppMonitorUtil.commitStatusCode(this.mUrl, str, String.valueOf(404), str2, UCNetworkDelegate.getInstance().getBizCodeByUrl(strRemoveScheme2));
                                } else if (strRemoveScheme.equals("//err.tmall.com/error2.html")) {
                                    AppMonitorUtil.commitStatusCode(this.mUrl, str, String.valueOf(500), str2, UCNetworkDelegate.getInstance().getBizCodeByUrl(strRemoveScheme2));
                                }
                            }
                            str4 = strRemoveScheme;
                        }
                        if (wVCommonConfigData2.enableAddRiverLogger) {
                            monitorOnResponseNew(i, this.mUrl, wVCommonConfigData2.enableUseLoadUrlForRefer ? getCacheUrlFromWebView() : str, z2, map, z3, this.mReq);
                        }
                        if (AliNetworkAdapter.this.webView != null) {
                            AliNetworkAdapter.this.webView.pageTracker.onResourceReceivedStatusCode(this.mUrl, str4, i);
                        }
                    }
                } catch (Throwable th) {
                    TaoLog.m20e("AliNetwork", "AppMonitorUtil.commitStatusCode error ", th, new Object[0]);
                }
            } else {
                TaoLog.m19e("AliNetwork", "onResponseCode code=" + i + ",url=" + this.mUrl);
                JSONObject jSONObject2 = new JSONObject();
                String str52 = null;
                if (map != null) {
                }
                addGreyPageInfo(map);
                String strRemoveScheme22 = WVUrlUtil.removeScheme(WVUrlUtil.removeQueryParam(this.mUrl));
                headers = this.mReq.getHeaders();
                if (headers == null) {
                }
                boolean z32 = true;
                if (map != null) {
                }
            }
            if (map.containsKey("x-protocol") && map.get("x-protocol").size() != 0) {
                String str9 = map.get("x-protocol").get(0);
                if (!str9.equals("http") && !str9.equals("https")) {
                    this.mEventHandler.status(2, 0, i, "");
                } else {
                    this.mEventHandler.status(0, 0, i, "");
                }
            } else if (map.containsKey(":status")) {
                this.mEventHandler.status(2, 0, i, "");
            } else {
                this.mEventHandler.status(0, 0, i, "");
            }
            this.mEventHandler.headers(map);
            return false;
        }

        public final String getCacheUrlFromWebView() {
            if (AliNetworkAdapter.this.webView != null) {
                return AliNetworkAdapter.this.webView.getCachedUrl();
            }
            return null;
        }

        public final void reSendRequest(int i, String str) {
            AliRequestAdapter aliRequestAdapter = (AliRequestAdapter) this.mReq;
            Request aliRequest = aliRequestAdapter.getAliRequest();
            Request requestCreateRequest = aliRequestAdapter.createRequest(str, aliRequest.getMethod(), aliRequest.getHeaders());
            AliNetworkAdapter.this.injectTraceContext(requestCreateRequest);
            AliNetworkAdapter.this.monitorRequest(aliRequestAdapter);
            EventHandler eventHandler = aliRequestAdapter.getEventHandler();
            TaoLog.m19e("AliNetwork", "404 reSendRequest eventId=" + aliRequestAdapter.getEventHandler().hashCode() + ", unchangedUrl=" + str + ",isSync=" + eventHandler.isSynchronous() + ",errorUrl=" + aliRequest.getUrlString());
            AliNetworkAdapter.this.syncSendRequest(aliRequestAdapter, requestCreateRequest, eventHandler);
            AppMonitorUtil.commitFail("reSendRequest", i, str, aliRequest.getUrlString());
        }

        public final void monitorWebpResource(String str) {
            if (WebpSampleUtil.needSampleWebp()) {
                String cachedUrl = AliNetworkAdapter.this.webView != null ? AliNetworkAdapter.this.webView.getCachedUrl() : null;
                if (TextUtils.isEmpty(cachedUrl)) {
                    return;
                }
                WebpSampleUtil.commitWebpResource(str, cachedUrl, 3);
            }
        }

        public final void monitorOnResponse(int i, String str, String str2, boolean z, Map<String, List<String>> map) {
            if (WVMonitorService.getWVNetWorkMonitorInterface() != null) {
                if (TextUtils.isEmpty(str2)) {
                    str2 = "unknown";
                }
                WVMonitorService.getWVNetWorkMonitorInterface().onResponse(this.mUrl, str2, i, z, map);
                if (i >= 400) {
                    wpUpload(str2, i, str, z);
                    return;
                }
                if (i < 200 || i >= 300) {
                    return;
                }
                try {
                    if (z) {
                        AliNetworkAdapter.this.webView.wpData.setPageCurrentStatus("responseHtml");
                    } else {
                        if (str == null) {
                            return;
                        }
                        if (str.endsWith(".js")) {
                            AliNetworkAdapter.this.webView.wpData.setPageCurrentStatus("responseJs");
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }

        public final void monitorOnResponseNew(int i, String str, String str2, boolean z, Map<String, List<String>> map, boolean z2, IRequest iRequest) {
            monitorOnResponse(i, str, str2, z, map);
            if (iRequest instanceof AliRequestAdapter) {
                AliRequestAdapter aliRequestAdapter = (AliRequestAdapter) iRequest;
                RVLLog.build(z2 ? RVLLevel.Info : RVLLevel.Warn, AliNetworkAdapter.RVLOG_NETWORK_MODEL).event("response", aliRequestAdapter.getCurId()).parentId(aliRequestAdapter.getPId()).append("url", str).append("statusCode", Integer.valueOf(i)).append(ProtocolConst.VAL_POSITION_HEADER, map).done();
            }
        }

        public final void wpUpload(String str, int i, String str2, boolean z) {
            try {
                if (z) {
                    AliNetworkAdapter.this.webView.wpData.setHtmlError(i, str2);
                    AliNetworkAdapter.this.webView.wpData.ucBkpg = false;
                    TaoLog.m19e("AliNetwork", "onOccurWhitePage " + str2);
                    if (WVCommonConfig.commonConfig.hscWhitePageSampleRate >= Math.random()) {
                        AppMonitorUtil.commitWPData(str, AliNetworkAdapter.this.webView.wpData);
                    }
                } else {
                    if (str2 == null) {
                        return;
                    }
                    if (str2.endsWith(".js")) {
                        AliNetworkAdapter.this.webView.wpData.setJsErrorCode(i, str2);
                        AliNetworkAdapter.this.webView.wpData.addProbableReason("js Download failed: errorCode=" + i + " url=" + this.mUrl);
                    }
                }
            } catch (Throwable unused) {
                TaoLog.m19e("AliNetwork", "");
            }
        }

        public final void addGreyPageInfo(Map<String, List<String>> map) {
            try {
                List<String> list = map.get("x-air-grey");
                String str = null;
                String str2 = (list == null || list.size() <= 0) ? null : list.get(0);
                List<String> list2 = map.get("x-air-env");
                if (list2 != null && list2.size() > 0) {
                    str = list2.get(0);
                }
                if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                    return;
                }
                GreyPageManager.getInstance().add(new GreyPageInfo(this.mUrl, str, str2));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // anetwork.channel.NetworkCallBack$FinishListener
        public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
            if (AliNetworkAdapter.this.webView != null) {
                AliNetworkAdapter.this.webView.pageTracker.onResourceFinished(this.mUrl, this.size);
            }
            TaoLog.m19e("AliNetwork", "onFinished code = " + networkEvent$FinishEvent.getHttpCode() + ", url = " + this.mUrl + ", rev_size = " + this.size + ", total_size = " + this.total);
            monitorOnFinished(networkEvent$FinishEvent);
            if (WVMonitorService.getPerformanceMonitor() != null) {
                try {
                    String str = networkEvent$FinishEvent.getStatisticData().connectionType;
                    long j = networkEvent$FinishEvent.getStatisticData().tcpConnTime;
                    WVMonitorService.getPerformanceMonitor().didResourceFinishLoadAtTime(this.mUrl, System.currentTimeMillis(), str, 0L);
                } catch (Throwable th) {
                    WVMonitorService.getPerformanceMonitor().didResourceFinishLoadAtTime(this.mUrl, System.currentTimeMillis(), "unknown", 0L);
                    TaoLog.m20e("AliNetwork", "didResourceFinishLoadAtTime failed ", th, new Object[0]);
                }
            }
            AliRequestAdapter aliRequestAdapter = (AliRequestAdapter) this.mReq;
            int httpCode = networkEvent$FinishEvent.getHttpCode();
            UCNetworkDelegate.getInstance().onFinish(httpCode, this.mUrl);
            if (httpCode < 0) {
                TaoLog.m19e("AliNetwork", "error code=" + httpCode + ",desc=" + networkEvent$FinishEvent.getDesc() + ",url=" + this.mUrl);
                this.mEventHandler.error(httpCode, networkEvent$FinishEvent.getDesc());
                aliRequestAdapter.complete();
                return;
            }
            aliRequestAdapter.cancelPhase = "enddata";
            this.mEventHandler.endData();
            aliRequestAdapter.complete();
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0042 A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #1 {all -> 0x005b, blocks: (B:10:0x0019, B:12:0x001d, B:14:0x0023, B:21:0x003e, B:23:0x0042), top: B:38:0x0019 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void monitorOnFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent) {
            String str;
            Map<String, String> headers;
            WVCommonConfig.getInstance();
            if (!WVCommonConfig.commonConfig.enableOnFinishedReported || networkEvent$FinishEvent == null || networkEvent$FinishEvent.getHttpCode() >= 0 || WVMonitorService.getWVNetWorkMonitorInterface() == null) {
                return;
            }
            String str2 = null;
            boolean z = false;
            try {
                IRequest iRequest = this.mReq;
                if (iRequest != null && (headers = iRequest.getHeaders()) != null) {
                    String str3 = headers.get("Referer");
                    try {
                        str2 = TextUtils.isEmpty(str3) ? headers.get("referer") : str3;
                        str = this.mUrl;
                        if (str != null) {
                        }
                    } catch (Throwable unused) {
                        str2 = str3;
                    }
                } else {
                    str = this.mUrl;
                    if (str != null) {
                        if (TextUtils.equals(WVUrlUtil.removeQueryParam(str), WVUrlUtil.removeQueryParam(AliNetworkAdapter.this.webView.getCachedUrl()))) {
                            z = true;
                        }
                    }
                }
            } catch (Throwable unused2) {
            }
            boolean z2 = z;
            if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
                RVLLog.build(RVLLevel.Info, AliNetworkAdapter.RVLOG_NETWORK_MODEL).event(DXAtomicFTData.FT_ACTION_FINISH, AliNetworkAdapter.this.getCurId()).parentId(AliNetworkAdapter.this.webView.pageTracker.getPageIdentifier()).append("url", this.mUrl).append("dataSize", Long.valueOf(networkEvent$FinishEvent.getStatisticData().totalSize)).done();
            }
            WVMonitorService.getWVNetWorkMonitorInterface().onResponse(this.mUrl, str2 == null ? "unknown" : str2, networkEvent$FinishEvent.getHttpCode(), z2, null);
            wpUpload(str2, networkEvent$FinishEvent.getHttpCode(), this.mUrl, z2);
        }
    }

    public final void setRequestBodyHandler(Request request, AliRequestAdapter aliRequestAdapter) {
        if (aliRequestAdapter.getUploadFileTotalLen() != 0) {
            Map<String, String> uploadFileMap = aliRequestAdapter.getUploadFileMap();
            Map<String, byte[]> uploadDataMap = aliRequestAdapter.getUploadDataMap();
            request.setBodyHandler(new IBodyHandler(uploadFileMap.size() + uploadDataMap.size(), uploadFileMap, uploadDataMap) { // from class: android.taobao.windvane.extra.uc.AliNetworkAdapter.1
                public byte[] buffer;
                public List<InputStream> instream;
                public final /* synthetic */ Map val$dataMap;
                public final /* synthetic */ Map val$fileMap;
                public final /* synthetic */ int val$totalFileNum;
                public boolean isCompleted = false;
                public int postedLen = 0;
                public int curFilenum = 0;
                public String fileNameValue = null;
                public byte[] dataValue = null;
                public boolean hasInitilized = false;

                {
                    this.val$totalFileNum = i;
                    this.val$fileMap = uploadFileMap;
                    this.val$dataMap = uploadDataMap;
                    this.buffer = new byte[AliNetworkAdapter.this.BUFFER_SIZE];
                    this.instream = new ArrayList(i);
                }

                public void initStream() {
                    try {
                        this.curFilenum = 0;
                        while (true) {
                            int i = this.curFilenum;
                            if (i >= this.val$totalFileNum) {
                                return;
                            }
                            this.fileNameValue = (String) this.val$fileMap.get(String.valueOf(i));
                            this.dataValue = (byte[]) this.val$dataMap.get(String.valueOf(this.curFilenum));
                            if (TaoLog.getLogStatus() && this.dataValue != null) {
                                StringBuilder sb = new StringBuilder();
                                sb.append("len =");
                                sb.append(this.dataValue.length);
                                sb.append(",datavalue=");
                                byte[] bArr = this.dataValue;
                                sb.append(new String(bArr, 0, bArr.length));
                                TaoLog.m17d("AliNetwork", sb.toString());
                            }
                            String str = this.fileNameValue;
                            if (str != null) {
                                if (str.toLowerCase().startsWith("content://")) {
                                    this.instream.add(this.curFilenum, AliNetworkAdapter.this.mContext.getContentResolver().openInputStream(Uri.parse(this.fileNameValue)));
                                } else {
                                    this.instream.add(this.curFilenum, new FileInputStream(this.fileNameValue));
                                }
                            } else {
                                this.instream.add(this.curFilenum, new ByteArrayInputStream(this.dataValue));
                            }
                            this.curFilenum++;
                        }
                    } catch (Exception unused) {
                    }
                }

                @Override // anetwork.channel.IBodyHandler
                public int read(byte[] bArr) {
                    if (!this.hasInitilized) {
                        initStream();
                        List<InputStream> list = this.instream;
                        if (list == null || list.size() == 0) {
                            this.isCompleted = true;
                            return 0;
                        }
                        this.hasInitilized = true;
                    }
                    Iterator<InputStream> it = this.instream.iterator();
                    while (it.hasNext()) {
                        try {
                            int i = it.next().read(this.buffer, 0, AliNetworkAdapter.this.BUFFER_SIZE > bArr.length ? bArr.length : AliNetworkAdapter.this.BUFFER_SIZE);
                            if (i != -1) {
                                System.arraycopy(this.buffer, 0, bArr, 0, i);
                                this.postedLen += i;
                                TaoLog.m22i("AliNetwork", "read len=" + i);
                                return i;
                            }
                        } catch (Exception e) {
                            TaoLog.m22i("AliNetwork", "read exception" + e.getMessage());
                            this.isCompleted = true;
                            return 0;
                        }
                    }
                    TaoLog.m22i("AliNetwork", "read finish");
                    this.isCompleted = true;
                    return 0;
                }

                @Override // anetwork.channel.IBodyHandler
                public boolean isCompleted() {
                    boolean z = this.isCompleted;
                    if (!z) {
                        return z;
                    }
                    this.isCompleted = false;
                    this.hasInitilized = false;
                    try {
                        Iterator<InputStream> it = this.instream.iterator();
                        while (it.hasNext()) {
                            it.next().close();
                        }
                        this.instream.clear();
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                    return true;
                }
            });
        }
    }

    public int getErrorFromException(Throwable th) {
        if (th instanceof ParseException) {
            return -43;
        }
        if (th instanceof SocketTimeoutException) {
            return -46;
        }
        if (th instanceof SocketException) {
            return -47;
        }
        if (th instanceof IOException) {
            return -44;
        }
        if (th instanceof IllegalStateException) {
            return -45;
        }
        return th instanceof UnknownHostException ? -2 : -99;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public IRequest formatRequest(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        updateCurId();
        String strTryDecodeUrl = Escape.tryDecodeUrl(str);
        if (EnvUtil.isAppDebug() && enableAir) {
            map.put("x-air-grey", "true");
        }
        if (WVMonitorService.getWVNetWorkMonitorInterface() != null) {
            String str3 = map.get("Referer");
            WVHSCMonitorInterface$WVNetWorkMonitorInterface wVNetWorkMonitorInterface = WVMonitorService.getWVNetWorkMonitorInterface();
            if (str3 == null) {
                str3 = "unknown";
            }
            wVNetWorkMonitorInterface.onFormatRequest(strTryDecodeUrl, str3, str2);
        }
        WVHeaderManager.getInstance().addCustomRequestHeaderCheck(strTryDecodeUrl, map);
        sgRequestCheck(strTryDecodeUrl, str2, z, map, map2, map3, map4, i);
        AliRequestAdapter aliRequestAdapter = new AliRequestAdapter(eventHandler, strTryDecodeUrl, str2, z, map, map2, map3, map4, j, i, i2, this.isUseWebpImg, this.bizCode, this.mContext);
        if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
            aliRequestAdapter.setCurId(getCurId());
        }
        aliRequestAdapter.setId(this.pid);
        if (this.isReload) {
            aliRequestAdapter.cancelPhase = ProtocolConst.KEY_RELOAD;
        }
        setRequestBodyHandler(aliRequestAdapter.getAliRequest(), aliRequestAdapter);
        eventHandler.setRequest(aliRequestAdapter);
        eventHandler.setResourceType(i);
        return aliRequestAdapter;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public boolean sendRequest(IRequest iRequest) {
        return sendRequestInternal((AliRequestAdapter) iRequest);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.INetwork
    public String getVersion() {
        return "1.0";
    }

    public void destoryWebView() {
        this.webView = null;
    }

    public void setBizCode(String str) {
        this.bizCode = str;
    }
}
