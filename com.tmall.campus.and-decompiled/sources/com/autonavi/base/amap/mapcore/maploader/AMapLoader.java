package com.autonavi.base.amap.mapcore.maploader;

import android.content.Context;
import android.text.TextUtils;
import com.amap.api.col.p0933l.AbstractC3887db;
import com.amap.api.col.p0933l.C3905du;
import com.amap.api.col.p0933l.C3908dx;
import com.amap.api.col.p0933l.C3909dy;
import com.amap.api.col.p0933l.C3910dz;
import com.amap.api.col.p0933l.C3945fg;
import com.amap.api.col.p0933l.C3947fi;
import com.amap.api.col.p0933l.C3953fo;
import com.amap.api.col.p0933l.C3956fr;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.col.p0933l.C4014hv;
import com.amap.api.maps.MapsInitializer;
import com.autonavi.base.p230ae.gmap.GLMapEngine;
import com.kwad.sdk.api.core.RequestParamsUtils;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.Hashtable;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.xstate.util.XStateConstants;

/* JADX INFO: loaded from: classes2.dex */
public class AMapLoader implements C4014hv.a {
    private static final int GET_METHOD = 0;
    private static final String NETWORK_RESPONSE_CODE_STRING = "网络异常状态码：";
    private C4014hv downloadManager;
    ADataRequestParam mDataRequestParam;
    private int mEngineID;
    GLMapEngine mGLMapEngine;
    private volatile boolean isCanceled = false;
    private long requestMapDataTimestamp = 0;
    private long requestMapDataPackageSize = 0;
    private boolean mRequestCancel = false;

    public static class ADataRequestParam {
        public byte[] enCodeString;
        public long handler;
        public int nCompress;
        public int nRequestType;
        public String requestBaseUrl;
        public String requestUrl;
    }

    public static class AMapGridDownloadRequest extends AbstractC3887db {
        private final Context mContext;
        private byte[] postEntityBytes;
        private String sUrl;
        private String userAgent;

