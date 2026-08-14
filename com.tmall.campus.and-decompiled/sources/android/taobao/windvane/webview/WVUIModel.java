package android.taobao.windvane.webview;

import android.app.Activity;
import android.content.Context;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.view.AbstractNaviBar;
import android.taobao.windvane.view.WebErrorView;
import android.taobao.windvane.view.WebWaitingView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class WVUIModel {
    public static final String TAG = "WVUIModel";
    public LinearLayout errorLayout;
    public Context mContext;
    public View mView;
    public View loadingView = null;
    public View errorView = null;
    public AbstractNaviBar naviBar = null;
    public TextView mWarningView = null;
    public boolean showLoading = false;
    public boolean cancelNoti = true;
    public AtomicBoolean isError = new AtomicBoolean(false);
    public boolean errorShow = false;

    public WVUIModel(Context context, View view) {
        this.mContext = context;
        this.mView = view;
        this.errorLayout = new LinearLayout(context);
    }

    public boolean isShowLoading() {
        return this.showLoading;
    }

    public void showLoadingView() {
        if (!(this.mContext instanceof Activity)) {
            TaoLog.m19e(TAG, "context can not be application");
            return;
        }
        if (this.loadingView == null) {
            WebWaitingView webWaitingView = new WebWaitingView(this.mContext);
            this.loadingView = webWaitingView;
            setLoadingView(webWaitingView);
        }
        this.loadingView.bringToFront();
        if (this.loadingView.getVisibility() != 0) {
            this.loadingView.setVisibility(0);
        }
    }

    public void hideLoadingView() {
        View view = this.loadingView;
        if (view == null || view.getVisibility() == 8) {
            return;
        }
        this.loadingView.setVisibility(8);
    }

    public void setLoadingView(View view) {
        if (view != null) {
            this.loadingView = view;
            view.setVisibility(8);
            ViewParent parent = this.loadingView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this.loadingView);
            }
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams.addRule(14, 1);
            ViewParent parent2 = this.mView.getParent();
            if (parent2 != null) {
                try {
                    ((ViewGroup) parent2).addView(this.loadingView, layoutParams);
                } catch (Exception unused) {
                    ViewParent parent3 = parent2.getParent();
                    if (parent3 != null) {
                        ((ViewGroup) parent3).addView(this.loadingView, layoutParams);
                    }
                }
            }
        }
    }

    public void loadErrorPage() {
        if (!(this.mContext instanceof Activity)) {
            TaoLog.m19e(TAG, "context can not be application");
            return;
        }
        if (this.errorView == null) {
            WebErrorView webErrorView = new WebErrorView(this.mContext);
            this.errorView = webErrorView;
            setErrorView(webErrorView);
        }
        this.errorLayout.bringToFront();
        if (this.errorLayout.getVisibility() != 0) {
            this.errorLayout.setVisibility(0);
            this.errorShow = true;
        }
    }

    public void hideErrorPage() {
        LinearLayout linearLayout = this.errorLayout;
        if (linearLayout == null || linearLayout.getVisibility() == 8) {
            return;
        }
        this.errorLayout.setVisibility(8);
        this.errorShow = false;
    }

    public boolean isErrorShow() {
        return this.errorShow;
    }

    public void setErrorView(View view) {
        if (view == null || !this.isError.compareAndSet(false, true)) {
            return;
        }
        this.errorView = view;
        this.errorLayout.setVisibility(8);
        ViewParent parent = this.errorView.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(this.errorView);
        }
        ViewGroup.LayoutParams layoutParams = this.mView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        }
        if (layoutParams instanceof RelativeLayout.LayoutParams) {
            ((RelativeLayout.LayoutParams) layoutParams).addRule(14, 1);
        }
        this.errorLayout.addView(this.errorView, layoutParams);
        this.errorLayout.setBackgroundColor(-1);
        this.errorLayout.setAlpha(1.0f);
        ViewParent parent2 = this.mView.getParent();
        if (parent2 != null) {
            try {
                if (this.errorLayout.getParent() == null) {
                    ((ViewGroup) parent2).addView(this.errorLayout, layoutParams);
                }
                this.isError.set(false);
            } catch (Exception unused) {
                ViewParent parent3 = parent2.getParent();
                if (parent3 != null && this.errorLayout.getParent() == null) {
                    ((ViewGroup) parent3).addView(this.errorLayout, layoutParams);
                }
                this.isError.set(false);
            }
        }
    }

    public void resetNaviBar() {
        AbstractNaviBar abstractNaviBar = this.naviBar;
        if (abstractNaviBar != null) {
            abstractNaviBar.resetState();
        }
    }

    public void switchNaviBar(int i) {
        AbstractNaviBar abstractNaviBar = this.naviBar;
        if (abstractNaviBar == null || i != 1) {
            return;
        }
        abstractNaviBar.startLoading();
    }
}
