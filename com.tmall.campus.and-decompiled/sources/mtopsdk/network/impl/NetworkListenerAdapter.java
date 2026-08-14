package mtopsdk.network.impl;

import android.os.RemoteException;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$InputStreamListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.aidl.ParcelableInputStream;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.streamjson.JSONStreamReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.BaseOutDo;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.network.NetworkCallbackAdapter;
import mtopsdk.mtop.util.JsonUtil;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.network.Call;
import mtopsdk.network.NetworkCallback;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.Response;
import mtopsdk.network.domain.ResponseBody;
import mtopsdk.network.util.ANetworkConverter;
import mtopsdk.network.util.NetworkUtils;

/* JADX INFO: loaded from: classes8.dex */
public class NetworkListenerAdapter implements NetworkCallBack$ResponseCodeListener, NetworkCallBack$InputStreamListener, NetworkCallBack$FinishListener {
    private static final String TAG = "mtopsdk.NetworkListenerAdapter";
    Call call;
    Map<String, List<String>> headers;
    NetworkCallback networkCallback;
    final String seqNo;
    int statusCode;
    private boolean streamJsonEnable;
    private volatile boolean isStreamReceived = false;
    NetworkEvent$FinishEvent finishEvent = null;
    boolean isNeedCallFinish = false;
    ByteArrayOutputStream bos = null;
    private JSONStreamReader.StreamChain streamChain = null;
    private JSONStreamReader.StreamObjectChain<BaseOutDo> streamObjectChain = null;
    private long streamParseTime = -1;
    private long streamParseSize = -1;
    private boolean streamParseException = false;
    int resLength = 0;

    public NetworkListenerAdapter(Call call, NetworkCallback networkCallback, String str) {
        boolean z = false;
        this.streamJsonEnable = false;
        this.call = call;
        this.networkCallback = networkCallback;
        this.seqNo = str;
        if (SwitchConfig.getInstance().isStreamJsonEnable() && call.request().supportStreamJson) {
            z = true;
        }
        this.streamJsonEnable = z;
        if (!z || call.request().clazz == null) {
            return;
        }
        this.streamJsonEnable = SwitchConfig.getInstance().isStreamJsonParseObjectEnable();
    }

