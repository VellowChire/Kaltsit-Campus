package android.taobao.windvane.extra.p001uc.prefetch;

import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;

/* JADX INFO: loaded from: classes.dex */
public class ResourcePrefetch {
    public static final ResourcePrefetch INSTANCE = new ResourcePrefetch();

    public static ResourcePrefetch getInstance() {
        return INSTANCE;
    }

    @Deprecated
    public void prefetch(ResourceRequest resourceRequest) {
        RVLLog.log(RVLLevel.Warn, "WindVane/Prefetch", "prefetch is deprecated");
    }
}
