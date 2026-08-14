package com.p1580ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.analytics.core.config.UTTPKBiz;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.p1580ut.mini.UTPageHitHelper;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.p1580ut.mini.internal.UTTeamWork;
import com.taobao.ju.track.JTrack;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTHybridHelper {
    private static final String TAG = "UTHybridHelper";
    private static UTHybridHelper s_instance = new UTHybridHelper();

    public static UTHybridHelper getInstance() {
        return s_instance;
    }

    public void setH5Url(String str) {
        UTAnalytics.getInstance().getDefaultTracker().setH5Url(str);
    }

    public void h5UT(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        if (Logger.isDebug()) {
            Logger.m1865d(TAG, "h5UT view", obj, "dataMap", map);
        }
        if (map == null || map.size() == 0) {
            Logger.m1868e(TAG, "h5UT dataMap is empty");
            return;
        }
        String str = map.get("functype");
        if (str == null) {
            Logger.m1868e(TAG, "h5UT funcType is null");
            return;
        }
        String str2 = map.get("utjstype");
        if (str2 != null && !str2.equals("0") && !str2.equals("1")) {
            Logger.m1868e(TAG, "h5UT utjstype should be 1 or 0 or null");
            return;
        }
        map.remove("functype");
        Date date = new Date();
        if (str.equals("2001")) {
            h5Page(date, map, obj);
            UTTeamWork.getInstance().dispatchH5JSCall(obj, map);
        } else {
            h5Ctrl(str, date, map);
        }
    }

    public void h5UT2(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        if (Logger.isDebug()) {
            Logger.m1865d(TAG, "h5UT2 view", obj, "dataMap", map);
        }
        if (map == null || map.size() == 0) {
            Logger.m1868e("h5UT", "dataMap is empty");
            return;
        }
        String strRemove = map.remove("functype");
        if (strRemove == null) {
            Logger.m1868e("h5UT", "funcType is null");
            return;
        }
        if (strRemove.equals(UTDataCollectorNodeColumn.PAGE)) {
            map.remove("funcId");
            h5Page2(map, obj);
            UTTeamWork.getInstance().dispatchH5JSCall(obj, map);
        } else if (strRemove.equals("ctrl")) {
            h5Ctrl2(map);
        }
    }

    private void h5Ctrl2(Map<String, String> map) throws IllegalAccessException, InstantiationException {
        int i;
        if (map == null || map.size() == 0) {
            return;
        }
        try {
            i = Integer.parseInt(map.remove("funcId"));
        } catch (Throwable unused) {
            i = -1;
        }
        if (i == -1) {
            return;
        }
        String strRemove = map.remove("url");
        if (strRemove == null || StringUtils.isEmpty(strRemove)) {
            Logger.m1869i("h5Ctrl", "pageName is null,return");
            return;
        }
        String strRemove2 = map.remove("logkey");
        if (strRemove2 == null || StringUtils.isEmpty(strRemove2)) {
            Logger.m1869i("h5Ctrl", "logkey is null,return");
            return;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strRemove, i, strRemove2, null, null, map);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            Logger.m1868e("h5Ctrl event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
    }

    private void h5Page2(Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        int i;
        Map<String, String> uTPageStateObjectSpmMap;
        Logger.m1863d();
        if (map == null || map.size() == 0) {
            Logger.m1869i("h5Page2", "dataMap is null or empty,return");
            return;
        }
        String strRemove = map.remove("url");
        if (strRemove == null || StringUtils.isEmpty(strRemove)) {
            Logger.m1869i("h5Page2", "pageName is null,return");
            return;
        }
        String refPage = UTVariables.getInstance().getRefPage();
        int i2 = UTPageHitHelper.getInstance().isH52001(obj) ? 2001 : 2006;
        HashMap map2 = new HashMap(map);
        HashMap map3 = new HashMap();
        if (2001 == i2) {
            UTVariables.getInstance().setRefPage(strRemove);
            Map<String, String> nextPageProperties = UTPageHitHelper.getInstance().getNextPageProperties(obj);
            if (nextPageProperties != null && nextPageProperties.size() > 0) {
                map2.putAll(nextPageProperties);
            }
            Map<String, String> nextPageTmpProperties = UTPageHitHelper.getInstance().getNextPageTmpProperties(obj);
            if (nextPageTmpProperties != null && nextPageTmpProperties.size() > 0) {
                map3.putAll(nextPageTmpProperties);
            }
            if ((obj instanceof Activity) && (uTPageStateObjectSpmMap = getUTPageStateObjectSpmMap(obj, map, strRemove, map.get("_h5url"), nextPageProperties)) != null) {
                map2.putAll(uTPageStateObjectSpmMap);
            }
        }
        int i3 = i2;
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(strRemove, i2, refPage, null, null, map2);
        uTOriginalCustomHitBuilder.setTmpProperties(map3);
        try {
            String tpkString = UTTPKBiz.getInstance().getTpkString(Uri.parse(map.get("_h5url")), null);
            if (!StringUtils.isEmpty(tpkString)) {
                uTOriginalCustomHitBuilder.setProperty("_tpk", tpkString);
            }
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            Map<String, String> mapBuild = uTOriginalCustomHitBuilder.build();
            if (i3 == 2001) {
                UTPageSequenceMgr.pushNode(obj, mapBuild);
                i = i3;
                beginEvent(mapBuild, obj, strRemove, refPage, map2);
            } else {
                i = i3;
            }
            defaultTracker.send(UTPvidHelper.processH5PagePvid(i, mapBuild));
        } else {
            Logger.m1868e("h5Page event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
        UTPageHitHelper.getInstance().setH5Called(obj);
    }

    private void beginEvent(Map<String, String> map, Object obj, String str, String str2, Map<String, String> map2) {
        try {
            UTEvent eventByKey = UTEventTracker.getInstance().getEventByKey(UTEventTracker.getInstance().getKeyForObject(obj));
            eventByKey.setEventId(2001);
            eventByKey.setContext(obj);
            eventByKey.setPageName(str);
            eventByKey.setArg1(str2);
            eventByKey.updateProperties(map2);
            eventByKey.setH5Pv(true);
            UTEventTracker.getInstance().beginEvent(eventByKey);
            map.put(UTEvent.TAG_UTEVENT, "1");
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:12|(1:22)(2:17|(1:19)(12:21|23|(1:25)(1:26)|27|(6:29|(1:33)|34|(1:38)|39|(1:41))|60|42|(1:44)|48|(3:50|(1:52)(1:53)|54)(1:55)|56|57))|20|23|(0)(0)|27|(0)|60|42|(0)|48|(0)(0)|56|57) */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d8, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d9, code lost:
    
        r0.printStackTrace();
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d2 A[Catch: Exception -> 0x00d8, TRY_LEAVE, TryCatch #0 {Exception -> 0x00d8, blocks: (B:42:0x00bf, B:44:0x00d2), top: B:60:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0104  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void h5Page(Date date, Map<String, String> map, Object obj) throws IllegalAccessException, InstantiationException {
        Map<String, String> mapH5PageParseArgsWithAplus;
        Map<String, String> map2;
        int i;
        UTTracker defaultTracker;
        int i2;
        String tpkString;
        Logger.m1863d();
        if (map == null || map.size() == 0) {
            return;
        }
        String str = map.get("urlpagename");
        String str2 = map.get("url");
        String h5PageName = getH5PageName(str, str2);
        if (h5PageName == null || StringUtils.isEmpty(h5PageName)) {
            Logger.m1868e("h5Page", "pageName is null,return");
            return;
        }
        String str3 = map.get("utjstype");
        map.remove("utjstype");
        if (str3 == null || str3.equals("0")) {
            mapH5PageParseArgsWithAplus = h5PageParseArgsWithAplus(map);
        } else if (str3.equals("1")) {
            mapH5PageParseArgsWithAplus = h5PageParseArgsWithOutAplus(map);
        } else {
            map2 = null;
            i = !UTPageHitHelper.getInstance().isH52001(obj) ? 2001 : 2006;
            String refPage = UTVariables.getInstance().getRefPage();
            UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(h5PageName, i, refPage, null, null, map2);
            if (2001 == i) {
                UTVariables.getInstance().setRefPage(h5PageName);
                Map<String, String> nextPageProperties = UTPageHitHelper.getInstance().getNextPageProperties(obj);
                if (nextPageProperties != null && nextPageProperties.size() > 0) {
                    uTOriginalCustomHitBuilder.setProperties(nextPageProperties);
                }
                Map<String, String> nextPageTmpProperties = UTPageHitHelper.getInstance().getNextPageTmpProperties(obj);
                if (nextPageTmpProperties != null && nextPageTmpProperties.size() > 0) {
                    uTOriginalCustomHitBuilder.setTmpProperties(nextPageTmpProperties);
                }
                if (obj instanceof Activity) {
                    uTOriginalCustomHitBuilder.setProperties(getUTPageStateObjectSpmMap(obj, map, str2, nextPageProperties));
                }
            }
            tpkString = UTTPKBiz.getInstance().getTpkString(Uri.parse(str2), null);
            if (!StringUtils.isEmpty(tpkString)) {
                uTOriginalCustomHitBuilder.setProperty("_tpk", tpkString);
            }
            defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
            if (defaultTracker == null) {
                Map<String, String> mapBuild = uTOriginalCustomHitBuilder.build();
                if (i == 2001) {
                    UTPageSequenceMgr.pushNode(obj, mapBuild);
                    i2 = i;
                    beginEvent(mapBuild, obj, h5PageName, refPage, map2);
                } else {
                    i2 = i;
                }
                defaultTracker.send(UTPvidHelper.processH5PagePvid(i2, mapBuild));
            } else {
                Logger.m1868e("h5Page event error", "Fatal Error,must call setRequestAuthentication method first.");
            }
            UTPageHitHelper.getInstance().setH5Called(obj);
        }
        map2 = mapH5PageParseArgsWithAplus;
        if (!UTPageHitHelper.getInstance().isH52001(obj)) {
        }
        String refPage2 = UTVariables.getInstance().getRefPage();
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder2 = new UTOriginalCustomHitBuilder(h5PageName, i, refPage2, null, null, map2);
        if (2001 == i) {
        }
        tpkString = UTTPKBiz.getInstance().getTpkString(Uri.parse(str2), null);
        if (!StringUtils.isEmpty(tpkString)) {
        }
        defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker == null) {
        }
        UTPageHitHelper.getInstance().setH5Called(obj);
    }

    private void h5Ctrl(String str, Date date, Map<String, String> map) throws IllegalAccessException, InstantiationException {
        int i;
        Map<String, String> mapH5CtrlParseArgsWithAplus;
        try {
            i = Integer.parseInt(str);
        } catch (Throwable unused) {
            i = -1;
        }
        if (i == -1 || map == null || map.size() == 0) {
            return;
        }
        String h5PageName = getH5PageName(map.get("urlpagename"), map.get("url"));
        if (h5PageName == null || StringUtils.isEmpty(h5PageName)) {
            Logger.m1869i("h5Ctrl", "pageName is null,return");
            return;
        }
        String str2 = map.get("logkey");
        if (str2 == null || StringUtils.isEmpty(str2)) {
            Logger.m1869i("h5Ctrl", "logkey is null,return");
            return;
        }
        String str3 = map.get("utjstype");
        map.remove("utjstype");
        if (str3 == null || str3.equals("0")) {
            mapH5CtrlParseArgsWithAplus = h5CtrlParseArgsWithAplus(map);
        } else {
            mapH5CtrlParseArgsWithAplus = str3.equals("1") ? h5CtrlParseArgsWithOutAplus(map) : null;
        }
        UTOriginalCustomHitBuilder uTOriginalCustomHitBuilder = new UTOriginalCustomHitBuilder(h5PageName, i, str2, null, null, mapH5CtrlParseArgsWithAplus);
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTOriginalCustomHitBuilder.build());
        } else {
            Logger.m1868e("h5Ctrl event error", "Fatal Error,must call setRequestAuthentication method first.");
        }
    }

    private Map<String, String> h5PageParseArgsWithAplus(Map<String, String> map) {
        Map argsMap;
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("url");
        map2.put("_h5url", str == null ? "" : str);
        if (str != null) {
            try {
                int iIndexOf = str.indexOf(63);
                if (iIndexOf > 0 && (argsMap = JTrack.Page.getArgsMap(str.substring(0, iIndexOf), Uri.parse(str))) != null) {
                    map2.putAll(argsMap);
                }
            } catch (Throwable unused) {
            }
        }
        if (str != null) {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter(UTConstans.Args.UT_SPM);
            if (queryParameter != null && !StringUtils.isEmpty(queryParameter)) {
                map2.put(UTConstans.Args.UT_SPM, queryParameter);
            } else {
                map2.put(UTConstans.Args.UT_SPM, "0.0.0.0");
            }
            String queryParameter2 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
            if (queryParameter2 != null && !StringUtils.isEmpty(queryParameter2)) {
                map2.put(UTDataCollectorNodeColumn.SCM, queryParameter2);
            }
            String queryParameter3 = uri.getQueryParameter("pg1stepk");
            if (queryParameter3 != null && !StringUtils.isEmpty(queryParameter3)) {
                map2.put("pg1stepk", queryParameter3);
            }
            if (!StringUtils.isEmpty(uri.getQueryParameter("point"))) {
                map2.put("issb", "1");
            }
        } else {
            map2.put(UTConstans.Args.UT_SPM, "0.0.0.0");
        }
        String str2 = map.get("spmcnt");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_spmcnt", str2);
        String str3 = map.get("spmpre");
        if (str3 == null) {
            str3 = "";
        }
        map2.put("_spmpre", str3);
        String str4 = map.get("lzsid");
        if (str4 == null) {
            str4 = "";
        }
        map2.put("_lzsid", str4);
        String str5 = map.get("extendargs");
        if (str5 == null) {
            str5 = "";
        }
        map2.put("_h5ea", str5);
        String str6 = map.get("cna");
        map2.put("_cna", str6 != null ? str6 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5PageParseArgsWithOutAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("url");
        if (str == null) {
            str = "";
        }
        map2.put("_h5url", str);
        String str2 = map.get("extendargs");
        map2.put("_h5ea", str2 != null ? str2 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5CtrlParseArgsWithAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("logkeyargs");
        if (str == null) {
            str = "";
        }
        map2.put("_lka", str);
        String str2 = map.get("cna");
        if (str2 == null) {
            str2 = "";
        }
        map2.put("_cna", str2);
        String str3 = map.get("extendargs");
        map2.put("_h5ea", str3 != null ? str3 : "");
        map2.put("_ish5", "1");
        return map2;
    }

    private Map<String, String> h5CtrlParseArgsWithOutAplus(Map<String, String> map) {
        if (map == null || map.size() == 0) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str = map.get("extendargs");
        if (str == null) {
            str = "";
        }
        map2.put("_h5ea", str);
        map2.put("_ish5", "1");
        return map2;
    }

    private String getH5PageName(String str, String str2) {
        if (str != null && !StringUtils.isEmpty(str)) {
            return str;
        }
        if (StringUtils.isEmpty(str2)) {
            return "";
        }
        int iIndexOf = str2.indexOf("?");
        return iIndexOf == -1 ? str2 : str2.substring(0, iIndexOf);
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, Map<String, String> map2) {
        return getUTPageStateObjectSpmMap(obj, map, str, "", map2, false);
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, String str2, Map<String, String> map2) {
        return getUTPageStateObjectSpmMap(obj, map, str, str2, map2, true);
    }

    private Map<String, String> getUTPageStateObjectSpmMap(Object obj, Map<String, String> map, String str, String str2, Map<String, String> map2, boolean z) {
        String str3;
        String str4;
        String str5;
        String strRefreshUtParam;
        String queryParameter;
        String queryParameter2;
        Object obj2;
        String str6;
        String str7;
        String str8;
        String str9;
        UTPageHitHelper.UTPageStateObject orNewUTPageStateObject = UTPageHitHelper.getInstance().getOrNewUTPageStateObject(obj);
        String queryParameter3 = null;
        if (orNewUTPageStateObject == null) {
            return null;
        }
        if (map2 == null) {
            str3 = "";
            str4 = "";
        } else {
            str3 = map2.get("utparam-url");
            str4 = map2.get("utparam-cnt");
        }
        if (z) {
            String str10 = map.get("spm-cnt");
            strRefreshUtParam = map.get("utparam-cnt");
            queryParameter = map.get("spm-url");
            queryParameter2 = map.get("utparam-url");
            String queryParameter4 = map.get(UTDataCollectorNodeColumn.SCM);
            try {
                if (!TextUtils.isEmpty(str2)) {
                    Uri uri = Uri.parse(str2);
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = uri.getQueryParameter(UTConstans.Args.UT_SPM);
                    }
                    if (TextUtils.isEmpty(queryParameter2)) {
                        queryParameter2 = uri.getQueryParameter("utparam");
                    }
                    if (TextUtils.isEmpty(queryParameter4)) {
                        queryParameter4 = uri.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    }
                }
            } catch (Exception unused) {
            }
            try {
                if (!TextUtils.isEmpty(str)) {
                    Uri uri2 = Uri.parse(str);
                    if (TextUtils.isEmpty(queryParameter)) {
                        queryParameter = uri2.getQueryParameter(UTConstans.Args.UT_SPM);
                    }
                    if (TextUtils.isEmpty(queryParameter2)) {
                        queryParameter2 = uri2.getQueryParameter("utparam");
                    }
                    if (TextUtils.isEmpty(queryParameter4)) {
                        queryParameter4 = uri2.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    }
                }
            } catch (Exception unused2) {
            }
            str5 = str10;
            queryParameter3 = queryParameter4;
        } else {
            str5 = map.get("spmcnt");
            strRefreshUtParam = map.get("utparamcnt");
            try {
                Uri uri3 = Uri.parse(str);
                String queryParameter5 = uri3.getQueryParameter(UTConstans.Args.UT_SPM);
                try {
                    queryParameter2 = uri3.getQueryParameter("utparam");
                    try {
                        queryParameter3 = uri3.getQueryParameter(UTDataCollectorNodeColumn.SCM);
                    } catch (Exception unused3) {
                    }
                } catch (Exception unused4) {
                    queryParameter2 = null;
                }
                queryParameter = queryParameter5;
            } catch (Exception unused5) {
                queryParameter = null;
                queryParameter2 = null;
            }
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mSpmUrl)) {
            orNewUTPageStateObject.mSpmUrl = queryParameter;
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mUtparamUrl)) {
            orNewUTPageStateObject.mUtparamUrl = queryParameter2;
        }
        if (TextUtils.isEmpty(orNewUTPageStateObject.mScmUrl)) {
            orNewUTPageStateObject.mScmUrl = queryParameter3;
        }
        if (!orNewUTPageStateObject.mIsH5Page || checkUtUpdateSpm(map)) {
            orNewUTPageStateObject.mSpmCnt = str5;
            orNewUTPageStateObject.mSpmUrl = queryParameter;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                orNewUTPageStateObject.mSpmPre = UTPageHitHelper.getInstance().getLastCacheKeySpmUrl();
            }
            orNewUTPageStateObject.mScmUrl = queryParameter3;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKey())) {
                orNewUTPageStateObject.mScmPre = UTPageHitHelper.getInstance().getLastCacheKeyScmUrl();
            }
            orNewUTPageStateObject.mIsBack = true;
            strRefreshUtParam = UTPageHitHelper.getInstance().refreshUtParam(strRefreshUtParam, str4);
            orNewUTPageStateObject.mUtparamCnt = strRefreshUtParam;
            queryParameter2 = UTPageHitHelper.getInstance().refreshUtParam(UTPageHitHelper.getInstance().refreshUtParam(queryParameter2, str3), UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
            orNewUTPageStateObject.mUtparamUrl = queryParameter2;
            if (!TextUtils.isEmpty(UTPageHitHelper.getInstance().getLastCacheKeyUtParam())) {
                orNewUTPageStateObject.mUtparamPre = UTPageHitHelper.getInstance().getLastCacheKeyUtParam();
            }
            UTPageHitHelper.getInstance().setLastCacheKey(_getPageEventObjectCacheKey(obj));
            UTPageHitHelper.getInstance().setLastCacheKeySpmUrl(queryParameter);
            UTPageHitHelper.getInstance().setLastCacheKeyScmUrl(queryParameter3);
            UTPageHitHelper.getInstance().setLastCacheKeyUtParam(queryParameter2);
            UTPageHitHelper.getInstance().setLastCacheKeyUtParamCnt(strRefreshUtParam);
            if (Logger.isDebug()) {
                Logger.m1865d(TAG, "h5Page mLastCacheKey", UTPageHitHelper.getInstance().getLastCacheKey(), "mLastCacheKeySpmUrl", UTPageHitHelper.getInstance().getLastCacheKeySpmUrl(), "mLastCacheKeyUtParam", UTPageHitHelper.getInstance().getLastCacheKeyUtParam(), "mLastCacheKeyUtParamCnt", UTPageHitHelper.getInstance().getLastCacheKeyUtParamCnt());
                Logger.m1865d(TAG, "UTHybridHelper lPageStateObject PageStatMap", orNewUTPageStateObject.getPageStatMap(false));
            }
        }
        orNewUTPageStateObject.mIsH5Page = true;
        String str11 = queryParameter2;
        if (z) {
            str6 = strRefreshUtParam;
            str7 = map.get("spm-pre");
            obj2 = UTDataCollectorNodeColumn.SCM;
            Logger.m1865d(TAG, "UTHybridHelper spm-pre", str7);
            if (TextUtils.isEmpty(str7)) {
                str7 = orNewUTPageStateObject.mSpmPre;
                Logger.m1865d(TAG, "UTHybridHelper mSpmPre", str7);
            }
            str8 = map.get("scm-pre");
            Logger.m1865d(TAG, "UTHybridHelper scm-pre", str8);
            if (TextUtils.isEmpty(str8)) {
                str8 = orNewUTPageStateObject.mScmPre;
                Logger.m1865d(TAG, "UTHybridHelper mScmPre", str8);
            }
            str9 = map.get("utparam-pre");
            Logger.m1865d(TAG, "UTHybridHelper utparam-pre", str9);
            if (TextUtils.isEmpty(str9)) {
                str9 = orNewUTPageStateObject.mUtparamPre;
                Logger.m1865d(TAG, "UTHybridHelper mUtparamPre", str9);
            }
        } else {
            obj2 = UTDataCollectorNodeColumn.SCM;
            str6 = strRefreshUtParam;
            String str12 = map.get("spmpre");
            Logger.m1865d(TAG, "UTHybridHelper _spmpre", str12);
            if (TextUtils.isEmpty(str12)) {
                str12 = orNewUTPageStateObject.mSpmPre;
                Logger.m1865d(TAG, "UTHybridHelper mSpmPre", str12);
            }
            str7 = str12;
            str8 = map.get("scmpre");
            Logger.m1865d(TAG, "UTHybridHelper _scmpre", str8);
            if (TextUtils.isEmpty(str8)) {
                str8 = orNewUTPageStateObject.mScmPre;
                Logger.m1865d(TAG, "UTHybridHelper mScmPre", str8);
            }
            str9 = map.get("utparampre");
            Logger.m1865d(TAG, "UTHybridHelper _utparampre", str9);
            if (TextUtils.isEmpty(str9)) {
                str9 = orNewUTPageStateObject.mUtparamPre;
                Logger.m1865d(TAG, "UTHybridHelper mUtparamPre", str9);
            }
        }
        HashMap map3 = new HashMap();
        if (!TextUtils.isEmpty(str5)) {
            map3.put("spm-cnt", str5);
        }
        if (!TextUtils.isEmpty(queryParameter)) {
            map3.put("spm-url", queryParameter);
        }
        if (!TextUtils.isEmpty(str7)) {
            map3.put("spm-pre", str7);
        }
        if (!TextUtils.isEmpty(queryParameter3)) {
            map3.put(obj2, queryParameter3);
        }
        if (!TextUtils.isEmpty(str8)) {
            map3.put("scm-pre", str8);
        }
        if (!TextUtils.isEmpty(str6)) {
            map3.put("utparam-cnt", str6);
        }
        if (!TextUtils.isEmpty(str11)) {
            map3.put("utparam-url", str11);
        }
        if (!TextUtils.isEmpty(str9)) {
            map3.put("utparam-pre", str9);
        }
        return map3;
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

    private boolean checkUtUpdateSpm(Map<String, String> map) {
        if (map == null || !"1".equals(map.get("_ut_update_spm"))) {
            return false;
        }
        Logger.m1865d(TAG, "_ut_update_spm=1");
        return true;
    }
}
