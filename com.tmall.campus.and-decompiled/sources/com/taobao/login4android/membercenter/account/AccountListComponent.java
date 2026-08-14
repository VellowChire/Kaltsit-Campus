package com.taobao.login4android.membercenter.account;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import com.ali.user.mobile.app.constant.UTConstant;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.rpc.login.model.SessionList;
import com.ali.user.mobile.rpc.login.model.SessionModel;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.baidu.mobads.sdk.internal.C5718ay;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.login.LoginController;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class AccountListComponent {
    private static final String TAG = "login.AccountListComponent";
    private static OnAccountChangedListener mOnAccountChangedListener;

    public static void openMultiAccountPage(Context context) {
        openMultiAccountPage(context, null);
    }

    public static void openMultiAccountPage(Context context, Bundle bundle) {
        Intent intent = new Intent(context, (Class<?>) MultiAccountActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        if (bundle != null) {
            intent.putExtras(bundle);
        }
        context.startActivity(intent);
        UserTrackAdapter.sendUT("Page_AccountManager", "Page_AccountManager_ShowView");
    }

    public static void showLogoutPanel(Context context) {
        UserTrackAdapter.sendUT("LogoutSimple");
        if (context == null) {
            context = DataProviderFactory.getApplicationContext();
        }
        Intent intent = new Intent(context, (Class<?>) LogoutPanelActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("actionType", "logout_panel");
        context.startActivity(intent);
    }

    public static void newLogoutPanel(final Context context) {
        SecurityGuardManagerWraper.getSessionList(new DataCallback<SessionList>() { // from class: com.taobao.login4android.membercenter.account.AccountListComponent.1
            @Override // com.ali.user.mobile.callback.DataCallback
            public void result(SessionList sessionList) {
                boolean zSessionMoreThen1 = LoginController.getInstance().sessionMoreThen1(sessionList);
                boolean zIsInABTestRegion = LoginSwitch.isInABTestRegion(LoginSwitch.LOGOUT_REFACTOR, -1);
                if (zSessionMoreThen1 && zIsInABTestRegion && LoginSwitch.isInABTestRegion(LoginSwitch.LOGOUT_TO_MULTI, 10000)) {
                    UserTrackAdapter.sendUT("LogoutToMultiAccount");
                    AccountListComponent.logoutBucket("1");
                    Bundle bundle = new Bundle();
                    bundle.putBoolean(C5718ay.f21134b, true);
                    AccountListComponent.openMultiAccountPage(context, bundle);
                    return;
                }
                AccountListComponent.showLogoutPanel(context);
            }
        });
    }

    public static void logoutBucket(String str) {
        UserTrackAdapter.sendUT(UTConstant.PageName.UT_PAGE_EXTEND, "LogoutBucket", str, null);
    }

    public static void isMultiAccountPageEnable(DataCallback<Boolean> dataCallback) {
        if (LoginSwitch.isInABTestRegion("enable_multi_account_new", 10000)) {
            if (dataCallback != null) {
                dataCallback.result(Boolean.TRUE);
            }
        } else if (dataCallback != null) {
            dataCallback.result(Boolean.FALSE);
        }
    }

    public static boolean isMultiAccountPageEnable() {
        return LoginSwitch.isInABTestRegion("enable_multi_account_new", 10000);
    }

    public static void isLogoutPanelEnable(final DataCallback<Boolean> dataCallback) {
        final int i = LoginSwitch.getSwitch("trigger_logout_panel_new", 1);
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, SessionList>() { // from class: com.taobao.login4android.membercenter.account.AccountListComponent.2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public SessionList doInBackground(Object... objArr) {
                return SecurityGuardManagerWraper.getSessionListFromFile();
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(SessionList sessionList) {
                int i2;
                List<SessionModel> list;
                if (LoginSwitch.isInABTestRegion("enable_multi_account_new", 10000) && (i2 = i) >= 1 && sessionList != null && (list = sessionList.sessionModels) != null && i2 <= list.size()) {
                    dataCallback.result(Boolean.TRUE);
                } else {
                    dataCallback.result(Boolean.FALSE);
                }
            }
        }, new Object[0]);
    }

    public static OnAccountChangedListener getOnAccountChangedListener() {
        return mOnAccountChangedListener;
    }

    public static void setOnAccountChangedListener(OnAccountChangedListener onAccountChangedListener) {
        mOnAccountChangedListener = onAccountChangedListener;
    }
}
