package com.ali.user.mobile.login.p022ui;

import android.app.Activity;
import android.content.DialogInterface;
import com.ali.user.mobile.base.BaseView;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.rpc.RpcResponse;

/* JADX INFO: loaded from: classes.dex */
public interface BaseLoginView extends BaseView {
    void alertList(String[] strArr, DialogInterface.OnClickListener onClickListener, boolean z);

    void dismissAlertDialog();

    Activity getBaseActivity();

    HistoryAccount getHistoryAccount();

    int getLoginSite();

    String getPageName();

    String getPageSpm();

    boolean isHistoryMode();

    boolean loginFailHandler(RpcResponse rpcResponse);

    void setLoginAccountInfo(String str);
}
