package com.taobao.tao.log.interceptor;

import android.content.Context;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex_ability.modules.WeexZipModule;
import com.taobao.tao.log.TLogInitializer;
import com.taobao.tao.log.TLogUtils;
import com.taobao.tao.log.interceptor.ITLogRealTimeUploader;
import com.taobao.tao.remotebusiness.MtopBusiness;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import mtopsdk.mtop.domain.MethodEnum;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public class RealTimeLogMtopUploader implements ITLogRealTimeUploader {
    private static final int MAX_UPLOAD_INTERVAL = 30;
    private static final int MIN_UPLOAD_INTERVAL = 3;
    private static final String REAL_LOG_MTOP_API_NAME = "mtop.alibaba.emas.publish.update.resource.upload";
    private static final String REAL_LOG_MTOP_API_VER = "1.0";
    private static final String TAG = "RealTimeMtopUploader";
    private static long dropLength;
    private static long fileCompressLength;
    private static long sendLength;
    private static long totalCompressLength;
    private static long writeLogLength;
    private RealTimeLogConfig config;
    private ThreadPoolExecutor consumer;
    private Context context;
    private final List<String> exitErrorCode;
    private final String identifier;
    private final AtomicBoolean isInit;
    private CompressBlockQueue logQueue;
    private final String mtopInstanceID;
    private ThreadPoolExecutor producer;
    private ITLogRealTimeUploader.UploadCallback stopCallback;

    public interface IUploadResult {
        void onError(String errCode, String errMsg);

        void onSuccess();
    }

    public static /* synthetic */ long access$014(long j) {
        long j2 = sendLength + j;
        sendLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$114(long j) {
        long j2 = writeLogLength + j;
        writeLogLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$214(long j) {
        long j2 = fileCompressLength + j;
        fileCompressLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$314(long j) {
        long j2 = totalCompressLength + j;
        totalCompressLength = j2;
        return j2;
    }

    public static /* synthetic */ long access$414(long j) {
        long j2 = dropLength + j;
        dropLength = j2;
        return j2;
    }

    public RealTimeLogMtopUploader(String mtopInstanceID, String identifier) {
        this.mtopInstanceID = mtopInstanceID;
        this.identifier = identifier;
        this.isInit = new AtomicBoolean(false);
        ArrayList arrayList = new ArrayList();
        this.exitErrorCode = arrayList;
        arrayList.add(BiddingConst.ADN_ID.OTHER);
        arrayList.add("3");
        arrayList.add("FAIL_SYS_API_NOT_FOUNDED");
    }

    public RealTimeLogMtopUploader() {
        this(Mtop.InterfaceC25476Id.INNER, "taobao4android");
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void init(Context context, RealTimeLogConfig config, ITLogRealTimeUploader.UploadCallback stopCallback) {
        if (this.isInit.get()) {
            return;
        }
        Log.d(TAG, "Init RealTime Log Uploader!");
        this.context = context;
        this.config = config;
        this.stopCallback = stopCallback;
        try {
            this.isInit.set(true);
            initExecutor();
        } catch (Exception e) {
            Log.e(TAG, "init exception", e);
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void destroy() {
        if (this.isInit.get()) {
            Log.d(TAG, "Destroy RealTime Log Uploader!");
            this.isInit.set(false);
            try {
                destroyExecutor();
            } catch (Exception e) {
                Log.e(TAG, "destroy exception", e);
            }
        }
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void updateConfig(RealTimeLogConfig config) {
        Log.d(TAG, "Update the config!");
        this.config = config;
        this.logQueue.updateConfig(config);
    }

    @Override // com.taobao.tao.log.interceptor.ITLogRealTimeUploader
    public void onUpload(final String data) {
        if (this.isInit.get()) {
            this.producer.execute(new Runnable() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMtopUploader$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$onUpload$0(data);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onUpload$0(String str) {
        try {
            this.logQueue.add(str);
        } catch (InterruptedException unused) {
            Log.d(TAG, "Log queue add Interrupted");
        }
    }

    private void initExecutor() {
        Log.d(TAG, "initExecutor");
        this.logQueue = new CompressBlockQueue(this.config);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 20L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMtopUploader$$ExternalSyntheticLambda1
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return RealTimeLogMtopUploader.lambda$initExecutor$1(runnable);
            }
        });
        this.producer = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 20L, timeUnit, new LinkedBlockingQueue(), new ThreadFactory() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMtopUploader$$ExternalSyntheticLambda2
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return RealTimeLogMtopUploader.lambda$initExecutor$2(runnable);
            }
        });
        this.consumer = threadPoolExecutor2;
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        this.consumer.execute(new Runnable() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMtopUploader$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$initExecutor$3();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$initExecutor$1(Runnable runnable) {
        return new Thread(runnable, "tlog-realtime-producer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$initExecutor$2(Runnable runnable) {
        return new Thread(runnable, "tlog-realtime-consumer");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initExecutor$3() {
        try {
            getAndUploadLog();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void destroyExecutor() {
        this.producer.shutdownNow();
        this.producer = null;
        CompressBlockQueue compressBlockQueue = this.logQueue;
        if (compressBlockQueue != null) {
            compressBlockQueue.destroy();
        }
        this.consumer.shutdownNow();
        this.consumer = null;
    }

    private void getAndUploadLog() {
        Log.d(TAG, "Loop getAndUploadLog....");
        while (this.isInit.get()) {
            try {
                final byte[] bArrTake = this.logQueue.take();
                if (bArrTake == null) {
                    Log.d(TAG, "The sendData form LogQueue is null!");
                } else {
                    String strEncodeToString = Base64.encodeToString(bArrTake, 0);
                    if (this.config.needWifi && !TLogUtils.checkNetworkIsWifi(this.context)) {
                        this.stopCallback.onUploadStop(10, "");
                        return;
                    } else {
                        Log.d(TAG, String.format("Send log data to sever. Length=%d(%d)", Integer.valueOf(bArrTake.length), Integer.valueOf(strEncodeToString.length())));
                        mtopUpload(strEncodeToString, new IUploadResult() { // from class: com.taobao.tao.log.interceptor.RealTimeLogMtopUploader.1
                            @Override // com.taobao.tao.log.interceptor.RealTimeLogMtopUploader.IUploadResult
                            public void onSuccess() {
                                RealTimeLogMtopUploader.access$014(bArrTake.length);
                                Log.d(RealTimeLogMtopUploader.TAG, String.format("Upload Log Success. Log Write Len: %d(%d), Compress Len: %d Send Len: %d, Drop Len: %d, Queue Len:%d", Long.valueOf(RealTimeLogMtopUploader.writeLogLength), Long.valueOf(RealTimeLogMtopUploader.fileCompressLength), Long.valueOf(RealTimeLogMtopUploader.totalCompressLength), Long.valueOf(RealTimeLogMtopUploader.sendLength), Long.valueOf(RealTimeLogMtopUploader.dropLength), Long.valueOf(RealTimeLogMtopUploader.this.logQueue.queueLength())));
                            }

                            @Override // com.taobao.tao.log.interceptor.RealTimeLogMtopUploader.IUploadResult
                            public void onError(String errCode, String errMsg) {
                                Log.e(RealTimeLogMtopUploader.TAG, String.format("Upload Log Failed. ErrorCode=%s,ErrorMsg=%s", errCode, errMsg));
                                try {
                                    if (!RealTimeLogMtopUploader.this.exitErrorCode.contains(errCode)) {
                                        if (RealTimeLogMtopUploader.this.logQueue.addFirst(bArrTake)) {
                                            Log.w(RealTimeLogMtopUploader.TAG, "Upload Log Failed. Add data to LogQueue again! len:" + bArrTake.length);
                                        } else {
                                            RealTimeLogMtopUploader.access$414(bArrTake.length);
                                            Log.w(RealTimeLogMtopUploader.TAG, String.format("[Data Lost] Queue will full. Do not add data（len=%d）to Queue", Integer.valueOf(bArrTake.length)));
                                        }
                                        Log.w(RealTimeLogMtopUploader.TAG, String.format("Upload Log Failed. Log Write Len: %d(%d), Compress Len: %d Send Len: %d, Drop Len: %d, Queue Len:%d", Long.valueOf(RealTimeLogMtopUploader.writeLogLength), Long.valueOf(RealTimeLogMtopUploader.fileCompressLength), Long.valueOf(RealTimeLogMtopUploader.totalCompressLength), Long.valueOf(RealTimeLogMtopUploader.sendLength), Long.valueOf(RealTimeLogMtopUploader.dropLength), Long.valueOf(RealTimeLogMtopUploader.this.logQueue.queueLength())));
                                        synchronized (this) {
                                            wait(2000L);
                                        }
                                        Log.v(RealTimeLogMtopUploader.TAG, "wait timeout");
                                        return;
                                    }
                                    Log.e(RealTimeLogMtopUploader.TAG, "Will Stop RealTimeLog with error: " + errCode);
                                    if (RealTimeLogMtopUploader.this.stopCallback != null) {
                                        RealTimeLogMtopUploader.this.stopCallback.onUploadStop(9, errCode);
                                    }
                                } catch (InterruptedException unused) {
                                    Log.d(RealTimeLogMtopUploader.TAG, "mtop error handle Interrupted!");
                                }
                            }
                        });
                    }
                }
            } catch (InterruptedException unused) {
                Log.d(TAG, "Log queue take Interrupted!");
            } catch (Exception e) {
                Log.e(TAG, "uploadLog exception", e);
            }
        }
        Log.d(TAG, "Return getAndUploadLog....");
    }

    private void mtopUpload(String data, IUploadResult result) {
        try {
            MtopRequest mtopRequest = new MtopRequest();
            mtopRequest.setApiName(REAL_LOG_MTOP_API_NAME);
            mtopRequest.setVersion("1.0");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("identifier", (Object) this.identifier);
            jSONObject.put("appVersion", (Object) TLogInitializer.getInstance().getAppVersion());
            jSONObject.put("resourceType", (Object) "realtime");
            jSONObject.put("resourceContent", (Object) data);
            mtopRequest.setData(jSONObject.toJSONString());
            HashMap map = new HashMap();
            map.put("token", this.config.token);
            map.put("compressType", WeexZipModule.NAME);
            map.put("encryptType", "0");
            map.put("dataType", "0");
            MtopResponse mtopResponseSyncRequest = MtopBusiness.build(Mtop.instance(this.mtopInstanceID, this.context), mtopRequest).reqMethod(MethodEnum.POST).headers((Map<String, String>) map).setConnectionTimeoutMilliSecond(10000).setSocketTimeoutMilliSecond(10000).retryTime(3).syncRequest();
            if (mtopResponseSyncRequest.isApiSuccess()) {
                result.onSuccess();
            } else {
                result.onError(mtopResponseSyncRequest.getRetCode(), mtopResponseSyncRequest.getRetMsg());
            }
        } catch (Exception e) {
            Log.e(TAG, "upload exception", e);
            if (result != null) {
                result.onError("EXCEPTION", e.getMessage());
            }
        }
    }

    public static class CompressBlockQueue {
        private static final String TAG = "CompressBlockQueue";
        private RealTimeLogConfig config;
        private int flushWaitTime;
        private int forceFlushTime;
        private boolean isDestroy;
        private final StringBuilder logCache;
        private final Condition notEmpty;
        private final ReentrantLock queueLock;
        private long queueSize;
        private int queueWaitTime;
        private final LinkedList<byte[]> sendQueue;

        public CompressBlockQueue(RealTimeLogConfig config) {
            updateConfig(config);
            this.logCache = new StringBuilder(config.compressSize);
            this.sendQueue = new LinkedList<>();
            ReentrantLock reentrantLock = new ReentrantLock();
            this.queueLock = reentrantLock;
            this.notEmpty = reentrantLock.newCondition();
            this.queueSize = 0L;
            this.isDestroy = false;
        }

        public void updateConfig(RealTimeLogConfig config) {
            this.config = config;
            int i = config.updateInterval;
            this.queueWaitTime = i;
            if (i < 3) {
                this.queueWaitTime = 3;
            } else if (i > 30) {
                this.queueWaitTime = 30;
            }
            this.forceFlushTime = Math.min(this.queueWaitTime * 3, 30);
            this.flushWaitTime = 0;
        }

        public void add(String log) throws InterruptedException {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lockInterruptibly();
            try {
                this.logCache.append(log);
                RealTimeLogMtopUploader.access$114(log.length());
                if (flushCacheToQueue(this.config.compressSize)) {
                    this.notEmpty.signal();
                }
            } finally {
                reentrantLock.unlock();
            }
        }

        public boolean addFirst(byte[] log) throws InterruptedException {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lockInterruptibly();
            try {
                if (this.queueSize + ((long) log.length) >= this.config.bufferSize) {
                    reentrantLock.unlock();
                    return false;
                }
                this.sendQueue.offerFirst(log);
                this.queueSize += (long) log.length;
                reentrantLock.unlock();
                return true;
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }

        @Nullable
        public byte[] take() throws InterruptedException {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lockInterruptibly();
            do {
                try {
                    if (this.sendQueue.isEmpty()) {
                        Log.d(TAG, "SendQueue is empty! Waiting....");
                        if (this.notEmpty.await(this.queueWaitTime, TimeUnit.SECONDS)) {
                            Log.d(TAG, "Awake by signal!");
                            this.flushWaitTime = 0;
                        } else {
                            Log.d(TAG, "Awake by timeout!");
                            if (this.sendQueue.isEmpty()) {
                                int i = this.flushWaitTime + this.queueWaitTime;
                                this.flushWaitTime = i;
                                if (i < this.forceFlushTime) {
                                    flushCacheToQueue(this.config.compressSize / 3);
                                } else {
                                    this.flushWaitTime = 0;
                                    flushCacheToQueue(0L);
                                }
                            }
                        }
                    } else {
                        byte[] bArrPoll = this.sendQueue.poll();
                        if (bArrPoll != null) {
                            this.queueSize -= (long) bArrPoll.length;
                        }
                        reentrantLock.unlock();
                        return bArrPoll;
                    }
                } catch (Throwable th) {
                    reentrantLock.unlock();
                    throw th;
                }
            } while (!this.isDestroy);
            Log.d(TAG, "stop by destroy");
            reentrantLock.unlock();
            return null;
        }

        public long queueLength() {
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lock();
            try {
                return this.queueSize;
            } finally {
                reentrantLock.unlock();
            }
        }

        public void destroy() {
            Log.d(TAG, "Destroy LogQueue");
            ReentrantLock reentrantLock = this.queueLock;
            reentrantLock.lock();
            try {
                this.isDestroy = true;
                StringBuilder sb = this.logCache;
                sb.delete(0, sb.length());
                this.sendQueue.clear();
                this.notEmpty.signal();
            } finally {
                reentrantLock.unlock();
            }
        }

        private boolean flushCacheToQueue(long flushSize) {
            int length = this.logCache.length();
            long j = length;
            if (j > flushSize) {
                byte[] bArrCompress = RealTimeLogMtopUploader.compress(this.logCache.toString());
                if (bArrCompress == null) {
                    Log.e(TAG, "Compress error, Data lose!!! len:" + length);
                    RealTimeLogMtopUploader.access$214(j);
                    return false;
                }
                RealTimeLogMtopUploader.access$314(bArrCompress.length);
                this.logCache.delete(0, length);
                if (this.sendQueue.add(bArrCompress)) {
                    this.queueSize += (long) bArrCompress.length;
                    Log.d(TAG, String.format("Move Log Cache(compress %d --> %d) to Log Queue(len=%d, count=%d). FlushSize=%d", Integer.valueOf(length), Integer.valueOf(bArrCompress.length), Long.valueOf(this.queueSize), Integer.valueOf(this.sendQueue.size()), Long.valueOf(flushSize)));
                    while (this.queueSize > this.config.bufferSize) {
                        byte[] bArrPoll = this.sendQueue.poll();
                        if (bArrPoll != null) {
                            int length2 = bArrPoll.length;
                            long j2 = length2;
                            RealTimeLogMtopUploader.access$414(j2);
                            this.queueSize -= j2;
                            Log.w(TAG, String.format("[Data Lost] Queue is full. Remove data(len=%d) from Queue(len=%d, count=%d)", Integer.valueOf(length2), Long.valueOf(this.queueSize), Integer.valueOf(this.sendQueue.size())));
                        }
                    }
                    return true;
                }
                Log.e(TAG, "Failed to add compressData to Queue!!! Data Lost. len:" + bArrCompress.length);
                RealTimeLogMtopUploader.access$414((long) bArrCompress.length);
            }
            return false;
        }
    }

    @Nullable
    public static byte[] compress(String paramString) {
        if (paramString == null) {
            return null;
        }
        Deflater deflater = new Deflater(1);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
                try {
                    deflaterOutputStream.write(paramString.getBytes("UTF-8"));
                    deflaterOutputStream.flush();
                    deflaterOutputStream.close();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    deflaterOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException e) {
            Log.e(TAG, "compress error", e);
            return null;
        }
    }
}
