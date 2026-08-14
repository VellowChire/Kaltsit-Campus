package mtopsdk.mtop.domain;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import java.io.Serializable;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.MtopStatistics;
import mtopsdk.network.StreamModeData;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class MtopResponse implements Serializable, IMTOPDataObject {
    private static final String SHARP = "::";
    private static final String TAG = "mtopsdk.MtopResponse";
    private static final long serialVersionUID = 1566423746968673499L;
    private String api;
    private byte[] bytedata;

    @Deprecated
    private byte[] data;
    private JSONObject dataJsonObject;
    private Map<String, List<String>> headerFields;
    public String mappingCode;
    public String mappingCodeSuffix;
    private MtopStatistics mtopStat;
    private com.alibaba.fastjson.JSONObject originJsonObject;
    private int responseCode;

    @Deprecated
    private String[] ret;
    private String retCode;
    private String retMsg;
    private StreamModeData streamModeData;
    private boolean supportStreamJson;

    /* JADX INFO: renamed from: v */
    private String f78461v;
    private volatile boolean bParsed = false;
    private volatile boolean allowParseJson = true;
    private ResponseSource responseSource = ResponseSource.NETWORK_REQUEST;

    public enum ResponseSource {
        FRESH_CACHE,
        EXPIRED_CACHE,
        NETWORK_REQUEST
    }

    public MtopResponse() {
    }

    public MtopResponse(String str, String str2) {
        this.retCode = str;
        this.retMsg = str2;
    }

    public MtopResponse(String str, String str2, String str3, String str4) {
        this.api = str;
        this.f78461v = str2;
        this.retCode = str3;
        this.retMsg = str4;
    }

    public String getRetCode() {
        return this.retCode;
    }

    public void setRetCode(String str) {
        this.retCode = str;
    }

    public String getMappingCode() {
        return this.mappingCode;
    }

    public String getRetMsg() {
        if (this.retMsg == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.retMsg;
    }

    public void setRetMsg(String str) {
        this.retMsg = str;
    }

    public String getApi() {
        if (this.api == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.api;
    }

    public void setApi(String str) {
        this.api = str;
    }

    public String getV() {
        if (this.f78461v == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.f78461v;
    }

    public void setV(String str) {
        this.f78461v = str;
    }

    @Deprecated
    public String[] getRet() {
        if (this.ret == null && !this.bParsed && this.allowParseJson) {
            parseJsonByte();
        }
        return this.ret;
    }

    @Deprecated
    public void setRet(String[] strArr) {
        this.ret = strArr;
    }

    @Deprecated
    public byte[] getData() {
        return this.data;
    }

    @Deprecated
    public void setData(byte[] bArr) {
        this.data = bArr;
    }

    public JSONObject getDataJsonObject() {
        if (this.dataJsonObject == null && !this.bParsed && this.allowParseJson && !this.supportStreamJson) {
            parseJsonByte();
        }
        return this.dataJsonObject;
    }

    public void setDataJsonObject(JSONObject jSONObject) {
        this.dataJsonObject = jSONObject;
    }

    public void setOriginFastJsonObject(com.alibaba.fastjson.JSONObject jSONObject) {
        this.originJsonObject = jSONObject;
    }

    public com.alibaba.fastjson.JSONObject getOriginFastJsonObject() {
        if (!this.supportStreamJson) {
            return null;
        }
        if (this.originJsonObject == null) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.originJsonObject = JSON.parseObject(new String(this.bytedata));
                TBSdkLog.m86611e(TAG, this.mtopStat.seqNo, "[getOriginFastJsonObject] parse json cost=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th) {
                TBSdkLog.m86612e(TAG, this.mtopStat.seqNo, "[getOriginFastJsonObject] parse json error.", th);
            }
        }
        return this.originJsonObject;
    }

    public byte[] getBytedata() {
        return this.bytedata;
    }

    public void setBytedata(byte[] bArr) {
        this.bytedata = bArr;
    }

    public Map<String, List<String>> getHeaderFields() {
        return this.headerFields;
    }

    public void setHeaderFields(Map<String, List<String>> map) {
        this.headerFields = map;
    }

    public int getResponseCode() {
        return this.responseCode;
    }

    public void setResponseCode(int i) {
        this.responseCode = i;
    }

    public MtopStatistics getMtopStat() {
        return this.mtopStat;
    }

    public void setMtopStat(MtopStatistics mtopStatistics) {
        this.mtopStat = mtopStatistics;
    }

    public void setStreamModeData(StreamModeData streamModeData) {
        this.streamModeData = streamModeData;
    }

    public StreamModeData getStreamModeData() {
        return this.streamModeData;
    }

    /* JADX WARN: Finally extract failed */
    public void parseJsonByte() {
        String[] strArrSplit;
        com.alibaba.fastjson.JSONObject jSONObject;
        String[] strArrSplit2;
        if (this.bParsed) {
            return;
        }
        synchronized (this) {
            try {
            } catch (Throwable th) {
                throw th;
            }
            if (this.bParsed) {
                return;
            }
            if (this.supportStreamJson && (jSONObject = this.originJsonObject) != null) {
                try {
                    if (this.api == null) {
                        this.api = jSONObject.getString("api");
                    }
                    if (this.f78461v == null) {
                        this.f78461v = this.originJsonObject.getString("v");
                    }
                    JSONArray jSONArray = this.originJsonObject.getJSONArray("ret");
                    int size = jSONArray.size();
                    this.ret = new String[size];
                    for (int i = 0; i < size; i++) {
                        this.ret[i] = jSONArray.getString(i);
                    }
                    if (size > 0) {
                        String str = this.ret[0];
                        if (StringUtils.isNotBlank(str) && (strArrSplit2 = str.split(SHARP)) != null && strArrSplit2.length > 1) {
                            if (StringUtils.isBlank(this.retCode)) {
                                this.retCode = strArrSplit2[0];
                            }
                            if (StringUtils.isBlank(this.retMsg)) {
                                this.retMsg = strArrSplit2[1];
                            }
                        }
                    }
                } finally {
                    try {
                    } catch (Throwable th2) {
                    }
                }
                this.bParsed = true;
                return;
            }
            byte[] bArr = this.bytedata;
            if (bArr == null || bArr.length == 0) {
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86610e(TAG, "[parseJsonByte]MtopResponse bytedata is blank,api=" + this.api + ",v=" + this.f78461v);
                }
                if (StringUtils.isBlank(this.retCode)) {
                    this.retCode = ErrorConstant.ERRCODE_JSONDATA_BLANK;
                }
                if (StringUtils.isBlank(this.retMsg)) {
                    this.retMsg = ErrorConstant.ERRMSG_JSONDATA_BLANK;
                }
                this.bParsed = true;
                return;
            }
            try {
                String str2 = new String(bArr);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                    TBSdkLog.m86607d(TAG, "[parseJsonByte]MtopResponse bytedata : " + str2);
                }
                JSONObject jSONObject2 = new JSONObject(str2);
                if (this.api == null) {
                    this.api = jSONObject2.getString("api");
                }
                if (this.f78461v == null) {
                    this.f78461v = jSONObject2.getString("v");
                }
                org.json.JSONArray jSONArray2 = jSONObject2.getJSONArray("ret");
                int length = jSONArray2.length();
                this.ret = new String[length];
                for (int i2 = 0; i2 < length; i2++) {
                    this.ret[i2] = jSONArray2.getString(i2);
                }
                if (length > 0) {
                    String str3 = this.ret[0];
                    if (StringUtils.isNotBlank(str3) && (strArrSplit = str3.split(SHARP)) != null && strArrSplit.length > 1) {
                        if (StringUtils.isBlank(this.retCode)) {
                            this.retCode = strArrSplit[0];
                        }
                        if (StringUtils.isBlank(this.retMsg)) {
                            this.retMsg = strArrSplit[1];
                        }
                    }
                }
                this.dataJsonObject = jSONObject2.optJSONObject("data");
            } catch (Throwable th3) {
                try {
                    MtopStatistics mtopStatistics = this.mtopStat;
                    TBSdkLog.m86619w(TAG, mtopStatistics != null ? mtopStatistics.seqNo : null, "[parseJsonByte] parse bytedata error ,api=" + this.api + ",v=" + this.f78461v, th3);
                    if (StringUtils.isBlank(this.retCode)) {
                        this.retCode = ErrorConstant.ERRCODE_JSONDATA_PARSE_ERROR;
                    }
                    if (StringUtils.isBlank(this.retMsg)) {
                        this.retMsg = ErrorConstant.ERRMSG_JSONDATA_PARSE_ERROR;
                    }
                } catch (Throwable th4) {
                    this.bParsed = true;
                    throw th4;
                }
            }
            this.bParsed = true;
            return;
            throw th;
        }
    }

    public void setSource(ResponseSource responseSource) {
        this.responseSource = responseSource;
    }

    public ResponseSource getSource() {
        return this.responseSource;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        try {
            sb.append("MtopResponse[ api=");
            sb.append(this.api);
            sb.append(",v=");
            sb.append(this.f78461v);
            sb.append(",retCode=");
            sb.append(this.retCode);
            sb.append(",retMsg=");
            sb.append(this.retMsg);
            sb.append(",mappingCode=");
            sb.append(this.mappingCode);
            sb.append(",mappingCodeSuffix=");
            sb.append(this.mappingCodeSuffix);
            sb.append(",ret=");
            sb.append(Arrays.toString(this.ret));
            sb.append(",data=");
            sb.append(this.dataJsonObject);
            sb.append(",responseCode=");
            sb.append(this.responseCode);
            sb.append(",headerFields=");
            sb.append(this.headerFields);
            sb.append(",bytedata=");
            byte[] bArr = this.bytedata;
            sb.append(bArr == null ? null : new String(bArr));
            sb.append("]");
            return sb.toString();
        } catch (Throwable th) {
            th.printStackTrace();
            return super.toString();
        }
    }

    public String getResponseLog() {
        StringBuilder sb = new StringBuilder(128);
        try {
            sb.append("MtopResponse[ api=");
            sb.append(this.api);
            sb.append(",v=");
            sb.append(this.f78461v);
            sb.append(",retCode=");
            sb.append(this.retCode);
            sb.append(",retMsg=");
            sb.append(this.retMsg);
            sb.append(",mappingCode=");
            sb.append(this.mappingCode);
            sb.append(",mappingCodeSuffix=");
            sb.append(this.mappingCodeSuffix);
            sb.append(",ret=");
            sb.append(Arrays.toString(this.ret));
            sb.append(",responseCode=");
            sb.append(this.responseCode);
            sb.append(",headerFields=");
            sb.append(this.headerFields);
            sb.append("]");
            return sb.toString();
        } catch (Throwable unused) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86610e(TAG, "[getResponseLog]MtopResponse get log error, api=" + this.api + ",v=" + this.f78461v);
            }
            return super.toString();
        }
    }

    public String getFullKey() {
        if (StringUtils.isBlank(this.api) || StringUtils.isBlank(this.f78461v)) {
            return null;
        }
        return StringUtils.concatStr2LowerCase(this.api, this.f78461v);
    }

    public boolean isApiSuccess() {
        return ErrorConstant.isSuccess(getRetCode()) && getBytedata() != null;
    }

    public boolean isExpiredRequest() {
        return ErrorConstant.isExpiredRequest(getRetCode());
    }

    @Deprecated
    public boolean isSystemError() {
        return ErrorConstant.isSystemError(getRetCode());
    }

    public boolean isNetworkError() {
        return ErrorConstant.isNetworkError(getRetCode());
    }

    public boolean isNoNetwork() {
        return ErrorConstant.isNoNetwork(getRetCode());
    }

    public boolean isSessionInvalid() {
        return ErrorConstant.isSessionInvalid(getRetCode());
    }

    public boolean isUnitProtect() {
        return ErrorConstant.isUnitProtect(getRetCode());
    }

    @Deprecated
    public boolean isIllegelSign() {
        return ErrorConstant.isIllegelSign(getRetCode());
    }

    public boolean is41XResult() {
        return ErrorConstant.is41XResult(getRetCode());
    }

    public boolean isApiLockedResult() {
        return 420 == this.responseCode || ErrorConstant.isApiLockedResult(getRetCode());
    }

    public boolean isApiLockedAndRequestQueued() {
        return 420 == this.responseCode && ErrorConstant.ERRCODE_FAIL_SYS_REQUEST_QUEUED.equalsIgnoreCase(getRetCode());
    }

    public boolean isMtopSdkError() {
        return ErrorConstant.isMtopSdkError(getRetCode());
    }

    public boolean isMtopServerError() {
        return ErrorConstant.isMtopServerError(getRetCode());
    }

    public void setAllowParseJson(boolean z) {
        this.allowParseJson = z;
    }

    public void setSupportStreamJson(boolean z) {
        this.supportStreamJson = z;
    }

    public String getFalcoId() {
        MtopStatistics mtopStatistics = this.mtopStat;
        return mtopStatistics != null ? mtopStatistics.falcoId : "";
    }
}
