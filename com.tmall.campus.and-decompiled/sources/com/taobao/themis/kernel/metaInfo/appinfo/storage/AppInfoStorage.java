package com.taobao.themis.kernel.metaInfo.appinfo.storage;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSON;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.p1475db.TMSDBAdapter;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class AppInfoStorage {
    public static AppInfoStorage mInstance;
    public static final LruCache<String, AppInfoDao> sRAMCache = new LruCache<>(10);

    public static synchronized AppInfoStorage getInstance() {
        try {
            if (mInstance == null) {
                mInstance = new AppInfoStorage();
            }
        } catch (Throwable th) {
            throw th;
        }
        return mInstance;
    }

    @WorkerThread
    public synchronized AppInfoDao selectInfo(String str, String str2, String str3) {
        LruCache<String, AppInfoDao> lruCache;
        AppInfoDao appInfoDao;
        try {
            TMSLogger.m78602d("AppInfoStorage", "enter selectInfo [" + str + "]");
            lruCache = sRAMCache;
            appInfoDao = lruCache.get(str);
        } catch (Exception e) {
            TMSLogger.m78604e("AppInfoStorage", "selectInfoById error", e);
        }
        if (checkAppInfoMatch(str2, str3, appInfoDao)) {
            AppInfoDao appInfoDao2 = (AppInfoDao) JSON.parseObject(JSON.toJSONString(appInfoDao), AppInfoDao.class);
            TMSLogger.m78602d("AppInfoStorage", "get ram cache[" + str + "]");
            return appInfoDao2;
        }
        TMSDBAdapter tMSDBAdapter = (TMSDBAdapter) TMSAdapterManager.getNotNull(TMSDBAdapter.class);
        if (!tMSDBAdapter.isReady()) {
            return null;
        }
        String str4 = "SELECT * FROM " + TMSConfigUtils.getAppInfoTable() + " WHERE appId='" + str + DXBindingXConstant.SINGLE_QUOTE;
        if (!TextUtils.isEmpty(str2) && !AtomString.ATOM__star_.equals(str2)) {
            str4 = str4 + " AND version='" + str2 + DXBindingXConstant.SINGLE_QUOTE;
        }
        if (!TextUtils.isEmpty(str3)) {
            str4 = str4 + " AND templateId='" + str3 + DXBindingXConstant.SINGLE_QUOTE;
        }
        List<AppInfoDao> listSelectAppInfo = tMSDBAdapter.selectAppInfo(str4 + " ORDER BY lastRequestTimeStamp DESC");
        if (listSelectAppInfo != null && !listSelectAppInfo.isEmpty()) {
            appInfoDao = listSelectAppInfo.get(0);
            TMSLogger.m78602d("AppInfoStorage", "get appInfo [" + str + "]");
        }
        if (appInfoDao != null) {
            lruCache.put(str, appInfoDao);
            if (checkAppInfoMatch(str2, str3, appInfoDao)) {
                return appInfoDao;
            }
            TMSLogger.m78602d("AppInfoStorage", str + " don't hit DBCache, version or templateid is different!");
            return null;
        }
        return null;
    }

    public static boolean checkAppInfoMatch(String str, String str2, AppInfoDao appInfoDao) {
        if (appInfoDao == null) {
            return false;
        }
        if (TextUtils.isEmpty(str) || AtomString.ATOM__star_.equals(str) || TextUtils.equals(str, appInfoDao.version)) {
            return TextUtils.isEmpty(str2) || TextUtils.equals(str2, appInfoDao.templateId);
        }
        return false;
    }
}
