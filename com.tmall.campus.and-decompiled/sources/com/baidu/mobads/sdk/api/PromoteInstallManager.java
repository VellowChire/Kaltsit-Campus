package com.baidu.mobads.sdk.api;

import android.content.Context;
import com.baidu.mobads.sdk.internal.C5710aq;

/* JADX INFO: loaded from: classes2.dex */
public class PromoteInstallManager {
    private PromoteInstallListener promoteInstallListener;
    private C5710aq promoteInstallProd;

    public interface PromoteInstallListener {
        void onFail(String str);

        void onSuccess();
    }

    public PromoteInstallManager(Context context, PromoteInstallListener promoteInstallListener) {
        this.promoteInstallListener = promoteInstallListener;
        if (context != null) {
            this.promoteInstallProd = C5710aq.m18020a(context, promoteInstallListener);
        } else if (promoteInstallListener != null) {
            promoteInstallListener.onFail("context为空 初始化失败");
        }
    }

    public boolean hasPromoteInstallApp() {
        C5710aq c5710aq = this.promoteInstallProd;
        if (c5710aq != null && c5710aq.m18027b()) {
            return this.promoteInstallProd.m18026a();
        }
        PromoteInstallListener promoteInstallListener = this.promoteInstallListener;
        if (promoteInstallListener == null) {
            return false;
        }
        promoteInstallListener.onFail("功能暂不可用，请联系商务同学");
        return false;
    }

    public void showPromoteInstallDialog() {
        C5710aq c5710aq = this.promoteInstallProd;
        if (c5710aq != null && c5710aq.m18027b() && this.promoteInstallProd.m18028c() == 0) {
            this.promoteInstallProd.m18024a(true);
            return;
        }
        PromoteInstallListener promoteInstallListener = this.promoteInstallListener;
        if (promoteInstallListener != null) {
            promoteInstallListener.onFail("功能暂不可用，请联系商务同学");
        }
    }

    public IPromoteInstallAdInfo getPromoteInstallAdInfo() {
        C5710aq c5710aq = this.promoteInstallProd;
        if (c5710aq != null && c5710aq.m18027b() && this.promoteInstallProd.m18028c() == 1) {
            return this.promoteInstallProd.m18024a(false);
        }
        PromoteInstallListener promoteInstallListener = this.promoteInstallListener;
        if (promoteInstallListener != null) {
            promoteInstallListener.onFail("功能暂不可用，请联系商务同学");
        }
        return null;
    }
}
