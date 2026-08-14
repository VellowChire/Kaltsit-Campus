package mtopsdk.ssrcore.callback;

import com.taobao.mtop.SsrRequest;
import java.util.List;
import java.util.Map;
import mtopsdk.mtop.common.MtopListener;

/* JADX INFO: loaded from: classes8.dex */
public interface SsrCallbackListener extends MtopListener {
    void onFinish(SsrFinishEvent ssrFinishEvent);

    void onReceiveData(SsrRequest ssrRequest, byte[] bArr);

    void onResponse(SsrRequest ssrRequest, int i, Map<String, List<String>> map);
}
