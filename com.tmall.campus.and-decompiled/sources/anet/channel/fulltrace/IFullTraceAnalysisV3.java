package anet.channel.fulltrace;

import anet.channel.statist.RequestStatistic;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface IFullTraceAnalysisV3 {

    public interface ISpan<T> {
        T getSpan();
    }

    ISpan createRequest(Map<String, String> map);

    void finishRequest(ISpan iSpan, RequestStatistic requestStatistic);

    void log(ISpan iSpan, String str, String str2);

    void recordAppStatus(String str, String str2);
}
