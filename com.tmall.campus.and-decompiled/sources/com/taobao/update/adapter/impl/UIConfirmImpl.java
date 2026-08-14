package com.taobao.update.adapter.impl;

import android.app.Activity;
import android.app.Application;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import com.taobao.update.Config;
import com.taobao.update.activitymanager.ActivityStackManager;
import com.taobao.update.adapter.UIConfirm;
import com.taobao.update.adapter.UserAction;
import com.taobao.update.dialog.CustomDialog;
import com.taobao.update.framework.UpdateRuntime;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class UIConfirmImpl implements UIConfirm {
    public static boolean sClickbg2Exit;
    public boolean installDialog;
    public boolean newDialog = false;
    public boolean clickBackViewExit = sClickbg2Exit;

    public final String getText(String str, String str2) {
        return TextUtils.isEmpty(str) ? str2 : str;
    }

    @Override // com.taobao.update.adapter.UIConfirm
    public void alertForConfirm(final String str, final UserAction userAction) {
        List<String> list;
        if (userAction.getConfirmText().equals("立即安装")) {
            this.installDialog = true;
        }
        Log.e("UIConfirmImpl", "alertForConfirm" + UpdateRuntime.getContext());
        Activity activityPeekTopActivity = ActivityStackManager.getInstance().peekTopActivity();
        if (activityPeekTopActivity == null || activityPeekTopActivity.isFinishing() || activityPeekTopActivity.getClass().getName().contains("GuideActivity") || activityPeekTopActivity.getClass().getName().toLowerCase().contains("welcome") || ((list = Config.blackDialogActivity) != null && list.contains(activityPeekTopActivity.getClass().getName()))) {
            Log.e("UIConfirmImpl", activityPeekTopActivity == null ? "null" : activityPeekTopActivity.getClass().getName());
            UpdateRuntime.getContext().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: com.taobao.update.adapter.impl.UIConfirmImpl.1
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityCreated(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityDestroyed(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityPaused(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStarted(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityStopped(Activity activity) {
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public void onActivityResumed(Activity activity) {
                    Log.e("UIConfirmImpl", "alertForConfirm " + activity.getComponentName().getClassName() + "onresume!");
                    if (Config.blackDialogActivity.contains(activity.getClass().getName())) {
                        return;
                    }
                    UpdateRuntime.getContext().unregisterActivityLifecycleCallbacks(this);
                    UIConfirmImpl.this.showDialog(activity, str, userAction);
                }
            });
        } else {
            showDialog(activityPeekTopActivity, str, userAction);
        }
    }

    public final void showDialog(Activity activity, String str, final UserAction userAction) {
        Dialog dialogCreate;
        try {
            if (this.installDialog || !this.newDialog) {
                com.taobao.update.dialog.Dialog dialog = new com.taobao.update.dialog.Dialog(activity, getText(userAction.getTitleText(), "提示"), str, this.clickBackViewExit);
                dialog.addAcceptButton(getText(userAction.getConfirmText(), "同意"), new View.OnClickListener() { // from class: com.taobao.update.adapter.impl.UIConfirmImpl.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        userAction.onConfirm();
                    }
                });
                dialog.addCancelButton(getText(userAction.getCancelText(), "拒绝"), new View.OnClickListener() { // from class: com.taobao.update.adapter.impl.UIConfirmImpl.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        userAction.onCancel();
                    }
                });
                dialogCreate = dialog;
            } else {
                dialogCreate = new CustomDialog.Builder(activity).setTitle("手机淘宝新版本更新啦,诚邀\n        你抢先体验!").setMessage(str).setNegativeButton(new DialogInterface.OnClickListener() { // from class: com.taobao.update.adapter.impl.UIConfirmImpl.5
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        userAction.onCancel();
                    }
                }).setPositiveButton("立即参与", new DialogInterface.OnClickListener() { // from class: com.taobao.update.adapter.impl.UIConfirmImpl.4
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        userAction.onConfirm();
                    }
                }).create();
            }
            dialogCreate.show();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
