package com.taobao.orange.sync;

import android.text.TextUtils;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OConstant;
import com.taobao.orange.impl.HmacSign;
import com.taobao.orange.impl.HurlNetConnection;
import com.taobao.orange.impl.TBGuardSign;
import com.taobao.orange.impl.TBNetConnection;
import com.taobao.orange.inner.INetConnection;
import com.taobao.orange.inner.ISign;
import com.taobao.orange.util.MD5Util;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes6.dex */
public abstract class BaseAuthRequest<T> extends BaseRequest<T> {
    public long mCurTimestamp;
    public String mHost;
    public boolean mIsAckReq;
    public String mMD5;
    public long mRealCurTimestamp;
    public String mReqNo;
    public String mReqType;
    public ISign mSign;

    public abstract Map<String, String> getReqParams();

    public abstract String getReqPostBody();

    public abstract T parseResContent(String str);

    public BaseAuthRequest(String str, boolean z, String str2) {
        this.mMD5 = str;
        this.mIsAckReq = z;
        this.mHost = z ? GlobalOrange.ackHost : GlobalOrange.dcHost;
        this.mReqType = str2;
        updateReqTimestamp();
        if (TextUtils.isEmpty(GlobalOrange.appSecret)) {
            this.mSign = new TBGuardSign();
        } else {
            this.mSign = new HmacSign();
        }
    }

    public final void updateReqTimestamp() {
        this.mRealCurTimestamp = System.currentTimeMillis() / 1000;
        this.mCurTimestamp = (System.currentTimeMillis() / 1000) + GlobalOrange.reqTimestampOffset;
        this.mReqNo = GlobalOrange.deviceId + "_" + this.mCurTimestamp;
    }

