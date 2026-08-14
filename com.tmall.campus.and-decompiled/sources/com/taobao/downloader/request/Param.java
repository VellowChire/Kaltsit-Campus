package com.taobao.downloader.request;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes6.dex */
public class Param {
    public String bizId;
    public String description;
    public int downloadStrategy;
    public String fileStorePath;
    public boolean notificationUI;
    public int notificationVisibility;
    public String title;
    public int priority = 10;
    public int network = 7;
    public int callbackCondition = 1;
    public int callbackType = 1;
    public boolean askIfNetLimit = false;
    public int retryTimes = 3;
    public boolean useCache = true;
    public String from = "";

    public String toString() {
        return "DownloadParams{priority=" + this.priority + ", network=" + this.network + ", callbackCondition=" + this.callbackCondition + ", callbackType=" + this.callbackType + ", fileStorePath='" + this.fileStorePath + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
