package com.meishu.sdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.AdSdk;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.SafeAppCompatActivity;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16068b1;
import com.meishu.sdk.core.utils.C16078f;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16122t1;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.ReflectUtil;
import com.meishu.sdk.core.view.MSDialog;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.core.webview.C16160g;
import com.meishu.sdk.core.webview.C16181q;
import com.meishu.sdk.core.webview.C16183s;
import com.meishu.sdk.core.webview.listener.InterfaceC16175f;
import com.meishu.sdk.core.webview.listener.InterfaceC16176g;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.C16231d;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuRewardH5Activity extends SafeAppCompatActivity {
    private static final int DEFAULT_TOTAL_TIME = 15000;
    private static final String TAG = "MeishuRewardH5Activity";
    private static C16233f adSlot;
    private static C16231d nativeAdData;
    private static C16183s wrapper;
    private boolean attachWindow;
    private C15950i bQuery;
    private volatile String curWebUrl;
    private C16122t1 h5ClickChecker;
    private boolean isStarted;
    private Handler mHandler;
    private int mImageCurrentTime;
    private boolean onReward;
    private boolean oneHalfPerformed;
    private boolean oneQuarterPerformed;
    private boolean threeQuarterPerformed;
    private TouchAdContainer touchContainer;
    private int totalTime = 15000;
    private final Runnable updateTime = new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.6
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                MeishuRewardH5Activity.access$1012(MeishuRewardH5Activity.this, 100);
                if (MeishuRewardH5Activity.this.mImageCurrentTime >= MeishuRewardH5Activity.this.totalTime) {
                    MeishuRewardH5Activity.this.onReward = true;
                    MeishuRewardH5Activity.this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
                    MeishuRewardH5Activity.this.runOnUiThread(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.6.1
                        @Override // com.meishu.sdk.core.safe.RunnableC16036l
                        public void safeRun() {
                            super.safeRun();
                            View view = MeishuRewardH5Activity.this.bQuery.m71670b(C15841R.id.ms_reward_content_txt).f59810d;
                            if (view instanceof TextView) {
                                ((TextView) view).setText("恭喜已获得奖励");
                            }
                        }
                    });
                    C16068b1.m71835a(MeishuRewardH5Activity.adSlot, 17);
                    C16068b1.m71835a(MeishuRewardH5Activity.adSlot, 31);
                    MeishuRewardH5Activity.this.sendBroadcast("broadcast_onreward");
                    MeishuRewardH5Activity.this.onImageComplete();
                    MeishuRewardH5Activity.this.mHandler.removeCallbacks(MeishuRewardH5Activity.this.updateTime);
                    return;
                }
                final int i = MeishuRewardH5Activity.this.totalTime - MeishuRewardH5Activity.this.mImageCurrentTime;
                MeishuRewardH5Activity.this.runOnUiThread(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.6.2
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        super.safeRun();
                        MeishuRewardH5Activity.this.updateCountDownText(Math.max(0, (i + 999) / 1000));
                    }
                });
                double d = (MeishuRewardH5Activity.this.mImageCurrentTime * 1.0f) / MeishuRewardH5Activity.this.totalTime;
                if (d < 0.25d || d >= 0.5d) {
                    if (d < 0.5d || d >= 0.75d) {
                        if (d >= 0.75d && d < 1.0d && !MeishuRewardH5Activity.this.threeQuarterPerformed) {
                            MeishuRewardH5Activity.this.ThreeQuarterReport();
                            MeishuRewardH5Activity.this.threeQuarterPerformed = true;
                        }
                    } else if (!MeishuRewardH5Activity.this.oneHalfPerformed) {
                        MeishuRewardH5Activity.this.OneHalfReport();
                        MeishuRewardH5Activity.this.oneHalfPerformed = true;
                    }
                } else if (!MeishuRewardH5Activity.this.oneQuarterPerformed) {
                    MeishuRewardH5Activity.this.OneQuarterReport();
                    MeishuRewardH5Activity.this.oneQuarterPerformed = true;
                }
                MeishuRewardH5Activity.this.mHandler.postDelayed(MeishuRewardH5Activity.this.updateTime, 100L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };

    public static /* synthetic */ int access$1012(MeishuRewardH5Activity meishuRewardH5Activity, int i) {
        int i2 = meishuRewardH5Activity.mImageCurrentTime + i;
        meishuRewardH5Activity.mImageCurrentTime = i2;
        return i2;
    }

    public static void clear() {
        C16183s c16183s = wrapper;
        if (c16183s != null) {
            C16181q.m72065a(c16183s.f60452a);
            try {
                wrapper.f60453b.f60413g = null;
            } catch (Exception unused) {
            }
            try {
                C16160g c16160g = wrapper.f60454c;
                c16160g.getClass();
                try {
                    c16160g.f60414a.clear();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } catch (Exception unused2) {
            }
        }
        wrapper = null;
        adSlot = null;
        nativeAdData = null;
    }

    private void initClickEvent(@NotNull C15950i c15950i) {
        C15950i c15950iM71670b = c15950i.m71670b(C15841R.id.ms_reward_close_button_parent);
        ViewOnClickListenerC16039o viewOnClickListenerC16039o = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.1
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view) {
                try {
                    if (MeishuRewardH5Activity.this.onReward) {
                        MeishuRewardH5Activity.this.sendBroadcast("broadcast_onclosed");
                        MeishuRewardH5Activity.this.finish();
                    } else {
                        C16068b1.m71835a(MeishuRewardH5Activity.adSlot, 18);
                        new MSDialog.Builder(MeishuRewardH5Activity.this).setTitle("完整观看即可获得奖励\n确认要离开吗？").setShowCloseBtn(true).setCanceledOnTouchOutside(false).setNegativeButton("放弃领取", new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.1.2
                            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                            public void safeOnClick(View view2) {
                                super.safeOnClick(view2);
                                C16068b1.m71835a(MeishuRewardH5Activity.adSlot, 19);
                                MeishuRewardH5Activity.this.sendBroadcast("broadcast_onclosed");
                                MeishuRewardH5Activity.this.finish();
                            }
                        }).setPositiveButton("继续浏览", new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.1.1
                            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                            public void safeOnClick(View view2) {
                                super.safeOnClick(view2);
                                C16068b1.m71835a(MeishuRewardH5Activity.adSlot, 20);
                            }
                        }).build().show();
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        View view = c15950iM71670b.f59810d;
        if (view != null) {
            view.setOnClickListener(viewOnClickListenerC16039o);
        }
        C15950i c15950iM71670b2 = c15950i.m71670b(C15841R.id.ms_reward_back_layout);
        ViewOnClickListenerC16039o viewOnClickListenerC16039o2 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.2
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view2) {
                super.safeOnClick(view2);
                if (MeishuRewardH5Activity.wrapper == null || MeishuRewardH5Activity.wrapper.f60452a == null || !MeishuRewardH5Activity.wrapper.f60452a.canGoBack()) {
                    return;
                }
                if (!C16181q.m72068a(MeishuRewardH5Activity.wrapper.f60452a.getUrl())) {
                    MeishuRewardH5Activity.wrapper.f60452a.goBack();
                    return;
                }
                MeishuRewardH5Activity.wrapper.f60452a.goBack();
                try {
                    MeishuRewardH5Activity.wrapper.f60452a.goBack();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        View view2 = c15950iM71670b2.f59810d;
        if (view2 != null) {
            view2.setOnClickListener(viewOnClickListenerC16039o2);
        }
        this.touchContainer.setTouchPositionListener(new TouchPositionListener(nativeAdData) { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.3
            @Override // com.meishu.sdk.core.view.TouchPositionListener
            public boolean onTouch(View view3, MotionEvent motionEvent) {
                if (MeishuRewardH5Activity.wrapper != null && MeishuRewardH5Activity.wrapper.f60453b != null) {
                    MeishuRewardH5Activity.wrapper.f60453b.f60412f = true;
                }
                try {
                    return super.onTouch(view3, motionEvent);
                } finally {
                    if (motionEvent != null && motionEvent.getAction() == 1 && !C16181q.m72068a(MeishuRewardH5Activity.this.curWebUrl)) {
                        LogUtil.dev(MeishuRewardH5Activity.TAG, "touchContainer onClick");
                        if (isClickEvent(motionEvent.getX(), motionEvent.getY()) && MeishuRewardH5Activity.this.h5ClickChecker != null && MeishuRewardH5Activity.this.h5ClickChecker.m71986a(motionEvent.getX(), motionEvent.getY())) {
                            C16078f.m71861a(MeishuRewardH5Activity.nativeAdData, MeishuRewardH5Activity.adSlot);
                            MeishuRewardH5Activity.this.sendBroadcast("broadcast_onclick", true);
                        }
                    }
                }
            }
        });
        wrapper.f60453b.f60413g = new InterfaceC16175f() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.4
            @Override // com.meishu.sdk.core.webview.listener.InterfaceC16175f
            public void onDPStart() {
                C16078f.m71873b(MeishuRewardH5Activity.adSlot, MeishuRewardH5Activity.nativeAdData);
                try {
                    C16068b1.m71836a(MeishuRewardH5Activity.adSlot, 22, 0, MeishuOpenDeepLinkActivity.KEY_DEEP_START);
                } catch (Exception unused) {
                }
            }

            @Override // com.meishu.sdk.core.webview.listener.InterfaceC16175f
            public void onJumpDPRes(boolean z, boolean z2) {
                LogUtil.dev(MeishuRewardH5Activity.TAG, "onJumpDPRes:" + z + " showedSysDialog:" + z2);
                if (z) {
                    C16078f.m71859a(MeishuRewardH5Activity.adSlot, MeishuRewardH5Activity.this, MeishuRewardH5Activity.nativeAdData, z2);
                    try {
                        C16068b1.m71836a(MeishuRewardH5Activity.adSlot, 23, 0, MeishuOpenDeepLinkActivity.KEY_DEEP_START);
                    } catch (Exception unused) {
                    }
                }
            }
        };
    }

    private void initStateByWebView() {
        C16160g c16160g;
        C16183s c16183s = wrapper;
        if (c16183s != null && (c16160g = c16183s.f60454c) != null) {
            c16160g.m72048a(new InterfaceC16176g() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.5
                @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
                public boolean onPageFinished(String str, boolean z, boolean z2, int i) {
                    LogUtil.dev(MeishuRewardH5Activity.TAG, "onPageFinished: " + str + " code:" + i);
                    MeishuRewardH5Activity.this.curWebUrl = str;
                    return true;
                }

                @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
                public void onPageStarted(String str) {
                    MeishuRewardH5Activity.this.runOnUiThread(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardH5Activity.5.1
                        @Override // com.meishu.sdk.core.safe.RunnableC16036l
                        public void safeRun() {
                            super.safeRun();
                            MeishuRewardH5Activity.this.bQuery.m71670b(C15841R.id.ms_reward_back_layout).m71672d(MeishuRewardH5Activity.wrapper.f60452a.canGoBack() ? 0 : 8);
                        }
                    });
                }
            });
        }
        this.bQuery.m71670b(C15841R.id.ms_reward_back_layout).m71672d(wrapper.f60452a.canGoBack() ? 0 : 8);
    }

    public static boolean isValid(String str) {
        try {
            C16183s c16183s = wrapper;
            if (c16183s == null || c16183s.f60452a == null || c16183s.f60453b == null || c16183s.f60454c == null || adSlot == null || nativeAdData == null || TextUtils.isEmpty(str)) {
                return false;
            }
            return str.equals(adSlot.getReq_id());
        } catch (Exception unused) {
            return false;
        }
    }

    private void pause() {
        try {
            this.mHandler.removeCallbacks(this.updateTime);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void resume() {
        try {
            pause();
            if (this.onReward) {
                return;
            }
            this.mHandler.post(this.updateTime);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBroadcast(String str) {
        sendBroadcast(str, false);
    }

    public static void setRewardH5Data(C16183s c16183s, C16231d c16231d) {
        wrapper = c16183s;
        nativeAdData = c16231d;
        adSlot = c16231d != null ? c16231d.f60677i : null;
        updateWebViewContext(AdSdk.getContext() != null ? AdSdk.getContext().getApplicationContext() : null);
        updateMediaViewContext(AdSdk.getContext() != null ? AdSdk.getContext().getApplicationContext() : null);
    }

    private void startReport() {
        try {
            LogUtil.m71801d(TAG, "send onVideoStart");
            if (this.isStarted) {
                return;
            }
            String[] strArr = adSlot.f60696j;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
            this.isStarted = true;
            C16068b1.m71835a(adSlot, 16);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void startUpdateProcess() {
        if (this.mHandler == null) {
            this.mHandler = new Handler();
        }
        startReport();
        this.mHandler.post(this.updateTime);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateCountDownText(int i) {
        this.bQuery.m71670b(C15841R.id.ms_reward_content_txt).m71667a("奖励将于 " + i + " 秒后发放");
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void updateMediaViewContext(Context context) {
        NormalMediaView normalMediaView;
        try {
            C16231d c16231d = nativeAdData;
            if (c16231d != null) {
                InterfaceC16223n0 interfaceC16223n0 = c16231d.f60676h;
                normalMediaView = interfaceC16223n0 instanceof NormalMediaView ? (NormalMediaView) interfaceC16223n0 : null;
            }
            if (normalMediaView != null && (normalMediaView.getContext() instanceof ContextWrapper)) {
                ReflectUtil.setValue(ContextWrapper.class, "mBase", normalMediaView.getContext(), context);
                LogUtil.m71801d(TAG, "update m context");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void updateWebViewContext(Context context) {
        WebView webView;
        try {
            C16183s c16183s = wrapper;
            if (c16183s == null || (webView = c16183s.f60452a) == null || !(webView.getContext() instanceof ContextWrapper)) {
                return;
            }
            ReflectUtil.setValue(ContextWrapper.class, "mBase", wrapper.f60452a.getContext(), context);
            LogUtil.m71801d(TAG, "update w context");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void OneHalfReport() {
        try {
            LogUtil.m71801d(TAG, "send onVideoOneHalf");
            String[] strArr = adSlot.f60698l;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void OneQuarterReport() {
        try {
            LogUtil.m71801d(TAG, "send onVideoOneQuarter");
            String[] strArr = adSlot.f60697k;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void ThreeQuarterReport() {
        try {
            LogUtil.m71801d(TAG, "send onVideoThreeQuarter");
            String[] strArr = adSlot.f60699m;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
    }

    public void onImageComplete() {
        sendBroadcast("broadcast_on_video_complete");
        try {
            LogUtil.m71801d(TAG, "send onVideoComplete");
            String[] strArr = adSlot.f60700n;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        LogUtil.dev(TAG, "onWindowFocusChanged hasWindowFocus:" + z + " attachWindow:" + this.attachWindow);
        boolean z2 = this.attachWindow;
        if (z2 && z) {
            resume();
        } else {
            if (!z2 || z) {
                return;
            }
            pause();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnAttachedToWindow() {
        super.safeOnAttachedToWindow();
        this.attachWindow = true;
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnCreate(Bundle bundle) {
        super.safeOnCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(3330);
        ShakeUtil.getInstance().m72293e();
        setContentView(C15841R.layout.ms_activity_meishu_reward_h5);
        this.touchContainer = (TouchAdContainer) findViewById(C15841R.id.ms_activity_reward_h5_touch_ad_container);
        ViewGroup viewGroup = (ViewGroup) findViewById(C15841R.id.ms_reward_h5_container);
        this.h5ClickChecker = new C16122t1(viewGroup);
        this.bQuery = new C15950i((Activity) this);
        if ((getResources().getConfiguration().uiMode & 48) == 32) {
            View view = this.bQuery.m71670b(C15841R.id.ms_reward_h5_bg).f59810d;
            if (view != null) {
                view.setBackgroundColor(-16777216);
            }
            this.bQuery.m71670b(C15841R.id.ms_reward_back).m71671c(C15841R.drawable.ms_ic_back_white);
        } else {
            View view2 = this.bQuery.m71670b(C15841R.id.ms_reward_h5_bg).f59810d;
            if (view2 != null) {
                view2.setBackgroundColor(-1);
            }
            this.bQuery.m71670b(C15841R.id.ms_reward_back).m71671c(C15841R.drawable.ms_ic_back_black);
        }
        initClickEvent(this.bQuery);
        this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
        C15950i c15950iM71670b = this.bQuery.m71666a(C15841R.id.ms_include_ad_tag).m71670b(C15841R.id.ms_img_meishu_ad_tag);
        int i = C15841R.drawable.ms_bg_alpha_rect_40_radius4;
        View view3 = c15950iM71670b.f59810d;
        if (view3 != null) {
            if (i != 0) {
                view3.setBackgroundResource(i);
            } else {
                view3.setBackgroundDrawable(null);
            }
        }
        C16233f c16233f = adSlot;
        if (c16233f != null && !TextUtils.isEmpty(c16233f.getFromLogo())) {
            this.bQuery.m71666a(C15841R.id.ms_include_ad_tag).m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(adSlot.getFromLogo(), false);
            this.bQuery.m71666a(C15841R.id.ms_include_ad_tag_end).m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(adSlot.getFromLogo(), false);
        }
        updateWebViewContext(this);
        initStateByWebView();
        viewGroup.addView(wrapper.f60452a, new RelativeLayout.LayoutParams(-1, -1));
        long j = adSlot.f60695i * 1000;
        if (j > 0) {
            this.totalTime = (int) j;
        } else {
            this.totalTime = 15000;
        }
        updateCountDownText(this.totalTime / 1000);
        sendBroadcast("broadcast_on_video_start");
        startUpdateProcess();
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnDestroy() {
        super.safeOnDestroy();
        C16068b1.m71835a(adSlot, 21);
        clear();
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.updateTime);
            this.mHandler = null;
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnDetachedFromWindow() {
        super.safeOnDetachedFromWindow();
        this.attachWindow = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBroadcast(String str, boolean z) {
        Intent intent = new Intent();
        intent.setAction(str);
        if (z) {
            intent.putExtra("clk_act_type", 1);
            intent.putExtra("clk_power", 0);
            intent.putExtra("image_width", 0);
            intent.putExtra("image_height", 0);
        }
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }
}
