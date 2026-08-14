package com.baidu.mobads.sdk.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.anythink.core.common.p119f.C4576a;
import com.baidu.mobads.sdk.internal.C5688a;
import com.baidu.mobads.sdk.internal.C5723bb;
import com.baidu.mobads.sdk.internal.C5743bv;
import com.baidu.mobads.sdk.internal.C5774ct;
import com.baidu.mobads.sdk.internal.C5786de;
import com.baidu.mobads.sdk.internal.C5792dk;
import com.baidu.mobads.sdk.internal.EnumC5739br;
import java.util.HashMap;
import java.util.LinkedHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class SplashAd {
    private static final int BOTTOM_VIEW_ID = 4097;
    public static final String KEY_BIDFAIL_ADN = "adn";
    public static final String KEY_BIDFAIL_ECPM = "ecpm";
    public static final String KEY_DISPLAY_DOWNLOADINFO = "displayDownloadInfo";
    public static final String KEY_FETCHAD = "fetchAd";
    public static final String KEY_LOAD_AFTER_CACHE_END = "loadAfterCacheEnd";
    public static final String KEY_POPDIALOG_DOWNLOAD = "use_dialog_frame";
    public static final String KEY_PREFER_FULLSCREEN = "prefer_fullscreen";
    public static final String KEY_SHAKE_LOGO_SIZE = "shake_logo_size";
    public static final String KEY_TIMEOUT = "timeout";
    public static final String KEY_TWIST_BG_COLOR = "twist_bg_color";
    public static final String KEY_TWIST_LOGO_HEIGHT_DP = "twist_logo_height_dp";
    public static final String KEY_USE_ADAPTIVE_AD = "adaptive_ad";
    private static final int RT_SPLASH_LOAD_AD_TIMEOUT = 4200;
    private String mAdPlaceId;
    private C5792dk mAdProd;
    private String mAppSid;
    private int mBidFloor;
    private Context mContext;
    private Boolean mDisplayClickRegion;
    private boolean mDisplayDownInfo;
    private SplashAdDownloadDialogListener mDownloadDialogListener;
    private boolean mFetchAd;
    private boolean mFetchNotShow;
    private boolean mIsAdaptiveSplashAd;
    private Boolean mLimitRegionClick;
    private SplashAdListener mListener;
    private RequestParameters mParameter;
    private Boolean mPopDialogIfDL;
    private int mShakeLogoSize;
    private int mTimeout;
    private int mTipStyle;
    protected int mTwistBgColor;
    protected int mTwistLogoHeightDp;
    private ViewGroup mViewParent;

    public interface OnFinishListener {
        void onFinishActivity();
    }

    public interface SplashAdDownloadDialogListener {
        void adDownloadWindowClose();

        void adDownloadWindowShow();

        void onADFunctionLpClose();

        void onADFunctionLpShow();

        void onADPermissionClose();

        void onADPermissionShow();

        void onADPrivacyLpClose();

        void onADPrivacyLpShow();
    }

    public interface SplashCardAdListener {
        void onCardClick();

        void onCardClose();

        void onCardShow();
    }

    public interface SplashFocusAdListener {
        void onAdClick();

        void onAdClose();

        void onAdIconShow();

        void onLpClosed();
    }

    public SplashAd(Context context, String str, SplashAdListener splashAdListener) {
        this(context, str, null, splashAdListener);
    }

    public SplashAd(Context context, String str, RequestParameters requestParameters, SplashAdListener splashAdListener) {
        this.mTipStyle = 4;
        this.mFetchAd = true;
        this.mFetchNotShow = false;
        this.mDisplayDownInfo = true;
        this.mPopDialogIfDL = Boolean.FALSE;
        Boolean bool = Boolean.TRUE;
        this.mLimitRegionClick = bool;
        this.mDisplayClickRegion = bool;
        this.mTimeout = 4200;
        this.mShakeLogoSize = 60;
        this.mTwistLogoHeightDp = 67;
        this.mTwistBgColor = -16777216;
        this.mIsAdaptiveSplashAd = false;
        this.mBidFloor = -1;
        this.mListener = new SplashInteractionListener() { // from class: com.baidu.mobads.sdk.api.SplashAd.1
            @Override // com.baidu.mobads.sdk.api.SplashAdListener
            public void onADLoaded() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdCacheFailed() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdCacheSuccess() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdClick() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdDismissed() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdExposed() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashAdListener
            public void onAdFailed(String str2) {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdPresent() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onAdSkip() {
            }

            @Override // com.baidu.mobads.sdk.api.SplashInteractionListener
            public void onLpClosed() {
            }
        };
        this.mContext = context;
        this.mAdPlaceId = str;
        if (splashAdListener != null) {
            this.mListener = splashAdListener;
        }
        if (TextUtils.isEmpty(str)) {
            sendSplashFailedLog("请您输入正确的广告位ID");
            this.mListener.onAdFailed("请您输入正确的广告位ID");
            return;
        }
        this.mParameter = requestParameters;
        if (requestParameters == null || requestParameters.getExtras() == null) {
            return;
        }
        String str2 = this.mParameter.getExtras().get(KEY_FETCHAD);
        if (!TextUtils.isEmpty(str2)) {
            this.mFetchAd = Boolean.parseBoolean(str2);
        }
        String str3 = this.mParameter.getExtras().get(KEY_DISPLAY_DOWNLOADINFO);
        if (!TextUtils.isEmpty(str3)) {
            this.mDisplayDownInfo = Boolean.parseBoolean(str3);
        }
        String str4 = this.mParameter.getExtras().get(KEY_POPDIALOG_DOWNLOAD);
        if (!TextUtils.isEmpty(str4)) {
            this.mPopDialogIfDL = Boolean.valueOf(str4);
        }
        String str5 = this.mParameter.getExtras().get(KEY_SHAKE_LOGO_SIZE);
        if (!TextUtils.isEmpty(str5)) {
            this.mShakeLogoSize = Integer.parseInt(str5);
        }
        String str6 = this.mParameter.getExtras().get(KEY_TWIST_LOGO_HEIGHT_DP);
        if (!TextUtils.isEmpty(str6)) {
            this.mTwistLogoHeightDp = Integer.parseInt(str6);
        }
        String str7 = this.mParameter.getExtras().get(KEY_TWIST_BG_COLOR);
        if (!TextUtils.isEmpty(str7)) {
            this.mTwistBgColor = Integer.parseInt(str7);
        }
        String str8 = this.mParameter.getExtras().get("timeout");
        if (!TextUtils.isEmpty(str8)) {
            this.mTimeout = Integer.parseInt(str8);
        }
        String str9 = this.mParameter.getExtras().get(KEY_USE_ADAPTIVE_AD);
        if (TextUtils.isEmpty(str9)) {
            return;
        }
        this.mIsAdaptiveSplashAd = Boolean.parseBoolean(str9);
    }

    public final void load() {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18227r();
            this.mAdProd = null;
        }
        float fM18165e = C5723bb.m18165e(this.mContext);
        Rect rectM18159a = C5723bb.m18159a(this.mContext);
        int iWidth = rectM18159a.width();
        int iHeight = rectM18159a.height();
        RequestParameters requestParameters = this.mParameter;
        if (requestParameters != null && requestParameters.isCustomSize()) {
            if (this.mParameter.getWidth() > 0) {
                iWidth = (int) (this.mParameter.getWidth() * fM18165e);
            }
            if (this.mParameter.getHeight() > 0) {
                iHeight = (int) (this.mParameter.getHeight() * fM18165e);
            }
        }
        int i = iHeight;
        int i2 = iWidth;
        if (i2 < 200.0f * fM18165e || i < fM18165e * 150.0f) {
            C5743bv.m18291a().m18305c(C5786de.m18461a().m18462a(EnumC5739br.SHOW_STANDARD_UNFIT, "开屏显示区域太小,宽度至少200dp,高度至少150dp"));
            SplashAdListener splashAdListener = this.mListener;
            if (splashAdListener == null || !(splashAdListener instanceof SplashInteractionListener)) {
                return;
            }
            ((SplashInteractionListener) splashAdListener).onAdDismissed();
            return;
        }
        C5792dk c5792dk2 = new C5792dk(this.mContext, this.mAdPlaceId, i2, i, this.mTipStyle, this.mTimeout, this.mDisplayDownInfo, this.mPopDialogIfDL.booleanValue(), this.mDisplayClickRegion.booleanValue(), this.mLimitRegionClick.booleanValue());
        this.mAdProd = c5792dk2;
        c5792dk2.m18536d(this.mShakeLogoSize);
        this.mAdProd.m18522a(this.mTwistLogoHeightDp);
        this.mAdProd.m18534c(this.mTwistBgColor);
        this.mAdProd.m18212h(this.mAppSid);
        C5792dk c5792dk3 = this.mAdProd;
        c5792dk3.f21283r = this.mBidFloor;
        c5792dk3.f21625u = true;
        RequestParameters requestParameters2 = this.mParameter;
        if (requestParameters2 != null) {
            c5792dk3.m18526a(requestParameters2);
        }
        this.mAdProd.m18530a(this.mListener);
        this.mFetchNotShow = true;
        this.mAdProd.m18527a(this.mDownloadDialogListener);
        this.mAdProd.mo17923a();
    }

    public String getBiddingToken() {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18227r();
            this.mAdProd = null;
        }
        float fM18165e = C5723bb.m18165e(this.mContext);
        Rect rectM18159a = C5723bb.m18159a(this.mContext);
        int iWidth = rectM18159a.width();
        int iHeight = rectM18159a.height();
        RequestParameters requestParameters = this.mParameter;
        if (requestParameters != null && requestParameters.isCustomSize()) {
            if (this.mParameter.getWidth() > 0) {
                iWidth = (int) (this.mParameter.getWidth() * fM18165e);
            }
            if (this.mParameter.getHeight() > 0) {
                iHeight = (int) (this.mParameter.getHeight() * fM18165e);
            }
        }
        int i = iHeight;
        int i2 = iWidth;
        if (i2 < 200.0f * fM18165e || i < fM18165e * 150.0f) {
            C5743bv.m18291a().m18305c(C5786de.m18461a().m18462a(EnumC5739br.SHOW_STANDARD_UNFIT, "开屏显示区域太小,宽度至少200dp,高度至少150dp"));
            SplashAdListener splashAdListener = this.mListener;
            if (splashAdListener != null && (splashAdListener instanceof SplashInteractionListener)) {
                ((SplashInteractionListener) splashAdListener).onAdDismissed();
            }
            return null;
        }
        C5792dk c5792dk2 = new C5792dk(this.mContext, this.mAdPlaceId, i2, i, this.mTipStyle, this.mTimeout, this.mDisplayDownInfo, this.mPopDialogIfDL.booleanValue(), this.mDisplayClickRegion.booleanValue(), this.mLimitRegionClick.booleanValue());
        this.mAdProd = c5792dk2;
        c5792dk2.m18536d(this.mShakeLogoSize);
        this.mAdProd.m18522a(this.mTwistLogoHeightDp);
        this.mAdProd.m18534c(this.mTwistBgColor);
        this.mAdProd.m18212h(this.mAppSid);
        C5792dk c5792dk3 = this.mAdProd;
        c5792dk3.f21283r = this.mBidFloor;
        c5792dk3.f21625u = true;
        RequestParameters requestParameters2 = this.mParameter;
        if (requestParameters2 != null) {
            c5792dk3.m18526a(requestParameters2);
        }
        this.mAdProd.m18530a(this.mListener);
        this.mFetchNotShow = true;
        this.mAdProd.m18527a(this.mDownloadDialogListener);
        return this.mAdProd.m18220l();
    }

    public void loadBiddingAd(String str) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18202c(str);
        }
    }

    @Deprecated
    public void setBiddingData(String str) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18199b(str);
        }
    }

    private final void setAppLogoId(int i) {
        setAppLogo(Integer.valueOf(i));
    }

    private final void setAppLogoData(byte[] bArr) {
        setAppLogo(bArr);
    }

    private void setAppLogo(Object obj) {
        if (this.mAdProd != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C4576a.a.f11990b, "splash_logo");
                HashMap map = new HashMap();
                map.put("appLogo", obj);
                this.mAdProd.m18192a(jSONObject, map);
            } catch (Throwable th) {
                C5743bv.m18291a().m18311d(th);
            }
        }
    }

    public final void show(ViewGroup viewGroup) {
        showWithBottomView(viewGroup, null);
    }

    public final boolean hasSplashCardView() {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            return c5792dk.m18538f();
        }
        return false;
    }

    public final boolean showSplashCardView(Activity activity, SplashCardAdListener splashCardAdListener) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk == null) {
            return false;
        }
        c5792dk.m18528a(splashCardAdListener);
        return this.mAdProd.m18533b(activity);
    }

    private final void showWithBottomView(ViewGroup viewGroup, View view) {
        sendSplashLog(viewGroup, view);
        this.mViewParent = viewGroup;
        if (viewGroup == null) {
            if (this.mListener != null) {
                sendSplashFailedLog("传入容器不可以为空");
                this.mListener.onAdFailed("传入容器不可以为空");
                return;
            }
            return;
        }
        if (this.mIsAdaptiveSplashAd && view == null) {
            if (this.mListener != null) {
                sendSplashFailedLog("使用自适应开屏广告能力, 需要使用showWithBottomView方法并传入合适尺寸的底部logo");
                this.mListener.onAdFailed("使用自适应开屏广告能力, 需要使用showWithBottomView方法并传入合适尺寸的底部logo");
                return;
            }
            return;
        }
        if (!this.mFetchNotShow) {
            C5792dk c5792dk = this.mAdProd;
            if (c5792dk != null) {
                c5792dk.m18227r();
            }
            callAdFailed("展现失败，请重新load");
            return;
        }
        this.mFetchNotShow = false;
        C5792dk c5792dk2 = this.mAdProd;
        if (c5792dk2 != null) {
            final C5774ct c5774ct = new C5774ct(this.mContext);
            c5774ct.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            if (view != null) {
                RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
                layoutParams.addRule(12);
                view.setId(4097);
                c5774ct.addView(view, layoutParams);
            }
            c5774ct.m18439a(new C5774ct.a() { // from class: com.baidu.mobads.sdk.api.SplashAd.2
                private boolean mIsFirstOnLayout = true;

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public boolean onKeyDown(int i, KeyEvent keyEvent) {
                    return false;
                }

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public void dispatchTouchEvent(MotionEvent motionEvent) {
                    SplashAd.this.mAdProd.m18524a(motionEvent);
                }

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public void onLayoutComplete(int i, int i2) {
                    if (this.mIsFirstOnLayout) {
                        if (SplashAd.this.mAdProd != null) {
                            SplashAd.this.mAdProd.f21625u = false;
                            SplashAd.this.mFetchNotShow = false;
                            this.mIsFirstOnLayout = false;
                            SplashAd.this.mAdProd.m18525a(c5774ct);
                            SplashAd.this.mAdProd.m18537e();
                            return;
                        }
                        SplashAd.this.callAdFailed("展现失败，请检查splashAd参数是否正确");
                    }
                }

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public void onAttachedToWindow() {
                    if (SplashAd.this.mAdProd != null) {
                        SplashAd.this.mAdProd.m18223n();
                    }
                }

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public void onDetachedFromWindow() {
                    if (SplashAd.this.mAdProd != null) {
                        SplashAd.this.mAdProd.m18224o();
                    }
                }

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public void onWindowVisibilityChanged(int i) {
                    if (SplashAd.this.mAdProd != null) {
                        SplashAd.this.mAdProd.m18197b(i);
                    }
                }

                @Override // com.baidu.mobads.sdk.internal.C5774ct.a
                public void onWindowFocusChanged(boolean z) {
                    if (SplashAd.this.mAdProd != null) {
                        SplashAd.this.mAdProd.m18193a(z);
                    }
                }
            });
            this.mViewParent.addView(c5774ct);
            return;
        }
        if (c5792dk2 != null) {
            c5792dk2.m18227r();
        }
        callAdFailed("展现失败，请检查splashAd参数是否正确");
    }

    private void sendSplashLog(ViewGroup viewGroup, View view) {
        try {
            HashMap map = new HashMap();
            StringBuilder sb = new StringBuilder();
            boolean z = false;
            sb.append(viewGroup == null);
            sb.append("");
            map.put("adContainer", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            if (this.mIsAdaptiveSplashAd && view == null) {
                z = true;
            }
            sb2.append(z);
            sb2.append("");
            map.put("isAdaptive", sb2.toString());
            map.put("mFetchNotShow", this.mFetchNotShow + "");
            if (this.mAdProd != null) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("msg", "sendSplashLog");
                } catch (JSONException e) {
                    C5743bv.m18291a().m18296a(e);
                }
                this.mAdProd.m18192a(jSONObject, map);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    private void sendSplashFailedLog(String str) {
        try {
            C5792dk c5792dk = this.mAdProd;
            if (c5792dk != null) {
                c5792dk.m18531a(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean isReady() {
        IAdInterListener iAdInterListener;
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk == null || (iAdInterListener = c5792dk.f21278m) == null) {
            return false;
        }
        return iAdInterListener.isAdReady();
    }

    public String getECPMLevel() {
        C5688a c5688aM18539g;
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null && (c5688aM18539g = c5792dk.m18539g()) != null) {
            return c5688aM18539g.m17815A();
        }
        return "";
    }

    public String getPECPM() {
        C5688a c5688aM18539g;
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null && (c5688aM18539g = c5792dk.m18539g()) != null) {
            return c5688aM18539g.m17816B();
        }
        return "";
    }

    public void biddingSuccess(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18532a(true, linkedHashMap, biddingListener);
        }
    }

    public void biddingFail(LinkedHashMap<String, Object> linkedHashMap, BiddingListener biddingListener) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18532a(false, linkedHashMap, biddingListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callAdFailed(String str) {
        if (this.mListener != null) {
            sendSplashFailedLog(str);
            this.mListener.onAdFailed(str);
        }
    }

    public void setListener(SplashAdListener splashAdListener) {
        this.mListener = splashAdListener;
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18530a(splashAdListener);
        }
    }

    public void setAppSid(String str) {
        this.mAppSid = str;
    }

    public void setBidFloor(int i) {
        this.mBidFloor = i;
    }

    public void destroy() {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18225p();
        }
        this.mListener = null;
    }

    private void addZeroPxSurfaceViewAvoidBlink(ViewGroup viewGroup, Context context) {
        try {
            viewGroup.addView(new SurfaceView(context), new RelativeLayout.LayoutParams(0, 0));
        } catch (Exception e) {
            C5743bv.m18291a().m18296a(e);
        }
    }

    public void loadAndShow(ViewGroup viewGroup) {
        if (viewGroup == null) {
            if (this.mListener != null) {
                sendSplashFailedLog("传入容器不可以为空");
                this.mListener.onAdFailed("传入容器不可以为空");
                return;
            }
            return;
        }
        if (this.mIsAdaptiveSplashAd) {
            if (this.mListener != null) {
                sendSplashFailedLog("使用自适应开屏广告能力, 需要使用showWithBottomView方法并传入合适尺寸的底部logo");
                this.mListener.onAdFailed("使用自适应开屏广告能力, 需要使用showWithBottomView方法并传入合适尺寸的底部logo");
                return;
            }
            return;
        }
        addZeroPxSurfaceViewAvoidBlink(viewGroup, this.mContext);
        final C5774ct c5774ct = new C5774ct(this.mContext);
        c5774ct.m18439a(new C5774ct.a() { // from class: com.baidu.mobads.sdk.api.SplashAd.3
            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public boolean onKeyDown(int i, KeyEvent keyEvent) {
                return false;
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void dispatchTouchEvent(MotionEvent motionEvent) {
                if (SplashAd.this.mAdProd != null) {
                    SplashAd.this.mAdProd.m18524a(motionEvent);
                }
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onLayoutComplete(int i, int i2) {
                if (SplashAd.this.mAdProd != null) {
                    return;
                }
                float fM18165e = C5723bb.m18165e(SplashAd.this.mContext);
                if (SplashAd.this.mParameter != null && SplashAd.this.mParameter.isCustomSize()) {
                    if (SplashAd.this.mParameter.getWidth() > 0) {
                        i = (int) (SplashAd.this.mParameter.getWidth() * fM18165e);
                    }
                    if (SplashAd.this.mParameter.getHeight() > 0) {
                        i2 = (int) (SplashAd.this.mParameter.getHeight() * fM18165e);
                    }
                }
                int i3 = i;
                int i4 = i2;
                if (i3 < 200.0f * fM18165e || i4 < fM18165e * 150.0f) {
                    C5743bv.m18291a().m18305c(C5786de.m18461a().m18462a(EnumC5739br.SHOW_STANDARD_UNFIT, "开屏显示区域太小,宽度至少200dp,高度至少150dp"));
                    if (SplashAd.this.mListener == null || !(SplashAd.this.mListener instanceof SplashInteractionListener)) {
                        return;
                    }
                    ((SplashInteractionListener) SplashAd.this.mListener).onAdDismissed();
                    return;
                }
                SplashAd.this.mAdProd = new C5792dk(SplashAd.this.mContext, SplashAd.this.mAdPlaceId, i3, i4, SplashAd.this.mTipStyle, SplashAd.this.mTimeout, SplashAd.this.mDisplayDownInfo, SplashAd.this.mPopDialogIfDL.booleanValue(), SplashAd.this.mDisplayClickRegion.booleanValue(), SplashAd.this.mLimitRegionClick.booleanValue());
                SplashAd.this.mAdProd.m18525a(c5774ct);
                SplashAd.this.mAdProd.m18536d(SplashAd.this.mShakeLogoSize);
                SplashAd.this.mAdProd.m18522a(SplashAd.this.mTwistLogoHeightDp);
                SplashAd.this.mAdProd.m18534c(SplashAd.this.mTwistBgColor);
                SplashAd.this.mAdProd.m18212h(SplashAd.this.mAppSid);
                SplashAd.this.mAdProd.f21283r = SplashAd.this.mBidFloor;
                SplashAd.this.mAdProd.m18530a(SplashAd.this.mListener);
                if (SplashAd.this.mParameter != null) {
                    SplashAd.this.mAdProd.m18526a(SplashAd.this.mParameter);
                }
                SplashAd.this.mAdProd.f21625u = false;
                SplashAd.this.mAdProd.m18527a(SplashAd.this.mDownloadDialogListener);
                SplashAd.this.mAdProd.mo17923a();
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onAttachedToWindow() {
                if (SplashAd.this.mAdProd != null) {
                    SplashAd.this.mAdProd.m18223n();
                }
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onDetachedFromWindow() {
                if (SplashAd.this.mAdProd != null) {
                    SplashAd.this.mAdProd.m18224o();
                }
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onWindowVisibilityChanged(int i) {
                if (SplashAd.this.mAdProd != null) {
                    SplashAd.this.mAdProd.m18197b(i);
                }
            }

            @Override // com.baidu.mobads.sdk.internal.C5774ct.a
            public void onWindowFocusChanged(boolean z) {
                if (SplashAd.this.mAdProd != null) {
                    SplashAd.this.mAdProd.m18193a(z);
                }
            }
        });
        c5774ct.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.addView(c5774ct);
    }

    public void finishAndJump(Intent intent) {
        finishAndJump(intent, null);
    }

    public void finishAndJump(Intent intent, OnFinishListener onFinishListener) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18523a(intent, onFinishListener);
        }
    }

    public static void registerEnterTransition(Activity activity, SplashFocusAdListener splashFocusAdListener) {
        C5792dk.m18518a(activity, (JSONObject) null, splashFocusAdListener);
    }

    public static void registerEnterTransition(Activity activity, SplashFocusParams splashFocusParams, SplashFocusAdListener splashFocusAdListener) {
        C5792dk.m18518a(activity, splashFocusParams != null ? splashFocusParams.getFocusParams() : null, splashFocusAdListener);
    }

    public static void registerEnterTransition(Activity activity, int i, int i2, SplashFocusAdListener splashFocusAdListener) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("right_margin", i);
            jSONObject.put("bottom_margin", i2);
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        C5792dk.m18518a(activity, jSONObject, splashFocusAdListener);
    }

    @Deprecated
    public static void registerEnterTransition(Activity activity, int i, int i2, int i3, SplashFocusAdListener splashFocusAdListener) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("right_margin", i);
            jSONObject.put("bottom_margin", i2);
            jSONObject.put("anim_offset_y", i3);
        } catch (JSONException e) {
            C5743bv.m18291a().m18296a(e);
        }
        C5792dk.m18518a(activity, jSONObject, splashFocusAdListener);
    }

    public void setDownloadDialogListener(SplashAdDownloadDialogListener splashAdDownloadDialogListener) {
        this.mDownloadDialogListener = splashAdDownloadDialogListener;
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            c5792dk.m18527a(splashAdDownloadDialogListener);
        }
    }

    public Object getAdDataForKey(String str) {
        C5792dk c5792dk = this.mAdProd;
        if (c5792dk != null) {
            return c5792dk.m18540j(str);
        }
        return null;
    }
}
