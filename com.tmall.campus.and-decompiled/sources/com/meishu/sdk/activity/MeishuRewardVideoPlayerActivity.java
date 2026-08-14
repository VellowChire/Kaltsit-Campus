package com.meishu.sdk.activity;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.bquery.C15950i;
import com.meishu.sdk.core.cache.C15953a;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.p1175ad.AdSlot;
import com.meishu.sdk.core.p1175ad.AdType;
import com.meishu.sdk.core.p1175ad.BaseAdSlot;
import com.meishu.sdk.core.p1175ad.IAd;
import com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener;
import com.meishu.sdk.core.safe.DialogInterfaceOnClickListenerC16026b;
import com.meishu.sdk.core.safe.RunnableC16036l;
import com.meishu.sdk.core.safe.SafeAppCompatActivity;
import com.meishu.sdk.core.safe.ViewOnClickListenerC16039o;
import com.meishu.sdk.core.service.AbstractC16040a;
import com.meishu.sdk.core.service.C16043d;
import com.meishu.sdk.core.utils.C16062a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.C16068b1;
import com.meishu.sdk.core.utils.C16084h;
import com.meishu.sdk.core.utils.C16087i;
import com.meishu.sdk.core.utils.C16088i0;
import com.meishu.sdk.core.utils.C16091j0;
import com.meishu.sdk.core.utils.C16099m;
import com.meishu.sdk.core.utils.C16110p1;
import com.meishu.sdk.core.utils.C16126v;
import com.meishu.sdk.core.utils.C16135y0;
import com.meishu.sdk.core.utils.DownloadDialogBean;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.LogUtil;
import com.meishu.sdk.core.utils.SdkHandler;
import com.meishu.sdk.core.view.DownloadView;
import com.meishu.sdk.core.view.NoNavigationDialog;
import com.meishu.sdk.core.view.TouchAdContainer;
import com.meishu.sdk.core.view.TouchPositionListener;
import com.meishu.sdk.core.view.gif.GifImageView;
import com.meishu.sdk.core.webview.C16160g;
import com.meishu.sdk.core.webview.C16178n;
import com.meishu.sdk.core.webview.C16179o;
import com.meishu.sdk.core.webview.C16180p;
import com.meishu.sdk.core.webview.C16181q;
import com.meishu.sdk.core.webview.C16183s;
import com.meishu.sdk.core.webview.InterfaceC16163j;
import com.meishu.sdk.core.webview.jsbridge.bean.GetDeviceInfoResBean;
import com.meishu.sdk.core.webview.jsbridge.util.C16167a;
import com.meishu.sdk.core.webview.listener.C16171b;
import com.meishu.sdk.core.webview.listener.InterfaceC16176g;
import com.meishu.sdk.meishu_ad.InterfaceC16223n0;
import com.meishu.sdk.meishu_ad.nativ.C16233f;
import com.meishu.sdk.meishu_ad.nativ.C16233f.a;
import com.meishu.sdk.meishu_ad.nativ.NormalMediaView;
import com.meishu.sdk.meishu_ad.reward.CircleProcessBar;
import com.meishu.sdk.platform.p1179ms.C16460a;
import com.meishu.sdk.platform.p1179ms.InterfaceC16465c;
import com.meishu.sdk.platform.p1179ms.recycler.C16485b;
import com.meishu.sdk.platform.p1179ms.splash.ShakeResult;
import com.meishu.sdk.platform.p1179ms.splash.ShakeUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import mtopsdk.common.util.SymbolExpUtil;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes5.dex */
public class MeishuRewardVideoPlayerActivity extends SafeAppCompatActivity {
    public static final String Action_text = "Action_text";
    public static final String Ad_content = "Ad_content";
    public static final String Ad_icon_url = "Ad_icon_url";
    public static final String Ad_title = "Ad_title";
    public static final String Ad_type = "Ad_type";
    public static final String Clickable_range = "Clickable_range";
    public static final String Clk_type = "clk_type";
    public static final String Close_btn = "Close_btn";
    public static final String Event_url = "event_url";
    public static final String From_logo = "From_logo";
    public static final String Image_src = "Image_src";
    public static final String Interaction_type = "Interaction_type";
    public static final String Power_count = "power_count";
    public static final String Power_delay = "power_delay";
    public static final String Power_index = "power_index";
    public static final String Power_index2 = "Power_index2";
    public static final String Reward_tmp_id = "reward_tmp_id";
    public static final String Reward_tmp_time = "reward_tmp_time";
    public static final String Reward_tmp_type = "reward_tmp_type";
    public static final String Reward_tmp_url = "reward_tmp_url";
    private static final String TAG = "MeishuRewardVideoPlayer";
    public static final String Video_complete_key = "Video_complete_key";
    public static final String Video_cover = "Video_cover";
    public static final String Video_endcover = "Video_endcover";
    public static final String Video_keep_time = "Video_keep_time";
    public static final String Video_mute_key = "Video_mute_key";
    public static final String Video_one_half_key = "Video_one_half_key";
    public static final String Video_one_quarter_key = "Video_one_quarter_key";
    public static final String Video_pause_key = "Video_pause_key";
    public static final String Video_replay_key = "Video_replay_key";
    public static final String Video_resume_key = "Video_resume_key";
    public static final String Video_start_key = "Video_start_key";
    public static final String Video_three_quarter_key = "Video_three_quarter_key";
    public static final String Video_unmute_key = "Video_unmute_key";
    public static final String Web_temp_id = "web_temp_id";
    public static final String Web_temp_url = "web_temp_url";

