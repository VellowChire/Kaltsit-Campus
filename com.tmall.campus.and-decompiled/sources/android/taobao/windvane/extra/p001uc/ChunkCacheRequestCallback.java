package android.taobao.windvane.extra.p001uc;

import com.taobao.mtop.IssrRequestCallback;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface ChunkCacheRequestCallback extends IssrRequestCallback {
    void onCustomCallback(int i, Object... objArr);

    void onNetworkResponse(int i, Map<String, List<String>> map);
}
