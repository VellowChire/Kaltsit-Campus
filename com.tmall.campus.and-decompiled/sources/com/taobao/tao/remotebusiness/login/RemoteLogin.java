package com.taobao.tao.remotebusiness.login;

import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.StringUtils;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.global.SwitchConfig;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.ssrcore.requestpool.SsrRequestPoolManager;

/* JADX INFO: loaded from: classes6.dex */
public class RemoteLogin {
    public static Map<String, IRemoteLogin> mtopLoginMap = new ConcurrentHashMap();

    public static IRemoteLogin getLogin(Mtop mtop) {
        String instanceId = mtop == null ? Mtop.InterfaceC25476Id.INNER : mtop.getInstanceId();
        IRemoteLogin iRemoteLogin = mtopLoginMap.get(instanceId);
        if (iRemoteLogin == null) {
            synchronized (RemoteLogin.class) {
                try {
                    iRemoteLogin = mtopLoginMap.get(instanceId);
                    if (iRemoteLogin == null) {
                        DefaultLoginImpl defaultLoginImpl = DefaultLoginImpl.getDefaultLoginImpl(mtop == null ? null : mtop.getMtopConfig().context);
                        if (defaultLoginImpl == null) {
                            TBSdkLog.m86610e("mtopsdk.RemoteLogin", instanceId + " [getLogin]loginImpl is null");
                            throw new LoginNotImplementException(instanceId + " [getLogin] Login Not Implement!");
                        }
                        mtopLoginMap.put(instanceId, defaultLoginImpl);
                        iRemoteLogin = defaultLoginImpl;
                    }
                } finally {
                }
            }
        }
        return iRemoteLogin;
    }

    public static void setLoginImpl(@NonNull Mtop mtop, @NonNull IRemoteLogin iRemoteLogin) {
        String instanceId;
        if (iRemoteLogin != null) {
            synchronized (RemoteLogin.class) {
                if (mtop == null) {
                    instanceId = Mtop.InterfaceC25476Id.INNER;
                } else {
                    try {
                        instanceId = mtop.getInstanceId();
                    } finally {
                    }
                }
                mtopLoginMap.put(instanceId, iRemoteLogin);
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m86614i("mtopsdk.RemoteLogin", instanceId + " [setLoginImpl] set loginImpl=" + iRemoteLogin);
                }
            }
        }
    }

    public static void login(@NonNull Mtop mtop, @Nullable String str, boolean z, Object obj) {
        IRemoteLogin login = getLogin(mtop);
        String strConcatStr = StringUtils.concatStr(mtop == null ? Mtop.InterfaceC25476Id.INNER : mtop.getInstanceId(), StringUtils.isBlank(str) ? "DEFAULT" : str);
        MultiAccountRemoteLogin multiAccountRemoteLogin = login instanceof MultiAccountRemoteLogin ? (MultiAccountRemoteLogin) login : null;
        String str2 = "DEFAULT".equals(str) ? null : str;
        boolean zIsLogining = multiAccountRemoteLogin != null ? multiAccountRemoteLogin.isLogining(str2) : login.isLogining();
        if (SwitchConfig.getInstance().checkLoginStatus() && zIsLogining) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                TBSdkLog.m86610e("mtopsdk.RemoteLogin", strConcatStr + " [login] loginsdk is logining");
                return;
            }
            return;
        }
        if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
            TBSdkLog.m86610e("mtopsdk.RemoteLogin", strConcatStr + " [login]call login");
        }
        if (obj != null && (login instanceof DefaultLoginImpl)) {
            ((DefaultLoginImpl) login).setSessionInvalid(obj);
        }
        LoginHandler loginHandlerInstance = LoginHandler.instance(mtop, str);
        if (multiAccountRemoteLogin != null) {
            multiAccountRemoteLogin.login(str2, loginHandlerInstance, z);
        } else {
            login.login(loginHandlerInstance, z);
        }
        loginHandlerInstance.sendEmptyMessageDelayed(SsrRequestPoolManager.LOGIN_TIMEOUT, 20000L);
    }

    public static void setSessionInvalid(@NonNull Mtop mtop, Bundle bundle) {
        IRemoteLogin login = getLogin(mtop);
        if (login instanceof IRemoteLoginAdapter) {
            if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.InfoEnable)) {
                TBSdkLog.m86614i("mtopsdk.RemoteLogin", (mtop == null ? Mtop.InterfaceC25476Id.INNER : mtop.getInstanceId()) + " [setSessionInvalid] bundle=" + bundle);
            }
            ((IRemoteLoginAdapter) login).setSessionInvalid(bundle);
        }
    }

    public static boolean isSessionValid(@NonNull Mtop mtop, @Nullable String str) {
        IRemoteLogin login = getLogin(mtop);
        MultiAccountRemoteLogin multiAccountRemoteLogin = login instanceof MultiAccountRemoteLogin ? (MultiAccountRemoteLogin) login : null;
        if ("DEFAULT".equals(str)) {
            str = null;
        }
        if (multiAccountRemoteLogin != null ? multiAccountRemoteLogin.isLogining(str) : login.isLogining()) {
            return false;
        }
        return multiAccountRemoteLogin != null ? multiAccountRemoteLogin.isSessionValid(str) : login.isSessionValid();
    }

    public static LoginContext getLoginContext(@NonNull Mtop mtop, @Nullable String str) {
        IRemoteLogin login = getLogin(mtop);
        if (login instanceof MultiAccountRemoteLogin) {
            if ("DEFAULT".equals(str)) {
                str = null;
            }
            return ((MultiAccountRemoteLogin) login).getLoginContext(str);
        }
        return login.getLoginContext();
    }
}
