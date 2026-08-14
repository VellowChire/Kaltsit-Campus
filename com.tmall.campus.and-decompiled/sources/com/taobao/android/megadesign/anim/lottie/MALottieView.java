package com.taobao.android.megadesign.anim.lottie;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.airbnb.lottie.ImageAssetDelegate;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieListener;
import com.airbnb.lottie.LottieTask;
import com.airbnb.lottie.RenderMode;
import com.airbnb.lottie.TextDelegate;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.megadesign.C20053R;
import com.taobao.android.megadesign.anim.lottie.delegate.IFontDelegate;
import com.taobao.android.megadesign.anim.lottie.delegate.LottieLoadTaskListener;
import com.taobao.android.megadesign.anim.lottie.delegate.MAFontDelegate;
import com.taobao.android.megadesign.anim.lottie.delegate.MAImageDelegate;
import com.taobao.android.megadesign.p1456dx.view.ConstantKt;
import com.taobao.android.megadesign.p1456dx.view.Utils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.TLog;
import com.taobao.tao.log.statistics.TLogEventConst;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MALottieView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002:\u0001EB\u0011\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0005B\u001b\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\bB#\b\u0016\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000bJ\u0012\u0010)\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u0002H\u0016J\b\u0010,\u001a\u00020*H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\u0012\u0010-\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00100\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00101\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00102\u001a\u00020*2\b\u0010.\u001a\u0004\u0018\u00010/H\u0016J\u0012\u00103\u001a\u00020*2\b\u00104\u001a\u0004\u0018\u000105H\u0014J0\u00106\u001a\u00020*2\u0006\u00107\u001a\u00020\u00132\u0006\u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\n2\u0006\u0010;\u001a\u00020\nH\u0014J\u0012\u0010<\u001a\u00020\u00132\b\u0010=\u001a\u0004\u0018\u00010>H\u0016J\u0010\u0010?\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u001bJ\b\u0010@\u001a\u00020*H\u0016J\u0010\u0010A\u001a\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u000fJ\u0010\u0010B\u001a\u00020*2\b\u0010C\u001a\u0004\u0018\u00010DR\u000e\u0010\f\u001a\u00020\rX\u0082D¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0017\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0018j\n\u0012\u0006\u0012\u0004\u0018\u00010\u0002`\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u000e\u0010\"\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010%\u001a\u0016\u0012\u0004\u0012\u00020'\u0018\u00010&j\n\u0012\u0004\u0012\u00020'\u0018\u0001`(X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006F"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/MALottieView;", "Lcom/airbnb/lottie/LottieAnimationView;", "Landroid/animation/Animator$AnimatorListener;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attrs", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyleAttr", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "areaClickListener", "Lcom/taobao/android/megadesign/anim/lottie/MALottieView$OnAreaClickEventListener;", "fontAssetDelegate", "Lcom/taobao/android/megadesign/anim/lottie/delegate/MAFontDelegate;", TLogEventConst.PARAM_IS_DEBUG, "", "Ljava/lang/Boolean;", "layoutHeight", "layoutWidth", "listeners", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "loadTaskListener", "Lcom/taobao/android/megadesign/anim/lottie/delegate/LottieLoadTaskListener;", "paint", "Landroid/graphics/Paint;", "getPaint", "()Landroid/graphics/Paint;", "setPaint", "(Landroid/graphics/Paint;)V", "tapAreaDebuggable", "tapAreas", "Lcom/alibaba/fastjson/JSONArray;", "tapRect", "Ljava/util/ArrayList;", "Landroid/graphics/Rect;", "Lkotlin/collections/ArrayList;", "addAnimatorListener", "", "listener", "init", "onAnimationCancel", "animation", "Landroid/animation/Animator;", "onAnimationEnd", "onAnimationRepeat", "onAnimationStart", "onDraw", "canvas", "Landroid/graphics/Canvas;", "onLayout", "changed", "left", "top", "right", "bottom", "onTouchEvent", "event", "Landroid/view/MotionEvent;", "registerLoadTaskListener", "removeAllAnimatorListeners", "setOnAreaClickEventListener", "setUpWithConfig", WeexContainerFragment.KEY_CONFIG, "Lcom/taobao/android/megadesign/anim/lottie/LottieConfig;", "OnAreaClickEventListener", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public class MALottieView extends LottieAnimationView implements Animator.AnimatorListener {
    private final String TAG;
    private OnAreaClickEventListener areaClickListener;
    private MAFontDelegate fontAssetDelegate;
    private Boolean isDebug;
    private int layoutHeight;
    private int layoutWidth;
    private final HashSet<Animator.AnimatorListener> listeners;
    private LottieLoadTaskListener loadTaskListener;

    @NotNull
    private Paint paint;
    private boolean tapAreaDebuggable;
    private JSONArray tapAreas;
    private ArrayList<Rect> tapRect;

    /* JADX INFO: compiled from: MALottieView.kt */
    @Metadata(m86441bv = {1, 0, 3}, m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/taobao/android/megadesign/anim/lottie/MALottieView$OnAreaClickEventListener;", "", "onAreaClick", "", "index", "", "megaDesign_release"}, m86444k = 1, m86445mv = {1, 4, 1})
    public interface OnAreaClickEventListener {
        void onAreaClick(int index);
    }

    public MALottieView(@Nullable Context context) {
        super(context);
        this.TAG = "MALottieView";
        this.listeners = new HashSet<>();
        this.paint = new Paint();
        init();
    }

    public MALottieView(@Nullable Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.TAG = "MALottieView";
        this.listeners = new HashSet<>();
        this.paint = new Paint();
        init();
    }

    public MALottieView(@Nullable Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.TAG = "MALottieView";
        this.listeners = new HashSet<>();
        this.paint = new Paint();
        init();
    }

    private final void init() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "context");
        this.fontAssetDelegate = new MAFontDelegate(context);
        super.addAnimatorListener(this);
        setFontAssetDelegate(this.fontAssetDelegate);
    }

    public void addAnimatorListener(@Nullable Animator.AnimatorListener listener) {
        this.listeners.add(listener);
    }

    public void removeAllAnimatorListeners() {
        super.removeAllAnimatorListeners();
        this.listeners.clear();
        super.addAnimatorListener(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x013a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setUpWithConfig(@Nullable final LottieConfig config) {
        LottieTask lottieTaskFromJsonInputStream;
        RenderMode renderMode;
        MAFontDelegate mAFontDelegate;
        if (config != null) {
            Utils utils = Utils.INSTANCE;
            Pair[] pairArr = new Pair[2];
            Context context = getContext();
            pairArr[0] = TuplesKt.m86450to("ctxName", context != null ? context.getClass().getName() : null);
            pairArr[1] = TuplesKt.m86450to("bizId", config.getBizId());
            utils.utExposure("MALottieView", MapsKt__MapsKt.mapOf(pairArr));
            Float speed = config.getSpeed();
            if (speed != null) {
                setSpeed(speed.floatValue());
            }
            setRepeatCount(config.getLoopCount());
            JSONArray replacementImages = config.getReplacementImages();
            if (replacementImages != null && !replacementImages.isEmpty()) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                JSONArray replacementImages2 = config.getReplacementImages();
                Intrinsics.checkNotNull(replacementImages2);
                Drawable drawable = getDrawable();
                if (!(drawable instanceof LottieDrawable)) {
                    drawable = null;
                }
                setImageAssetDelegate(new MAImageDelegate(context2, replacementImages2, (LottieDrawable) drawable));
            }
            String font = config.getFont();
            if (font != null && !StringsKt__StringsJVMKt.isBlank(font) && (mAFontDelegate = this.fontAssetDelegate) != null) {
                mAFontDelegate.setFontDelegate(new IFontDelegate() { // from class: com.taobao.android.megadesign.anim.lottie.MALottieView.setUpWithConfig.2
                    @Override // com.taobao.android.megadesign.anim.lottie.delegate.IFontDelegate
                    @Nullable
                    public String getFontPath(@Nullable String fontFamily) {
                        return null;
                    }

                    @Override // com.taobao.android.megadesign.anim.lottie.delegate.IFontDelegate
                    @Nullable
                    public Typeface fetchFont(@Nullable String fontFamily) {
                        try {
                            Context context3 = MALottieView.this.getContext();
                            Intrinsics.checkNotNullExpressionValue(context3, "context");
                            return Typeface.createFromAsset(context3.getAssets(), config.getFont());
                        } catch (Throwable unused) {
                            if (config.getTextBold()) {
                                return Typeface.DEFAULT_BOLD;
                            }
                            return null;
                        }
                    }
                });
            }
            JSONArray playControl = config.getPlayControl();
            if (playControl != null && !playControl.isEmpty()) {
                JSONArray playControl2 = config.getPlayControl();
                Intrinsics.checkNotNull(playControl2);
                JSONObject jSONObject = playControl2.getJSONObject(0);
                if (jSONObject != null) {
                    try {
                        String string = jSONObject.getString("start");
                        Intrinsics.checkNotNullExpressionValue(string, "section.getString(\"start\")");
                        int i = Integer.parseInt(string);
                        String string2 = jSONObject.getString("end");
                        Intrinsics.checkNotNullExpressionValue(string2, "section.getString(\"end\")");
                        setMinAndMaxFrame(i, Integer.parseInt(string2));
                        String string3 = jSONObject.getString("loopCount");
                        Intrinsics.checkNotNullExpressionValue(string3, "section.getString(\"loopCount\")");
                        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string3);
                        setRepeatCount(intOrNull != null ? intOrNull.intValue() : 0);
                    } catch (NumberFormatException unused) {
                    }
                    JSONArray playControl3 = config.getPlayControl();
                    Intrinsics.checkNotNull(playControl3);
                    playControl3.remove(jSONObject);
                    setTag(C20053R.string.tag_lottie_play_control, config.getPlayControl());
                }
            }
            String renderMode2 = config.getRenderMode();
            if (renderMode2 != null && !StringsKt__StringsJVMKt.isBlank(renderMode2)) {
                String renderMode3 = config.getRenderMode();
                if (renderMode3 != null) {
                    int iHashCode = renderMode3.hashCode();
                    if (iHashCode == 116909544) {
                        if (renderMode3.equals("hardware")) {
                            renderMode = RenderMode.HARDWARE;
                        }
                        setRenderMode(renderMode);
                    } else {
                        renderMode = (iHashCode == 1319330215 && renderMode3.equals("software")) ? RenderMode.SOFTWARE : RenderMode.AUTOMATIC;
                        setRenderMode(renderMode);
                    }
                }
            }
            JSONArray replacementText = config.getReplacementText();
            if (replacementText != null && !replacementText.isEmpty()) {
                TextDelegate textDelegate = new TextDelegate(this);
                JSONArray replacementText2 = config.getReplacementText();
                if (replacementText2 != null) {
                    for (Object obj : replacementText2) {
                        boolean z = obj instanceof JSONObject;
                        JSONObject jSONObject2 = (JSONObject) (!z ? null : obj);
                        String string4 = jSONObject2 != null ? jSONObject2.getString("key") : null;
                        if (!z) {
                            obj = null;
                        }
                        JSONObject jSONObject3 = (JSONObject) obj;
                        textDelegate.setText(string4, jSONObject3 != null ? jSONObject3.getString("value") : null);
                    }
                }
                setTextDelegate(textDelegate);
            }
            if (config.getProgress() != null) {
                Float progress = config.getProgress();
                Intrinsics.checkNotNull(progress);
                setProgress(progress.floatValue());
            }
            String lottieUrl = config.getLottieUrl();
            if (lottieUrl == null || StringsKt__StringsJVMKt.isBlank(lottieUrl)) {
                String assetPath = config.getAssetPath();
                if (assetPath == null || StringsKt__StringsJVMKt.isBlank(assetPath)) {
                    String filePath = config.getFilePath();
                    if (filePath == null || StringsKt__StringsJVMKt.isBlank(filePath)) {
                        return;
                    } else {
                        lottieTaskFromJsonInputStream = LottieCompositionFactory.fromJsonInputStream(new FileInputStream(config.getFilePath()), (String) null);
                    }
                } else {
                    lottieTaskFromJsonInputStream = LottieCompositionFactory.fromAsset(getContext(), config.getAssetPath(), (String) null);
                }
            } else {
                lottieTaskFromJsonInputStream = LottieCompositionFactory.fromUrl(getContext(), config.getLottieUrl(), config.getLottieUrl());
            }
            lottieTaskFromJsonInputStream.addListener(new LottieListener<LottieComposition>() { // from class: com.taobao.android.megadesign.anim.lottie.MALottieView.setUpWithConfig.5
                public final void onResult(LottieComposition composition) {
                    try {
                        TLog.loge(ConstantKt.MODULE_NAME, MALottieView.this.TAG, "fetched lottie composition");
                        Intrinsics.checkNotNullExpressionValue(composition, "composition");
                        Map images = composition.getImages();
                        Intrinsics.checkNotNullExpressionValue(images, "composition.images");
                        if (!images.isEmpty()) {
                            Iterator it = images.entrySet().iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                } else if (!((LottieImageAsset) ((Map.Entry) it.next()).getValue()).hasBitmap()) {
                                    MALottieView.this.setImageAssetDelegate(new ImageAssetDelegate() { // from class: com.taobao.android.megadesign.anim.lottie.MALottieView.setUpWithConfig.5.2
                                        @Nullable
                                        public final Bitmap fetchBitmap(LottieImageAsset it2) {
                                            Intrinsics.checkNotNullExpressionValue(it2, "it");
                                            return it2.getBitmap();
                                        }
                                    });
                                    break;
                                }
                            }
                        }
                        MALottieView.this.setComposition(composition);
                        if (config.getAutoPlay()) {
                            MALottieView.this.playAnimation();
                        }
                        LottieLoadTaskListener lottieLoadTaskListener = MALottieView.this.loadTaskListener;
                        if (lottieLoadTaskListener != null) {
                            lottieLoadTaskListener.onCompositionLoaded(composition);
                        }
                    } catch (Throwable th) {
                        LottieLoadTaskListener lottieLoadTaskListener2 = MALottieView.this.loadTaskListener;
                        if (lottieLoadTaskListener2 != null) {
                            lottieLoadTaskListener2.onCompositionLoadFailed(th);
                        }
                        AppMonitor.Counter.commit(ConstantKt.MODULE_NAME, "LottieError", th.toString(), 1.0d);
                        TLog.loge(ConstantKt.MODULE_NAME, MALottieView.this.TAG, "init lottie error = " + th);
                    }
                }
            }).addFailureListener(new LottieListener<Throwable>() { // from class: com.taobao.android.megadesign.anim.lottie.MALottieView.setUpWithConfig.6
                public final void onResult(Throwable it) {
                    LottieLoadTaskListener lottieLoadTaskListener = MALottieView.this.loadTaskListener;
                    if (lottieLoadTaskListener != null) {
                        Intrinsics.checkNotNullExpressionValue(it, "it");
                        lottieLoadTaskListener.onCompositionLoadFailed(it);
                    }
                    TLog.loge(ConstantKt.MODULE_NAME, MALottieView.this.TAG, "load error = " + it);
                }
            });
            JSONArray onTapArea = config.getOnTapArea();
            if (onTapArea != null && !onTapArea.isEmpty()) {
                this.tapAreas = config.getOnTapArea();
            }
            this.tapAreaDebuggable = config.getTapAreaDebuggable();
        }
    }

    public void onLayout(boolean changed, int left, int top2, int right, int bottom) {
        JSONArray jSONArray;
        super.onLayout(changed, left, top2, right, bottom);
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (measuredWidth <= 0 || measuredHeight <= 0) {
            return;
        }
        if ((this.layoutWidth == measuredWidth && this.layoutHeight == measuredHeight) || (jSONArray = this.tapAreas) == null) {
            return;
        }
        ArrayList<Rect> arrayList = this.tapRect;
        if (arrayList == null) {
            this.tapRect = new ArrayList<>();
        } else if (arrayList != null) {
            arrayList.clear();
        }
        for (Object obj : jSONArray) {
            if (obj instanceof JSONObject) {
                try {
                    float f = measuredWidth;
                    float f2 = measuredHeight;
                    Rect rect = new Rect((int) (((JSONObject) obj).getFloatValue("left") * f), (int) (((JSONObject) obj).getFloatValue("top") * f2), (int) (f * ((JSONObject) obj).getFloatValue("right")), (int) (f2 * ((JSONObject) obj).getFloatValue("bottom")));
                    ArrayList<Rect> arrayList2 = this.tapRect;
                    if (arrayList2 != null) {
                        arrayList2.add(rect);
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final void registerLoadTaskListener(@Nullable LottieLoadTaskListener listener) {
        this.loadTaskListener = listener;
    }

    public final void setOnAreaClickEventListener(@Nullable OnAreaClickEventListener listener) {
        this.areaClickListener = listener;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(@Nullable Animator animation) {
        for (Animator.AnimatorListener animatorListener : this.listeners) {
            if (animatorListener != null) {
                animatorListener.onAnimationStart(animation);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(@Nullable Animator animation) {
        Object tag = getTag(C20053R.string.tag_lottie_play_control);
        if (!(tag instanceof JSONArray)) {
            tag = null;
        }
        JSONArray jSONArray = (JSONArray) tag;
        if (jSONArray != null && !jSONArray.isEmpty()) {
            JSONObject jSONObject = jSONArray.getJSONObject(0);
            if (jSONObject != null) {
                try {
                    String string = jSONObject.getString("start");
                    Intrinsics.checkNotNullExpressionValue(string, "config.getString(\"start\")");
                    int i = Integer.parseInt(string);
                    String string2 = jSONObject.getString("end");
                    Intrinsics.checkNotNullExpressionValue(string2, "config.getString(\"end\")");
                    setMinAndMaxFrame(i, Integer.parseInt(string2));
                    String string3 = jSONObject.getString("loopCount");
                    Intrinsics.checkNotNullExpressionValue(string3, "config.getString(\"loopCount\")");
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(string3);
                    setRepeatCount(intOrNull != null ? intOrNull.intValue() : 0);
                } catch (NumberFormatException unused) {
                }
                jSONArray.remove(jSONObject);
                playAnimation();
                setTag(C20053R.string.tag_lottie_play_control, jSONArray);
                return;
            }
            return;
        }
        for (Animator.AnimatorListener animatorListener : this.listeners) {
            if (animatorListener != null) {
                animatorListener.onAnimationEnd(animation);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(@Nullable Animator animation) {
        for (Animator.AnimatorListener animatorListener : this.listeners) {
            if (animatorListener != null) {
                animatorListener.onAnimationCancel(animation);
            }
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(@Nullable Animator animation) {
        for (Animator.AnimatorListener animatorListener : this.listeners) {
            if (animatorListener != null) {
                animatorListener.onAnimationRepeat(animation);
            }
        }
    }

    public boolean onTouchEvent(@Nullable MotionEvent event) {
        ArrayList<Rect> arrayList;
        OnAreaClickEventListener onAreaClickEventListener;
        Float fValueOf = event != null ? Float.valueOf(event.getX()) : null;
        Float fValueOf2 = event != null ? Float.valueOf(event.getY()) : null;
        Integer numValueOf = event != null ? Integer.valueOf(event.getAction()) : null;
        if (numValueOf != null && numValueOf.intValue() == 1 && (arrayList = this.tapRect) != null) {
            if (fValueOf == null) {
                return super.onTouchEvent(event);
            }
            if (fValueOf2 == null) {
                return super.onTouchEvent(event);
            }
            Iterator<T> it = arrayList.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (((Rect) it.next()).contains((int) fValueOf.floatValue(), (int) fValueOf2.floatValue()) && (onAreaClickEventListener = this.areaClickListener) != null) {
                    onAreaClickEventListener.onAreaClick(i);
                }
                i++;
            }
        }
        return true;
    }

    @NotNull
    public final Paint getPaint() {
        return this.paint;
    }

    public final void setPaint(@NotNull Paint paint) {
        Intrinsics.checkNotNullParameter(paint, "<set-?>");
        this.paint = paint;
    }

    public void onDraw(@Nullable Canvas canvas) {
        super.onDraw(canvas);
        if (this.tapAreaDebuggable && isDebug()) {
            if (canvas != null) {
                canvas.save();
            }
            ArrayList<Rect> arrayList = this.tapRect;
            if (arrayList != null) {
                for (Rect rect : arrayList) {
                    this.paint.setColor(-16776961);
                    this.paint.setStrokeWidth(10.0f);
                    if (canvas != null) {
                        canvas.drawRect(rect, this.paint);
                    }
                }
            }
        }
    }

    private final boolean isDebug() {
        if (this.isDebug == null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.isDebug = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
        }
        return Intrinsics.areEqual(this.isDebug, Boolean.TRUE);
    }
}
