package com.kwad.sdk.api.model.liveModel;

import androidx.annotation.Keep;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@Keep
public class KsCouponInfo implements Serializable {
    private static final long serialVersionUID = 2072285066847893997L;
    private String displayBase;
    private String displayType;
    private String displayValue;
    private String endFetchTime;
    private String startFetchTime;

    public void setDisplayType(String str) {
        this.displayType = str;
    }

    public void setDisplayBase(String str) {
        this.displayBase = str;
    }

    public void setDisplayValue(String str) {
        this.displayValue = str;
    }

    public void setStartFetchTime(String str) {
        this.startFetchTime = str;
    }

    public void setEndFetchTime(String str) {
        this.endFetchTime = str;
    }

    public String getDisplayType() {
        return this.displayType;
    }

    public String getDisplayBase() {
        return this.displayBase;
    }

    public String getDisplayValue() {
        return this.displayValue;
    }

    public String getStartFetchTime() {
        return this.startFetchTime;
    }

    public String getEndFetchTime() {
        return this.endFetchTime;
    }

    public String toString() {
        return "KsCouponInfo{displayType='" + this.displayType + DinamicTokenizer.TokenSQ + ", displayBase='" + this.displayBase + DinamicTokenizer.TokenSQ + ", displayValue='" + this.displayValue + DinamicTokenizer.TokenSQ + ", startFetchTime='" + this.startFetchTime + DinamicTokenizer.TokenSQ + ", endFetchTime='" + this.endFetchTime + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
