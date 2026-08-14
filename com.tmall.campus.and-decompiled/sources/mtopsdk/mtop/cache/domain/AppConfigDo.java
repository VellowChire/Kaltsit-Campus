package mtopsdk.mtop.cache.domain;

import java.io.Serializable;

/* JADX INFO: loaded from: classes8.dex */
public class AppConfigDo implements Serializable {
    public String appConf;
    public long appConfigVersion;

    public AppConfigDo(String str, long j) {
        this.appConf = str;
        this.appConfigVersion = j;
    }
}
