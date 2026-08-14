package com.mxchip.sdk.nordicmesh.transport;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public abstract class MeshMessage {
    protected Message mMessage;
    byte[] mParameters;
    private final int mAszmic = 0;
    protected Integer messageTtl = null;

    public abstract int getAid();

    public abstract int getAkf();

    public final int getAszmic() {
        return 0;
    }

    public abstract int getOpCode();

    public abstract byte[] getParameters();

    public Message getMessage() {
        return this.mMessage;
    }

    public final int getParametersLength() {
        if (getParameters() == null) {
            return 0;
        }
        return getParameters().length;
    }

    public void setMessage(@NonNull Message message) {
        this.mMessage = message;
    }

    public int getSrc() {
        return this.mMessage.getSrc();
    }

    public int getDst() {
        return this.mMessage.getDst();
    }

    public Integer getMessageTtl() {
        return this.messageTtl;
    }

    public void setMessageTtl(Integer num) {
        this.messageTtl = num;
    }
}
