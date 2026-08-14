package com.p1580ut.mini;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.config.UTTPKBiz;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.fastjson.JSON;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.p1580ut.mini.extend.JTrackExtend;
import com.p1580ut.mini.extend.UTExtendSwitch;
import com.p1580ut.mini.module.UTOperationStack;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.taobao.android.dinamic.DinamicConstant;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* JADX INFO: loaded from: classes8.dex */
public class UTPageHitHelper {
    private static final String FORCE_SPM_CNT = "force-spm-cnt";
    private static final String FORCE_SPM_URL = "force-spm-url";
    static final String ISBF = "isbf";
    static final String ISFM = "isfm";
    private static final int MAX_SKIP_CLEAR_PAGE_OBJECT_CACHE_CAPACITY = 100;
    private static final int MAX_SPM_OBJECT_CACHE_CAPACITY = 50;
    static final String SKIPBK = "skipbk";
    static final String SPM_URL = "spm-url";
    private static final String TAG = "UTPageHitHelper";
    static final String UTPARAM_CNT = "utparam-cnt";
    static final String UTPARAM_PRE = "utparam-pre";
    static final String UTPARAM_URL = "utparam-url";
    static final String UT_ISBK = "ut_isbk";
    private static UTPageHitHelper s_instance = new UTPageHitHelper();
    private static ArrayList<PageChangeListener> mPageChangerListeners = new ArrayList<>();
    private Map<String, UTPageStateObject> mPageStateObjects = new HashMap();
    private Queue<String> mClearUTPageStateObjectList = new LinkedList();
    private String mLastCacheKey = null;
    private String mLastCacheKeySpmUrl = null;
    private String mLastCacheKeyScmUrl = null;
    private String mLastCacheKeyUtParam = null;
    private String mLastCacheKeyUtParamCnt = null;
    private boolean mIsTurnOff = false;
    private Map<String, String> mPageProperties = new HashMap();
    private Map<String, UTPageEventObject> mPageEventObjects = new HashMap();
    private String mCurrentPageCacheKey = null;
    private Map<String, String> mNextPageProperties = new HashMap();
    private Map<String, String> mNextPageTmpProperties = new HashMap();
    private boolean mNextPageSkipBack = false;
    private Map<String, String> mBackupNextPageProperties = null;
    private Map<String, String> mBackupNextPageTmpProperties = null;
    private String mCurPage = null;
    private Queue<UTPageEventObject> mSkipClearPageObjectList = new LinkedList();
    private Map<String, String> mSPMObjectMap = new HashMap();
    private Queue<String> mSPMObjectList = new LinkedList();

    public interface PageChangeListener {
        void onPageAppear(Object obj);

        void onPageDisAppear(Object obj);
    }

    public static class UTPageStateObject {
        public String mSpmCnt = null;
        public String mSpmUrl = null;
        public String mSpmPre = null;
        public boolean mIsBack = false;
        public boolean mIsFrame = false;
        public boolean mIsSwitchBackground = false;
        public String mUtparamCnt = null;
        public String mUtparamUrl = null;
        public String mUtparamPre = null;
        public String mScmUrl = null;
        public String mScmPre = null;
        boolean mIsSkipBack = false;
        boolean mIsSkipBackForever = false;
        public boolean mIsH5Page = false;

        public Map<String, String> getPageStatMap(boolean z) {
            HashMap map = new HashMap();
            if (!TextUtils.isEmpty(this.mSpmCnt)) {
                map.put("spm-cnt", this.mSpmCnt);
            }
            if (!TextUtils.isEmpty(this.mSpmUrl)) {
                map.put(UTPageHitHelper.SPM_URL, this.mSpmUrl);
            }
            if (!TextUtils.isEmpty(this.mSpmPre)) {
                map.put("spm-pre", this.mSpmPre);
            }
            if (!TextUtils.isEmpty(this.mScmPre)) {
                map.put("scm-pre", this.mScmPre);
            }
            if (this.mIsSwitchBackground) {
                map.put(UTPageHitHelper.ISBF, "1");
            } else if (this.mIsFrame && z) {
                map.put(UTPageHitHelper.ISFM, "1");
            } else if (this.mIsBack) {
                map.put(UTPageHitHelper.UT_ISBK, "1");
            }
            if (!TextUtils.isEmpty(this.mUtparamCnt)) {
                map.put(UTPageHitHelper.UTPARAM_CNT, this.mUtparamCnt);
            }
            if (!TextUtils.isEmpty(this.mUtparamUrl)) {
                map.put(UTPageHitHelper.UTPARAM_URL, this.mUtparamUrl);
            }
            if (!TextUtils.isEmpty(this.mUtparamPre)) {
                map.put(UTPageHitHelper.UTPARAM_PRE, this.mUtparamPre);
            }
            return map;
        }
    }

    private UTPageStateObject copyUTPageStateObject(UTPageStateObject uTPageStateObject) {
        if (uTPageStateObject == null) {
            return null;
        }
        UTPageStateObject uTPageStateObject2 = new UTPageStateObject();
        uTPageStateObject2.mSpmCnt = uTPageStateObject.mSpmCnt;
        uTPageStateObject2.mSpmUrl = uTPageStateObject.mSpmUrl;
        uTPageStateObject2.mSpmPre = uTPageStateObject.mSpmPre;
        uTPageStateObject2.mIsBack = uTPageStateObject.mIsBack;
        uTPageStateObject2.mIsFrame = uTPageStateObject.mIsFrame;
        uTPageStateObject2.mIsSwitchBackground = uTPageStateObject.mIsSwitchBackground;
        uTPageStateObject2.mUtparamCnt = uTPageStateObject.mUtparamCnt;
        uTPageStateObject2.mUtparamUrl = uTPageStateObject.mUtparamUrl;
        uTPageStateObject2.mUtparamPre = uTPageStateObject.mUtparamPre;
        uTPageStateObject2.mScmUrl = uTPageStateObject.mScmUrl;
        uTPageStateObject2.mScmPre = uTPageStateObject.mScmPre;
        uTPageStateObject2.mIsSkipBack = uTPageStateObject.mIsSkipBack;
        uTPageStateObject2.mIsSkipBackForever = uTPageStateObject.mIsSkipBackForever;
        return uTPageStateObject2;
    }

    public void setLastCacheKey(String str) {
        this.mLastCacheKey = str;
    }

    public void setLastCacheKeySpmUrl(String str) {
        this.mLastCacheKeySpmUrl = str;
    }

    public void setLastCacheKeyScmUrl(String str) {
        this.mLastCacheKeyScmUrl = str;
    }

    public void setLastCacheKeyUtParam(String str) {
        this.mLastCacheKeyUtParam = str;
    }

    public void setLastCacheKeyUtParamCnt(String str) {
        this.mLastCacheKeyUtParamCnt = str;
    }

    public String getLastCacheKey() {
        return this.mLastCacheKey;
    }

    public String getLastCacheKeySpmUrl() {
        return this.mLastCacheKeySpmUrl;
    }

    public String getLastCacheKeyScmUrl() {
        return this.mLastCacheKeyScmUrl;
    }

    public String getLastCacheKeyUtParam() {
        return this.mLastCacheKeyUtParam;
    }

    public String getLastCacheKeyUtParamCnt() {
        return this.mLastCacheKeyUtParamCnt;
    }

    public static class UTPageEventObject {
        private Map<String, String> mPageProperties = new HashMap();
        private long mPageAppearTimestamp = 0;
        private long mPageStayTimstamp = 0;
        private Uri mPageUrl = null;
        private String mPageName = null;
        private String mRefPage = null;
        private UTPageStatus mPageStatus = null;
        private boolean mIsPageAppearCalled = false;
        private boolean mIsSkipPage = false;
        private boolean mIsH5Called = false;
        private String mCacheKey = null;
        private int mPageStatusCode = 0;
        private Map<String, String> mNextPageProperties = null;
        private Map<String, String> mPageTmpProperties = new HashMap();
        private Map<String, String> mNextPageTmpProperties = null;

        public void setPageProperties(Map<String, String> map) {
            this.mPageProperties = map;
        }

        public Map<String, String> getPageProperties() {
            return this.mPageProperties;
        }

        public void setNextPageProperties(Map<String, String> map) {
            this.mNextPageProperties = map;
        }

        public Map<String, String> getNextPageProperties() {
            return this.mNextPageProperties;
        }

        public void setPageTmpProperties(Map<String, String> map) {
            this.mPageTmpProperties = map;
        }

        public Map<String, String> getPageTmpProperties() {
            return this.mPageTmpProperties;
        }

        public void setNextPageTmpProperties(Map<String, String> map) {
            this.mNextPageTmpProperties = map;
        }

        public Map<String, String> getNextPageTmpProperties() {
            return this.mNextPageTmpProperties;
        }

        public void setCacheKey(String str) {
            this.mCacheKey = str;
        }

        public String getCacheKey() {
            return this.mCacheKey;
        }

        public void resetPropertiesWithoutSkipFlagAndH5Flag() {
            this.mPageProperties = new HashMap();
            this.mPageTmpProperties = new HashMap();
            this.mPageAppearTimestamp = 0L;
            this.mPageStayTimstamp = 0L;
            this.mPageUrl = null;
            this.mPageName = null;
            this.mRefPage = null;
            UTPageStatus uTPageStatus = this.mPageStatus;
            if (uTPageStatus == null || uTPageStatus != UTPageStatus.UT_H5_IN_WebView) {
                this.mPageStatus = null;
            }
            this.mIsPageAppearCalled = false;
            this.mIsH5Called = false;
            this.mPageStatusCode = 0;
            this.mNextPageProperties = null;
            this.mNextPageTmpProperties = null;
        }

        public boolean isH5Called() {
            return this.mIsH5Called;
        }

        public void setH5Called() {
            this.mIsH5Called = true;
        }

        public void setToSkipPage() {
            this.mIsSkipPage = true;
        }

        public boolean isSkipPage() {
            return this.mIsSkipPage;
        }

        public void setPageAppearCalled() {
            this.mIsPageAppearCalled = true;
        }

