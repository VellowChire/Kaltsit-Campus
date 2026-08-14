package p007cj.mobile.adsdk.lib.model;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p007cj.mobile.C1696_w;
import p007cj.mobile._au;
import p007cj.mobile._c7;
import p007cj.mobile._ci;
import p007cj.mobile._ok;

/* JADX INFO: loaded from: classes.dex */
public interface AdSlot {

    public static class Builder {

        @Deprecated
        private ViewGroup adContainer;
        private long basePrice;
        private List<View> clickView;
        private String codeID;
        private int countdownTime;
        private List<View> creativeView;
        private String expressViewColor;
        private String mediaExtra;
        private int nativeAdType;
        private int orientation;
        private String ptgSlotID;
        private int rewardAmount;
        private String rewardName;
        private boolean selfRender;
        private int usedFor;
        private String userID;
        private int imgAcceptedWidth = 640;
        private int imgAcceptedHeight = 320;
        private float expressViewAcceptedWidth = 0.0f;
        private float expressViewAcceptedHeight = 0.0f;
        private boolean autoPlay = true;
        private boolean playMuted = true;
        public int currentReqLayer = 1;
        private PtgAdLoadType adLoadType = PtgAdLoadType.UNKNOWN;
        private boolean countdownVisibility = true;
        private int timeoutMs = 0;
        private String qubitSeq = "";
        private long qubitPhase = 0;
        private float expressViewPaddingLeft = 0.0f;
        private float expressViewPaddingTop = 0.0f;
        private float expressViewPaddingRight = 0.0f;
        private float expressViewPaddingBottom = 0.0f;

        public AdSlot build() {
            C1696_w c1696_w = new C1696_w();
            c1696_w.f2416_h = 1;
            c1696_w.f2409_a = this.ptgSlotID;
            c1696_w.f2411_c = this.codeID;
            c1696_w.f2412_d = this.imgAcceptedWidth;
            c1696_w.f2413_e = this.imgAcceptedHeight;
            c1696_w.f2414_f = this.expressViewAcceptedWidth;
            c1696_w.f2415_g = this.expressViewAcceptedHeight;
            c1696_w.f2394_F = this.rewardName;
            c1696_w.f2395_G = this.rewardAmount;
            c1696_w.f2396_H = this.mediaExtra;
            c1696_w.f2397_I = this.userID;
            c1696_w.f2417_i = this.orientation;
            c1696_w.f2418_j = this.nativeAdType;
            c1696_w.f2419_k = this.autoPlay;
            c1696_w.f2422_n = new WeakReference<>(this.adContainer);
            c1696_w.f2426_r = this.clickView;
            c1696_w.f2427_s = this.creativeView;
            c1696_w.f2420_l = this.playMuted;
            c1696_w.f2432_x = this.selfRender;
            c1696_w.f2433_y = this.usedFor;
            c1696_w.f2434_z = this.currentReqLayer;
            c1696_w.f2389_A = this.basePrice;
            c1696_w.f2390_B = this.adLoadType;
            c1696_w.f2391_C = this.countdownVisibility;
            c1696_w.f2392_D = this.countdownTime;
            c1696_w.f2406_R = this.timeoutMs;
            c1696_w.f2401_M = this.expressViewPaddingLeft;
            c1696_w.f2402_N = this.expressViewPaddingTop;
            c1696_w.f2403_O = this.expressViewPaddingRight;
            c1696_w.f2404_P = this.expressViewPaddingBottom;
            c1696_w.f2405_Q = this.expressViewColor;
            c1696_w.f2407_S = this.qubitSeq;
            c1696_w.f2408_T = this.qubitPhase;
            return c1696_w;
        }

        @Deprecated
        public Builder setAdContainer(ViewGroup viewGroup) {
            this.adContainer = viewGroup;
            return this;
        }

        public Builder setAdLoadType(PtgAdLoadType ptgAdLoadType) {
            this.adLoadType = ptgAdLoadType;
            return this;
        }

        public Builder setBasePrice(long j) {
            this.basePrice = j;
            return this;
        }

        public Builder setClickView(View... viewArr) {
            this.clickView = new ArrayList();
            for (View view : viewArr) {
                this.clickView.add(view);
            }
            return this;
        }

        public Builder setCodeId(String str) {
            this.codeID = str;
            return this;
        }

        public Builder setCountdownTime(int i) {
            this.countdownTime = i;
            return this;
        }

        public Builder setCountdownVisibility(boolean z) {
            this.countdownVisibility = z;
            return this;
        }

        public Builder setCreativeView(View... viewArr) {
            this.creativeView = new ArrayList();
            for (View view : viewArr) {
                this.creativeView.add(view);
            }
            return this;
        }

        public Builder setExpressViewAcceptedDpSize(float f, float f2) {
            this.expressViewAcceptedWidth = f;
            this.expressViewAcceptedHeight = f2;
            return this;
        }

        @Deprecated
        public Builder setExpressViewAcceptedSize(float f, float f2) {
            setExpressViewAcceptedDpSize(f, f2);
            return this;
        }

        public Builder setExpressViewColor(String str) {
            this.expressViewColor = str;
            return this;
        }

        public Builder setExpressViewPadding(float f, float f2, float f3, float f4) {
            this.expressViewPaddingLeft = f;
            this.expressViewPaddingTop = f2;
            this.expressViewPaddingRight = f3;
            this.expressViewPaddingBottom = f4;
            return this;
        }

        public Builder setImageAcceptedSize(int i, int i2) {
            this.imgAcceptedWidth = i;
            this.imgAcceptedHeight = i2;
            return this;
        }

        public Builder setIsAutoPlay(boolean z) {
            this.autoPlay = z;
            return this;
        }

