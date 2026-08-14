package com.alibaba.idst.nui;

/* JADX INFO: loaded from: classes2.dex */
public final class AsrResult {
    public String allResponse;
    public String asrResult;
    public boolean finish;
    public int resultCode;

    public AsrResult(boolean finish, int resultCode, String result, String response) {
        this.finish = finish;
        this.resultCode = resultCode;
        this.asrResult = result;
        this.allResponse = response;
    }
}
