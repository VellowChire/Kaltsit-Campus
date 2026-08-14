package p007cj.mobile.utils.videocache;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes.dex */
public class SourceInfo {
    public final int length;
    public final String mime;
    public final String url;

    public SourceInfo(String str, int i, String str2) {
        this.url = str;
        this.length = i;
        this.mime = str2;
    }

    public String toString() {
        return "SourceInfo{url='" + this.url + DinamicTokenizer.TokenSQ + ", length=" + this.length + ", mime='" + this.mime + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
