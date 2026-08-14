package com.taobao.downloader.request.task;

import android.text.TextUtils;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.downloader.request.Item;
import com.taobao.downloader.request.Param;
import com.taobao.downloader.util.MonitorUtil;
import java.io.File;
import java.net.URL;

/* JADX INFO: loaded from: classes6.dex */
public class SingleTask {
    public MonitorUtil.DownloadStat downloadStat;
    public int errorCode;
    public String errorMsg;
    public Item item;
    public Param param;
    public RetryStrategy retryStrategy = new RetryStrategy();
    public String storeDir;
    public String storeFilePath;
    public boolean success;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SingleTask)) {
            return false;
        }
        SingleTask singleTask = (SingleTask) obj;
        Item item = this.item;
        if (item == null ? singleTask.item != null : !item.equals(singleTask.item)) {
            return false;
        }
        String str = this.storeDir;
        String str2 = singleTask.storeDir;
        if (str != null) {
            if (str.equals(str2)) {
                return true;
            }
        } else if (str2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        Item item = this.item;
        int iHashCode = (item != null ? item.hashCode() : 0) * 31;
        String str = this.storeDir;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return super.toString() + "@Task{success=" + this.success + ", errorCode=" + this.errorCode + ", errorMsg='" + this.errorMsg + DinamicTokenizer.TokenSQ + ", item=" + this.item + ", storeDir='" + this.storeDir + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }

    public String getFileName() {
        if (!TextUtils.isEmpty(this.item.name)) {
            return this.item.name;
        }
        try {
            return new File(new URL(this.item.url).getFile()).getName();
        } catch (Throwable unused) {
            return this.item.url;
        }
    }

    public class RetryStrategy {
        public int connectError;
        public int readStreamError;

        public RetryStrategy() {
        }

        public void increaseError(boolean z) {
            if (z) {
                this.connectError++;
            } else {
                this.readStreamError++;
            }
        }
    }
}
