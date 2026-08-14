package android.taobao.windvane.grey;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class GreyPageManager {
    public static volatile GreyPageManager instance;
    public static final Map<String, GreyPageInfo> mGreyPages = new ConcurrentHashMap();

    public static GreyPageManager getInstance() {
        if (instance == null) {
            synchronized (GreyPageManager.class) {
                try {
                    if (instance == null) {
                        instance = new GreyPageManager();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void add(GreyPageInfo greyPageInfo) {
        mGreyPages.put(greyPageInfo.getURL(), greyPageInfo);
    }

    public void remove(String str) {
        mGreyPages.remove(str);
    }

    public GreyPageInfo getGreyPageInfo(String str) {
        return mGreyPages.get(str);
    }
}
