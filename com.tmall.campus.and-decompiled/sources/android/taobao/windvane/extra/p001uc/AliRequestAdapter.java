package android.taobao.windvane.extra.p001uc;

import android.app.Application;
import android.content.Context;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.p001uc.interfaces.EventHandler;
import android.taobao.windvane.extra.p001uc.interfaces.IRequest;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.network.NetworkUtils;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import anetwork.channel.Header;
import anetwork.channel.Request;
import anetwork.channel.Response;
import anetwork.channel.entity.RequestImpl;
import com.taobao.android.dinamicx.DXMsgConstant;
import com.taobao.tao.util.ImageStrategyDecider;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes.dex */
public class AliRequestAdapter implements IRequest {
    public static int connectTimeout = 10000;
    public static int readTimeout = 10000;
    public static int retryTimes = 1;
    public String bizCode;
    public Context mContext;
    public EventHandler mEventHandler;
    public Future<Response> mFutureResponse;
    public Map<String, String> mHeaders;
    public boolean mIsUCProxy;
    public boolean mIsUseWebP;
    public int mLoadType;
    public String mMethod;
    public int mRequestType;
    public Map<String, String> mUCHeaders;
    public Map<String, byte[]> mUploadDataMap;
    public Map<String, String> mUploadFileMap;
    public long mUploadFileTotalLen;
    public String mUrl;
    public String originalUrl;
    public String TAG = "alinetwork";
    public String mCurId = "";
    public String mParentId = "";
    public final Object mClientResource = new Object();
    public final ExtImgDecoder extImgDecoder = ExtImgDecoder.getInstance();
    public String cancelPhase = "normal";
    public Request mAliRequest = formatAliRequest();

    public String getCurId() {
        return this.mCurId;
    }

    public void setCurId(String str) {
        this.mCurId = str;
    }

    public String getPId() {
        return this.mParentId;
    }

    public void setId(String str) {
        this.mParentId = str;
        this.mAliRequest.setExtProperty("f-pTraceId", str);
    }

    public AliRequestAdapter(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2, boolean z2, String str3, Context context) {
        this.mMethod = "GET";
        this.mIsUseWebP = z2;
        this.mEventHandler = eventHandler;
        this.mUrl = str;
        this.mMethod = str2;
        this.mIsUCProxy = z;
        this.mHeaders = map;
        this.mUCHeaders = map2;
        this.mUploadFileMap = map3;
        this.mUploadDataMap = map4;
        this.mUploadFileTotalLen = j;
        this.mRequestType = i;
        this.mLoadType = i2;
        this.bizCode = str3;
        Context context2 = context;
        this.mContext = context2 instanceof Application ? context2 : context.getApplicationContext();
    }

    public final Request formatAliRequest() {
        return formatAliRequest(this.mUrl, this.mMethod, this.mIsUCProxy, this.mHeaders, this.mUCHeaders, this.mUploadFileMap, this.mUploadDataMap, this.mUploadFileTotalLen, this.mRequestType, this.mLoadType, this.mIsUseWebP);
    }

    public final boolean bizCodeLimit(String str) {
        return WVCommonConfig.commonConfig.enableBizCodeLimit || str.contains("-yinhe.");
    }

    public final Request formatAliRequest(String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2, boolean z2) {
        String strJustConvergeAndWebP;
        try {
            this.originalUrl = null;
            boolean zCanExtImgDecoder = this.extImgDecoder.canExtImgDecoder();
            if (z2 && CommonUtils.isPicture(str)) {
                if (NetworkUtils.isMainDocumentRequest(map)) {
                    TaoLog.m22i(this.TAG, str + " is main document request, skip request modification");
                } else {
                    if (zCanExtImgDecoder && this.extImgDecoder.isExchangeImgUrlEnable() && bizCodeLimit(str)) {
                        if (WVCommonConfig.commonConfig.enableNewHEIC) {
                            strJustConvergeAndWebP = ImageStrategyDecider.convergeAndHeif(str);
                        } else {
                            strJustConvergeAndWebP = ImageStrategyDecider.decideUrl(str, -1, -1, null);
                        }
                    } else {
                        strJustConvergeAndWebP = ImageStrategyDecider.justConvergeAndWebP(str);
                    }
                    if (!TextUtils.isEmpty(strJustConvergeAndWebP) && !strJustConvergeAndWebP.equals(str)) {
                        TaoLog.m22i(this.TAG, str + " decideUrl to : " + strJustConvergeAndWebP);
                        this.originalUrl = str;
                        str = strJustConvergeAndWebP;
                    }
                }
            }
        } catch (Throwable unused) {
        }
        Request requestCreateRequest = createRequest(str, str2, map);
        if (requestCreateRequest == null) {
            return null;
        }
        if (WVMonitorService.getPerformanceMonitor() != null) {
            WVMonitorService.getPerformanceMonitor().didResourceStartLoadAtTime(this.mUrl, System.currentTimeMillis());
        }
        return requestCreateRequest;
    }

