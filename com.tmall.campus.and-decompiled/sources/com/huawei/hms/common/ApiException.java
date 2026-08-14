package com.huawei.hms.common;

import com.huawei.hms.support.api.client.Status;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: loaded from: classes5.dex */
public class ApiException extends Exception {
    protected final Status mStatus;

    public ApiException(Status status) {
        StringBuilder sb = new StringBuilder();
        sb.append(status.getStatusCode());
        sb.append(ResponseProtocolType.COMMENT);
        sb.append(status.getStatusMessage() != null ? status.getStatusMessage() : "");
        super(sb.toString());
        this.mStatus = status;
    }

    public int getStatusCode() {
        return this.mStatus.getStatusCode();
    }

    @Deprecated
    public String getStatusMessage() {
        return this.mStatus.getStatusMessage();
    }
}
