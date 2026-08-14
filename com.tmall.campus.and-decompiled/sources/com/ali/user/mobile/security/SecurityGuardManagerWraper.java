package com.ali.user.mobile.security;

import android.content.ContextWrapper;
import android.os.AsyncTask;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.app.init.Debuggable;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.info.AlipayInfo;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.model.FingerInfo;
import com.ali.user.mobile.model.FingerList;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.LoginHistory;
import com.ali.user.mobile.rpc.login.model.SessionList;
import com.ali.user.mobile.rpc.login.model.SessionModel;
import com.ali.user.mobile.rpc.login.model.WSecurityData;
import com.ali.user.mobile.rpc.login.model.WUAData;
import com.ali.user.mobile.service.FaceService;
import com.ali.user.mobile.service.ServiceFactory;
import com.ali.user.mobile.service.StorageService;
import com.ali.user.mobile.utils.EnvUtil;
import com.ali.user.mobile.utils.SharedPreferencesUtil;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.dynamicdataencrypt.IDynamicDataEncryptComponent;
import com.alibaba.wireless.security.open.staticdataencrypt.IStaticDataEncryptComponent;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.utils.FileUtils;
import com.taobao.wireless.security.sdk.securitybody.ISecurityBodyComponent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SecurityGuardManagerWraper {
    public static final String FINGER_LIST = "finger_list";
    private static final String HISTORY_LOGIN_ACCOUNTS = "aliusersdk_history_acounts";
    public static final String LOGIN_IS_MORE_ACCOUNT = "is_more_act";
    private static final String SESSION_LIST = "aliusersdk_session_lists";
    private static final String TAG = "login.SecurityManager";
    private static final long THREE_MONTH_SECOND = 7776000;
    private static LoginHistory mLoginHistory;
    private static final boolean DEBUG = Debuggable.isDebug();
    private static SecurityGuardManager mSecurityGuardManager = null;
    private static boolean hadReadHistory = false;

    public static synchronized SecurityGuardManager getSecurityGuardManager() {
        if (mSecurityGuardManager == null) {
            try {
                mSecurityGuardManager = SecurityGuardManager.getInstance(new ContextWrapper(DataProviderFactory.getApplicationContext()));
            } catch (SecException e) {
                e.printStackTrace();
            }
        }
        return mSecurityGuardManager;
    }

    public static WUAData getWUA() {
        ISecurityBodyComponent securityBodyComp;
        try {
            com.taobao.wireless.security.sdk.SecurityGuardManager securityGuardManager = com.taobao.wireless.security.sdk.SecurityGuardManager.getInstance(new ContextWrapper(DataProviderFactory.getApplicationContext()));
            if (securityGuardManager == null || (securityBodyComp = securityGuardManager.getSecurityBodyComp()) == null) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            String strValueOf = String.valueOf(jCurrentTimeMillis);
            String appkey = DataProviderFactory.getDataProvider().getAppkey();
            String securityBodyOpen = getSecurityBodyOpen(jCurrentTimeMillis, appkey);
            if (TextUtils.isEmpty(securityBodyOpen)) {
                securityBodyOpen = securityBodyComp.getSecurityBodyData(strValueOf, appkey);
            }
            return new WUAData(DataProviderFactory.getDataProvider().getAppkey(), strValueOf, securityBodyOpen);
        } catch (Exception e) {
            TLogAdapter.m1846e(TAG, e);
            return null;
        }
    }

    private static WUAData getRPWUA() {
        if (ServiceFactory.getService(FaceService.class) == null) {
            return null;
        }
        return new WUAData(DataProviderFactory.getDataProvider().getAppkey(), String.valueOf(System.currentTimeMillis()), ((FaceService) ServiceFactory.getService(FaceService.class)).getDeviceInfo());
    }

    private static String getSecurityBodyOpen(long j, String str) {
        try {
            return ((com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent) getSecurityGuardManager().getInterface(com.alibaba.wireless.security.open.securitybody.ISecurityBodyComponent.class)).getSecurityBodyDataEx(String.valueOf(j), str, "", null, 4, EnvUtil.getAlimmsdk_env());
        } catch (Exception e) {
            TLogAdapter.m1846e(TAG, e);
            return null;
        } catch (Throwable th) {
            TLogAdapter.m1846e(TAG, th);
            return null;
        }
    }

    public static void getWUAData(DataCallback<WUAData> dataCallback) {
        if (dataCallback == null) {
            return;
        }
        new WUATask(dataCallback).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Object[0]);
    }

    public static void getWSecurityData(final DataCallback<WSecurityData> dataCallback) {
        if (dataCallback == null) {
            return;
        }
        getWUAData(new DataCallback<WUAData>() { // from class: com.ali.user.mobile.security.SecurityGuardManagerWraper.1
            @Override // com.ali.user.mobile.callback.DataCallback
            public void result(WUAData wUAData) {
                dataCallback.result(SecurityGuardManagerWraper.buildWSecurityData(wUAData));
            }
        });
    }

    public static WSecurityData buildWSecurityData() {
        return buildWSecurityData(getWUA());
    }

    public static WSecurityData buildWSecurityData(WUAData wUAData) {
        WSecurityData wSecurityData = new WSecurityData();
        if (wUAData != null) {
            wSecurityData.wua = wUAData.wua;
            wSecurityData.f4301t = wUAData.f4302t;
        }
        wSecurityData.apdId = AlipayInfo.getInstance().getApdid();
        wSecurityData.umidToken = AppInfo.getInstance().getUmidToken();
        wSecurityData.appStore = DataProviderFactory.getDataProvider().getTTID();
        wSecurityData.osName = "android";
        wSecurityData.osVersion = Build.VERSION.RELEASE;
        String str = Build.MODEL;
        wSecurityData.deviceModel = str;
        wSecurityData.deviceBrand = Build.MANUFACTURER;
        wSecurityData.deviceName = str;
        DisplayMetrics displayMetrics = new DisplayMetrics();
        DataProviderFactory.getApplicationContext().getResources().getDisplayMetrics();
        wSecurityData.screenSize = displayMetrics.widthPixels + "x" + displayMetrics.heightPixels;
        return wSecurityData;
    }

    public static WSecurityData buildRPSecurityData() {
        WSecurityData wSecurityData = new WSecurityData();
        WUAData rpwua = getRPWUA();
        if (rpwua != null) {
            wSecurityData.wua = rpwua.wua;
            wSecurityData.f4301t = rpwua.f4302t;
        }
        wSecurityData.apdId = AlipayInfo.getInstance().getApdid();
        wSecurityData.umidToken = AppInfo.getInstance().getUmidToken();
        return wSecurityData;
    }

    public static String staticSafeEncrypt(String str) {
        try {
            IStaticDataEncryptComponent staticDataEncryptComp = SecurityGuardManager.getInstance(new ContextWrapper(DataProviderFactory.getApplicationContext())).getStaticDataEncryptComp();
            return staticDataEncryptComp != null ? staticDataEncryptComp.staticSafeEncrypt(16, DataProviderFactory.getDataProvider().getAppkey(), str, "") : str;
        } catch (Exception unused) {
            return str;
        }
    }

    public static void removeAllHistoryAccount() {
        try {
            removeString(HISTORY_LOGIN_ACCOUNTS);
            updateMemoryHistory(null);
        } catch (Throwable th) {
            th.printStackTrace();
            SecurityUTHitUtils.utHit("80005", "Throwable: " + th, "Event_removeHistoryAccountFail");
        }
    }

    public static void removeHistoryAccount(HistoryAccount historyAccount) {
        if (historyAccount == null) {
            return;
        }
        UserTrackAdapter.sendUT("history_remove_user");
        try {
            AlibabaSecurityTokenService.removeSafeToken(historyAccount.tokenKey);
            LoginHistory loginHistoryFromLocal = getLoginHistoryFromLocal();
            if (loginHistoryFromLocal != null && loginHistoryFromLocal.accountHistory != null) {
                ArrayList arrayList = new ArrayList();
                if (historyAccount.alipayHid == 0) {
                    for (HistoryAccount historyAccount2 : loginHistoryFromLocal.accountHistory) {
                        if (historyAccount2.userId != historyAccount.userId || historyAccount2.alipayHid != 0) {
                            arrayList.add(historyAccount2);
                        }
                    }
                    loginHistoryFromLocal.accountHistory = arrayList;
                } else {
                    for (HistoryAccount historyAccount3 : loginHistoryFromLocal.accountHistory) {
                        if (historyAccount.alipayHid != historyAccount3.alipayHid) {
                            arrayList.add(historyAccount3);
                        }
                    }
                    loginHistoryFromLocal.accountHistory = arrayList;
                }
            }
            if (loginHistoryFromLocal != null) {
                List<HistoryAccount> list = loginHistoryFromLocal.accountHistory;
                if (list == null || list.isEmpty()) {
                    removeString(HISTORY_LOGIN_ACCOUNTS);
                } else {
                    Collections.sort(loginHistoryFromLocal.accountHistory, new HistoryAccount());
                    loginHistoryFromLocal.index = 0;
                    putString(HISTORY_LOGIN_ACCOUNTS, JSON.toJSONString(loginHistoryFromLocal));
                }
            }
            updateMemoryHistory(loginHistoryFromLocal);
        } catch (Throwable th) {
            th.printStackTrace();
            SecurityUTHitUtils.utHit("80005", "Throwable: " + th, "Event_removeHistoryAccountFail");
        }
    }

    public static synchronized List<FingerInfo> getFingerList() {
        List<FingerInfo> arrayList;
        arrayList = new ArrayList<>();
        try {
            String string = getString(FINGER_LIST);
            if (TextUtils.isEmpty(string)) {
                UserTrackAdapter.sendUT("readFingerFromFile");
                string = FileUtils.readFileData(DataProviderFactory.getApplicationContext(), FINGER_LIST);
                if (!TextUtils.isEmpty(string)) {
                    UserTrackAdapter.sendUT("readFingerFromFileNotEmpty");
                }
            }
            if (!TextUtils.isEmpty(string)) {
                if (LoginSwitch.getSwitch("fingerLog", "true")) {
                    TLogAdapter.m1844e(TAG, "getFingerString:" + string);
                }
                arrayList = ((FingerList) JSON.parseObject(string, FingerList.class)).list;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    public static synchronized String getFingerValue(String str) {
        try {
        } finally {
        }
        if (TextUtils.isEmpty(str)) {
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "getFingerEmptyId");
            return "";
        }
        List<FingerInfo> fingerList = getFingerList();
        if (fingerList != null && fingerList.size() != 0) {
            UserTrackAdapter.sendUT("startFindFor_" + fingerList.size());
            for (int i = 0; i < fingerList.size(); i++) {
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "checkEncryptedUserId", str, fingerList.get(i).key, null);
                if (TextUtils.equals(str, fingerList.get(i).key)) {
                    return fingerList.get(i).value;
                }
            }
            return "";
        }
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "getFingerEmptyList");
        return "";
    }

    public static synchronized void saveFinger(FingerInfo fingerInfo) {
        saveFinger(fingerInfo, null);
    }

    public static synchronized void saveFinger(FingerInfo fingerInfo, ArrayList<String> arrayList) {
        ArrayList arrayList2;
        if (fingerInfo != null) {
            try {
            } catch (Throwable th) {
                TLogAdapter.m1844e(TAG, th.getMessage());
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "SaveFingerException", th.getMessage(), null);
                th.printStackTrace();
            }
            if (!TextUtils.isEmpty(fingerInfo.key) && !TextUtils.isEmpty(fingerInfo.value)) {
                UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "saveFinger", fingerInfo.key, null);
                List<FingerInfo> fingerList = getFingerList();
                if (fingerList == null || fingerList.size() == 0 || arrayList == null || arrayList.size() == 0) {
                    TLogAdapter.m1844e(TAG, "saveFingerEmptyList");
                    UserTrackAdapter.sendUT("saveFingerEmptyList");
                    arrayList2 = new ArrayList();
                    arrayList2.add(fingerInfo);
                } else {
                    TLogAdapter.m1844e(TAG, "saveFingerNotEmptyList");
                    arrayList2 = new ArrayList();
                    for (int i = 0; i < fingerList.size(); i++) {
                        FingerInfo fingerInfo2 = fingerList.get(i);
                        if (!TextUtils.equals(fingerInfo.key, fingerInfo2.key) && arrayList.contains(fingerInfo2.key)) {
                            arrayList2.add(fingerInfo2);
                        }
                    }
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "FingerSize", String.valueOf(arrayList2.size()), null);
                    arrayList2.add(fingerInfo);
                }
                FingerList fingerList2 = new FingerList();
                fingerList2.list = arrayList2;
                String jSONString = JSON.toJSONString(fingerList2);
                if (LoginSwitch.getSwitch("fingerLog", "true")) {
                    TLogAdapter.m1844e(TAG, "finger_list=" + jSONString);
                }
                try {
                    putString(FINGER_LIST, jSONString);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    TLogAdapter.m1844e(TAG, th2.getMessage());
                    UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "SGPutException", th2.getMessage(), null);
                }
                FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), FINGER_LIST, jSONString);
                return;
            }
        }
        TLogAdapter.m1844e(TAG, "saveFingerException");
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "saveFingerException");
    }

    public static void removeFinger(FingerInfo fingerInfo) {
        if (fingerInfo == null || TextUtils.isEmpty(fingerInfo.key)) {
            return;
        }
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "rmFinger", fingerInfo.key, null);
        List<FingerInfo> fingerList = getFingerList();
        if (fingerList == null || fingerList.size() == 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fingerList.size(); i++) {
            FingerInfo fingerInfo2 = fingerList.get(i);
            if (!TextUtils.equals(fingerInfo.key, fingerInfo2.key)) {
                arrayList.add(fingerInfo2);
            }
        }
        FingerList fingerList2 = new FingerList();
        fingerList2.list = arrayList;
        try {
            putString(FINGER_LIST, JSON.toJSONString(fingerList2));
        } catch (Throwable th) {
            th.printStackTrace();
            TLogAdapter.m1844e(TAG, th.getMessage());
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "SGPutFingerException", th.getMessage(), null);
        }
        try {
            FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), FINGER_LIST, JSON.toJSONString(fingerList2));
        } catch (Throwable th2) {
            th2.printStackTrace();
            UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "SaveFingerFileException", th2.getMessage(), null);
            th2.printStackTrace();
        }
    }

    public static void removeAllFinger() {
        UserTrackAdapter.sendUT("removeAllFinger");
        removeString(FINGER_LIST);
        FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), FINGER_LIST, "");
    }

    private static LoginHistory getLoginHistoryFromLocal() {
        LoginHistory loginHistory;
        String string = getString(HISTORY_LOGIN_ACCOUNTS);
        try {
            if (TextUtils.isEmpty(string)) {
                loginHistory = new LoginHistory();
            } else {
                loginHistory = (LoginHistory) JSON.parseObject(string, LoginHistory.class);
            }
            return loginHistory;
        } catch (JSONException e) {
            TLogAdapter.m1844e(TAG, "removeHistoryAccount JSONException");
            e.printStackTrace();
            SecurityUTHitUtils.utHit("80005", "JSONException: " + string, "Event_removeHistoryAccountFail");
            LoginHistory loginHistory2 = new LoginHistory();
            removeString(HISTORY_LOGIN_ACCOUNTS);
            return loginHistory2;
        }
    }

    public static synchronized void removeSessionModelFromFile(String str) {
        SessionList sessionListFromFile;
        List<SessionModel> list;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                sessionListFromFile = getSessionListFromFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (sessionListFromFile != null && (list = sessionListFromFile.sessionModels) != null && list.size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (SessionModel sessionModel : sessionListFromFile.sessionModels) {
                    if (!sessionModel.userId.equals(str)) {
                        arrayList.add(sessionModel);
                    }
                }
                sessionListFromFile.sessionModels = arrayList;
                FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST, encode(JSON.toJSONString(sessionListFromFile)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void removeSessionAutoLoginTokenFromFile(String str) {
        SessionList sessionListFromFile;
        List<SessionModel> list;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                sessionListFromFile = getSessionListFromFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (sessionListFromFile != null && (list = sessionListFromFile.sessionModels) != null && list.size() != 0) {
                for (SessionModel sessionModel : sessionListFromFile.sessionModels) {
                    if (sessionModel.userId.equals(str)) {
                        sessionModel.autoLoginToken = "";
                    }
                }
                FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST, encode(JSON.toJSONString(sessionListFromFile)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void putSessionModelToFile(SessionModel sessionModel) {
        SessionList sessionList;
        String strDecrypt = decrypt(FileUtils.readFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST));
        if (TextUtils.isEmpty(strDecrypt)) {
            sessionList = new SessionList();
        } else {
            try {
                sessionList = (SessionList) JSON.parseObject(strDecrypt, SessionList.class);
            } catch (JSONException unused) {
                sessionList = new SessionList();
                emptySessionListFromFile();
            }
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sessionModel);
        if (sessionList != null) {
            List<SessionModel> list = sessionList.sessionModels;
            if (list != null) {
                for (SessionModel sessionModel2 : list) {
                    if (!TextUtils.equals(sessionModel.userId, sessionModel2.userId)) {
                        arrayList.add(sessionModel2);
                    }
                }
            }
        } else {
            sessionList = new SessionList();
        }
        int maxSessionSize = DataProviderFactory.getDataProvider().getMaxSessionSize();
        if (maxSessionSize > 20) {
            maxSessionSize = 20;
        }
        if (arrayList.size() - maxSessionSize > 0 && arrayList.size() > 0) {
            arrayList.remove(arrayList.size() - 1);
        }
        sessionList.sessionModels = arrayList;
        FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST, encode(JSON.toJSONString(sessionList)));
    }

    public static void emptySessionListFromFile() {
        FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST, "");
    }

    public static synchronized void emptyAllSessionAutoLoginTokenFromFile() {
        SessionList sessionListFromFile;
        List<SessionModel> list;
        try {
            try {
                sessionListFromFile = getSessionListFromFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
            if (sessionListFromFile != null && (list = sessionListFromFile.sessionModels) != null && list.size() != 0) {
                Iterator<SessionModel> it = sessionListFromFile.sessionModels.iterator();
                while (it.hasNext()) {
                    it.next().autoLoginToken = "";
                }
                FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST, encode(JSON.toJSONString(sessionListFromFile)));
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void clearAutologinTokenFromFile(String str) {
        SessionList sessionList;
        List<SessionModel> list;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String strDecrypt = decrypt(FileUtils.readFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST));
        if (TextUtils.isEmpty(strDecrypt)) {
            sessionList = new SessionList();
        } else {
            try {
                sessionList = (SessionList) JSON.parseObject(strDecrypt, SessionList.class);
            } catch (JSONException unused) {
                emptySessionListFromFile();
                return;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (sessionList != null && (list = sessionList.sessionModels) != null) {
            for (SessionModel sessionModel : list) {
                if (TextUtils.equals(str, sessionModel.userId)) {
                    sessionModel.autoLoginToken = "";
                    sessionModel.sid = "";
                }
                arrayList.add(sessionModel);
            }
        }
        sessionList.sessionModels = arrayList;
        FileUtils.writeFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST, encode(JSON.toJSONString(sessionList)));
    }

    public static synchronized void putLoginHistory(HistoryAccount historyAccount, String str) {
        if (AlibabaSecurityTokenService.saveToken(historyAccount.tokenKey, str) || !LoginStatus.saveSalt) {
            saveHistoryOnly(historyAccount);
        }
    }

    public static void saveHistoryOnly(HistoryAccount historyAccount) {
        if (DEBUG) {
            Log.d(TAG, "saveHistoryOnly HistoryAccount: " + historyAccount);
        }
        UserTrackAdapter.sendUT("history_update_user");
        if (getSecurityGuardManager().getDynamicDataStoreComp() == null) {
            SecurityUTHitUtils.utHit("80016", "dynamicDataStoreComp = null", "Event_putLoginHistoryFail");
            return;
        }
        LoginHistory loginHistoryFromLocal = getLoginHistoryFromLocal();
        if (loginHistoryFromLocal != null) {
            if (loginHistoryFromLocal.accountHistory != null) {
                ArrayList arrayList = new ArrayList();
                if (historyAccount.alipayHid != 0) {
                    for (HistoryAccount historyAccount2 : loginHistoryFromLocal.accountHistory) {
                        if (historyAccount2.alipayHid == historyAccount.alipayHid) {
                            historyAccount2.update(historyAccount);
                            historyAccount = historyAccount2;
                        } else {
                            arrayList.add(historyAccount2);
                        }
                    }
                    arrayList.add(historyAccount);
                } else {
                    for (HistoryAccount historyAccount3 : loginHistoryFromLocal.accountHistory) {
                        if (historyAccount3.userId == historyAccount.userId && historyAccount3.alipayHid == 0) {
                            historyAccount3.update(historyAccount);
                            historyAccount = historyAccount3;
                        } else {
                            arrayList.add(historyAccount3);
                        }
                    }
                    arrayList.add(historyAccount);
                }
                int size = arrayList.size() - DataProviderFactory.getDataProvider().getMaxHistoryAccount();
                Collections.sort(arrayList, new HistoryAccount());
                if (size > 0) {
                    if (DataProviderFactory.getDataProvider().isYoukuApps()) {
                        Iterator it = arrayList.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                if (!((HistoryAccount) it.next()).isVip) {
                                    Collections.reverse(arrayList);
                                    Iterator it2 = arrayList.iterator();
                                    while (true) {
                                        if (it2.hasNext()) {
                                            if (!((HistoryAccount) it2.next()).isVip) {
                                                it2.remove();
                                                break;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    Collections.reverse(arrayList);
                                }
                            } else {
                                AlibabaSecurityTokenService.removeSafeToken(((HistoryAccount) arrayList.remove(arrayList.size() - 1)).tokenKey);
                                break;
                            }
                        }
                    } else {
                        AlibabaSecurityTokenService.removeSafeToken(((HistoryAccount) arrayList.remove(arrayList.size() - 1)).tokenKey);
                    }
                }
                loginHistoryFromLocal.accountHistory = arrayList;
                loginHistoryFromLocal.index = arrayList.indexOf(historyAccount);
                if (DataProviderFactory.getDataProvider().isYoukuApps()) {
                    SharedPreferencesUtil.saveData(DataProviderFactory.getApplicationContext(), LOGIN_IS_MORE_ACCOUNT, Boolean.valueOf(filterThreeMonthHistoryAccounts(arrayList).size() > 1));
                }
                putString(HISTORY_LOGIN_ACCOUNTS, JSON.toJSONString(loginHistoryFromLocal));
            } else if (DataProviderFactory.getDataProvider().getMaxHistoryAccount() > 0) {
                ArrayList arrayList2 = new ArrayList();
                loginHistoryFromLocal.accountHistory = arrayList2;
                arrayList2.add(historyAccount);
                loginHistoryFromLocal.index = 0;
                putString(HISTORY_LOGIN_ACCOUNTS, JSON.toJSONString(loginHistoryFromLocal));
            }
        }
        updateMemoryHistory(loginHistoryFromLocal);
        TLogAdapter.m1844e(TAG, "putLoginHistory Success");
    }

    private static void updateMemoryHistory(LoginHistory loginHistory) {
        mLoginHistory = loginHistory;
        hadReadHistory = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x002b, code lost:
    
        r6.loginType = r9.loginType;
        r6.loginTime = r9.loginTime;
        r6.hasPwd = r9.hasPwd;
        r6.isVip = r9.isVip;
        r6.vipExpireTime = r9.vipExpireTime;
        r6.srcLoginType = r9.srcLoginType;
        java.util.Collections.sort(r3.accountHistory, new com.ali.user.mobile.rpc.HistoryAccount());
        r3.index = 0;
        putString(com.ali.user.mobile.security.SecurityGuardManagerWraper.HISTORY_LOGIN_ACCOUNTS, com.alibaba.fastjson.JSON.toJSONString(r3));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized void updateLoginHistoryIndex(HistoryAccount historyAccount) {
        if (historyAccount == null) {
            return;
        }
        long j = historyAccount.userId;
        try {
            LoginHistory loginHistoryFromLocal = getLoginHistoryFromLocal();
            if (loginHistoryFromLocal != null && loginHistoryFromLocal.accountHistory != null) {
                int i = 0;
                while (true) {
                    if (i >= loginHistoryFromLocal.accountHistory.size()) {
                        break;
                    }
                    HistoryAccount historyAccount2 = loginHistoryFromLocal.accountHistory.get(i);
                    if (historyAccount2.userId == j) {
                        break;
                    } else {
                        i++;
                    }
                }
            }
        } catch (JSONException e) {
            SecurityUTHitUtils.utHit("80017", "Exception:" + e.getMessage(), "Event_updateLoginHistoryFailJsonException");
        } catch (Exception e2) {
            SecurityUTHitUtils.utHit("80017", "Exception" + e2, "Event_updateLoginHistoryFailException");
        }
    }

    public static LoginHistory getLoginHistory() {
        List<HistoryAccount> list;
        try {
            LoginHistory loginHistoryFromLocal = mLoginHistory;
            if (loginHistoryFromLocal == null && !hadReadHistory) {
                loginHistoryFromLocal = getLoginHistoryFromLocal();
                if (loginHistoryFromLocal != null && (list = loginHistoryFromLocal.accountHistory) != null) {
                    Collections.sort(list, new HistoryAccount());
                    loginHistoryFromLocal.index = 0;
                }
                mLoginHistory = loginHistoryFromLocal;
                hadReadHistory = true;
            }
            return loginHistoryFromLocal;
        } catch (Exception e) {
            SecurityUTHitUtils.utHit("80027", "Exception" + e, "Event_getLoginHistoryFailException");
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static List<HistoryAccount> getHistoryAccounts() {
        try {
            LoginHistory loginHistoryFromLocal = getLoginHistoryFromLocal();
            if (loginHistoryFromLocal != null) {
                return loginHistoryFromLocal.accountHistory;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static SessionList getSessionListFromFile() {
        try {
            String strDecrypt = decrypt(FileUtils.readFileData(DataProviderFactory.getApplicationContext(), SESSION_LIST));
            if (TextUtils.isEmpty(strDecrypt)) {
                return null;
            }
            return (SessionList) JSON.parseObject(strDecrypt, SessionList.class);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void getSessionList(final DataCallback<SessionList> dataCallback) {
        if (dataCallback == null) {
            return;
        }
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, SessionList>() { // from class: com.ali.user.mobile.security.SecurityGuardManagerWraper.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public SessionList doInBackground(Object... objArr) {
                return SecurityGuardManagerWraper.getSessionListFromFile();
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(SessionList sessionList) {
                dataCallback.result(sessionList);
            }
        }, new Object[0]);
    }

    public static HistoryAccount matchHistoryAccount(String str) {
        List<HistoryAccount> historyAccounts = getHistoryAccounts();
        if (historyAccounts != null) {
            for (HistoryAccount historyAccount : historyAccounts) {
                if (TextUtils.equals(str, historyAccount.userInputName) || TextUtils.equals(str, historyAccount.nick) || TextUtils.equals(str, historyAccount.mobile) || TextUtils.equals(str, historyAccount.email) || TextUtils.equals(str, historyAccount.autologinToken)) {
                    return historyAccount;
                }
            }
        }
        return null;
    }

    public static HistoryAccount findHistoryAccount(long j) {
        try {
            List<HistoryAccount> historyAccounts = getHistoryAccounts();
            if (historyAccounts != null) {
                for (HistoryAccount historyAccount : historyAccounts) {
                    if (j == historyAccount.userId) {
                        return historyAccount;
                    }
                }
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static boolean hasHistoryAccounts() {
        List<HistoryAccount> historyAccounts = getHistoryAccounts();
        return historyAccounts != null && historyAccounts.size() > 0;
    }

    public static void afterCancelAccount(String str) {
        List<SessionModel> list;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            List<HistoryAccount> historyAccounts = getHistoryAccounts();
            String str2 = null;
            if (historyAccounts != null && historyAccounts.size() > 0) {
                HistoryAccount historyAccount = null;
                int i = 0;
                for (int i2 = 0; i2 < historyAccounts.size(); i2++) {
                    if (str.equals(mask(historyAccounts.get(i2).userId))) {
                        i++;
                        historyAccount = historyAccounts.get(i2);
                    }
                }
                if (i == 1 && historyAccount != null) {
                    removeHistoryAccount(historyAccount);
                }
            }
            SessionList sessionListFromFile = getSessionListFromFile();
            if (sessionListFromFile == null || (list = sessionListFromFile.sessionModels) == null || list.size() <= 0) {
                return;
            }
            int i3 = 0;
            for (int i4 = 0; i4 < sessionListFromFile.sessionModels.size(); i4++) {
                if (str.equals(mask(sessionListFromFile.sessionModels.get(i4).userId))) {
                    str2 = sessionListFromFile.sessionModels.get(i4).userId;
                    i3++;
                }
            }
            if (i3 != 1 || str2 == null) {
                return;
            }
            removeSessionModelFromFile(str2);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static String mask(long j) {
        return mask(String.valueOf(j));
    }

    public static String mask(String str) {
        return hiddenExceptPreAndPost(str, 3, 2);
    }

    public static String hiddenExceptPreAndPost(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int length = str.length();
        return length <= i + i2 ? str : hiddenMiddle(str, i + 1, (length - i) - i2);
    }

    public static String hiddenMiddle(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        int length = str.length();
        StringBuilder sb = new StringBuilder();
        for (int i3 = 1; i3 <= length; i3++) {
            if (i3 >= i && i3 < i + i2) {
                sb.append('*');
            } else {
                sb.append(str.charAt(i3 - 1));
            }
        }
        return sb.toString();
    }

    public static String encode(String str) {
        try {
            IDynamicDataEncryptComponent dynamicDataEncryptComp = getSecurityGuardManager().getDynamicDataEncryptComp();
            if (dynamicDataEncryptComp != null) {
                String strDynamicEncryptDDp = dynamicDataEncryptComp.dynamicEncryptDDp(str);
                return TextUtils.isEmpty(strDynamicEncryptDDp) ? str : strDynamicEncryptDDp;
            }
        } catch (Exception unused) {
        }
        return str;
    }

    public static String decrypt(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            IDynamicDataEncryptComponent dynamicDataEncryptComp = getSecurityGuardManager().getDynamicDataEncryptComp();
            if (dynamicDataEncryptComp == null) {
                return str;
            }
            if (str.length() > 4 && str.charAt(3) == '&') {
                return dynamicDataEncryptComp.dynamicDecryptDDp(str);
            }
            return dynamicDataEncryptComp.dynamicDecrypt(str);
        } catch (Exception unused) {
            return str;
        }
    }

    public static String getDeviceTokenKey(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                HistoryAccount historyAccountFindHistoryAccount = findHistoryAccount(Long.parseLong(str));
                if (historyAccountFindHistoryAccount != null) {
                    return historyAccountFindHistoryAccount.tokenKey;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return null;
    }

    public static String getString(String str) {
        return ((StorageService) ServiceFactory.getService(StorageService.class)).get(str);
    }

    public static void putString(String str, String str2) {
        ((StorageService) ServiceFactory.getService(StorageService.class)).put(str, str2);
    }

    public static void removeString(String str) {
        ((StorageService) ServiceFactory.getService(StorageService.class)).remove(str);
    }

    public static List<HistoryAccount> filterThreeMonthHistoryAccounts(List<HistoryAccount> list) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            try {
                Collections.sort(list, new HistoryAccount());
                findThreeMonthHistoryAccounts(list, arrayList, true);
                findThreeMonthHistoryAccounts(list, arrayList, false);
            } catch (Exception e) {
                if (DEBUG) {
                    Log.w(TAG, "getThreeMonthHistoryAccounts error: ", e);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0042 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0004 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void findThreeMonthHistoryAccounts(List<HistoryAccount> list, List<HistoryAccount> list2, boolean z) {
        for (HistoryAccount historyAccount : list) {
            if (list2.size() >= 3 || TextUtils.isEmpty(historyAccount.loginType)) {
                return;
            }
            if (z) {
                if (historyAccount.isVip) {
                    if (Math.abs((System.currentTimeMillis() / 1000) - historyAccount.loginTime) >= THREE_MONTH_SECOND) {
                        list2.add(historyAccount);
                    }
                }
            } else if (!historyAccount.isVip) {
                if (Math.abs((System.currentTimeMillis() / 1000) - historyAccount.loginTime) >= THREE_MONTH_SECOND) {
                }
            }
        }
    }

    public static void updateFirstHistoryCountLoginType(String str) {
        List<HistoryAccount> historyAccounts = getHistoryAccounts();
        if (historyAccounts == null) {
            return;
        }
        HistoryAccount historyAccount = historyAccounts.get(0);
        boolean z = DEBUG;
        if (z) {
            Log.d(TAG, "before updateFirstHistoryCountLoginType: loginType:" + str + " HistoryAccount:" + historyAccount);
        }
        historyAccount.setSrcLoginType(TextUtils.isEmpty(historyAccount.srcLoginType) ? historyAccount.loginType : historyAccount.srcLoginType);
        historyAccount.loginType = str;
        updateLoginHistoryIndex(historyAccount);
        if (z) {
            Log.d(TAG, "after updateFirstHistoryCountLoginType: loginType:" + str + " HistoryAccount:" + historyAccount);
        }
    }
}
