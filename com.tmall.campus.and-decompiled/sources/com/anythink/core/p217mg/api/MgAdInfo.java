package com.anythink.core.p217mg.api;

import com.anythink.core.api.ATAdConst;
import com.anythink.core.common.p202v.C5205s;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public class MgAdInfo {
    private ATAdConst.CURRENCY currency = ATAdConst.CURRENCY.USD;
    private double ecpm;

    public void setEcpm(double d) {
        this.ecpm = d;
    }

    public void setCurrency(ATAdConst.CURRENCY currency) {
        this.currency = currency;
    }

    public double getEcpm() {
        return this.ecpm;
    }

    public double getEcpm(ATAdConst.CURRENCY currency) {
        return C5205s.m14709a(this.ecpm, this.currency, currency);
    }

    public double getUSDEcpm() {
        return getEcpm(ATAdConst.CURRENCY.USD);
    }

    public ATAdConst.CURRENCY getCurrency() {
        return this.currency;
    }

    public static boolean isMgAdInfoValid(MgAdInfo mgAdInfo) {
        return mgAdInfo != null && mgAdInfo.getEcpm() > 0.0d;
    }

    public String toString() {
        return "MgAdInfo{ecpm=" + this.ecpm + ", currency=" + this.currency + DinamicTokenizer.TokenRBR;
    }
}
