package android.taobao.windvane.cache;

import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import com.taobao.android.tbexecutor.tbhandler.HandlerThreadFactory;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class WVMemoryCache {
    public static WVMemoryCache mMemoryCache;
    public HashMap<String, WVMemoryCacheInfo> mCachedInfos = null;
    public Handler mHandler;

    public static synchronized WVMemoryCache getInstance() {
        try {
            if (mMemoryCache == null) {
                mMemoryCache = new WVMemoryCache();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mMemoryCache;
    }

    public WVMemoryCache() {
        try {
            HandlerThread handlerThread = HandlerThreadFactory.handlerThread("WindVane");
            if (!handlerThread.isAlive()) {
                handlerThread.start();
            }
            this.mHandler = new Handler(handlerThread.getLooper());
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public WVMemoryCacheInfo getMemoryCacheByUrlForHtml(String str) {
        WVMemoryCacheInfo wVMemoryCacheInfo;
        WVMemoryCacheInfo wVMemoryCacheInfo2 = null;
        if (this.mCachedInfos == null || str == null) {
            return null;
        }
        try {
            wVMemoryCacheInfo = this.mCachedInfos.get(WVUrlUtil.formatNoQueryUrl(str));
        } catch (Throwable th) {
            th = th;
        }
        if (wVMemoryCacheInfo == null) {
            return null;
        }
        try {
            Uri uri = Uri.parse(str);
            Uri uri2 = Uri.parse(wVMemoryCacheInfo.realUrl);
            Set<String> queryParameterNames = uri2.getQueryParameterNames();
            Iterator<String> it = uri2.getQueryParameterNames().iterator();
            while (true) {
                if (!it.hasNext()) {
                    wVMemoryCacheInfo2 = wVMemoryCacheInfo;
                    break;
                }
                String next = it.next();
                if (queryParameterNames.contains(next)) {
                    String queryParameter = uri.getQueryParameter(next);
                    String queryParameter2 = uri2.getQueryParameter(next);
                    if (!queryParameter.equals(queryParameter2)) {
                        TaoLog.m19e("WVMemoryCache", "param don't match, query=" + next + " ,targetParam=" + queryParameter + " ,cachedParam=" + queryParameter2);
                        break;
                    }
                } else {
                    TaoLog.m19e("WVMemoryCache", "param key don't match, query=" + next + " ,targetQueryParams=" + queryParameterNames);
                    break;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            wVMemoryCacheInfo2 = wVMemoryCacheInfo;
            TaoLog.m19e("WVMemoryCache", "getMemoryCacheByUrlForHtml error!");
            th.printStackTrace();
        }
        return wVMemoryCacheInfo2;
    }

    public WVMemoryCacheInfo getMemoryCacheByUrl(String str) {
        HashMap<String, WVMemoryCacheInfo> map = this.mCachedInfos;
        if (map == null || str == null) {
            return null;
        }
        return map.get(WVUrlUtil.formatNoQueryUrl(str));
    }

    public void clearCacheByUrl(String str) {
        HashMap<String, WVMemoryCacheInfo> map = this.mCachedInfos;
        if (map == null || !map.containsKey(str)) {
            return;
        }
        TaoLog.m17d("WVMemoryCache", "clearCacheByUrl url=" + str + ",realUrl=" + this.mCachedInfos.remove(str).realUrl);
    }
}