        public Builder setMediaExtra(String str) {
            this.mediaExtra = str;
            return this;
        }

        public Builder setNativeAdType(int i) {
            this.nativeAdType = i;
            return this;
        }

        @Deprecated
        public Builder setNeedSkipView(boolean z) {
            return this;
        }

        public Builder setNextLayer(int i) {
            this.currentReqLayer = i + 1;
            return this;
        }

        public Builder setOrientation(int i) {
            this.orientation = i;
            return this;
        }

        public Builder setPlayMuted(boolean z) {
            this.playMuted = z;
            return this;
        }

        public Builder setPtgSlotId(String str) {
            this.ptgSlotID = str;
            return this;
        }

        public Builder setRewardAmount(int i) {
            this.rewardAmount = i;
            return this;
        }

        public Builder setRewardName(String str) {
            this.rewardName = str;
            return this;
        }

        public Builder setSelfRender(boolean z) {
            this.selfRender = z;
            return this;
        }

        @Deprecated
        public Builder setSkipButtonOffsetTopDp(int i) {
            return this;
        }

        public Builder setTimeoutMs(int i) {
            this.timeoutMs = i;
            return this;
        }

        public Builder setUsedFor(int i) {
            this.usedFor = i;
            return this;
        }

        public Builder setUserID(String str) {
            this.userID = str;
            return this;
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: _a */
    ViewGroup mo1104_a();

    /* JADX INFO: renamed from: _a */
    AdSlot mo1105_a(AdSlot adSlot);

    /* JADX INFO: renamed from: _a */
    void mo1106_a(int i);

    /* JADX INFO: renamed from: _a */
    void mo1107_a(long j);

    @Deprecated
    /* JADX INFO: renamed from: _a */
    void mo1108_a(FrameLayout frameLayout);

    /* JADX INFO: renamed from: _a */
    void mo1109_a(_c7 _c7Var);

    /* JADX INFO: renamed from: _a */
    void mo1110_a(_ci _ciVar);

    /* JADX INFO: renamed from: _a */
    void mo1111_a(_ok _okVar);

    /* JADX INFO: renamed from: _a */
    void mo1112_a(String str);

    /* JADX INFO: renamed from: _b */
    AdSlot mo1113_b(_ci _ciVar);

    /* JADX INFO: renamed from: _b */
    void mo1114_b();

    /* JADX INFO: renamed from: _b */
    void mo1115_b(int i);

    /* JADX INFO: renamed from: _b */
    void mo1116_b(long j);

    /* JADX INFO: renamed from: _c */
    _au mo1117_c();

    /* JADX INFO: renamed from: _c */
    void mo1118_c(int i);

    /* JADX INFO: renamed from: _c */
    void mo1119_c(_ci _ciVar);

    /* JADX INFO: renamed from: _d */
    String mo1120_d();

    /* JADX INFO: renamed from: _d */
    void mo1121_d(int i);

    /* JADX INFO: renamed from: _e */
    int mo1122_e();

    /* JADX INFO: renamed from: _e */
    void mo1123_e(int i);

    /* JADX INFO: renamed from: _f */
    boolean mo1124_f();

    /* JADX INFO: renamed from: _g */
    long mo1125_g();

    /* JADX INFO: renamed from: _h */
    void mo1126_h();

    /* JADX INFO: renamed from: _i */
    _ci mo1127_i();

    /* JADX INFO: renamed from: _j */
    int mo1128_j();

    /* JADX INFO: renamed from: _k */
    void mo1129_k();

    /* JADX INFO: renamed from: _l */
    String mo1130_l();

    /* JADX INFO: renamed from: _m */
    _c7 mo1131_m();

    /* JADX INFO: renamed from: _n */
    int mo1132_n();

    /* JADX INFO: renamed from: _o */
    void mo1133_o();

    /* JADX INFO: renamed from: _p */
    String mo1134_p();

    /* JADX INFO: renamed from: _q */
    long mo1135_q();

    @Deprecated
    /* JADX INFO: renamed from: _s */
    ViewGroup mo1136_s();

    /* JADX INFO: renamed from: _t */
    _ok mo1137_t();

    /* JADX INFO: renamed from: _u */
    int mo1138_u();

    /* JADX INFO: renamed from: _v */
    int mo1139_v();

    /* JADX INFO: renamed from: _w */
    int mo1140_w();

    /* JADX INFO: renamed from: _x */
    boolean mo1141_x();

    int getAdCount();

    PtgAdLoadType getAdLoadType();

    long getBasePrice();

    List<View> getClickView();

    String getCodeId();

    long getCountdownTime();

    List<View> getCreativeView();

    float getExpressViewAcceptedHeight();

    float getExpressViewAcceptedWidth();

    String getExpressViewColor();

    float getExpressViewPaddingBottom();

    float getExpressViewPaddingLeft();

    float getExpressViewPaddingRight();

    float getExpressViewPaddingTop();

    int getImgAcceptedHeight();

    int getImgAcceptedWidth();

    String getMediaExtra();

    String getPtgSlotID();

    int getRewardAmount();

    String getRewardName();

    int getTimeoutMs();

    String getUserID();

    boolean isAutoPlay();

    boolean isCountdownVisibility();

    boolean isPlayMuted();

    boolean isSelfRender();

    void setAdCount(int i);

    void setAdLoadType(PtgAdLoadType ptgAdLoadType);

    void setBasePrice(long j);

    void setCodeID(String str);

    void setCountdownTime(long j);

    void setCountdownVisibility(boolean z);

    void setExpressViewColor(String str);

    void setTimeoutMs(int i);

    void withBid(String str);
}
