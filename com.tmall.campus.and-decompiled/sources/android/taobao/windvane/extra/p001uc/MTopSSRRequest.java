package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.extra.p001uc.interfaces.EventHandler;
import android.taobao.windvane.extra.p001uc.interfaces.INetwork;
import android.taobao.windvane.extra.p001uc.interfaces.IRequest;
import android.taobao.windvane.util.CommonUtils;
import androidx.annotation.NonNull;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.mtop.SsrRequest;
import java.net.URLEncoder;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class MTopSSRRequest implements IRequest {
    public EventHandler mEventHandler;
    public final Map<String, String> mHeaders;
    public final boolean mIsUCProxyReq;
    public int mLoadType;
    public final String mMethod;
    public int mRequestType;
    public final SsrRequest mSsrRequest;
    public final Map<String, String> mUcHeaders;
    public Map<String, byte[]> mUploadDataMap;
    public Map<String, String> mUploadFileMap;
    public long mUploadFileTotalLen;
    public final String mUrl;

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public void cancel() {
    }

    public MTopSSRRequest(EventHandler eventHandler, String str, String str2, boolean z, Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, byte[]> map4, long j, int i, int i2) {
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableAddClientContextHeader && map != null) {
            map.put("tb-client-context", CommonUtils.getClientContext());
            String aPICallRecords = APIContextHelper.getAPICallRecords(str);
            if (aPICallRecords != null) {
                if (wVCommonConfigData.enableEncodeAPIInfo) {
                    try {
                        aPICallRecords = URLEncoder.encode(aPICallRecords, "UTF-8");
                    } catch (Exception e) {
                        RVLLog.build(RVLLevel.Error, "WindVaneMTopSSRRequest").event("encodeAPIContext").append("msg", e.getMessage()).done();
                    }
                }
                map.put("api-context", aPICallRecords);
            }
        }
        this.mEventHandler = eventHandler;
        this.mUrl = str;
        this.mMethod = str2;
        this.mIsUCProxyReq = z;
        this.mHeaders = map;
        this.mUcHeaders = map2;
        this.mUploadFileMap = map3;
        this.mUploadDataMap = map4;
        this.mUploadFileTotalLen = j;
        this.mRequestType = i;
        this.mLoadType = i2;
        this.mSsrRequest = new SsrRequest.Builder().url(str).headers(map).method(str2).build();
    }

    public SsrRequest getSsrRequest() {
        return this.mSsrRequest;
    }

    public IRequest copyRequest(@NonNull INetwork iNetwork) {
        return iNetwork.formatRequest(this.mEventHandler, this.mUrl, this.mMethod, this.mIsUCProxyReq, this.mHeaders, this.mUcHeaders, this.mUploadFileMap, this.mUploadDataMap, this.mUploadFileTotalLen, this.mRequestType, this.mLoadType);
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public void setEventHandler(EventHandler eventHandler) {
        this.mEventHandler = eventHandler;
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
    public EventHandler getEventHandler() {
        return this.mEventHandler;
    }

    @Override // android.taobao.windvane.extra.p001uc.interfaces.IRequest
    public Map<String, String> getHeaders() {
        return this.mHeaders;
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
