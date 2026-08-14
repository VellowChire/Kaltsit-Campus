package com.taobao.downloader.download.protocol;

import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.task.SingleTask;

/* JADX INFO: loaded from: classes6.dex */
public class DLConfig {
    public static int DEFAULT_CONNECT_TIMEOUT = 10000;
    public static int DEFAULT_READSTREAM_TIMEOUT = 15000;
    public static int LARGE_BUFFER_SIZE = 32768;
    public static boolean REDIRECTABLE = false;
    public int MAX_CONNECT_FAIL_TIMES;
    public int MAX_READSTREAM_FAIL_TIMES;
    public int connectFailTime;
    public Item item;

    public DLConfig(SingleTask singleTask) {
        this.MAX_CONNECT_FAIL_TIMES = 3;
        this.MAX_READSTREAM_FAIL_TIMES = 3;
        this.item = singleTask.item;
        int i = singleTask.param.retryTimes;
        if (i > 0) {
            this.MAX_CONNECT_FAIL_TIMES = i;
            this.MAX_READSTREAM_FAIL_TIMES = i;
        }
    }

    public int getConnectTimeout() {
        return DEFAULT_CONNECT_TIMEOUT;
    }

    public int getReadTimeout() {
        long j = this.item.size;
        if (0 == j) {
            return DEFAULT_READSTREAM_TIMEOUT * 10;
        }
        int i = (int) (j / 10);
        int i2 = DEFAULT_READSTREAM_TIMEOUT;
        return i > i2 ? i : i2;
    }

    public boolean isLastConnect() {
        return this.MAX_CONNECT_FAIL_TIMES - this.connectFailTime == 1;
    }

    public int getConnectFailTime() {
        return this.connectFailTime;
    }
}
