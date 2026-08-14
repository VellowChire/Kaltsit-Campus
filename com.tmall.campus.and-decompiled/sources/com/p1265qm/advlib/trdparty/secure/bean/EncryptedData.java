package com.p1265qm.advlib.trdparty.secure.bean;

/* JADX INFO: loaded from: classes6.dex */
public class EncryptedData {
    private byte[] encodedData;
    private String exceptionInfo;
    private int resultCode;

    public EncryptedData(int resultCode) {
        this.resultCode = resultCode;
    }

    public byte[] getEncodedData() {
        return this.encodedData;
    }

    public String getExceptionInfo() {
        return this.exceptionInfo;
    }

    public int getResultCode() {
        return this.resultCode;
    }

    public void setEncodedData(byte[] encodedData) {
        this.encodedData = encodedData;
    }

    public void setExceptionInfo(String exceptionName) {
        this.exceptionInfo = exceptionName;
    }

    public void setResultCode(int resultCode) {
        this.resultCode = resultCode;
    }
}
