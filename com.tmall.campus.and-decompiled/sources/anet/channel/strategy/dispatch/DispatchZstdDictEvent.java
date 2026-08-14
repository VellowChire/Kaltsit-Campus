package anet.channel.strategy.dispatch;

/* JADX INFO: loaded from: classes.dex */
public class DispatchZstdDictEvent {
    public String LatestDictionaryStr;
    public String contentEncodeStr;
    public String urlKey;
    public String useAsDictionaryStr;

    public DispatchZstdDictEvent(boolean z, String str, String str2, String str3, String str4) {
        this.urlKey = null;
        this.contentEncodeStr = str2;
        this.useAsDictionaryStr = str3;
        this.LatestDictionaryStr = str4;
        if (z) {
            this.urlKey = str;
        }
    }
}
