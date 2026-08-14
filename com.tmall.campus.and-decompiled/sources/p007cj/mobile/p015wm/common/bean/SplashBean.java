package p007cj.mobile.p015wm.common.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class SplashBean {
    public String wmDesc;
    public String wmTitle;

    public SplashBean(String str, String str2) {
        this.wmTitle = str;
        this.wmDesc = str2;
    }

    public String getWmDesc() {
        return this.wmDesc;
    }

    public String getWmTitle() {
        return this.wmTitle;
    }

    public void setWmDesc(String str) {
        this.wmDesc = str;
    }

    public void setWmTitle(String str) {
        this.wmTitle = str;
    }

    public String toString() {
        return dexc.dexa("TqmbtiCfbo|xnUjumf>(") + this.wmTitle + DinamicTokenizer.TokenSQ + dexc.dexa("-!xnEftd>(") + this.wmDesc + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
