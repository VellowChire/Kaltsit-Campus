package com.beizi.fusion.model;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class ChannelBidResult {
    private String bidType;
    private String channelName;
    private double ecpm;
    private int reason;

    public String getBidType() {
        return this.bidType;
    }

    public String getChannelName() {
        return this.channelName;
    }

    public double getEcpm() {
        return this.ecpm;
    }

    public int getReason() {
        return this.reason;
    }

    public void setBidType(String str) {
        this.bidType = str;
    }

    public void setChannelName(String str) {
        this.channelName = str;
    }

    public void setEcpm(double d) {
        this.ecpm = d;
    }

    public void setReason(int i) {
        this.reason = i;
    }

    public String toString() {
        return "ChannelBidResult{ecpm=" + this.ecpm + ", channelName='" + this.channelName + DinamicTokenizer.TokenSQ + ", bidType='" + this.bidType + DinamicTokenizer.TokenSQ + ", reason=" + this.reason + DinamicTokenizer.TokenRBR;
    }
}