    @Nullable
    public Request createRequest(String str, String str2, List<Header> list) {
        Request requestCreateRequest = createRequest(str, str2);
        if (requestCreateRequest == null) {
            return null;
        }
        if (list != null) {
            requestCreateRequest.setHeaders(list);
        }
        return requestCreateRequest;
    }

    @Nullable
    public final Request createRequest(String str, String str2) {
        try {
            RequestImpl requestImpl = new RequestImpl(str);
            requestImpl.setFollowRedirects(false);
            requestImpl.setBizId(this.bizCode);
            requestImpl.setRetryTime(retryTimes);
            requestImpl.setConnectTimeout(connectTimeout);
            requestImpl.setReadTimeout(readTimeout);
            requestImpl.setCookieEnabled(WVUCWebView.isNeedCookie(str));
            requestImpl.setMethod(str2);
            return requestImpl;
        } catch (Exception e) {
            TaoLog.m19e(this.TAG, " AliRequestAdapter formatAliRequest Exception" + e.getMessage());
            return null;
        }
    }

    @Nullable
    public Request createRequest(String str, String str2, Map<String, String> map) {
        Request requestCreateRequest = createRequest(str, str2);
        if (requestCreateRequest == null) {
            return null;
        }
        if (map != null) {
            requestCreateRequest.addHeader(HttpHeaderConstant.F_REFER, "wv_h5");
            UCNetworkDelegate.getInstance().onSendRequest(map, str);
            for (Map.Entry<String, String> entry : map.entrySet()) {
                String key = entry.getKey();
                String value = entry.getValue();
                requestCreateRequest.addHeader(key, value);
                TaoLog.m17d(this.TAG, "AliRequestAdapter from uc header key=" + key + ",value=" + value);
            }
        }
        return requestCreateRequest;
    }

    public void setFutureResponse(Future<Response> future) {
        this.mFutureResponse = future;
    }

    public void complete() {
        WVUCWebView.isStop = false;
        if (this.mEventHandler.isSynchronous()) {
            synchronized (this.mClientResource) {
                TaoLog.m17d(this.TAG, "AliRequestAdapter complete will notify");
                this.mClientResource.notifyAll();
            }
        }
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public void cancel() {
        Future<Response> future;
        if (WVUCWebView.isStop) {
            this.cancelPhase = DXMsgConstant.DX_MSG_ACTION_STOP_BINDINGX;
        }
        TaoLog.m19e(this.TAG, "cancel id= " + this.mEventHandler.hashCode() + ", phase:[" + this.cancelPhase + "]");
        try {
            if (TaoLog.getLogStatus() && (future = this.mFutureResponse) != null && future.get() != null) {
                TaoLog.m17d(this.TAG, "AliRequestAdapter cancel desc url=" + this.mFutureResponse.get().getDesc());
            }
            complete();
        } catch (InterruptedException e) {
            e.printStackTrace();
            TaoLog.m17d(this.TAG, "AliRequestAdapter cancel =" + e.getMessage());
        } catch (ExecutionException e2) {
            e2.printStackTrace();
            TaoLog.m17d(this.TAG, "AliRequestAdapter cancel =" + e2.getMessage());
        }
        Future<Response> future2 = this.mFutureResponse;
        if (future2 != null) {
            future2.cancel(true);
        }
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public void setEventHandler(EventHandler eventHandler) {
        this.mEventHandler = eventHandler;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public EventHandler getEventHandler() {
        return this.mEventHandler;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public Map<String, String> getHeaders() {
        return this.mHeaders;
    }

    public Request getAliRequest() {
        return this.mAliRequest;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public String getUrl() {
        return this.mUrl;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public String getMethod() {
        return this.mMethod;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public Map<String, String> getUploadFileMap() {
        return this.mUploadFileMap;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public Map<String, byte[]> getUploadDataMap() {
        return this.mUploadDataMap;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public long getUploadFileTotalLen() {
        return this.mUploadFileTotalLen;
    }
}