        public boolean isPageAppearCalled() {
            return this.mIsPageAppearCalled;
        }

        public void setPageStatus(UTPageStatus uTPageStatus) {
            this.mPageStatus = uTPageStatus;
        }

        public UTPageStatus getPageStatus() {
            return this.mPageStatus;
        }

        public long getPageAppearTimestamp() {
            return this.mPageAppearTimestamp;
        }

        public void setPageAppearTimestamp(long j) {
            this.mPageAppearTimestamp = j;
        }

        public long getPageStayTimstamp() {
            return this.mPageStayTimstamp;
        }

        public void setPageStayTimstamp(long j) {
            this.mPageStayTimstamp = j;
        }

        public Uri getPageUrl() {
            return this.mPageUrl;
        }

        public void setPageUrl(Uri uri) {
            this.mPageUrl = uri;
        }

        public void setPageName(String str) {
            this.mPageName = str;
        }

        public String getPageName() {
            return this.mPageName;
        }

        public void setRefPage(String str) {
            this.mRefPage = str;
        }

        public String getRefPage() {
            return this.mRefPage;
        }

        public void setPageStatusCode(int i) {
            this.mPageStatusCode = i;
        }

        public int getPageStatusCode() {
            return this.mPageStatusCode;
        }
    }

    public static synchronized void addPageChangerListener(PageChangeListener pageChangeListener) {
        if (pageChangeListener == null) {
            return;
        }
        if (!mPageChangerListeners.contains(pageChangeListener)) {
            mPageChangerListeners.add(pageChangeListener);
        }
    }

