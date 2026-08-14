package com.taobao.login4android.membercenter.account;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.base.BaseLogonFragment;
import com.ali.user.mobile.coordinator.CoordinatorWrapper;
import com.ali.user.mobile.log.ApiReferer;
import com.ali.user.mobile.log.TLogAdapter;
import com.ali.user.mobile.log.UserTrackAdapter;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.model.AutoLoginCallback;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.widget.BottomMenuFragment;
import com.ali.user.mobile.p025ui.widget.MenuItem;
import com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener;
import com.ali.user.mobile.rpc.login.model.SessionList;
import com.ali.user.mobile.rpc.login.model.SessionModel;
import com.ali.user.mobile.security.SecurityGuardManagerWraper;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.SiteUtil;
import com.alibaba.fastjson.JSON;
import com.baidu.mobads.sdk.internal.C5718ay;
import com.taobao.android.tlog.protocol.Constants;
import com.taobao.login4android.Login;
import com.taobao.login4android.broadcast.LoginAction;
import com.taobao.login4android.broadcast.LoginBroadcastHelper;
import com.taobao.login4android.config.LoginSwitch;
import com.taobao.login4android.constants.LoginStatus;
import com.taobao.login4android.login.LoginController;
import com.taobao.login4android.membercenter.account.adapter.AccountHelper;
import com.taobao.login4android.membercenter.account.adapter.NewAccountAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NewMultiAccountFragment extends BaseLogonFragment implements View.OnClickListener, View.OnFocusChangeListener, AdapterView.OnItemClickListener, AdapterView.OnItemLongClickListener {
    public static final String PAGE_NAME = "Page_AccountManager";
    public static final String TAG = "login.MultiAccount";
    private final int ADD_ACCOUNT = 1;
    private final int SWITCH_ACCOUNT = 2;
    protected boolean isFromLogout;
    protected ListView mAccountListView;
    protected NewAccountAdapter mAdapter;
    protected View mAddAccountBtn;
    protected MultiAccountActivity mAttachedActivity;
    protected Button mDeleteManagerBtn;
    protected List<SessionModel> mListAccounts;
    protected Button mLogoutBtn;
    protected TextView mSecondaryTitleTV;
    protected SessionList mSessionList;
    private BroadcastReceiver mSwitchLoginReceiver;
    protected TextView mTitleTV;

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z) {
    }

    public void sendUT(String str) {
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment, com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        TLogAdapter.m1843d(TAG, "onCreate");
        super.onCreate(bundle);
        LoginStatus.resetLoginFlag();
        initParams();
        if (Login.checkSessionValid()) {
            return;
        }
        TLogAdapter.m1843d(TAG, "session invalid onCreate");
        Bundle bundle2 = new Bundle();
        String hintInput = getHintInput();
        if (!TextUtils.isEmpty(hintInput)) {
            LoginParam loginParam = new LoginParam();
            loginParam.loginId = hintInput;
            bundle2.putString("source", "Page_AccountManager");
            bundle2.putString(LoginConstant.LOGINPARAM, JSON.toJSONString(loginParam));
        }
        Login.login(true, bundle2);
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        TLogAdapter.m1843d(TAG, "onAttach");
        super.onAttach(activity);
        this.mAttachedActivity = (MultiAccountActivity) activity;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        TLogAdapter.m1843d(TAG, Constants.AndroidJointPointKey.LIFECYCLE_KEY_ACTIVITY_CREATED);
        super.onActivityCreated(bundle);
        if (Login.checkSessionValid()) {
            drawView();
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public int getLayoutContent() {
        return C2956R.layout.aliuser_multiaccount_list_layout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        TLogAdapter.m1843d(TAG, "onResume");
        super.onResume();
        UserTrackAdapter.updatePageName(getActivity(), "Page_AccountManager");
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        TLogAdapter.m1843d(TAG, "initViews");
        this.mAccountListView = (ListView) view.findViewById(C2956R.id.aliuser_multi_account_lv);
        Button button = (Button) view.findViewById(C2956R.id.aliuser_multi_account_delete_manager_btn);
        this.mDeleteManagerBtn = button;
        button.setOnClickListener(this);
        View viewFindViewById = view.findViewById(C2956R.id.aliuser_multi_account_add_btn);
        this.mAddAccountBtn = viewFindViewById;
        viewFindViewById.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C2956R.id.aliuser_multi_logout_btn);
        this.mLogoutBtn = button2;
        if (button2 != null) {
            button2.setOnClickListener(this);
        }
        if (this.isFromLogout) {
            setVisibility(this.mLogoutBtn, 0);
        } else {
            setVisibility(this.mLogoutBtn, 8);
        }
        this.mTitleTV = (TextView) view.findViewById(C2956R.id.aliuser_multi_account_title);
        this.mSecondaryTitleTV = (TextView) view.findViewById(C2956R.id.aliuser_multi_account_title_secondary);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setTitle("");
        }
        if (this.needAdaptElder) {
            ElderUtil.scaleTextSize(this.mDeleteManagerBtn, this.mTitleTV, this.mSecondaryTitleTV, this.mLogoutBtn);
        }
    }

    public void setVisibility(View view, int i) {
        if (view != null) {
            view.setVisibility(i);
        }
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment
    public void doWhenReceiveSuccess() {
        if (isActivityAvaiable()) {
            drawView();
        }
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment
    public void doWhenReceiveFail() {
        dismissProgress();
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment
    public void doWhenReceivedCancel() {
        if (!Login.checkSessionValid()) {
            MultiAccountActivity multiAccountActivity = this.mAttachedActivity;
            if (multiAccountActivity != null) {
                multiAccountActivity.finish();
            }
            if (AccountListComponent.getOnAccountChangedListener() != null) {
                AccountListComponent.getOnAccountChangedListener().OnAccountChanged();
            }
        }
        dismissProgress();
    }

    @SuppressLint({"StaticFieldLeak"})
    public void drawView() {
        new CoordinatorWrapper().execute(new AsyncTask<Object, Void, SessionList>() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.AsyncTask
            public SessionList doInBackground(Object... objArr) {
                return SecurityGuardManagerWraper.getSessionListFromFile();
            }

            @Override // android.os.AsyncTask
            public void onPostExecute(SessionList sessionList) {
                if (NewMultiAccountFragment.this.isActivityAvaiable()) {
                    NewMultiAccountFragment newMultiAccountFragment = NewMultiAccountFragment.this;
                    newMultiAccountFragment.mSessionList = sessionList;
                    if (sessionList != null) {
                        newMultiAccountFragment.mListAccounts = sessionList.sessionModels;
                    }
                    if (newMultiAccountFragment.sessionListEmpty(sessionList)) {
                        NewMultiAccountFragment.this.gotoLoginActivity(null, true);
                        return;
                    }
                    NewMultiAccountFragment.this.initAdapter();
                    NewMultiAccountFragment.this.afterViews();
                    NewMultiAccountFragment.this.dismissProgress();
                }
            }
        }, new Object[0]);
    }

    public void doAddThing() {
        sendControl("Button_Add");
        if (Login.checkSessionValid()) {
            gotoLoginActivity(null, true);
        } else if (TextUtils.isEmpty(Login.getUserId()) || TextUtils.isEmpty(Login.getLoginToken())) {
            toLoginWithCurrent(true);
        } else {
            LoginController.getInstance().doAutoLoginWithCallback(Login.getLoginToken(), Login.getUserId(), SiteUtil.getDefaultLoginSite(), ApiReferer.generateApiReferer(), false, new AutoLoginCallback() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.2
                @Override // com.ali.user.mobile.model.AutoLoginCallback
                public void onSuccess() {
                    NewMultiAccountFragment.this.gotoLoginActivity(null, true);
                }

                @Override // com.ali.user.mobile.model.AutoLoginCallback
                public void onBizFail(int i, String str) {
                    NewMultiAccountFragment.this.toLoginWithCurrent(true);
                }

                @Override // com.ali.user.mobile.model.AutoLoginCallback
                public void onNetworkError() {
                    Toast.makeText(DataProviderFactory.getApplicationContext(), NewMultiAccountFragment.this.mAttachedActivity.getString(C2956R.string.aliuser_network_error), 0).show();
                }
            });
        }
    }

    public void toLoginWithCurrent(boolean z) {
        gotoLoginActivity(null, z);
    }

    public String getHintInput() {
        String email = Login.getEmail();
        return TextUtils.isEmpty(email) ? Login.getNick() : email;
    }

    public void initParams() {
        try {
            Bundle arguments = getArguments();
            if (arguments != null) {
                this.isFromLogout = arguments.getBoolean(C5718ay.f21134b);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sessionListEmpty(SessionList sessionList) {
        List<SessionModel> list;
        return sessionList == null || (list = sessionList.sessionModels) == null || list.size() == 0;
    }

    public void gotoLoginActivity(SessionModel sessionModel, boolean z) {
        dismissProgress();
        LoginStatus.compareAndSetFromChangeAccount(false, true);
        Bundle bundle = new Bundle();
        if (sessionModel != null) {
            LoginParam loginParam = new LoginParam();
            try {
                loginParam.hid = Long.parseLong(sessionModel.userId);
            } catch (Throwable unused) {
            }
            bundle.putString(LoginConstant.LOGINPARAM, JSON.toJSONString(loginParam));
        }
        if (LoginSwitch.isInABTestRegion(LoginSwitch.ADD_MULTI_TAG, LoginSwitch.ADD_MULTI_TAG_DEFAULT)) {
            bundle.putBoolean(LoginConstant.FORM_ADD_ACCOUNT, z);
        } else {
            bundle.putBoolean(LoginConstant.FORCE_NORMAL_MODE, z);
        }
        bundle.putString("source", "Page_AccountManager");
        bundle.putBoolean(LoginConstant.LAUNCH_PASS_GUIDE_FRAGMENT, true);
        LoginController.getInstance().userLogin(true, true, bundle);
    }

    public void initAdapter() {
        NewAccountAdapter newAccountAdapter = new NewAccountAdapter(this.mAttachedActivity, this.mAccountListView, this.mListAccounts);
        this.mAdapter = newAccountAdapter;
        this.mAccountListView.setAdapter((ListAdapter) newAccountAdapter);
        this.mAdapter.setOnDeleteClickListener(new NewAccountAdapter.OnDeleteClickListener() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.3
            @Override // com.taobao.login4android.membercenter.account.adapter.NewAccountAdapter.OnDeleteClickListener
            public void click(View view, int i) {
                NewMultiAccountFragment.this.doDeleteThing(i);
            }
        });
        this.mAdapter.notifyDataSetChanged();
        UserTrackAdapter.sendUT("Page_AccountManager", "OnlineAccountList", "size=" + this.mListAccounts.size(), null);
    }

    public void afterViews() {
        this.mAccountListView.setOnItemClickListener(this);
        this.mAccountListView.setOnItemLongClickListener(this);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
        NewAccountAdapter newAccountAdapter = this.mAdapter;
        if (newAccountAdapter == null || !newAccountAdapter.isDeleteMode()) {
            registerSwitchUserLoginStatus(2);
            doChangeThing(i);
        }
    }

    public void doChangeThing(final int i) {
        sendControl("Button_Change");
        if (Login.checkSessionValid()) {
            doChange(i);
        } else if (TextUtils.isEmpty(Login.getUserId()) || TextUtils.isEmpty(Login.getLoginToken())) {
            toLoginWithCurrent(false);
        } else {
            LoginController.getInstance().doAutoLoginWithCallback(Login.getLoginToken(), Login.getUserId(), SiteUtil.getDefaultLoginSite(), ApiReferer.generateApiReferer(), false, new AutoLoginCallback() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.4
                @Override // com.ali.user.mobile.model.AutoLoginCallback
                public void onSuccess() {
                    NewMultiAccountFragment.this.doChange(i);
                }

                @Override // com.ali.user.mobile.model.AutoLoginCallback
                public void onBizFail(int i2, String str) {
                    NewMultiAccountFragment.this.toLoginWithCurrent(false);
                }

                @Override // com.ali.user.mobile.model.AutoLoginCallback
                public void onNetworkError() {
                    NewMultiAccountFragment newMultiAccountFragment = NewMultiAccountFragment.this;
                    newMultiAccountFragment.toast(newMultiAccountFragment.mAttachedActivity.getString(C2956R.string.aliuser_network_error), 0);
                }
            });
        }
    }

    public void toLoginWithTarget(SessionModel sessionModel) {
        gotoLoginActivity(sessionModel, false);
    }

    public void doChange(int i) {
        SessionModel sessionModel;
        if (!isActivityAvaiable() || (sessionModel = this.mListAccounts.get(i)) == null || AccountHelper.isCurrentLoginUser(sessionModel)) {
            return;
        }
        sendControl("Button_Change");
        showProgress(getResources().getString(C2956R.string.con_ali_multi_account_change));
        LoginStatus.compareAndSetFromChangeAccount(false, true);
        autologinTarget(sessionModel);
    }

    public void autologinTarget(final SessionModel sessionModel) {
        Login.session.clearCookieManager();
        LoginController.getInstance().doAutoLoginWithCallback(sessionModel.autoLoginToken, sessionModel.userId, SiteUtil.getDefaultLoginSite(), ApiReferer.generateApiReferer(), true, new AutoLoginCallback() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.5
            @Override // com.ali.user.mobile.model.AutoLoginCallback
            public void onSuccess() {
            }

            @Override // com.ali.user.mobile.model.AutoLoginCallback
            public void onBizFail(int i, String str) {
                NewMultiAccountFragment.this.toLoginWithTarget(sessionModel);
            }

            @Override // com.ali.user.mobile.model.AutoLoginCallback
            public void onNetworkError() {
                NewMultiAccountFragment newMultiAccountFragment = NewMultiAccountFragment.this;
                newMultiAccountFragment.toast(newMultiAccountFragment.mAttachedActivity.getString(C2956R.string.aliuser_network_error), 0);
            }
        });
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView<?> adapterView, View view, int i, long j) {
        return doDeleteThing(i);
    }

    public boolean doDeleteThing(final int i) {
        sendControl("Button_Delete");
        if (Login.checkSessionValid()) {
            doDelete(i);
            return true;
        }
        if (TextUtils.isEmpty(Login.getUserId()) || TextUtils.isEmpty(Login.getLoginToken())) {
            toLoginWithCurrent(false);
            return true;
        }
        LoginController.getInstance().doAutoLoginWithCallback(Login.getLoginToken(), Login.getUserId(), SiteUtil.getDefaultLoginSite(), ApiReferer.generateApiReferer(), false, new AutoLoginCallback() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.6
            @Override // com.ali.user.mobile.model.AutoLoginCallback
            public void onSuccess() {
                NewMultiAccountFragment.this.doDelete(i);
            }

            @Override // com.ali.user.mobile.model.AutoLoginCallback
            public void onBizFail(int i2, String str) {
                NewMultiAccountFragment.this.toLoginWithCurrent(false);
            }

            @Override // com.ali.user.mobile.model.AutoLoginCallback
            public void onNetworkError() {
                NewMultiAccountFragment newMultiAccountFragment = NewMultiAccountFragment.this;
                newMultiAccountFragment.toast(newMultiAccountFragment.mAttachedActivity.getString(C2956R.string.aliuser_network_error), 0);
            }
        });
        return true;
    }

    public boolean doDelete(int i) {
        if (this.mListAccounts.get(i) == null) {
            return true;
        }
        showBottomMenu(i);
        return true;
    }

    public void showBottomMenu(final int i) {
        if (isActivityAvaiable() && isVisible() && this.mListAccounts.get(i) != null) {
            BottomMenuFragment bottomMenuFragment = new BottomMenuFragment();
            ArrayList arrayList = new ArrayList();
            MenuItem menuItem = new MenuItem();
            menuItem.setText(getString(C2956R.string.aliuser_multi_account_delete_confirm_title));
            menuItem.textColor = getResources().getColor(C2956R.color.aliuser_text_light_gray);
            menuItem.textSize = getResources().getDimension(C2956R.dimen.aliuser_textsize_small);
            MenuItem menuItem2 = new MenuItem();
            menuItem2.setText(getString(C2956R.string.aliuser_multi_account_delete_confirm));
            menuItem2.textColor = getResources().getColor(C2956R.color.aliuser_edittext_bg_color_normal);
            menuItem2.textSize = getResources().getDimension(C2956R.dimen.aliuser_textsize_normal);
            menuItem2.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem2) { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.7
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem3) {
                    NewMultiAccountFragment.this.sendControl("Button-Reg");
                    NewMultiAccountFragment.this.deleteUser(i);
                }
            });
            arrayList.add(menuItem);
            arrayList.add(menuItem2);
            bottomMenuFragment.setMenuItems(arrayList);
            bottomMenuFragment.show(getFragmentManager(), "Page_AccountManager");
        }
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment
    public boolean isActivityAvaiable() {
        MultiAccountActivity multiAccountActivity = this.mAttachedActivity;
        return (multiAccountActivity == null || multiAccountActivity.isFinishing() || this.mAttachedActivity.isDestroyed() || !isAdded()) ? false : true;
    }

    public void deleteUser(int i) {
        sendControl("Button-DeleteUser");
        if (this.mListAccounts.size() > 0) {
            if (this.mListAccounts.size() <= i) {
                this.mAttachedActivity.finish();
                return;
            }
            SessionModel sessionModelRemove = this.mListAccounts.remove(i);
            SecurityGuardManagerWraper.removeSessionModelFromFile(sessionModelRemove.userId);
            try {
                SecurityGuardManagerWraper.removeHistoryAccount(SecurityGuardManagerWraper.findHistoryAccount(Long.parseLong(sessionModelRemove.userId)));
            } catch (NumberFormatException unused) {
            }
            if (AccountHelper.isCurrentLoginUser(sessionModelRemove)) {
                this.mAttachedActivity.finish();
                Login.logout(DataProviderFactory.getApplicationContext());
                sendControl("Button_PreDeleteCurrent");
                return;
            }
            sendControl("Button_PreDelete");
            if (this.mListAccounts.size() > 0) {
                this.mAccountListView.setAdapter((ListAdapter) null);
                boolean zIsDeleteMode = this.mAdapter.isDeleteMode();
                this.mAdapter = null;
                initAdapter();
                this.mAdapter.setDeleteMode(zIsDeleteMode);
                return;
            }
            this.mAttachedActivity.finish();
            gotoLoginActivity(null, true);
            return;
        }
        this.mAttachedActivity.finish();
        gotoLoginActivity(null, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == C2956R.id.aliuser_multi_account_add_btn) {
            registerSwitchUserLoginStatus(1);
            doAddThing();
            return;
        }
        if (id == C2956R.id.aliuser_multi_account_delete_manager_btn) {
            NewAccountAdapter newAccountAdapter = this.mAdapter;
            if (newAccountAdapter != null && !newAccountAdapter.isDeleteMode()) {
                switchDeleteMode();
                return;
            } else {
                if (this.mAdapter != null) {
                    switchNormalMode();
                    return;
                }
                return;
            }
        }
        if (id == C2956R.id.aliuser_multi_logout_btn) {
            UserTrackAdapter.sendControlUT(getPageName(), "Button_Logout");
            FragmentActivity activity = getActivity();
            if (activity == null || activity.isFinishing()) {
                return;
            }
            Login.logout(activity);
            activity.finish();
        }
    }

    public void switchDeleteMode() {
        this.mTitleTV.setText(C2956R.string.aliuser_multi_account_delete_account_title);
        this.mSecondaryTitleTV.setText(C2956R.string.aliuser_multi_account_delete_account_title_secondary);
        this.mDeleteManagerBtn.setText(C2956R.string.aliuser_cancel);
        this.mAddAccountBtn.setVisibility(8);
        setVisibility(this.mLogoutBtn, 8);
        this.mAdapter.setDeleteMode(true);
        this.mAdapter.setOnDeleteClickListener(new NewAccountAdapter.OnDeleteClickListener() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.8
            @Override // com.taobao.login4android.membercenter.account.adapter.NewAccountAdapter.OnDeleteClickListener
            public void click(View view, int i) {
                NewMultiAccountFragment.this.doDeleteThing(i);
            }
        });
        this.mAccountListView.setAdapter((ListAdapter) this.mAdapter);
        this.mAdapter.notifyDataSetChanged();
    }

    public void switchNormalMode() {
        this.mTitleTV.setText(C2956R.string.aliuser_multi_change_account);
        this.mSecondaryTitleTV.setText(C2956R.string.aliuser_multi_change_account_secondary_tip);
        this.mDeleteManagerBtn.setText(C2956R.string.aliuser_multi_account_delete_manager);
        this.mAddAccountBtn.setVisibility(0);
        if (this.isFromLogout) {
            setVisibility(this.mLogoutBtn, 0);
        }
        if (this.mAdapter == null) {
            NewAccountAdapter newAccountAdapter = new NewAccountAdapter(this.mAttachedActivity, this.mAccountListView, this.mListAccounts);
            this.mAdapter = newAccountAdapter;
            newAccountAdapter.setOnDeleteClickListener(new NewAccountAdapter.OnDeleteClickListener() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.9
                @Override // com.taobao.login4android.membercenter.account.adapter.NewAccountAdapter.OnDeleteClickListener
                public void click(View view, int i) {
                    NewMultiAccountFragment.this.doDeleteThing(i);
                }
            });
        }
        this.mAdapter.setDeleteMode(false);
        this.mAccountListView.setAdapter((ListAdapter) this.mAdapter);
        this.mAdapter.notifyDataSetChanged();
    }

    private void registerSwitchUserLoginStatus(final int i) {
        this.mSwitchLoginReceiver = new BroadcastReceiver() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.10
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    return;
                }
                int i2 = C2064511.$SwitchMap$com$taobao$login4android$broadcast$LoginAction[LoginAction.valueOf(intent.getAction()).ordinal()];
                if (i2 == 1) {
                    int i3 = i;
                    if (i3 == 1) {
                        UserTrackAdapter.sendUT("Page_AccountManager", "AddMultiAccountsSuc");
                    } else if (i3 == 2) {
                        UserTrackAdapter.sendUT("Page_AccountManager", "ChangeMultiAccountsSuc");
                    }
                    new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.login4android.membercenter.account.NewMultiAccountFragment.10.1
                        @Override // java.lang.Runnable
                        public void run() {
                            if (NewMultiAccountFragment.this.isActivityAvaiable()) {
                                NewMultiAccountFragment.this.mAttachedActivity.finish();
                            }
                            if (AccountListComponent.getOnAccountChangedListener() != null) {
                                AccountListComponent.getOnAccountChangedListener().OnAccountChanged();
                            }
                        }
                    }, 100L);
                    NewMultiAccountFragment.this.unregisterSwitchLoginReceiver();
                    return;
                }
                if (i2 == 2 || i2 == 3) {
                    NewMultiAccountFragment.this.unregisterSwitchLoginReceiver();
                    if (Login.checkSessionValid()) {
                        return;
                    }
                    if (NewMultiAccountFragment.this.isActivityAvaiable()) {
                        NewMultiAccountFragment.this.mAttachedActivity.finish();
                    }
                    if (AccountListComponent.getOnAccountChangedListener() != null) {
                        AccountListComponent.getOnAccountChangedListener().OnAccountChanged();
                    }
                }
            }
        };
        LoginBroadcastHelper.registerLoginReceiver(DataProviderFactory.getApplicationContext(), this.mSwitchLoginReceiver);
    }

    /* JADX INFO: renamed from: com.taobao.login4android.membercenter.account.NewMultiAccountFragment$11 */
    public static /* synthetic */ class C2064511 {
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
        }
    }

    public void unregisterSwitchLoginReceiver() {
        if (this.mSwitchLoginReceiver != null) {
            LoginBroadcastHelper.unregisterLoginReceiver(DataProviderFactory.getApplicationContext(), this.mSwitchLoginReceiver);
            this.mSwitchLoginReceiver = null;
        }
    }

    @Override // com.ali.user.mobile.base.BaseLogonFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        unregisterSwitchLoginReceiver();
        super.onDestroy();
    }

    @Override // com.ali.user.mobile.base.p020ui.BaseFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public String getPageName() {
        return "Page_AccountManager";
    }

    public void sendControl(String str) {
        HashMap map = new HashMap();
        map.put(C5718ay.f21134b, String.valueOf(this.isFromLogout));
        UserTrackAdapter.sendControlUT(getPageName(), str, "", map);
    }
}