        @Override // com.amap.api.col.p0933l.AbstractC3887db, com.amap.api.col.p0933l.AbstractC4020ia
        public Map<String, String> getParams() {
            return null;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public boolean isSupportIPV6() {
            return true;
        }

        public AMapGridDownloadRequest(Context context, String str, String str2) {
            this.mContext = context;
            this.sUrl = str;
            this.userAgent = str2;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public Map<String, String> getRequestHead() {
            C3956fr c3956frM3941a = C3908dx.m3941a();
            String strM4507b = c3956frM3941a != null ? c3956frM3941a.m4507b() : null;
            String strM4293f = C3945fg.m4293f(this.mContext);
            try {
                strM4293f = URLEncoder.encode(strM4293f, "UTF-8");
            } catch (Throwable unused) {
            }
            Hashtable hashtable = new Hashtable(16);
            hashtable.put(RequestParamsUtils.USER_AGENT_KEY, this.userAgent);
            hashtable.put("platinfo", String.format(Locale.US, "platform=Android&sdkversion=%s&product=%s", strM4507b, "3dmap"));
            hashtable.put("x-INFO", C3947fi.m4360a(this.mContext));
            hashtable.put("key", strM4293f);
            hashtable.put("logversion", XStateConstants.VALUE_SSR_PV);
            return hashtable;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public String getURL() {
            return this.sUrl;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public String getIPV6URL() {
            return C3908dx.m3947a(getURL());
        }

        public void setPostEntityBytes(byte[] bArr) {
            this.postEntityBytes = bArr;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public byte[] getEntityBytes() {
            return this.postEntityBytes;
        }
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public void onDownload(byte[] bArr, long j) {
        GLMapEngine gLMapEngine;
        ADataRequestParam aDataRequestParam;
        if (bArr == null || (gLMapEngine = this.mGLMapEngine) == null || (aDataRequestParam = this.mDataRequestParam) == null) {
            return;
        }
        gLMapEngine.receiveNetData(this.mEngineID, aDataRequestParam.handler, bArr, bArr.length);
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public void onStop() {
        ADataRequestParam aDataRequestParam;
        GLMapEngine gLMapEngine = this.mGLMapEngine;
        if (gLMapEngine != null && (aDataRequestParam = this.mDataRequestParam) != null) {
            gLMapEngine.netStop(this.mEngineID, aDataRequestParam.handler, -1);
        }
        staticNetworkPerformance();
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public void onFinish() {
        ADataRequestParam aDataRequestParam;
        GLMapEngine gLMapEngine = this.mGLMapEngine;
        if (gLMapEngine != null && (aDataRequestParam = this.mDataRequestParam) != null) {
            gLMapEngine.finishDownLoad(this.mEngineID, aDataRequestParam.handler);
        }
        staticNetworkPerformance();
    }

    @Override // com.amap.api.col.p0933l.C4014hv.a
    public void onException(Throwable th) {
        GLMapEngine gLMapEngine;
        ADataRequestParam aDataRequestParam;
        ADataRequestParam aDataRequestParam2;
        int iIndexOf;
        int i = -1;
        try {
            String str = new String(th.getMessage().getBytes("UTF-8"), "UTF-8");
            if (!TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(NETWORK_RESPONSE_CODE_STRING)) != -1) {
                i = Integer.parseInt(str.substring(iIndexOf + 8));
            }
            int i2 = i;
            GLMapEngine gLMapEngine2 = this.mGLMapEngine;
            if (gLMapEngine2 != null && (aDataRequestParam2 = this.mDataRequestParam) != null) {
                gLMapEngine2.netError(this.mEngineID, aDataRequestParam2.handler, -1, i2);
            }
            gLMapEngine = this.mGLMapEngine;
        } catch (Throwable unused) {
            GLMapEngine gLMapEngine3 = this.mGLMapEngine;
            if (gLMapEngine3 != null && (aDataRequestParam = this.mDataRequestParam) != null) {
                gLMapEngine3.netError(this.mEngineID, aDataRequestParam.handler, -1, -1);
            }
            gLMapEngine = this.mGLMapEngine;
            if (gLMapEngine != null) {
            }
        }
        if (gLMapEngine != null) {
            C3905du.m3900a(gLMapEngine.getContext(), this.mGLMapEngine.hashCode(), !this.mGLMapEngine.isNetworkConnected() ? 1 : 0, getNetworkFailedReason(th.getMessage()));
        }
        C3987gv.m4789b(th, "AMapLoader", "download onException");
        C3910dz.m3995b(C3909dy.f6332e, "map loader exception " + th.getMessage());
    }

    public AMapLoader(int i, GLMapEngine gLMapEngine, ADataRequestParam aDataRequestParam) {
        this.mEngineID = 0;
        this.mDataRequestParam = aDataRequestParam;
        this.mEngineID = i;
        this.mGLMapEngine = gLMapEngine;
    }

    public void doRequest() {
        if (C3953fo.m4472a(this.mGLMapEngine.getContext(), C3908dx.m3941a()).f6884a == C3953fo.c.SuccessCode && !this.mRequestCancel) {
            ADataRequestParam aDataRequestParam = this.mDataRequestParam;
            String str = aDataRequestParam.requestBaseUrl;
            String str2 = aDataRequestParam.requestUrl;
            if (!str.endsWith("?")) {
                str = str + "?";
            }
            String requestParams = getRequestParams(str2.replaceAll(";", getEncodeRequestParams(";").toString()), str != null && str.contains("http://m5.amap.com/"), this.mDataRequestParam.nRequestType);
            StringBuffer stringBuffer = new StringBuffer();
            if (this.mDataRequestParam.nRequestType == 0) {
                stringBuffer.append(requestParams);
                stringBuffer.append("&csid=" + UUID.randomUUID().toString());
            } else {
                stringBuffer.append("csid=" + UUID.randomUUID().toString());
            }
            try {
                AMapGridDownloadRequest aMapGridDownloadRequest = new AMapGridDownloadRequest(this.mGLMapEngine.getContext(), str + generateQueryString(this.mGLMapEngine.getContext(), stringBuffer.toString()), this.mGLMapEngine.getUserAgent());
                aMapGridDownloadRequest.setConnectionTimeout(30000);
                aMapGridDownloadRequest.setSoTimeout(30000);
                if (this.mDataRequestParam.nRequestType != 0) {
                    aMapGridDownloadRequest.setPostEntityBytes(requestParams.getBytes("UTF-8"));
                }
                this.requestMapDataTimestamp = System.currentTimeMillis();
                this.requestMapDataPackageSize = aMapGridDownloadRequest.getEntityBytes() == null ? 0L : aMapGridDownloadRequest.getEntityBytes().length;
                C4014hv c4014hv = new C4014hv(aMapGridDownloadRequest, 0L, -1L, MapsInitializer.getProtocol() == 2);
                this.downloadManager = c4014hv;
                c4014hv.m4983a(this);
            } catch (Throwable th) {
                try {
                    onException(th);
                } finally {
                    doCancel();
                }
            }
        }
    }

    public void doCancel() {
        this.mRequestCancel = true;
        if (this.downloadManager == null || this.isCanceled) {
            return;
        }
        synchronized (this.downloadManager) {
            try {
                this.isCanceled = true;
                this.downloadManager.m4982a();
                this.mGLMapEngine.setMapLoaderToTask(this.mEngineID, this.mDataRequestParam.handler, null);
            } finally {
            }
        }
    }

    public void doCancelAndNotify() {
        doCancel();
        onCancel();
    }

    private void onCancel() {
        ADataRequestParam aDataRequestParam;
        GLMapEngine gLMapEngine = this.mGLMapEngine;
        if (gLMapEngine == null || (aDataRequestParam = this.mDataRequestParam) == null) {
            return;
        }
        gLMapEngine.netCancel(this.mEngineID, aDataRequestParam.handler, -1);
    }

    private String getEncodeRequestParams(String str) {
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        }
    }

    public String getRequestParams(String str, boolean z, int i) {
        StringBuffer stringBuffer = new StringBuffer(str);
        if (z) {
            stringBuffer.append("&channel=amap7&div=GNaviMap");
        } else {
            stringBuffer.append("&channel=amapapi");
            stringBuffer.append("&div=GNaviMap");
        }
        return stringBuffer.toString();
    }

    private String generateQueryString(Context context, String str) {
        StringBuffer stringBuffer = new StringBuffer(str);
        String strM4293f = C3945fg.m4293f(this.mGLMapEngine.getContext());
        try {
            strM4293f = URLEncoder.encode(strM4293f, "UTF-8");
        } catch (Throwable unused) {
        }
        stringBuffer.append("&key=");
        stringBuffer.append(strM4293f);
        String strSortReEncoderParams = sortReEncoderParams(stringBuffer.toString());
        String strM4359a = C3947fi.m4359a();
        stringBuffer.append("&ts=".concat(String.valueOf(strM4359a)));
        stringBuffer.append("&scode=" + C3947fi.m4361a(context, strM4359a, strSortReEncoderParams));
        stringBuffer.append("&dip=16300");
        return stringBuffer.toString();
    }

    private String sortReEncoderParams(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(strReEncoder(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        return string.length() > 1 ? (String) string.subSequence(0, string.length() - 1) : str;
    }

    private String strReEncoder(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, SymbolExpUtil.CHARSET_UTF8);
        } catch (UnsupportedEncodingException e) {
            C3987gv.m4789b(e, "AbstractProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            C3987gv.m4789b(e2, "AbstractProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    private String getNetworkFailedReason(String str) {
        return !this.mGLMapEngine.isNetworkConnected() ? "无网络" : str;
    }

    private void staticNetworkPerformance() {
        GLMapEngine gLMapEngine = this.mGLMapEngine;
        if (gLMapEngine != null) {
            C3905du.m3901a(gLMapEngine.getContext(), this.mGLMapEngine.hashCode(), System.currentTimeMillis() - this.requestMapDataTimestamp, this.requestMapDataPackageSize);
        }
    }
}