    public static synchronized void disPathcherPageChangerEvent(int i, Object obj) {
        try {
            int size = mPageChangerListeners.size();
            for (int i2 = 0; i2 < size; i2++) {
                PageChangeListener pageChangeListener = mPageChangerListeners.get(i2);
                if (pageChangeListener != null) {
                    if (i == 0) {
                        pageChangeListener.onPageAppear(obj);
                    } else {
                        pageChangeListener.onPageDisAppear(obj);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static UTPageHitHelper getInstance() {
        return s_instance;
    }

    public synchronized Map<String, String> getNextPageProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        return _getOrNewAUTPageEventObject(obj).getNextPageProperties();
    }

    public synchronized Map<String, String> getNextPageTmpProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        return _getOrNewAUTPageEventObject(obj).getNextPageTmpProperties();
    }

    public synchronized void _releaseSkipFlagAndH5FlagPageObject(UTPageEventObject uTPageEventObject) {
        try {
            uTPageEventObject.resetPropertiesWithoutSkipFlagAndH5Flag();
            if (!this.mSkipClearPageObjectList.contains(uTPageEventObject)) {
                this.mSkipClearPageObjectList.add(uTPageEventObject);
            }
            if (this.mSkipClearPageObjectList.size() > 200) {
                for (int i = 0; i < 100; i++) {
                    UTPageEventObject uTPageEventObjectPoll = this.mSkipClearPageObjectList.poll();
                    if (uTPageEventObjectPoll != null && this.mPageEventObjects.containsKey(uTPageEventObjectPoll.getCacheKey())) {
                        this.mPageEventObjects.remove(uTPageEventObjectPoll.getCacheKey());
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void _releaseSPMCacheObj(String str) {
        try {
            if (!this.mSPMObjectList.contains(str)) {
                this.mSPMObjectList.add(str);
            }
            if (this.mSPMObjectList.size() > 100) {
                for (int i = 0; i < 50; i++) {
                    String strPoll = this.mSPMObjectList.poll();
                    if (strPoll != null && this.mSPMObjectMap.containsKey(strPoll)) {
                        this.mSPMObjectMap.remove(strPoll);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Deprecated
    public synchronized void turnOffAutoPageTrack() {
        this.mIsTurnOff = true;
    }

    public String getCurrentPageName() {
        return this.mCurPage;
    }

    public void pageAppearByAuto(Activity activity) {
        if (this.mIsTurnOff) {
            return;
        }
        pageAppear(activity);
    }

    private String _getPageEventObjectCacheKey(Object obj) {
        String simpleName;
        if (obj instanceof String) {
            simpleName = (String) obj;
        } else {
            simpleName = obj.getClass().getSimpleName();
        }
        return simpleName + obj.hashCode();
    }

    public synchronized boolean isH52001(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() == UTPageStatus.UT_H5_IN_WebView) {
                Logger.m1865d(TAG, "isH52001:true aPageObject", obj);
                return true;
            }
        }
        Logger.m1865d(TAG, "isH52001:false aPageObject", obj);
        return false;
    }

    public synchronized void setH5Called(Object obj) {
        if (obj != null) {
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null) {
                uTPageEventObject_getOrNewAUTPageEventObject.setH5Called();
            }
        }
    }

    private synchronized UTPageEventObject _getOrNewAUTPageEventObject(Object obj) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
        if (this.mPageEventObjects.containsKey(str_getPageEventObjectCacheKey)) {
            return this.mPageEventObjects.get(str_getPageEventObjectCacheKey);
        }
        UTPageEventObject uTPageEventObject = new UTPageEventObject();
        this.mPageEventObjects.put(str_getPageEventObjectCacheKey, uTPageEventObject);
        uTPageEventObject.setCacheKey(str_getPageEventObjectCacheKey);
        return uTPageEventObject;
    }

    private synchronized void _putUTPageEventObjectToCache(String str, UTPageEventObject uTPageEventObject) {
        this.mPageEventObjects.put(str, uTPageEventObject);
    }

    private synchronized void _clearUTPageEventObjectCache(UTPageEventObject uTPageEventObject) {
        if (this.mPageEventObjects.containsKey(uTPageEventObject.getCacheKey())) {
            this.mPageEventObjects.remove(uTPageEventObject.getCacheKey());
        }
    }

    private synchronized void _removeUTPageEventObject(Object obj) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
        if (this.mPageEventObjects.containsKey(str_getPageEventObjectCacheKey)) {
            this.mPageEventObjects.remove(str_getPageEventObjectCacheKey);
        }
    }

    @Deprecated
    public synchronized void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    public synchronized void pageAppear(Object obj, String str, boolean z) {
        UTPageStateObject orNewUTPageStateObject;
        UTPageStateObject orNewUTPageStateObject2;
        Logger.m1865d(TAG, "pageAppear aPageObject", obj, "aCustomPageName", str, "aIsDonotSkipFlag", Boolean.valueOf(z));
        if (!UTAnalytics.getInstance().isInit()) {
            Logger.m1868e(TAG, "pageAppear", "Please initialize UT_Analytics first");
            return;
        }
        if (obj != null) {
            String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
            if (str_getPageEventObjectCacheKey != null && str_getPageEventObjectCacheKey.equals(this.mCurrentPageCacheKey)) {
                Logger.m1865d(TAG, "pageAppear", "pageAppear repeat");
                return;
            }
            if (this.mCurrentPageCacheKey != null) {
                Logger.m1868e("lost 2001", "Last page requires leave(" + this.mCurrentPageCacheKey + ").");
            }
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            if (!z && uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage()) {
                Logger.m1869i("skip page[pageAppear]", "page name:" + obj.getClass().getSimpleName());
                return;
            }
            UTPvidHelper.pageAppear();
            UTTrackerListenerMgr.getInstance().pageAppear(UTAnalytics.getInstance().getDefaultTracker(), obj, str, z);
            disPathcherPageChangerEvent(0, obj);
            UTOperationStack.getInstance().addAction("pageAppear:" + obj.getClass().getSimpleName());
            String h5Url = UTVariables.getInstance().getH5Url();
            if (h5Url != null) {
                UTVariables.getInstance().setBackupH5Url(h5Url);
                try {
                    Uri uri = Uri.parse(h5Url);
                    String queryParameter = uri.getQueryParameter(UTConstans.Args.UT_SPM);
                    String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    this.mPageProperties.put(UTConstans.Args.UT_SPM, queryParameter);
                    this.mPageProperties.put(UTDataCollectorNodeColumn.SCM, queryParameter2);
                } catch (Throwable th) {
                    Logger.m1865d("", th);
                }
                UTVariables.getInstance().setH5Url(null);
            }
            String str_getPageName = _getPageName(obj);
            if (UTExtendSwitch.bJTrackExtend) {
                try {
                    String pageName = JTrackExtend.getPageName(obj.getClass().getSimpleName());
                    if (!TextUtils.isEmpty(pageName)) {
                        if (pageName.toLowerCase().endsWith("activity")) {
                            pageName = pageName.substring(0, pageName.length() - 8);
                        }
                        Logger.m1869i("JTrack", "getPageName:" + pageName);
                        str_getPageName = pageName;
                    }
                } catch (Throwable unused) {
                }
            }
            if (StringUtils.isEmpty(str)) {
                str = str_getPageName;
            }
            if (!StringUtils.isEmpty(uTPageEventObject_getOrNewAUTPageEventObject.getPageName())) {
                str = uTPageEventObject_getOrNewAUTPageEventObject.getPageName();
            }
            this.mCurPage = str;
            uTPageEventObject_getOrNewAUTPageEventObject.setPageName(str);
            uTPageEventObject_getOrNewAUTPageEventObject.setPageAppearTimestamp(System.currentTimeMillis());
            uTPageEventObject_getOrNewAUTPageEventObject.setPageStayTimstamp(SystemClock.elapsedRealtime());
            uTPageEventObject_getOrNewAUTPageEventObject.setRefPage(UTVariables.getInstance().getRefPage());
            uTPageEventObject_getOrNewAUTPageEventObject.setPageAppearCalled();
            Map<String, String> map = this.mNextPageProperties;
            if (map != null) {
                this.mBackupNextPageProperties = map;
                uTPageEventObject_getOrNewAUTPageEventObject.setNextPageProperties(map);
                Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                if (pageProperties == null) {
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(this.mNextPageProperties);
                } else {
                    HashMap map2 = new HashMap();
                    map2.putAll(pageProperties);
                    map2.putAll(this.mNextPageProperties);
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map2);
                }
            }
            this.mNextPageProperties = null;
            Map<String, String> map3 = this.mNextPageTmpProperties;
            if (map3 != null) {
                this.mBackupNextPageTmpProperties = map3;
                uTPageEventObject_getOrNewAUTPageEventObject.setNextPageTmpProperties(map3);
                Map<String, String> pageTmpProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties();
                if (pageTmpProperties == null) {
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(this.mNextPageTmpProperties);
                } else {
                    HashMap map4 = new HashMap();
                    map4.putAll(pageTmpProperties);
                    map4.putAll(this.mNextPageTmpProperties);
                    uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(map4);
                }
            }
            this.mNextPageTmpProperties = null;
            this.mCurrentPageCacheKey = _getPageEventObjectCacheKey(obj);
            if (this.mNextPageSkipBack && (orNewUTPageStateObject2 = getOrNewUTPageStateObject(obj)) != null) {
                orNewUTPageStateObject2.mIsSkipBack = true;
                this.mNextPageSkipBack = false;
            }
            _clearUTPageEventObjectCache(uTPageEventObject_getOrNewAUTPageEventObject);
            _putUTPageEventObjectToCache(_getPageEventObjectCacheKey(obj), uTPageEventObject_getOrNewAUTPageEventObject);
            if (z && uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage() && (orNewUTPageStateObject = getOrNewUTPageStateObject(obj)) != null) {
                orNewUTPageStateObject.mIsFrame = true;
            }
        } else {
            Logger.m1868e("pageAppear", "The page object should not be null");
        }
    }

    public synchronized void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    @Deprecated
    public synchronized void updatePageProperties(Map<String, String> map) {
        if (map != null) {
            Logger.m1868e(TAG, "UTPageHitHelper.updatePageProperties is deprecated.Please use UTAnalytics.getInstance().getDefaultTracker().updatePageProperties with PageObject parameter.");
            this.mPageProperties.putAll(map);
        }
    }

    public synchronized void updatePageProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            try {
                if (map.size() != 0) {
                    HashMap map2 = new HashMap();
                    map2.putAll(map);
                    UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
                    Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                    if (pageProperties == null) {
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map2);
                    } else {
                        HashMap map3 = new HashMap();
                        map3.putAll(pageProperties);
                        map3.putAll(map2);
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageProperties(map3);
                    }
                    UTPagePropertiesHelper.updatePageProperties(obj);
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Logger.m1868e("", "failed to update project properties");
    }

    public synchronized void updatePageTmpProperties(Object obj, Map<String, String> map) {
        if (obj != null && map != null) {
            try {
                if (map.size() != 0) {
                    HashMap map2 = new HashMap(map);
                    UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
                    Map<String, String> pageTmpProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties();
                    if (pageTmpProperties == null) {
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(map2);
                    } else {
                        HashMap map3 = new HashMap();
                        map3.putAll(pageTmpProperties);
                        map3.putAll(map2);
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageTmpProperties(map3);
                    }
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Logger.m1868e("", "failed to update project tmp properties");
    }

    public synchronized Map<String, String> getPageProperties(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            HashMap map = new HashMap();
            Map<String, String> map2 = this.mPageProperties;
            if (map2 != null) {
                map.putAll(map2);
            }
            Map<String, String> pageProperties = _getOrNewAUTPageEventObject(obj).getPageProperties();
            if (pageProperties != null) {
                map.putAll(pageProperties);
            }
            return map;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updatePageUtparam(Object obj, String str) {
        if (obj != null) {
            try {
                if (!StringUtils.isEmpty(str)) {
                    Map<String, String> pageProperties = getPageProperties(obj);
                    String str2 = "";
                    if (pageProperties != null) {
                        str2 = pageProperties.get(UTPARAM_CNT);
                    }
                    String strRefreshUtParam = refreshUtParam(str, str2);
                    if (!TextUtils.isEmpty(strRefreshUtParam)) {
                        HashMap map = new HashMap();
                        map.put(UTPARAM_CNT, strRefreshUtParam);
                        updatePageProperties(obj, map);
                    }
                    UTPagePropertiesHelper.updatePageProperties(obj);
                }
            } finally {
            }
        }
    }

    public synchronized void updatePageName(Object obj, String str) {
        Logger.m1865d(TAG, "updatePageName", str);
        if (obj != null && !StringUtils.isEmpty(str)) {
            _getOrNewAUTPageEventObject(obj).setPageName(str);
            this.mCurPage = str;
        }
    }

    public synchronized void updatePageUrl(Object obj, Uri uri) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageUrl(uri);
        UTPagePropertiesHelper.updatePageProperties(obj);
    }

    public synchronized String getPageUrl(Object obj) {
        if (obj == null) {
            return null;
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
        if (uTPageEventObject_getOrNewAUTPageEventObject == null || uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl() == null) {
            return null;
        }
        return uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl().toString();
    }

    public synchronized void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageStatus(uTPageStatus);
    }

    public synchronized void updateNextPageProperties(Map<String, String> map) {
        if (map != null) {
            try {
                Map<String, String> map2 = this.mNextPageProperties;
                if (map2 == null) {
                    this.mNextPageProperties = new HashMap(map);
                } else {
                    map2.putAll(map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void updateNextPageTmpProperties(Map<String, String> map) {
        if (map != null) {
            try {
                Map<String, String> map2 = this.mNextPageTmpProperties;
                if (map2 == null) {
                    this.mNextPageTmpProperties = new HashMap(map);
                } else {
                    map2.putAll(map);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public synchronized void updateNextPageUtparam(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "";
                Map<String, String> map = this.mNextPageProperties;
                if (map != null) {
                    str2 = map.get(UTPARAM_URL);
                } else {
                    this.mNextPageProperties = new HashMap();
                }
                String strRefreshUtParam = refreshUtParam(str, str2);
                if (!TextUtils.isEmpty(strRefreshUtParam)) {
                    HashMap map2 = new HashMap();
                    map2.put(UTPARAM_URL, strRefreshUtParam);
                    this.mNextPageProperties.putAll(map2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void updateNextPageUtparamCnt(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                String str2 = "";
                Map<String, String> map = this.mNextPageProperties;
                if (map != null) {
                    str2 = map.get(UTPARAM_CNT);
                } else {
                    this.mNextPageProperties = new HashMap();
                }
                String strRefreshUtParam = refreshUtParam(str, str2);
                if (!TextUtils.isEmpty(strRefreshUtParam)) {
                    HashMap map2 = new HashMap();
                    map2.put(UTPARAM_CNT, strRefreshUtParam);
                    this.mNextPageProperties.putAll(map2);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void setPageStatusCode(Object obj, int i) {
        if (obj == null) {
            return;
        }
        _getOrNewAUTPageEventObject(obj).setPageStatusCode(i);
    }

    public void pageDisAppearByAuto(Activity activity) {
        if (this.mIsTurnOff) {
            return;
        }
        pageDisAppear(activity, UTAnalytics.getInstance().getDefaultTracker());
    }

    public synchronized void skipPage(Object obj) {
        if (obj == null) {
            return;
        }
        Logger.m1865d(TAG, "skipPage", obj);
        _getOrNewAUTPageEventObject(obj).setToSkipPage();
    }

    public synchronized void skipBack(Object obj) {
        if (obj == null) {
            return;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject != null) {
            orNewUTPageStateObject.mIsSkipBack = true;
        }
    }

    public synchronized void skipNextPageBack() {
        this.mNextPageSkipBack = true;
    }

    public synchronized void skipBackForever(Object obj, boolean z) {
        if (obj == null) {
            return;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
        if (orNewUTPageStateObject != null) {
            orNewUTPageStateObject.mIsSkipBackForever = z;
        }
    }

    private void _clearPageDisAppearContext() {
        this.mPageProperties = new HashMap();
        this.mCurrentPageCacheKey = null;
        this.mCurPage = null;
        this.mBackupNextPageProperties = null;
        this.mBackupNextPageTmpProperties = null;
        UTVariables.getInstance().setBackupH5Url(null);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:107|(1:109)|110|(1:114)|115|(1:117)(1:118)|119|(36:283|121|122|277|123|(7:125|279|126|127|287|128|(1:136)(1:132))(1:140)|275|141|296|142|143|290|144|285|145|(3:147|298|148)(1:153)|154|(3:156|294|157)(1:160)|161|(1:163)|164|(1:166)|167|(1:169)|170|188|(3:190|(5:198|(4:200|(1:206)|207|(1:214)(1:213))(1:215)|216|(1:218)|219)(3:194|(1:196)|197)|220)(1:222)|281|223|(1:225)|229|(1:233)|234|(2:241|(5:243|(1:245)(1:246)|247|(1:249)|250))|251|(1:253)(2:254|255))(1:187)|186|188|(0)(0)|281|223|(0)|229|(2:231|233)|234|(6:236|238|241|(0)|251|(0)(0))(4:241|(0)|251|(0)(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x04d4, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:228:0x04d5, code lost:
    
        com.alibaba.analytics.utils.Logger.m1865d("", r0.toString());
     */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0299 A[PHI: r1 r2
  0x0299: PHI (r1v11 java.lang.String) = (r1v10 java.lang.String), (r1v70 java.lang.String) binds: [B:106:0x0268, B:116:0x0293] A[DONT_GENERATE, DONT_INLINE]
  0x0299: PHI (r2v10 java.util.Map<java.lang.String, java.lang.String>) = (r2v9 java.util.Map<java.lang.String, java.lang.String>), (r2v52 java.util.Map<java.lang.String, java.lang.String>) binds: [B:106:0x0268, B:116:0x0293] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x03c8 A[Catch: all -> 0x0032, TryCatch #7 {, blocks: (B:4:0x0007, B:6:0x0021, B:12:0x0037, B:14:0x003b, B:17:0x0048, B:19:0x0052, B:21:0x007f, B:23:0x0087, B:25:0x008d, B:26:0x00a4, B:28:0x00aa, B:30:0x00b0, B:32:0x00c1, B:33:0x00c3, B:36:0x00cb, B:38:0x00dd, B:40:0x00e6, B:42:0x00ef, B:44:0x00fc, B:45:0x0126, B:47:0x012c, B:49:0x0132, B:51:0x013b, B:54:0x0143, B:57:0x014b, B:64:0x015c, B:67:0x0164, B:60:0x0153, B:68:0x0167, B:70:0x0171, B:73:0x0179, B:75:0x017d, B:76:0x0182, B:102:0x0259, B:104:0x025f, B:105:0x0266, B:107:0x026a, B:110:0x0278, B:112:0x027e, B:114:0x0284, B:115:0x028b, B:119:0x029d, B:188:0x03c2, B:190:0x03c8, B:192:0x03ce, B:194:0x03d6, B:196:0x03da, B:197:0x03dd, B:220:0x045b, B:223:0x04bc, B:225:0x04ce, B:229:0x04e4, B:231:0x04ea, B:233:0x04f6, B:234:0x0502, B:236:0x050a, B:238:0x0512, B:251:0x0555, B:253:0x059c, B:257:0x05e8, B:259:0x05ee, B:267:0x0609, B:260:0x05f2, B:262:0x05f8, B:264:0x0600, B:265:0x0604, B:254:0x05b9, B:255:0x05c0, B:241:0x051a, B:243:0x0524, B:245:0x052d, B:247:0x0534, B:250:0x053b, B:228:0x04d5, B:198:0x03eb, B:200:0x03f9, B:202:0x0408, B:204:0x040c, B:207:0x0415, B:209:0x0419, B:216:0x0446, B:218:0x044a, B:219:0x044d, B:214:0x0426, B:206:0x0410, B:215:0x043b, B:185:0x03b1, B:256:0x05c1, B:268:0x060d), top: B:289:0x0007, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04b8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x04ce A[Catch: all -> 0x0032, Exception -> 0x04d4, TRY_LEAVE, TryCatch #3 {Exception -> 0x04d4, blocks: (B:223:0x04bc, B:225:0x04ce), top: B:281:0x04bc, outer: #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04ea A[Catch: all -> 0x0032, TryCatch #7 {, blocks: (B:4:0x0007, B:6:0x0021, B:12:0x0037, B:14:0x003b, B:17:0x0048, B:19:0x0052, B:21:0x007f, B:23:0x0087, B:25:0x008d, B:26:0x00a4, B:28:0x00aa, B:30:0x00b0, B:32:0x00c1, B:33:0x00c3, B:36:0x00cb, B:38:0x00dd, B:40:0x00e6, B:42:0x00ef, B:44:0x00fc, B:45:0x0126, B:47:0x012c, B:49:0x0132, B:51:0x013b, B:54:0x0143, B:57:0x014b, B:64:0x015c, B:67:0x0164, B:60:0x0153, B:68:0x0167, B:70:0x0171, B:73:0x0179, B:75:0x017d, B:76:0x0182, B:102:0x0259, B:104:0x025f, B:105:0x0266, B:107:0x026a, B:110:0x0278, B:112:0x027e, B:114:0x0284, B:115:0x028b, B:119:0x029d, B:188:0x03c2, B:190:0x03c8, B:192:0x03ce, B:194:0x03d6, B:196:0x03da, B:197:0x03dd, B:220:0x045b, B:223:0x04bc, B:225:0x04ce, B:229:0x04e4, B:231:0x04ea, B:233:0x04f6, B:234:0x0502, B:236:0x050a, B:238:0x0512, B:251:0x0555, B:253:0x059c, B:257:0x05e8, B:259:0x05ee, B:267:0x0609, B:260:0x05f2, B:262:0x05f8, B:264:0x0600, B:265:0x0604, B:254:0x05b9, B:255:0x05c0, B:241:0x051a, B:243:0x0524, B:245:0x052d, B:247:0x0534, B:250:0x053b, B:228:0x04d5, B:198:0x03eb, B:200:0x03f9, B:202:0x0408, B:204:0x040c, B:207:0x0415, B:209:0x0419, B:216:0x0446, B:218:0x044a, B:219:0x044d, B:214:0x0426, B:206:0x0410, B:215:0x043b, B:185:0x03b1, B:256:0x05c1, B:268:0x060d), top: B:289:0x0007, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:236:0x050a A[Catch: all -> 0x0032, TryCatch #7 {, blocks: (B:4:0x0007, B:6:0x0021, B:12:0x0037, B:14:0x003b, B:17:0x0048, B:19:0x0052, B:21:0x007f, B:23:0x0087, B:25:0x008d, B:26:0x00a4, B:28:0x00aa, B:30:0x00b0, B:32:0x00c1, B:33:0x00c3, B:36:0x00cb, B:38:0x00dd, B:40:0x00e6, B:42:0x00ef, B:44:0x00fc, B:45:0x0126, B:47:0x012c, B:49:0x0132, B:51:0x013b, B:54:0x0143, B:57:0x014b, B:64:0x015c, B:67:0x0164, B:60:0x0153, B:68:0x0167, B:70:0x0171, B:73:0x0179, B:75:0x017d, B:76:0x0182, B:102:0x0259, B:104:0x025f, B:105:0x0266, B:107:0x026a, B:110:0x0278, B:112:0x027e, B:114:0x0284, B:115:0x028b, B:119:0x029d, B:188:0x03c2, B:190:0x03c8, B:192:0x03ce, B:194:0x03d6, B:196:0x03da, B:197:0x03dd, B:220:0x045b, B:223:0x04bc, B:225:0x04ce, B:229:0x04e4, B:231:0x04ea, B:233:0x04f6, B:234:0x0502, B:236:0x050a, B:238:0x0512, B:251:0x0555, B:253:0x059c, B:257:0x05e8, B:259:0x05ee, B:267:0x0609, B:260:0x05f2, B:262:0x05f8, B:264:0x0600, B:265:0x0604, B:254:0x05b9, B:255:0x05c0, B:241:0x051a, B:243:0x0524, B:245:0x052d, B:247:0x0534, B:250:0x053b, B:228:0x04d5, B:198:0x03eb, B:200:0x03f9, B:202:0x0408, B:204:0x040c, B:207:0x0415, B:209:0x0419, B:216:0x0446, B:218:0x044a, B:219:0x044d, B:214:0x0426, B:206:0x0410, B:215:0x043b, B:185:0x03b1, B:256:0x05c1, B:268:0x060d), top: B:289:0x0007, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0518 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0524 A[Catch: all -> 0x0032, TryCatch #7 {, blocks: (B:4:0x0007, B:6:0x0021, B:12:0x0037, B:14:0x003b, B:17:0x0048, B:19:0x0052, B:21:0x007f, B:23:0x0087, B:25:0x008d, B:26:0x00a4, B:28:0x00aa, B:30:0x00b0, B:32:0x00c1, B:33:0x00c3, B:36:0x00cb, B:38:0x00dd, B:40:0x00e6, B:42:0x00ef, B:44:0x00fc, B:45:0x0126, B:47:0x012c, B:49:0x0132, B:51:0x013b, B:54:0x0143, B:57:0x014b, B:64:0x015c, B:67:0x0164, B:60:0x0153, B:68:0x0167, B:70:0x0171, B:73:0x0179, B:75:0x017d, B:76:0x0182, B:102:0x0259, B:104:0x025f, B:105:0x0266, B:107:0x026a, B:110:0x0278, B:112:0x027e, B:114:0x0284, B:115:0x028b, B:119:0x029d, B:188:0x03c2, B:190:0x03c8, B:192:0x03ce, B:194:0x03d6, B:196:0x03da, B:197:0x03dd, B:220:0x045b, B:223:0x04bc, B:225:0x04ce, B:229:0x04e4, B:231:0x04ea, B:233:0x04f6, B:234:0x0502, B:236:0x050a, B:238:0x0512, B:251:0x0555, B:253:0x059c, B:257:0x05e8, B:259:0x05ee, B:267:0x0609, B:260:0x05f2, B:262:0x05f8, B:264:0x0600, B:265:0x0604, B:254:0x05b9, B:255:0x05c0, B:241:0x051a, B:243:0x0524, B:245:0x052d, B:247:0x0534, B:250:0x053b, B:228:0x04d5, B:198:0x03eb, B:200:0x03f9, B:202:0x0408, B:204:0x040c, B:207:0x0415, B:209:0x0419, B:216:0x0446, B:218:0x044a, B:219:0x044d, B:214:0x0426, B:206:0x0410, B:215:0x043b, B:185:0x03b1, B:256:0x05c1, B:268:0x060d), top: B:289:0x0007, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x059c A[Catch: all -> 0x0032, TryCatch #7 {, blocks: (B:4:0x0007, B:6:0x0021, B:12:0x0037, B:14:0x003b, B:17:0x0048, B:19:0x0052, B:21:0x007f, B:23:0x0087, B:25:0x008d, B:26:0x00a4, B:28:0x00aa, B:30:0x00b0, B:32:0x00c1, B:33:0x00c3, B:36:0x00cb, B:38:0x00dd, B:40:0x00e6, B:42:0x00ef, B:44:0x00fc, B:45:0x0126, B:47:0x012c, B:49:0x0132, B:51:0x013b, B:54:0x0143, B:57:0x014b, B:64:0x015c, B:67:0x0164, B:60:0x0153, B:68:0x0167, B:70:0x0171, B:73:0x0179, B:75:0x017d, B:76:0x0182, B:102:0x0259, B:104:0x025f, B:105:0x0266, B:107:0x026a, B:110:0x0278, B:112:0x027e, B:114:0x0284, B:115:0x028b, B:119:0x029d, B:188:0x03c2, B:190:0x03c8, B:192:0x03ce, B:194:0x03d6, B:196:0x03da, B:197:0x03dd, B:220:0x045b, B:223:0x04bc, B:225:0x04ce, B:229:0x04e4, B:231:0x04ea, B:233:0x04f6, B:234:0x0502, B:236:0x050a, B:238:0x0512, B:251:0x0555, B:253:0x059c, B:257:0x05e8, B:259:0x05ee, B:267:0x0609, B:260:0x05f2, B:262:0x05f8, B:264:0x0600, B:265:0x0604, B:254:0x05b9, B:255:0x05c0, B:241:0x051a, B:243:0x0524, B:245:0x052d, B:247:0x0534, B:250:0x053b, B:228:0x04d5, B:198:0x03eb, B:200:0x03f9, B:202:0x0408, B:204:0x040c, B:207:0x0415, B:209:0x0419, B:216:0x0446, B:218:0x044a, B:219:0x044d, B:214:0x0426, B:206:0x0410, B:215:0x043b, B:185:0x03b1, B:256:0x05c1, B:268:0x060d), top: B:289:0x0007, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05b9 A[Catch: all -> 0x0032, TryCatch #7 {, blocks: (B:4:0x0007, B:6:0x0021, B:12:0x0037, B:14:0x003b, B:17:0x0048, B:19:0x0052, B:21:0x007f, B:23:0x0087, B:25:0x008d, B:26:0x00a4, B:28:0x00aa, B:30:0x00b0, B:32:0x00c1, B:33:0x00c3, B:36:0x00cb, B:38:0x00dd, B:40:0x00e6, B:42:0x00ef, B:44:0x00fc, B:45:0x0126, B:47:0x012c, B:49:0x0132, B:51:0x013b, B:54:0x0143, B:57:0x014b, B:64:0x015c, B:67:0x0164, B:60:0x0153, B:68:0x0167, B:70:0x0171, B:73:0x0179, B:75:0x017d, B:76:0x0182, B:102:0x0259, B:104:0x025f, B:105:0x0266, B:107:0x026a, B:110:0x0278, B:112:0x027e, B:114:0x0284, B:115:0x028b, B:119:0x029d, B:188:0x03c2, B:190:0x03c8, B:192:0x03ce, B:194:0x03d6, B:196:0x03da, B:197:0x03dd, B:220:0x045b, B:223:0x04bc, B:225:0x04ce, B:229:0x04e4, B:231:0x04ea, B:233:0x04f6, B:234:0x0502, B:236:0x050a, B:238:0x0512, B:251:0x0555, B:253:0x059c, B:257:0x05e8, B:259:0x05ee, B:267:0x0609, B:260:0x05f2, B:262:0x05f8, B:264:0x0600, B:265:0x0604, B:254:0x05b9, B:255:0x05c0, B:241:0x051a, B:243:0x0524, B:245:0x052d, B:247:0x0534, B:250:0x053b, B:228:0x04d5, B:198:0x03eb, B:200:0x03f9, B:202:0x0408, B:204:0x040c, B:207:0x0415, B:209:0x0419, B:216:0x0446, B:218:0x044a, B:219:0x044d, B:214:0x0426, B:206:0x0410, B:215:0x043b, B:185:0x03b1, B:256:0x05c1, B:268:0x060d), top: B:289:0x0007, inners: #3 }] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void pageDisAppear(Object obj, UTTracker uTTracker) {
        boolean z;
        String str;
        Map<String, String> argsMap;
        String str2;
        Map<String, String> map;
        String str3;
        String str4;
        HashMap map2;
        String str_getSpmByUri;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        StringBuilder sb;
        UTPageStateObject orNewUTPageStateObject;
        long j;
        long j2;
        String string;
        String tpkString;
        boolean z2;
        Logger.m1865d(TAG, "pageDisAppear aPageObject", obj);
        if (!UTAnalytics.getInstance().isInit()) {
            Logger.m1868e(TAG, "pageDisAppear", "Please initialize UT_Analytics first");
            return;
        }
        if (obj != null) {
            if (this.mCurrentPageCacheKey == null) {
                Logger.m1868e("pageDisAppear", "UT has already recorded the page disappear event on this page");
                return;
            }
            UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(obj);
            boolean zIsPageAppearCalled = uTPageEventObject_getOrNewAUTPageEventObject.isPageAppearCalled();
            if (zIsPageAppearCalled) {
                UTTrackerListenerMgr.getInstance().pageDisAppear(uTTracker, obj);
                UTOperationStack.getInstance().addAction("pageDisAppear:" + obj.getClass().getSimpleName());
                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
                    if (1 == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatusCode()) {
                        this.mNextPageProperties = this.mBackupNextPageProperties;
                        this.mNextPageTmpProperties = this.mBackupNextPageTmpProperties;
                        UTVariables.getInstance().setH5Url(UTVariables.getInstance().getBackupH5Url());
                    }
                    if (1 == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatusCode() || uTPageEventObject_getOrNewAUTPageEventObject.isH5Called()) {
                        Logger.m1865d("pageDisAppear", "UTTracker.PAGE_STATUS_CODE_302 or PageEventObject.isH5Called");
                        UTPageStateObject orNewUTPageStateObject2 = getOrNewUTPageStateObject(obj);
                        if (orNewUTPageStateObject2 != null) {
                            orNewUTPageStateObject2.mIsH5Page = false;
                        }
                        _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject_getOrNewAUTPageEventObject);
                        _clearPageDisAppearContext();
                        return;
                    }
                }
                long pageAppearTimestamp = uTPageEventObject_getOrNewAUTPageEventObject.getPageAppearTimestamp();
                long jElapsedRealtime = SystemClock.elapsedRealtime() - uTPageEventObject_getOrNewAUTPageEventObject.getPageStayTimstamp();
                if (obj instanceof Activity) {
                    disPathcherPageChangerEvent(1, obj);
                    if (Logger.isDebug() && ((Activity) obj).getIntent() != null && ((Activity) obj).getIntent().getData() != null) {
                        Logger.m1869i("pageDisAppear", "uri=" + ((Activity) obj).getIntent().getData().toString());
                    }
                    Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
                    String string2 = pageUrl != null ? pageUrl.toString() : null;
                    Intent intent = ((Activity) obj).getIntent();
                    Uri data = intent != null ? intent.getData() : null;
                    String string3 = data != null ? data.toString() : null;
                    boolean z3 = ((string2 == null || string2.equals(string3)) && (string3 == null || string3.equals(string2))) ? false : true;
                    if (uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl() == null && z3) {
                        uTPageEventObject_getOrNewAUTPageEventObject.setPageUrl(data);
                    }
                }
                String pageName = uTPageEventObject_getOrNewAUTPageEventObject.getPageName();
                String refPage = uTPageEventObject_getOrNewAUTPageEventObject.getRefPage();
                if (refPage == null || refPage.length() == 0) {
                    refPage = "-";
                }
                Map<String, String> map3 = this.mPageProperties;
                if (map3 == null) {
                    map3 = new HashMap<>();
                }
                if (UTExtendSwitch.bJTrackExtend) {
                    if (obj instanceof Activity) {
                        Uri data2 = ((Activity) obj).getIntent().getData();
                        if (data2 != null) {
                            Object[] objArr = new Object[1];
                            StringBuilder sb2 = new StringBuilder();
                            str = pageName;
                            try {
                                sb2.append("uri:");
                                sb2.append(data2.toString());
                                objArr[0] = sb2.toString();
                                Logger.m1869i("JTrack", objArr);
                            } catch (Throwable unused) {
                            }
                        } else {
                            str = pageName;
                        }
                        if (StringUtils.isEmpty(uTPageEventObject_getOrNewAUTPageEventObject.getPageName())) {
                            argsMap = null;
                        } else {
                            Map<String, String> argsMap2 = JTrackExtend.getArgsMap(uTPageEventObject_getOrNewAUTPageEventObject.getPageName(), data2);
                            StringBuilder sb3 = new StringBuilder();
                            argsMap = argsMap2;
                            sb3.append("getArgsMap by pagename:");
                            sb3.append(uTPageEventObject_getOrNewAUTPageEventObject.getPageName());
                            Logger.m1869i("JTrack", sb3.toString());
                        }
                        if (argsMap == null || argsMap.size() == 0) {
                            argsMap = JTrackExtend.getArgsMap((Activity) obj, data2);
                            Logger.m1869i("JTrack", "getArgsMap by activity:" + obj.getClass().getName());
                        }
                        Map<String, String> map4 = argsMap;
                        if (map4 != null && map4.size() > 0) {
                            map3.putAll(map4);
                            Logger.m1869i("JTrack", "ArgsMap:" + StringUtils.convertMapToString(map4));
                        }
                    } else {
                        str = pageName;
                    }
                    if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                        map3.putAll(uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                    }
                    if (obj instanceof IUTPageTrack) {
                        IUTPageTrack iUTPageTrack = (IUTPageTrack) obj;
                        String referPage = iUTPageTrack.getReferPage();
                        if (!StringUtils.isEmpty(referPage)) {
                            refPage = referPage;
                        }
                        Map<String, String> pageProperties = iUTPageTrack.getPageProperties();
                        if (pageProperties != null && pageProperties.size() > 0) {
                            this.mPageProperties.putAll(pageProperties);
                            map3 = this.mPageProperties;
                        }
                        String pageName2 = iUTPageTrack.getPageName();
                        if (StringUtils.isEmpty(pageName2)) {
                            str2 = refPage;
                            map = map3;
                            str3 = str;
                        } else {
                            str3 = pageName2;
                            str2 = refPage;
                            map = map3;
                        }
                        String queryParameter = "";
                        String queryParameter2 = "";
                        String str11 = "";
                        z = zIsPageAppearCalled;
                        Uri pageUrl2 = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
                        if (pageUrl2 == null) {
                            str4 = "";
                        } else {
                            try {
                                map2 = new HashMap();
                                str4 = "";
                                try {
                                    str_getSpmByUri = _getSpmByUri(pageUrl2);
                                    if (!StringUtils.isEmpty(str_getSpmByUri)) {
                                        str5 = "";
                                        try {
                                            sb = new StringBuilder();
                                            str6 = "";
                                        } catch (Throwable th) {
                                            th = th;
                                            queryParameter = str5;
                                            Logger.m1865d("", th);
                                            str10 = queryParameter;
                                            str9 = queryParameter2;
                                            orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                            if (orNewUTPageStateObject == null) {
                                            }
                                            tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                                            if (!StringUtils.isEmpty(tpkString)) {
                                            }
                                            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                            }
                                            if (!"Page_Webview".equalsIgnoreCase(str3)) {
                                            }
                                        }
                                        try {
                                            sb.append(obj.getClass().getSimpleName());
                                            sb.append(obj.hashCode());
                                            String string4 = sb.toString();
                                            if (!this.mSPMObjectMap.containsKey(string4) || !str_getSpmByUri.equals(this.mSPMObjectMap.get(string4))) {
                                                map2.put(UTConstans.Args.UT_SPM, str_getSpmByUri);
                                                this.mSPMObjectMap.put(string4, str_getSpmByUri);
                                                _releaseSPMCacheObj(string4);
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            queryParameter = str5;
                                            queryParameter2 = str6;
                                            Logger.m1865d("", th);
                                            str10 = queryParameter;
                                            str9 = queryParameter2;
                                            orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                            if (orNewUTPageStateObject == null) {
                                            }
                                            tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                                            if (!StringUtils.isEmpty(tpkString)) {
                                            }
                                            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                            }
                                            if (!"Page_Webview".equalsIgnoreCase(str3)) {
                                            }
                                        }
                                    } else {
                                        str5 = "";
                                        str6 = "";
                                    }
                                    try {
                                        queryParameter = pageUrl2.getQueryParameter("utparamcnt");
                                    } catch (Throwable th3) {
                                        th = th3;
                                        str7 = str_getSpmByUri;
                                        queryParameter = str5;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    Logger.m1865d("", th);
                                    str10 = queryParameter;
                                    str9 = queryParameter2;
                                    orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                    if (orNewUTPageStateObject == null) {
                                    }
                                    tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                                    if (!StringUtils.isEmpty(tpkString)) {
                                    }
                                    if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                    }
                                    if (!"Page_Webview".equalsIgnoreCase(str3)) {
                                    }
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                str4 = "";
                            }
                            try {
                                queryParameter2 = pageUrl2.getQueryParameter("utparam");
                                try {
                                    String queryParameter3 = pageUrl2.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                                    try {
                                        if (StringUtils.isEmpty(queryParameter3)) {
                                            str8 = queryParameter;
                                        } else {
                                            str8 = queryParameter;
                                            try {
                                                map2.put(UTDataCollectorNodeColumn.SCM, queryParameter3);
                                            } catch (Throwable th6) {
                                                th = th6;
                                                str11 = queryParameter3;
                                                queryParameter = str8;
                                                str4 = str_getSpmByUri;
                                                Logger.m1865d("", th);
                                                str10 = queryParameter;
                                                str9 = queryParameter2;
                                                orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                                if (orNewUTPageStateObject == null) {
                                                }
                                                tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                                                if (!StringUtils.isEmpty(tpkString)) {
                                                }
                                                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                                }
                                                if (!"Page_Webview".equalsIgnoreCase(str3)) {
                                                }
                                            }
                                        }
                                        String queryParameter4 = pageUrl2.getQueryParameter("pg1stepk");
                                        if (StringUtils.isEmpty(queryParameter4)) {
                                            str11 = queryParameter3;
                                        } else {
                                            str11 = queryParameter3;
                                            try {
                                                map2.put("pg1stepk", queryParameter4);
                                            } catch (Throwable th7) {
                                                th = th7;
                                                queryParameter = str8;
                                                str4 = str_getSpmByUri;
                                                Logger.m1865d("", th);
                                                str10 = queryParameter;
                                                str9 = queryParameter2;
                                            }
                                        }
                                        if (!StringUtils.isEmpty(pageUrl2.getQueryParameter("point"))) {
                                            map2.put("issb", "1");
                                        }
                                        String str_getOutsideTTID = _getOutsideTTID(pageUrl2);
                                        if (!StringUtils.isEmpty(str_getOutsideTTID)) {
                                            ClientVariables.getInstance().setOutsideTTID(str_getOutsideTTID);
                                        }
                                        if (map2.size() > 0) {
                                            map.putAll(map2);
                                        }
                                        str9 = queryParameter2;
                                        str10 = str8;
                                        str4 = str_getSpmByUri;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        str11 = queryParameter3;
                                        str4 = str_getSpmByUri;
                                        Logger.m1865d("", th);
                                        str10 = queryParameter;
                                        str9 = queryParameter2;
                                        orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                        if (orNewUTPageStateObject == null) {
                                        }
                                        tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                                        if (!StringUtils.isEmpty(tpkString)) {
                                        }
                                        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                        }
                                        if (!"Page_Webview".equalsIgnoreCase(str3)) {
                                        }
                                    }
                                } catch (Throwable th9) {
                                    th = th9;
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                str7 = str_getSpmByUri;
                                str4 = str7;
                                queryParameter2 = str6;
                                Logger.m1865d("", th);
                                str10 = queryParameter;
                                str9 = queryParameter2;
                                orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                                if (orNewUTPageStateObject == null) {
                                }
                                tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                                if (!StringUtils.isEmpty(tpkString)) {
                                }
                                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                                }
                                if (!"Page_Webview".equalsIgnoreCase(str3)) {
                                }
                            }
                            orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                            if (orNewUTPageStateObject == null) {
                                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
                                    if (orNewUTPageStateObject.mIsBack) {
                                        clearUTPageStateObject(map);
                                    }
                                    map.putAll(orNewUTPageStateObject.getPageStatMap(false));
                                    j = jElapsedRealtime;
                                    j2 = pageAppearTimestamp;
                                } else {
                                    boolean zEquals = _getPageEventObjectCacheKey(obj).equals(this.mLastCacheKey);
                                    if (!orNewUTPageStateObject.mIsSwitchBackground) {
                                        if ("1".equals(map.get(SKIPBK)) || orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                                            orNewUTPageStateObject.mIsBack = false;
                                            orNewUTPageStateObject.mIsSkipBack = false;
                                        }
                                        if (!orNewUTPageStateObject.mIsBack || (orNewUTPageStateObject.mIsFrame && zEquals)) {
                                            z2 = zEquals;
                                            j = jElapsedRealtime;
                                            j2 = pageAppearTimestamp;
                                            refreshUTPageStateObject(orNewUTPageStateObject, map, str4, str9, str11, str10);
                                        } else {
                                            z2 = zEquals;
                                            j = jElapsedRealtime;
                                            j2 = pageAppearTimestamp;
                                        }
                                    } else {
                                        z2 = zEquals;
                                        j = jElapsedRealtime;
                                        j2 = pageAppearTimestamp;
                                        orNewUTPageStateObject.mIsBack = false;
                                        clearUTPageStateObject(map);
                                    }
                                    if (orNewUTPageStateObject.mIsBack) {
                                        clearUTPageStateObject(map);
                                    }
                                    forceSetSpm(orNewUTPageStateObject, uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                                    map.putAll(orNewUTPageStateObject.getPageStatMap(z2));
                                }
                                setLastCacheKey(_getPageEventObjectCacheKey(obj));
                                setLastCacheKeySpmUrl(orNewUTPageStateObject.mSpmUrl);
                                setLastCacheKeyScmUrl(orNewUTPageStateObject.mScmUrl);
                                setLastCacheKeyUtParam(orNewUTPageStateObject.mUtparamUrl);
                                setLastCacheKeyUtParamCnt(orNewUTPageStateObject.mUtparamCnt);
                                Logger.m1865d("", "mLastCacheKey:" + this.mLastCacheKey + ",mLastCacheKeySpmUrl:" + this.mLastCacheKeySpmUrl + ",mLastCacheKeyUtParam:" + this.mLastCacheKeyUtParam + ",mLastCacheKeyUtParamCnt:" + this.mLastCacheKeyUtParamCnt);
                                orNewUTPageStateObject.mIsBack = true;
                                orNewUTPageStateObject.mIsSwitchBackground = false;
                            } else {
                                j = jElapsedRealtime;
                                j2 = pageAppearTimestamp;
                            }
                            tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                            if (!StringUtils.isEmpty(tpkString)) {
                                map.put("_tpk", tpkString);
                            }
                            if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null && uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties().containsKey("_allow_override_value")) {
                                map.putAll(uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                                map.remove("_allow_override_value");
                            }
                            if ((!"Page_Webview".equalsIgnoreCase(str3) || (UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() && isDefaultActivityName(obj, str3))) && pageUrl2 != null) {
                                string = pageUrl2.toString();
                                if (!TextUtils.isEmpty(string)) {
                                    int iIndexOf = string.indexOf("?");
                                    String strSubstring = iIndexOf != -1 ? string.substring(0, iIndexOf) : string;
                                    if (!TextUtils.isEmpty(strSubstring)) {
                                        str3 = strSubstring;
                                    }
                                    Logger.m1865d("", "temp", string, "urlForPageName", strSubstring);
                                }
                            }
                            UTHitBuilders.UTPageHitBuilder uTPageHitBuilder = new UTHitBuilders.UTPageHitBuilder(str3);
                            uTPageHitBuilder.setReferPage(str2).setDurationOnPage(j).setProperties(map);
                            uTPageHitBuilder.setTmpProperties(uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties());
                            uTPageHitBuilder.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + j2);
                            uTPageHitBuilder.setProperty("_priority", "4");
                            UTVariables.getInstance().setRefPage(str3);
                            if (uTTracker == null) {
                                throw new NullPointerException("Tracker instance is null,please init sdk first.");
                            }
                            Map<String, String> mapProcessPagePvid = UTPvidHelper.processPagePvid(uTPageHitBuilder.build());
                            UTPageSequenceMgr.pushNode(obj, mapProcessPagePvid);
                            mapProcessPagePvid.put(UTEvent.TAG_UTEVENT, "1");
                            uTTracker.send(mapProcessPagePvid);
                            UTTrackerListenerMgr.getInstance().pageDisAppearEnd(uTTracker, obj, mapProcessPagePvid);
                        }
                        str10 = queryParameter;
                        str9 = queryParameter2;
                        orNewUTPageStateObject = getOrNewUTPageStateObject(obj);
                        if (orNewUTPageStateObject == null) {
                        }
                        tpkString = UTTPKBiz.getInstance().getTpkString(uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl(), map);
                        if (!StringUtils.isEmpty(tpkString)) {
                        }
                        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                            map.putAll(uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                            map.remove("_allow_override_value");
                        }
                        if (!"Page_Webview".equalsIgnoreCase(str3)) {
                            string = pageUrl2.toString();
                            if (!TextUtils.isEmpty(string)) {
                            }
                            UTHitBuilders.UTPageHitBuilder uTPageHitBuilder2 = new UTHitBuilders.UTPageHitBuilder(str3);
                            uTPageHitBuilder2.setReferPage(str2).setDurationOnPage(j).setProperties(map);
                            uTPageHitBuilder2.setTmpProperties(uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties());
                            uTPageHitBuilder2.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + j2);
                            uTPageHitBuilder2.setProperty("_priority", "4");
                            UTVariables.getInstance().setRefPage(str3);
                            if (uTTracker == null) {
                            }
                        } else {
                            string = pageUrl2.toString();
                            if (!TextUtils.isEmpty(string)) {
                            }
                            UTHitBuilders.UTPageHitBuilder uTPageHitBuilder22 = new UTHitBuilders.UTPageHitBuilder(str3);
                            uTPageHitBuilder22.setReferPage(str2).setDurationOnPage(j).setProperties(map);
                            uTPageHitBuilder22.setTmpProperties(uTPageEventObject_getOrNewAUTPageEventObject.getPageTmpProperties());
                            uTPageHitBuilder22.setProperty(LogField.RECORD_TIMESTAMP.toString(), "" + j2);
                            uTPageHitBuilder22.setProperty("_priority", "4");
                            UTVariables.getInstance().setRefPage(str3);
                            if (uTTracker == null) {
                            }
                        }
                    }
                }
            } else {
                z = zIsPageAppearCalled;
                Logger.m1868e("UT", "Please call pageAppear first(" + _getPageName(obj) + ").");
            }
            if (uTPageEventObject_getOrNewAUTPageEventObject.isSkipPage()) {
                _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject_getOrNewAUTPageEventObject);
            } else if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
                _releaseSkipFlagAndH5FlagPageObject(uTPageEventObject_getOrNewAUTPageEventObject);
            } else {
                _removeUTPageEventObject(obj);
            }
            if (z) {
                _clearPageDisAppearContext();
            }
        } else {
            Logger.m1868e("pageDisAppear", "The page object should not be null");
        }
    }

    private void forceSetSpm(UTPageStateObject uTPageStateObject, Map<String, String> map) {
        if (uTPageStateObject == null || map == null) {
            return;
        }
        String str = map.get(FORCE_SPM_CNT);
        if (!TextUtils.isEmpty(str)) {
            uTPageStateObject.mSpmCnt = str;
        }
        String str2 = map.get(FORCE_SPM_URL);
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        uTPageStateObject.mSpmUrl = str2;
    }

    public synchronized Map<String, String> getPageAllProperties(Activity activity) {
        String str;
        String queryParameter;
        String str2;
        String str3;
        Intent intent;
        if (activity != null) {
            if (this.mCurrentPageCacheKey != null) {
                UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
                if (!uTPageEventObject_getOrNewAUTPageEventObject.isPageAppearCalled()) {
                    Logger.m1868e("getPagePropertiesWithSpmAndUtparam", "activity isPageAppearCalled is false");
                    return null;
                }
                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
                    Logger.m1868e("getPagePropertiesWithSpmAndUtparam", "activity is UT_H5_IN_WebView");
                    return null;
                }
                UTPageStateObject uTPageStateObjectCopyUTPageStateObject = copyUTPageStateObject(getOrNewUTPageStateObject(activity));
                if (uTPageStateObjectCopyUTPageStateObject == null) {
                    Logger.m1868e("getPagePropertiesWithSpmAndUtparam", "getOrNewUTPageStateObject is null");
                    return null;
                }
                HashMap map = new HashMap();
                map.putAll(this.mPageProperties);
                if (uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties() != null) {
                    map.putAll(uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties());
                }
                String str_getSpmByUri = "";
                String queryParameter2 = "";
                String queryParameter3 = "";
                Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
                if (pageUrl == null && (intent = activity.getIntent()) != null) {
                    pageUrl = intent.getData();
                }
                if (pageUrl == null) {
                    str = str_getSpmByUri;
                    str2 = queryParameter2;
                    str3 = queryParameter3;
                    queryParameter = "";
                } else {
                    try {
                        str_getSpmByUri = _getSpmByUri(pageUrl);
                    } catch (Throwable unused) {
                    }
                    try {
                        queryParameter2 = pageUrl.getQueryParameter("utparamcnt");
                    } catch (Throwable unused2) {
                    }
                    try {
                        queryParameter3 = pageUrl.getQueryParameter("utparam");
                    } catch (Throwable unused3) {
                    }
                    try {
                        str = str_getSpmByUri;
                        queryParameter = pageUrl.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                        str2 = queryParameter2;
                        str3 = queryParameter3;
                    } catch (Throwable unused4) {
                        str = str_getSpmByUri;
                        str2 = queryParameter2;
                        str3 = queryParameter3;
                        queryParameter = "";
                    }
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if (!uTPageStateObjectCopyUTPageStateObject.mIsSwitchBackground) {
                    if ("1".equals(map.get(SKIPBK)) || uTPageStateObjectCopyUTPageStateObject.mIsSkipBackForever || uTPageStateObjectCopyUTPageStateObject.mIsSkipBack) {
                        uTPageStateObjectCopyUTPageStateObject.mIsBack = false;
                        uTPageStateObjectCopyUTPageStateObject.mIsSkipBack = false;
                    }
                    if (!uTPageStateObjectCopyUTPageStateObject.mIsBack || (uTPageStateObjectCopyUTPageStateObject.mIsFrame && zEquals)) {
                        refreshUTPageStateObject(uTPageStateObjectCopyUTPageStateObject, map, str, str3, queryParameter, str2);
                    }
                } else {
                    uTPageStateObjectCopyUTPageStateObject.mIsBack = false;
                    clearUTPageStateObject(map);
                }
                if (uTPageStateObjectCopyUTPageStateObject.mIsBack) {
                    clearUTPageStateObject(map);
                }
                forceSetSpm(uTPageStateObjectCopyUTPageStateObject, map);
                map.putAll(uTPageStateObjectCopyUTPageStateObject.getPageStatMap(zEquals));
                return map;
            }
        }
        Logger.m1868e("getPagePropertiesWithSpmAndUtparam", "activity or CurrentPageCacheKey is null");
        return null;
    }

    public static Map<String, String> encodeUtParam(Map<String, String> map) {
        if (map == null) {
            return map;
        }
        try {
            String str = map.get(UTPARAM_CNT);
            if (!TextUtils.isEmpty(str)) {
                map.put(UTPARAM_CNT, URLEncoder.encode(str));
            }
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
        try {
            String str2 = map.get(UTPARAM_URL);
            if (!TextUtils.isEmpty(str2)) {
                map.put(UTPARAM_URL, URLEncoder.encode(str2));
            }
        } catch (Throwable th2) {
            Logger.m1867e(null, th2, new Object[0]);
        }
        try {
            String str3 = map.get(UTPARAM_PRE);
            if (!TextUtils.isEmpty(str3)) {
                map.put(UTPARAM_PRE, URLEncoder.encode(str3));
            }
        } catch (Throwable th3) {
            Logger.m1867e(null, th3, new Object[0]);
        }
        try {
            String str4 = map.get("ut_seq");
            if (!TextUtils.isEmpty(str4)) {
                map.put("ut_seq", URLEncoder.encode(str4));
            }
        } catch (Throwable th4) {
            Logger.m1867e(null, th4, new Object[0]);
        }
        return map;
    }

    public synchronized String getPageSpmUrl(Activity activity) {
        Intent intent;
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str_getSpmByUri = "";
        Uri pageUrl = uTPageEventObject_getOrNewAUTPageEventObject.getPageUrl();
        if (pageUrl == null && (intent = activity.getIntent()) != null) {
            pageUrl = intent.getData();
        }
        if (pageUrl != null) {
            try {
                str_getSpmByUri = _getSpmByUri(pageUrl);
            } catch (Throwable unused) {
            }
        }
        if (!TextUtils.isEmpty(str_getSpmByUri)) {
            return str_getSpmByUri;
        }
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z = orNewUTPageStateObject.mIsBack;
            if (!orNewUTPageStateObject.mIsSwitchBackground) {
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if ((orNewUTPageStateObject.mIsFrame && zEquals) || !z) {
                    Map<String, String> pageProperties = uTPageEventObject_getOrNewAUTPageEventObject.getPageProperties();
                    String str = pageProperties.get(SPM_URL);
                    String str2 = pageProperties.get(UTDataCollectorNodeColumn.SPM_URL);
                    if (TextUtils.isEmpty(str)) {
                        str = !TextUtils.isEmpty(str2) ? str2 : pageProperties.get(UTConstans.Args.UT_SPM);
                    }
                    str_getSpmByUri = str;
                } else {
                    str_getSpmByUri = orNewUTPageStateObject.mSpmUrl;
                }
            } else {
                str_getSpmByUri = orNewUTPageStateObject.mSpmUrl;
            }
        }
        if (str_getSpmByUri == null) {
            str_getSpmByUri = "";
        }
        return str_getSpmByUri;
    }

    public synchronized String getPageSpmPre(Activity activity) {
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str = "";
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z = orNewUTPageStateObject.mIsBack;
            if (!orNewUTPageStateObject.mIsSwitchBackground) {
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if ((orNewUTPageStateObject.mIsFrame && zEquals) || !z) {
                    if (!TextUtils.isEmpty(this.mLastCacheKey)) {
                        str = this.mLastCacheKeySpmUrl;
                    }
                } else {
                    str = orNewUTPageStateObject.mSpmPre;
                }
            } else {
                str = orNewUTPageStateObject.mSpmPre;
            }
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    public synchronized String getPageScmPre(Activity activity) {
        if (activity == null) {
            return "";
        }
        UTPageEventObject uTPageEventObject_getOrNewAUTPageEventObject = _getOrNewAUTPageEventObject(activity);
        if (uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus() != null && UTPageStatus.UT_H5_IN_WebView == uTPageEventObject_getOrNewAUTPageEventObject.getPageStatus()) {
            return "";
        }
        String str = "";
        UTPageStateObject orNewUTPageStateObject = getOrNewUTPageStateObject(activity);
        if (orNewUTPageStateObject != null) {
            boolean z = orNewUTPageStateObject.mIsBack;
            if (!orNewUTPageStateObject.mIsSwitchBackground) {
                if (orNewUTPageStateObject.mIsSkipBackForever || orNewUTPageStateObject.mIsSkipBack) {
                    z = false;
                }
                boolean zEquals = _getPageEventObjectCacheKey(activity).equals(this.mLastCacheKey);
                if ((orNewUTPageStateObject.mIsFrame && zEquals) || !z) {
                    if (!TextUtils.isEmpty(this.mLastCacheKey)) {
                        str = this.mLastCacheKeyScmUrl;
                    }
                } else {
                    str = orNewUTPageStateObject.mScmPre;
                }
            } else {
                str = orNewUTPageStateObject.mScmPre;
            }
        }
        if (str == null) {
            str = "";
        }
        return str;
    }

    @Deprecated
    public synchronized void pageDisAppear(Object obj) {
        pageDisAppear(obj, UTAnalytics.getInstance().getDefaultTracker());
    }

    private static String _getOutsideTTID(Uri uri) {
        List<String> queryParameters;
        if (uri == null || (queryParameters = uri.getQueryParameters("ttid")) == null) {
            return null;
        }
        for (String str : queryParameters) {
            if (!str.contains(DinamicConstant.DINAMIC_PREFIX_AT) && !str.contains("%40")) {
                return str;
            }
        }
        return null;
    }

    private static String _getPageName(Object obj) {
        String simpleName = obj.getClass().getSimpleName();
        return simpleName.toLowerCase().endsWith("activity") ? simpleName.substring(0, simpleName.length() - 8) : simpleName;
    }

    private static boolean isDefaultActivityName(Object obj, String str) {
        String str_getPageName;
        return (obj instanceof Activity) && (str_getPageName = _getPageName(obj)) != null && str_getPageName.equalsIgnoreCase(str);
    }

    public void pageDestroyed(Activity activity) {
        String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(activity);
        if (this.mPageStateObjects.containsKey(str_getPageEventObjectCacheKey)) {
            this.mPageStateObjects.remove(str_getPageEventObjectCacheKey);
        }
        if (this.mClearUTPageStateObjectList.contains(str_getPageEventObjectCacheKey)) {
            this.mClearUTPageStateObjectList.remove(str_getPageEventObjectCacheKey);
        }
        _releaseUTPageStateObject();
    }

    public void pageSwitchBackground() {
        UTPageStateObject uTPageStateObject;
        if (!this.mPageStateObjects.containsKey(this.mLastCacheKey) || (uTPageStateObject = this.mPageStateObjects.get(this.mLastCacheKey)) == null) {
            return;
        }
        uTPageStateObject.mIsSwitchBackground = true;
    }

    public synchronized UTPageStateObject getOrNewUTPageStateObject(Object obj) {
        try {
            if (!(obj instanceof Activity)) {
                return null;
            }
            String str_getPageEventObjectCacheKey = _getPageEventObjectCacheKey(obj);
            if (!this.mClearUTPageStateObjectList.contains(str_getPageEventObjectCacheKey)) {
                this.mClearUTPageStateObjectList.add(str_getPageEventObjectCacheKey);
            }
            if (this.mPageStateObjects.containsKey(str_getPageEventObjectCacheKey)) {
                return this.mPageStateObjects.get(str_getPageEventObjectCacheKey);
            }
            UTPageStateObject uTPageStateObject = new UTPageStateObject();
            this.mPageStateObjects.put(str_getPageEventObjectCacheKey, uTPageStateObject);
            return uTPageStateObject;
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void _releaseUTPageStateObject() {
        if (this.mClearUTPageStateObjectList.size() > 100) {
            for (int i = 0; i < 50; i++) {
                String strPoll = this.mClearUTPageStateObjectList.poll();
                if (strPoll != null && this.mPageStateObjects.containsKey(strPoll)) {
                    this.mPageStateObjects.remove(strPoll);
                }
            }
        }
    }

    private void clearUTPageStateObject(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        map.remove("spm-cnt");
        map.remove(SPM_URL);
        map.remove("spm-pre");
        map.remove(UTPARAM_CNT);
        map.remove(UTPARAM_URL);
        map.remove(UTPARAM_PRE);
        map.remove("scm-pre");
    }

    private void refreshUTPageStateObject(UTPageStateObject uTPageStateObject, Map<String, String> map, String str, String str2, String str3, String str4) {
        String str5 = map.get("spm-cnt");
        if (!TextUtils.isEmpty(str5)) {
            uTPageStateObject.mSpmCnt = str5;
        } else {
            uTPageStateObject.mSpmCnt = map.get(UTDataCollectorNodeColumn.SPM_CNT);
        }
        uTPageStateObject.mSpmUrl = getSpmUrl(map, str);
        if (!TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mSpmPre = this.mLastCacheKeySpmUrl;
        } else {
            uTPageStateObject.mSpmPre = "";
        }
        if (!TextUtils.isEmpty(str3)) {
            uTPageStateObject.mScmUrl = str3;
        } else {
            uTPageStateObject.mScmUrl = map.get(UTDataCollectorNodeColumn.SCM);
        }
        if (!TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mScmPre = this.mLastCacheKeyScmUrl;
        } else {
            uTPageStateObject.mScmPre = "";
        }
        String strRefreshUtParam = refreshUtParam(map.get(UTPARAM_CNT), str4);
        if (!TextUtils.isEmpty(strRefreshUtParam)) {
            uTPageStateObject.mUtparamCnt = strRefreshUtParam;
        } else {
            uTPageStateObject.mUtparamCnt = "";
        }
        uTPageStateObject.mUtparamUrl = refreshUtParam(str2, refreshUtParam(map.get(UTPARAM_URL), !TextUtils.isEmpty(this.mLastCacheKey) ? this.mLastCacheKeyUtParamCnt : ""));
        if (!TextUtils.isEmpty(this.mLastCacheKey)) {
            uTPageStateObject.mUtparamPre = this.mLastCacheKeyUtParam;
        } else {
            uTPageStateObject.mUtparamPre = "";
        }
    }

    private String getSpmUrl(Map<String, String> map, String str) {
        if (map == null) {
            return str;
        }
        String str2 = map.get(SPM_URL);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        String str3 = map.get(UTDataCollectorNodeColumn.SPM_URL);
        if (!TextUtils.isEmpty(str3)) {
            return str3;
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str4 = map.get(UTConstans.Args.UT_SPM);
        return !TextUtils.isEmpty(str4) ? str4 : "";
    }

    private String _getSpmByUri(Uri uri) {
        String queryParameter = uri.getQueryParameter(UTConstans.Args.UT_SPM);
        if (StringUtils.isEmpty(queryParameter)) {
            try {
                uri = Uri.parse(URLDecoder.decode(uri.toString(), "UTF-8"));
                queryParameter = uri.getQueryParameter(UTConstans.Args.UT_SPM);
            } catch (Exception e) {
                Logger.m1872w("", e, new Object[0]);
            }
        }
        if (!StringUtils.isEmpty(queryParameter)) {
            return queryParameter;
        }
        String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SPM_URL);
        if (!StringUtils.isEmpty(queryParameter2)) {
            return queryParameter2;
        }
        try {
            return Uri.parse(URLDecoder.decode(uri.toString(), "UTF-8")).getQueryParameter(UTDataCollectorNodeColumn.SPM_URL);
        } catch (Exception e2) {
            Logger.m1872w("", e2, new Object[0]);
            return queryParameter2;
        }
    }

    public String refreshUtParam(String str, String str2) {
        try {
            Map<String, Object> jsonToMap = !TextUtils.isEmpty(str) ? parseJsonToMap(str) : null;
            Map<String, Object> jsonToMap2 = TextUtils.isEmpty(str2) ? null : parseJsonToMap(str2);
            if (!isEmptyMap(jsonToMap) && !isEmptyMap(jsonToMap2)) {
                jsonToMap2.putAll(jsonToMap);
                clearMapEmptyValue(jsonToMap2);
                return JSON.toJSONString(jsonToMap2);
            }
            if (!isEmptyMap(jsonToMap) && isEmptyMap(jsonToMap2)) {
                clearMapEmptyValue(jsonToMap);
                return JSON.toJSONString(jsonToMap);
            }
            if (!isEmptyMap(jsonToMap) || isEmptyMap(jsonToMap2)) {
                return "";
            }
            clearMapEmptyValue(jsonToMap2);
            return JSON.toJSONString(jsonToMap2);
        } catch (Exception e) {
            Logger.m1865d("", e);
            return "";
        }
    }

    private boolean isEmptyMap(Map<String, Object> map) {
        return map == null || map.size() < 1;
    }

    private void clearMapEmptyValue(Map<String, Object> map) {
        try {
            Iterator<Map.Entry<String, Object>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Object value = it.next().getValue();
                if (value == null) {
                    it.remove();
                } else if ((value instanceof String) && TextUtils.isEmpty((String) value)) {
                    it.remove();
                }
            }
        } catch (Exception e) {
            Logger.m1865d("", e);
        }
    }

    private Map<String, Object> parseJsonToMap(String str) {
        try {
            return (Map) JSON.parseObject(str, Map.class);
        } catch (Exception unused) {
            return null;
        }
    }
}
