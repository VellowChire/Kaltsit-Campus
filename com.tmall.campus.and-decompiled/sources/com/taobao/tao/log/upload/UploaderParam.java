package com.taobao.tao.log.upload;

import android.content.Context;
import com.taobao.android.tlog.protocol.model.CommandInfo;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class UploaderParam extends CommandInfo {
    public Map<String, String> params;
    public Context context = null;
    public String appVersion = null;
    public String logFilePathTmp = null;
    public String fileContentType = null;

    public void build(CommandInfo info) {
        if (info != null) {
            this.appKey = info.appKey;
            this.appId = info.appId;
            this.userId = info.userId;
            this.serviceId = info.serviceId;
            this.requestId = info.requestId;
            this.replyId = info.replyId;
            this.sessionId = info.sessionId;
            this.replyCode = info.replyCode;
            this.replyMessage = info.replyMessage;
            this.opCode = info.opCode;
            this.data = info.data;
        }
    }
}
