package com.taobao.orange.model;

import anet.channel.statist.Dimension;
import anet.channel.statist.Monitor;
import anet.channel.statist.StatObject;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
@Monitor(module = "private_orange", monitorPoint = "index_ack")
public class IndexAckDO extends StatObject implements Serializable {

    @Dimension
    public String indexId;

    @Dimension
    public String md5;

    @Dimension
    public String updateTime;

    public IndexAckDO() {
    }

    public IndexAckDO(String str, String str2, String str3) {
        this.indexId = str;
        this.updateTime = str2;
        this.md5 = str3;
    }

    public String toString() {
        return "IndexAckDO{indexId='" + this.indexId + DinamicTokenizer.TokenSQ + ", updateTime='" + this.updateTime + DinamicTokenizer.TokenSQ + ", md5='" + this.md5 + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
