package com.taobao.android.nav;

import android.content.Context;
import android.os.Bundle;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.tao.log.TLog;

/* JADX INFO: loaded from: classes6.dex */
public class NavContext {
    private static final String TAG = "NavContext";
    private boolean mAllowLeaving;
    private String mClassName;
    private Context mContext;
    private boolean mDisableTransition;
    private boolean mDisallowLoopback;
    private String mPackageName;
    private boolean mSkipPreProcess;
    private boolean mSkipFollowProcessors = false;
    private boolean mSkipJump = false;
    private boolean mSkipAllProcessors = false;
    private int mRequestCode = -1;
    private Bundle mOptions = null;

    public NavContext(Context context) {
        this.mContext = context;
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean isSkipFollowProcessors() {
        return this.mSkipFollowProcessors;
    }

    public void setSkipFollowProcessors(boolean z, String str) {
        TLog.loge(TAG, "setSkipFollowProcessors By: " + str);
        this.mSkipFollowProcessors = z;
    }

    public boolean isSkipJump() {
        return this.mSkipJump;
    }

    public void setSkipJump(boolean z, String str) {
        TLog.loge(TAG, "setSkipJump By: " + str);
        this.mSkipJump = z;
    }

    public boolean isSkipAllProcessors() {
        return this.mSkipAllProcessors;
    }

    public void setSkipAllProcessors(boolean z) {
        this.mSkipAllProcessors = z;
    }

    public Bundle getOptions() {
        return this.mOptions;
    }

    public void setOptions(Bundle bundle) {
        this.mOptions = bundle;
    }

    public int getRequestCode() {
        return this.mRequestCode;
    }

    public void setRequestCode(int i) {
        this.mRequestCode = i;
    }

    public boolean isAllowLeaving() {
        return this.mAllowLeaving;
    }

    public void setAllowLeaving(boolean z) {
        this.mAllowLeaving = z;
    }

    public boolean isDisallowLoopback() {
        return this.mDisallowLoopback;
    }

    public void setDisallowLoopback(boolean z) {
        this.mDisallowLoopback = z;
    }

    public boolean isDisableTransition() {
        return this.mDisableTransition;
    }

    public void setDisableTransition(boolean z) {
        this.mDisableTransition = z;
    }

    public boolean isSkipPreProcess() {
        return this.mSkipPreProcess;
    }

    public void setSkipPreProcess(boolean z) {
        this.mSkipPreProcess = z;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public String getClassName() {
        return this.mClassName;
    }

    public void setClassName(String str) {
        this.mClassName = str;
    }

    public String toString() {
        return "NavContext{mContext=" + this.mContext + ", mSkipFollowProcessors=" + this.mSkipFollowProcessors + ", mSkipJump=" + this.mSkipJump + ", mSkipAllProcessors=" + this.mSkipAllProcessors + ", mOptions=" + this.mOptions + ", mRequestCode=" + this.mRequestCode + ", mAllowLeaving=" + this.mAllowLeaving + ", mDisallowLoopback=" + this.mDisallowLoopback + ", mDisableTransition=" + this.mDisableTransition + ", mSkipPreProcess=" + this.mSkipPreProcess + ", mPackageName='" + this.mPackageName + DinamicTokenizer.TokenSQ + ", mClassName='" + this.mClassName + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
