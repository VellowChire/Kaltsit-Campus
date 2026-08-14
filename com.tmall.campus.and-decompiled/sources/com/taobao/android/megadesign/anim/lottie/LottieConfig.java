package com.taobao.android.megadesign.anim.lottie;

import com.alibaba.fastjson.JSONArray;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: LottieConfig.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0019\u0018\u0000 C2\u00020\u0001:\u0001CB\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0006\"\u0004\b \u0010\bR\u001c\u0010!\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\u001e\u0010*\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u00101\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0006\"\u0004\b3\u0010\bR\u001c\u00104\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010$\"\u0004\b6\u0010&R\u001c\u00107\u001a\u0004\u0018\u00010\"X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010$\"\u0004\b9\u0010&R\u001e\u0010:\u001a\u0004\u0018\u00010+X\u0086\u000e¢\u0006\u0010\n\u0002\u00100\u001a\u0004\b;\u0010-\"\u0004\b<\u0010/R\u001a\u0010=\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\f\"\u0004\b?\u0010\u000eR\u001a\u0010@\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bA\u0010\f\"\u0004\bB\u0010\u000e¨\u0006D"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/LottieConfig;", "", "()V", "assetPath", "", "getAssetPath", "()Ljava/lang/String;", "setAssetPath", "(Ljava/lang/String;)V", "autoPlay", "", "getAutoPlay", "()Z", "setAutoPlay", "(Z)V", "bizId", "getBizId", "setBizId", "filePath", "getFilePath", "setFilePath", AtomString.ATOM_EXT_font, "getFont", "setFont", "loopCount", "", "getLoopCount", "()I", "setLoopCount", "(I)V", "lottieUrl", "getLottieUrl", "setLottieUrl", "onTapArea", "Lcom/alibaba/fastjson/JSONArray;", "getOnTapArea", "()Lcom/alibaba/fastjson/JSONArray;", "setOnTapArea", "(Lcom/alibaba/fastjson/JSONArray;)V", "playControl", "getPlayControl", "setPlayControl", "progress", "", "getProgress", "()Ljava/lang/Float;", "setProgress", "(Ljava/lang/Float;)V", "Ljava/lang/Float;", "renderMode", "getRenderMode", "setRenderMode", "replacementImages", "getReplacementImages", "setReplacementImages", "replacementText", "getReplacementText", "setReplacementText", "speed", "getSpeed", "setSpeed", "tapAreaDebuggable", "getTapAreaDebuggable", "setTapAreaDebuggable", "textBold", "getTextBold", "setTextBold", "Builder", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class LottieConfig {
    private static String mAssetPath;
    private static String mBizId;
    private static String mFilePath;
    private static String mFont;
    private static int mLoopCount;
    private static String mLottieUrl;
    private static JSONArray mOnTapArea;
    private static JSONArray mPlayControl;
    private static Float mRange;
    private static String mRenderMode;
    private static JSONArray mReplacementImages;
    private static Float mSpeed;
    private static boolean mTapAreaDebuggable;
    private static boolean mTextBold;
    private static JSONArray mTextDelegate;

    @Nullable
    private String assetPath;
    private boolean autoPlay = true;

    @Nullable
    private String bizId;

    @Nullable
    private String filePath;

    @Nullable
    private String font;
    private int loopCount;

    @Nullable
    private String lottieUrl;

    @Nullable
    private JSONArray onTapArea;

    @Nullable
    private JSONArray playControl;

    @Nullable
    private Float progress;

    @Nullable
    private String renderMode;

    @Nullable
    private JSONArray replacementImages;

    @Nullable
    private JSONArray replacementText;

    @Nullable
    private Float speed;
    private boolean tapAreaDebuggable;
    private boolean textBold;

    /* JADX INFO: renamed from: Builder, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static boolean mAutoPlay = true;

    @Nullable
    public final String getBizId() {
        return this.bizId;
    }

    public final void setBizId(@Nullable String str) {
        this.bizId = str;
    }

    @Nullable
    public final String getFilePath() {
        return this.filePath;
    }

    public final void setFilePath(@Nullable String str) {
        this.filePath = str;
    }

    @Nullable
    public final String getAssetPath() {
        return this.assetPath;
    }

    public final void setAssetPath(@Nullable String str) {
        this.assetPath = str;
    }

    @Nullable
    public final Float getSpeed() {
        return this.speed;
    }

    public final void setSpeed(@Nullable Float f) {
        this.speed = f;
    }

    @Nullable
    public final Float getProgress() {
        return this.progress;
    }

    public final void setProgress(@Nullable Float f) {
        this.progress = f;
    }

    @Nullable
    public final JSONArray getPlayControl() {
        return this.playControl;
    }

    public final void setPlayControl(@Nullable JSONArray jSONArray) {
        this.playControl = jSONArray;
    }

    @Nullable
    public final JSONArray getReplacementText() {
        return this.replacementText;
    }

    public final void setReplacementText(@Nullable JSONArray jSONArray) {
        this.replacementText = jSONArray;
    }

    @Nullable
    public final JSONArray getReplacementImages() {
        return this.replacementImages;
    }

    public final void setReplacementImages(@Nullable JSONArray jSONArray) {
        this.replacementImages = jSONArray;
    }

    @Nullable
    public final JSONArray getOnTapArea() {
        return this.onTapArea;
    }

    public final void setOnTapArea(@Nullable JSONArray jSONArray) {
        this.onTapArea = jSONArray;
    }

    @Nullable
    public final String getFont() {
        return this.font;
    }

    public final void setFont(@Nullable String str) {
        this.font = str;
    }

    @Nullable
    public final String getLottieUrl() {
        return this.lottieUrl;
    }

    public final void setLottieUrl(@Nullable String str) {
        this.lottieUrl = str;
    }

    public final int getLoopCount() {
        return this.loopCount;
    }

    public final void setLoopCount(int i) {
        this.loopCount = i;
    }

    @Nullable
    public final String getRenderMode() {
        return this.renderMode;
    }

    public final void setRenderMode(@Nullable String str) {
        this.renderMode = str;
    }

    public final boolean getTextBold() {
        return this.textBold;
    }

    public final void setTextBold(boolean z) {
        this.textBold = z;
    }

    public final boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final void setAutoPlay(boolean z) {
        this.autoPlay = z;
    }

    public final boolean getTapAreaDebuggable() {
        return this.tapAreaDebuggable;
    }

    public final void setTapAreaDebuggable(boolean z) {
        this.tapAreaDebuggable = z;
    }

    /* JADX INFO: renamed from: com.taobao.android.megadesign.anim.lottie.LottieConfig$Builder, reason: from kotlin metadata */
    /* JADX INFO: compiled from: LottieConfig.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0019\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004J\u000e\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0006J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\u001f\u001a\u00020\u00002\b\u0010\u001f\u001a\u0004\u0018\u00010\u0004J\u000e\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u000bJ\u0010\u0010\"\u001a\u00020\u00002\b\u0010#\u001a\u0004\u0018\u00010\u0004J\u0010\u0010$\u001a\u00020\u00002\b\u0010$\u001a\u0004\u0018\u00010\u000eJ\u0015\u0010%\u001a\u00020\u00002\b\u0010%\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010&J\u0010\u0010'\u001a\u00020\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0004J\u0010\u0010)\u001a\u00020\u00002\b\u0010*\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010+\u001a\u00020\u00002\b\u0010,\u001a\u0004\u0018\u00010\u000eJ\u0015\u0010-\u001a\u00020\u00002\b\u0010-\u001a\u0004\u0018\u00010\u0011¢\u0006\u0002\u0010&J\u0010\u0010.\u001a\u00020\u00002\b\u0010.\u001a\u0004\u0018\u00010\u000eJ\u000e\u0010/\u001a\u00020\u00002\u0006\u00100\u001a\u00020\u0006J\u000e\u00101\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0006R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0012R\u000e\u0010\u0016\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/LottieConfig$Builder;", "", "()V", "mAssetPath", "", "mAutoPlay", "", "mBizId", "mFilePath", "mFont", "mLoopCount", "", "mLottieUrl", "mOnTapArea", "Lcom/alibaba/fastjson/JSONArray;", "mPlayControl", "mRange", "", "Ljava/lang/Float;", "mRenderMode", "mReplacementImages", "mSpeed", "mTapAreaDebuggable", "mTextBold", "mTextDelegate", "assetPath", "filePath", "autoPlay", "bizId", AtomString.ATOM_EXT_create, "Lcom/taobao/android/megadesign/anim/lottie/LottieConfig;", AtomString.ATOM_EXT_font, "loopCount", MUSMonitor.MODULE_MEASURE_KEY_COUNT, "lottieUrl", "url", "playControl", "range", "(Ljava/lang/Float;)Lcom/taobao/android/megadesign/anim/lottie/LottieConfig$Builder;", "renderMode", Constants.KEY_MODE, "replaceImages", "data", "replaceTexts", "replacementText", "speed", "tapArea", "tapAreaDebuggable", "debuggable", "textBold", "isBold", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Companion range(@Nullable Float range) {
            LottieConfig.mRange = range;
            return this;
        }

        @NotNull
        public final Companion assetPath(@Nullable String filePath) {
            LottieConfig.mAssetPath = filePath;
            return this;
        }

        @NotNull
        public final Companion filePath(@Nullable String filePath) {
            LottieConfig.mFilePath = filePath;
            return this;
        }

        @NotNull
        public final Companion bizId(@Nullable String bizId) {
            LottieConfig.mBizId = bizId;
            return this;
        }

        @NotNull
        public final Companion speed(@Nullable Float speed) {
            LottieConfig.mSpeed = speed;
            return this;
        }

        @NotNull
        public final Companion playControl(@Nullable JSONArray playControl) {
            LottieConfig.mPlayControl = playControl;
            return this;
        }

        @NotNull
        public final Companion replaceTexts(@Nullable JSONArray replacementText) {
            LottieConfig.mTextDelegate = replacementText;
            return this;
        }

        @NotNull
        public final Companion font(@Nullable String font) {
            LottieConfig.mFont = font;
            return this;
        }

        @NotNull
        public final Companion lottieUrl(@Nullable String url) {
            LottieConfig.mLottieUrl = url;
            return this;
        }

        @NotNull
        public final Companion loopCount(int count) {
            LottieConfig.mLoopCount = count;
            return this;
        }

        @NotNull
        public final Companion textBold(boolean isBold) {
            LottieConfig.mTextBold = isBold;
            return this;
        }

        @NotNull
        public final Companion renderMode(@Nullable String mode) {
            LottieConfig.mRenderMode = mode;
            return this;
        }

        @NotNull
        public final Companion replaceImages(@Nullable JSONArray data) {
            LottieConfig.mReplacementImages = data;
            return this;
        }

        @NotNull
        public final Companion autoPlay(boolean autoPlay) {
            LottieConfig.mAutoPlay = autoPlay;
            return this;
        }

        @NotNull
        public final Companion tapArea(@Nullable JSONArray tapArea) {
            LottieConfig.mOnTapArea = tapArea;
            return this;
        }

        @NotNull
        public final Companion tapAreaDebuggable(boolean debuggable) {
            LottieConfig.mTapAreaDebuggable = debuggable;
            return this;
        }

        @NotNull
        public final LottieConfig create() {
            LottieConfig lottieConfig = new LottieConfig();
            lottieConfig.setPlayControl(LottieConfig.mPlayControl);
            lottieConfig.setReplacementText(LottieConfig.mTextDelegate);
            lottieConfig.setFont(LottieConfig.mFont);
            lottieConfig.setLottieUrl(LottieConfig.mLottieUrl);
            lottieConfig.setLoopCount(LottieConfig.mLoopCount);
            lottieConfig.setRenderMode(LottieConfig.mRenderMode);
            lottieConfig.setTextBold(LottieConfig.mTextBold);
            lottieConfig.setReplacementImages(LottieConfig.mReplacementImages);
            lottieConfig.setSpeed(LottieConfig.mSpeed);
            lottieConfig.setBizId(LottieConfig.mBizId);
            lottieConfig.setAssetPath(LottieConfig.mAssetPath);
            lottieConfig.setProgress(LottieConfig.mRange);
            lottieConfig.setAutoPlay(LottieConfig.mAutoPlay);
            lottieConfig.setOnTapArea(LottieConfig.mOnTapArea);
            lottieConfig.setTapAreaDebuggable(LottieConfig.mTapAreaDebuggable);
            return lottieConfig;
        }
    }
}
