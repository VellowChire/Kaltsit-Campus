package com.alibaba.android.ultron.trade.event.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class ChangeQuantityEventModel implements Serializable {
    private String max;
    private String min;
    private String quantity;
    private String step;

    public String getMin() {
        return this.min;
    }

    public void setMin(String str) {
        this.min = str;
    }

    public String getMax() {
        return this.max;
    }

    public void setMax(String str) {
        this.max = str;
    }

    public String getStep() {
        return this.step;
    }

    public void setStep(String str) {
        this.step = str;
    }

    public String getQuantity() {
        return this.quantity;
    }

    public void setQuantity(String str) {
        this.quantity = str;
    }
}
