package mtopsdk.network;

import android.content.Context;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MockResponse;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.Request;
import mtopsdk.network.domain.Response;
import mtopsdk.network.domain.ResponseBody;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractCallImpl implements Call, Ext {
    private static final String TAG = "mtopsdk.AbstractCallImpl";
    protected static AtomicBoolean flag = new AtomicBoolean(false);
    public static volatile boolean isDebugApk;
    public static volatile boolean isOpenMock;
    protected volatile boolean canceled;
    protected Future future;
    protected Context mContext;
    protected Request mRequest;
    protected String seqNo;

    public AbstractCallImpl(Request request, Context context) {
        this.mRequest = request;
        if (request != null) {
            this.seqNo = request.seqNo;
        }
        this.mContext = context;
        if (context == null || !flag.compareAndSet(false, true)) {
            return;
        }
        isDebugApk = MtopUtils.isApkDebug(this.mContext);
        isOpenMock = MtopUtils.isAppOpenMock(this.mContext);
        TBSdkLog.m86615i(TAG, this.seqNo, "isDebugApk=" + isDebugApk + ",isOpenMock=" + isOpenMock);
    }

    @Override // mtopsdk.network.Call
    public Request request() {
        return this.mRequest;
    }

    @Override // mtopsdk.network.Call
    public void cancel() {
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
            TBSdkLog.m86614i(TAG, "try to cancel call.");
        }
        this.canceled = true;
        Future future = this.future;
        if (future != null) {
            future.cancel(true);
        }
    }

    public MockResponse getMockResponse(String str) {
        MockResponse mockResponse;
        Exception e;
        JSONObject jSONObject;
        if (str == null) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[getMockResponse] apiName is null!");
            return null;
        }
        if (this.mContext == null) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[getMockResponse] mContext is null!");
            return null;
        }
        try {
            byte[] file = MtopUtils.readFile(this.mContext.getFilesDir().getCanonicalPath() + "/mock/deMock/" + str + ".json");
            if (file == null) {
                return null;
            }
            try {
                jSONObject = new JSONObject(new String(file));
                mockResponse = new MockResponse();
            } catch (Exception e2) {
                mockResponse = null;
                e = e2;
            }
            try {
                mockResponse.api = str;
                String strOptString = jSONObject.optString("mock_body");
                if (strOptString != null) {
                    mockResponse.byteData = strOptString.getBytes(SymbolExpUtil.CHARSET_UTF8);
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("response_header");
                if (jSONObjectOptJSONObject != null) {
                    mockResponse.headers = new HashMap();
                    Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObjectOptJSONObject.getString(next);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(string);
                        mockResponse.headers.put(next, arrayList);
                    }
                }
                String strOptString2 = jSONObject.optString("response_status");
                if (strOptString2 != null) {
                    mockResponse.statusCode = Integer.parseInt(strOptString2);
                }
            } catch (Exception e3) {
                e = e3;
                TBSdkLog.m86612e(TAG, this.seqNo, "[getMockData] get MockData error.api=" + str, e);
            }
            return mockResponse;
        } catch (IOException e4) {
            TBSdkLog.m86612e(TAG, this.seqNo, "[getMockResponse] parse ExternalFilesDir/mock/deMock/" + str + ".json filePath error.", e4);
            return null;
        }
    }

    public Response buildResponse(Request request, int i, String str, final Map<String, List<String>> map, final byte[] bArr, NetworkStats networkStats) {
        return new Response.Builder().request(request).code(i).message(str).headers(map).body(new ResponseBody() { // from class: mtopsdk.network.AbstractCallImpl.1
            @Override // mtopsdk.network.domain.ResponseBody
            public InputStream byteStream() {
                return null;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public String contentType() {
                return HeaderHandlerUtil.getSingleHeaderFieldByKey(map, "Content-Type");
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public long contentLength() throws IOException {
                if (bArr != null) {
                    return r0.length;
                }
                return 0L;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public byte[] getBytes() throws IOException {
                return bArr;
            }
        }).stat(networkStats).build();
    }
}
