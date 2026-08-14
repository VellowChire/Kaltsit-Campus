package com.taobao.android.abilitykit;

/* JADX INFO: loaded from: classes6.dex */
public class AKAbilityError {
    private int ErrorId;
    private String errorMsg;

    public AKAbilityError(int i, String str) {
        this.ErrorId = i;
        this.errorMsg = str;
    }

    public int getErrorId() {
        return this.ErrorId;
    }

    public void setErrorId(int i) {
        this.ErrorId = i;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }
}
