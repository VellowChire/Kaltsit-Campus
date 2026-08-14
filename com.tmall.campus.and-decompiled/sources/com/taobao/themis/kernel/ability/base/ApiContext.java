package com.taobao.themis.kernel.ability.base;

import android.app.Activity;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.page.ITMSPage;

/* JADX INFO: loaded from: classes7.dex */
public class ApiContext {
    public Activity mActivity;
    public TMSInstance mInvokeInstance;
    public ITMSPage mInvokePage;
    public Source mSource;
    public String mTraceId;
    public boolean needPermission;
    public boolean needSync;

    public enum Source {
        INSTANCE,
        PLUGIN,
        FRAMEWORK
    }

    public ApiContext(Builder builder) {
        this.mActivity = builder.activity;
        this.mSource = builder.source;
        ITMSPage iTMSPage = builder.invokePage;
        this.mInvokePage = iTMSPage;
        if (iTMSPage != null) {
            this.mInvokeInstance = iTMSPage.getInstance();
        } else {
            this.mInvokeInstance = builder.invokeInstance;
        }
        this.needPermission = builder.needPermission;
        this.mTraceId = builder.traceId;
        this.needSync = builder.needSync;
    }

    public Activity getActivity() {
        return this.mActivity;
    }

    public static class Builder {
        public Activity activity;
        public TMSInstance invokeInstance;
        public ITMSPage invokePage;
        public boolean needPermission = true;
        public boolean needSync = false;
        public Source source;
        public String traceId;

        public Builder setActivity(Activity activity) {
            this.activity = activity;
            return this;
        }

        public Builder setSource(Source source) {
            this.source = source;
            return this;
        }

        public Builder setInvokePage(ITMSPage iTMSPage) {
            this.invokePage = iTMSPage;
            return this;
        }

        public Builder setNeedPermission(boolean z) {
            this.needPermission = z;
            return this;
        }

        public Builder setNeedSync(boolean z) {
            this.needSync = z;
            return this;
        }

        public Builder setTraceId(String str) {
            this.traceId = str;
            return this;
        }

        public ApiContext build() {
            return new ApiContext(this);
        }
    }
}
