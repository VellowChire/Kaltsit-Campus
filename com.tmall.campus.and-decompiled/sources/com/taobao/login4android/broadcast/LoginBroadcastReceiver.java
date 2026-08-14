package com.taobao.login4android.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.mobile.app.constant.UTConstant;
import com.taobao.login4android.constants.LoginConstants;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.session.SessionManager;

/* JADX INFO: loaded from: classes6.dex */
public class LoginBroadcastReceiver extends BroadcastReceiver {
    private static final String TAG = "login.LoginBroadcastReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
        }
        try {
            LoginAction loginActionValueOf = LoginAction.valueOf(intent.getAction());
            if (loginActionValueOf == null) {
                return;
            }
            switch (C206151.$SwitchMap$com$taobao$login4android$broadcast$LoginAction[loginActionValueOf.ordinal()]) {
                case 1:
                    LoginStatus.resetLoginFlag();
                    SessionManager.sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "RECEIVED_SUCCESS_BROADCAST", null);
                    break;
                case 2:
                case 3:
                case 4:
                    LoginStatus.resetLoginFlag();
                    break;
                case 5:
                    LoginStatus.setUserLogin(true);
                    break;
                case 6:
                    SessionManager.sendCustomTrack(UTConstant.PageName.UT_PAGE_EXTEND, "RECEIVED_LOGOUT_BROADCAST", null);
                    if (!TextUtils.equals(intent.getStringExtra(LoginConstants.LOGOUT_TYPE), LoginConstants.LogoutType.CHANGE_ACCOUNT.getType())) {
                        LoginStatus.resetLoginFlag();
                    }
                    break;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: com.taobao.login4android.broadcast.LoginBroadcastReceiver$1 */
    public static /* synthetic */ class C206151 {
        public static final /* synthetic */ int[] $SwitchMap$com$taobao$login4android$broadcast$LoginAction;

        static {
            int[] iArr = new int[LoginAction.values().length];
            $SwitchMap$com$taobao$login4android$broadcast$LoginAction = iArr;
            try {
                iArr[LoginAction.NOTIFY_LOGIN_SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_LOGIN_CANCEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_LOGIN_FAILED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_RESET_STATUS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_USER_LOGIN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.NOTIFY_LOGOUT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }
}
