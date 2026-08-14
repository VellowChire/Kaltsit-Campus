package android.taobao.windvane;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
public class WVPerformanceConfig {
    public String jsErrorRatio = "1.00";
    public boolean isOpenFSP = false;
    public boolean isOpenH5PP = true;
    public boolean isOpenUserPP = true;
    public boolean isOpenH5_2 = true;
    public String fSPFilterAnimation = "true";
    public boolean openHA = true;
    public boolean onlyBkpg = false;
    public boolean closeUCHA = false;
    public boolean filterIllegalUrl = true;

    public void setOpenFSP(boolean z) {
        this.isOpenFSP = z;
    }

    public void setOpenH5_2(boolean z) {
        this.isOpenH5_2 = z;
    }

    public void setOpenH5PP(boolean z) {
        this.isOpenH5PP = z;
    }

    public void setOpenUserPP(boolean z) {
        this.isOpenUserPP = z;
    }

    public void setfSPFilterAnimation(String str) {
        this.fSPFilterAnimation = str;
    }

    public boolean isOpenFSP() {
        return this.isOpenFSP;
    }

    public boolean isOpenH5PP() {
        return this.isOpenH5PP;
    }

    public boolean isOpenUserPP() {
        return this.isOpenUserPP;
    }

    public boolean isOpenH5_2() {
        return this.isOpenH5_2;
    }

    public String getfSPFilterAnimation() {
        return this.fSPFilterAnimation;
    }

    public boolean isOpenHA() {
        return this.openHA;
    }

    public void setOnlyBkpg(boolean z) {
        this.onlyBkpg = z;
    }

    public void setCloseUCHA(boolean z) {
        this.closeUCHA = z;
    }

    public boolean closeUCHA() {
        return this.closeUCHA;
    }

    public void setJsErrorRatio(String str) {
        this.jsErrorRatio = str;
    }

    public String getJsErrorRatio() {
        return this.jsErrorRatio;
    }

    public void setFilterIllegalUrl(boolean z) {
        this.filterIllegalUrl = z;
    }

    public boolean isFilterIllegalUrl() {
        return this.filterIllegalUrl;
    }

    public String toString() {
        return "WVPerformanceConfig{jsErrorRatio='" + this.jsErrorRatio + DinamicTokenizer.TokenSQ + ", isOpenFSP=" + this.isOpenFSP + ", isOpenH5PP=" + this.isOpenH5PP + ", isOpenUserPP=" + this.isOpenUserPP + ", isOpenH5_2=" + this.isOpenH5_2 + ", fSPFilterAnimation='" + this.fSPFilterAnimation + DinamicTokenizer.TokenSQ + ", openHA=" + this.openHA + ", onlyBkpg=" + this.onlyBkpg + ", isFilterIllegalUrl=" + this.filterIllegalUrl + ", closeUCHA=" + this.closeUCHA + DinamicTokenizer.TokenRBR;
    }
}
