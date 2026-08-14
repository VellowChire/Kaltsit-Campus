package mtopsdk.ssrcore.requestpool;

import com.taobao.tao.remotebusiness.IRequestManager;
import com.taobao.tao.remotebusiness.login.RemoteLogin;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.ssrcore.util.SsrErrorConstant;

/* JADX INFO: loaded from: classes8.dex */
public class SsrRequestPoolManager implements IRequestManager {
    public static final int LOGIN_CANCEL = 911103;
    public static final int LOGIN_FAILED = 911102;
    public static final int LOGIN_SUCCESS = 911101;
    public static final int LOGIN_TIMEOUT = 911104;
    private static final String TAG = "ssr.SsrRequestPoolManager";
    private static volatile SsrRequestPool sSsrRequestPool;

    public static SsrRequestPool getPool() {
        if (sSsrRequestPool == null) {
            synchronized (SsrRequestPoolManager.class) {
                try {
                    if (sSsrRequestPool == null) {
                        sSsrRequestPool = new SsrRequestPool();
                    }
                } finally {
                }
            }
        }
        return sSsrRequestPool;
    }

    @Override // com.taobao.tao.remotebusiness.IRequestManager
    public void doLoginStatus(int i, Mtop mtop) {
        switch (i) {
            case LOGIN_SUCCESS /* 911101 */:
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86610e(TAG, "login success");
                }
                getPool().retryAllRequest(mtop);
                break;
            case LOGIN_FAILED /* 911102 */:
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86610e(TAG, "login failed");
                }
                getPool().failAllRequest(mtop, SsrErrorConstant.SSRE_LOGIN_FAIL, "登录失败");
                break;
            case LOGIN_CANCEL /* 911103 */:
                if (TBSdkLog.isLogEnable(TBSdkLog.LogEnable.ErrorEnable)) {
                    TBSdkLog.m86610e(TAG, "login cancel");
                }
                getPool().failAllRequest(mtop, SsrErrorConstant.SSRE_LOGIN_CANCEL, "登录被取消");
                break;
            case LOGIN_TIMEOUT /* 911104 */:
                TBSdkLog.LogEnable logEnable = TBSdkLog.LogEnable.ErrorEnable;
                if (TBSdkLog.isLogEnable(logEnable)) {
                    TBSdkLog.m86610e(TAG, "login timeout");
                }
                if (RemoteLogin.isSessionValid(mtop, null)) {
                    if (TBSdkLog.isLogEnable(logEnable)) {
                        TBSdkLog.m86610e(TAG, "Session valid, Broadcast may missed!");
                    }
                    getPool().retryAllRequest(mtop);
                }
                break;
        }
    }
}
