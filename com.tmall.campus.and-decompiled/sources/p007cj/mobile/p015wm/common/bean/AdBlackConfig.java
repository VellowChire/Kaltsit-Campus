package p007cj.mobile.p015wm.common.bean;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.List;
import p007cj.mobile.p015wm.dexc;

/* JADX INFO: loaded from: classes.dex */
public class AdBlackConfig {
    public String creativeIdsUrl;
    public List<String> sensitiveWord;

    public String getCreativeIdsUrl() {
        return this.creativeIdsUrl;
    }

    public List<String> getSensitiveWord() {
        return this.sensitiveWord;
    }

    public void setCreativeIdsUrl(String str) {
        this.creativeIdsUrl = str;
    }

    public void setSensitiveWord(List<String> list) {
        this.sensitiveWord = list;
    }

    public String toString() {
        return dexc.dexa("BeCmbdlDpogjh|tfotjujwfXpse>") + this.sensitiveWord + dexc.dexa("-!dsfbujwfJetVsm>(") + this.creativeIdsUrl + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
