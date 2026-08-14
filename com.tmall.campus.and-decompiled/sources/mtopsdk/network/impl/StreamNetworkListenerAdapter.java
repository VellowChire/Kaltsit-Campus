package mtopsdk.network.impl;

import android.text.TextUtils;
import android.util.Pair;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkCallBack$ProgressListener;
import anetwork.channel.NetworkCallBack$ResponseCodeListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.NetworkEvent$ProgressEvent;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.streamjson.JSONStreamReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.HttpHeaderConstant;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.network.StreamNetworkCallbackAdapter;
import mtopsdk.mtop.util.ErrorConstant;
import mtopsdk.mtop.util.JsonUtil;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.network.Call;
import mtopsdk.network.NetworkCallback;
import mtopsdk.network.StreamModeData;
import mtopsdk.network.domain.NetworkStats;
import mtopsdk.network.domain.Response;
import mtopsdk.network.domain.ResponseBody;
import mtopsdk.network.util.ANetworkConverter;
import mtopsdk.network.util.NetworkUtils;
import mtopsdk.network.util.SSEProtocolParser;

/* JADX INFO: loaded from: classes8.dex */
public class StreamNetworkListenerAdapter implements NetworkCallBack$ResponseCodeListener, NetworkCallBack$ProgressListener, NetworkCallBack$FinishListener {
    private static final int DEFAULT_BUFFER_LENGTH = 16384;
    private static final String TAG = "mtopsdk.StreamNetworkListenerAdapter";
    private BodyTimeoutChecker bodyTimeoutChecker;
    Call call;
    private Map<String, List<String>> headers;
    private int lastReceivedDataIndex;
    NetworkCallback networkCallback;
    private volatile boolean optSSEParse;
    private SSEProtocolParser.ParserContext parserContext;
    private byte[] receivedDataWrapper;
    private final String seqNo;
    private int statusCode;
    private JSONStreamReader.StreamChain streamChain;
    private boolean streamJsonEnable;
    private int streamSubStageReadTimeMills;
    private final AtomicInteger responseCount = new AtomicInteger(0);
    private final AtomicInteger validCount = new AtomicInteger(0);
    private final AtomicBoolean receiveDataTimeout = new AtomicBoolean(false);
    private final boolean isNeedCallFinish = false;
    private volatile boolean useStream = false;
    private volatile boolean isStreamReceived = false;
    private volatile boolean receivedFinish = false;
    private volatile boolean needReceivedData = false;
    private volatile long startParseDataTime = 0;
    private volatile long parseFirstDataDuration = 0;
    private volatile long parseSSEDataDuration = 0;
    private volatile long startFindEndTime = 0;
    private volatile long findEndDuration = 0;
    private volatile long startReceivedNetTime = 0;
    private volatile long receivedNetDuration = 0;
    private AtomicInteger expansionCount = new AtomicInteger(0);
    private AtomicInteger receivedCount = new AtomicInteger(0);
    private AtomicBoolean expansionFinish = new AtomicBoolean(false);
    private AtomicLong copyDataDuration = new AtomicLong(0);
    private ByteArrayOutputStream streamBos = null;
    private String receivedDataId = "";
    private long streamParseTime = -1;
    private long streamParseSize = -1;
    private boolean streamParseException = false;
    int resLength = 0;

    public StreamNetworkListenerAdapter(Call call, NetworkCallback networkCallback, String str, int i) {
        boolean z = false;
        this.streamSubStageReadTimeMills = 10000;
        this.optSSEParse = false;
        this.call = call;
        this.networkCallback = networkCallback;
        this.seqNo = str;
        if (i > 0) {
            this.streamSubStageReadTimeMills = i;
        }
        this.optSSEParse = SwitchConfig.getInstance().isOptStreamParse();
        if (SwitchConfig.getInstance().isStreamJsonEnable() && this.call.request().supportStreamJson && this.call.request().clazz == null) {
            z = true;
        }
        this.streamJsonEnable = z;
    }

