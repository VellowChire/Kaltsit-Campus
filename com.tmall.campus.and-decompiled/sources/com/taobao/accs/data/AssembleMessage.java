package com.taobao.accs.data;

import android.text.TextUtils;
import anet.channel.appmonitor.AppMonitor;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.p1451ut.monitor.AssembleMonitor;
import com.taobao.accs.utl.ALog;
import java.util.Comparator;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.android.agoo.common.EncryptUtil;

/* JADX INFO: loaded from: classes6.dex */
public class AssembleMessage {
    private static final int DEFAULT_ASSEMBLE_TIMEOUT = 30000;
    private static final char[] DIGITS_LOWER = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public static final int SPLITTED_DATA_INDEX = 17;
    public static final int SPLITTED_DATA_MD5 = 18;
    public static final int SPLITTED_DATA_NUMS = 16;
    public static final int SPLITTED_TIME_OUT = 15;
    private static final int STATUS_COMPLETE = 2;
    private static final int STATUS_FAIL = 3;
    private static final int STATUS_TIMEOUT = 1;
    private static final int STATUS_VALID = 0;
    private static final String TAG = "AssembleMessage";
    private String dataId;
    private String dataMd5;
    private int dataNums;
    private long firstDataBurstTime;
    private ScheduledFuture<?> timeoutFuture;
    private volatile int status = 0;
    private Map<Integer, byte[]> burstMessages = new TreeMap(new Comparator<Integer>() { // from class: com.taobao.accs.data.AssembleMessage.1
        @Override // java.util.Comparator
        public int compare(Integer num, Integer num2) {
            return num.intValue() - num2.intValue();
        }
    });

    public AssembleMessage(String str, int i, String str2) {
        this.dataId = str;
        this.dataNums = i;
        this.dataMd5 = str2;
    }

    public void setTimeOut(long j) {
        if (j <= 0) {
            j = 30000;
        }
        this.timeoutFuture = ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new Runnable() { // from class: com.taobao.accs.data.AssembleMessage.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (AssembleMessage.this) {
                    try {
                        if (AssembleMessage.this.status == 0) {
                            ALog.m78456e(AssembleMessage.TAG, "timeout", "dataId", AssembleMessage.this.dataId);
                            AssembleMessage.this.status = 1;
                            AssembleMessage.this.burstMessages.clear();
                            AppMonitor.getInstance().commitStat(new AssembleMonitor(AssembleMessage.this.dataId, String.valueOf(AssembleMessage.this.status)));
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }, j, TimeUnit.MILLISECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] putBurst(int i, int i2, byte[] bArr) {
        long length;
        long jCurrentTimeMillis;
        if (ALog.isPrintLog(ALog.Level.D)) {
            ALog.m78454d(TAG, "putBurst", "dataId", this.dataId, "index", Integer.valueOf(i));
        }
        byte[] bArr2 = null;
        if (i2 != this.dataNums) {
            ALog.m78456e(TAG, "putBurst fail as burstNums not match", new Object[0]);
            return null;
        }
        if (i < 0 || i >= i2) {
            ALog.m78456e(TAG, "putBurst fail as burstIndex invalid", new Object[0]);
            return null;
        }
        synchronized (this) {
            try {
                if (this.status == 0) {
                    if (this.burstMessages.get(Integer.valueOf(i)) != null) {
                        ALog.m78456e(TAG, "putBurst fail as exist old", new Object[0]);
                        return null;
                    }
                    if (this.burstMessages.isEmpty()) {
                        this.firstDataBurstTime = System.currentTimeMillis();
                    }
                    this.burstMessages.put(Integer.valueOf(i), bArr);
                    if (this.burstMessages.size() == this.dataNums) {
                        byte[] bArr3 = null;
                        for (byte[] bArr4 : this.burstMessages.values()) {
                            if (bArr3 == null) {
                                bArr3 = bArr4;
                            } else {
                                byte[] bArr5 = new byte[bArr3.length + bArr4.length];
                                System.arraycopy(bArr3, 0, bArr5, 0, bArr3.length);
                                System.arraycopy(bArr4, 0, bArr5, bArr3.length, bArr4.length);
                                bArr3 = bArr5;
                            }
                        }
                        if (!TextUtils.isEmpty(this.dataMd5)) {
                            String str = new String(encodeHex(EncryptUtil.md5(bArr3)));
                            if (this.dataMd5.equals(str)) {
                                bArr2 = bArr3;
                            } else {
                                ALog.m78460w(TAG, "putBurst fail", "dataId", this.dataId, "dataMd5", this.dataMd5, "finalDataMd5", str);
                                this.status = 3;
                            }
                        }
                        if (bArr2 != null) {
                            length = bArr2.length;
                            jCurrentTimeMillis = System.currentTimeMillis() - this.firstDataBurstTime;
                            this.status = 2;
                            ALog.m78457i(TAG, "putBurst completed", "dataId", this.dataId, "length", Long.valueOf(length), "cost", Long.valueOf(jCurrentTimeMillis));
                        } else {
                            length = 0;
                            jCurrentTimeMillis = 0;
                        }
                        AssembleMonitor assembleMonitor = new AssembleMonitor(this.dataId, String.valueOf(this.status));
                        assembleMonitor.assembleLength = length;
                        assembleMonitor.assembleTimes = jCurrentTimeMillis;
                        AppMonitor.getInstance().commitStat(assembleMonitor);
                        this.burstMessages.clear();
                        ScheduledFuture<?> scheduledFuture = this.timeoutFuture;
                        if (scheduledFuture != null) {
                            scheduledFuture.cancel(false);
                        }
                        return bArr2;
                    }
                } else {
                    ALog.m78456e(TAG, "putBurst fail", "status", Integer.valueOf(this.status));
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static char[] encodeHex(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        int i = 0;
        for (byte b : bArr) {
            int i2 = i + 1;
            char[] cArr2 = DIGITS_LOWER;
            cArr[i] = cArr2[(b & 240) >>> 4];
            i += 2;
            cArr[i2] = cArr2[b & 15];
        }
        return cArr;
    }
}
