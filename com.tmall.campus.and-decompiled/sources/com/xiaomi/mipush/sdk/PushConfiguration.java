package com.xiaomi.mipush.sdk;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.xiaomi.push.service.module.PushChannelRegion;

/* JADX INFO: loaded from: classes8.dex */
public class PushConfiguration {
    public PushChannelRegion mRegion = PushChannelRegion.China;
    public boolean mOpenHmsPush = false;
    public boolean mOpenFCMPush = false;
    public boolean mOpenCOSPush = false;
    public boolean mOpenFTOSPush = false;

    public boolean getOpenCOSPush() {
        return this.mOpenCOSPush;
    }

    public boolean getOpenFCMPush() {
        return this.mOpenFCMPush;
    }

    public boolean getOpenFTOSPush() {
        return this.mOpenFTOSPush;
    }

    public boolean getOpenHmsPush() {
        return this.mOpenHmsPush;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PushConfiguration{");
        stringBuffer.append("Region:");
        PushChannelRegion pushChannelRegion = this.mRegion;
        stringBuffer.append(pushChannelRegion == null ? "null" : pushChannelRegion.name());
        stringBuffer.append(",mOpenHmsPush:" + this.mOpenHmsPush);
        stringBuffer.append(",mOpenFCMPush:" + this.mOpenFCMPush);
        stringBuffer.append(",mOpenCOSPush:" + this.mOpenCOSPush);
        stringBuffer.append(",mOpenFTOSPush:" + this.mOpenFTOSPush);
        stringBuffer.append(DinamicTokenizer.TokenRBR);
        return stringBuffer.toString();
    }
}
