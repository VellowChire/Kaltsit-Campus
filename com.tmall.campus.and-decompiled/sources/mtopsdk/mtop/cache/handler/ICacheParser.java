package mtopsdk.mtop.cache.handler;

import android.os.Handler;
import mtopsdk.mtop.domain.ResponseSource;

/* JADX INFO: loaded from: classes8.dex */
public interface ICacheParser {
    void parse(ResponseSource responseSource, Handler handler);
}
