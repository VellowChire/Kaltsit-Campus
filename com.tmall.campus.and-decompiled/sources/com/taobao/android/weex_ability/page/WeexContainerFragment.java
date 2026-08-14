package com.taobao.android.weex_ability.page;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceListener;
import com.taobao.android.weex.WeexInstanceMode;
import com.taobao.android.weex.WeexRenderType;
import com.taobao.android.weex.config.IWeexComputeScreenAdapter;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.config.WeexUnicornConfig;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex_ability.C20363R;
import com.taobao.android.weex_ability.p1468xr.XRInitializer;
import com.taobao.android.weex_framework.listeners.IWeexGestureEventListener;
import com.taobao.android.weex_framework.listeners.IWeexReportInfoListener;
import com.taobao.android.weex_framework.listeners.IWeexScrollListener;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import com.taobao.android.weex_framework.util.MUSLog;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WeexContainerFragment extends Fragment implements WeexInstanceListener {
    public static final String KEY_BUNDLE_URL = "bundleUrl";
    public static final String KEY_CONFIG = "config";
    public static final String KEY_INIT_DATA = "initData";
    public static final String KEY_OPTIONS = "options";
    public static final String KEY_WLM_URL = "wlmUrl";
    public static final String MUS_NAVIGATION_ADAPTER = "ali_ms_navigation";
    public static final String TLOG_MODULE = "Weex/WeexFragment/";
    private boolean downgrade;
    private IWeexComputeScreenAdapter mComputeScreenAdapter;
    private IWeexGestureEventListener mGestureEventListener;
    private boolean mIsPresetViewSize = false;
    private View.OnLayoutChangeListener mLayoutChangeListener;
    private OnDowngradeListener mOnDowngradeListener;
    private IWeexScrollListener mOverscrollListener;
    protected FrameLayout mRenderContainer;
    private int mRenderViewHeight;
    private int mRenderViewWidth;
    private IWeexReportInfoListener mReportInfoListener;
    protected FrameLayout mRootContainer;
    private ISplashView mSplashView;
    private boolean mViewCreated;
    public WeexInstance mWeexInstance;
    private WeexInstanceListener mWeexInstanceListener;
    private XRInitializer mXRInitializer;

    @Nullable
    protected Object navigationAdapter;

    public interface OnDowngradeListener {
        void onDowngrade();
    }

    public static class XRStatusCallback implements XRInitializer.OnFetchBundleListener {
        private final WeakReference<WeexContainerFragment> mHost;
        private final JSONObject mInitData;

        public XRStatusCallback(@NonNull WeexContainerFragment weexContainerFragment, JSONObject jSONObject) {
            this.mHost = new WeakReference<>(weexContainerFragment);
            this.mInitData = jSONObject;
        }

        @Override // com.taobao.android.weex_ability.xr.XRInitializer.OnFetchBundleListener
        public void onFetchSuccess() {
            WeexContainerFragment weexContainerFragment = this.mHost.get();
            if (weexContainerFragment != null) {
                weexContainerFragment.doInit(weexContainerFragment.getContext(), this.mInitData);
            }
        }

        @Override // com.taobao.android.weex_ability.xr.XRInitializer.OnFetchBundleListener
        public void onFetchFailed() {
            WeexInstance weexInstance;
            WeexContainerFragment weexContainerFragment = this.mHost.get();
            if (weexContainerFragment == null || (weexInstance = weexContainerFragment.mWeexInstance) == null) {
                return;
            }
            weexContainerFragment.onRenderFailed(weexInstance, false, WeexErrorType.ERR_RENDER, "XR initialize failed");
        }
    }

    public static WeexContainerFragment newInstance(String str, String str2, @Nullable Map<String, String> map, @Nullable JSONObject jSONObject, @Nullable Map<String, String> map2) {
        Bundle bundle = new Bundle();
        bundle.putString(KEY_WLM_URL, str);
        bundle.putString("bundleUrl", str2);
        if (jSONObject != null) {
            bundle.putSerializable(KEY_INIT_DATA, jSONObject);
        }
        if (map2 != null) {
            bundle.putString(KEY_OPTIONS, JSON.toJSONString(map2));
        }
        if (map != null) {
            bundle.putString(KEY_CONFIG, JSON.toJSONString(map));
        }
        WeexContainerFragment weexContainerFragment = new WeexContainerFragment();
        weexContainerFragment.setArguments(bundle);
        return weexContainerFragment;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.mViewCreated) {
            return this.mRootContainer;
        }
        this.mViewCreated = true;
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(C20363R.layout.fragment_mus_page, viewGroup, false);
        this.mRootContainer = frameLayout;
        this.mRenderContainer = (FrameLayout) frameLayout.findViewById(C20363R.id.render_container);
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.taobao.android.weex_ability.page.WeexContainerFragment.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (WeexContainerFragment.this.mRenderViewWidth == 0 || WeexContainerFragment.this.mRenderViewHeight == 0) {
                    WeexContainerFragment.this.mRenderViewWidth = i3 - i;
                    WeexContainerFragment.this.mRenderViewHeight = i4 - i2;
                    WeexContainerFragment.this.presetViewSize();
                }
                WeexContainerFragment weexContainerFragment = WeexContainerFragment.this;
                weexContainerFragment.mRenderContainer.removeOnLayoutChangeListener(weexContainerFragment.mLayoutChangeListener);
            }
        };
        this.mLayoutChangeListener = onLayoutChangeListener;
        this.mRenderContainer.addOnLayoutChangeListener(onLayoutChangeListener);
        doInit(layoutInflater.getContext(), null);
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doInit(Context context, JSONObject jSONObject) {
        String queryParameter;
        String string;
        String queryParameter2;
        String queryParameter3;
        String queryParameter4;
        JSONObject object;
        Bundle arguments = getArguments();
        if (arguments == null || this.mRenderContainer == null || this.downgrade || TextUtils.isEmpty(arguments.getString(KEY_WLM_URL))) {
            return;
        }
        String string2 = arguments.getString("bundleUrl");
        queryParameter = "mus";
        string = "surface";
        if (!TextUtils.isEmpty(string2)) {
            Uri uri = Uri.parse(string2);
            if (uri.isHierarchical()) {
                queryParameter2 = uri.getQueryParameter("renderType") != null ? uri.getQueryParameter("renderType") : "2";
                string = uri.getQueryParameter("renderMode") != null ? uri.getQueryParameter("renderMode") : "surface";
                queryParameter = uri.getQueryParameter("weex_mode") != null ? uri.getQueryParameter("weex_mode") : "mus";
                queryParameter4 = uri.getQueryParameter("wx_opaque");
                queryParameter3 = uri.getQueryParameter("is_loading") != null ? uri.getQueryParameter("is_loading") : "1";
            } else {
                queryParameter2 = "2";
                queryParameter3 = "1";
                queryParameter4 = queryParameter3;
            }
        }
        String string3 = arguments.getString(KEY_CONFIG);
        if (!TextUtils.isEmpty(string3)) {
            try {
                string = JSON.parseObject(string3).getString("renderMode");
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
        WeexInstanceConfig weexInstanceConfig = new WeexInstanceConfig();
        weexInstanceConfig.setComputeScreenAdapter(this.mComputeScreenAdapter);
        WeexRenderType weexRenderType = WeexRenderType.NONE;
        if ("2".equals(queryParameter2)) {
            weexRenderType = WeexRenderType.UNICORN;
        } else if ("1".equals(queryParameter2)) {
            weexRenderType = WeexRenderType.UIKIT;
        }
        WeexInstanceMode weexInstanceMode = WeexInstanceMode.DOM;
        if (WXDomModule.NAME.equals(queryParameter)) {
            weexRenderType = WeexRenderType.UNICORN;
        } else if ("xr".equals(queryParameter)) {
            XRInitializer xRInitializer = this.mXRInitializer;
            if (xRInitializer == null) {
                XRInitializer xRInitializer2 = new XRInitializer();
                this.mXRInitializer = xRInitializer2;
                xRInitializer2.loadWith3DSpaceActivity(getContext().getApplicationContext(), new XRStatusCallback(this, jSONObject));
                return;
            } else if (!xRInitializer.isAppOSInited()) {
                this.mXRInitializer.loadWith3DSpaceActivity(getContext().getApplicationContext(), new XRStatusCallback(this, jSONObject));
                return;
            } else {
                weexInstanceMode = WeexInstanceMode.XR;
                weexRenderType = WeexRenderType.UNICORN;
            }
        }
        WeexRenderType weexRenderType2 = weexRenderType;
        WeexInstanceMode weexInstanceMode2 = weexInstanceMode;
        WeexUnicornConfig weexUnicornConfig = new WeexUnicornConfig();
        if ("0".equals(queryParameter4)) {
            weexUnicornConfig.setTransparent(true);
        }
        weexUnicornConfig.setSplashView(provideSplashScreen("1".equals(queryParameter3)));
        if ("texture".equals(string)) {
            weexUnicornConfig.setRenderMode(WeexUnicornConfig.RenderMode.texture);
        }
        weexInstanceConfig.setUnicornConfig(weexUnicornConfig);
        String string4 = arguments.getString(KEY_OPTIONS);
        if (string4 != null) {
            try {
                object = JSON.parseObject(string4);
            } catch (Exception e2) {
                MUSLog.m78528e(e2);
                object = null;
            }
        } else {
            object = null;
        }
        WeexInstance weexInstanceCreateInstance = WeexFactory.createInstance(getContext(), string2, weexInstanceMode2, weexRenderType2, object, weexInstanceConfig);
        if (jSONObject == null) {
            Serializable serializable = arguments.getSerializable(KEY_INIT_DATA);
            if (serializable instanceof JSONObject) {
                jSONObject = (JSONObject) serializable;
            } else if (serializable != null && (serializable instanceof Map)) {
                jSONObject = new JSONObject((Map<String, Object>) serializable);
            }
        }
        if (this.mOverscrollListener != null && weexInstanceCreateInstance.getExtend(WeexInstanceUnicornExt.class) != null) {
            ((WeexInstanceUnicornExt) weexInstanceCreateInstance.getExtend(WeexInstanceUnicornExt.class)).setWeexScrollListener(this.mOverscrollListener);
        }
        if (this.mGestureEventListener != null && weexInstanceCreateInstance.getExtend(WeexInstanceUnicornExt.class) != null) {
            ((WeexInstanceUnicornExt) weexInstanceCreateInstance.getExtend(WeexInstanceUnicornExt.class)).setGestureEventListener(this.mGestureEventListener);
        }
        weexInstanceCreateInstance.getRootView().setFitsSystemWindows(false);
        this.mRenderContainer.addView(weexInstanceCreateInstance.getRootView(), new ViewGroup.LayoutParams(-1, -1));
        weexInstanceCreateInstance.initWithURL(string2);
        weexInstanceCreateInstance.render(WeexFactory.value().ofObject(jSONObject));
        if (this.mReportInfoListener != null && weexInstanceCreateInstance.getExtend(WeexInstanceUnicornExt.class) != null) {
            ((WeexInstanceUnicornExt) weexInstanceCreateInstance.getExtend(WeexInstanceUnicornExt.class)).registerReportInfoListener(this.mReportInfoListener);
        }
        weexInstanceCreateInstance.addInstanceListener(this);
        Object obj = this.navigationAdapter;
        if (obj != null) {
            weexInstanceCreateInstance.setTag("ali_ms_navigation", obj);
        }
        this.mWeexInstance = weexInstanceCreateInstance;
        presetViewSize();
    }

    public void presetViewSize() {
        if (this.mRenderViewHeight == 0 || this.mRenderViewWidth == 0 || this.mIsPresetViewSize || this.mWeexInstance == null || getActivity() == null) {
            return;
        }
        this.mWeexInstance.updateContainerSize(this.mRenderViewWidth, this.mRenderViewHeight);
        this.mIsPresetViewSize = true;
    }

    public void updateViewPort() {
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance == null || weexInstance.getExtend(WeexUnicornExtendImpl.class) == null) {
            return;
        }
        ((WeexUnicornExtendImpl) this.mWeexInstance.getExtend(WeexUnicornExtendImpl.class)).updateViewport();
    }

    public void setWeexInstanceListener(WeexInstanceListener weexInstanceListener) {
        this.mWeexInstanceListener = weexInstanceListener;
    }

    public void setComputeScreenAdapter(IWeexComputeScreenAdapter iWeexComputeScreenAdapter) {
        this.mComputeScreenAdapter = iWeexComputeScreenAdapter;
    }

    public void setSplashView(ISplashView iSplashView) {
        this.mSplashView = iSplashView;
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onInitSuccess(WeexInstance weexInstance, boolean z) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onInitSuccess(weexInstance, z);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onInitFailed(WeexInstance weexInstance, boolean z, WeexErrorType weexErrorType, String str) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onInitFailed(weexInstance, z, weexErrorType, str);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onRenderSuccess(WeexInstance weexInstance, boolean z) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onRenderSuccess(weexInstance, z);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onRenderFailed(WeexInstance weexInstance, boolean z, WeexErrorType weexErrorType, String str) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onRenderFailed(weexInstance, z, weexErrorType, str);
        }
        downgrade();
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onExecuteSuccess(WeexInstance weexInstance) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onExecuteSuccess(weexInstance);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onExecuteFailed(WeexInstance weexInstance, WeexErrorType weexErrorType, String str) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onExecuteFailed(weexInstance, weexErrorType, str);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onScriptException(WeexInstance weexInstance, WeexErrorType weexErrorType, String str) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onScriptException(weexInstance, weexErrorType, str);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onEngineException(WeexInstance weexInstance, WeexErrorType weexErrorType, String str) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onEngineException(weexInstance, weexErrorType, str);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onDestroyed(WeexInstance weexInstance) {
        WeexInstanceListener weexInstanceListener = this.mWeexInstanceListener;
        if (weexInstanceListener != null) {
            weexInstanceListener.onDestroyed(weexInstance);
        }
    }

    @Nullable
    public ISplashView provideSplashScreen(final boolean z) {
        ISplashView iSplashView = this.mSplashView;
        return iSplashView != null ? iSplashView : new ISplashView() { // from class: com.taobao.android.weex_ability.page.WeexContainerFragment.2
            @Override // com.taobao.android.weex_framework.p1469ui.ISplashView
            @Nullable
            public View createSplashView(@NonNull Context context, @Nullable Bundle bundle) {
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                if (!z) {
                    return frameLayout;
                }
                frameLayout.setBackgroundColor(-1);
                View progressBar = new ProgressBar(context);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                progressBar.setLayoutParams(layoutParams);
                frameLayout.addView(progressBar);
                return frameLayout;
            }

            @Override // com.taobao.android.weex_framework.p1469ui.ISplashView
            public void transitionToFlutter(@NonNull Runnable runnable) {
                runnable.run();
            }
        };
    }

    public void setReportInfoListener(IWeexReportInfoListener iWeexReportInfoListener) {
        this.mReportInfoListener = iWeexReportInfoListener;
    }

    public void setOverScrollListener(IWeexScrollListener iWeexScrollListener) {
        WeexInstance weexInstance;
        this.mOverscrollListener = iWeexScrollListener;
        if (iWeexScrollListener == null || (weexInstance = this.mWeexInstance) == null || weexInstance.getExtend(WeexInstanceUnicornExt.class) == null) {
            return;
        }
        ((WeexInstanceUnicornExt) this.mWeexInstance.getExtend(WeexInstanceUnicornExt.class)).setWeexScrollListener(iWeexScrollListener);
    }

    public void setGestureEventListener(IWeexGestureEventListener iWeexGestureEventListener) {
        WeexInstance weexInstance;
        this.mGestureEventListener = iWeexGestureEventListener;
        if (iWeexGestureEventListener == null || (weexInstance = this.mWeexInstance) == null || weexInstance.getExtend(WeexInstanceUnicornExt.class) == null) {
            return;
        }
        ((WeexInstanceUnicornExt) this.mWeexInstance.getExtend(WeexInstanceUnicornExt.class)).setGestureEventListener(iWeexGestureEventListener);
    }

    public void setNavigationAdapter(Object obj) {
        this.navigationAdapter = obj;
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.setTag("ali_ms_navigation", obj);
        }
    }

    @Nullable
    public WeexInstance getInstance() {
        return this.mWeexInstance;
    }

    public void downgrade() {
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.destroy();
            this.mWeexInstance = null;
        }
        FrameLayout frameLayout = this.mRenderContainer;
        if (frameLayout == null) {
            this.downgrade = true;
            notifyDowngrade();
        } else {
            frameLayout.removeAllViews();
            notifyDowngrade();
        }
    }

    private void notifyDowngrade() {
        OnDowngradeListener onDowngradeListener = this.mOnDowngradeListener;
        if (onDowngradeListener != null) {
            onDowngradeListener.onDowngrade();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.onActivityResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.onActivityStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.onActivityPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.onActivityStop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        realDestroy();
    }

    private void realDestroy() {
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.destroy();
            this.mWeexInstance = null;
        }
        FrameLayout frameLayout = this.mRootContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.mRootContainer = null;
        }
        XRInitializer xRInitializer = this.mXRInitializer;
        if (xRInitializer != null) {
            xRInitializer.destroy();
            this.mXRInitializer = null;
        }
        this.mViewCreated = false;
    }

    public void setOnDowngradeListener(OnDowngradeListener onDowngradeListener) {
        this.mOnDowngradeListener = onDowngradeListener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance != null) {
            weexInstance.onActivityResult(i, i2, intent);
        }
    }

    public boolean onBackPressed() {
        WeexInstance weexInstance = this.mWeexInstance;
        if (weexInstance == null || !weexInstance.canGoBack()) {
            return false;
        }
        this.mWeexInstance.goBack();
        return true;
    }
}
