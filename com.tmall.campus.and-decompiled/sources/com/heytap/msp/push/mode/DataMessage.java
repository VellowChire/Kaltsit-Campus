package com.heytap.msp.push.mode;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes4.dex */
public class DataMessage extends BaseMode {
    private String mAppPackage;
    private String mContent;
    private String mDescription;
    private String mMessageID;
    private int mNotifyID;
    private String mTaskID = "";
    private String mTitle;

    public String getAppPackage() {
        return this.mAppPackage;
    }

    public String getContent() {
        return this.mContent;
    }

    public String getDescription() {
        return this.mDescription;
    }

    public String getMessageID() {
        return this.mMessageID;
    }

    public int getNotifyID() {
        return this.mNotifyID;
    }

    public String getTaskID() {
        return this.mTaskID;
    }

    public String getTitle() {
        return this.mTitle;
    }

    @Override // com.heytap.msp.push.mode.BaseMode
    public int getType() {
        return 4103;
    }

    public void setAppPackage(String str) {
        this.mAppPackage = str;
    }

    public void setContent(String str) {
        this.mContent = str;
    }

    public void setDescription(String str) {
        this.mDescription = str;
    }

    public void setMessageID(String str) {
        this.mMessageID = str;
    }

    public void setNotifyID(int i) {
        this.mNotifyID = i;
    }

    public void setTaskID(int i) {
        this.mTaskID = i + "";
    }

    public void setTaskID(String str) {
        this.mTaskID = str;
    }

    public void setTitle(String str) {
        this.mTitle = str;
    }

    public String toString() {
        return "DataMessage{mMessageID='" + this.mMessageID + DinamicTokenizer.TokenSQ + "mAppPackage='" + this.mAppPackage + DinamicTokenizer.TokenSQ + ", mTaskID='" + this.mTaskID + DinamicTokenizer.TokenSQ + "mTitle='" + this.mTitle + DinamicTokenizer.TokenSQ + "mNotifyID='" + this.mNotifyID + DinamicTokenizer.TokenSQ + ", mContent='" + this.mContent + DinamicTokenizer.TokenSQ + ", mDescription='" + this.mDescription + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