    @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
    public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        this.statusCode = i;
        this.headers = map;
        try {
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(map, HttpHeaderConstant.CONTENT_LENGTH);
            if (StringUtils.isBlank(singleHeaderFieldByKey)) {
                singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(this.headers, HttpHeaderConstant.X_BIN_LENGTH);
            }
            if (StringUtils.isNotBlank(singleHeaderFieldByKey)) {
                this.resLength = Integer.parseInt(singleHeaderFieldByKey);
            }
        } catch (Exception unused) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[onResponseCode]parse Response HeaderField ContentLength error ");
        }
        NetworkCallback networkCallback = this.networkCallback;
        if (!(networkCallback instanceof NetworkCallbackAdapter)) {
            return false;
        }
        ((NetworkCallbackAdapter) networkCallback).onHeader();
        return false;
    }

    @Override // anetwork.channel.NetworkCallBack$FinishListener
    public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
        synchronized (this) {
            try {
                this.finishEvent = networkEvent$FinishEvent;
                if (this.isNeedCallFinish || !this.isStreamReceived) {
                    callFinish(networkEvent$FinishEvent, obj);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // anetwork.channel.NetworkCallBack$InputStreamListener
    public void onInputStreamGet(final ParcelableInputStream parcelableInputStream, final Object obj) {
        this.isStreamReceived = true;
        MtopSDKThreadPoolExecutorFactory.submitRequestTask(new Runnable() { // from class: mtopsdk.network.impl.NetworkListenerAdapter.1
            /* JADX WARN: Removed duplicated region for block: B:64:0x00d8 A[EXC_TOP_SPLITTER, PHI: r0
  0x00d8: PHI (r0v4 anetwork.channel.aidl.ParcelableInputStream) = (r0v2 anetwork.channel.aidl.ParcelableInputStream), (r0v17 anetwork.channel.aidl.ParcelableInputStream) binds: [B:42:0x00f5, B:37:0x00d6] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                ParcelableInputStream parcelableInputStream2;
                try {
                    try {
                        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                            TBSdkLog.m86608d(NetworkListenerAdapter.TAG, NetworkListenerAdapter.this.seqNo, "[onInputStreamGet]start to read input stream");
                        }
                        NetworkListenerAdapter.this.bos = new ByteArrayOutputStream(parcelableInputStream.length() > 0 ? parcelableInputStream.length() : NetworkListenerAdapter.this.resLength);
                        byte[] bArr = new byte[4096];
                        if (NetworkListenerAdapter.this.streamJsonEnable) {
                            if (NetworkListenerAdapter.this.call.request().clazz == null || NetworkListenerAdapter.this.streamObjectChain != null) {
                                if (NetworkListenerAdapter.this.streamChain == null) {
                                    NetworkListenerAdapter.this.streamChain = JSONStreamReader.createParseChain();
                                }
                            } else {
                                NetworkListenerAdapter networkListenerAdapter = NetworkListenerAdapter.this;
                                networkListenerAdapter.streamObjectChain = JSONStreamReader.createParseObjectChain(networkListenerAdapter.call.request().clazz);
                            }
                        }
                        while (true) {
                            int i = parcelableInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                                TBSdkLog.m86608d(NetworkListenerAdapter.TAG, NetworkListenerAdapter.this.seqNo, "[onInputStreamGet]data chunk content: " + new String(bArr, 0, i));
                            }
                            if (NetworkListenerAdapter.this.streamObjectChain != null) {
                                NetworkListenerAdapter.this.streamObjectChain.append(bArr, 0, i);
                            }
                            if (NetworkListenerAdapter.this.streamChain != null) {
                                NetworkListenerAdapter.this.streamChain.append(bArr, 0, i);
                            }
                            NetworkListenerAdapter.this.bos.write(bArr, 0, i);
                        }
                        parcelableInputStream2 = parcelableInputStream;
                    } catch (Throwable th) {
                        ParcelableInputStream parcelableInputStream3 = parcelableInputStream;
                        if (parcelableInputStream3 != null) {
                            try {
                                parcelableInputStream3.close();
                            } catch (Exception unused) {
                            }
                        }
                        NetworkUtils.closeQuietly(NetworkListenerAdapter.this.bos);
                        throw th;
                    }
                } catch (Exception e) {
                    TBSdkLog.m86612e(NetworkListenerAdapter.TAG, NetworkListenerAdapter.this.seqNo, "[onInputStreamGet]Read data from inputstream failed.", e);
                    NetworkListenerAdapter.this.bos = null;
                    parcelableInputStream2 = parcelableInputStream;
                    if (parcelableInputStream2 != null) {
                    }
                }
                if (parcelableInputStream2 != null) {
                    try {
                        parcelableInputStream2.close();
                    } catch (Exception unused2) {
                    }
                }
                NetworkUtils.closeQuietly(NetworkListenerAdapter.this.bos);
                synchronized (NetworkListenerAdapter.this) {
                    try {
                        NetworkListenerAdapter networkListenerAdapter2 = NetworkListenerAdapter.this;
                        NetworkEvent$FinishEvent networkEvent$FinishEvent = networkListenerAdapter2.finishEvent;
                        if (networkEvent$FinishEvent != null) {
                            networkListenerAdapter2.callFinish(networkEvent$FinishEvent, obj);
                        } else {
                            networkListenerAdapter2.isNeedCallFinish = true;
                        }
                    } finally {
                    }
                }
            }
        });
    }

    public void callFinish(final NetworkEvent$FinishEvent networkEvent$FinishEvent, final Object obj) {
        String str = this.seqNo;
        MtopSDKThreadPoolExecutorFactory.submitCallbackTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.network.impl.NetworkListenerAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    NetworkListenerAdapter.this.onFinishTask(networkEvent$FinishEvent, obj);
                    if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                        TBSdkLog.m86608d(NetworkListenerAdapter.TAG, NetworkListenerAdapter.this.seqNo, "[callFinish] execute onFinishTask time[ms] " + (System.currentTimeMillis() - jCurrentTimeMillis));
                    }
                } catch (Exception e) {
                    TBSdkLog.m86612e(NetworkListenerAdapter.TAG, NetworkListenerAdapter.this.seqNo, "[callFinish]execute onFinishTask error.", e);
                }
            }
        });
    }

    public void onFinishTask(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
        Exception e;
        BaseOutDo baseOutDo;
        JSONObject jSONObject;
        if (this.networkCallback == null) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[onFinishTask]networkCallback is null");
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = this.bos;
        JSONObject jSONObject2 = null;
        object = null;
        jSONObject2 = null;
        object = null;
        BaseOutDo object = null;
        final byte[] byteArray = byteArrayOutputStream != null ? byteArrayOutputStream.toByteArray() : null;
        if (this.streamJsonEnable) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                JSONStreamReader.StreamChain streamChain = this.streamChain;
                if (streamChain != null) {
                    streamChain.end();
                    jSONObject = this.streamChain.get();
                } else {
                    jSONObject = null;
                }
                try {
                    JSONStreamReader.StreamObjectChain<BaseOutDo> streamObjectChain = this.streamObjectChain;
                    if (streamObjectChain != null) {
                        streamObjectChain.end();
                        object = this.streamObjectChain.get();
                    }
                    if (object != null || jSONObject != null) {
                        this.streamParseTime = System.currentTimeMillis() - jCurrentTimeMillis;
                        if (byteArray != null && byteArray.length > 0) {
                            this.streamParseSize = byteArray.length;
                        }
                        TBSdkLog.m86611e(TAG, this.seqNo, "[stream-json]cost = " + this.streamParseTime + ", size = " + this.streamParseSize);
                    }
                    JSONObject jSONObject3 = jSONObject;
                    baseOutDo = object;
                    jSONObject2 = jSONObject3;
                } catch (Exception e2) {
                    e = e2;
                    JSONObject jSONObject4 = jSONObject;
                    baseOutDo = object;
                    jSONObject2 = jSONObject4;
                    this.streamParseException = true;
                    TBSdkLog.m86612e(TAG, this.seqNo, "[stream-json]failed.", e);
                }
            } catch (Exception e3) {
                e = e3;
                baseOutDo = null;
            }
        } else if (this.call.request().supportStreamJson) {
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            if (this.call.request().clazz != null) {
                jSONObject = null;
                object = JsonUtil.parseObject(byteArray, this.call.request().clazz);
            } else {
                jSONObject = JsonUtil.parse(byteArray);
            }
            if (object != null || jSONObject != null) {
                this.streamParseTime = System.currentTimeMillis() - jCurrentTimeMillis2;
                if (byteArray != null && byteArray.length > 0) {
                    this.streamParseSize = byteArray.length;
                }
                TBSdkLog.m86611e(TAG, this.seqNo, "[fast-json]cost = " + this.streamParseTime + ", size = " + this.streamParseSize);
            }
            JSONObject jSONObject32 = jSONObject;
            baseOutDo = object;
            jSONObject2 = jSONObject32;
        } else {
            baseOutDo = null;
        }
        ResponseBody responseBody = new ResponseBody() { // from class: mtopsdk.network.impl.NetworkListenerAdapter.3
            @Override // mtopsdk.network.domain.ResponseBody
            public InputStream byteStream() {
                return null;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public String contentType() {
                return HeaderHandlerUtil.getSingleHeaderFieldByKey(NetworkListenerAdapter.this.headers, "Content-Type");
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public long contentLength() throws IOException {
                if (byteArray != null) {
                    return r0.length;
                }
                return 0L;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public byte[] getBytes() throws IOException {
                return byteArray;
            }
        };
        NetworkStats networkStatsConvertNetworkStats = ANetworkConverter.convertNetworkStats(networkEvent$FinishEvent.getStatisticData());
        networkStatsConvertNetworkStats.streamParseTime = this.streamParseTime;
        networkStatsConvertNetworkStats.streamParseSize = this.streamParseSize;
        networkStatsConvertNetworkStats.streamParseException = this.streamParseException;
        this.networkCallback.onResponse(this.call, new Response.Builder().request(this.call.request()).code(networkEvent$FinishEvent.getHttpCode()).message(networkEvent$FinishEvent.getDesc()).headers(this.headers).body(responseBody).originFastJsonObject(jSONObject2).outputDO(baseOutDo).stat(networkStatsConvertNetworkStats).build());
    }

    public static class InputStreamWrapper extends InputStream {
        ParcelableInputStream inputStream;

        @Override // java.io.InputStream
        public int read() throws IOException {
            return 0;
        }

        public InputStreamWrapper(ParcelableInputStream parcelableInputStream) {
            this.inputStream = parcelableInputStream;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr) throws IOException {
            try {
                return this.inputStream.read(bArr);
            } catch (RemoteException e) {
                throw new IOException(e);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i, int i2) throws IOException {
            try {
                return this.inputStream.readBytes(bArr, i, i2);
            } catch (RemoteException e) {
                throw new IOException(e);
            }
        }
    }
}
