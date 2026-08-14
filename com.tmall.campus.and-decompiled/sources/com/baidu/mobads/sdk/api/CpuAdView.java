package com.baidu.mobads.sdk.api;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import com.baidu.mobads.sdk.internal.C5774ct;
import com.baidu.mobads.sdk.internal.C5775cu;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class CpuAdView extends RelativeLayout {
    private C5775cu mAdProd;

    public interface CpuAdViewInternalStatusListener {
        void loadDataError(String str);

        void onAdClick();

        void onAdImpression(String str);

        void onContentClick();

        void onContentImpression(String str);

        void onExitLp();

        void onLpContentStatus(Map<String, Object> map);
    }

    public CpuAdView(Context context) {
        super(context);
    }

    public CpuAdView(Context context, String str, int i, CPUWebAdRequestParam cPUWebAdRequestParam) {
        super(context);
        C5774ct c5774ct = new C5774ct(context);
        this.mAdProd = new C5775cu(context, c5774ct, str, i, cPUWebAdRequestParam);
        addView(c5774ct, new ViewGroup.LayoutParams(-1, -1));
    }

    public CpuAdView(Context context, String str, int i, CPUWebAdRequestParam cPUWebAdRequestParam, CpuAdViewInternalStatusListener cpuAdViewInternalStatusListener) {
        super(context);
        C5774ct c5774ct = new C5774ct(context);
        C5775cu c5775cu = new C5775cu(context, c5774ct, str, i, cPUWebAdRequestParam);
        this.mAdProd = c5775cu;
        c5775cu.m18446a(cpuAdViewInternalStatusListener);
        addView(c5774ct, new ViewGroup.LayoutParams(-1, -1));
    }

    public void onResume() {
        View viewMo18232w = this.mAdProd.mo18232w();
        if (viewMo18232w instanceof WebView) {
            ((WebView) viewMo18232w).onResume();
        }
    }

    public void onPause() {
        View viewMo18232w = this.mAdProd.mo18232w();
        if (viewMo18232w instanceof WebView) {
            ((WebView) viewMo18232w).onPause();
        }
    }

    public void onDestroy() {
        View viewMo18232w = this.mAdProd.mo18232w();
        if (viewMo18232w instanceof WebView) {
            ((WebView) viewMo18232w).destroy();
        }
    }

    public boolean onKeyBackDown(int i, KeyEvent keyEvent) {
        if (i != 4 || !canGoBack()) {
            return false;
        }
        goBack();
        return true;
    }

    public boolean canGoBack() {
        try {
            WebView webView = (WebView) this.mAdProd.mo18232w();
            if (webView != null) {
                return webView.canGoBack();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void goBack() {
        try {
            WebView webView = (WebView) this.mAdProd.mo18232w();
            if (webView != null) {
                webView.goBack();
            }
        } catch (Throwable unused) {
        }
    }

    public void requestData() {
        C5775cu c5775cu = this.mAdProd;
        if (c5775cu != null) {
            c5775cu.mo17923a();
        }
    }
}
