package com.kwad.sdk.crash.model.message;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.crash.utils.C15327i;
import com.kwad.sdk.crash.utils.C15328j;
import com.kwad.sdk.utils.C15548ac;
import java.io.Serializable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class ExceptionMessage implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = -5338556142957298914L;
    public long mCurrentTimeStamp;
    public int mPid;
    public int mTid;
    public long mUsageTimeMills;
    public String mCrashDetail = "Unknown";
    public String mMemoryInfo = "Unknown";
    public String mDiskInfo = "Unknown";
    public String mProcessName = "Unknown";
    public int mExceptionType = 0;
    public String mCrashType = getTypeCommon();
    public String mThreadName = "Unknown";
    public String mIsAppOnForeground = "Unknown";
    public String mLogUUID = "Unknown";
    public String mVirtualApp = "Unknown";
    public String mCustomMsg = "Unknown";
    public String mThreadOverflow = "Unknown";
    public String mFdOverflow = "Unknown";
    public String mTaskId = "Unknown";
    public String mErrorMessage = "";
    public String mVersionCode = "Unknown";
    public boolean mVersionConflict = false;
    public String mAppVersionBeforeLastUpload = "Unknown";
    public String mJNIError = "";
    public String mGCInfo = "";
    public String mLockInfo = "";
    public String mMonitorInfo = "";
    public String mSlowLooper = "";
    public String mSlowOperation = "";
    public String mBuildConfigInfo = "";
    public String mAbi = "Unknown";
    public String mDumpsys = "";
    public int mCrashSource = 0;

    public abstract String getTypePrefix();

    public final String getTypeCommon() {
        return getTypePrefix() + "COMMON";
    }

    public final String getTypeHeapOOM() {
        return getTypePrefix() + "HEAP_OOM";
    }

    public final String getTypeThreadOOM() {
        return getTypePrefix() + "THREAD_OOM";
    }

    public final String getTypeFdOOM() {
        return getTypePrefix() + "FD_OOM";
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public void parseJson(@Nullable JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.mCrashDetail = jSONObject.optString("mCrashDetail");
        this.mMemoryInfo = jSONObject.optString("mMemoryInfo");
        this.mDiskInfo = jSONObject.optString("mDiskInfo");
        this.mProcessName = jSONObject.optString("mProcessName");
        this.mCrashType = jSONObject.optString("mCrashType");
        this.mThreadName = jSONObject.optString("mThreadName");
        this.mIsAppOnForeground = jSONObject.optString("mIsAppOnForeground");
        this.mLogUUID = jSONObject.optString("mLogUUID");
        this.mVirtualApp = jSONObject.optString("mVirtualApp");
        this.mCustomMsg = jSONObject.optString("mCustomMsg");
        this.mThreadOverflow = jSONObject.optString("mThreadOverflow");
        this.mFdOverflow = jSONObject.optString("mFdOverflow");
        this.mTaskId = jSONObject.optString("mTaskId");
        this.mErrorMessage = jSONObject.optString("mErrorMessage");
        this.mCurrentTimeStamp = jSONObject.optLong("mCurrentTimeStamp");
        this.mUsageTimeMills = jSONObject.optLong("mUsageTimeMills");
        this.mPid = jSONObject.optInt("mPid");
        this.mTid = jSONObject.optInt("mTid");
        this.mVersionCode = jSONObject.optString("mVersionCode");
        this.mVersionConflict = jSONObject.optBoolean("mVersionConflict");
        this.mAppVersionBeforeLastUpload = jSONObject.optString("mAppVersionBeforeLastUpload");
        this.mJNIError = jSONObject.optString("mJNIError");
        this.mGCInfo = jSONObject.optString("mGCInfo");
        this.mLockInfo = jSONObject.optString("mLockInfo");
        this.mMonitorInfo = jSONObject.optString("mMonitorInfo");
        this.mSlowLooper = jSONObject.optString("mSlowLooper");
        this.mSlowOperation = jSONObject.optString("mSlowOperation");
        this.mBuildConfigInfo = jSONObject.optString("mBuildConfigInfo");
        this.mAbi = jSONObject.optString("mAbi");
        this.mDumpsys = jSONObject.optString("mDumpsys");
        this.mCrashSource = jSONObject.optInt("mCrashSource");
    }

    private void setIsForeground() {
        try {
            C14962b.m68046LW();
            this.mIsAppOnForeground = C14962b.isAppOnForeground() ? "Foreground" : "Background";
        } catch (Exception unused) {
        }
    }

    @Override // com.kwad.sdk.core.InterfaceC14555b
    public JSONObject toJson() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, "mCrashDetail", this.mCrashDetail);
        C15548ac.putValue(jSONObject, "mMemoryInfo", this.mMemoryInfo);
        C15548ac.putValue(jSONObject, "mDiskInfo", this.mDiskInfo);
        C15548ac.putValue(jSONObject, "mProcessName", this.mProcessName);
        C15548ac.putValue(jSONObject, "mCrashType", this.mCrashType);
        C15548ac.putValue(jSONObject, "mThreadName", this.mThreadName);
        setIsForeground();
        C15548ac.putValue(jSONObject, "mIsAppOnForeground", this.mIsAppOnForeground);
        C15548ac.putValue(jSONObject, "mLogUUID", this.mLogUUID);
        C15548ac.putValue(jSONObject, "mVirtualApp", this.mVirtualApp);
        C15548ac.putValue(jSONObject, "mCustomMsg", this.mCustomMsg);
        C15548ac.putValue(jSONObject, "mThreadOverflow", this.mThreadOverflow);
        C15548ac.putValue(jSONObject, "mFdOverflow", this.mFdOverflow);
        C15548ac.putValue(jSONObject, "mTaskId", this.mTaskId);
        C15548ac.putValue(jSONObject, "mErrorMessage", this.mErrorMessage);
        C15548ac.putValue(jSONObject, "mCurrentTimeStamp", this.mCurrentTimeStamp);
        C15548ac.putValue(jSONObject, "mUsageTimeMills", this.mUsageTimeMills);
        C15548ac.putValue(jSONObject, "mPid", this.mPid);
        C15548ac.putValue(jSONObject, "mTid", this.mTid);
        C15548ac.putValue(jSONObject, "mVersionCode", this.mVersionCode);
        C15548ac.putValue(jSONObject, "mVersionConflict", this.mVersionConflict);
        C15548ac.putValue(jSONObject, "mAppVersionBeforeLastUpload", this.mAppVersionBeforeLastUpload);
        C15548ac.putValue(jSONObject, "mJNIError", this.mJNIError);
        C15548ac.putValue(jSONObject, "mGCInfo", this.mGCInfo);
        C15548ac.putValue(jSONObject, "mLockInfo", this.mLockInfo);
        C15548ac.putValue(jSONObject, "mMonitorInfo", this.mMonitorInfo);
        C15548ac.putValue(jSONObject, "mSlowLooper", this.mSlowLooper);
        C15548ac.putValue(jSONObject, "mSlowOperation", this.mSlowOperation);
        C15548ac.putValue(jSONObject, "mBuildConfigInfo", this.mBuildConfigInfo);
        C15548ac.putValue(jSONObject, "mAbi", this.mAbi);
        C15548ac.putValue(jSONObject, "mDumpsys", this.mDumpsys);
        C15548ac.putValue(jSONObject, "mCrashSource", this.mCrashSource);
        return jSONObject;
    }

    public String getThreadName() {
        return this.mThreadName;
    }

    public void setThreadName(String str) {
        this.mThreadName = str;
    }

    public int getTid() {
        return this.mTid;
    }

    public void setTid(int i) {
        this.mTid = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        try {
            sb.append("异常状态汇总:\nUUID: ");
            sb.append(this.mLogUUID);
            sb.append("\nCPU架构: ");
            sb.append(this.mAbi);
            sb.append("\n异常进程: ");
            sb.append(this.mProcessName);
            sb.append(" (");
            sb.append(this.mPid);
            sb.append(")\n");
            sb.append("异常线程: ");
            sb.append(this.mThreadName);
            sb.append(" (");
            sb.append(this.mTid);
            sb.append(")\n");
            sb.append("异常类型: ");
            sb.append(this.mCrashType);
            sb.append("\n应用多开环境: ");
            sb.append(this.mVirtualApp);
            sb.append("\nTaskId: ");
            sb.append(this.mTaskId);
            sb.append("\nmTid: ");
            sb.append(this.mTid);
            sb.append("\n自定义信息: ");
            sb.append(this.mCustomMsg);
            sb.append("\n前后台状态: ");
            sb.append(this.mIsAppOnForeground);
            sb.append("\n异常发生时间: ");
            sb.append(C15327i.m69888aT(this.mCurrentTimeStamp));
            sb.append("\n版本号: ");
            sb.append(this.mVersionCode);
            sb.append("\n升级前版本号: ");
            sb.append(this.mAppVersionBeforeLastUpload);
            sb.append("\n使用时长: ");
            sb.append(C15328j.m69889aU(this.mUsageTimeMills));
            sb.append("\n异常详情: \n");
            if (this instanceof JavaExceptionMessage) {
                sb.append(this.mCrashDetail.replace("##", "\n\t").replace("#", "\n"));
            } else {
                sb.append(this.mCrashDetail);
            }
            sb.append("\n磁盘详情: \n");
            sb.append(this.mDiskInfo);
            sb.append("\n");
            if (!TextUtils.isEmpty(this.mErrorMessage)) {
                sb.append("异常上报Debug: \n");
                sb.append(this.mErrorMessage);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mBuildConfigInfo)) {
                sb.append("BuildConfig信息: \n");
                sb.append(this.mBuildConfigInfo);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mJNIError)) {
                sb.append("JNI异常: \n");
                sb.append(this.mJNIError);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mGCInfo)) {
                sb.append("GC耗时: \n");
                sb.append(this.mGCInfo);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mLockInfo)) {
                sb.append("锁耗时(dvm_lock_sample): \n");
                sb.append(this.mLockInfo);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mMonitorInfo)) {
                sb.append("锁耗时(monitor): \n");
                sb.append(this.mMonitorInfo);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mSlowLooper)) {
                sb.append("Looper耗时: \n");
                sb.append(this.mSlowLooper);
                sb.append("\n");
            }
            if (!TextUtils.isEmpty(this.mSlowOperation)) {
                sb.append("AMS调度耗时: \n");
                sb.append(this.mSlowOperation);
                sb.append("\n");
            }
            sb.append("内存详情: \n");
            sb.append(this.mMemoryInfo);
            sb.append("\n");
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
        return sb.substring(0);
    }

    public String getReportMsg() {
        return "UUID=" + this.mLogUUID + ",crashTime=" + C15327i.m69888aT(this.mCurrentTimeStamp) + ",customMsg=" + this.mCustomMsg;
    }

    public static final String getSdkVersionNameSuffix(int i) {
        if (i == 1) {
            return "-ad";
        }
        if (i == 2) {
            return "-ct";
        }
        if (i == 3) {
            return "-ec";
        }
        if (i == 4) {
            return "-pct";
        }
        if (i != 5) {
            return "";
        }
        return "-car";
    }

    public static final String getSdkCrashVersionName(String str, int i) {
        return str + "-" + i;
    }
}
