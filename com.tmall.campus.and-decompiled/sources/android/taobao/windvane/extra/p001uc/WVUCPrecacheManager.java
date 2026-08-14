package android.taobao.windvane.extra.p001uc;

import android.os.Handler;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.service.WVEventContext;
import android.taobao.windvane.service.WVEventListener;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.service.WVEventService;
import android.text.TextUtils;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class WVUCPrecacheManager implements WVEventListener {
    public static boolean sCanClearByCommonConfig = false;
    public static boolean sCanClearByZcacheUpdate = false;
    public static boolean sCanPrecacheByCommonConfig = false;
    public static boolean sCanPrecacheByZcacheUpdate = false;
    public static boolean sHasInitUrlSet = false;
    public static boolean sHasPrecache = false;
    public static boolean sLastEnableUCPrecache = false;
    public static String sLastPrecachePackageName = "";
    public static long sLastPrecacheTime = -1;
    public static HashSet<String> sPreMemCacheUrlSet = new HashSet<>();
    public static HashSet<String> sPrecacheDocResMap = new HashSet<>();
    public Handler mPrecacheHandler;

    public static class WVUCPrecacheManagerHolder {
        public static final WVUCPrecacheManager sInstance = new WVUCPrecacheManager();
    }

    public static WVUCPrecacheManager getInstance() {
        return WVUCPrecacheManagerHolder.sInstance;
    }

    public WVUCPrecacheManager() {
        this.mPrecacheHandler = null;
        init();
    }

    public final void init() {
        WVEventService.getInstance().addEventListener(this);
    }

    public static void resetClearConfig() {
        sCanClearByCommonConfig = false;
        sCanClearByZcacheUpdate = false;
    }

    public static void resetPrecacheConfig() {
        sCanPrecacheByCommonConfig = false;
        sCanPrecacheByZcacheUpdate = false;
    }

    @Override // android.taobao.windvane.service.WVEventListener
    public WVEventResult onEvent(int i, WVEventContext wVEventContext, Object... objArr) {
        if (i == 6008) {
            notifyUpdateZcache((String) objArr[0]);
            return null;
        }
        if (i != 6012) {
            return null;
        }
        notifyUpdateCommonConfig();
        return null;
    }

    public static void notifyUpdateZcache(String str) {
        if (TextUtils.isEmpty(str) || !str.equals(sLastPrecachePackageName)) {
            return;
        }
        sCanClearByZcacheUpdate = true;
        sCanPrecacheByZcacheUpdate = true;
        updatePreMemCacheUrls();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void notifyUpdateCommonConfig() {
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        boolean z = wVCommonConfigData.enableUCPrecache;
        String str = wVCommonConfigData.precachePackageName;
        boolean z2 = sLastEnableUCPrecache;
        boolean z3 = true;
        boolean z4 = false;
        if (z2 && !z) {
            sCanClearByCommonConfig = true;
            sCanPrecacheByCommonConfig = false;
        } else {
            if (!z2 && z) {
                sCanClearByCommonConfig = true;
                sCanPrecacheByCommonConfig = true;
            }
            if (sLastPrecachePackageName.equals(str)) {
                sCanClearByCommonConfig = true;
                if (!TextUtils.isEmpty(str)) {
                    sCanPrecacheByCommonConfig = true;
                }
            } else {
                z3 = z4;
            }
            sLastEnableUCPrecache = z;
            sLastPrecachePackageName = str;
            if (z3 && sHasInitUrlSet) {
                return;
            }
            updatePreMemCacheUrls();
        }
        z4 = true;
        if (sLastPrecachePackageName.equals(str)) {
        }
        sLastEnableUCPrecache = z;
        sLastPrecachePackageName = str;
        if (z3) {
        }
        updatePreMemCacheUrls();
    }

    public static void updatePreMemCacheUrls() {
        Object obj;
        if (!WVCommonConfig.commonConfig.enableUCPrecache || TextUtils.isEmpty(sLastPrecachePackageName)) {
            sPreMemCacheUrlSet = new HashSet<>();
            return;
        }
        WVEventResult wVEventResultOnEvent = WVEventService.getInstance().onEvent(6011, sLastPrecachePackageName);
        if (wVEventResultOnEvent.isSuccess && (obj = wVEventResultOnEvent.resultObj) != null && (obj instanceof HashSet)) {
            sPreMemCacheUrlSet = (HashSet) obj;
            sHasInitUrlSet = true;
        }
    }

    public static boolean canClearPrecache() {
        if (!sHasPrecache) {
            return false;
        }
        if (sCanClearByCommonConfig || sCanClearByZcacheUpdate) {
            return true;
        }
        return sLastPrecacheTime > 0 && System.currentTimeMillis() - sLastPrecacheTime > C12930bg.f54279s;
    }

    public static boolean canPrecache() {
        if (WVCommonConfig.commonConfig.enableUCPrecache && !TextUtils.isEmpty(sLastPrecachePackageName)) {
            if (!sHasInitUrlSet) {
                sHasInitUrlSet = true;
                updatePreMemCacheUrls();
            }
            HashSet<String> hashSet = sPreMemCacheUrlSet;
            if (hashSet != null && hashSet.size() > 0) {
                return sCanPrecacheByCommonConfig || sCanPrecacheByZcacheUpdate || !sHasPrecache;
            }
        }
        return false;
    }

    public static void setHasPrecache(boolean z) {
        sHasPrecache = z;
        if (z) {
            sLastPrecacheTime = System.currentTimeMillis();
        } else {
            sLastPrecacheTime = -1L;
        }
    }

    public static HashSet<String> preMemCacheUrlSet() {
        return sPreMemCacheUrlSet;
    }

    public boolean canPrecacheDoc(String str) {
        if (!WVCommonConfig.commonConfig.enableUCPrecacheDoc || TextUtils.isEmpty(str)) {
            return false;
        }
        if (sPreMemCacheUrlSet.isEmpty()) {
            return true;
        }
        Iterator<String> it = sPreMemCacheUrlSet.iterator();
        while (it.hasNext()) {
            if (str.startsWith(it.next())) {
                return false;
            }
        }
        return true;
    }

    public boolean hasPrecacheDoc(String str) {
        if (str.indexOf("#") > 0) {
            str = str.substring(0, str.indexOf("#"));
        }
        return sPrecacheDocResMap.contains(str);
    }

    public void addPrecacheDoc(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.indexOf("#") > 0) {
            str = str.substring(0, str.indexOf("#"));
        }
        sPrecacheDocResMap.add(str);
        sendClearPrecacheDocMessage(str);
    }

    public void clearPrecacheDoc(String str) {
        if (str.indexOf("#") > 0) {
            str = str.substring(0, str.indexOf("#"));
        }
        sPrecacheDocResMap.remove(str);
    }

    public final void sendClearPrecacheDocMessage(final String str) {
        if (sPrecacheDocResMap.size() <= 0) {
            return;
        }
        if (this.mPrecacheHandler == null) {
            this.mPrecacheHandler = new Handler();
        }
        this.mPrecacheHandler.postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCPrecacheManager.1
            @Override // java.lang.Runnable
            public void run() {
                WVUCPrecacheManager.this.clearPrecacheDoc(str);
            }
        }, 10000L);
    }
}