    /* JADX INFO: renamed from: ad */
    private static InterfaceC16465c f59769ad = null;
    private static DownloadDialogBean downloadBean = null;
    public static final String local_ad_id_key = "local_ad_id_key";
    public static final String orientation_key = "orientation_key";
    public static InterfaceC16223n0 rewardMediaView;
    private String actionText;
    private int adType;
    private C15950i bQuery;
    private volatile boolean calledRewardError;
    private boolean canDisplayNewRewardTemp;
    private boolean canDisplayRewardTemp;
    private int clkActType;
    private int clkPower;
    private int clk_type;
    private String[] eventUrl;
    private boolean hasExposed;
    private int imageHeight;
    private int imageWidth;
    private String image_src;
    private int interaction_type;
    private boolean isActivityPause;
    private boolean isHideShakeView;
    private volatile Boolean isImgSuccess;
    private volatile boolean isRewardComplete;
    private volatile boolean isRewardTimeOver;
    private boolean isShake;
    private boolean isShakeInit;
    private volatile boolean isStarted;
    private boolean isWebStarted;
    private volatile boolean keepTimeFinish;
    private String localAdId;
    private Handler mHandler;
    private int mImageCurrentTime;
    private long mVideoTotalTime;
    private NormalMediaView mediaView;
    private ViewGroup mediaViewContainer;
    private boolean onCompletedInvoked;
    private boolean onReward;
    private boolean oneHalfPerformed;
    private boolean oneQuarterPerformed;
    private int power_count;
    private int power_delay;
    private int power_index;
    private int power_index2;
    private CircleProcessBar processBar;
    private GifImageView rewardImageview;
    private int rewardTmpId;
    private volatile Boolean rewardTmpLoadRes;
    private int rewardTmpTime;
    private int rewardTmpType;
    private String rewardTmpUrl;
    private C16183s rewardTmpWrapper;
    private int shakeId;
    private GifImageView shakeImageView;
    private ShakeResult shakeResult;
    private boolean threeQuarterPerformed;
    private TouchAdContainer touchContainer;
    private volatile Boolean videoLoaded;
    private String[] video_close;
    private String[] video_complete;
    private String video_cover;
    private String video_endcover;
    private long video_keep_time;
    private String[] video_mute;
    private String[] video_one_half;
    private String[] video_one_quarter;
    private String[] video_pause;
    private String[] video_replay;
    private String[] video_resume;
    private String[] video_skip;
    private String[] video_start;
    private String[] video_three_quarter;
    private String[] video_unmute;
    private int webTempId;
    private String webTempUrl;
    private RelativeLayout webviewContainer;
    private static List<IAd> baseFullScreenVideoAdList = new ArrayList();
    private static boolean isMute = false;
    private int close_btn = 1;
    private boolean isAdExposed = false;
    private boolean isFirstInitClkType = true;
    private volatile boolean isCalledStartRender = false;
    private boolean hasImageComplete = false;
    private volatile boolean receiveShakeOrderFromJs = false;
    private int totalTime = 15000;
    private Runnable updateTime = new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.14
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            try {
                MeishuRewardVideoPlayerActivity.access$5412(MeishuRewardVideoPlayerActivity.this, 100);
                MeishuRewardVideoPlayerActivity.this.processBar.m72108a(MeishuRewardVideoPlayerActivity.this.mImageCurrentTime);
                MeishuRewardVideoPlayerActivity.this.notifyVideoProgress(r0.totalTime, MeishuRewardVideoPlayerActivity.this.mImageCurrentTime);
                if (MeishuRewardVideoPlayerActivity.this.mImageCurrentTime >= MeishuRewardVideoPlayerActivity.this.totalTime) {
                    if (!MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp || !MeishuRewardVideoPlayerActivity.this.isShowedRewardTemp()) {
                        MeishuRewardVideoPlayerActivity.this.onReward = true;
                        MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
                        MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
                        MeishuRewardVideoPlayerActivity.this.processBar.setVisibility(8);
                        MeishuRewardVideoPlayerActivity.this.rewardBroadcast();
                    }
                    MeishuRewardVideoPlayerActivity.this.onImageComplete();
                    MeishuRewardVideoPlayerActivity.this.mHandler.removeCallbacks(MeishuRewardVideoPlayerActivity.this.updateTime);
                    return;
                }
                int unused = MeishuRewardVideoPlayerActivity.this.totalTime;
                int unused2 = MeishuRewardVideoPlayerActivity.this.mImageCurrentTime;
                double d = (MeishuRewardVideoPlayerActivity.this.mImageCurrentTime * 1.0f) / MeishuRewardVideoPlayerActivity.this.totalTime;
                if (d < 0.25d || d >= 0.5d) {
                    if (d < 0.5d || d >= 0.75d) {
                        if (d >= 0.75d && d < 1.0d && !MeishuRewardVideoPlayerActivity.this.threeQuarterPerformed) {
                            MeishuRewardVideoPlayerActivity.this.ThreeQuarterReport();
                            MeishuRewardVideoPlayerActivity.this.threeQuarterPerformed = true;
                        }
                    } else if (!MeishuRewardVideoPlayerActivity.this.oneHalfPerformed) {
                        MeishuRewardVideoPlayerActivity.this.OneHalfReport();
                        MeishuRewardVideoPlayerActivity.this.oneHalfPerformed = true;
                    }
                } else if (!MeishuRewardVideoPlayerActivity.this.oneQuarterPerformed) {
                    MeishuRewardVideoPlayerActivity.this.OneQuarterReport();
                    MeishuRewardVideoPlayerActivity.this.oneQuarterPerformed = true;
                }
                MeishuRewardVideoPlayerActivity.this.mHandler.postDelayed(MeishuRewardVideoPlayerActivity.this.updateTime, 100L);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    };
    public InterfaceC16223n0.b keepTimeFinishListener = new InterfaceC16223n0.b() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.19
        @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0.b
        public void onKeepTimeFinished() {
            MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
            meishuRewardVideoPlayerActivity.notifyVideoProgress(meishuRewardVideoPlayerActivity.mVideoTotalTime, MeishuRewardVideoPlayerActivity.this.mVideoTotalTime);
            if ((MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp && MeishuRewardVideoPlayerActivity.this.isShowedRewardTemp()) || MeishuRewardVideoPlayerActivity.this.keepTimeFinish) {
                return;
            }
            MeishuRewardVideoPlayerActivity.this.keepTimeFinish = true;
            MeishuRewardVideoPlayerActivity.this.onReward = true;
            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
            MeishuRewardVideoPlayerActivity.this.processBar.setVisibility(8);
            MeishuRewardVideoPlayerActivity.this.rewardBroadcast();
        }
    };
    private Runnable updateProcessRunnable = new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.20
        @Override // com.meishu.sdk.core.safe.RunnableC16036l
        public void safeRun() {
            if (MeishuRewardVideoPlayerActivity.this.onCompletedInvoked || MeishuRewardVideoPlayerActivity.this.mediaView == null) {
                return;
            }
            int currentPosition = MeishuRewardVideoPlayerActivity.this.mediaView.getCurrentPosition();
            MeishuRewardVideoPlayerActivity.this.processBar.m72108a(currentPosition);
            MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
            meishuRewardVideoPlayerActivity.notifyVideoProgress(meishuRewardVideoPlayerActivity.mVideoTotalTime, currentPosition);
            MeishuRewardVideoPlayerActivity.this.mHandler.postDelayed(this, 100L);
        }
    };
    private final C16171b jsEventListener = new C16171b() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.22
        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public void dismissAd() {
            MeishuRewardVideoPlayerActivity.this.closeAdOrActivity();
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public String getActivityState() {
            return MeishuRewardVideoPlayerActivity.this.isActivityPause ? "pause" : "resume";
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public String getDeviceInfo() {
            int iM71931b;
            try {
                iM71931b = (int) C16099m.m71931b(MeishuRewardVideoPlayerActivity.this, C16135y0.m72030m(r0));
            } catch (Exception unused) {
                iM71931b = 0;
            }
            MeishuRewardVideoPlayerActivity.this.initClkType();
            return C16126v.f60327a.toJson(GetDeviceInfoResBean.make(iM71931b, C16084h.m71898d(MeishuRewardVideoPlayerActivity.this.clk_type), C16084h.m71899e(MeishuRewardVideoPlayerActivity.this.clk_type), null));
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public boolean isAppBackground() {
            return !C16043d.m71787a();
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public boolean isSoundsOpen() {
            if (MeishuRewardVideoPlayerActivity.this.image_src == null && MeishuRewardVideoPlayerActivity.this.mediaView != null) {
                return !MeishuRewardVideoPlayerActivity.this.mediaView.f60659w;
            }
            return false;
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public void notifyRewarded() {
            MeishuRewardVideoPlayerActivity.this.mNotifyRewarded();
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public boolean setShakeOrTurnState(boolean z) {
            MeishuRewardVideoPlayerActivity.this.receiveShakeOrderFromJs = true;
            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_shake_root_view).m71672d(8);
            if (MeishuRewardVideoPlayerActivity.this.shakeResult == null && C16084h.m71897c(MeishuRewardVideoPlayerActivity.this.clk_type)) {
                MeishuRewardVideoPlayerActivity.this.initClkType();
                if (z) {
                    MeishuRewardVideoPlayerActivity.this.startShakeAndTurn(true);
                    return MeishuRewardVideoPlayerActivity.this.isShake;
                }
                ShakeUtil.getInstance().m72293e();
            }
            return false;
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public void setSoundsOpen(boolean z) {
            if (MeishuRewardVideoPlayerActivity.this.image_src == null && MeishuRewardVideoPlayerActivity.this.mediaView != null) {
                if (z) {
                    MeishuRewardVideoPlayerActivity.this.mediaView.m72098j();
                } else {
                    MeishuRewardVideoPlayerActivity.this.mediaView.m72095g();
                }
            }
        }

        @Override // com.meishu.sdk.core.webview.listener.C16171b, com.meishu.sdk.core.webview.listener.InterfaceC16173d
        public void setVideoPlayState(boolean z) {
            if (z) {
                MeishuRewardVideoPlayerActivity.this.resumeCountDown(true);
            } else {
                MeishuRewardVideoPlayerActivity.this.removeCountDown();
            }
            if (MeishuRewardVideoPlayerActivity.this.mediaView == null) {
                return;
            }
            if (!z) {
                MeishuRewardVideoPlayerActivity.this.mediaView.pause();
            } else if (MeishuRewardVideoPlayerActivity.this.mediaView.getPlayState() == 0) {
                MeishuRewardVideoPlayerActivity.this.mediaView.start();
            } else {
                MeishuRewardVideoPlayerActivity.this.mediaView.resume();
            }
        }
    };
    private final AbstractC16040a appStateListener = new AbstractC16040a() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.23
        @Override // com.meishu.sdk.core.service.InterfaceC16044e
        public boolean onAppStateUpdate(boolean z) {
            try {
            } catch (Throwable th) {
                th.printStackTrace();
            }
            if (!MeishuRewardVideoPlayerActivity.this.isShowedRewardTemp() || !MeishuRewardVideoPlayerActivity.this.isCalledStartRender) {
                return true;
            }
            WebView webView = MeishuRewardVideoPlayerActivity.this.rewardTmpWrapper != null ? MeishuRewardVideoPlayerActivity.this.rewardTmpWrapper.f60452a : null;
            if (webView == null) {
                return true;
            }
            if (z) {
                C16167a.m72054a(webView, "notifyH5EnterForeground", "");
            } else {
                C16167a.m72054a(webView, "notifyH5EnterBackground", "");
            }
            return true;
        }
    };

    public static /* synthetic */ int access$5412(MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity, int i) {
        int i2 = meishuRewardVideoPlayerActivity.mImageCurrentTime + i;
        meishuRewardVideoPlayerActivity.mImageCurrentTime = i2;
        return i2;
    }

    private void applyCloseBtnVisibility() {
        int i = this.close_btn;
        if (i == 0) {
            this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
            this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(8);
        } else if (i == 2) {
            this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(0);
            this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(8);
        } else {
            this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
            this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
        }
    }

    public static void clearRewardMediaView() {
        rewardMediaView = null;
    }

    private void clearRewardTmp() {
        try {
            C16183s c16183s = this.rewardTmpWrapper;
            if (c16183s != null) {
                C16181q.m72065a(c16183s.f60452a);
                try {
                    this.rewardTmpWrapper.f60453b.f60413g = null;
                } catch (Exception unused) {
                }
                try {
                    C16160g c16160g = this.rewardTmpWrapper.f60454c;
                    c16160g.getClass();
                    try {
                        c16160g.f60414a.clear();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } catch (Exception unused2) {
                }
            }
            this.rewardTmpWrapper = null;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void closeAdOrActivity() {
        sendBroadcast("broadcast_onclosed", false);
        finish();
    }

    private void closeWebView() {
        try {
            RelativeLayout relativeLayout = this.webviewContainer;
            if (relativeLayout != null) {
                WebView webView = (WebView) relativeLayout.getChildAt(0);
                this.webviewContainer.removeAllViews();
                this.webviewContainer.setVisibility(8);
                C16181q.m72065a(webView);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private byte[] getImageBytes(Context context, int i) {
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[4096];
            while (true) {
                int i2 = inputStreamOpenRawResource.read(bArr);
                if (-1 == i2) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i2);
            }
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private int getTempId() {
        return this.canDisplayNewRewardTemp ? this.webTempId : this.rewardTmpId;
    }

    private String getTempUrl() {
        return this.canDisplayNewRewardTemp ? this.webTempUrl : this.rewardTmpUrl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0017 A[Catch: Exception -> 0x0015, TryCatch #0 {Exception -> 0x0015, blocks: (B:4:0x0008, B:6:0x0013, B:9:0x0017, B:11:0x001f), top: B:16:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getVideoRewardTotalTime(long j) {
        int duration = 15000;
        if (j > 0) {
            try {
                if (j < this.mediaView.getDuration()) {
                    duration = (int) j;
                } else if (this.mediaView.getDuration() > 0) {
                    duration = this.mediaView.getDuration();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return duration;
    }

    private void handleDownloadView(int i) {
        if (i != 1) {
            return;
        }
        try {
            if (downloadBean == null) {
                return;
            }
            TextView textView = (TextView) findViewById(C15841R.id.ms_download_layer_textview);
            textView.setVisibility(0);
            DownloadView.bindClickableDownloadInfo(textView, downloadBean);
            textView.setOnTouchListener(new View.OnTouchListener() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.21
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    return !MeishuRewardVideoPlayerActivity.this.isAdExposed;
                }
            });
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideNonCreativeElements() {
        this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_reward_voice_button).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_video_playing_ad_info_container).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_ad_info_container).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_include_ad_tag).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_include_ad_tag_end).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_download_layer_textview).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_shake_root_view).m71672d(8);
        CircleProcessBar circleProcessBar = this.processBar;
        if (circleProcessBar != null) {
            circleProcessBar.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideShakeView() {
        LogUtil.m71802e(TAG, "showRewardWeb, pauseVideo");
        this.isHideShakeView = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initClkType() {
        if (this.isFirstInitClkType) {
            this.isFirstInitClkType = false;
            C16084h.m71895a();
            this.clk_type = C16084h.m71894a(this.clk_type, this.adType);
        }
    }

    private void initShakeAndTurn(boolean z) {
        try {
            TextView textView = (TextView) findViewById(C15841R.id.ms_shake_text_bottom);
            final LinearLayout linearLayout = (LinearLayout) findViewById(C15841R.id.ms_shake_root_view);
            int i = this.adType;
            AdType adType = AdType.REWARD;
            if (i == adType.value()) {
                if (C16084h.m71898d(this.clk_type)) {
                    if (this.interaction_type == 1) {
                        textView.setText("摇一摇或点击下载三方应用");
                    } else {
                        textView.setText("摇一摇或点击查看详情");
                    }
                } else if (C16084h.m71899e(this.clk_type)) {
                    if (this.interaction_type == 1) {
                        textView.setText("扭一扭或点击下载三方应用");
                    } else {
                        textView.setText("扭一扭或点击查看详情");
                    }
                }
                adType.value();
                C16084h.m71895a();
                int iM71894a = C16084h.m71894a(this.clk_type, adType.value());
                this.clk_type = iM71894a;
                if (C16084h.m71897c(iM71894a)) {
                    this.isShake = true;
                    if (!z) {
                        linearLayout.setVisibility(0);
                    }
                    byte[] imageBytes = getImageBytes(this, C15841R.raw.ms_new_shake);
                    if (imageBytes != null && imageBytes.length > 0) {
                        this.shakeImageView.setBytes(imageBytes, 1);
                        this.shakeImageView.startAnimation();
                    }
                    if (this.shakeId == 0) {
                        this.shakeId = ShakeUtil.getInstance().m72289b();
                    }
                    int iM71896b = C16084h.m71896b(this.clk_type);
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    ShakeUtil.getInstance().m72283a(this.power_index2, this.power_index, iM71896b, this.power_delay, this.power_count, this.shakeId, 0, new ShakeUtil.InterfaceC16509c() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.11
                        @Override // com.meishu.sdk.platform.p1179ms.splash.ShakeUtil.InterfaceC16509c
                        public void onShake(int i2, boolean z2, int i3, ShakeResult shakeResult) {
                            try {
                                MeishuRewardVideoPlayerActivity.this.clkActType = i2;
                                MeishuRewardVideoPlayerActivity.this.clkPower = i3;
                                if (shakeResult != null) {
                                    shakeResult.setTotalTurnTime(System.currentTimeMillis() - jCurrentTimeMillis);
                                }
                                MeishuRewardVideoPlayerActivity.this.shakeResult = shakeResult;
                                MeishuRewardVideoPlayerActivity.this.onClick();
                                if (MeishuRewardVideoPlayerActivity.this.shakeImageView != null) {
                                    MeishuRewardVideoPlayerActivity.this.shakeImageView.clear();
                                    linearLayout.setVisibility(8);
                                }
                                ShakeUtil.getInstance().m72282a(MeishuRewardVideoPlayerActivity.this.shakeId);
                                MeishuRewardVideoPlayerActivity.this.notifyH5ActionShakeOrTurn();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    });
                    ShakeUtil.getInstance().m72287a(true);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initWebView(long j) {
        boolean z = this.canDisplayRewardTemp;
        if (!z && !this.canDisplayNewRewardTemp) {
            this.rewardTmpLoadRes = Boolean.FALSE;
            return;
        }
        if (z && this.rewardTmpType == 2 && ((long) this.rewardTmpTime) * 1000 > j) {
            this.rewardTmpLoadRes = Boolean.FALSE;
            return;
        }
        SdkHandler.getInstance().postDelay(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.7
            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                super.safeRun();
                if (MeishuRewardVideoPlayerActivity.this.rewardTmpLoadRes == null) {
                    MeishuRewardVideoPlayerActivity.this.rewardTmpLoadRes = Boolean.FALSE;
                    MeishuRewardVideoPlayerActivity.this.onLoadRewardTmpRes(false);
                }
            }
        }, this.canDisplayNewRewardTemp ? 2000L : C3774b.f5560a);
        C16181q c16181q = new C16181q();
        c16181q.f60448g = new InterfaceC16163j() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.8
            @Override // com.meishu.sdk.core.webview.InterfaceC16163j
            public void onCloseWebView() {
                MeishuRewardVideoPlayerActivity.this.resumeUI();
            }

            @Override // com.meishu.sdk.core.webview.InterfaceC16163j
            public void onRewardSuccess() {
                MeishuRewardVideoPlayerActivity.this.mNotifyRewarded();
            }

            public void onWebClicked() {
            }

            @Override // com.meishu.sdk.core.webview.InterfaceC16163j
            public void onWebReady(boolean z2) {
                if (MeishuRewardVideoPlayerActivity.this.rewardTmpLoadRes != null) {
                    return;
                }
                final WebView webView = MeishuRewardVideoPlayerActivity.this.rewardTmpWrapper != null ? MeishuRewardVideoPlayerActivity.this.rewardTmpWrapper.f60452a : null;
                if (webView == null) {
                    MeishuRewardVideoPlayerActivity.this.rewardTmpLoadRes = Boolean.FALSE;
                    MeishuRewardVideoPlayerActivity.this.onLoadRewardTmpRes(false);
                    return;
                }
                if (MeishuRewardVideoPlayerActivity.this.onReward) {
                    MeishuRewardVideoPlayerActivity.this.rewardTmpLoadRes = Boolean.FALSE;
                    MeishuRewardVideoPlayerActivity.this.onLoadRewardTmpRes(false);
                    return;
                }
                MeishuRewardVideoPlayerActivity.this.rewardTmpLoadRes = Boolean.valueOf(z2);
                if (z2) {
                    MeishuRewardVideoPlayerActivity.this.isWebStarted = true;
                    MeishuRewardVideoPlayerActivity.this.webviewContainer.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.8.1
                        @Override // com.meishu.sdk.core.safe.RunnableC16036l
                        public void safeRun() {
                            if (webView.getParent() != null) {
                                return;
                            }
                            MeishuRewardVideoPlayerActivity.this.webviewContainer.setVisibility(0);
                            if (!MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp) {
                                MeishuRewardVideoPlayerActivity.this.pauseVideo();
                                MeishuRewardVideoPlayerActivity.this.showProgressBar();
                                MeishuRewardVideoPlayerActivity.this.hideShakeView();
                            }
                            if (MeishuRewardVideoPlayerActivity.this.isShake && MeishuRewardVideoPlayerActivity.this.canDisplayRewardTemp) {
                                MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_shake_root_view).m71672d(8);
                                ShakeUtil.getInstance().m72293e();
                            }
                            if (MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp) {
                                MeishuRewardVideoPlayerActivity.this.hideNonCreativeElements();
                            }
                            MeishuRewardVideoPlayerActivity.this.webviewContainer.addView(webView, -1, -1);
                            MeishuRewardVideoPlayerActivity.this.notifyH5StartRender();
                            MeishuRewardVideoPlayerActivity.this.onLoadRewardTmpRes(true);
                        }
                    });
                } else {
                    MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
                    meishuRewardVideoPlayerActivity.onLoadRewardTmpRes(meishuRewardVideoPlayerActivity.rewardTmpLoadRes.booleanValue());
                }
            }
        };
        C16043d.m71785a(this.appStateListener);
        String tempUrl = getTempUrl();
        InterfaceC16465c interfaceC16465c = f59769ad;
        InterfaceC16176g interfaceC16176g = new InterfaceC16176g() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.9
            @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
            public boolean onPageFinished(String str, boolean z2, boolean z3, int i) {
                return false;
            }

            @Override // com.meishu.sdk.core.webview.listener.InterfaceC16176g
            public void onPageStarted(String str) {
            }
        };
        C16171b c16171b = this.jsEventListener;
        C16183s c16183s = null;
        try {
            C16178n c16178n = new C16178n();
            c16178n.f60434a = 0;
            C16183s c16183sM72058a = C16179o.m72063a(tempUrl) ? C16179o.m72058a(this, tempUrl, interfaceC16465c, c16178n, interfaceC16176g, new C16180p(c16181q, c16171b, interfaceC16465c, this)) : null;
            if (c16183sM72058a != null) {
                c16181q.f60442a = c16183sM72058a.f60452a;
            }
            c16183s = c16183sM72058a;
        } catch (Throwable th) {
            th.printStackTrace();
            interfaceC16176g.onPageFinished(tempUrl, true, false, -1);
        }
        this.rewardTmpWrapper = c16183s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isGif(byte[] bArr) {
        byte[] bArr2;
        try {
            bArr2 = new byte[4];
            System.arraycopy(bArr, 0, bArr2, 0, 4);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return new BigInteger(1, bArr2).toString(16).startsWith("47494638");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isLoadingRes() {
        return this.image_src != null ? this.isImgSuccess == null : this.videoLoaded == null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isNewRewardTempDisplay() {
        return this.canDisplayNewRewardTemp && isShowedRewardTemp();
    }

    private boolean isNewRewardTempLoadingOrSuccess() {
        return (!this.canDisplayNewRewardTemp || this.rewardTmpWrapper == null || Boolean.FALSE.equals(this.rewardTmpLoadRes)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowedRewardTemp() {
        RelativeLayout relativeLayout = this.webviewContainer;
        return relativeLayout != null && relativeLayout.getVisibility() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void jumpEndCover(String str) {
        NormalMediaView normalMediaView = this.mediaView;
        if (normalMediaView != null) {
            normalMediaView.f60627O = true;
            normalMediaView.m72100l();
            normalMediaView.m72094f();
        }
        this.onCompletedInvoked = true;
        this.onReward = true;
        showEndCoverUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadImageError() {
        Boolean bool = Boolean.FALSE;
        this.isImgSuccess = bool;
        this.videoLoaded = bool;
        if ((this.canDisplayRewardTemp && this.rewardTmpType == 1 && (this.rewardTmpLoadRes == null || Boolean.TRUE.equals(this.rewardTmpLoadRes))) || this.calledRewardError) {
            return;
        }
        this.calledRewardError = true;
        sendBroadcast("broadcast_on_video_error", false);
        for (int i = 0; i < baseFullScreenVideoAdList.size(); i++) {
            try {
                C16460a c16460a = (C16460a) baseFullScreenVideoAdList.get(i);
                if (c16460a != null) {
                    clearRewardMediaView();
                    c16460a.f61140a = null;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        finish();
    }

    private void loadRewardImage() {
        try {
            this.rewardImageview = (GifImageView) findViewById(C15841R.id.ms_reward_ad_image);
            findViewById(C15841R.id.ms_reward_voice_button).setVisibility(8);
            SdkHandler.getInstance().postDelay(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.12
                @Override // com.meishu.sdk.core.safe.RunnableC16036l
                public void safeRun() {
                    if (MeishuRewardVideoPlayerActivity.this.isImgSuccess == null) {
                        MeishuRewardVideoPlayerActivity.this.isRewardTimeOver = true;
                        MeishuRewardVideoPlayerActivity.this.loadImageError();
                    }
                }
            }, C3774b.f5560a);
            C15953a.m71680a(this.image_src, new InterfaceC16134y() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.13
                @Override // com.meishu.sdk.core.utils.InterfaceC16134y
                public void onFailure(@NotNull IOException iOException) {
                    MeishuRewardVideoPlayerActivity.this.loadImageError();
                }

                @Override // com.meishu.sdk.core.utils.InterfaceC16134y
                public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
                    int gifWidth;
                    int gifHeight;
                    try {
                        if (!httpResponse.isSuccessful()) {
                            MeishuRewardVideoPlayerActivity.this.loadImageError();
                            return;
                        }
                        byte[] responseBody = httpResponse.getResponseBody();
                        if (responseBody == null || responseBody.length <= 0) {
                            MeishuRewardVideoPlayerActivity.this.loadImageError();
                            return;
                        }
                        if (responseBody.length >= C16091j0.m71921a()) {
                            MeishuRewardVideoPlayerActivity.this.loadImageError();
                            return;
                        }
                        if (MeishuRewardVideoPlayerActivity.this.isRewardTimeOver) {
                            return;
                        }
                        MeishuRewardVideoPlayerActivity.this.isImgSuccess = Boolean.TRUE;
                        if (!MeishuRewardVideoPlayerActivity.this.isGif(responseBody)) {
                            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                            if (bitmapDecodeByteArray == null) {
                                MeishuRewardVideoPlayerActivity.this.loadImageError();
                                return;
                            }
                            int width = bitmapDecodeByteArray.getWidth();
                            int height = bitmapDecodeByteArray.getHeight();
                            MeishuRewardVideoPlayerActivity.this.rewardImageview.setImageBitmap(bitmapDecodeByteArray);
                            gifWidth = width;
                            gifHeight = height;
                        } else if (MeishuRewardVideoPlayerActivity.this.rewardImageview != null) {
                            MeishuRewardVideoPlayerActivity.this.rewardImageview.setBytes(responseBody);
                            gifWidth = MeishuRewardVideoPlayerActivity.this.rewardImageview.getGifWidth();
                            gifHeight = MeishuRewardVideoPlayerActivity.this.rewardImageview.getGifHeight();
                            MeishuRewardVideoPlayerActivity.this.rewardImageview.startAnimation();
                        } else {
                            gifWidth = 0;
                            gifHeight = 0;
                        }
                        MeishuRewardVideoPlayerActivity.this.imageWidth = gifWidth;
                        MeishuRewardVideoPlayerActivity.this.imageHeight = gifHeight;
                        DisplayMetrics displayMetrics = MeishuRewardVideoPlayerActivity.this.getResources().getDisplayMetrics();
                        ViewGroup.LayoutParams layoutParams = MeishuRewardVideoPlayerActivity.this.rewardImageview.getLayoutParams();
                        int i = displayMetrics.widthPixels;
                        layoutParams.width = i;
                        if (gifWidth <= 0 || gifHeight <= 0) {
                            layoutParams.height = displayMetrics.heightPixels - 100;
                        } else {
                            layoutParams.height = Math.min((i * gifHeight) / gifWidth, displayMetrics.heightPixels - 100);
                        }
                        MeishuRewardVideoPlayerActivity.this.rewardImageview.setLayoutParams(layoutParams);
                        long j = MeishuRewardVideoPlayerActivity.this.video_keep_time * 1000;
                        if (j > 0) {
                            MeishuRewardVideoPlayerActivity.this.totalTime = (int) j;
                        } else {
                            MeishuRewardVideoPlayerActivity.this.totalTime = 15000;
                        }
                        if (MeishuRewardVideoPlayerActivity.this.rewardTmpType == 2 && MeishuRewardVideoPlayerActivity.this.canDisplayRewardTemp) {
                            MeishuRewardVideoPlayerActivity.this.initWebView(r7.totalTime);
                        }
                        MeishuRewardVideoPlayerActivity.this.processBar.setmTotalTime(MeishuRewardVideoPlayerActivity.this.totalTime);
                        if (MeishuRewardVideoPlayerActivity.this.adType == AdType.REWARD.value() && !MeishuRewardVideoPlayerActivity.this.isNewRewardTempDisplay()) {
                            MeishuRewardVideoPlayerActivity.this.processBar.setVisibility(0);
                        }
                        MeishuRewardVideoPlayerActivity.this.onAdExposed();
                        MeishuRewardVideoPlayerActivity.this.startUpdateProcess();
                    } catch (Throwable unused) {
                        MeishuRewardVideoPlayerActivity.this.loadImageError();
                    }
                }
            }, true);
        } catch (Throwable th) {
            loadImageError();
            th.printStackTrace();
        }
    }

    private void loadRewardVideo() {
        try {
            this.mediaViewContainer = (ViewGroup) findViewById(C15841R.id.ms_media_video);
            InterfaceC16223n0 interfaceC16223n0 = rewardMediaView;
            if (interfaceC16223n0 == null) {
                loadImageError();
                return;
            }
            NormalMediaView normalMediaView = (NormalMediaView) interfaceC16223n0.getVideoView();
            this.mediaView = normalMediaView;
            normalMediaView.setActivityForLifecycle(this);
            try {
                if (this.mediaView != null) {
                    if (isMute) {
                        this.bQuery.m71670b(C15841R.id.ms_reward_voice_button).m71671c(C15841R.drawable.ms_voice_closed);
                        this.mediaView.m72095g();
                    } else {
                        this.bQuery.m71670b(C15841R.id.ms_reward_voice_button).m71671c(C15841R.drawable.ms_voice_open);
                        this.mediaView.m72098j();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            this.mediaView.setVideoCover(this.video_cover);
            this.mediaView.setVideoEndCover(this.video_endcover);
            final long j = this.video_keep_time * 1000;
            this.mediaView.setVideoCoverScaleType(ImageView.ScaleType.CENTER_CROP);
            this.mediaView.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.15
                @Override // com.meishu.sdk.core.safe.RunnableC16036l
                public void safeRun() {
                    MeishuRewardVideoPlayerActivity.this.mediaView.m72089b();
                }
            });
            if (this.canDisplayRewardTemp && this.rewardTmpType == 1) {
                this.mediaView.setProgressLoadingVisible(false);
            } else {
                this.mediaView.setProgressLoadingVisible(true);
            }
            rewardMediaView.mo72077a(this.keepTimeFinishListener, j);
            rewardMediaView.mo72076a(new InterfaceC16223n0.a() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.16
                @Override // com.meishu.sdk.meishu_ad.InterfaceC16223n0.a
                public void onCompleted() {
                    MeishuRewardVideoPlayerActivity.this.onCompletedInvoked = true;
                    MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
                    meishuRewardVideoPlayerActivity.notifyVideoProgress(meishuRewardVideoPlayerActivity.mVideoTotalTime, MeishuRewardVideoPlayerActivity.this.mVideoTotalTime);
                    if (!MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp || !MeishuRewardVideoPlayerActivity.this.isShowedRewardTemp()) {
                        MeishuRewardVideoPlayerActivity.this.onReward = true;
                        MeishuRewardVideoPlayerActivity.this.showEndCoverUI();
                        MeishuRewardVideoPlayerActivity.this.rewardBroadcast();
                    }
                    MeishuRewardVideoPlayerActivity.this.sendBroadcast("broadcast_on_video_complete", false);
                }
            });
            this.mediaViewContainer.removeAllViews();
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(13, -1);
            if (this.mediaView.getParent() != null && (this.mediaView.getParent() instanceof ViewGroup)) {
                ((ViewGroup) this.mediaView.getParent()).removeView(this.mediaView);
            }
            this.mediaViewContainer.addView(this.mediaView, layoutParams);
            C16233f c16233f = new C16233f();
            c16233f.new a();
            c16233f.f60696j = this.video_start;
            c16233f.f60697k = this.video_one_quarter;
            c16233f.f60698l = this.video_one_half;
            c16233f.f60699m = this.video_three_quarter;
            c16233f.f60700n = this.video_complete;
            c16233f.f60701o = this.video_pause;
            c16233f.f60702p = this.video_resume;
            c16233f.f60703q = this.video_skip;
            c16233f.f60707u = this.video_close;
            c16233f.f60704r = this.video_mute;
            c16233f.f60705s = this.video_unmute;
            c16233f.f60706t = this.video_replay;
            try {
                InterfaceC16465c interfaceC16465c = f59769ad;
                if (interfaceC16465c != null && (interfaceC16465c.mo72070a() instanceof BaseAdSlot)) {
                    c16233f.setAppendInfo(((BaseAdSlot) f59769ad.mo72070a()).getAppendInfo());
                }
            } catch (Exception unused) {
            }
            rewardMediaView.setNativeAdMediaListener(new C16485b(c16233f, new RecyclerAdMediaListener() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.17
                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onProgressUpdate(long j2, long j3) {
                }

                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onVideoCompleted() {
                }

                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onVideoError() {
                    if (MeishuRewardVideoPlayerActivity.this.isRewardTimeOver) {
                        return;
                    }
                    MeishuRewardVideoPlayerActivity.this.loadImageError();
                }

                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onVideoLoaded() {
                    if (MeishuRewardVideoPlayerActivity.this.isRewardTimeOver) {
                        return;
                    }
                    MeishuRewardVideoPlayerActivity.this.videoLoaded = Boolean.TRUE;
                    MeishuRewardVideoPlayerActivity.this.startVideo(MeishuRewardVideoPlayerActivity.rewardMediaView);
                }

                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onVideoPause() {
                    MeishuRewardVideoPlayerActivity.this.sendBroadcast("broadcast_on_video_pause", false);
                }

                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onVideoResume() {
                    MeishuRewardVideoPlayerActivity.this.sendBroadcast("broadcast_on_video_resume", false);
                }

                @Override // com.meishu.sdk.core.p1175ad.recycler.RecyclerAdMediaListener
                public void onVideoStart() {
                    if (MeishuRewardVideoPlayerActivity.this.isRewardTimeOver || MeishuRewardVideoPlayerActivity.this.mediaView == null) {
                        return;
                    }
                    int videoRewardTotalTime = MeishuRewardVideoPlayerActivity.this.getVideoRewardTotalTime(j);
                    if (MeishuRewardVideoPlayerActivity.this.rewardTmpType == 2 && MeishuRewardVideoPlayerActivity.this.adType == AdType.REWARD.value()) {
                        MeishuRewardVideoPlayerActivity.this.initWebView(videoRewardTotalTime);
                    }
                    MeishuRewardVideoPlayerActivity.this.mVideoTotalTime = videoRewardTotalTime;
                    MeishuRewardVideoPlayerActivity.this.processBar.setmTotalTime(videoRewardTotalTime);
                    MeishuRewardVideoPlayerActivity.this.processBar.setOnSkipListener(new CircleProcessBar.InterfaceC16248a() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.17.1
                        @Override // com.meishu.sdk.meishu_ad.reward.CircleProcessBar.InterfaceC16248a
                        public void onSkip() {
                            if ((MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp && MeishuRewardVideoPlayerActivity.this.isShowedRewardTemp()) || MeishuRewardVideoPlayerActivity.this.keepTimeFinish) {
                                return;
                            }
                            MeishuRewardVideoPlayerActivity.this.keepTimeFinish = true;
                            MeishuRewardVideoPlayerActivity.this.onReward = true;
                            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
                            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
                            MeishuRewardVideoPlayerActivity.this.processBar.setVisibility(8);
                            MeishuRewardVideoPlayerActivity.this.rewardBroadcast();
                        }
                    });
                    MeishuRewardVideoPlayerActivity.this.onAdExposed();
                    MeishuRewardVideoPlayerActivity.this.mediaView.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.17.2
                        @Override // com.meishu.sdk.core.safe.RunnableC16036l
                        public void safeRun() {
                            if (MeishuRewardVideoPlayerActivity.this.mHandler == null) {
                                MeishuRewardVideoPlayerActivity.this.mHandler = new Handler();
                            }
                            MeishuRewardVideoPlayerActivity.this.resumeCountDown();
                        }
                    });
                    MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(16);
                    LogUtil.m71802e(MeishuRewardVideoPlayerActivity.TAG, "onVideoStart,isWebStarted=" + MeishuRewardVideoPlayerActivity.this.isWebStarted + ",mediaView=" + MeishuRewardVideoPlayerActivity.this.mediaView);
                    if (MeishuRewardVideoPlayerActivity.this.isWebStarted && MeishuRewardVideoPlayerActivity.this.canDisplayRewardTemp) {
                        MeishuRewardVideoPlayerActivity.this.pauseVideo();
                    }
                }
            }));
            if (!rewardMediaView.mo72078a()) {
                SdkHandler.getInstance().postDelay(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.18
                    @Override // com.meishu.sdk.core.safe.RunnableC16036l
                    public void safeRun() {
                        if (MeishuRewardVideoPlayerActivity.this.videoLoaded == null) {
                            MeishuRewardVideoPlayerActivity.this.isRewardTimeOver = true;
                            MeishuRewardVideoPlayerActivity.this.loadImageError();
                        }
                    }
                }, C3774b.f5560a);
            } else {
                startVideo(rewardMediaView);
                this.videoLoaded = Boolean.TRUE;
            }
        } catch (Throwable unused2) {
            loadImageError();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void mNotifyRewarded() {
        if (this.keepTimeFinish) {
            return;
        }
        this.keepTimeFinish = true;
        this.onReward = true;
        rewardBroadcast();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyH5ActionShakeOrTurn() {
        try {
            C16183s c16183s = this.rewardTmpWrapper;
            WebView webView = c16183s != null ? c16183s.f60452a : null;
            if (webView == null) {
                return;
            }
            C16167a.m72054a(webView, "notifyH5ActionShakeOrTurn", "");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void notifyH5ActivityState(String str) {
        try {
            C16183s c16183s = this.rewardTmpWrapper;
            WebView webView = c16183s != null ? c16183s.f60452a : null;
            if (webView != null && this.isCalledStartRender) {
                C16167a.m72054a(webView, "notifyH5ActivityState", "\"{'state':'" + str + "'}\"");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyH5StartRender() {
        try {
            C16183s c16183s = this.rewardTmpWrapper;
            WebView webView = c16183s != null ? c16183s.f60452a : null;
            if (webView != null && isShowedRewardTemp() && this.isAdExposed && !this.isCalledStartRender) {
                this.isCalledStartRender = true;
                C16167a.m72054a(webView, "startRender", "");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyVideoProgress(long j, long j2) {
        try {
            if (isShowedRewardTemp()) {
                C16183s c16183s = this.rewardTmpWrapper;
                WebView webView = c16183s != null ? c16183s.f60452a : null;
                if (webView == null) {
                    return;
                }
                C16167a.m72054a(webView, "notifyH5VideoProgress", j + SymbolExpUtil.SYMBOL_COMMA + j2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onAdExposed() {
        if (this.isAdExposed) {
            return;
        }
        this.isAdExposed = true;
        sendBroadcast("broadcast_on_video_start", false);
        if (!this.canDisplayRewardTemp && !this.canDisplayNewRewardTemp) {
            if (this.isActivityPause) {
                return;
            }
            startShakeAndTurn();
        } else {
            if (!this.isActivityPause && !this.receiveShakeOrderFromJs && (!this.canDisplayRewardTemp || !isShowedRewardTemp())) {
                startShakeAndTurn();
            }
            notifyH5StartRender();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClick() {
        if (this.image_src != null) {
            new SoftReference(this);
            sendBroadcast("broadcast_onclick", true);
            return;
        }
        NormalMediaView normalMediaView = this.mediaView;
        if (normalMediaView == null || !normalMediaView.f60638b.f60991g) {
            return;
        }
        new SoftReference(this);
        sendBroadcast("broadcast_onclick", true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onLoadRewardTmpRes(boolean z) {
        if (z) {
            if (this.rewardTmpType == 1) {
                startReport();
                onAdExposed();
                return;
            }
            return;
        }
        if (this.image_src != null) {
            if (this.isImgSuccess == null || this.isImgSuccess.booleanValue()) {
                resumeUI();
            } else {
                loadImageError();
            }
        } else if (this.videoLoaded == null || this.videoLoaded.booleanValue()) {
            resumeUI();
        } else {
            loadImageError();
        }
        clearRewardTmp();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void pauseVideo() {
        StringBuilder sbM71655a = C15897a.m71655a("showRewardWeb, pauseVideo,video_keep_time=");
        sbM71655a.append(this.video_keep_time);
        LogUtil.m71802e(TAG, sbM71655a.toString());
        removeCountDown();
        NormalMediaView normalMediaView = this.mediaView;
        if (normalMediaView != null) {
            normalMediaView.setRewardWeb(true);
            if (this.mediaView.m72093e()) {
                this.mediaView.pause();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeCountDown() {
        Handler handler = this.mHandler;
        if (handler != null) {
            handler.removeCallbacks(this.updateTime);
            this.mHandler.removeCallbacks(this.updateProcessRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restoreNonCreativeElements() {
        try {
            applyCloseBtnVisibility();
            if (this.image_src == null) {
                this.bQuery.m71670b(C15841R.id.ms_reward_voice_button).m71672d(0);
            }
            this.bQuery.m71670b(C15841R.id.ms_video_playing_ad_info_container).m71672d(0);
            this.bQuery.m71670b(C15841R.id.ms_include_ad_tag).m71672d(0);
            if (this.interaction_type == 1) {
                this.bQuery.m71670b(C15841R.id.ms_download_layer_textview).m71672d(0);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeCountDown() {
        resumeCountDown(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeUI() {
        RelativeLayout relativeLayout = this.webviewContainer;
        if (relativeLayout == null) {
            return;
        }
        relativeLayout.post(new RunnableC16036l() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.10
            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void notifyRunnableCatch(Throwable th) {
                MeishuRewardVideoPlayerActivity.this.loadImageError();
            }

            @Override // com.meishu.sdk.core.safe.RunnableC16036l
            public void safeRun() {
                MeishuRewardVideoPlayerActivity.this.webviewContainer.removeAllViews();
                MeishuRewardVideoPlayerActivity.this.webviewContainer.setVisibility(8);
                if (MeishuRewardVideoPlayerActivity.this.canDisplayNewRewardTemp) {
                    MeishuRewardVideoPlayerActivity.this.restoreNonCreativeElements();
                }
                if (MeishuRewardVideoPlayerActivity.this.isLoadingRes()) {
                    LogUtil.m71802e(MeishuRewardVideoPlayerActivity.TAG, "isloadingRes. return");
                    return;
                }
                if (MeishuRewardVideoPlayerActivity.this.adType == AdType.REWARD.value() && MeishuRewardVideoPlayerActivity.this.processBar != null && !MeishuRewardVideoPlayerActivity.this.keepTimeFinish) {
                    MeishuRewardVideoPlayerActivity.this.processBar.setVisibility(0);
                }
                if (!MeishuRewardVideoPlayerActivity.this.isActivityPause) {
                    MeishuRewardVideoPlayerActivity.this.startShakeAndTurn();
                    MeishuRewardVideoPlayerActivity.this.resumeVideo();
                } else if (MeishuRewardVideoPlayerActivity.this.mediaView != null) {
                    MeishuRewardVideoPlayerActivity.this.mediaView.setRewardWeb(false);
                }
                if (MeishuRewardVideoPlayerActivity.this.onReward) {
                    MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
                    meishuRewardVideoPlayerActivity.jumpEndCover(meishuRewardVideoPlayerActivity.actionText);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeVideo() {
        resumeCountDown();
        NormalMediaView normalMediaView = this.mediaView;
        if (normalMediaView != null) {
            normalMediaView.setRewardWeb(false);
            if (this.mediaView.getPlayState() == 0) {
                this.mediaView.start();
            } else {
                this.mediaView.resume();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rewardBroadcast() {
        int tempId;
        if (this.isRewardComplete) {
            return;
        }
        int i = 1;
        this.isRewardComplete = true;
        if (isShowedRewardTemp()) {
            tempId = getTempId();
        } else {
            i = 0;
            tempId = 0;
        }
        if (!isNewRewardTempDisplay()) {
            rewardTimeEndReport(i, tempId);
        }
        sendBroadcast("broadcast_onreward", false);
        rewardEdReport(i, tempId);
    }

    private void rewardEdReport(int i, int i2) {
        try {
            if (this.adType != AdType.REWARD.value()) {
                return;
            }
            C16110p1.m71948a(this.eventUrl, 31, 0, C16068b1.m71833a(this.image_src != null ? 1 : 2, i, i2, ""));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void rewardEventUrlReport(int i) {
        try {
            if (this.adType != AdType.REWARD.value()) {
                return;
            }
            C16110p1.m71948a(this.eventUrl, i, 0, C16068b1.m71834a(this.image_src != null ? 1 : 2, ""));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void rewardTimeEndReport(int i, int i2) {
        try {
            if (this.adType != AdType.REWARD.value()) {
                return;
            }
            C16110p1.m71948a(this.eventUrl, 17, 0, C16068b1.m71833a(this.image_src != null ? 1 : 2, i, i2, ""));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendBroadcast(String str, boolean z) {
        Intent intent = new Intent();
        intent.setAction(str);
        if (z) {
            intent.putExtra("clk_act_type", this.clkActType);
            intent.putExtra("clk_power", this.clkPower);
            ShakeResult shakeResult = this.shakeResult;
            if (shakeResult != null) {
                intent.putExtra("shake_result", shakeResult);
            }
            intent.putExtra("image_width", this.imageWidth);
            intent.putExtra("image_height", this.imageHeight);
            intent.putExtra("click_reward_tmp_id", isShowedRewardTemp() ? getTempId() : 0);
        }
        if ("broadcast_on_video_start".equals(str) && this.canDisplayRewardTemp && this.rewardTmpType == 1) {
            intent.putExtra("report_exposure", true);
        }
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }

    public static void setDownloadDialogBean(DownloadDialogBean downloadDialogBean) {
        downloadBean = downloadDialogBean;
    }

    public static void setFullScreenAd(InterfaceC16465c interfaceC16465c) {
        try {
            f59769ad = interfaceC16465c;
            baseFullScreenVideoAdList.add(interfaceC16465c);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void setMediaView(InterfaceC16223n0 interfaceC16223n0) {
        rewardMediaView = interfaceC16223n0;
    }

    public static void setVideoMute(boolean z) {
        isMute = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEndCoverUI() {
        this.bQuery.m71670b(C15841R.id.ms_video_playing_ad_info_container).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_ad_info_container).m71672d(0);
        this.bQuery.m71670b(C15841R.id.ms_download_button).m71667a(this.actionText);
        this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent).m71672d(0);
        this.bQuery.m71670b(C15841R.id.ms_reward_skip_button).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_include_ad_tag).m71672d(8);
        this.bQuery.m71670b(C15841R.id.ms_include_ad_tag_end).m71672d(0);
        CircleProcessBar circleProcessBar = this.processBar;
        if (circleProcessBar != null) {
            circleProcessBar.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showProgressBar() {
        if (this.rewardTmpType == 1) {
            long j = this.video_keep_time;
            int i = j > 0 ? (int) (j * 1000) : 25000;
            LogUtil.m71802e(TAG, "showRewardWeb, pauseVideo,time=" + i);
            CircleProcessBar circleProcessBar = this.processBar;
            if (circleProcessBar != null) {
                circleProcessBar.setVisibility(0);
                this.processBar.setmTotalTime(i);
                this.processBar.invalidate();
            }
        }
    }

    private void showWebView() {
    }

    private void startReport() {
        try {
            InterfaceC16465c interfaceC16465c = f59769ad;
            AdSlot adSlotMo72070a = interfaceC16465c != null ? interfaceC16465c.mo72070a() : null;
            if (C16062a.m71813b(adSlotMo72070a)) {
                LogUtil.dev(TAG, "has video start. return");
                return;
            }
            if (this.isStarted) {
                return;
            }
            this.isStarted = true;
            LogUtil.m71801d(TAG, "send onVideoStart");
            if (adSlotMo72070a instanceof BaseAdSlot) {
                ((BaseAdSlot) adSlotMo72070a).setHasVideoStart(true);
            }
            String[] strArr = this.video_start;
            if (strArr != null) {
                for (String str : strArr) {
                    if (!TextUtils.isEmpty(str)) {
                        C16063a0.m71815a(this, C16088i0.m71902a(str), new C16087i());
                    }
                }
            }
            rewardEventUrlReport(16);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startShakeAndTurn() {
        startShakeAndTurn(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startUpdateProcess() {
        if (this.mHandler == null) {
            this.mHandler = new Handler();
        }
        startReport();
        resumeCountDown();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startVideo(InterfaceC16223n0 interfaceC16223n0) {
        this.mVideoTotalTime = getVideoRewardTotalTime(this.video_keep_time * 1000);
        if (this.rewardTmpType == 1 && this.rewardTmpId != 0 && this.adType == AdType.REWARD.value() && this.canDisplayRewardTemp && !Boolean.FALSE.equals(this.rewardTmpLoadRes)) {
            return;
        }
        ((NormalMediaView) interfaceC16223n0.getVideoView()).start();
        if (this.adType != AdType.REWARD.value() || isNewRewardTempDisplay()) {
            return;
        }
        this.processBar.setVisibility(0);
    }

    public void OneHalfReport() {
        try {
            LogUtil.m71801d(TAG, "send onVideoOneHalf");
            String[] strArr = this.video_one_half;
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
            String[] strArr = this.video_one_quarter;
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
            String[] strArr = this.video_three_quarter;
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
        if (this.hasImageComplete) {
            return;
        }
        this.hasImageComplete = true;
        if (!this.canDisplayNewRewardTemp || !isShowedRewardTemp()) {
            showEndCoverUI();
        }
        sendBroadcast("broadcast_on_video_complete", false);
        try {
            LogUtil.m71801d(TAG, "send onVideoComplete");
            String[] strArr = this.video_complete;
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

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnAttachedToWindow() {
        super.safeOnAttachedToWindow();
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnCreate(Bundle bundle) {
        super.safeOnCreate(bundle);
        getWindow().getDecorView().setSystemUiVisibility(3330);
        ShakeUtil.getInstance().m72293e();
        Intent intent = getIntent();
        int intExtra = intent.getIntExtra(orientation_key, 1);
        if (intExtra == 1) {
            setContentView(C15841R.layout.ms_activity_meishu_reward_portrait_video);
        } else if (intExtra == 2) {
            setContentView(C15841R.layout.ms_activity_meishu_reward_landscape_video);
        }
        this.touchContainer = (TouchAdContainer) findViewById(C15841R.id.ms_activity_reward_video_touch_ad_container);
        this.bQuery = new C15950i((Activity) this);
        this.actionText = intent.getStringExtra(Action_text);
        this.localAdId = intent.getStringExtra(local_ad_id_key);
        this.image_src = intent.getStringExtra(Image_src);
        this.video_start = intent.getStringArrayExtra(Video_start_key);
        this.video_one_quarter = intent.getStringArrayExtra(Video_one_quarter_key);
        this.video_one_half = intent.getStringArrayExtra(Video_one_half_key);
        this.video_three_quarter = intent.getStringArrayExtra(Video_three_quarter_key);
        this.video_complete = intent.getStringArrayExtra(Video_complete_key);
        this.video_pause = intent.getStringArrayExtra(Video_pause_key);
        this.video_resume = intent.getStringArrayExtra(Video_resume_key);
        this.video_mute = intent.getStringArrayExtra(Video_mute_key);
        this.video_unmute = intent.getStringArrayExtra(Video_unmute_key);
        this.video_replay = intent.getStringArrayExtra(Video_replay_key);
        this.video_cover = intent.getStringExtra(Video_cover);
        this.video_endcover = intent.getStringExtra(Video_endcover);
        this.video_keep_time = intent.getLongExtra(Video_keep_time, -1L);
        this.eventUrl = intent.getStringArrayExtra(Event_url);
        String stringExtra = intent.getStringExtra(Ad_title);
        String stringExtra2 = intent.getStringExtra(Ad_content);
        String stringExtra3 = intent.getStringExtra(Ad_icon_url);
        String stringExtra4 = intent.getStringExtra(From_logo);
        int intExtra2 = intent.getIntExtra(Clickable_range, -1);
        int intExtra3 = intent.getIntExtra(Close_btn, 1);
        this.close_btn = intExtra3;
        if (intExtra3 != 0 && intExtra3 != 2) {
            this.close_btn = 1;
        }
        this.clk_type = intent.getIntExtra(Clk_type, -1);
        this.power_count = intent.getIntExtra(Power_count, 1);
        this.power_delay = intent.getIntExtra(Power_delay, 500);
        this.power_index = intent.getIntExtra(Power_index, 15);
        this.power_index2 = intent.getIntExtra(Power_index2, 15);
        this.interaction_type = intent.getIntExtra(Interaction_type, 0);
        this.rewardTmpUrl = intent.getStringExtra(Reward_tmp_url);
        this.rewardTmpType = intent.getIntExtra(Reward_tmp_type, 0);
        this.rewardTmpTime = intent.getIntExtra(Reward_tmp_time, 0);
        this.rewardTmpId = intent.getIntExtra(Reward_tmp_id, 0);
        if (!TextUtils.isEmpty(this.rewardTmpUrl) && this.rewardTmpType > 0 && this.rewardTmpId > 0) {
            this.canDisplayRewardTemp = true;
        }
        this.webTempUrl = intent.getStringExtra(Web_temp_url);
        this.webTempId = intent.getIntExtra(Web_temp_id, 0);
        if (!TextUtils.isEmpty(this.webTempUrl) && this.webTempId > 0) {
            this.canDisplayNewRewardTemp = true;
            this.canDisplayRewardTemp = false;
            this.rewardTmpUrl = null;
            this.rewardTmpType = 0;
            this.rewardTmpTime = 0;
            this.rewardTmpId = 0;
        }
        handleDownloadView(this.interaction_type);
        this.adType = intent.getIntExtra(Ad_type, -1);
        C15950i c15950iM71670b = this.bQuery.m71670b(C15841R.id.ms_reward_skip_button);
        ViewOnClickListenerC16039o viewOnClickListenerC16039o = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.1
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view) {
                try {
                    if (!MeishuRewardVideoPlayerActivity.this.onReward && MeishuRewardVideoPlayerActivity.this.adType == AdType.REWARD.value()) {
                        if (MeishuRewardVideoPlayerActivity.this.mediaView != null && MeishuRewardVideoPlayerActivity.this.mediaView.m72093e()) {
                            MeishuRewardVideoPlayerActivity.this.mediaView.pause();
                        }
                        MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(18);
                        NoNavigationDialog noNavigationDialog = new NoNavigationDialog(MeishuRewardVideoPlayerActivity.this);
                        noNavigationDialog.setTitle("观看完成即可获得奖励");
                        noNavigationDialog.setButton(-1, "继续观看", new DialogInterfaceOnClickListenerC16026b() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.1.1
                            @Override // com.meishu.sdk.core.safe.DialogInterfaceOnClickListenerC16026b
                            public void safeOnClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                                MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(20);
                                if (MeishuRewardVideoPlayerActivity.this.mediaView == null || !MeishuRewardVideoPlayerActivity.this.mediaView.m72093e()) {
                                    return;
                                }
                                MeishuRewardVideoPlayerActivity.this.mediaView.resume();
                            }
                        });
                        noNavigationDialog.setButton(-2, "放弃奖励", new DialogInterfaceOnClickListenerC16026b() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.1.2
                            @Override // com.meishu.sdk.core.safe.DialogInterfaceOnClickListenerC16026b
                            public void safeOnClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                                MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(19);
                                MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
                                meishuRewardVideoPlayerActivity.jumpEndCover(meishuRewardVideoPlayerActivity.actionText);
                            }
                        });
                        noNavigationDialog.show();
                        return;
                    }
                    MeishuRewardVideoPlayerActivity meishuRewardVideoPlayerActivity = MeishuRewardVideoPlayerActivity.this;
                    meishuRewardVideoPlayerActivity.jumpEndCover(meishuRewardVideoPlayerActivity.actionText);
                } catch (Throwable unused) {
                }
            }
        };
        View view = c15950iM71670b.f59810d;
        if (view != null) {
            view.setOnClickListener(viewOnClickListenerC16039o);
        }
        C15950i c15950iM71670b2 = this.bQuery.m71670b(C15841R.id.ms_reward_close_button_parent);
        ViewOnClickListenerC16039o viewOnClickListenerC16039o2 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.2
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view2) {
                try {
                    if (!MeishuRewardVideoPlayerActivity.this.onReward && MeishuRewardVideoPlayerActivity.this.adType == AdType.REWARD.value() && MeishuRewardVideoPlayerActivity.this.close_btn != 1) {
                        if (MeishuRewardVideoPlayerActivity.this.mediaView != null && MeishuRewardVideoPlayerActivity.this.mediaView.m72093e()) {
                            MeishuRewardVideoPlayerActivity.this.mediaView.pause();
                        }
                        MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(18);
                        NoNavigationDialog noNavigationDialog = new NoNavigationDialog(MeishuRewardVideoPlayerActivity.this);
                        noNavigationDialog.setTitle("观看完成即可获得奖励");
                        noNavigationDialog.setButton(-1, "继续观看", new DialogInterfaceOnClickListenerC16026b() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.2.1
                            @Override // com.meishu.sdk.core.safe.DialogInterfaceOnClickListenerC16026b
                            public void safeOnClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                                MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(20);
                                if (MeishuRewardVideoPlayerActivity.this.mediaView == null || !MeishuRewardVideoPlayerActivity.this.mediaView.m72093e()) {
                                    return;
                                }
                                MeishuRewardVideoPlayerActivity.this.mediaView.resume();
                            }
                        });
                        noNavigationDialog.setButton(-2, "放弃奖励", new DialogInterfaceOnClickListenerC16026b() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.2.2
                            @Override // com.meishu.sdk.core.safe.DialogInterfaceOnClickListenerC16026b
                            public void safeOnClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                                MeishuRewardVideoPlayerActivity.this.rewardEventUrlReport(19);
                                MeishuRewardVideoPlayerActivity.this.closeAdOrActivity();
                            }
                        });
                        noNavigationDialog.show();
                        return;
                    }
                    MeishuRewardVideoPlayerActivity.this.closeAdOrActivity();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        };
        View view2 = c15950iM71670b2.f59810d;
        if (view2 != null) {
            view2.setOnClickListener(viewOnClickListenerC16039o2);
        }
        C15950i c15950iM71670b3 = this.bQuery.m71670b(C15841R.id.ms_reward_voice_button);
        ViewOnClickListenerC16039o viewOnClickListenerC16039o3 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.3
            @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
            public void safeOnClick(View view3) {
                try {
                    if (MeishuRewardVideoPlayerActivity.this.mediaView != null && MeishuRewardVideoPlayerActivity.this.mediaView.m72093e()) {
                        if (MeishuRewardVideoPlayerActivity.isMute) {
                            boolean unused = MeishuRewardVideoPlayerActivity.isMute = false;
                            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_voice_button).m71671c(C15841R.drawable.ms_voice_open);
                            MeishuRewardVideoPlayerActivity.this.mediaView.m72098j();
                        } else {
                            boolean unused2 = MeishuRewardVideoPlayerActivity.isMute = true;
                            MeishuRewardVideoPlayerActivity.this.bQuery.m71670b(C15841R.id.ms_reward_voice_button).m71671c(C15841R.drawable.ms_voice_closed);
                            MeishuRewardVideoPlayerActivity.this.mediaView.m72095g();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        };
        View view3 = c15950iM71670b3.f59810d;
        if (view3 != null) {
            view3.setOnClickListener(viewOnClickListenerC16039o3);
        }
        this.shakeImageView = (GifImageView) findViewById(C15841R.id.ms_shake_img);
        if (intExtra2 != 2 && intExtra2 != 1) {
            intExtra2 = -1;
        }
        if (intExtra2 == -1) {
            intExtra2 = 1;
        }
        applyCloseBtnVisibility();
        if (stringExtra4 != null) {
            this.bQuery.m71666a(C15841R.id.ms_include_ad_tag).m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(stringExtra4, false);
            this.bQuery.m71666a(C15841R.id.ms_include_ad_tag_end).m71670b(C15841R.id.ms_img_meishu_ad_tag).m71668a(stringExtra4, false);
        }
        this.bQuery.m71670b(C15841R.id.ms_video_playing_reward_ad_title).m71667a(stringExtra);
        this.bQuery.m71670b(C15841R.id.ms_video_playing_reward_ad_content).m71667a(stringExtra2);
        this.bQuery.m71670b(C15841R.id.ms_video_playing_download_button).m71667a(this.actionText);
        if (stringExtra3 != null) {
            this.bQuery.m71670b(C15841R.id.ms_reward_ad_icon).m71668a(stringExtra3, false).m71672d(0);
            this.bQuery.m71670b(C15841R.id.ms_reward_ad_icon_end).m71668a(stringExtra3, false).m71672d(0);
        }
        if (intExtra2 == 1) {
            C15950i c15950iM71670b4 = this.bQuery.m71670b(C15841R.id.ms_video_playing_download_button);
            ViewOnClickListenerC16039o viewOnClickListenerC16039o4 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.4
                @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                public void safeOnClick(View view4) {
                    if (MeishuRewardVideoPlayerActivity.this.isAdExposed) {
                        LogUtil.m71802e(MeishuRewardVideoPlayerActivity.TAG, "video_playing_download_button  clicked");
                        MeishuRewardVideoPlayerActivity.this.clkActType = 2;
                        MeishuRewardVideoPlayerActivity.this.clkPower = 0;
                        MeishuRewardVideoPlayerActivity.this.onClick();
                    }
                }
            };
            View view4 = c15950iM71670b4.f59810d;
            if (view4 != null) {
                view4.setOnClickListener(viewOnClickListenerC16039o4);
            }
            C15950i c15950iM71670b5 = this.bQuery.m71670b(C15841R.id.ms_download_button);
            ViewOnClickListenerC16039o viewOnClickListenerC16039o5 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.5
                @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                public void safeOnClick(View view5) {
                    if (MeishuRewardVideoPlayerActivity.this.isAdExposed) {
                        LogUtil.m71802e(MeishuRewardVideoPlayerActivity.TAG, "download_button  clicked");
                        MeishuRewardVideoPlayerActivity.this.clkActType = 2;
                        MeishuRewardVideoPlayerActivity.this.clkPower = 0;
                        MeishuRewardVideoPlayerActivity.this.onClick();
                    }
                }
            };
            View view5 = c15950iM71670b5.f59810d;
            if (view5 != null) {
                view5.setOnClickListener(viewOnClickListenerC16039o5);
            }
        } else {
            C15950i c15950iM71670b6 = this.bQuery.m71670b(C15841R.id.ms_fullscreen_clickable_range);
            ViewOnClickListenerC16039o viewOnClickListenerC16039o6 = new ViewOnClickListenerC16039o() { // from class: com.meishu.sdk.activity.MeishuRewardVideoPlayerActivity.6
                @Override // com.meishu.sdk.core.safe.ViewOnClickListenerC16039o
                public void safeOnClick(View view6) {
                    if (MeishuRewardVideoPlayerActivity.this.isAdExposed) {
                        MeishuRewardVideoPlayerActivity.this.clkActType = 1;
                        MeishuRewardVideoPlayerActivity.this.clkPower = 0;
                        MeishuRewardVideoPlayerActivity.this.onClick();
                    }
                }
            };
            View view6 = c15950iM71670b6.f59810d;
            if (view6 != null) {
                view6.setOnClickListener(viewOnClickListenerC16039o6);
            }
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            this.bQuery.m71670b(C15841R.id.ms_reward_ad_title).m71667a(stringExtra);
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            this.bQuery.m71670b(C15841R.id.ms_reward_ad_content).m71667a(stringExtra2);
        }
        this.processBar = (CircleProcessBar) findViewById(C15841R.id.ms_process_bar);
        this.webviewContainer = (RelativeLayout) findViewById(C15841R.id.ms_reward_webview_container);
        if ((this.rewardTmpType == 1 && this.canDisplayRewardTemp) || this.canDisplayNewRewardTemp) {
            initWebView(this.video_keep_time);
        }
        if (this.image_src != null) {
            loadRewardImage();
        } else {
            loadRewardVideo();
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnDestroy() {
        super.safeOnDestroy();
        GifImageView gifImageView = this.shakeImageView;
        if (gifImageView != null) {
            gifImageView.clear();
        }
        rewardEventUrlReport(21);
        baseFullScreenVideoAdList.clear();
        f59769ad = null;
        clearRewardMediaView();
        this.keepTimeFinishListener = null;
        ShakeUtil.getInstance().m72282a(this.shakeId);
        clearRewardTmp();
        C16043d.m71788b(this.appStateListener);
        removeCountDown();
        this.mHandler = null;
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnPause() {
        super.safeOnPause();
        this.isActivityPause = true;
        removeCountDown();
        notifyH5ActivityState("pause");
        if (this.isShake) {
            ShakeUtil.getInstance().m72293e();
            ShakeUtil shakeUtil = ShakeUtil.getInstance();
            shakeUtil.getClass();
            try {
                float[] fArr = shakeUtil.f61412f;
                fArr[0] = 0.0f;
                fArr[1] = 0.0f;
                fArr[2] = 0.0f;
                shakeUtil.f61411e = 0.0f;
                shakeUtil.f61430x.clear();
                shakeUtil.f61431y.clear();
                shakeUtil.f61432z.clear();
                float[] fArr2 = shakeUtil.f61428v;
                fArr2[0] = 0.0f;
                fArr2[1] = 0.0f;
                fArr2[2] = 0.0f;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @Override // com.meishu.sdk.core.safe.SafeAppCompatActivity
    public void safeOnResume() {
        super.safeOnResume();
        this.isActivityPause = false;
        resumeCountDown();
        notifyH5ActivityState("resume");
        if (!isShowedRewardTemp() && this.isAdExposed) {
            startShakeAndTurn(false);
        }
        for (int i = 0; i < baseFullScreenVideoAdList.size(); i++) {
            IAd iAd = baseFullScreenVideoAdList.get(i);
            if (iAd != null) {
                this.touchContainer.setTouchPositionListener(new TouchPositionListener(iAd));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resumeCountDown(boolean z) {
        Handler handler;
        if ((!z && this.canDisplayRewardTemp && isShowedRewardTemp()) || (handler = this.mHandler) == null) {
            return;
        }
        if (this.image_src != null) {
            handler.removeCallbacks(this.updateTime);
            this.mHandler.post(this.updateTime);
        } else {
            handler.removeCallbacks(this.updateProcessRunnable);
            this.mHandler.post(this.updateProcessRunnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startShakeAndTurn(boolean z) {
        if (!this.isShakeInit) {
            this.isShakeInit = true;
            initShakeAndTurn(z);
        } else if (this.isShake && this.shakeResult == null) {
            if (z) {
                this.bQuery.m71670b(C15841R.id.ms_shake_root_view).m71672d(8);
            } else {
                this.bQuery.m71670b(C15841R.id.ms_shake_root_view).m71672d(0);
            }
            ShakeUtil.getInstance().m72294f();
        }
    }
}
