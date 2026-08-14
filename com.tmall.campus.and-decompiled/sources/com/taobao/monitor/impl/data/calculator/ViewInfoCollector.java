package com.taobao.monitor.impl.data.calculator;

import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.DrawableWrapper;
import android.graphics.drawable.NinePatchDrawable;
import android.graphics.drawable.PictureDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.taobao.monitor.impl.data.DefaultWebView;
import com.taobao.monitor.impl.data.ViewUtils;
import com.taobao.monitor.impl.data.WebViewProxy;
import com.taobao.monitor.procedure.ViewToken;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class ViewInfoCollector {
    public final View container;
    public final HashSet<Drawable> drawableCache = new HashSet<>();
    public boolean editFocus = false;
    public View rootView;

    public ViewInfoCollector(View view, View view2) {
        this.container = view;
        this.rootView = view2;
    }

    public boolean isEditFocus() {
        return this.editFocus;
    }

    public View getRootView() {
        return this.rootView;
    }

    public void collectAssorted(List<ViewInfo> list, List<ViewInfo> list2) {
        this.drawableCache.clear();
        this.editFocus = false;
        getAssortedView(this.container, this.rootView, list, list2);
    }

    public void releaseRes() {
        this.drawableCache.clear();
    }

    public final void getAssortedView(View view, View view2, List<ViewInfo> list, List<ViewInfo> list2) {
        if (checkBasicViewInfo(view, view2)) {
            if (isPageRootViewChange(view, view2)) {
                this.rootView = view;
                return;
            }
            Object tag = view.getTag(ViewToken.APM_VIEW_TOKEN);
            if (tag instanceof String) {
                if ("ignore_view".equals(tag)) {
                    return;
                }
                if ("valid_view".equals(tag)) {
                    safeAdd(list, ViewInfo.obtainWithCheck(view, view2));
                    return;
                } else if ("invalid_view".equals(tag)) {
                    safeAdd(list2, ViewInfo.obtainWithCheck(view, view2));
                    return;
                }
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (isWebView(viewGroup) && isWebViewLoadFinish(viewGroup)) {
                    safeAdd(list, ViewInfo.obtainWithCheck(view, view2));
                    return;
                }
                for (View view3 : ViewUtils.getChildren(viewGroup)) {
                    if (view3 == null) {
                        return;
                    }
                    getAssortedView(view3, view2, list, list2);
                }
                return;
            }
            boolean[] zArr = new boolean[1];
            if (isViewLoadFinish(view, false, this.drawableCache, zArr)) {
                safeAdd(list, ViewInfo.obtainWithCheck(view, view2));
            }
            this.editFocus = zArr[0];
        }
    }

    public static boolean checkBasicViewInfo(View view, View view2) {
        return ViewUtils.isInVisibleArea(view, view2) && view.getVisibility() == 0;
    }

    public static boolean isPageRootViewChange(View view, View view2) {
        return Boolean.TRUE.equals(view.getTag(ViewToken.APM_PAGE_ROOT_VIEW)) && view2 != view;
    }

    public static boolean isWebView(ViewGroup viewGroup) {
        return (viewGroup instanceof WebView) || WebViewProxy.INSTANCE.isWebView(viewGroup);
    }

    public static boolean isWebViewLoadFinish(ViewGroup viewGroup) {
        if (viewGroup instanceof WebView) {
            return DefaultWebView.INSTANCE.webViewProgress((WebView) viewGroup) == 100;
        }
        WebViewProxy webViewProxy = WebViewProxy.INSTANCE;
        return webViewProxy.isWebView(viewGroup) && webViewProxy.webViewProgress(viewGroup) == 100;
    }

    public static boolean isViewLoadFinish(View view, boolean z, HashSet<Drawable> hashSet, boolean[] zArr) {
        if (zArr == null) {
            zArr = new boolean[1];
        }
        if (view instanceof ImageView) {
            Drawable drawable = ((ImageView) view).getDrawable();
            if (drawable instanceof DrawableWrapper) {
                drawable = ((DrawableWrapper) drawable).getDrawable();
            }
            if (isValidDrawable(drawable) && !hashSet.contains(drawable)) {
                hashSet.add(drawable);
                return true;
            }
            Drawable background = view.getBackground();
            if (!z && (background instanceof DrawableWrapper)) {
                background = ((DrawableWrapper) background).getDrawable();
            }
            if (!isValidDrawable(background) || hashSet.contains(background)) {
                return false;
            }
            hashSet.add(background);
            return true;
        }
        if (view instanceof TextView) {
            if (view instanceof EditText) {
                zArr[0] = view.isFocusable();
                return true;
            }
            if (z || !(view instanceof Button)) {
                return !TextUtils.isEmpty(((TextView) view).getText().toString());
            }
            return true;
        }
        if (z || !"com.taobao.android.dinamicx.view.DXNativeFastText".equals(view.getClass().getName())) {
            return z;
        }
        return true;
    }

    public static boolean isValidDrawable(Drawable drawable) {
        return (drawable instanceof BitmapDrawable) || (drawable instanceof NinePatchDrawable) || (drawable instanceof AnimationDrawable) || (drawable instanceof ShapeDrawable) || (drawable instanceof PictureDrawable);
    }

    public final void safeAdd(List<ViewInfo> list, ViewInfo viewInfo) {
        if (list != null) {
            list.add(viewInfo);
        }
    }
}