    @Override // anetwork.channel.NetworkCallBack$ResponseCodeListener
    public boolean onResponseCode(int i, Map<String, List<String>> map, Object obj) {
        this.statusCode = i;
        this.headers = map;
        TBSdkLog.m86611e(TAG, this.seqNo, "[onResponseCode]Read head");
        try {
            String singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(this.headers, HttpHeaderConstant.CONTENT_LENGTH);
            if (StringUtils.isBlank(singleHeaderFieldByKey)) {
                singleHeaderFieldByKey = HeaderHandlerUtil.getSingleHeaderFieldByKey(this.headers, HttpHeaderConstant.X_BIN_LENGTH);
            }
            if (StringUtils.isNotBlank(singleHeaderFieldByKey)) {
                this.resLength = Integer.parseInt(singleHeaderFieldByKey);
            }
            this.useStream = TextUtils.equals("1", HeaderHandlerUtil.getSingleHeaderFieldByKey(this.headers, HttpHeaderConstant.USED_STREAMING));
        } catch (Exception unused) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[onResponseCode]parse Response HeaderField ContentLength error ");
        }
        NetworkCallback networkCallback = this.networkCallback;
        if (!(networkCallback instanceof StreamNetworkCallbackAdapter)) {
            return false;
        }
        ((StreamNetworkCallbackAdapter) networkCallback).onHeader();
        return false;
    }

    @Override // anetwork.channel.NetworkCallBack$FinishListener
    public void onFinished(final NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
        this.receivedNetDuration = System.currentTimeMillis() - this.startReceivedNetTime;
        TBSdkLog.m86611e(TAG, this.seqNo, "[onFinished] isNeedCallFinish = false, isStreamReceived = " + this.isStreamReceived);
        String str = this.seqNo;
        MtopSDKThreadPoolExecutorFactory.submitStreamRequestTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.network.impl.StreamNetworkListenerAdapter.1
            @Override // java.lang.Runnable
            public void run() {
                NetworkUtils.closeQuietly(StreamNetworkListenerAdapter.this.streamBos);
                StreamNetworkListenerAdapter.this.callFinish(networkEvent$FinishEvent);
            }
        });
    }

    @Override // anetwork.channel.NetworkCallBack$ProgressListener
    public void onDataReceived(NetworkEvent$ProgressEvent networkEvent$ProgressEvent, Object obj) {
        if (this.startReceivedNetTime <= 0) {
            this.startReceivedNetTime = System.currentTimeMillis();
        }
        if (!this.isStreamReceived) {
            this.isStreamReceived = true;
        }
        byte[] bArrCopyOf = Arrays.copyOf(networkEvent$ProgressEvent.getBytedata(), networkEvent$ProgressEvent.getSize());
        if (!this.useStream) {
            parseData(bArrCopyOf);
        } else {
            parseStreamData(bArrCopyOf);
        }
    }

    private void parseStreamData(final byte[] bArr) {
        if (this.receiveDataTimeout.get()) {
            return;
        }
        if (this.streamBos == null) {
            this.streamBos = new ByteArrayOutputStream(bArr.length);
        }
        String str = this.seqNo;
        MtopSDKThreadPoolExecutorFactory.submitStreamRequestTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.network.impl.StreamNetworkListenerAdapter.2
            @Override // java.lang.Runnable
            public void run() {
                int iMax;
                SSEProtocolParser.ParserToken parserToken;
                if (!StreamNetworkListenerAdapter.this.expansionFinish.get()) {
                    StreamNetworkListenerAdapter.this.receivedCount.getAndAdd(1);
                }
                if (StreamNetworkListenerAdapter.this.receiveDataTimeout.get()) {
                    return;
                }
                try {
                    if (StreamNetworkListenerAdapter.this.startParseDataTime <= 0) {
                        StreamNetworkListenerAdapter.this.startParseDataTime = System.currentTimeMillis();
                    }
                    StreamNetworkListenerAdapter streamNetworkListenerAdapter = StreamNetworkListenerAdapter.this;
                    streamNetworkListenerAdapter.lastReceivedDataIndex = streamNetworkListenerAdapter.receive(bArr);
                    if (StreamNetworkListenerAdapter.this.startFindEndTime <= 0) {
                        StreamNetworkListenerAdapter.this.startFindEndTime = System.currentTimeMillis();
                    }
                    if (StreamNetworkListenerAdapter.this.optSSEParse) {
                        while (true) {
                            if (StreamNetworkListenerAdapter.this.parserContext == null) {
                                StreamNetworkListenerAdapter.this.parserContext = new SSEProtocolParser.ParserContext();
                            }
                            iMax = Math.max(0, StreamNetworkListenerAdapter.this.parserContext.f78466br ? (StreamNetworkListenerAdapter.this.lastReceivedDataIndex - bArr.length) - 1 : StreamNetworkListenerAdapter.this.lastReceivedDataIndex - bArr.length);
                            SSEProtocolParser.sseStreamParser(StreamNetworkListenerAdapter.this.receivedDataWrapper, iMax, StreamNetworkListenerAdapter.this.lastReceivedDataIndex - iMax, StreamNetworkListenerAdapter.this.parserContext);
                            int i = StreamNetworkListenerAdapter.this.parserContext.chunkIndex;
                            if (i == -1) {
                                break;
                            }
                            if (StreamNetworkListenerAdapter.this.streamChain != null && (parserToken = StreamNetworkListenerAdapter.this.parserContext.tokens.get(ResponseProtocolType.DATA)) != null) {
                                StreamNetworkListenerAdapter.this.streamChain.append(StreamNetworkListenerAdapter.this.receivedDataWrapper, iMax, (parserToken.offset + parserToken.length) - iMax);
                            }
                            TBSdkLog.m86611e(StreamNetworkListenerAdapter.TAG, StreamNetworkListenerAdapter.this.seqNo, "[------findNewlineIndex] index = " + i);
                            if (StreamNetworkListenerAdapter.this.findEndDuration <= 0 && StreamNetworkListenerAdapter.this.startFindEndTime >= 0) {
                                StreamNetworkListenerAdapter.this.findEndDuration = System.currentTimeMillis() - StreamNetworkListenerAdapter.this.startFindEndTime;
                            }
                            StreamNetworkListenerAdapter streamNetworkListenerAdapter2 = StreamNetworkListenerAdapter.this;
                            streamNetworkListenerAdapter2.parseAndCallback(streamNetworkListenerAdapter2.receivedDataWrapper, StreamNetworkListenerAdapter.this.parserContext.tokens);
                            StreamNetworkListenerAdapter streamNetworkListenerAdapter3 = StreamNetworkListenerAdapter.this;
                            streamNetworkListenerAdapter3.compact(streamNetworkListenerAdapter3.receivedDataWrapper, i + 2);
                            StreamNetworkListenerAdapter.this.parserContext.reset();
                        }
                        if (StreamNetworkListenerAdapter.this.streamJsonEnable && StreamNetworkListenerAdapter.this.parserContext.currentToken != null && TextUtils.equals(StreamNetworkListenerAdapter.this.parserContext.currentToken.name, ResponseProtocolType.DATA)) {
                            if (StreamNetworkListenerAdapter.this.streamChain != null) {
                                StreamNetworkListenerAdapter.this.streamChain.append(StreamNetworkListenerAdapter.this.receivedDataWrapper, iMax, StreamNetworkListenerAdapter.this.lastReceivedDataIndex - iMax);
                                return;
                            }
                            TBSdkLog.m86611e(StreamNetworkListenerAdapter.TAG, StreamNetworkListenerAdapter.this.seqNo, "[parseStreamData]create json stream chain.");
                            StreamNetworkListenerAdapter.this.streamChain = JSONStreamReader.createParseChain();
                            StreamNetworkListenerAdapter.this.streamChain.append(StreamNetworkListenerAdapter.this.receivedDataWrapper, StreamNetworkListenerAdapter.this.parserContext.currentToken.offset, StreamNetworkListenerAdapter.this.lastReceivedDataIndex - StreamNetworkListenerAdapter.this.parserContext.currentToken.offset);
                            return;
                        }
                        return;
                    }
                    while (true) {
                        int iFindNewlineIndex = SSEProtocolParser.findNewlineIndex(StreamNetworkListenerAdapter.this.receivedDataWrapper, Math.max(0, (StreamNetworkListenerAdapter.this.lastReceivedDataIndex - bArr.length) - 2), StreamNetworkListenerAdapter.this.lastReceivedDataIndex);
                        if (iFindNewlineIndex == -1) {
                            return;
                        }
                        TBSdkLog.m86611e(StreamNetworkListenerAdapter.TAG, StreamNetworkListenerAdapter.this.seqNo, "[------findNewlineIndex] index = " + iFindNewlineIndex);
                        if (StreamNetworkListenerAdapter.this.findEndDuration <= 0 && StreamNetworkListenerAdapter.this.startFindEndTime >= 0) {
                            StreamNetworkListenerAdapter.this.findEndDuration = System.currentTimeMillis() - StreamNetworkListenerAdapter.this.startFindEndTime;
                        }
                        StreamNetworkListenerAdapter streamNetworkListenerAdapter4 = StreamNetworkListenerAdapter.this;
                        streamNetworkListenerAdapter4.parseAndCallback(streamNetworkListenerAdapter4.receivedDataWrapper, 0, iFindNewlineIndex);
                        StreamNetworkListenerAdapter streamNetworkListenerAdapter5 = StreamNetworkListenerAdapter.this;
                        streamNetworkListenerAdapter5.compact(streamNetworkListenerAdapter5.receivedDataWrapper, iFindNewlineIndex + 2);
                    }
                } catch (Throwable th) {
                    TBSdkLog.m86612e(StreamNetworkListenerAdapter.TAG, StreamNetworkListenerAdapter.this.seqNo, "[parseStreamData1]Read data failed.", th);
                    StreamNetworkListenerAdapter.this.streamBos = null;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int receive(byte[] bArr) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.receivedDataWrapper == null) {
            this.receivedDataWrapper = new byte[16384];
            this.lastReceivedDataIndex = 0;
        }
        int length = this.lastReceivedDataIndex + bArr.length;
        if (this.receivedDataWrapper.length < length) {
            if (!this.expansionFinish.get()) {
                this.expansionCount.getAndAdd(1);
            }
            byte[] bArr2 = new byte[Math.max(length, this.receivedDataWrapper.length + 16384)];
            byte[] bArr3 = this.receivedDataWrapper;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            this.receivedDataWrapper = bArr2;
        }
        System.arraycopy(bArr, 0, this.receivedDataWrapper, this.lastReceivedDataIndex, bArr.length);
        this.lastReceivedDataIndex += bArr.length;
        if (!this.expansionFinish.get()) {
            this.copyDataDuration.getAndAdd(System.currentTimeMillis() - jCurrentTimeMillis);
        }
        return this.lastReceivedDataIndex;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseAndCallback(byte[] bArr, int i, int i2) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            List<Pair<Integer, Integer>> listSplitLines = SSEProtocolParser.splitLines(bArr, i, i2);
            TBSdkLog.m86611e(TAG, this.seqNo, "[------parseAndCallback] index = " + listSplitLines.size());
            if (listSplitLines.size() > 0) {
                Iterator<Pair<Integer, Integer>> it = listSplitLines.iterator();
                while (it.hasNext()) {
                    parseSseProtocol(bArr, it.next());
                }
                if (this.parseSSEDataDuration <= 0) {
                    this.parseSSEDataDuration = System.currentTimeMillis() - jCurrentTimeMillis;
                }
                callbackDataAndResetStatus();
            }
        } catch (Throwable th) {
            TBSdkLog.m86612e(TAG, this.seqNo, "[parseAndCallback] failed.", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void parseAndCallback(byte[] bArr, Map<String, SSEProtocolParser.ParserToken> map) {
        if (map.isEmpty()) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (Map.Entry<String, SSEProtocolParser.ParserToken> entry : map.entrySet()) {
                String key = entry.getKey();
                SSEProtocolParser.ParserToken value = entry.getValue();
                parseSseProtocolInner(bArr, key, value.offset, value.length);
            }
            if (this.parseSSEDataDuration <= 0) {
                this.parseSSEDataDuration = System.currentTimeMillis() - jCurrentTimeMillis;
            }
            callbackDataAndResetStatus();
        } catch (Throwable th) {
            TBSdkLog.m86612e(TAG, this.seqNo, "[parseAndCallback] failed.", th);
        }
    }

    public void compact(byte[] bArr, int i) {
        int i2 = this.lastReceivedDataIndex;
        if (i >= i2) {
            this.lastReceivedDataIndex = 0;
            return;
        }
        int i3 = i2 - i;
        System.arraycopy(bArr, i, bArr, 0, i3);
        this.lastReceivedDataIndex = i3;
    }

    private void parseSseProtocol(byte[] bArr, Pair<Integer, Integer> pair) {
        Pair<String, Pair<Integer, Integer>> parsedData = SSEProtocolParser.getParsedData(bArr, pair);
        if (parsedData != null) {
            String str = (String) parsedData.first;
            Pair pair2 = (Pair) parsedData.second;
            parseSseProtocolInner(bArr, str, ((Integer) pair2.first).intValue(), ((Integer) pair2.second).intValue());
        }
    }

    private void parseSseProtocolInner(byte[] bArr, String str, int i, int i2) {
        if (TextUtils.equals(str, ResponseProtocolType.f78465ID)) {
            this.receivedDataId = new String(bArr, i, i2);
            TBSdkLog.m86611e(TAG, this.seqNo, "[parseSseProtocol] id: " + this.receivedDataId);
            this.responseCount.incrementAndGet();
            return;
        }
        if (TextUtils.equals(str, ResponseProtocolType.EVENT)) {
            if (SSEProtocolParser.equals(ResponseEventType.EVENT_TRAILER.getBytes(), bArr, i, i2)) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[parseSseProtocol] event trailer: id: " + this.receivedDataId);
                this.receivedFinish = true;
                BodyTimeoutChecker bodyTimeoutChecker = this.bodyTimeoutChecker;
                if (bodyTimeoutChecker != null) {
                    bodyTimeoutChecker.stop();
                    return;
                }
                return;
            }
            if (SSEProtocolParser.equals(ResponseEventType.EVENT_RESPONSE.getBytes(), bArr, i, i2)) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[parseSseProtocol] event response id: " + this.receivedDataId);
                this.needReceivedData = true;
                this.validCount.incrementAndGet();
                return;
            }
            return;
        }
        if (TextUtils.equals(str, ResponseProtocolType.DATA)) {
            if ((this.needReceivedData || this.receivedFinish) && i2 > 0) {
                TBSdkLog.m86611e(TAG, this.seqNo, "[parseSseProtocol] validate data: id: " + this.receivedDataId);
                this.streamBos.write(bArr, i, i2);
            }
        }
    }

    private void callbackDataAndResetStatus() throws IOException {
        TBSdkLog.m86611e(TAG, this.seqNo, "[callbackDataAndResetStatus] id: " + this.receivedDataId);
        this.streamBos.flush();
        byte[] byteArray = this.streamBos.toByteArray();
        onReceiveData(byteArray, getStreamJson(byteArray));
        this.streamBos.reset();
        this.needReceivedData = false;
        if (this.bodyTimeoutChecker == null) {
            BodyTimeoutChecker bodyTimeoutChecker = new BodyTimeoutChecker();
            this.bodyTimeoutChecker = bodyTimeoutChecker;
            bodyTimeoutChecker.start();
        } else {
            if (this.receivedFinish) {
                return;
            }
            this.bodyTimeoutChecker.reSchedule();
        }
    }

    private void parseData(final byte[] bArr) {
        String str = this.seqNo;
        MtopSDKThreadPoolExecutorFactory.submitStreamRequestTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.network.impl.StreamNetworkListenerAdapter.3
            @Override // java.lang.Runnable
            public void run() {
                if (StreamNetworkListenerAdapter.this.streamJsonEnable) {
                    if (StreamNetworkListenerAdapter.this.streamChain == null) {
                        StreamNetworkListenerAdapter.this.streamChain = JSONStreamReader.createParseChain();
                    }
                    JSONStreamReader.StreamChain streamChain = StreamNetworkListenerAdapter.this.streamChain;
                    byte[] bArr2 = bArr;
                    streamChain.append(bArr2, 0, bArr2.length);
                }
                StreamNetworkListenerAdapter.this.receive(bArr);
            }
        });
    }

    public void callFinish(NetworkEvent$FinishEvent networkEvent$FinishEvent) {
        if (this.receiveDataTimeout.get()) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[callFinish] read timeout finish.");
            return;
        }
        BodyTimeoutChecker bodyTimeoutChecker = this.bodyTimeoutChecker;
        if (bodyTimeoutChecker != null) {
            bodyTimeoutChecker.stop();
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            onFinishTask(networkEvent$FinishEvent);
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.DebugEnable)) {
                TBSdkLog.m86608d(TAG, this.seqNo, "[callFinish] execute onFinishTask time[ms] " + (System.currentTimeMillis() - jCurrentTimeMillis));
            }
        } catch (Exception e) {
            TBSdkLog.m86612e(TAG, this.seqNo, "[callFinish]execute onFinishTask error.", e);
        }
    }

    private JSONObject getStreamJson(byte[] bArr) {
        JSONObject withJson2;
        if (this.streamJsonEnable) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONStreamReader.StreamChain streamChain = this.streamChain;
            if (streamChain == null) {
                withJson2 = JsonUtil.parseWithJson2(bArr);
            } else {
                streamChain.end();
                try {
                    withJson2 = this.streamChain.get();
                } catch (Exception e) {
                    this.streamParseException = true;
                    TBSdkLog.m86612e(TAG, this.seqNo, "[stream-json]error.", e);
                    withJson2 = null;
                }
                this.streamChain = null;
            }
            JSONObject jSONObject = withJson2;
            if (jSONObject == null || this.streamParseTime >= 0) {
                return jSONObject;
            }
            this.streamParseTime = System.currentTimeMillis() - jCurrentTimeMillis;
            if (bArr != null && bArr.length > 0) {
                this.streamParseSize = bArr.length;
            }
            TBSdkLog.m86611e(TAG, this.seqNo, "[stream-json]cost = " + this.streamParseTime + ", size = " + this.streamParseSize);
            return jSONObject;
        }
        if (!this.call.request().supportStreamJson || this.call.request().clazz != null) {
            return null;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        JSONObject jSONObject2 = JsonUtil.parse(bArr);
        if (jSONObject2 != null && this.streamParseTime < 0) {
            this.streamParseTime = System.currentTimeMillis() - jCurrentTimeMillis2;
            if (bArr != null && bArr.length > 0) {
                this.streamParseSize = bArr.length;
            }
            TBSdkLog.m86611e(TAG, this.seqNo, "[fast-json]cost = " + this.streamParseTime + ", size = " + this.streamParseSize);
        }
        return jSONObject2;
    }

    public void onFinishTask(NetworkEvent$FinishEvent networkEvent$FinishEvent) {
        final byte[] bArrCopyOf;
        JSONObject streamJson;
        if (this.networkCallback == null) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[onFinishTask]networkCallback is null");
            return;
        }
        StreamModeData streamModeData = null;
        if (!this.useStream) {
            bArrCopyOf = this.receivedDataWrapper;
            if (bArrCopyOf != null) {
                int length = bArrCopyOf.length;
                int i = this.lastReceivedDataIndex;
                if (length != i) {
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, i);
                }
            }
            streamJson = getStreamJson(bArrCopyOf);
        } else {
            bArrCopyOf = this.streamBos != null ? new byte[0] : null;
            JSONStreamReader.StreamChain streamChain = this.streamChain;
            if (streamChain != null) {
                streamChain.end();
                this.streamChain = null;
            }
            streamJson = null;
        }
        ResponseBody responseBody = new ResponseBody() { // from class: mtopsdk.network.impl.StreamNetworkListenerAdapter.4
            @Override // mtopsdk.network.domain.ResponseBody
            public InputStream byteStream() {
                return null;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public String contentType() {
                return HeaderHandlerUtil.getSingleHeaderFieldByKey(StreamNetworkListenerAdapter.this.headers, "Content-Type");
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public long contentLength() throws IOException {
                if (bArrCopyOf != null) {
                    return r0.length;
                }
                return 0L;
            }

            @Override // mtopsdk.network.domain.ResponseBody
            public byte[] getBytes() throws IOException {
                return bArrCopyOf;
            }
        };
        if (this.useStream) {
            streamModeData = new StreamModeData();
            streamModeData.responseCount = this.responseCount.get();
            streamModeData.validCount = this.validCount.get();
            streamModeData.receivedNetDuration = this.receivedNetDuration;
        }
        if (this.headers == null) {
            this.headers = new HashMap();
        }
        if (TextUtils.isEmpty(HeaderHandlerUtil.getSingleHeaderFieldByKey(this.headers, HttpHeaderConstant.X_RETCODE))) {
            this.headers.put(HttpHeaderConstant.X_RETCODE, new ArrayList(Collections.singleton(ErrorConstant.ERRCODE_SYS_STREAM_UNKNOWN_ERROR)));
        }
        NetworkStats networkStatsConvertNetworkStats = ANetworkConverter.convertNetworkStats(networkEvent$FinishEvent.getStatisticData());
        networkStatsConvertNetworkStats.streamParseTime = this.streamParseTime;
        networkStatsConvertNetworkStats.streamParseSize = this.streamParseSize;
        networkStatsConvertNetworkStats.streamParseException = this.streamParseException;
        this.networkCallback.onResponse(this.call, new Response.Builder().request(this.call.request()).code(networkEvent$FinishEvent.getHttpCode()).message(networkEvent$FinishEvent.getDesc()).headers(this.headers).body(responseBody).streamModeData(streamModeData).originFastJsonObject(streamJson).stat(networkStatsConvertNetworkStats).build());
    }

    private void onReceiveData(byte[] bArr, JSONObject jSONObject) {
        if (bArr == null || bArr.length == 0) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[onReceiveData] bytes is null.");
            return;
        }
        if (this.receiveDataTimeout.get()) {
            TBSdkLog.m86611e(TAG, this.seqNo, "[onReceiveData] read timeout finish.");
            return;
        }
        if (this.receivedFinish) {
            StreamTrailerBean streamTrailerBeanCreate = StreamTrailerBean.create(new String(bArr));
            String retCode = streamTrailerBeanCreate.getRetCode();
            String dataLength = streamTrailerBeanCreate.getDataLength();
            if (this.headers == null) {
                this.headers = new HashMap();
            }
            if (!TextUtils.isEmpty(retCode)) {
                this.headers.put(HttpHeaderConstant.X_RETCODE, new ArrayList(Collections.singleton(retCode)));
            }
            if (TextUtils.isEmpty(dataLength)) {
                return;
            }
            this.headers.put(HttpHeaderConstant.X_BIN_LENGTH, new ArrayList(Collections.singleton(dataLength)));
            return;
        }
        if (this.parseFirstDataDuration <= 0 && this.startParseDataTime > 0) {
            this.parseFirstDataDuration = System.currentTimeMillis() - this.startParseDataTime;
        }
        if (!this.expansionFinish.get()) {
            this.expansionFinish.set(true);
        }
        StreamModeData streamModeData = new StreamModeData();
        streamModeData.currentId = this.receivedDataId;
        streamModeData.parseFirstDataDuration = this.parseFirstDataDuration;
        streamModeData.parseSSEDataDuration = this.parseSSEDataDuration;
        streamModeData.expansionCount = this.expansionCount.get();
        streamModeData.receivedCount = this.receivedCount.get();
        streamModeData.copyDataDuration = this.copyDataDuration.get();
        streamModeData.findEndDuration = this.findEndDuration;
        Response responseBuild = new Response.Builder().request(this.call.request()).code(this.statusCode).headers(new HashMap(this.headers)).byteData(bArr).originFastJsonObject(jSONObject).streamModeData(streamModeData).build();
        NetworkCallback networkCallback = this.networkCallback;
        if (networkCallback instanceof StreamNetworkCallbackAdapter) {
            ((StreamNetworkCallbackAdapter) networkCallback).onReceiveData(responseBuild);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onBodyTimeout() {
        String str = this.seqNo;
        MtopSDKThreadPoolExecutorFactory.submitStreamRequestTask(str != null ? str.hashCode() : hashCode(), new Runnable() { // from class: mtopsdk.network.impl.StreamNetworkListenerAdapter.5
            @Override // java.lang.Runnable
            public void run() {
                StreamModeData streamModeData = new StreamModeData();
                streamModeData.currentId = StreamNetworkListenerAdapter.this.receivedDataId;
                streamModeData.responseCount = StreamNetworkListenerAdapter.this.responseCount.get();
                streamModeData.validCount = StreamNetworkListenerAdapter.this.validCount.get();
                Response responseBuild = new Response.Builder().request(StreamNetworkListenerAdapter.this.call.request()).code(-9).headers(StreamNetworkListenerAdapter.this.headers).byteData(new byte[0]).streamModeData(streamModeData).build();
                StreamNetworkListenerAdapter streamNetworkListenerAdapter = StreamNetworkListenerAdapter.this;
                streamNetworkListenerAdapter.networkCallback.onResponse(streamNetworkListenerAdapter.call, responseBuild);
            }
        });
    }

    public class BodyTimeoutChecker implements Runnable {
        private volatile long executeTime;
        private volatile boolean isCancelled;

        private BodyTimeoutChecker() {
            this.executeTime = 0L;
            this.isCancelled = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.isCancelled || StreamNetworkListenerAdapter.this.receivedFinish || System.currentTimeMillis() < this.executeTime) {
                return;
            }
            StreamNetworkListenerAdapter.this.receiveDataTimeout.set(true);
            TBSdkLog.m86611e(StreamNetworkListenerAdapter.TAG, StreamNetworkListenerAdapter.this.seqNo, "[BodyTimeoutChecker] read timeout.");
            StreamNetworkListenerAdapter.this.onBodyTimeout();
        }

        public void start() {
            submit(StreamNetworkListenerAdapter.this.streamSubStageReadTimeMills);
        }

        public void stop() {
            this.isCancelled = true;
        }

        public void reSchedule() {
            this.executeTime = System.currentTimeMillis() + ((long) StreamNetworkListenerAdapter.this.streamSubStageReadTimeMills);
        }

        private void submit(long j) {
            this.executeTime = System.currentTimeMillis() + j;
            MtopSDKThreadPoolExecutorFactory.getSsrScheduledExecutorService().schedule(this, j, TimeUnit.MILLISECONDS);
        }
    }
}
