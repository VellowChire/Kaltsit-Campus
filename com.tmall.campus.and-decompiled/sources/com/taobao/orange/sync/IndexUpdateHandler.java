package com.taobao.orange.sync;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.util.AndroidUtil;
import com.taobao.orange.util.OLog;
import java.io.Serializable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class IndexUpdateHandler {
    public static boolean disableTaobaoClientIndexCheckUpd = true;
    public static volatile long lastIndexUpdTime;
    public static final Set<IndexUpdateInfo> mCurIndexUpdInfo = new HashSet();

    public static void checkIndexUpdate(final String str, final String str2) {
        if (AndroidUtil.isTaobaoPackage(GlobalOrange.context) && disableTaobaoClientIndexCheckUpd) {
            OLog.m78566w("IndexUpdateHandler", "checkIndexUpdate skip as in com.taobao.taobao package", new Object[0]);
            return;
        }
        synchronized (IndexUpdateHandler.class) {
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - lastIndexUpdTime <= 20000) {
                    OLog.m78566w("IndexUpdateHandler", "checkIndexUpdate too frequently, interval should more than 20s", new Object[0]);
                    return;
                }
                lastIndexUpdTime = jCurrentTimeMillis;
                OLog.m78563i("IndexUpdateHandler", "checkIndexUpdate", "appIndexVersion", str, "versionIndexVersion", str2);
                OThreadFactory.execute(new Runnable() { // from class: com.taobao.orange.sync.IndexUpdateHandler.1
                    @Override // java.lang.Runnable
                    public void run() {
                        IndexUpdateHandler.updateIndex(new BaseAuthRequest<String>(null, false, GlobalOrange.indexDiff == 0 ? "/checkUpdate" : "/checkProbe") { // from class: com.taobao.orange.sync.IndexUpdateHandler.1.1
                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String getReqPostBody() {
                                return null;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public String parseResContent(String str3) {
                                return str3;
                            }

                            @Override // com.taobao.orange.sync.BaseAuthRequest
                            public Map<String, String> getReqParams() {
                                HashMap map = new HashMap();
                                map.put("clientAppIndexVersion", str);
                                map.put("clientVersionIndexVersion", str2);
                                return map;
                            }
                        }.syncRequest(), true);
                    }
                });
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void updateIndex(String str, boolean z) {
        try {
            IndexUpdateInfo indexUpdInfo = parseIndexUpdInfo(str, z);
            if (indexUpdInfo == null || !indexUpdInfo.checkValid()) {
                return;
            }
            Set<IndexUpdateInfo> set = mCurIndexUpdInfo;
            synchronized (set) {
                try {
                    if (!set.add(indexUpdInfo)) {
                        if (OLog.isPrintLog(0)) {
                            OLog.m78564v("IndexUpdateHandler", "updateIndex is ongoing", new Object[0]);
                        }
                        return;
                    }
                    if (OLog.isPrintLog(2)) {
                        OLog.m78563i("IndexUpdateHandler", "updateIndex", indexUpdInfo);
                    }
                    GlobalOrange.schema = "https".equalsIgnoreCase(indexUpdInfo.protocol) ? "https" : "http";
                    ConfigCenter.getInstance().updateIndex(indexUpdInfo);
                    synchronized (set) {
                        set.remove(indexUpdInfo);
                    }
                } finally {
                }
            }
        } catch (Throwable th) {
            OLog.m78561e("IndexUpdateHandler", "updateIndex", th, new Object[0]);
        }
    }

    public static IndexUpdateInfo parseIndexUpdInfo(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (z) {
            return (IndexUpdateInfo) JSON.parseObject(str, IndexUpdateInfo.class);
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit == null) {
            return null;
        }
        IndexUpdateInfo indexUpdateInfo = new IndexUpdateInfo();
        for (String str2 : strArrSplit) {
            if (str2 != null) {
                String strSubstring = str2.substring(str2.indexOf("=") + 1);
                if (str2.startsWith("cdn")) {
                    indexUpdateInfo.cdn = strSubstring.trim();
                } else if (str2.startsWith("md5")) {
                    indexUpdateInfo.md5 = strSubstring.trim();
                } else if (str2.startsWith("resourceId")) {
                    indexUpdateInfo.resourceId = strSubstring.trim();
                } else if (str2.startsWith("protocol")) {
                    indexUpdateInfo.protocol = strSubstring;
                } else if (str2.startsWith(HiAnalyticsConstant.HaKey.BI_KEY_BASE_VERSION)) {
                    indexUpdateInfo.baseVersion = strSubstring.trim();
                }
            }
        }
        return indexUpdateInfo;
    }

    public static class IndexUpdateInfo implements Serializable {
        static final String SYNC_KEY_BASE_VERSION = "baseVersion";
        static final String SYNC_KEY_CDN = "cdn";
        static final String SYNC_KEY_MD5 = "md5";
        static final String SYNC_KEY_PROTOCOL = "protocol";
        static final String SYNC_KEY_RESOURCEID = "resourceId";
        public String baseVersion;
        public String cdn;
        public String md5;
        public String protocol;
        public String resourceId;

        public String toString() {
            return "IndexUpdateInfo{cdn='" + this.cdn + DinamicTokenizer.TokenSQ + ", resourceId='" + this.resourceId + DinamicTokenizer.TokenSQ + ", md5='" + this.md5 + DinamicTokenizer.TokenSQ + ", protocol='" + this.protocol + DinamicTokenizer.TokenSQ + ", baseVersion='" + this.baseVersion + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
        }

        public boolean checkValid() {
            if (!TextUtils.isEmpty(this.cdn) && !TextUtils.isEmpty(this.resourceId) && !TextUtils.isEmpty(this.md5)) {
                return true;
            }
            OLog.m78566w("IndexUpdateHandler", "lack param", new Object[0]);
            return false;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            IndexUpdateInfo indexUpdateInfo = (IndexUpdateInfo) obj;
            if (this.cdn.equals(indexUpdateInfo.cdn) && this.resourceId.equals(indexUpdateInfo.resourceId)) {
                return this.md5.equals(indexUpdateInfo.md5);
            }
            return false;
        }

        public int hashCode() {
            return (((this.cdn.hashCode() * 31) + this.resourceId.hashCode()) * 31) + this.md5.hashCode();
        }
    }
}
