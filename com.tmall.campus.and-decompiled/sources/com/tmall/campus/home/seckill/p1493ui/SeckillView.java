package com.tmall.campus.home.seckill.p1493ui;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.baidu.mobads.sdk.internal.C5735bn;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.google.android.material.imageview.ShapeableImageView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.home.R$id;
import com.tmall.campus.home.R$layout;
import com.tmall.campus.home.R$string;
import com.tmall.campus.home.seckill.SeckillInfoExtensionsKt;
import com.tmall.campus.home.seckill.SeckillManager;
import com.tmall.campus.home.seckill.bean.SeckillInfo;
import com.tmall.campus.home.seckill.bean.SeckillInfoMapper;
import com.tmall.campus.home.seckill.bean.SeckillResourceCode;
import com.tmall.campus.home.seckill.bean.SeckillShowEvent;
import com.tmall.campus.home.seckill.bean.SeckillStatus;
import com.tmall.campus.home.seckill.timer.CountDownView;
import com.tmall.campus.home.seckill.timer.CustomCountDownTimer;
import com.tmall.campus.home.seckill.timer.DynamicConfig;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.route.INavigator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: SeckillView.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\tH\u0002J\b\u0010\u001f\u001a\u00020\u001dH\u0002J\u0010\u0010 \u001a\u00020\u001d2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J\b\u0010!\u001a\u00020\u001dH\u0014J\b\u0010\"\u001a\u00020\u001dH\u0002J\u000e\u0010#\u001a\u00020\u001d2\u0006\u0010$\u001a\u00020%J\u0010\u0010&\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(H\u0002J\b\u0010)\u001a\u00020\u001dH\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006*"}, m86443d2 = {"Lcom/tmall/campus/home/seckill/ui/SeckillView;", "Landroid/widget/LinearLayout;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;)V", "attributeSet", "Landroid/util/AttributeSet;", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "defStyle", "", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "TAG", "", "clCountdown", "Landroidx/constraintlayout/widget/ConstraintLayout;", "countDownView", "Lcom/tmall/campus/home/seckill/timer/CountDownView;", "intervalCdTimer", "Lcom/tmall/campus/home/seckill/timer/CustomCountDownTimer;", "itemJumpUrl", "ivContent", "Lcom/google/android/material/imageview/ShapeableImageView;", "ivTimeBg", "Landroid/widget/ImageView;", "seckInfoMapper", "Lcom/tmall/campus/home/seckill/bean/SeckillInfoMapper;", "tvCountDownStatus", "Landroid/widget/TextView;", "changeBgColor", "", "color", "checkNextActivity", "initView", "onAttachedToWindow", "releaseTimer", "setData", "data", "Lcom/tmall/campus/home/seckill/bean/SeckillResourceCode$SeckillActivities;", "updateCountdownView", "seckillInfo", "Lcom/tmall/campus/home/seckill/bean/SeckillInfo;", "updateUI", "biz_home_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nSeckillView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SeckillView.kt\ncom/tmall/campus/home/seckill/ui/SeckillView\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,186:1\n1#2:187\n*E\n"})
public final class SeckillView extends LinearLayout {

    @NotNull
    public final String TAG;
    public ConstraintLayout clCountdown;
    public CountDownView countDownView;

    @Nullable
    public CustomCountDownTimer intervalCdTimer;

    @Nullable
    public String itemJumpUrl;
    public ShapeableImageView ivContent;
    public ImageView ivTimeBg;
    public SeckillInfoMapper seckInfoMapper;
    public TextView tvCountDownStatus;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeckillView(@NotNull Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SeckillView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeckillView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "SeckillView";
        initView(context);
    }

