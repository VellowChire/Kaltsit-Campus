package com.taobao.tao.remotebusiness.login;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.taobao.aranger.constant.Constants;
import com.taobao.login4android.Login;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginStatus;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.HeaderHandlerUtil;
import mtopsdk.common.util.MtopUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.MtopRequest;
import mtopsdk.mtop.domain.MtopResponse;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.intf.MtopBuilder;
import mtopsdk.mtop.stat.IUploadStats;
import mtopsdk.mtop.util.MtopSDKThreadPoolExecutorFactory;
import mtopsdk.xstate.XState;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AbsRemoteLogin implements IRemoteLogin {
    private static final String MTOP_API_REFERENCE = "apiReferer";
    private static final String STATS_MODULE_MTOPRB = "mtoprb";
    private static final String STATS_MONITOR_POINT_SESSION_INVALID = "SessionInvalid";
    private static final String TAG = "mtopsdk.AbsRemoteLogin";
    static Context mContext;
    private Method checkSessionValidMethod;
    private Method getNickMethod;
    private Method getSidMethod;
    private Method getUserIdMethod;
    private Method isLoginingMethod;
    private Class<?> loginBroadcastHelperCls;
    private Class<?> loginCls;
    private Method loginMethod;
    private Class<?> loginStatusCls;
    private Mtop mtopInstance;
    private Method registerReceiverMethod;
    private static ThreadLocal<SessionInvalidEvent> threadLocal = new ThreadLocal<>();
    private static volatile AtomicBoolean isRegistered = new AtomicBoolean(false);
    private LoginContext loginContext = new LoginContext();
    protected BroadcastReceiver receiver = null;

    public AbsRemoteLogin(Context context, Mtop mtop) throws NoSuchMethodException, ClassNotFoundException {
        try {
            this.loginCls = Class.forName("com.taobao.login4android.api.Login");
        } catch (ClassNotFoundException unused) {
            String str = Login.TAG;
            this.loginCls = Login.class;
        }
        this.loginMethod = this.loginCls.getDeclaredMethod("login", Boolean.TYPE, Bundle.class);
        this.checkSessionValidMethod = this.loginCls.getDeclaredMethod("checkSessionValid", new Class[0]);
        this.getSidMethod = this.loginCls.getDeclaredMethod("getSid", new Class[0]);
        this.getUserIdMethod = this.loginCls.getDeclaredMethod("getUserId", new Class[0]);
        this.getNickMethod = this.loginCls.getDeclaredMethod("getNick", new Class[0]);
        boolean z = LoginStatus.saveSalt;
        this.loginStatusCls = LoginStatus.class;
        this.isLoginingMethod = LoginStatus.class.getDeclaredMethod("isLogining", new Class[0]);
        int i = LoginBroadcastHelper.$r8$clinit;
        this.loginBroadcastHelperCls = LoginBroadcastHelper.class;
        this.registerReceiverMethod = LoginBroadcastHelper.class.getMethod("registerLoginReceiver", Context.class, BroadcastReceiver.class);
        if (mtop != null && this.mtopInstance == null) {
            this.mtopInstance = mtop;
        }
        if (context != null && mContext == null) {
            mContext = context;
        }
        registerReceiver();
        TBSdkLog.m86610e(TAG, "register login event receiver");
    }

    private void registerReceiver() {
        if (this.receiver == null) {
            if (mContext == null) {
                TBSdkLog.m86610e(TAG, "[registerReceiver]Context is null, register receiver fail.");
                return;
            }
            synchronized (DefaultLoginImpl.class) {
                try {
                    if (this.receiver == null) {
                        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.taobao.tao.remotebusiness.login.AbsRemoteLogin.1
                            @Override // android.content.BroadcastReceiver
                            public void onReceive(Context context, Intent intent) {
                                if (intent == null) {
                                }
                                String action = intent.getAction();
                                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                                    TBSdkLog.m86610e(AbsRemoteLogin.TAG, "[onReceive]Login Broadcast Received. action=" + action);
                                }
                                action.hashCode();
                                switch (action) {
                                    case "NOTIFY_LOGIN_CANCEL":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginCancel();
                                        break;
                                    case "NOTIFY_LOGIN_FAILED":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginFail();
                                        break;
                                    case "NOTIFY_LOGIN_SUCCESS":
                                        LoginHandler.instance(AbsRemoteLogin.this.mtopInstance == null ? Mtop.instance(null) : AbsRemoteLogin.this.mtopInstance, null).onLoginSuccess();
                                        break;
                                }
                            }
                        };
                        this.receiver = broadcastReceiver;
                        invokeMethod(this.registerReceiverMethod, mContext, broadcastReceiver);
                    }
                } finally {
                }
            }
        }
    }

    public void setSessionInvalid(Object obj) {
        if (obj instanceof MtopResponse) {
            threadLocal.set(new SessionInvalidEvent((MtopResponse) obj, (String) invokeMethod(this.getNickMethod, new Object[0])));
        } else if (obj instanceof MtopRequest) {
            threadLocal.set(new SessionInvalidEvent((MtopRequest) obj));
        } else if (obj instanceof MtopBuilder) {
            threadLocal.set(new SessionInvalidEvent(((MtopBuilder) obj).request, true));
        }
    }

    private <T> T invokeMethod(Method method, Object... objArr) {
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(this.loginCls, objArr);
        } catch (Exception e) {
            TBSdkLog.m86613e(TAG, "[invokeMethod]invokeMethod error,method:" + method + ",args:" + objArr, e);
            return null;
        }
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public void login(onLoginListener onloginlistener, boolean z) {
        TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
        if (TBSdkLog.isLogEnable(logEnable)) {
            TBSdkLog.m86610e(TAG, "[login]call login,showLoginUI:" + z + " , listener:" + onloginlistener);
        }
        final SessionInvalidEvent sessionInvalidEvent = threadLocal.get();
        Bundle bundle = null;
        try {
            if (sessionInvalidEvent != null) {
                try {
                    Bundle bundle2 = new Bundle();
                    try {
                        String jSONString = sessionInvalidEvent.toJSONString();
                        if (TBSdkLog.isLogEnable(logEnable)) {
                            TBSdkLog.m86610e(TAG, "[login]apiRefer=" + jSONString);
                        }
                        bundle2.putString("apiReferer", jSONString);
                        final IUploadStats iUploadStats = Mtop.instance(mContext).getMtopConfig().uploadStats;
                        if (iUploadStats != null) {
                            MtopSDKThreadPoolExecutorFactory.submit(new Runnable() { // from class: com.taobao.tao.remotebusiness.login.AbsRemoteLogin.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        if (AbsRemoteLogin.isRegistered.compareAndSet(false, true)) {
                                            HashSet hashSet = new HashSet();
                                            hashSet.add("long_nick");
                                            hashSet.add("apiName");
                                            hashSet.add("apiV");
                                            hashSet.add("msgCode");
                                            hashSet.add("S_STATUS");
                                            hashSet.add(Constants.PARAM_PROCESS_NAME);
                                            hashSet.add("appBackGround");
                                            IUploadStats iUploadStats2 = iUploadStats;
                                            if (iUploadStats2 != null) {
                                                iUploadStats2.onRegister(AbsRemoteLogin.STATS_MODULE_MTOPRB, AbsRemoteLogin.STATS_MONITOR_POINT_SESSION_INVALID, hashSet, null, false);
                                            }
                                            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                                                TBSdkLog.m86610e(AbsRemoteLogin.TAG, "onRegister called. module=mtoprb,monitorPoint=SessionInvalid");
                                            }
                                        }
                                        HashMap map = new HashMap();
                                        map.put("long_nick", sessionInvalidEvent.long_nick);
                                        map.put("apiName", sessionInvalidEvent.apiName);
                                        map.put("apiV", sessionInvalidEvent.f71313v);
                                        map.put("msgCode", sessionInvalidEvent.msgCode);
                                        map.put("S_STATUS", sessionInvalidEvent.S_STATUS);
                                        map.put(Constants.PARAM_PROCESS_NAME, sessionInvalidEvent.processName);
                                        map.put("appBackGround", sessionInvalidEvent.appBackGround ? "1" : "0");
                                        IUploadStats iUploadStats3 = iUploadStats;
                                        if (iUploadStats3 != null) {
                                            iUploadStats3.onCommit(AbsRemoteLogin.STATS_MODULE_MTOPRB, AbsRemoteLogin.STATS_MONITOR_POINT_SESSION_INVALID, map, null);
                                        }
                                    } catch (Exception e) {
                                        TBSdkLog.m86613e(AbsRemoteLogin.TAG, "upload  SessionInvalid Stats error.", e);
                                    }
                                }
                            });
                            threadLocal.remove();
                            bundle = bundle2;
                        } else {
                            threadLocal.remove();
                            return;
                        }
                    } catch (Exception e) {
                        e = e;
                        bundle = bundle2;
                        TBSdkLog.m86613e(TAG, "[login]  login extra bundle error.", e);
                        threadLocal.remove();
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            }
            registerReceiver();
            invokeMethod(this.loginMethod, Boolean.valueOf(z), bundle);
        } catch (Throwable th) {
            threadLocal.remove();
            throw th;
        }
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isSessionValid() {
        Boolean bool = (Boolean) invokeMethod(this.checkSessionValidMethod, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public boolean isLogining() {
        Boolean bool = (Boolean) invokeMethod(this.isLoginingMethod, new Object[0]);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.taobao.tao.remotebusiness.login.IRemoteLogin
    public LoginContext getLoginContext() {
        this.loginContext.sid = (String) invokeMethod(this.getSidMethod, new Object[0]);
        this.loginContext.userId = (String) invokeMethod(this.getUserIdMethod, new Object[0]);
        this.loginContext.nickname = (String) invokeMethod(this.getNickMethod, new Object[0]);
        return this.loginContext;
    }

    public static class SessionInvalidEvent {
        public String S_STATUS;
        public String apiName;
        public boolean appBackGround;
        public String eventName;
        public String long_nick;
        public String msgCode;
        public String processName;

        /* JADX INFO: renamed from: v */
        public String f71313v;

        public SessionInvalidEvent(MtopResponse mtopResponse, String str) {
            this.eventName = LoginConstants.EVENT_SESSION_INVALID;
            this.long_nick = str;
            this.apiName = mtopResponse.getApi();
            this.f71313v = mtopResponse.getV();
            this.msgCode = mtopResponse.getRetCode();
            this.S_STATUS = HeaderHandlerUtil.getSingleHeaderFieldByKey(mtopResponse.getHeaderFields(), "S");
            this.processName = MtopUtils.getCurrentProcessName(AbsRemoteLogin.mContext);
            this.appBackGround = XState.isAppBackground();
        }

        public SessionInvalidEvent(MtopRequest mtopRequest) {
            this(mtopRequest, false);
        }

        public SessionInvalidEvent(MtopRequest mtopRequest, boolean z) {
            this.eventName = z ? "BX_RETRY" : "REQUEST_NEED_LOGIN";
            this.apiName = mtopRequest.getApiName();
            this.f71313v = mtopRequest.getVersion();
            this.processName = MtopUtils.getCurrentProcessName(AbsRemoteLogin.mContext);
            this.appBackGround = XState.isAppBackground();
        }

        public String toJSONString() {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("eventName", (Object) this.eventName);
            jSONObject.put("apiName", (Object) this.apiName);
            jSONObject.put("v", (Object) this.f71313v);
            jSONObject.put(Constants.PARAM_PROCESS_NAME, (Object) this.processName);
            jSONObject.put("appBackGround", (Object) Boolean.valueOf(this.appBackGround));
            if (!TextUtils.isEmpty(this.long_nick)) {
                jSONObject.put("long_nick", (Object) this.long_nick);
            }
            if (!TextUtils.isEmpty(this.msgCode)) {
                jSONObject.put("msgCode", (Object) this.msgCode);
            }
            if (!TextUtils.isEmpty(this.S_STATUS)) {
                jSONObject.put("S_STATUS", (Object) this.S_STATUS);
            }
            return jSONObject.toJSONString();
        }
    }
}
