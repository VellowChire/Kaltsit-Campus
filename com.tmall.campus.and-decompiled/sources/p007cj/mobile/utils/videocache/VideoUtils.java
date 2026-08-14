package p007cj.mobile.utils.videocache;

import android.content.Context;
import com.luck.picture.lib.config.FileSizeUnit;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: loaded from: classes.dex */
public class VideoUtils {
    public static HttpProxyCacheServer proxy;

    public static HttpProxyCacheServer getProxy(Context context) {
        if (proxy == null) {
            proxy = new VideoUtils().newProxy(context);
        }
        return proxy;
    }

    private HttpProxyCacheServer newProxy(Context context) {
        return new HttpProxyCacheServer.Builder(context).maxCacheSize(FileSizeUnit.f59738GB).maxCacheFilesCount(20).build();
    }
}
