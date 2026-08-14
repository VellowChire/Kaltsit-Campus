package com.alibaba.dingpaas.aim;

/* JADX INFO: loaded from: classes2.dex */
public interface AIMTraceListener {
    void onCommitBasePoint(AIMFullLinkPointBase aIMFullLinkPointBase);

    void onCommitConvPoint(AIMFullLinkPointConv aIMFullLinkPointConv);

    void onCommitMsgPoint(AIMFullLinkPointMsg aIMFullLinkPointMsg);
}