    public final void initView(Context context) {
        this.seckInfoMapper = new SeckillInfoMapper();
        View viewInflate = LayoutInflater.from(context).inflate(R$layout.view_seckill, (ViewGroup) this, true);
        View viewFindViewById = viewInflate.findViewById(R$id.countdown_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.countDownView = (CountDownView) viewFindViewById;
        View viewFindViewById2 = viewInflate.findViewById(R$id.tv_countdown_status);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.tvCountDownStatus = (TextView) viewFindViewById2;
        View viewFindViewById3 = viewInflate.findViewById(R$id.iv_bg_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.ivTimeBg = (ImageView) viewFindViewById3;
        View viewFindViewById4 = viewInflate.findViewById(R$id.iv_content);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivContent = (ShapeableImageView) viewFindViewById4;
        View viewFindViewById5 = viewInflate.findViewById(R$id.cl_countdown);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.clCountdown = (ConstraintLayout) viewFindViewById5;
        CountDownView countDownView = this.countDownView;
        if (countDownView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownView");
            countDownView = null;
        }
        countDownView.setOnCountdownEndListener(new CountDownView.OnCountdownEndListener() { // from class: com.tmall.campus.home.seckill.ui.SeckillView$initView$1$1
            @Override // com.tmall.campus.home.seckill.timer.CountDownView.OnCountdownEndListener
            public void onEnd(@Nullable CountDownView cv) {
                if (cv == null) {
                    return;
                }
                this.this$0.updateUI();
                this.this$0.checkNextActivity();
            }
        });
        Intrinsics.checkNotNull(viewInflate);
        ViewExtensionsKt.setOnThrottleClickListener(viewInflate, new Function0<Unit>() { // from class: com.tmall.campus.home.seckill.ui.SeckillView$initView$1$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                String str = this.this$0.itemJumpUrl;
                if (str != null) {
                    SeckillView seckillView = this.this$0;
                    INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
                    if (iNavigator != null) {
                        Context context2 = seckillView.getContext();
                        Uri uri = Uri.parse(str);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        iNavigator.openPage(context2, uri);
                    }
                }
            }
        });
    }

    public final void changeBgColor(int color) {
        ImageView imageView = this.ivTimeBg;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTimeBg");
            imageView = null;
        }
        Drawable drawable = imageView.getDrawable();
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_ATOP));
        ImageView imageView3 = this.ivTimeBg;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivTimeBg");
        } else {
            imageView2 = imageView3;
        }
        imageView2.setImageDrawable(drawable);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void setData(@NotNull SeckillResourceCode.SeckillActivities data) {
        Intrinsics.checkNotNullParameter(data, "data");
        List<SeckillResourceCode.SeckillActivity> activities = data.getActivities();
        List<SeckillInfo> listTransform = null;
        SeckillInfoMapper seckillInfoMapper = null;
        List listFilterNotNull = activities != null ? CollectionsKt___CollectionsKt.filterNotNull(activities) : null;
        SeckillManager seckillManager = SeckillManager.INSTANCE;
        if (listFilterNotNull != null) {
            SeckillInfoMapper seckillInfoMapper2 = this.seckInfoMapper;
            if (seckillInfoMapper2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("seckInfoMapper");
            } else {
                seckillInfoMapper = seckillInfoMapper2;
            }
            listTransform = seckillInfoMapper.transform(listFilterNotNull);
        }
        seckillManager.setActivities(listTransform);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        Log.d(this.TAG, "onAttachedToWindow:");
        super.onAttachedToWindow();
        updateUI();
        checkNextActivity();
    }

    public final void updateUI() {
        ShapeableImageView shapeableImageView;
        SeckillManager seckillManager = SeckillManager.INSTANCE;
        SeckillInfo currentShowSeckillInfo = seckillManager.getCurrentShowSeckillInfo();
        int i = 8;
        if (currentShowSeckillInfo == null || !SeckillInfoExtensionsKt.isContentValid(currentShowSeckillInfo) || (seckillManager.isCountdownExits() && !SeckillInfoExtensionsKt.isTimerValid(currentShowSeckillInfo))) {
            ViewExtensionsKt.gone(this);
        } else {
            ViewExtensionsKt.visible(this);
            String imgUrl = currentShowSeckillInfo.getImgUrl();
            ConstraintLayout constraintLayout = null;
            if (imgUrl != null) {
                ShapeableImageView shapeableImageView2 = this.ivContent;
                if (shapeableImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivContent");
                    shapeableImageView = null;
                } else {
                    shapeableImageView = shapeableImageView2;
                }
                ImageViewExtensionsKt.load(shapeableImageView, imgUrl, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            this.itemJumpUrl = currentShowSeckillInfo.getJumpUrl();
            if (!seckillManager.isCountdownExits()) {
                ConstraintLayout constraintLayout2 = this.clCountdown;
                if (constraintLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCountdown");
                } else {
                    constraintLayout = constraintLayout2;
                }
                ViewExtensionsKt.gone(constraintLayout);
            } else {
                updateCountdownView(currentShowSeckillInfo);
            }
            i = 0;
        }
        LiveEventBus.send$default(LiveEventBus.INSTANCE, new SeckillShowEvent(i), false, false, 6, null);
    }

    public final void updateCountdownView(SeckillInfo seckillInfo) {
        ConstraintLayout constraintLayout = this.clCountdown;
        CountDownView countDownView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCountdown");
            constraintLayout = null;
        }
        ViewExtensionsKt.visible(constraintLayout);
        Resource resource = Resource.INSTANCE;
        int iSafeParseColor = resource.safeParseColor(seckillInfo.getCountDownColor(), resource.getColor(R$color.color_FF2842));
        changeBgColor(iSafeParseColor);
        DynamicConfig.Builder builder = new DynamicConfig.Builder();
        builder.setTimeTextColor(Integer.valueOf(iSafeParseColor));
        builder.setConvertDaysToHours(true);
        CountDownView countDownView2 = this.countDownView;
        if (countDownView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownView");
            countDownView2 = null;
        }
        countDownView2.dynamicShow(builder.build());
        if (seckillInfo.getStatus() == SeckillStatus.PREHEATING) {
            TextView textView = this.tvCountDownStatus;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCountDownStatus");
                textView = null;
            }
            String preheatText = seckillInfo.getPreheatText();
            textView.setText((preheatText == null || StringsKt__StringsJVMKt.isBlank(preheatText)) ? Resource.getString(R$string.default_preheat_text) : seckillInfo.getPreheatText());
            Long activeTime = seckillInfo.getActiveTime();
            Intrinsics.checkNotNull(activeTime);
            long jLongValue = activeTime.longValue() - System.currentTimeMillis();
            CountDownView countDownView3 = this.countDownView;
            if (countDownView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownView");
            } else {
                countDownView = countDownView3;
            }
            countDownView.start(jLongValue);
            return;
        }
        if (seckillInfo.getStatus() == SeckillStatus.ONGOING) {
            TextView textView2 = this.tvCountDownStatus;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCountDownStatus");
                textView2 = null;
            }
            String activeText = seckillInfo.getActiveText();
            textView2.setText((activeText == null || StringsKt__StringsJVMKt.isBlank(activeText)) ? Resource.getString(R$string.default_active_text) : seckillInfo.getActiveText());
            Long endTime = seckillInfo.getEndTime();
            Intrinsics.checkNotNull(endTime);
            long jLongValue2 = endTime.longValue() - System.currentTimeMillis();
            CountDownView countDownView4 = this.countDownView;
            if (countDownView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("countDownView");
            } else {
                countDownView = countDownView4;
            }
            countDownView.start(jLongValue2);
        }
    }

    public final void checkNextActivity() {
        SeckillInfo nextShowSeckillInfo;
        long jLongValue;
        SeckillManager seckillManager = SeckillManager.INSTANCE;
        if (seckillManager.isCountdownExits()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (seckillManager.isActivityEnd(jCurrentTimeMillis) && (nextShowSeckillInfo = seckillManager.getNextShowSeckillInfo()) != null && SeckillInfoExtensionsKt.isTimerValid(nextShowSeckillInfo) && seckillManager.needCountdownForNext(jCurrentTimeMillis)) {
                Long preheatTime = nextShowSeckillInfo.getPreheatTime();
                if (preheatTime != null) {
                    jLongValue = preheatTime.longValue();
                } else {
                    Long activeTime = nextShowSeckillInfo.getActiveTime();
                    jLongValue = activeTime != null ? activeTime.longValue() - C5735bn.f21294e : 0L;
                }
                long j = jLongValue - jCurrentTimeMillis;
                if (j < 0) {
                    return;
                }
                releaseTimer();
                CustomCountDownTimer customCountDownTimer = new CustomCountDownTimer(j) { // from class: com.tmall.campus.home.seckill.ui.SeckillView.checkNextActivity.1
                    @Override // com.tmall.campus.home.seckill.timer.CustomCountDownTimer
                    public void onTick(long millisUntilFinished) {
                    }

                    @Override // com.tmall.campus.home.seckill.timer.CustomCountDownTimer
                    public void onFinish() {
                        this.updateUI();
                    }
                };
                this.intervalCdTimer = customCountDownTimer;
                customCountDownTimer.start();
            }
        }
    }

    public final void releaseTimer() {
        CustomCountDownTimer customCountDownTimer = this.intervalCdTimer;
        if (customCountDownTimer != null) {
            customCountDownTimer.stop();
        }
        this.intervalCdTimer = null;
    }
}
