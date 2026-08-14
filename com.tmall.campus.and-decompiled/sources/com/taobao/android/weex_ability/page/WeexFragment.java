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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.alimuise.MUSHttpAdapter;
import com.taobao.android.alimuise.page.MUSPageCache;
import com.taobao.android.weex.config.IWeexComputeScreenAdapter;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex_ability.C20363R;
import com.taobao.android.weex_ability.p1468xr.XRInitializer;
import com.taobao.android.weex_framework.IMUSOnCreateViewListener;
import com.taobao.android.weex_framework.IMUSRenderListener;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.MUSInstance;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.MUSInstanceFactory;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.listeners.IWeexReportInfoListener;
import com.taobao.android.weex_framework.listeners.IWeexScrollListener;
import com.taobao.android.weex_framework.module.builtin.WXDomModule;
import com.taobao.android.weex_framework.p1469ui.CGSize;
import com.taobao.android.weex_framework.p1469ui.GestureStateListener;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class WeexFragment extends Fragment implements IMUSRenderListener, IMUSOnCreateViewListener {
    private static final String CONFIG_SWITCH_OPEN_INNER = "enable-open-inner";
    public static final String FRAGMENT_TAG = "ali_mus_fragment_tag";
    protected static final String KEY_BUNDLE_URL = "bundleUrl";
    protected static final String KEY_CONFIG = "config";
    protected static final String KEY_INIT_DATA = "initData";
    protected static final String KEY_OPTIONS = "options";
    protected static final String KEY_WLM_URL = "wlmUrl";
    public static final String MUS_NAVIGATION_ADAPTER = "ali_ms_navigation";
    private static final String TLOG_MODULE = "Weex/WeexFragment/";
    protected static final String WEEX_POP_ID = "wx_popId";
    protected String bundleUrl;
    protected boolean downgrade;
    protected GestureStateListener gestureStateListener;

    @Nullable
    private MUSInstance instance;
    protected View.OnLayoutChangeListener layoutChangeListener;
    private IWeexComputeScreenAdapter mComputeScreenAdapter;
    private String mRenderFailedMsg;
    protected XRInitializer mXRInitializer;

    @Nullable
    protected Object navigationAdapter;
    private OnMSDowngradeListener onDowngradeListener;
    protected IWeexScrollListener overscrollListener;
    protected boolean renderByUrlCalled;
    protected FrameLayout renderContainer;

    @Nullable
    protected IMUSRenderListener renderListener;
    protected int renderViewHeight;
    protected int renderViewWidth;
    protected IWeexReportInfoListener reportInfoListener;
    private boolean retainViewAfterViewDestroy;

    @Nullable
    protected FrameLayout rootContainer;
    private long startTime;
    protected boolean viewCreated;
    private String wlmUrl;
    private boolean mIsPresetViewSize = false;
    private int mRenderFailedType = -1;
    private boolean mSupportRUMPageMode = false;

    public interface OnMSDowngradeListener {
        void onDowngrade();
    }

    private void reportUnicornRenderTime(MUSDKInstance mUSDKInstance) {
    }

    public static class XRStatusCallback implements XRInitializer.OnFetchBundleListener {
        private final WeakReference<WeexFragment> mHost;
        private final JSONObject mInitData;

        public XRStatusCallback(@NonNull WeexFragment weexFragment, JSONObject jSONObject) {
            this.mHost = new WeakReference<>(weexFragment);
            this.mInitData = jSONObject;
        }

        @Override // com.taobao.android.weex_ability.xr.XRInitializer.OnFetchBundleListener
        public void onFetchSuccess() {
            WeexFragment weexFragment = this.mHost.get();
            if (weexFragment != null) {
                weexFragment.doInit(weexFragment.getContext(), this.mInitData);
            }
        }

        @Override // com.taobao.android.weex_ability.xr.XRInitializer.OnFetchBundleListener
        public void onFetchFailed() {
            WeexFragment weexFragment = this.mHost.get();
            if (weexFragment != null) {
                weexFragment.onRenderFailed(null, 2, "XR initialize failed", true);
            }
        }
    }

    public void fireEvent(String str, JSONObject jSONObject) {
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance == null) {
            return;
        }
        mUSInstance.sendInstanceMessage(str, jSONObject);
    }

    public void dispatchEvent(int i, String str, @Nullable JSONObject jSONObject) {
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance == null) {
            return;
        }
        mUSInstance.fireEvent(i, str, jSONObject);
    }

    public static String getPath(@Nullable String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return Uri.parse(str).getPath();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void setRetainViewAfterViewDestroy(boolean z) {
        this.retainViewAfterViewDestroy = z;
    }

    public boolean isRetainViewAfterViewDestroy() {
        return this.retainViewAfterViewDestroy;
    }

    public static WeexFragment newInstance(String str, String str2, @Nullable Map<String, String> map, @Nullable JSONObject jSONObject, @Nullable Map<String, String> map2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle bundle = new Bundle();
        bundle.putString("wlmUrl", str);
        bundle.putString("bundleUrl", str2);
        if (jSONObject != null) {
            bundle.putSerializable("initData", jSONObject);
        }
        if (map2 != null) {
            bundle.putString("options", JSON.toJSONString(map2));
        }
        if (map != null) {
            bundle.putString("config", JSON.toJSONString(map));
        }
        WeexFragment weexFragment = new WeexFragment();
        weexFragment.setArguments(bundle);
        weexFragment.onFragmentConstruct(str, str2, jCurrentTimeMillis);
        return weexFragment;
    }

    public void onFragmentConstruct(String str, String str2, long j) {
        this.startTime = j;
        this.wlmUrl = str;
        this.bundleUrl = str2;
    }

    public void setNavigationAdapter(Object obj) {
        this.navigationAdapter = obj;
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.setTag("ali_ms_navigation", obj);
        }
    }

    public void setGestureStateListener(GestureStateListener gestureStateListener) {
        this.gestureStateListener = gestureStateListener;
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.setGestureStateListener(gestureStateListener);
        }
    }

    public void setOverScrollListener(IWeexScrollListener iWeexScrollListener) {
        this.overscrollListener = iWeexScrollListener;
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.setWeexScrollListener(iWeexScrollListener);
        }
    }

    public void setRenderListener(IMUSRenderListener iMUSRenderListener) {
        this.renderListener = iMUSRenderListener;
    }

    public void setComputeScreenAdapter(IWeexComputeScreenAdapter iWeexComputeScreenAdapter) {
        this.mComputeScreenAdapter = iWeexComputeScreenAdapter;
    }

    public void setReportInfoListener(IWeexReportInfoListener iWeexReportInfoListener) {
        this.reportInfoListener = iWeexReportInfoListener;
    }

    public boolean onBackPressed() {
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance == null || !mUSInstance.canGoBack()) {
            return false;
        }
        this.instance.goBack();
        return true;
    }

    public String getOriginalUrl() {
        return getArguments().getString("wlmUrl");
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        if (this.viewCreated) {
            return this.rootContainer;
        }
        this.viewCreated = true;
        this.renderByUrlCalled = false;
        FrameLayout frameLayout = (FrameLayout) layoutInflater.inflate(C20363R.layout.fragment_mus_page, viewGroup, false);
        this.rootContainer = frameLayout;
        this.renderContainer = (FrameLayout) frameLayout.findViewById(C20363R.id.render_container);
        View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.taobao.android.weex_ability.page.WeexFragment.1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                WeexFragment weexFragment = WeexFragment.this;
                if (weexFragment.renderViewWidth == 0 || weexFragment.renderViewHeight == 0) {
                    weexFragment.renderViewWidth = i3 - i;
                    weexFragment.renderViewHeight = i4 - i2;
                    weexFragment.presetViewSize();
                }
                WeexFragment weexFragment2 = WeexFragment.this;
                weexFragment2.renderContainer.removeOnLayoutChangeListener(weexFragment2.layoutChangeListener);
            }
        };
        this.layoutChangeListener = onLayoutChangeListener;
        this.renderContainer.addOnLayoutChangeListener(onLayoutChangeListener);
        try {
            String path = Uri.parse(this.bundleUrl).getPath();
            if (path != null && !path.startsWith("/muise_scan_dev") && !path.startsWith("/muise_dev")) {
                path.startsWith("/muise_scan");
            }
            if (Uri.parse(this.bundleUrl).getQueryParameter("wx_popId") != null) {
                doInit(layoutInflater.getContext(), null);
                this.renderByUrlCalled = true;
                return frameLayout;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        doInit(layoutInflater.getContext(), null);
        this.renderByUrlCalled = true;
        return frameLayout;
    }

    public Map<String, Object> toStringMap(JSONObject jSONObject) {
        if (jSONObject == null || jSONObject.isEmpty()) {
            return null;
        }
        HashMap map = new HashMap();
        for (Map.Entry<String, Object> entry : jSONObject.entrySet()) {
            map.put(entry.getKey(), String.valueOf(entry.getValue()));
        }
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void doInit(Context context, JSONObject jSONObject) {
        String str;
        String queryParameter;
        String str2;
        String string;
        String str3;
        String str4;
        Map<String, Object> stringMap;
        JSONObject jSONObject2 = jSONObject;
        Bundle arguments = getArguments();
        if (arguments == null || this.renderContainer == null || this.downgrade) {
            return;
        }
        String string2 = arguments.getString("wlmUrl");
        if (TextUtils.isEmpty(string2)) {
            return;
        }
        String string3 = arguments.getString("bundleUrl");
        this.mSupportRUMPageMode = WeexConfigUtil.getRawBoolSwitch("weex_support_page_mode", true, true);
        MUSInstanceConfig mUSInstanceConfig = new MUSInstanceConfig();
        if (!TextUtils.isEmpty(string3)) {
            Uri uri = Uri.parse(string3);
            if (!uri.isHierarchical()) {
                str = WMInstanceApm.KEY_PAGE_STAGES_STANDARD_CONTAINER_START;
                queryParameter = "1";
                str2 = "mus";
                string = "surface";
                str3 = "2";
                str4 = queryParameter;
            } else {
                String queryParameter2 = uri.getQueryParameter("renderType") != null ? uri.getQueryParameter("renderType") : "2";
                String queryParameter3 = uri.getQueryParameter("renderMode") != null ? uri.getQueryParameter("renderMode") : "surface";
                String str5 = queryParameter2;
                String queryParameter4 = uri.getQueryParameter("weex_mode") != null ? uri.getQueryParameter("weex_mode") : "mus";
                String queryParameter5 = uri.getQueryParameter("wx_opaque");
                queryParameter = uri.getQueryParameter("is_loading") != null ? uri.getQueryParameter("is_loading") : "1";
                str = WMInstanceApm.KEY_PAGE_STAGES_STANDARD_CONTAINER_START;
                str2 = queryParameter4;
                str3 = str5;
                string = queryParameter3;
                str4 = queryParameter5;
            }
        }
        String string4 = arguments.getString("config");
        if (!TextUtils.isEmpty(string4)) {
            try {
                string = JSON.parseObject(string4).getString("renderMode");
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
        String str6 = string;
        if (this.mSupportRUMPageMode) {
            mUSInstanceConfig.setWeexEmbedPresentMode(WeexInstanceConfig.WeexEmbedPresentMode.WeexEmbedPresentModePage);
        }
        MUSInstanceConfig.MUSRenderType mUSRenderType = MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnspecific;
        if ("2".equals(str3)) {
            mUSRenderType = MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnicorn;
        } else if ("1".equals(str3)) {
            mUSRenderType = MUSInstanceConfig.MUSRenderType.MUSRenderTypePlatform;
        }
        if (WXDomModule.NAME.equals(str2)) {
            mUSInstanceConfig.setUseDomAPI(true);
            mUSRenderType = MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnicorn;
        } else if ("xr".equals(str2)) {
            XRInitializer xRInitializer = this.mXRInitializer;
            if (xRInitializer == null) {
                XRInitializer xRInitializer2 = new XRInitializer();
                this.mXRInitializer = xRInitializer2;
                xRInitializer2.loadWith3DSpaceActivity(getContext().getApplicationContext(), new XRStatusCallback(this, jSONObject2));
                return;
            } else if (!xRInitializer.isAppOSInited()) {
                this.mXRInitializer.loadWith3DSpaceActivity(getContext().getApplicationContext(), new XRStatusCallback(this, jSONObject2));
                return;
            } else {
                mUSInstanceConfig.setUseDomAPI(true);
                mUSInstanceConfig.setUseXRAPI(true);
                mUSRenderType = MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnicorn;
            }
        }
        if ("0".equals(str4)) {
            mUSInstanceConfig.setOpaque(false);
        }
        boolean zEquals = "1".equals(queryParameter);
        mUSInstanceConfig.setMusRenderType(mUSRenderType);
        mUSInstanceConfig.setSplashView(provideSplashScreen(zEquals));
        mUSInstanceConfig.setComputeScreenAdapter(this.mComputeScreenAdapter);
        mUSInstanceConfig.setOnCreateViewListener(this);
        if ("texture".equals(str6)) {
            mUSInstanceConfig.setRenderMode(MUSInstanceConfig.RenderMode.texture);
        }
        if (!TextUtils.isEmpty(string3)) {
            mUSInstanceConfig.setBundleUrl(string3);
        }
        MUSInstance mUSInstanceCreateInstance = MUSInstanceFactory.getInstance().createInstance(context, mUSInstanceConfig);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("url", (Object) string2);
        jSONObject3.put("bundleUrl", (Object) string3);
        mUSInstanceCreateInstance.addInstanceEnv("instanceInfo", jSONObject3.toJSONString());
        String string5 = arguments.getString("options");
        if (string5 != null) {
            try {
                JSONObject object = JSON.parseObject(string5);
                HashMap map = new HashMap();
                if (object.get(WMInstanceApm.KEY_PAGE_STAGES_NAV_START) != null) {
                    String str7 = (String) object.get(WMInstanceApm.KEY_PAGE_STAGES_NAV_START);
                    if (!TextUtils.isEmpty(str7)) {
                        long j = Long.parseLong(str7);
                        if (j > 0) {
                            map.put(WMInstanceApm.KEY_PAGE_STAGES_NAV_START, Long.valueOf(j));
                            map.put(WMInstanceApm.KEY_PAGE_STAGES_STANDARD_NAV_START, Long.valueOf(j));
                        }
                    }
                }
                String str8 = str;
                if (object.get(str8) != null) {
                    String str9 = (String) object.get(str8);
                    if (!TextUtils.isEmpty(str9)) {
                        long j2 = Long.parseLong(str9);
                        if (j2 > 0) {
                            map.put(str8, Long.valueOf(j2));
                        }
                    }
                }
                mUSInstanceConfig.setApmStandardMap(map);
                stringMap = toStringMap(object);
            } catch (Exception e2) {
                MUSLog.m78528e(e2);
                stringMap = null;
            }
        } else {
            stringMap = null;
        }
        if (jSONObject2 == null) {
            Serializable serializable = arguments.getSerializable("initData");
            if (serializable instanceof JSONObject) {
                jSONObject2 = (JSONObject) serializable;
            } else if (serializable != null && (serializable instanceof Map)) {
                jSONObject2 = new JSONObject((Map<String, Object>) serializable);
            }
        }
        IWeexScrollListener iWeexScrollListener = this.overscrollListener;
        if (iWeexScrollListener != null) {
            mUSInstanceCreateInstance.setWeexScrollListener(iWeexScrollListener);
        }
        GestureStateListener gestureStateListener = this.gestureStateListener;
        if (gestureStateListener != null) {
            mUSInstanceCreateInstance.setGestureStateListener(gestureStateListener);
        }
        mUSInstanceCreateInstance.initWithURL(Uri.parse(string3));
        mUSInstanceCreateInstance.render(jSONObject2, stringMap);
        this.renderByUrlCalled = true;
        mUSInstanceCreateInstance.registerRenderListener(this);
        mUSInstanceCreateInstance.registerReportInfoListener(this.reportInfoListener);
        Object obj = this.navigationAdapter;
        if (obj != null) {
            mUSInstanceCreateInstance.setTag("ali_ms_navigation", obj);
        }
        this.instance = mUSInstanceCreateInstance;
        presetViewSize();
    }

    private boolean isInWhiteList(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
            Uri uri = Uri.parse(str2);
            String str3 = uri.getHost() + uri.getPath();
            for (String str4 : strArrSplit) {
                if (str4.equals(str3)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.onActivityResume();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.onActivityStart();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.onActivityPause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.onActivityStop();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (this.retainViewAfterViewDestroy) {
            return;
        }
        realDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        realDestroy();
    }

    private void realDestroy() {
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.destroy();
            this.instance = null;
        }
        FrameLayout frameLayout = this.rootContainer;
        if (frameLayout != null) {
            frameLayout.removeAllViews();
            this.rootContainer = null;
        }
        XRInitializer xRInitializer = this.mXRInitializer;
        if (xRInitializer != null) {
            xRInitializer.destroy();
            this.mXRInitializer = null;
        }
        this.viewCreated = false;
    }

    @Nullable
    public MUSInstance getInstance() {
        return this.instance;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onForeground(MUSInstance mUSInstance) {
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onForeground(mUSInstance);
        }
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onPrepareSuccess(MUSInstance mUSInstance) {
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onPrepareSuccess(mUSInstance);
        }
    }

    public void reloadInstance(@Nullable JSONObject jSONObject) {
        if (this.renderContainer == null) {
            return;
        }
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.destroy();
            this.instance = null;
        }
        this.renderContainer.removeAllViews();
        doInit(getContext(), jSONObject);
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onRenderSuccess(MUSInstance mUSInstance) {
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onRenderSuccess(mUSInstance);
        }
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onRenderFailed(MUSInstance mUSInstance, int i, String str, boolean z) {
        this.mRenderFailedType = i;
        this.mRenderFailedMsg = str;
        downgrade();
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onRenderFailed(mUSInstance, i, str, z);
        }
        String originalUrl = getOriginalUrl();
        if (originalUrl != null) {
            try {
                Uri uri = Uri.parse(originalUrl);
                if (MUSHttpAdapter.isBundledUrl(uri)) {
                    originalUrl = uri.buildUpon().clearQuery().toString();
                }
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
            MUSPageCache.getInstance().removeCache(originalUrl);
        }
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onRefreshSuccess(MUSInstance mUSInstance) {
        System.currentTimeMillis();
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onRefreshSuccess(mUSInstance);
        }
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onRefreshFailed(MUSInstance mUSInstance, int i, String str, boolean z) {
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onRefreshFailed(mUSInstance, i, str, z);
        }
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onJSException(MUSInstance mUSInstance, int i, String str) {
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onJSException(mUSInstance, i, str);
        }
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onFatalException(MUSInstance mUSInstance, int i, String str) {
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onFatalException(mUSInstance, i, str);
        }
    }

    public String getBundleUrl() {
        return this.bundleUrl;
    }

    public String getWlmUrl() {
        return this.wlmUrl;
    }

    @Override // com.taobao.android.weex_framework.IMUSRenderListener
    public void onDestroyed(MUSDKInstance mUSDKInstance) {
        reportUnicornRenderTime(mUSDKInstance);
        IMUSRenderListener iMUSRenderListener = this.renderListener;
        if (iMUSRenderListener != null) {
            iMUSRenderListener.onDestroyed(mUSDKInstance);
        }
    }

    public void downgrade() {
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.destroy();
            this.instance = null;
        }
        FrameLayout frameLayout = this.renderContainer;
        if (frameLayout == null) {
            this.downgrade = true;
            notifyDowngrade();
        } else {
            frameLayout.removeAllViews();
            notifyDowngrade();
        }
    }

    private void notifyDowngrade() {
        OnMSDowngradeListener onMSDowngradeListener = this.onDowngradeListener;
        if (onMSDowngradeListener != null) {
            onMSDowngradeListener.onDowngrade();
        }
    }

    @Nullable
    public ISplashView provideSplashScreen(final boolean z) {
        return new ISplashView() { // from class: com.taobao.android.weex_ability.page.WeexFragment.2
            @Override // com.taobao.android.weex_framework.p1469ui.ISplashView
            @Nullable
            public View createSplashView(@NonNull Context context, @Nullable Bundle bundle) {
                FrameLayout frameLayout = new FrameLayout(context);
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                if (!z) {
                    return frameLayout;
                }
                frameLayout.setBackgroundColor(-1);
                return frameLayout;
            }

            @Override // com.taobao.android.weex_framework.p1469ui.ISplashView
            public void transitionToFlutter(@NonNull Runnable runnable) {
                runnable.run();
            }
        };
    }

    @Override // com.taobao.android.weex_framework.IMUSOnCreateViewListener
    public void onCreateView(View view) {
        if (view != null) {
            view.setFitsSystemWindows(false);
            this.renderContainer.addView(view, new ViewGroup.LayoutParams(-1, -1));
        }
    }

    public void presetViewSize() {
        if (this.renderViewHeight == 0 || this.renderViewWidth == 0 || this.mIsPresetViewSize || this.instance == null || getActivity() == null) {
            return;
        }
        float fPx2dipf = MUSSizeUtil.px2dipf(getActivity(), this.renderViewWidth);
        float fPx2dipf2 = MUSSizeUtil.px2dipf(getActivity(), this.renderViewHeight);
        this.instance.addInstanceEnv(MUSConfig.CONTAINER_WIDTH, String.valueOf(fPx2dipf));
        this.instance.addInstanceEnv(MUSConfig.CONTAINER_HEIGHT, String.valueOf(fPx2dipf2));
        this.instance.setConstrainedSize(new CGSize(this.renderViewWidth, this.renderViewHeight));
        this.mIsPresetViewSize = true;
    }

    public void updateViewPort() {
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance == null) {
            return;
        }
        mUSInstance.updateViewport();
    }

    public void setOnDowngradeListener(OnMSDowngradeListener onMSDowngradeListener) {
        this.onDowngradeListener = onMSDowngradeListener;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        MUSInstance mUSInstance = this.instance;
        if (mUSInstance != null) {
            mUSInstance.onActivityResult(i, i2, intent);
        }
    }

    public int getRenderFailedType() {
        return this.mRenderFailedType;
    }

    public String getRenderFailedMsg() {
        return this.mRenderFailedMsg;
    }
}
