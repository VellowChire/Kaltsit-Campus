package com.ali.user.mobile.common.api;

import com.ali.user.mobile.app.dataprovider.BooleanOrangeResult;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.p025ui.widget.WidgetExtension;

/* JADX INFO: loaded from: classes.dex */
public class LoginApprearanceExtensions extends WidgetExtension {
    protected Class mABHelper;
    protected Class mDialogHelper;
    protected Class mNavHelper;
    protected Class mPermissionHelper;
    protected Class mScaleHelper;
    protected Class mUccHelper;
    protected boolean needCountryModule = true;
    protected boolean needHelp = false;
    protected boolean needRegister = true;
    protected boolean needToolbar = true;
    protected boolean needDarkStatusBarMode = true;
    protected boolean needLoginToolbar = true;

    public interface AsoLoginCallback {
        void onNeedSwitch(String str, DataCallback<Boolean> dataCallback);
    }

    public int getActivityEnterAnimation() {
        return 0;
    }

    public int getActivityExitAnimation() {
        return 0;
    }

    public Class getUccHelper() {
        return this.mUccHelper;
    }

    public void setUccHelper(Class cls) {
        this.mUccHelper = cls;
    }

    public void setNavHelper(Class cls) {
        this.mNavHelper = cls;
    }

    public Class getNavHelper() {
        return this.mNavHelper;
    }

    public void setPermissionHelper(Class cls) {
        this.mPermissionHelper = cls;
    }

    public Class getABHelper() {
        return this.mABHelper;
    }

    public void setABHelper(Class cls) {
        this.mABHelper = cls;
    }

    public Class getScaleHelper() {
        return this.mScaleHelper;
    }

    public void setScaleHelper(Class cls) {
        this.mScaleHelper = cls;
    }

    public void setNeedHelp(boolean z) {
        this.needHelp = z;
    }

    public void setNeedRegister(boolean z) {
        this.needRegister = z;
    }

    public boolean needRegister() {
        BooleanOrangeResult booleanOrangeResultNeedRegister = DataProviderFactory.getOrangeConfig().needRegister();
        return booleanOrangeResultNeedRegister.orangeExist ? booleanOrangeResultNeedRegister.value : this.needRegister;
    }

    public boolean needHelp() {
        BooleanOrangeResult booleanOrangeResultNeedHelp = DataProviderFactory.getOrangeConfig().needHelp();
        return booleanOrangeResultNeedHelp.orangeExist ? booleanOrangeResultNeedHelp.value : this.needHelp;
    }

    public boolean needCountryModule() {
        return this.needCountryModule;
    }

    public void setNeedCountryModule(boolean z) {
        this.needCountryModule = z;
    }

    public boolean isNeedToolbar() {
        return this.needToolbar;
    }

    public boolean isNeedLoginToolbar() {
        return this.needLoginToolbar;
    }

    public void setNeedLoginToolbar(boolean z) {
        this.needLoginToolbar = z;
    }

    public void setNeedToolbar(boolean z) {
        this.needToolbar = z;
    }

    public boolean isNeedDarkStatusBarMode() {
        return this.needDarkStatusBarMode;
    }

    public void setNeedDarkStatusBarMode(boolean z) {
        this.needDarkStatusBarMode = z;
    }

    public void setDialogHelper(Class cls) {
        this.mDialogHelper = cls;
    }

    public Class getDialogHelper() {
        return this.mDialogHelper;
    }

    public static class AsoLoginFlow {
        private static AsoLoginCallback mAsoLoginCallback;

        public static void setAsoLoginCallback(AsoLoginCallback asoLoginCallback) {
            mAsoLoginCallback = asoLoginCallback;
        }

        public static AsoLoginCallback getAsoLoginCallback() {
            return mAsoLoginCallback;
        }
    }
}
