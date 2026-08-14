package android.taobao.windvane.extra.p001uc;

import android.taobao.windvane.config.WVCommonConfig;
import com.taobao.mtop.IssrService;
import com.taobao.mtop.SsrAdapter;

/* JADX INFO: loaded from: classes.dex */
public class MtopSsrServiceFactory {
    public static IssrService createSsrService() {
        if (WVCommonConfig.commonConfig.enableChunkCache) {
            return new FirstTruckCacheSSRService();
        }
        return SsrAdapter.getService();
    }
}
