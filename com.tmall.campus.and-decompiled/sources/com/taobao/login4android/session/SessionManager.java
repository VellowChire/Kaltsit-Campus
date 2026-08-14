package com.taobao.login4android.session;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import com.ali.user.mobile.app.constant.UTConstant;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTHitBuilders;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.log.LoginTLogAdapter;
import com.taobao.login4android.session.constants.SessionConstants;
import com.taobao.login4android.session.cookies.CookieManagerProxy;
import com.taobao.login4android.session.cookies.LoginCookie;
import com.taobao.login4android.session.cookies.LoginCookieUtils;
import com.taobao.login4android.thread.LoginThreadHelper;
import com.taobao.login4android.utils.FileUtils;
import com.taobao.login4android.utils.LoginSwitch;
import com.taobao.wireless.security.sdk.SecurityGuardManager;
import com.taobao.wireless.security.sdk.dynamicdataencrypt.IDynamicDataEncryptComponent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class SessionManager implements ISession {
    public static final String CHANNEL_PROCESS = ":channel";
    private static final String CLEAR_SESSION_ACTION = "NOTIFY_CLEAR_SESSION";
    private static final String CLEAR_SESSION_COOKIES_ACTION = "NOTIFY_CLEAR_SESSION_COOKIES";
    public static final String CURRENT_PROCESS = "PROCESS_NAME";
    private static boolean DEBUG = false;
    private static final String NEW_SESSION_TAG = "newSession";
    public static final String NOTIFY_SESSION_VALID = "NOTIFY_SESSION_VALID";
    private static final String TAG = "loginsdk.LoginSessionManager";
    public static final String USERINFO = "userinfo";
    private static final Object checkLock = new Object();
    private static SessionManager instance = null;
    public static boolean isNeedCleanSessionCookie = true;
    private static BroadcastReceiver receiver;
    private static SecurityGuardManager securityGuardManager;
    private String extJson;
    private String mAutoLoginToken;
    private String mBiometricId;
    private Context mContext;
    private String mCookieStr;
    private String mDomainListStr;
    private String mEcode;
    private String mEmail;
    private long mHavanaSsoTokenExpiredTime;
    private String mHeadPicLink;
    private int mInjectCookieCount;
    private boolean mIsCommentUsed;
    public String mLoginPhone;
    private int mLoginSite;
    private long mLoginTime;
    private String mNick;
    private String mOldEncryptedUserId;
    private String mOldNick;
    private String mOldSid;
    private String mOldUserId;
    private String mSessionDisastergrd;
    private long mSessionExpiredTime;
    private String mShowNick;
    private String mSid;
    private String mSubSid;
    private SuccessTip mSuccessTip;
    private String mUidDigest;
    private String mUserId;
    private String mUserName;
    private SharedPreferences storage;
    private List<LoginCookie> mCookie = new CopyOnWriteArrayList();
    private boolean mNewSessionTag = false;
    protected boolean canWriteUT = true;

    public SessionManager() {
    }

    private SessionManager(Context context) {
        if (context != null) {
            this.mContext = context;
            new C206721("login-session-init").start();
        }
    }

    /* JADX INFO: renamed from: com.taobao.login4android.session.SessionManager$1 */
    public class C206721 extends Thread {
        public C206721(String str) {
            super(str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            try {
                boolean unused = SessionManager.DEBUG = (SessionManager.this.mContext.getApplicationInfo().flags & 2) != 0;
            } catch (Exception unused2) {
            }
            BroadcastReceiver unused3 = SessionManager.receiver = new BroadcastReceiver() { // from class: com.taobao.login4android.session.SessionManager.1.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    String stringExtra;
                    final String curProcessName = LoginThreadHelper.getCurProcessName(SessionManager.this.mContext);
                    if (intent != null) {
                        try {
                            stringExtra = intent.getStringExtra(SessionManager.CURRENT_PROCESS);
                        } catch (Throwable th) {
                            th.printStackTrace();
                            return;
                        }
                    } else {
                        stringExtra = null;
                    }
                    if (intent != null && TextUtils.equals(intent.getAction(), SessionManager.CLEAR_SESSION_ACTION)) {
                        LoginTLogAdapter.m78552e(SessionManager.TAG, "receive CLEAR_SESSION_ACTION in currentProcessName:" + curProcessName + " sendProcessName:" + stringExtra);
                        if (TextUtils.equals(curProcessName, stringExtra)) {
                            return;
                        }
                        LoginTLogAdapter.m78552e(SessionManager.TAG, "CLEAR_SESSION_ACTION real handler");
                        String stringExtra2 = intent.getStringExtra("session");
                        SessionManager.this.clearMemoryData();
                        if (!TextUtils.isEmpty(stringExtra2)) {
                            SessionManager.this.initChildProcessMemoryData((SessionParams) JSON.parseObject(stringExtra2, SessionParams.class));
                        }
                        new Thread("init-session-data") { // from class: com.taobao.login4android.session.SessionManager.1.1.1
                            @Override // java.lang.Thread, java.lang.Runnable
                            public void run() {
                                if (TextUtils.isEmpty(curProcessName) || curProcessName.contains(SessionManager.CHANNEL_PROCESS)) {
                                    return;
                                }
                                LoginTLogAdapter.m78552e(SessionManager.TAG, "recoverCookie");
                                SessionManager.this.recoverCookie();
                            }
                        }.start();
                        LoginStatus.resetLoginFlag();
                        return;
                    }
                    if (intent == null || !TextUtils.equals(intent.getAction(), SessionManager.CLEAR_SESSION_COOKIES_ACTION)) {
                        return;
                    }
                    LoginTLogAdapter.m78552e(SessionManager.TAG, "receive CLEAR_SESSION_COOKIES_ACTION in currentProcessName:" + curProcessName + " sendProcessName:" + stringExtra);
                    if (TextUtils.equals(curProcessName, stringExtra)) {
                        return;
                    }
                    LoginTLogAdapter.m78552e(SessionManager.TAG, "CLEAR_SESSION_COOKIES_ACTION real handler");
                    SessionManager.this.clearMemoryData();
                    SessionManager.this.getSsoDomainList();
                    if (!TextUtils.isEmpty(curProcessName) && !curProcessName.contains(SessionManager.CHANNEL_PROCESS)) {
                        SessionManager.this.clearChildProcessCookies();
                        return;
                    }
                    if (LoginSwitch.getSwitch("ingoreChannelProcess", "true")) {
                        return;
                    }
                    SessionManager.this.clearChildProcessCookies();
                }
            };
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(SessionManager.CLEAR_SESSION_ACTION);
            intentFilter.addAction(SessionManager.NOTIFY_SESSION_VALID);
            intentFilter.addAction(SessionManager.CLEAR_SESSION_COOKIES_ACTION);
            try {
                SessionManager.this.mContext.registerReceiver(SessionManager.receiver, intentFilter);
            } catch (Exception unused4) {
            }
            SessionManager.this.initMemoryData();
            boolean zCheckSessionValid = SessionManager.this.checkSessionValid();
            if (zCheckSessionValid) {
                try {
                    Intent intent = new Intent(SessionManager.NOTIFY_SESSION_VALID);
                    intent.putExtra(SessionManager.CURRENT_PROCESS, LoginThreadHelper.getCurProcessName(SessionManager.this.mContext));
                    intent.setPackage(SessionManager.this.mContext.getPackageName());
                    SessionManager.this.mContext.sendBroadcast(intent);
                    LoginTLogAdapter.m78555i(SessionManager.TAG, "sendBroadcast: NOTIFY_SESSION_VALID");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            try {
                HashMap map = new HashMap();
                boolean z = !TextUtils.isEmpty(SessionManager.this.getLoginToken());
                map.put("isValidLogin", String.valueOf(zCheckSessionValid));
                map.put("canAutoLogin", String.valueOf(z));
                map.put("onceLogined", String.valueOf(true ^ TextUtils.isEmpty(SessionManager.this.getOldUserId())));
                SessionManager.sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "loginValid", map);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initChildProcessMemoryData(SessionParams sessionParams) {
        if (sessionParams != null) {
            this.mUserId = sessionParams.mUserId;
            this.mAutoLoginToken = sessionParams.mAutoLoginToken;
            this.mNick = sessionParams.mNick;
            this.mSid = sessionParams.mSid;
            LoginTLogAdapter.m78552e(TAG, "initChildProcessMemoryData sid:" + this.mSid);
            this.mEcode = sessionParams.mEcode;
            this.mEmail = sessionParams.mEmail;
            this.mHavanaSsoTokenExpiredTime = sessionParams.mHavanaSsoTokenExpiredTime;
            this.mHeadPicLink = sessionParams.mHeadPicLink;
            this.mLoginPhone = sessionParams.mLoginPhone;
            this.mLoginSite = sessionParams.mLoginSite;
            this.mLoginTime = sessionParams.mLoginTime;
            this.mOldNick = sessionParams.mOldNick;
            this.mOldEncryptedUserId = sessionParams.mOldEncryptedUserId;
            this.mOldSid = sessionParams.mOldSid;
            this.mOldUserId = sessionParams.mOldUserId;
            this.mSessionDisastergrd = sessionParams.mSessionDisastergrd;
            this.mSessionExpiredTime = sessionParams.mSessionExpiredTime;
            this.mShowNick = sessionParams.mShowNick;
            this.mSubSid = sessionParams.mSubSid;
            this.mUidDigest = sessionParams.mUidDigest;
            this.mUserName = sessionParams.mUserName;
            this.mDomainListStr = sessionParams.domainList;
        }
    }

    public static synchronized SessionManager getInstance(Context context) {
        try {
            if (instance == null && context != null) {
                instance = new SessionManager(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    private void initStorage() {
        Context context = this.mContext;
        if (context == null || this.storage != null) {
            return;
        }
        this.storage = context.getSharedPreferences(USERINFO, 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initMemoryData() {
        String sid = getSid();
        getSubSid();
        getEcode();
        getLoginToken();
        getNick();
        getSessionExpiredTime();
        getSsoToken();
        getUserId();
        getOldUserId();
        getUserName();
        isCommentTokenUsed();
        isNewSessionTag();
        getExtJson();
        getLoginSite();
        getUidDigest();
        getOneTimeToken();
        getHavanaSsoTokenExpiredTime();
        doSidCheck(sid);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearChildProcessCookies() {
        new Thread("clear-cookie-data") { // from class: com.taobao.login4android.session.SessionManager.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    String fileData = FileUtils.readFileData(SessionManager.this.mContext, SessionConstants.INJECT_COOKIE_OLD);
                    if (TextUtils.isEmpty(fileData)) {
                        return;
                    }
                    SessionManager.this.mCookie.addAll(JSON.parseArray(SessionManager.this.decrypt(fileData), LoginCookie.class));
                    SessionManager sessionManager = SessionManager.this;
                    sessionManager.clearWebviewCookie(sessionManager.getSsoDomainList());
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        }.start();
    }

    private void doSidCheck(String str) {
        try {
            if (TextUtils.isEmpty(str) || !str.contains("%")) {
                return;
            }
            clearMemoryData();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearMemoryData() {
        this.mSid = null;
        this.mSessionExpiredTime = 0L;
        this.mEcode = null;
        this.mNick = null;
        this.mUserName = null;
        this.mUserId = null;
        this.mLoginTime = 0L;
        this.mHeadPicLink = null;
        this.mOldSid = null;
        this.mOldNick = null;
        this.mOldUserId = null;
        this.mOldEncryptedUserId = null;
        this.mBiometricId = null;
        this.extJson = null;
        this.mEmail = null;
        this.mLoginSite = 0;
        this.mUidDigest = null;
        this.mLoginPhone = null;
        this.mDomainListStr = null;
        this.storage = null;
    }

    @Override // com.taobao.login4android.session.ISession
    public boolean checkSessionValid() {
        return (TextUtils.isEmpty(getSid()) || System.currentTimeMillis() / 1000 >= getSessionExpiredTime() || TextUtils.isEmpty(getUserId())) ? false : true;
    }

    public boolean checkHavanaExpired() {
        return System.currentTimeMillis() / 1000 > getHavanaSsoTokenExpiredTime();
    }

    public boolean oneTimeTokenExpired() {
        return System.currentTimeMillis() - this.mLoginTime <= 900;
    }

    public String getByKey(String str) {
        initStorage();
        if (this.storage == null || !TextUtils.isEmpty(str)) {
            return "";
        }
        String string = this.storage.getString(str, "");
        return !TextUtils.isEmpty(string) ? decrypt(string) : "";
    }

    @Override // com.taobao.login4android.session.ISession
    public String getSid() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78552e(TAG, "getSid");
        if (!TextUtils.isEmpty(this.mSid)) {
            LoginTLogAdapter.m78552e(TAG, "after_getSid_cache");
            return this.mSid;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mSid) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString("sid", "");
            if (TextUtils.isEmpty(string)) {
                LoginTLogAdapter.m78552e(TAG, "after_getSid_empty");
                return null;
            }
            this.mSid = decrypt(string);
        }
        LoginTLogAdapter.m78552e(TAG, "after_getSid");
        return this.mSid;
    }

    @Override // com.taobao.login4android.session.ISession
    public String getSubSid() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mSubSid)) {
            return this.mSubSid;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mSubSid) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.SUBSID, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mSubSid = decrypt(string);
        }
        return this.mSubSid;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setSid(String str) {
        LoginTLogAdapter.m78551d(TAG, "set sid=" + str);
        this.mSid = str;
        saveStorage("sid", encode(str));
        setOldSid(str);
    }

    @Override // com.taobao.login4android.session.ISession
    public void setSubSid(String str) {
        LoginTLogAdapter.m78551d(TAG, "set sub sid=" + str);
        this.mSubSid = str;
        saveStorage(SessionConstants.SUBSID, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getOldSid() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mOldSid)) {
            return this.mOldSid;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mOldSid) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.OLDSID, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mOldSid = decrypt(string);
        }
        return this.mOldSid;
    }

    private void setOldSid(String str) {
        LoginTLogAdapter.m78551d(TAG, "set OldSid=" + str);
        this.mOldSid = str;
        saveStorage(SessionConstants.OLDSID, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getEcode() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getEcode");
        if (!TextUtils.isEmpty(this.mEcode)) {
            return this.mEcode;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mEcode) && (sharedPreferences = this.storage) != null) {
            try {
                String string = sharedPreferences.getString(SessionConstants.ECODE, "");
                if (TextUtils.isEmpty(string)) {
                    return null;
                }
                this.mEcode = decrypt(string);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.mEcode;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setEcode(String str) {
        this.mEcode = str;
        saveStorage(SessionConstants.ECODE, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getNick() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getNick");
        if (!TextUtils.isEmpty(this.mNick)) {
            return this.mNick;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mNick) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.NICK, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mNick = string;
        }
        return this.mNick;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setNick(String str) {
        LoginTLogAdapter.m78551d(TAG, "set nick=" + str);
        this.mNick = str;
        saveStorage(SessionConstants.NICK, str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setOldNick(str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getOldNick() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mOldNick)) {
            return this.mOldNick;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mOldNick) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.OLDNICK, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mOldNick = string;
        }
        return this.mOldNick;
    }

    private void setOldNick(String str) {
        LoginTLogAdapter.m78551d(TAG, "set OldNick=" + str);
        this.mOldNick = str;
        saveStorage(SessionConstants.OLDNICK, str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getUserName() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getUserName");
        if (!TextUtils.isEmpty(this.mUserName)) {
            return this.mUserName;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mUserName) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.USERNAME, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mUserName = string;
        }
        return this.mUserName;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setUserName(String str) {
        LoginTLogAdapter.m78551d(TAG, "set userName=" + str);
        this.mUserName = str;
        saveStorage(SessionConstants.USERNAME, str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getDisplayNick() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getDisplayNick");
        if (!TextUtils.isEmpty(this.mShowNick)) {
            return this.mShowNick;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mShowNick) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.SHOW_NICK, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mShowNick = string;
        }
        return this.mShowNick;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setDisplayNick(String str) {
        LoginTLogAdapter.m78551d(TAG, "set mShowNick=" + str);
        this.mShowNick = str;
        saveStorage(SessionConstants.SHOW_NICK, str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getUidDigest() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mUidDigest)) {
            return this.mUidDigest;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mUidDigest) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.SESSION_KEY, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mUidDigest = string;
        }
        return this.mUidDigest;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setUidDigest(String str) {
        this.mUidDigest = str;
        saveStorage(SessionConstants.SESSION_KEY, str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getSessionDisastergrd() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mSessionDisastergrd)) {
            return this.mSessionDisastergrd;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mSessionDisastergrd) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.SESSION_DISASTERGRD, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mSessionDisastergrd = string;
        }
        LoginTLogAdapter.m78555i(TAG, "get sessionDisastergrd=" + this.mSessionDisastergrd);
        return this.mSessionDisastergrd;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setSessionDisastergrd(String str) {
        this.mSessionDisastergrd = str;
        saveStorage(SessionConstants.SESSION_DISASTERGRD, str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getUserId() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getUserId");
        if (!TextUtils.isEmpty(this.mUserId)) {
            LoginTLogAdapter.m78552e(TAG, "after_getUserId_cache");
            return this.mUserId;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mUserId) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString("userId", "");
            if (TextUtils.isEmpty(string)) {
                LoginTLogAdapter.m78552e(TAG, "after_getUserId_empty");
                return null;
            }
            this.mUserId = decrypt(string);
        }
        try {
            Long.parseLong(this.mUserId);
            LoginTLogAdapter.m78552e(TAG, "after_getUserId");
            return this.mUserId;
        } catch (Throwable th) {
            HashMap map = new HashMap();
            map.put("invalidUserId", String.valueOf(this.mUserId));
            sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "userIdInvalid", map);
            th.printStackTrace();
            LoginTLogAdapter.m78552e(TAG, "UserIdParseError");
            clearSessionInfo();
            return null;
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void setUserId(String str) {
        LoginTLogAdapter.m78551d(TAG, "set userId=" + str);
        this.mUserId = str;
        saveStorage("userId", encode(str));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setOldUserId(str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getOldUserId() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getOldUserId");
        if (!TextUtils.isEmpty(this.mOldUserId)) {
            return this.mOldUserId;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mOldUserId) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.OLDUSERID, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mOldUserId = decrypt(string);
        }
        LoginTLogAdapter.m78555i(TAG, "get old userId=" + this.mOldUserId);
        return this.mOldUserId;
    }

    public void setOldUserId(String str) {
        LoginTLogAdapter.m78551d(TAG, "setOldUserId=" + str);
        this.mOldUserId = str;
        saveStorage(SessionConstants.OLDUSERID, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getOldEncryptedUserId() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78552e(TAG, "getOldEncryptedUserId");
        initStorage();
        if (TextUtils.isEmpty(this.mOldEncryptedUserId) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.OLD_ENCRYPTED_USERID, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mOldEncryptedUserId = decrypt(string);
        }
        LoginTLogAdapter.m78552e(TAG, "after_getOldEncryptedUserId");
        return this.mOldEncryptedUserId;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setOldEncryptedUserId(String str) {
        this.mOldEncryptedUserId = str;
        saveStorage(SessionConstants.OLD_ENCRYPTED_USERID, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getLoginToken() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getLoginToken");
        if (!TextUtils.isEmpty(this.mAutoLoginToken)) {
            LoginTLogAdapter.m78552e(TAG, "after_getLoginToken_cache");
            return this.mAutoLoginToken;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mAutoLoginToken) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.AUTO_LOGIN_STR, "");
            if (TextUtils.isEmpty(string)) {
                LoginTLogAdapter.m78552e(TAG, "after_getLoginToken_empty");
                return null;
            }
            this.mAutoLoginToken = decrypt(string);
        }
        LoginTLogAdapter.m78552e(TAG, "after_getLoginToken");
        return this.mAutoLoginToken;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setLoginToken(String str) {
        saveStorage(SessionConstants.AUTO_LOGIN_STR, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getSsoToken() {
        initStorage();
        SharedPreferences sharedPreferences = this.storage;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString("ssoToken", "");
            if (!TextUtils.isEmpty(string)) {
                return decrypt(string);
            }
        }
        return null;
    }

    @Override // com.taobao.login4android.session.ISession
    public String getExtJson() {
        SharedPreferences sharedPreferences;
        initStorage();
        if (TextUtils.isEmpty(this.extJson) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.EXT_JSON, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.extJson = decrypt(string);
        }
        return this.extJson;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setExtJson(String str) {
        this.extJson = str;
        saveStorage(SessionConstants.EXT_JSON, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public void setSsoToken(String str) {
        saveStorage("ssoToken", encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getEmail() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mEmail)) {
            return this.mEmail;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mEmail) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString("email", "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mEmail = decrypt(string);
        }
        return this.mEmail;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setEmail(String str) {
        this.mEmail = str;
        saveStorage("email", encode(str));
    }

    public String getBiometricId() {
        SharedPreferences sharedPreferences;
        if (!TextUtils.isEmpty(this.mBiometricId)) {
            return this.mBiometricId;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mBiometricId) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.BIOMETRIC, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mBiometricId = decrypt(string);
        }
        return this.mBiometricId;
    }

    public void setbiometricId(String str) {
        this.mBiometricId = str;
        saveStorage(SessionConstants.BIOMETRIC, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public String getOneTimeToken() {
        initStorage();
        if (checkHavanaExpired() || this.storage == null) {
            return null;
        }
        try {
            initStorage();
            String string = this.storage.getString(SessionConstants.OneTimeTOKEN, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return decrypt(string);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void setOneTimeToken(String str) {
        saveStorage(SessionConstants.OneTimeTOKEN, encode(str));
    }

    @Override // com.taobao.login4android.session.ISession
    public boolean isCommentTokenUsed() {
        SharedPreferences sharedPreferences;
        initStorage();
        if (!this.mIsCommentUsed && (sharedPreferences = this.storage) != null) {
            this.mIsCommentUsed = sharedPreferences.getBoolean(SessionConstants.COMMENT_TOKEN_USED, false);
        }
        return this.mIsCommentUsed;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setCommentTokenUsed(boolean z) {
        this.mIsCommentUsed = z;
        initStorage();
        SharedPreferences sharedPreferences = this.storage;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(SessionConstants.COMMENT_TOKEN_USED, z);
            editorEdit.apply();
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public long getSessionExpiredTime() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getSessionExpiredTime");
        long j = this.mSessionExpiredTime;
        if (j > 0) {
            return j;
        }
        initStorage();
        if (this.mSessionExpiredTime <= 0 && (sharedPreferences = this.storage) != null) {
            this.mSessionExpiredTime = sharedPreferences.getLong(SessionConstants.SESSION_EXPIRED_TIME, 0L);
        }
        return this.mSessionExpiredTime;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setSessionExpiredTime(long j) {
        LoginTLogAdapter.m78551d(TAG, "set sessionExpiredTime=" + j);
        this.mSessionExpiredTime = j;
        saveStorage(SessionConstants.SESSION_EXPIRED_TIME, j);
    }

    @Override // com.taobao.login4android.session.ISession
    public long getHavanaSsoTokenExpiredTime() {
        SharedPreferences sharedPreferences;
        long j = this.mHavanaSsoTokenExpiredTime;
        if (j > 0) {
            return j;
        }
        initStorage();
        if (this.mHavanaSsoTokenExpiredTime <= 0 && (sharedPreferences = this.storage) != null) {
            this.mHavanaSsoTokenExpiredTime = sharedPreferences.getLong(SessionConstants.HAVANA_SSO_TOKEN_EXPIRE, 0L);
        }
        return this.mHavanaSsoTokenExpiredTime;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setHavanaSsoTokenExpiredTime(long j) {
        this.mHavanaSsoTokenExpiredTime = j;
        saveStorage(SessionConstants.HAVANA_SSO_TOKEN_EXPIRE, j);
    }

    @Override // com.taobao.login4android.session.ISession
    public long getLoginTime() {
        SharedPreferences sharedPreferences;
        long j = this.mLoginTime;
        if (j > 0) {
            return j;
        }
        initStorage();
        if (this.mLoginTime == 0 && (sharedPreferences = this.storage) != null) {
            this.mLoginTime = sharedPreferences.getLong(SessionConstants.LOGIN_TIME, 0L);
        }
        return this.mLoginTime;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setLoginTime(long j) {
        this.mLoginTime = j;
        saveStorage(SessionConstants.LOGIN_TIME, j);
    }

    @Override // com.taobao.login4android.session.ISession
    public int getLoginSite() {
        initStorage();
        int i = this.storage.getInt(SessionConstants.LOGIN_SITE, 0);
        this.mLoginSite = i;
        return i;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setLoginSite(int i) {
        this.mLoginSite = i;
        saveStorage(SessionConstants.LOGIN_SITE, i);
    }

    @Override // com.taobao.login4android.session.ISession
    public void setInjectCookieCount(int i) {
        LoginTLogAdapter.m78551d(TAG, "set session count = " + i);
        this.mInjectCookieCount = i;
        saveStorage(SessionConstants.INJECT_COOKIE_COUNT, i);
    }

    @Override // com.taobao.login4android.session.ISession
    public int getInjectCookieCount() {
        SharedPreferences sharedPreferences;
        initStorage();
        if (this.mInjectCookieCount == 0 && (sharedPreferences = this.storage) != null) {
            this.mInjectCookieCount = sharedPreferences.getInt(SessionConstants.INJECT_COOKIE_COUNT, 0);
        }
        return this.mInjectCookieCount;
    }

    @Override // com.taobao.login4android.session.ISession
    public String getEventTrace() {
        initStorage();
        SharedPreferences sharedPreferences = this.storage;
        String string = sharedPreferences != null ? sharedPreferences.getString(SessionConstants.EVENT_TRACE, "") : null;
        return string != null ? string : "";
    }

    @Override // com.taobao.login4android.session.ISession
    public void appendEventTrace(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        LoginTLogAdapter.m78555i(TAG, "logEventTrace : " + str);
        String strSubstring = getEventTrace() + str;
        int length = strSubstring.length();
        if (length > 512) {
            try {
                if (strSubstring.contains("{") && strSubstring.contains(C3781i.f5608d)) {
                    int iIndexOf = strSubstring.indexOf("{");
                    int iIndexOf2 = strSubstring.indexOf(C3781i.f5608d);
                    if (iIndexOf < iIndexOf2) {
                        saveStorage(SessionConstants.EVENT_TRACE, strSubstring.substring(iIndexOf2 + 1));
                        return;
                    } else {
                        saveStorage(SessionConstants.EVENT_TRACE, strSubstring.substring(iIndexOf));
                        return;
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            strSubstring = strSubstring.substring(length - 512, length);
        }
        saveStorage(SessionConstants.EVENT_TRACE, strSubstring);
    }

    public String[] getSsoDomainList() {
        try {
            if (!TextUtils.isEmpty(this.mDomainListStr)) {
                return (String[]) JSON.parseArray(this.mDomainListStr).toArray(new String[0]);
            }
            initStorage();
            SharedPreferences sharedPreferences = this.storage;
            if (sharedPreferences == null) {
                return null;
            }
            String string = sharedPreferences.getString(SessionConstants.SSO_DOMAIN_LIST, "");
            this.mDomainListStr = string;
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            return (String[]) JSON.parseArray(this.mDomainListStr).toArray(new String[0]);
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public void setSsoDomainList(String[] strArr) {
        String jSONString;
        if (strArr == null) {
            jSONString = "";
        } else {
            jSONString = JSON.toJSONString(strArr);
        }
        saveStorage(SessionConstants.SSO_DOMAIN_LIST, jSONString);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getHeadPicLink() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getHeadPicLink");
        if (!TextUtils.isEmpty(this.mHeadPicLink)) {
            return this.mHeadPicLink;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mHeadPicLink) && (sharedPreferences = this.storage) != null) {
            this.mHeadPicLink = sharedPreferences.getString(SessionConstants.HEAD_PIC_LINK, "");
        }
        return this.mHeadPicLink;
    }

    public void setLoginPhone(String str) {
        this.mLoginPhone = str;
        saveStorage(SessionConstants.LOGIN_PHONE, str);
    }

    @Override // com.taobao.login4android.session.ISession
    public String getLoginPhone() {
        SharedPreferences sharedPreferences;
        LoginTLogAdapter.m78551d(TAG, "getLoginPhone");
        if (!TextUtils.isEmpty(this.mLoginPhone)) {
            return this.mLoginPhone;
        }
        initStorage();
        if (TextUtils.isEmpty(this.mLoginPhone) && (sharedPreferences = this.storage) != null) {
            String string = sharedPreferences.getString(SessionConstants.LOGIN_PHONE, "");
            if (TextUtils.isEmpty(string)) {
                return null;
            }
            this.mLoginPhone = decrypt(string);
        }
        return this.mLoginPhone;
    }

    @Override // com.taobao.login4android.session.ISession
    public void setHeadPicLink(String str) {
        this.mHeadPicLink = str;
        saveStorage(SessionConstants.HEAD_PIC_LINK, str);
    }

    public boolean isNewSessionTag() {
        SharedPreferences sharedPreferences;
        boolean z = this.mNewSessionTag;
        if (z) {
            return z;
        }
        initStorage();
        if (!this.mNewSessionTag && (sharedPreferences = this.storage) != null) {
            this.mNewSessionTag = sharedPreferences.getBoolean(NEW_SESSION_TAG, false);
        }
        return this.mNewSessionTag;
    }

    public void setNewSessionTag(boolean z) {
        this.mNewSessionTag = z;
        initStorage();
        SharedPreferences sharedPreferences = this.storage;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putBoolean(NEW_SESSION_TAG, z);
            editorEdit.apply();
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void setSuccessTip(SuccessTip successTip) {
        this.mSuccessTip = successTip;
    }

    @Override // com.taobao.login4android.session.ISession
    public SuccessTip getSuccessTip() {
        return this.mSuccessTip;
    }

    @Override // com.taobao.login4android.session.ISession
    public void onLoginSuccess(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, long j, String[] strArr, String[] strArr2, String[] strArr3, long j2, long j3, String str9) {
        initStorage();
        LoginTLogAdapter.m78552e(TAG, "onLoginSuccess");
        sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "session_start_store", null);
        SharedPreferences sharedPreferences = this.storage;
        if (sharedPreferences != null) {
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            if (!TextUtils.isEmpty(str5) || !TextUtils.equals(getOldNick(), str3)) {
                this.mHeadPicLink = str5;
                editorEdit.putString(SessionConstants.HEAD_PIC_LINK, str5);
            }
            if (isDebug()) {
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("sdk onLoginSuccess, saveSession. sid=");
                stringBuffer.append(str);
                stringBuffer.append(", nick=");
                stringBuffer.append(str3);
                stringBuffer.append(", userId=");
                stringBuffer.append(str4);
                stringBuffer.append(", autologintoken:");
                stringBuffer.append(!TextUtils.isEmpty(str6));
                stringBuffer.append(", ssotoken:");
                stringBuffer.append(!TextUtils.isEmpty(str7));
                stringBuffer.append(", expiresTime=");
                stringBuffer.append(j2);
                LoginTLogAdapter.m78551d(TAG, stringBuffer.toString());
            }
            this.mSid = str;
            editorEdit.putString("sid", encode(str));
            this.mOldSid = str;
            editorEdit.putString(SessionConstants.OLDSID, encode(str));
            this.mSessionExpiredTime = j2;
            editorEdit.putLong(SessionConstants.SESSION_EXPIRED_TIME, j2);
            this.mEcode = str2;
            editorEdit.putString(SessionConstants.ECODE, encode(str2));
            this.mUserId = str4;
            editorEdit.putString("userId", encode(str4));
            this.mOldUserId = str4;
            editorEdit.putString(SessionConstants.OLDUSERID, encode(str4));
            this.mNick = str3;
            editorEdit.putString(SessionConstants.NICK, str3);
            this.mOldNick = str3;
            editorEdit.putString(SessionConstants.OLDNICK, str3);
            this.mUserName = str3;
            editorEdit.putString(SessionConstants.USERNAME, str3);
            this.mLoginTime = j3;
            editorEdit.putLong(SessionConstants.LOGIN_TIME, j3);
            this.mLoginPhone = str9;
            editorEdit.putString(SessionConstants.LOGIN_PHONE, encode(str9));
            try {
                if (!TextUtils.isEmpty(str6)) {
                    this.mAutoLoginToken = str6;
                    editorEdit.putString(SessionConstants.AUTO_LOGIN_STR, encode(str6));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            editorEdit.putString("ssoToken", encode(str7));
            if (!TextUtils.isEmpty(str8)) {
                editorEdit.putString(SessionConstants.OneTimeTOKEN, encode(str8));
            }
            if (j == 0) {
                this.mHavanaSsoTokenExpiredTime = (System.currentTimeMillis() / 1000) + 900;
            } else {
                this.mHavanaSsoTokenExpiredTime = (System.currentTimeMillis() / 1000) + j;
            }
            editorEdit.putLong(SessionConstants.HAVANA_SSO_TOKEN_EXPIRE, this.mHavanaSsoTokenExpiredTime);
            editorEdit.putString(SessionConstants.EVENT_TRACE, "");
            editorEdit.commit();
        }
        if (this.mCookie != null) {
            LoginTLogAdapter.m78552e(TAG, "clear mCookie list");
            this.mCookie.clear();
        }
        LoginTLogAdapter.m78552e(TAG, "start inject cookie");
        injectExternalCookies(strArr, true);
        try {
            injectCookie(strArr2, strArr3);
        } catch (Throwable unused) {
        }
        try {
            SessionParams sessionParams = new SessionParams();
            sessionParams.mAutoLoginToken = this.mAutoLoginToken;
            sessionParams.mEcode = this.mEcode;
            sessionParams.mEmail = this.mEmail;
            sessionParams.mHavanaSsoTokenExpiredTime = this.mHavanaSsoTokenExpiredTime;
            sessionParams.mHeadPicLink = this.mHeadPicLink;
            sessionParams.mLoginPhone = this.mLoginPhone;
            sessionParams.mLoginSite = this.mLoginSite;
            sessionParams.mLoginTime = this.mLoginTime;
            sessionParams.mNick = this.mNick;
            sessionParams.mOldNick = this.mOldNick;
            sessionParams.mOldEncryptedUserId = this.mOldEncryptedUserId;
            sessionParams.mOldSid = this.mOldSid;
            sessionParams.mOldUserId = this.mOldUserId;
            sessionParams.mSessionDisastergrd = this.mSessionDisastergrd;
            sessionParams.mSessionExpiredTime = this.mSessionExpiredTime;
            sessionParams.mShowNick = this.mShowNick;
            sessionParams.mSid = this.mSid;
            sessionParams.mSubSid = this.mSubSid;
            sessionParams.mUidDigest = this.mUidDigest;
            sessionParams.mUserId = this.mUserId;
            sessionParams.mUserName = this.mUserName;
            if (strArr3 != null && strArr3.length > 0) {
                sessionParams.domainList = JSON.toJSONString(strArr3);
            }
            Intent intent = new Intent(CLEAR_SESSION_ACTION);
            intent.putExtra("session", JSON.toJSONString(sessionParams));
            intent.putExtra(CURRENT_PROCESS, LoginThreadHelper.getCurProcessName(this.mContext));
            intent.setPackage(this.mContext.getPackageName());
            this.mContext.sendBroadcast(intent);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void setWriteUT(boolean z) {
        this.canWriteUT = z;
    }

    @Override // com.taobao.login4android.session.ISession
    public void clearSessionInfo() {
        clearSessionInfo(LoginSwitch.getSwitch(LoginSwitch.SGCOOKIE, "true"));
    }

    public void clearSessionInfo(boolean z) {
        LoginTLogAdapter.m78552e(TAG, "Clear sessionInfo");
        sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "session_clear", null);
        setSid(null);
        setSubSid(null);
        removeStorage(SessionConstants.SESSION_EXPIRED_TIME);
        setEcode(null);
        setNick(null);
        setUserId(null);
        setUserName(null);
        setHeadPicLink(null);
        setExtJson(null);
        setEmail(null);
        setOneTimeToken(null);
        setLoginPhone(null);
        removeStorage(SessionConstants.LOGIN_SITE);
        try {
            injectCookie(null, null, false, z);
            LoginTLogAdapter.m78552e(TAG, "send CLEAR_SESSION_COOKIES_ACTION");
            Intent intent = new Intent(CLEAR_SESSION_COOKIES_ACTION);
            intent.putExtra(CURRENT_PROCESS, LoginThreadHelper.getCurProcessName(this.mContext));
            intent.setPackage(this.mContext.getPackageName());
            this.mContext.sendBroadcast(intent);
        } catch (Exception unused) {
            removeUTCookie();
            removeWeitaoCookie();
            List<LoginCookie> list = this.mCookie;
            if (list != null) {
                list.clear();
            }
            FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW, "");
        }
        updateUserAccount(this.canWriteUT, "", "", "");
    }

    public void updateUserAccount(boolean z, String str, String str2, String str3) {
        if (z) {
            try {
                UTAnalytics.getInstance().updateUserAccount(str, str2, str3);
            } catch (Throwable unused) {
                UTAnalytics.getInstance().updateUserAccount(str, str2);
            }
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void clearAutoLoginInfo() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event", (Object) "clearAutoLoginInfo");
            appendEventTrace(JSON.toJSONString(jSONObject));
        } catch (Exception e) {
            e.printStackTrace();
        }
        LoginTLogAdapter.m78552e(TAG, "Clear AutoLoginInfo");
        this.mAutoLoginToken = null;
        setLoginToken(null);
    }

    @Override // com.taobao.login4android.session.ISession
    public boolean sendClearSessionBroadcast() {
        return sendBroadcast(CLEAR_SESSION_ACTION);
    }

    private boolean sendBroadcast(String str) {
        Intent intent = new Intent(str);
        intent.putExtra(CURRENT_PROCESS, LoginThreadHelper.getCurProcessName(this.mContext));
        intent.setPackage(this.mContext.getPackageName());
        this.mContext.sendBroadcast(intent);
        return true;
    }

    @Override // com.taobao.login4android.session.ISession
    public synchronized void injectExternalCookies(String[] strArr) {
        injectExternalCookies(strArr, false);
    }

    public synchronized void injectExternalCookies(String[] strArr, boolean z) {
        LoginCookie cookie;
        try {
            if (this.mContext != null && strArr != null) {
                List<LoginCookie> list = this.mCookie;
                if (list != null && list.size() == 0 && !z) {
                    this.mCookie = getCookies();
                } else if (this.mCookie == null) {
                    this.mCookie = new CopyOnWriteArrayList();
                }
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str) && (cookie = LoginCookieUtils.parseCookie(str)) != null) {
                        String httpDomin = LoginCookieUtils.getHttpDomin(cookie);
                        String string = cookie.toString();
                        LoginTLogAdapter.m78555i(TAG, "add external cookie: " + string);
                        setCookie(httpDomin, string);
                        List<LoginCookie> list2 = this.mCookie;
                        if (list2 != null) {
                            try {
                                Iterator<LoginCookie> it = list2.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        LoginCookie next = it.next();
                                        if (next != null && TextUtils.equals(next.domain, cookie.domain) && TextUtils.equals(next.name, cookie.name)) {
                                            next.value = cookie.value;
                                            next.expires = cookie.expires;
                                            break;
                                        }
                                    } else {
                                        this.mCookie.add(cookie);
                                        break;
                                    }
                                }
                            } catch (Throwable th) {
                                th.printStackTrace();
                            }
                        }
                    }
                }
                List<LoginCookie> list3 = this.mCookie;
                if (list3 != null && !list3.isEmpty() && !z) {
                    try {
                        FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW, encode(JSON.toJSONString(this.mCookie)));
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    }
                }
            }
        } catch (Throwable th3) {
            throw th3;
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public synchronized void injectCookie(String[] strArr, String[] strArr2) {
        injectCookie(strArr, strArr2, false);
    }

    @Override // com.taobao.login4android.session.ISession
    public synchronized void injectCookie(String[] strArr, String[] strArr2, boolean z) {
        injectCookie(strArr, strArr2, z, false);
    }

    public synchronized void injectCookie(String[] strArr, String[] strArr2, boolean z, boolean z2) {
        LoginCookie cookie;
        String[] ssoDomainList = strArr2;
        synchronized (this) {
            try {
                if (this.mContext != null) {
                    LoginTLogAdapter.m78552e(TAG, "injectCookie start cookies:" + strArr + " ssoDomainList:" + ssoDomainList + " isExternalH5Cookies:" + z + " keepSgCookie:" + z2);
                    LoginCookie loginCookie = null;
                    if (strArr != null) {
                        sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "session_load_cookie", null);
                        LoginTLogAdapter.m78552e(TAG, "injectCookie cookies  size=" + strArr.length);
                        ArrayList<LoginCookie> arrayList = new ArrayList();
                        for (String str : strArr) {
                            if (!TextUtils.isEmpty(str) && (cookie = LoginCookieUtils.parseCookie(str)) != null) {
                                String httpDomin = LoginCookieUtils.getHttpDomin(cookie);
                                String string = cookie.toString();
                                LoginTLogAdapter.m78556w(TAG, "add cookie: " + string);
                                setCookie(httpDomin, string);
                                if (TextUtils.equals(cookie.domain, ".taobao.com")) {
                                    arrayList.add(cookie);
                                }
                                List<LoginCookie> list = this.mCookie;
                                if (list != null) {
                                    list.add(cookie);
                                }
                            }
                        }
                        if (ssoDomainList == null) {
                            ssoDomainList = getSsoDomainList();
                        }
                        if (ssoDomainList != null && ssoDomainList.length > 0 && !arrayList.isEmpty()) {
                            for (LoginCookie loginCookie2 : arrayList) {
                                if (loginCookie2 != null) {
                                    String str2 = loginCookie2.domain;
                                    for (String str3 : ssoDomainList) {
                                        loginCookie2.domain = str3;
                                        String httpDomin2 = LoginCookieUtils.getHttpDomin(loginCookie2);
                                        String string2 = loginCookie2.toString();
                                        LoginTLogAdapter.m78551d(TAG, "add cookies to domain:" + str3 + ", cookie = " + string2);
                                        setCookie(httpDomin2, string2);
                                    }
                                    loginCookie2.domain = str2;
                                }
                            }
                        }
                        setSsoDomainList(ssoDomainList);
                        CookieManager.getInstance().flush();
                        List<LoginCookie> list2 = this.mCookie;
                        if (list2 != null && !list2.isEmpty()) {
                            if (z) {
                                FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_External_H5_COOKIE, encode(JSON.toJSONString(this.mCookie)));
                            } else {
                                FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW, encode(JSON.toJSONString(this.mCookie)));
                                FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_OLD, "");
                            }
                        }
                    } else {
                        this.mCookie = getCookies();
                        LoginTLogAdapter.m78552e(TAG, "injectCookie cookies  is null getCookies:" + this.mCookie);
                        List<LoginCookie> list3 = this.mCookie;
                        if (list3 != null && !list3.isEmpty()) {
                            Iterator<LoginCookie> it = this.mCookie.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                LoginCookie next = it.next();
                                if (LoginSwitch.SGCOOKIE.equals(next.name)) {
                                    loginCookie = next;
                                    break;
                                }
                            }
                            if (z2 && loginCookie != null) {
                                new CopyOnWriteArrayList().add(loginCookie);
                                clearWebviewCookie(ssoDomainList, z2);
                                FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW, encode(JSON.toJSONString(this.mCookie)));
                            } else {
                                clearWebviewCookie(ssoDomainList);
                                FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW, "");
                            }
                            FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_OLD, FileUtils.readFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW));
                            FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW, "");
                            FileUtils.writeFileData(this.mContext, SessionConstants.INJECT_External_H5_COOKIE, "");
                        }
                        clearSessionOnlyCookie();
                    }
                    LoginTLogAdapter.m78552e(TAG, "injectCookie end cookies:" + strArr + " ssoDomainList:" + ssoDomainList + " isExternalH5Cookies:" + z + " keepSgCookie:" + z2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearWebviewCookie(String[] strArr) {
        clearWebviewCookie(strArr, false);
    }

    private void clearWebviewCookie(String[] strArr, boolean z) {
        ArrayList<LoginCookie> arrayList = new ArrayList();
        List<LoginCookie> list = this.mCookie;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i = 0; i < this.mCookie.size(); i++) {
            LoginCookie loginCookie = this.mCookie.get(i);
            if (loginCookie != null && !TextUtils.isEmpty(loginCookie.domain) && (!z || !LoginSwitch.SGCOOKIE.equals(loginCookie.name))) {
                String httpDomin = LoginCookieUtils.getHttpDomin(loginCookie);
                LoginCookieUtils.expiresCookies(loginCookie);
                setCookie(httpDomin, loginCookie.toString());
                if (TextUtils.equals(loginCookie.domain, ".taobao.com")) {
                    arrayList.add(loginCookie);
                }
            }
        }
        if (strArr == null) {
            strArr = getSsoDomainList();
        }
        if (strArr != null && strArr.length > 0 && !arrayList.isEmpty()) {
            for (LoginCookie loginCookie2 : arrayList) {
                if (loginCookie2 != null) {
                    String str = loginCookie2.domain;
                    for (String str2 : strArr) {
                        loginCookie2.domain = str2;
                        String httpDomin2 = LoginCookieUtils.getHttpDomin(loginCookie2);
                        LoginCookieUtils.expiresCookies(loginCookie2);
                        setCookie(httpDomin2, loginCookie2.toString());
                    }
                    loginCookie2.domain = str;
                }
            }
        }
        removeUTCookie();
        removeWeitaoCookie();
        List<LoginCookie> list2 = this.mCookie;
        if (list2 != null) {
            list2.clear();
        }
    }

    public List<LoginCookie> getCookies() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        String fileData = FileUtils.readFileData(this.mContext, SessionConstants.INJECT_COOKIE_NEW);
        if (fileData != null && !fileData.isEmpty()) {
            String strDecrypt = decrypt(fileData);
            LoginTLogAdapter.m78555i(TAG, "get cookie from storage:" + strDecrypt);
            try {
                copyOnWriteArrayList.addAll(JSON.parseArray(strDecrypt, LoginCookie.class));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return copyOnWriteArrayList;
    }

    private void setCookie(String str, String str2) {
        try {
            if (LoginCookieUtils.getCustomWebViewClass() != null) {
                try {
                    ((CookieManagerProxy) LoginCookieUtils.getCustomWebViewClass().newInstance()).setCookie(str, str2);
                } catch (Throwable th) {
                    th.printStackTrace();
                    CookieManager.getInstance().setCookie(str, str2);
                }
            } else {
                CookieManager.getInstance().setCookie(str, str2);
            }
            if (TextUtils.isEmpty(str2) || !str2.contains("cookie2")) {
                return;
            }
            LoginTLogAdapter.m78552e(TAG, "setCookie cookie2:" + str2);
        } catch (Throwable unused) {
            HashMap map = new HashMap();
            map.put("cookie", str2);
            sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "setCookieException", map);
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void clearCookieManager() {
        List<LoginCookie> list = this.mCookie;
        if (list == null || list.size() == 0) {
            this.mCookie = getCookies();
        }
        clearWebviewCookie(getSsoDomainList());
    }

    @Override // com.taobao.login4android.session.ISession
    public boolean recoverCookie() {
        List<LoginCookie> cookies;
        CookieSyncManager cookieSyncManagerCreateInstance = CookieSyncManager.createInstance(this.mContext);
        ArrayList<LoginCookie> arrayList = new ArrayList();
        if (!TextUtils.isEmpty(this.mCookieStr)) {
            List<LoginCookie> list = null;
            try {
                cookies = JSON.parseArray(this.mCookieStr, LoginCookie.class);
            } catch (Throwable unused) {
            }
            try {
                this.mCookieStr = null;
            } catch (Throwable unused2) {
                list = cookies;
                cookies = list;
            }
        } else {
            cookies = getCookies();
        }
        if (cookies == null || cookies.size() <= 0) {
            return false;
        }
        LoginTLogAdapter.m78552e(TAG, "recoverCookie size:" + cookies.size());
        if (SessionConstants.IS_CHECK_COOKIE_VALID && LoginSwitch.getSwitch("new_validate_cookie", "true")) {
            LoginTLogAdapter.m78552e(TAG, "new_validate_cookie");
            if (checkSessionValid()) {
                for (LoginCookie loginCookie : cookies) {
                    if (loginCookie != null && !TextUtils.isEmpty(loginCookie.domain) && TextUtils.equals(loginCookie.domain.trim(), ".taobao.com") && !TextUtils.isEmpty(loginCookie.name) && (TextUtils.equals(loginCookie.name.trim(), "unb") || TextUtils.equals(loginCookie.name.trim(), "munb"))) {
                        LoginTLogAdapter.m78555i(TAG, "unb:" + loginCookie.value + ", unb = " + getUserId());
                        if (TextUtils.isEmpty(loginCookie.value) || TextUtils.equals(loginCookie.value, getUserId())) {
                        }
                    }
                }
            }
            HashMap map = new HashMap();
            map.put("sid", this.mSid + "");
            sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "CookieInvalid", map);
            return false;
        }
        for (LoginCookie loginCookie2 : cookies) {
            if (loginCookie2 != null) {
                setCookie(loginCookie2.domain, loginCookie2.toString());
                if (TextUtils.equals(loginCookie2.domain, ".taobao.com")) {
                    arrayList.add(loginCookie2);
                }
            }
        }
        String[] ssoDomainList = getSsoDomainList();
        if (ssoDomainList != null && ssoDomainList.length > 0 && !arrayList.isEmpty()) {
            for (LoginCookie loginCookie3 : arrayList) {
                if (loginCookie3 != null) {
                    String str = loginCookie3.domain;
                    for (String str2 : ssoDomainList) {
                        loginCookie3.domain = str2;
                        String httpDomin = LoginCookieUtils.getHttpDomin(loginCookie3);
                        String string = loginCookie3.toString();
                        LoginTLogAdapter.m78555i(TAG, "add cookies to domain:" + str2 + ", cookie = " + string);
                        setCookie(httpDomin, string);
                    }
                    loginCookie3.domain = str;
                }
            }
        }
        try {
            cookieSyncManagerCreateInstance.sync();
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return true;
        }
    }

    @Override // com.taobao.login4android.session.ISession
    public void clearSessionOnlyCookie() {
        LoginTLogAdapter.m78555i(TAG, "start clearSessionOnlyCookie");
        try {
            if (LoginCookieUtils.getCustomWebViewClass() != null) {
                try {
                    CookieManagerProxy cookieManagerProxy = (CookieManagerProxy) LoginCookieUtils.getCustomWebViewClass().newInstance();
                    if (isNeedCleanSessionCookie) {
                        cookieManagerProxy.removeSessionCookie();
                    }
                    cookieManagerProxy.removeExpiredCookie();
                    cookieManagerProxy.flush();
                    return;
                } catch (Throwable th) {
                    th.printStackTrace();
                    return;
                }
            }
            if (isNeedCleanSessionCookie) {
                CookieManager.getInstance().removeSessionCookie();
            }
            CookieManager.getInstance().removeExpiredCookie();
            CookieManager.getInstance().flush();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    private void removeUTCookie() {
        removeSingleCookie("unb", ".taobao.com");
    }

    private void removeSingleCookie(String str, String str2) {
        LoginCookie loginCookie = new LoginCookie();
        loginCookie.name = str;
        loginCookie.domain = str2;
        loginCookie.path = "/";
        loginCookie.value = "";
        LoginCookieUtils.expiresCookies(loginCookie);
        setCookie(LoginCookieUtils.getHttpDomin(loginCookie), loginCookie.toString());
    }

    private void removeWeitaoCookie() {
        removeSingleCookie("cookiej007", ".jaeapp.com");
    }

    @SuppressLint({"NewApi"})
    public void saveStorage(String str, String str2) {
        try {
            initStorage();
            SharedPreferences sharedPreferences = this.storage;
            if (sharedPreferences != null) {
                try {
                    if (str2 == null) {
                        removeStorage(str);
                    } else {
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.putString(str, str2);
                        editorEdit.apply();
                    }
                    if (this.mNewSessionTag) {
                        return;
                    }
                    setNewSessionTag(true);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    public void saveStorage(String str, long j) {
        try {
            initStorage();
            SharedPreferences sharedPreferences = this.storage;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(str, j);
                editorEdit.apply();
                if (this.mNewSessionTag) {
                    return;
                }
                setNewSessionTag(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    public void saveStorage(String str, int i) {
        try {
            initStorage();
            SharedPreferences sharedPreferences = this.storage;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt(str, i);
                editorEdit.apply();
                if (this.mNewSessionTag) {
                    return;
                }
                setNewSessionTag(true);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressLint({"NewApi"})
    public void removeStorage(String str) {
        try {
            initStorage();
            SharedPreferences sharedPreferences = this.storage;
            if (sharedPreferences != null) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.remove(str);
                editorEdit.apply();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void initSecurityGuardManager() {
        if (securityGuardManager != null || this.mContext == null) {
            return;
        }
        synchronized (checkLock) {
            try {
                if (securityGuardManager == null) {
                    securityGuardManager = SecurityGuardManager.getInstance(this.mContext.getApplicationContext());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            } finally {
            }
        }
    }

    public static boolean isDebug() {
        return DEBUG;
    }

    public String encode(String str) {
        IDynamicDataEncryptComponent dynamicDataEncryptComp;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            initSecurityGuardManager();
            SecurityGuardManager securityGuardManager2 = securityGuardManager;
            if (securityGuardManager2 != null && (dynamicDataEncryptComp = securityGuardManager2.getDynamicDataEncryptComp()) != null) {
                String strDynamicEncryptDDp = dynamicDataEncryptComp.dynamicEncryptDDp(str);
                return TextUtils.isEmpty(strDynamicEncryptDDp) ? str : strDynamicEncryptDDp;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    public String decrypt(String str) {
        IDynamicDataEncryptComponent dynamicDataEncryptComp;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            initSecurityGuardManager();
            SecurityGuardManager securityGuardManager2 = securityGuardManager;
            if (securityGuardManager2 != null && (dynamicDataEncryptComp = securityGuardManager2.getDynamicDataEncryptComp()) != null) {
                if (str.length() > 4 && str.charAt(3) == '&') {
                    return dynamicDataEncryptComp.dynamicDecryptDDp(str);
                }
                return dynamicDataEncryptComp.dynamicDecrypt(str);
            }
            return "";
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public static void sendCustomTrack(String str, String str2, Map<String, String> map) {
        try {
            if (UTAnalytics.getInstance().isInit()) {
                UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str2);
                uTCustomHitBuilder.setEventPage(str);
                if (map != null) {
                    uTCustomHitBuilder.setProperties(map);
                }
                UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
            }
        } catch (Throwable unused) {
        }
    }
}