    @Override // com.taobao.orange.sync.BaseRequest
    public T syncRequest() {
        String response;
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("AuthRequest", "syncRequest start", "isAckReq", Boolean.valueOf(this.mIsAckReq), "reqType", this.mReqType);
        }
        if (TextUtils.isEmpty(GlobalOrange.deviceId)) {
            this.code = -6;
            this.message = "utdid is null";
            OLog.m78562e("AuthRequest", "syncRequest fail", "code", -6, "message", this.message);
            return null;
        }
        try {
            INetConnection iNetConnectionNewInstance = GlobalOrange.netConnection.newInstance();
            if (iNetConnectionNewInstance instanceof HurlNetConnection) {
                List<String> listRandomListFromSet = OrangeUtils.randomListFromSet(this.mIsAckReq ? GlobalOrange.ackVips : GlobalOrange.dcVips);
                listRandomListFromSet.add(0, this.mHost);
                for (String str : listRandomListFromSet) {
                    try {
                        formatNetConnection(iNetConnectionNewInstance, formateReqUrl(str, this.mReqType));
                        int responseCode = iNetConnectionNewInstance.getResponseCode();
                        this.code = responseCode;
                        if (responseCode == 200) {
                            checkResposeHeads(iNetConnectionNewInstance.getHeadFields());
                            response = iNetConnectionNewInstance.getResponse();
                            break;
                        }
                        this.httpCode = responseCode;
                    } catch (Throwable th) {
                        try {
                            if (OLog.isPrintLog(3)) {
                                OLog.m78565w("AuthRequest", "syncRequest fail", th, "host", str);
                            }
                        } finally {
                            iNetConnectionNewInstance.disconnect();
                        }
                    }
                }
                response = null;
            } else {
                try {
                    formatNetConnection(iNetConnectionNewInstance, formateReqUrl(this.mHost, this.mReqType));
                    int responseCode2 = iNetConnectionNewInstance.getResponseCode();
                    this.code = responseCode2;
                    if (responseCode2 == 200) {
                        checkResposeHeads(iNetConnectionNewInstance.getHeadFields());
                        response = iNetConnectionNewInstance.getResponse();
                    } else {
                        response = null;
                    }
                } catch (Throwable th2) {
                    try {
                        if (OLog.isPrintLog(3)) {
                            OLog.m78565w("AuthRequest", "syncRequest fail", th2, "host", this.mHost);
                        }
                        this.message = th2.getMessage();
                        response = null;
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
            }
            if (this.mIsAckReq) {
                return null;
            }
            if (TextUtils.isEmpty(response)) {
                this.code = -2;
                this.message = "content is empty";
                OLog.m78562e("AuthRequest", "syncRequest fail", "code", -2, "message", this.message);
                return null;
            }
            if (!TextUtils.isEmpty(this.mMD5) && !this.mMD5.equals(MD5Util.md5(response))) {
                this.code = -3;
                this.message = "content is broken";
                OLog.m78562e("AuthRequest", "syncRequest fail", "code", -3, "message", this.message);
                return null;
            }
            try {
                return parseResContent(response);
            } catch (Throwable th4) {
                this.code = -4;
                this.message = th4.getMessage();
                OLog.m78561e("AuthRequest", "syncRequest fail", th4, new Object[0]);
                return null;
            }
        } catch (Throwable th5) {
            OLog.m78561e("AuthRequest", "syncRequest", th5, new Object[0]);
            this.message = th5.getMessage();
            return null;
        }
    }

    public final void checkResposeHeads(Map<String, List<String>> map) {
        if (map == null || map.isEmpty() || !"10002".equals(OrangeUtils.getDecodeValue(map.get("o-code").get(0)))) {
            return;
        }
        OLog.m78566w("AuthRequest", "checkResposeHeads", "expired, correct timestamp");
        long j = OrangeUtils.parseLong(OrangeUtils.getDecodeValue(map.get("o-server-timestamp").get(0)));
        if (j != 0) {
            long j2 = this.mRealCurTimestamp;
            if (j2 != 0) {
                long j3 = j - j2;
                OLog.m78566w("AuthRequest", "checkResposeHeads update global", "reqTimestampOffset(s)", Long.valueOf(j3), "server", Long.valueOf(j), "client", Long.valueOf(this.mCurTimestamp), "relClient", Long.valueOf(this.mRealCurTimestamp));
                GlobalOrange.reqTimestampOffset = j3;
                updateReqTimestamp();
            }
        }
    }

    public final String formateReqUrl(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        StringBuilder sb = new StringBuilder(GlobalOrange.env == OConstant.ENV.ONLINE ? "https" : "http");
        sb.append("://");
        sb.append(str);
        if (!TextUtils.isEmpty(str2)) {
            sb.append(str2);
        }
        return sb.toString();
    }

    public final void formatNetConnection(INetConnection iNetConnection, String str) throws Throwable {
        String encodeValue = OrangeUtils.getEncodeValue(GlobalOrange.appKey);
        String encodeValue2 = OrangeUtils.getEncodeValue(GlobalOrange.appVersion);
        String encodeValue3 = OrangeUtils.getEncodeValue(GlobalOrange.deviceId);
        String reqPostBody = getReqPostBody();
        String encodeValue4 = OrangeUtils.getEncodeValue(getSignInfoHeader(reqPostBody));
        if (TextUtils.isEmpty(encodeValue) || TextUtils.isEmpty(encodeValue3) || TextUtils.isEmpty(encodeValue2) || TextUtils.isEmpty(encodeValue4)) {
            OLog.m78562e("AuthRequest", "getRequestImpl error", "signInfo", encodeValue4, "appKey", encodeValue, "appVersion", encodeValue2, "deviceId", encodeValue3);
            return;
        }
        iNetConnection.setParams(getReqParams());
        iNetConnection.openConnection(str);
        if (this.mIsAckReq) {
            iNetConnection.addHeader("o-request-unique", OrangeUtils.getEncodeValue(this.mReqNo));
        }
        iNetConnection.addHeader("o-timestamp", OrangeUtils.getEncodeValue(String.valueOf(this.mCurTimestamp)));
        iNetConnection.addHeader("o-sign-version", OrangeUtils.getEncodeValue("1.0"));
        iNetConnection.addHeader("o-sdk-version", OrangeUtils.getEncodeValue("1.6.11"));
        iNetConnection.addHeader("o-app-key", encodeValue);
        iNetConnection.addHeader("o-app-version", encodeValue2);
        iNetConnection.addHeader("o-device-id", encodeValue3);
        iNetConnection.addHeader("o-sign", encodeValue4);
        if (iNetConnection instanceof TBNetConnection) {
            iNetConnection.addHeader(HttpHeaderConstant.F_REFER, "orange");
        }
        String str2 = GlobalOrange.userId;
        if (!TextUtils.isEmpty(str2)) {
            iNetConnection.addHeader("o-user-info", str2);
        }
        iNetConnection.addHeader("host", OrangeUtils.getEncodeValue(this.mHost));
        if (!TextUtils.isEmpty(reqPostBody)) {
            iNetConnection.setMethod("POST");
            iNetConnection.setBody(reqPostBody.getBytes());
        } else {
            iNetConnection.setMethod("GET");
        }
        iNetConnection.connect();
    }

    public final String getSignInfoHeader(String str) {
        StringBuilder sb = new StringBuilder(this.mReqType);
        sb.append("&");
        sb.append(GlobalOrange.appKey);
        sb.append("&");
        sb.append(GlobalOrange.appVersion);
        sb.append("&");
        sb.append(GlobalOrange.deviceId);
        sb.append("&");
        sb.append(this.mCurTimestamp);
        if (this.mIsAckReq) {
            sb.append("&");
            sb.append(this.mReqNo);
            if (!TextUtils.isEmpty(str)) {
                sb.append("&");
                sb.append(str);
            }
        }
        return this.mSign.sign(GlobalOrange.context, GlobalOrange.appKey, GlobalOrange.appSecret, sb.toString(), GlobalOrange.authCode);
    }
}
