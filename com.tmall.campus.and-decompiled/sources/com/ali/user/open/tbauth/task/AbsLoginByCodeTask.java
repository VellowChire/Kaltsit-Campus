package com.ali.user.open.tbauth.task;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.ali.user.open.core.AliMemberSDK;
import com.ali.user.open.core.model.LoginReturnData;
import com.ali.user.open.core.model.RpcResponse;
import com.ali.user.open.core.service.MemberExecutorService;
import com.ali.user.open.core.task.TaskWithDialog;
import com.ali.user.open.core.trace.SDKLogger;
import com.ali.user.open.service.SessionService;
import com.ali.user.open.session.Session;
import com.ali.user.open.tbauth.RequestCode;
import com.ali.user.open.tbauth.context.TbAuthContext;
import com.ali.user.open.tbauth.p028ui.TbAuthWebViewActivity;
import com.ali.user.open.tbauth.p028ui.context.CallbackContext;
import com.ali.user.open.tbauth.util.SessionConvert;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsLoginByCodeTask extends TaskWithDialog<String, Void, Void> {
    private static final String TAG = "AbsLoginByCodeTask";

    public abstract void doWhenResultFail(int i, String str);

    public abstract void doWhenResultOk(Session session);

    public abstract RpcResponse<LoginReturnData> login(String[] strArr);

    public AbsLoginByCodeTask(Activity activity) {
        super(activity);
    }

    @Override // com.ali.user.open.core.task.AbsAsyncTask
    public Void asyncExecute(String... strArr) {
        final Session sessionConvertLoginDataToSeesion;
        final RpcResponse<LoginReturnData> rpcResponseLogin = login(strArr);
        final int i = rpcResponseLogin.code;
        SDKLogger.m1851d(TAG, "asyncExecute code = " + i);
        try {
            if (i == 3000) {
                LoginReturnData loginReturnData = rpcResponseLogin.returnValue;
                if (loginReturnData == null) {
                    sessionConvertLoginDataToSeesion = null;
                } else if (TbAuthContext.needSession) {
                    ((SessionService) AliMemberSDK.getService(SessionService.class)).refreshWhenLogin("taobao", rpcResponseLogin.returnValue);
                    sessionConvertLoginDataToSeesion = ((SessionService) AliMemberSDK.getService(SessionService.class)).getSession();
                } else {
                    sessionConvertLoginDataToSeesion = SessionConvert.convertLoginDataToSeesion(loginReturnData);
                }
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.AbsLoginByCodeTask.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AbsLoginByCodeTask.this.doWhenResultOk(sessionConvertLoginDataToSeesion);
                    }
                });
            } else if (i == 13060) {
                String str = rpcResponseLogin.returnValue.h5Url;
                SDKLogger.m1851d(TAG, "asyncExecute doubleCheckUrl = " + str);
                if (!TextUtils.isEmpty(str)) {
                    Activity activity = this.activity;
                    CallbackContext.setActivity(activity);
                    Intent intent = new Intent(activity, (Class<?>) TbAuthWebViewActivity.class);
                    intent.putExtra("url", str);
                    intent.putExtra("token", rpcResponseLogin.returnValue.token);
                    intent.putExtra("scene", rpcResponseLogin.returnValue.scene);
                    LoginReturnData loginReturnData2 = rpcResponseLogin.returnValue;
                    TbAuthWebViewActivity.token = loginReturnData2.token;
                    TbAuthWebViewActivity.scene = loginReturnData2.scene;
                    this.activity.startActivityForResult(intent, RequestCode.OPEN_DOUBLE_CHECK);
                }
            } else {
                ((MemberExecutorService) AliMemberSDK.getService(MemberExecutorService.class)).postUITask(new Runnable() { // from class: com.ali.user.open.tbauth.task.AbsLoginByCodeTask.2
                    @Override // java.lang.Runnable
                    public void run() {
                        SDKLogger.m1851d(AbsLoginByCodeTask.TAG, "15 : " + rpcResponseLogin.message);
                        AbsLoginByCodeTask.this.doWhenResultFail(15, "login:code " + i + TextNode.PADDING_TEXT + rpcResponseLogin.message);
                    }
                });
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}
