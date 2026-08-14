package com.ali.user.mobile.login.p022ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.login.model.LoginConstant;
import com.ali.user.mobile.p025ui.C2956R;
import com.ali.user.mobile.p025ui.widget.BottomMenuFragment;
import com.ali.user.mobile.p025ui.widget.MenuItem;
import com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener;
import com.ali.user.mobile.rpc.HistoryAccount;
import com.ali.user.mobile.utils.ElderUtil;
import com.ali.user.mobile.utils.StringUtil;
import com.ali.user.mobile.utils.UTConstans;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class BaseHistoryFragment extends BaseLoginFragment {
    protected String mCurrentSelectedAccount;
    protected TextView mMoreLoginTV;
    protected TextView mTitleView;
    protected boolean pwdLoginEnable = false;
    protected boolean smsLoginEnable = false;
    protected boolean faceLoginEnable = false;
    protected boolean fingerLoginEnable = false;

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.base.p020ui.BaseFragment
    public void initViews(View view) {
        super.initViews(view);
        this.mTitleView = (TextView) view.findViewById(C2956R.id.aliuser_login_account_tv);
        TextView textView = (TextView) view.findViewById(C2956R.id.aliuser_login_switch_more_login);
        this.mMoreLoginTV = textView;
        setOnClickListener(textView);
        if (this.needAdaptElder) {
            ElderUtil.scaleTextSize(this.mTitleView, this.mMoreLoginTV);
        }
    }

    public void initMode() {
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity.hadReadHistory) {
            this.isHistoryMode = true;
            switchToHistoryMode(userLoginActivity.mHistoryAccount);
        } else {
            this.isHistoryMode = false;
            this.historyHid = 0L;
            switchMode(false, null);
        }
    }

    public void switchToHistoryMode(HistoryAccount historyAccount) {
        if (isActivityAvaiable() && historyAccount != null) {
            this.historyHid = historyAccount.userId;
            String str = historyAccount.userInputName;
            this.mCurrentSelectedAccount = str;
            String strDataMasking = StringUtil.dataMasking(str);
            if (this.mTitleView != null && !TextUtils.isEmpty(strDataMasking)) {
                this.mTitleView.setText(strDataMasking);
            }
            updateAvatar(historyAccount.headImg);
            if (historyAccount.hasPwd == 1 && DataProviderFactory.getDataProvider().supportPwdLogin()) {
                this.pwdLoginEnable = true;
            }
            if (DataProviderFactory.getDataProvider().supportFaceLogin()) {
                UserLoginActivity userLoginActivity = this.mUserLoginActivity;
                if (userLoginActivity.isFaceLoginEnvEnable || userLoginActivity.isFaceLoginActivate) {
                    this.faceLoginEnable = true;
                }
            }
            this.smsLoginEnable = checkSMSLoginEnable(historyAccount);
            this.fingerLoginEnable = isFingerEnable(historyAccount);
            TextView textView = this.mMoreLoginTV;
            if (textView != null) {
                if (this.smsLoginEnable || this.pwdLoginEnable) {
                    textView.setVisibility(0);
                } else {
                    textView.setVisibility(8);
                }
            }
        }
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment
    public void switchAccount() {
        Intent intent = new Intent();
        intent.putExtra(LoginConstant.FORCE_NORMAL_MODE, true);
        UserLoginActivity userLoginActivity = this.mUserLoginActivity;
        if (userLoginActivity != null) {
            userLoginActivity.gotoPwdLoginFragment(intent);
        }
    }

    public void switchToSmsLogin() {
        Intent intent = new Intent();
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        this.mUserLoginActivity.gotoMobileLoginFragment(intent);
    }

    public void switchToPwdLogin() {
        Intent intent = new Intent();
        CheckBox checkBox = this.mProtocolCB;
        if (checkBox != null) {
            intent.putExtra("check", checkBox.isChecked());
        }
        this.mUserLoginActivity.gotoPwdLoginFragment(intent);
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, com.ali.user.mobile.login.p022ui.BaseLoginView
    public int getLoginSite() {
        HistoryAccount historyAccount;
        if (this.isHistoryMode && (historyAccount = this.mUserLoginActivity.mHistoryAccount) != null) {
            return historyAccount.getLoginSite();
        }
        return DataProviderFactory.getDataProvider().getSite();
    }

    @Override // com.ali.user.mobile.login.p022ui.BaseLoginFragment, android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C2956R.id.aliuser_login_switch_more_login) {
            addControl(UTConstans.Controls.UT_CHOOSE_OTHER);
            showBottomMore();
        } else {
            super.onClick(view);
        }
    }

    public void showBottomMore() {
        BottomMenuFragment bottomMenuFragment = getBottomMenuFragment();
        ArrayList arrayList = new ArrayList();
        if (this.pwdLoginEnable) {
            MenuItem menuItem = new MenuItem();
            menuItem.setText(getString(C2956R.string.aliuser_login_pwd_login));
            menuItem.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem) { // from class: com.ali.user.mobile.login.ui.BaseHistoryFragment.1
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem2) {
                    if (BaseHistoryFragment.this.isActive()) {
                        BaseHistoryFragment.this.addControl(UTConstans.Controls.UT_CHOOSE_OHTER_PWD);
                        BaseHistoryFragment.this.switchToPwdLogin();
                    }
                }
            });
            arrayList.add(menuItem);
        }
        if (this.smsLoginEnable) {
            MenuItem menuItem2 = new MenuItem();
            menuItem2.setText(getString(C2956R.string.aliuser_login_sms_login));
            menuItem2.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem2) { // from class: com.ali.user.mobile.login.ui.BaseHistoryFragment.2
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem3) {
                    if (BaseHistoryFragment.this.isActive()) {
                        BaseHistoryFragment.this.addControl(UTConstans.Controls.UT_CHOOSE_OTHER_SMS);
                        BaseHistoryFragment.this.switchToSmsLogin();
                    }
                }
            });
            arrayList.add(menuItem2);
        }
        if (this.faceLoginEnable && !(this instanceof AliFingerLoginFragment) && !(this instanceof BaseFaceLoginFragment)) {
            MenuItem menuItem3 = new MenuItem();
            menuItem3.setText(getString(C2956R.string.aliuser_scan_login_text));
            menuItem3.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem3) { // from class: com.ali.user.mobile.login.ui.BaseHistoryFragment.3
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem4) {
                    if (BaseHistoryFragment.this.isActive()) {
                        BaseHistoryFragment.this.addCheckAction(LoginClickAction.ACTION_FACE);
                    }
                }
            });
            arrayList.add(menuItem3);
        }
        if (this.fingerLoginEnable && !(this instanceof AliFingerLoginFragment)) {
            MenuItem menuItem4 = new MenuItem();
            menuItem4.setText(getString(C2956R.string.aliuser_finger_button_text));
            menuItem4.setMenuItemOnClickListener(new MenuItemOnClickListener(bottomMenuFragment, menuItem4) { // from class: com.ali.user.mobile.login.ui.BaseHistoryFragment.4
                @Override // com.ali.user.mobile.p025ui.widget.MenuItemOnClickListener
                public void onClickMenuItem(View view, MenuItem menuItem5) {
                    if (BaseHistoryFragment.this.isActive()) {
                        BaseHistoryFragment.this.addCheckAction(LoginClickAction.ACTION_FINGER);
                    }
                }
            });
        }
        bottomMenuFragment.setMenuItems(arrayList);
        bottomMenuFragment.show(getFragmentManager(), getPageName());
    }
}
