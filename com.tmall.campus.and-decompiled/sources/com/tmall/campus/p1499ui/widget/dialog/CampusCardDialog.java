package com.tmall.campus.p1499ui.widget.dialog;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.api.DRouter;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.PAGViewExtensionsKt;
import com.tmall.campus.p1499ui.R$color;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$drawable;
import com.tmall.campus.p1499ui.R$id;
import com.tmall.campus.p1499ui.R$layout;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.R$style;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.bean.CardInfo;
import com.tmall.campus.p1499ui.bean.PrizeInfo;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.enums.PrizeType;
import com.tmall.campus.p1499ui.enums.RecordStatus;
import com.tmall.campus.p1499ui.manager.CampusCardResManager;
import com.tmall.campus.p1499ui.util.BeanUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.FixedPAGView;
import com.tmall.campus.p1499ui.widget.FlowerLoadingView;
import com.tmall.campus.p1499ui.widget.ScratchCardView;
import com.tmall.campus.p1499ui.widget.dialog.api.CampusCardRepository;
import com.tmall.campus.p1499ui.widget.dialog.bean.ReceiveCardStatus;
import com.tmall.campus.route.INavigator;
import com.tmall.campus.route.IUserCenter;
import com.tmall.campus.route.LocalUrlConfig;
import com.tmall.campus.utils.ToastUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobKt__JobKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.libpag.PAGView;

/* JADX INFO: compiled from: CampusCardDialog.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\u0018\u0000 l2\u00020\u0001:\u0001lB\u0017\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010,\u001a\u00020+¢\u0006\u0004\bj\u0010kJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u000f\u0010\u0007\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0004J\u000f\u0010\b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0004J\u0019\u0010\u000b\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u000f\u001a\u0004\u0018\u00010\rH\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u0018\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0015\u0010\u0004J\u000f\u0010\u0016\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0004J!\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u0017\u001a\u00020\r2\b\b\u0002\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001c\u0010\u0004J\u000f\u0010\u001d\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001e\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0002H\u0002¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0002H\u0002¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\"\u0010\u0004J\u0019\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#H\u0014¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u0002H\u0016¢\u0006\u0004\b'\u0010\u0004R\u0014\u0010)\u001a\u00020(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0016\u0010/\u001a\u00020.8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b/\u00100R\u0016\u00102\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u0016\u00105\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u00108\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010:\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u00103R\u0016\u0010;\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b;\u00106R\u0016\u0010<\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00103R\u0016\u0010=\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b=\u00103R\u0016\u0010?\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010A\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bA\u00103R\u0016\u0010B\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010C\u001a\u0002078\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bC\u00109R\u0016\u0010D\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u00103R\u0016\u0010E\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u00106R\u0016\u0010F\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bF\u00106R\u0016\u0010G\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bG\u00106R\u0016\u0010H\u001a\u0002048\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u00106R\u0016\u0010J\u001a\u00020I8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bJ\u0010KR\u001d\u0010Q\u001a\u0004\u0018\u00010L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010N\u001a\u0004\bO\u0010PR\u0018\u0010R\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010@R\u0018\u0010T\u001a\u0004\u0018\u00010S8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0016\u0010V\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010Y\u001a\u00020X8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bY\u0010ZR*\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR*\u0010b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010[8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bb\u0010]\u001a\u0004\bc\u0010_\"\u0004\bd\u0010aR\u0017\u0010f\u001a\u00020e8\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i¨\u0006m"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/CampusCardDialog;", "Landroid/app/Dialog;", "", "initView", "()V", "initCardView", "initListener", "accept", "goCheck", "Lcom/tmall/campus/ui/bean/PrizeInfo;", "data", "updateCardView", "(Lcom/tmall/campus/ui/bean/PrizeInfo;)V", "", "recordId", "jumpUrl", "receivePrize", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cardRecordId", "scratchCard", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showLoading", "hideLoading", "uriStr", "", "needCloseCard", "navigate", "(Ljava/lang/String;Z)V", "playPAG", "flipCard", "flipToBack", "hideOtherElements", "showOtherElements", "startCardAnimation", "startCollectAnimation", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "dismiss", "Landroid/app/Activity;", "activity", "Landroid/app/Activity;", "Lcom/tmall/campus/ui/bean/CardInfo;", "cardInfo", "Lcom/tmall/campus/ui/bean/CardInfo;", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "pagCardAnim", "Lcom/tmall/campus/ui/widget/FixedPAGView;", "Landroid/widget/ImageView;", "ivCardTitle", "Landroid/widget/ImageView;", "Landroid/widget/TextView;", "tvCardTip", "Landroid/widget/TextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "clCardContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "ivCard", "tvCollect", "ivClose", "ivFlip", "Landroid/widget/FrameLayout;", "flCardBack", "Landroid/widget/FrameLayout;", "ivCardBack", "flRewardArea", "clWin", "ivReward", "tvRewardTitle", "tvRewardDesc", "tvViewReward", "tvNoWin", "Lcom/tmall/campus/ui/widget/ScratchCardView;", "scratchCardView", "Lcom/tmall/campus/ui/widget/ScratchCardView;", "Lcom/tmall/campus/route/IUserCenter;", "userCenter$delegate", "Lkotlin/Lazy;", "getUserCenter", "()Lcom/tmall/campus/route/IUserCenter;", "userCenter", "loadingLayout", "Landroid/widget/PopupWindow;", "popupWindow", "Landroid/widget/PopupWindow;", "isCardFlipped", "Z", "Lkotlinx/coroutines/CoroutineScope;", "dialogScope", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/Function0;", "onCloseClickListener", "Lkotlin/jvm/functions/Function0;", "getOnCloseClickListener", "()Lkotlin/jvm/functions/Function0;", "setOnCloseClickListener", "(Lkotlin/jvm/functions/Function0;)V", "onCollectClickListener", "getOnCollectClickListener", "setOnCollectClickListener", "", "margin12", "I", "getMargin12", "()I", "<init>", "(Landroid/app/Activity;Lcom/tmall/campus/ui/bean/CardInfo;)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCampusCardDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusCardDialog.kt\ncom/tmall/campus/ui/widget/dialog/CampusCardDialog\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,666:1\n1#2:667\n*E\n"})
public final class CampusCardDialog extends Dialog {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public final Activity activity;

    @NotNull
    public final CardInfo cardInfo;
    public ConstraintLayout clCardContainer;
    public ConstraintLayout clWin;

    @NotNull
    public final CoroutineScope dialogScope;
    public FrameLayout flCardBack;
    public FrameLayout flRewardArea;
    public boolean isCardFlipped;
    public ImageView ivCard;
    public ImageView ivCardBack;
    public ImageView ivCardTitle;
    public ImageView ivClose;
    public ImageView ivFlip;
    public ImageView ivReward;

    @Nullable
    public FrameLayout loadingLayout;
    public final int margin12;

    @Nullable
    public Function0<Unit> onCloseClickListener;

    @Nullable
    public Function0<Unit> onCollectClickListener;
    public FixedPAGView pagCardAnim;

    @Nullable
    public PopupWindow popupWindow;
    public ScratchCardView scratchCardView;
    public TextView tvCardTip;
    public TextView tvCollect;
    public TextView tvNoWin;
    public TextView tvRewardDesc;
    public TextView tvRewardTitle;
    public TextView tvViewReward;

    /* JADX INFO: renamed from: userCenter$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy userCenter;

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.CampusCardDialog$receivePrize$1 */
    /* JADX INFO: compiled from: CampusCardDialog.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.CampusCardDialog", m86453f = "CampusCardDialog.kt", m86454i = {0, 0}, m86455l = {310}, m86456m = "receivePrize", m86457n = {"this", "jumpUrl"}, m86458s = {"L$0", "L$1"})
    public static final class C229291 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C229291(Continuation<? super C229291> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CampusCardDialog.this.receivePrize(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.CampusCardDialog$scratchCard$1 */
    /* JADX INFO: compiled from: CampusCardDialog.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.CampusCardDialog", m86453f = "CampusCardDialog.kt", m86454i = {0}, m86455l = {333}, m86456m = "scratchCard", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C229311 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C229311(Continuation<? super C229311> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CampusCardDialog.this.scratchCard(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CampusCardDialog(@NotNull Activity activity, @NotNull CardInfo cardInfo) {
        super(activity, R$style.FullScreenDialogTheme);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        this.activity = activity;
        this.cardInfo = cardInfo;
        this.userCenter = LazyKt__LazyJVMKt.lazy(new Function0<IUserCenter>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$userCenter$2
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final IUserCenter invoke() {
                return (IUserCenter) DRouter.build(IUserCenter.class).getService(new Object[0]);
            }
        });
        this.dialogScope = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(JobKt__JobKt.Job$default(null, 1, null)));
        this.margin12 = (int) Resource.getDimens(R$dimen.dp_12);
    }

    /* JADX INFO: compiled from: CampusCardDialog.kt */
    @Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/dialog/CampusCardDialog$Companion;", "", "()V", "CAMPUS_CARD_PAG", "", "newInstance", "Lcom/tmall/campus/ui/widget/dialog/CampusCardDialog;", "activity", "Landroid/app/Activity;", "cardInfo", "Lcom/tmall/campus/ui/bean/CardInfo;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final CampusCardDialog newInstance(@NotNull Activity activity, @NotNull CardInfo cardInfo) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
            return new CampusCardDialog(activity, cardInfo);
        }
    }

    public final IUserCenter getUserCenter() {
        return (IUserCenter) this.userCenter.getValue();
    }

    @Nullable
    public final Function0<Unit> getOnCloseClickListener() {
        return this.onCloseClickListener;
    }

    @Nullable
    public final Function0<Unit> getOnCollectClickListener() {
        return this.onCollectClickListener;
    }

    @Override // android.app.Dialog
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(1);
        setContentView(R$layout.dialog_campus_card);
        initView();
        startCardAnimation();
    }

    public final void initView() {
        View viewFindViewById = findViewById(R$id.pag_card_anim);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.pagCardAnim = (FixedPAGView) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_card_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivCardTitle = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.tv_card_tip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.tvCardTip = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.cl_card_container);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.clCardContainer = (ConstraintLayout) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.iv_card);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.ivCard = (ImageView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_collect);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvCollect = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.ivClose = (ImageView) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.iv_flip);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.ivFlip = (ImageView) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.fl_card_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.flCardBack = (FrameLayout) viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.iv_card_back);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivCardBack = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.fl_reward_area);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.flRewardArea = (FrameLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R$id.cl_win);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById12, "findViewById(...)");
        this.clWin = (ConstraintLayout) viewFindViewById12;
        View viewFindViewById13 = findViewById(R$id.iv_reward);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById13, "findViewById(...)");
        this.ivReward = (ImageView) viewFindViewById13;
        View viewFindViewById14 = findViewById(R$id.tv_reward_title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById14, "findViewById(...)");
        this.tvRewardTitle = (TextView) viewFindViewById14;
        View viewFindViewById15 = findViewById(R$id.tv_reward_desc);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById15, "findViewById(...)");
        this.tvRewardDesc = (TextView) viewFindViewById15;
        View viewFindViewById16 = findViewById(R$id.tv_view_reward);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById16, "findViewById(...)");
        this.tvViewReward = (TextView) viewFindViewById16;
        View viewFindViewById17 = findViewById(R$id.tv_no_win);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById17, "findViewById(...)");
        this.tvNoWin = (TextView) viewFindViewById17;
        View viewFindViewById18 = findViewById(R$id.scratch_card_view);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById18, "findViewById(...)");
        this.scratchCardView = (ScratchCardView) viewFindViewById18;
        hideOtherElements();
        FrameLayout frameLayout = this.flCardBack;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("flCardBack");
            frameLayout = null;
        }
        ViewExtensionsKt.gone(frameLayout);
        initCardView();
        initListener();
        Logger.INSTANCE.customExposure(BlockEnum.PAGE_CARDCOLLECTION_POP_UP.getBlock(), BlockEnum.CARDCOLLECTION_POP_UP_SHOW.getBlock(), "", BeanUtils.INSTANCE.beanToMap(this.cardInfo));
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void initCardView() {
        TextView textView;
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        String frontImageUrl = this.cardInfo.getFrontImageUrl();
        ConstraintLayout constraintLayout = null;
        if (frontImageUrl != null) {
            String localImagePath = CampusCardResManager.INSTANCE.getLocalImagePath(frontImageUrl);
            ImageView imageView4 = this.ivCard;
            if (imageView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCard");
                imageView3 = null;
            } else {
                imageView3 = imageView4;
            }
            ImageViewExtensionsKt.load(imageView3, localImagePath, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.bg_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        String backImageUrl = this.cardInfo.getBackImageUrl();
        if (backImageUrl != null) {
            String localImagePath2 = CampusCardResManager.INSTANCE.getLocalImagePath(backImageUrl);
            ImageView imageView5 = this.ivCardBack;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivCardBack");
                imageView2 = null;
            } else {
                imageView2 = imageView5;
            }
            ImageViewExtensionsKt.load(imageView2, localImagePath2, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.bg_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        Resource resource = Resource.INSTANCE;
        Drawable drawable = resource.getDrawable(R$drawable.bg_normal_card_view);
        if (drawable != null) {
            drawable.setColorFilter(new PorterDuffColorFilter(resource.safeParseColor(this.cardInfo.getButtonColor(), R$color.color_15D1B7), PorterDuff.Mode.SRC_IN));
        }
        TextView textView2 = this.tvViewReward;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
            textView2 = null;
        }
        textView2.setBackground(drawable);
        TextView textView3 = this.tvNoWin;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
            textView3 = null;
        }
        textView3.setTextColor(resource.safeParseColor(this.cardInfo.getWishColor(), R$color.color_999999));
        String cardEvent = this.cardInfo.getCardEvent();
        if (cardEvent == null) {
            textView = this.tvCollect;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
                textView = null;
            }
            textView.setText(Resource.getString(R$string.collect_card));
            imageView = this.ivClose;
            if (imageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                imageView = null;
            }
            ViewExtensionsKt.gone(imageView);
        } else {
            int iHashCode = cardEvent.hashCode();
            if (iHashCode != 1455416136) {
                if (iHashCode != 2034072136) {
                    if (iHashCode == 2056142927 && cardEvent.equals("TASK_CENTER")) {
                        TextView textView4 = this.tvCollect;
                        if (textView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
                            textView4 = null;
                        }
                        textView4.setText(Resource.getString(R$string.go_to_main_hall));
                        ImageView imageView6 = this.ivClose;
                        if (imageView6 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                            imageView6 = null;
                        }
                        ViewExtensionsKt.visible(imageView6);
                    }
                } else if (cardEvent.equals("HONG_FLOWER_EXCHANGE")) {
                    TextView textView5 = this.tvCollect;
                    if (textView5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
                        textView5 = null;
                    }
                    textView5.setText(Resource.getString(R$string.collect_card));
                    ImageView imageView7 = this.ivClose;
                    if (imageView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("ivClose");
                        imageView7 = null;
                    }
                    ViewExtensionsKt.gone(imageView7);
                }
                textView = this.tvCollect;
                if (textView == null) {
                }
                textView.setText(Resource.getString(R$string.collect_card));
                imageView = this.ivClose;
                if (imageView == null) {
                }
                ViewExtensionsKt.gone(imageView);
            } else if (cardEvent.equals("FIRST_GET_CARD")) {
            }
        }
        TextView textView6 = this.tvNoWin;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
            textView6 = null;
        }
        ViewExtensionsKt.visible(textView6);
        TextView textView7 = this.tvNoWin;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
            textView7 = null;
        }
        textView7.setText(Resource.getString(R$string.lottery_scratching));
        ConstraintLayout constraintLayout2 = this.clWin;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clWin");
        } else {
            constraintLayout = constraintLayout2;
        }
        ViewExtensionsKt.gone(constraintLayout);
    }

    public final void initListener() {
        TextView textView = this.tvCollect;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
            textView = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.initListener.1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX WARN: Code restructure failed: missing block: B:16:0x0035, code lost:
            
                if (r0.equals("HONG_FLOWER_EXCHANGE") == false) goto L21;
             */
            /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
            
                if (r0.equals("FIRST_GET_CARD") != false) goto L20;
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0040, code lost:
            
                r3.this$0.accept();
             */
            /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
            
                return;
             */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final void invoke2() {
                String cardEvent = CampusCardDialog.this.cardInfo.getCardEvent();
                if (cardEvent != null) {
                    int iHashCode = cardEvent.hashCode();
                    if (iHashCode != 1455416136) {
                        if (iHashCode != 2034072136) {
                            if (iHashCode == 2056142927 && cardEvent.equals("TASK_CENTER")) {
                                CampusCardDialog.this.goCheck();
                                return;
                            }
                        }
                    }
                }
                CampusCardDialog.this.accept();
            }
        });
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView2 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView2, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.initListener.2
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
                Function0<Unit> onCloseClickListener = CampusCardDialog.this.getOnCloseClickListener();
                if (onCloseClickListener != null) {
                    onCloseClickListener.invoke();
                }
                CampusCardDialog.this.dismiss();
            }
        });
        ImageView imageView3 = this.ivFlip;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFlip");
            imageView3 = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView3, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.initListener.3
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
                Logger.INSTANCE.viewClick(BlockEnum.PAGE_CARDCOLLECTION_POP_UP.getBlock(), BlockEnum.CARDCOLLECTION_POP_UP_FLIP.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, CampusCardDialog.this.cardInfo));
                CampusCardDialog.this.flipCard();
            }
        });
        ScratchCardView scratchCardView = this.scratchCardView;
        if (scratchCardView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("scratchCardView");
            scratchCardView = null;
        }
        scratchCardView.setOnScratchStartListener(new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.initListener.4
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.CampusCardDialog$initListener$4$1, reason: invalid class name */
            /* JADX INFO: compiled from: CampusCardDialog.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.CampusCardDialog$initListener$4$1", m86453f = "CampusCardDialog.kt", m86454i = {}, m86455l = {225}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nCampusCardDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusCardDialog.kt\ncom/tmall/campus/ui/widget/dialog/CampusCardDialog$initListener$4$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,666:1\n1#2:667\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                int label;
                final /* synthetic */ CampusCardDialog this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(CampusCardDialog campusCardDialog, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = campusCardDialog;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                @Nullable
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        String cardRecordId = this.this$0.cardInfo.getCardRecordId();
                        if (cardRecordId != null) {
                            CampusCardDialog campusCardDialog = this.this$0;
                            this.label = 1;
                            if (campusCardDialog.scratchCard(cardRecordId, this) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                BuildersKt__Builders_commonKt.launch$default(CampusCardDialog.this.dialogScope, null, null, new AnonymousClass1(CampusCardDialog.this, null), 3, null);
            }
        });
        ImageView imageView4 = this.ivCardBack;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCardBack");
        } else {
            imageView = imageView4;
        }
        ViewExtensionsKt.setOnThrottleClickListener(imageView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.initListener.5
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
                String brandJumpUrl = CampusCardDialog.this.cardInfo.getBrandJumpUrl();
                if (brandJumpUrl != null) {
                    CampusCardDialog.this.navigate(brandJumpUrl, false);
                }
            }
        });
    }

    public final void accept() {
        Logger.INSTANCE.viewClick(BlockEnum.PAGE_CARDCOLLECTION_POP_UP.getBlock(), BlockEnum.CARDCOLLECTION_POP_UP_ACCEPT.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, this.cardInfo));
        startCollectAnimation();
    }

    public final void goCheck() {
        Logger.INSTANCE.viewClick(BlockEnum.PAGE_CARDCOLLECTION_POP_UP.getBlock(), BlockEnum.CARDCOLLECTION_POP_UP_CHECK.getBlock(), UTDataUtil.INSTANCE.getArgsData(null, this.cardInfo));
        navigate$default(this, LocalUrlConfig.INSTANCE.getCOLLECTION_CARD_URL(), false, 2, null);
    }

    public final void updateCardView(final PrizeInfo data) {
        ImageView imageView;
        Unit unit;
        if (data != null) {
            View view = null;
            if (Intrinsics.areEqual(data.getPrizeType(), PrizeType.NOT_AWARD.getValue())) {
                TextView textView = this.tvNoWin;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
                    textView = null;
                }
                ViewExtensionsKt.visible(textView);
                String prizeName = data.getPrizeName();
                if (prizeName != null) {
                    TextView textView2 = this.tvNoWin;
                    if (textView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
                        textView2 = null;
                    }
                    textView2.setText(prizeName);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    TextView textView3 = this.tvNoWin;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
                        textView3 = null;
                    }
                    textView3.setText(Resource.getString(R$string.lottery_no_win_tip));
                }
                ConstraintLayout constraintLayout = this.clWin;
                if (constraintLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clWin");
                } else {
                    view = constraintLayout;
                }
                ViewExtensionsKt.gone(view);
                return;
            }
            TextView textView4 = this.tvNoWin;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvNoWin");
                textView4 = null;
            }
            ViewExtensionsKt.gone(textView4);
            ConstraintLayout constraintLayout2 = this.clWin;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clWin");
                constraintLayout2 = null;
            }
            ViewExtensionsKt.visible(constraintLayout2);
            String prizeImage = data.getPrizeImage();
            if (prizeImage != null) {
                ImageView imageView2 = this.ivReward;
                if (imageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivReward");
                    imageView = null;
                } else {
                    imageView = imageView2;
                }
                ImageViewExtensionsKt.load(imageView, prizeImage, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : R$drawable.bg_placeholder, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
            String prizeName2 = data.getPrizeName();
            if (prizeName2 != null) {
                TextView textView5 = this.tvRewardTitle;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRewardTitle");
                    textView5 = null;
                }
                textView5.setText(prizeName2);
            }
            String prizeDescription = data.getPrizeDescription();
            if (prizeDescription != null) {
                TextView textView6 = this.tvRewardDesc;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRewardDesc");
                    textView6 = null;
                }
                textView6.setText(prizeDescription);
            }
            String prizeType = data.getPrizeType();
            if (Intrinsics.areEqual(prizeType, PrizeType.SELLER_COUPON.getValue()) || Intrinsics.areEqual(prizeType, PrizeType.EC_LATOUR.getValue())) {
                if (Intrinsics.areEqual(data.getRecordStatus(), RecordStatus.ISSUED.getValue())) {
                    TextView textView7 = this.tvViewReward;
                    if (textView7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                        textView7 = null;
                    }
                    textView7.setText(Resource.getString(R$string.check_immediately));
                    TextView textView8 = this.tvViewReward;
                    if (textView8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                    } else {
                        view = textView8;
                    }
                    ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$6
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                            String buttonJumpUrl = data.getButtonJumpUrl();
                            if (buttonJumpUrl != null) {
                                CampusCardDialog.navigate$default(this, buttonJumpUrl, false, 2, null);
                            }
                        }
                    });
                    return;
                }
                TextView textView9 = this.tvViewReward;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                    textView9 = null;
                }
                textView9.setText(Resource.getString(R$string.lottery_go_receive));
                TextView textView10 = this.tvViewReward;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                } else {
                    view = textView10;
                }
                ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$7
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        IUserCenter userCenter = this.this$0.getUserCenter();
                        if (userCenter != null && userCenter.checkBindTaoBao()) {
                            BuildersKt__Builders_commonKt.launch$default(this.this$0.dialogScope, null, null, new C229341(data, this.this$0, null), 3, null);
                            return;
                        }
                        IUserCenter userCenter2 = this.this$0.getUserCenter();
                        if (userCenter2 != null) {
                            Activity activity = this.this$0.activity;
                            final CampusCardDialog campusCardDialog = this.this$0;
                            final PrizeInfo prizeInfo = data;
                            userCenter2.bindTaoBao(activity, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$7.2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$7$2$1, reason: invalid class name */
                                /* JADX INFO: compiled from: CampusCardDialog.kt */
                                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                                @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$7$2$1", m86453f = "CampusCardDialog.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_FRC_LEVEL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                                @SourceDebugExtension({"SMAP\nCampusCardDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusCardDialog.kt\ncom/tmall/campus/ui/widget/dialog/CampusCardDialog$updateCardView$1$7$2$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,666:1\n1#2:667\n*E\n"})
                                public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                                    final /* synthetic */ PrizeInfo $data;
                                    int label;
                                    final /* synthetic */ CampusCardDialog this$0;

                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    public AnonymousClass1(PrizeInfo prizeInfo, CampusCardDialog campusCardDialog, Continuation<? super AnonymousClass1> continuation) {
                                        super(2, continuation);
                                        this.$data = prizeInfo;
                                        this.this$0 = campusCardDialog;
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @NotNull
                                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                        return new AnonymousClass1(this.$data, this.this$0, continuation);
                                    }

                                    @Override // kotlin.jvm.functions.Function2
                                    @Nullable
                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                                    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                                    }

                                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    @Nullable
                                    public final Object invokeSuspend(@NotNull Object obj) {
                                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                        int i = this.label;
                                        if (i == 0) {
                                            ResultKt.throwOnFailure(obj);
                                            String recordId = this.$data.getRecordId();
                                            if (recordId != null) {
                                                CampusCardDialog campusCardDialog = this.this$0;
                                                String buttonJumpUrl = this.$data.getButtonJumpUrl();
                                                this.label = 1;
                                                if (campusCardDialog.receivePrize(recordId, buttonJumpUrl, this) == coroutine_suspended) {
                                                    return coroutine_suspended;
                                                }
                                            }
                                        } else {
                                            if (i != 1) {
                                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                            }
                                            ResultKt.throwOnFailure(obj);
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }

                                public final void invoke(boolean z) {
                                    if (z) {
                                        BuildersKt__Builders_commonKt.launch$default(campusCardDialog.dialogScope, null, null, new AnonymousClass1(prizeInfo, campusCardDialog, null), 3, null);
                                    }
                                }
                            });
                        }
                    }

                    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$7$1 */
                    /* JADX INFO: compiled from: CampusCardDialog.kt */
                    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$7$1", m86453f = "CampusCardDialog.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                    @SourceDebugExtension({"SMAP\nCampusCardDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CampusCardDialog.kt\ncom/tmall/campus/ui/widget/dialog/CampusCardDialog$updateCardView$1$7$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,666:1\n1#2:667\n*E\n"})
                    public static final class C229341 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                        final /* synthetic */ PrizeInfo $data;
                        int label;
                        final /* synthetic */ CampusCardDialog this$0;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C229341(PrizeInfo prizeInfo, CampusCardDialog campusCardDialog, Continuation<? super C229341> continuation) {
                            super(2, continuation);
                            this.$data = prizeInfo;
                            this.this$0 = campusCardDialog;
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @NotNull
                        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                            return new C229341(this.$data, this.this$0, continuation);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        @Nullable
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                            return ((C229341) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        @Nullable
                        public final Object invokeSuspend(@NotNull Object obj) {
                            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            int i = this.label;
                            if (i == 0) {
                                ResultKt.throwOnFailure(obj);
                                String recordId = this.$data.getRecordId();
                                if (recordId != null) {
                                    CampusCardDialog campusCardDialog = this.this$0;
                                    String buttonJumpUrl = this.$data.getButtonJumpUrl();
                                    this.label = 1;
                                    if (campusCardDialog.receivePrize(recordId, buttonJumpUrl, this) == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                ResultKt.throwOnFailure(obj);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                });
                return;
            }
            TextView textView11 = this.tvViewReward;
            if (textView11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                textView11 = null;
            }
            textView11.setText(Resource.getString(R$string.check_immediately));
            TextView textView12 = this.tvViewReward;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
            } else {
                view = textView12;
            }
            ViewExtensionsKt.setOnThrottleClickListener(view, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$updateCardView$1$8
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                    String buttonJumpUrl = data.getButtonJumpUrl();
                    if (buttonJumpUrl != null) {
                        CampusCardDialog.navigate$default(this, buttonJumpUrl, false, 2, null);
                    }
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object receivePrize(String str, final String str2, Continuation<? super Unit> continuation) {
        C229291 c229291;
        final CampusCardDialog campusCardDialog;
        String message;
        String success;
        if (continuation instanceof C229291) {
            c229291 = (C229291) continuation;
            int i = c229291.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229291.label = i - Integer.MIN_VALUE;
            } else {
                c229291 = new C229291(continuation);
            }
        }
        Object objReceivePrize = c229291.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229291.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objReceivePrize);
            showLoading();
            CampusCardRepository campusCardRepository = CampusCardRepository.INSTANCE;
            c229291.L$0 = this;
            c229291.L$1 = str2;
            c229291.label = 1;
            objReceivePrize = campusCardRepository.receivePrize(str, c229291);
            if (objReceivePrize == coroutine_suspended) {
                return coroutine_suspended;
            }
            campusCardDialog = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c229291.L$1;
            campusCardDialog = (CampusCardDialog) c229291.L$0;
            ResultKt.throwOnFailure(objReceivePrize);
        }
        BaseResponse baseResponse = (BaseResponse) objReceivePrize;
        campusCardDialog.hideLoading();
        TextView textView = null;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            ReceiveCardStatus receiveCardStatus = (ReceiveCardStatus) baseResponse.getData();
            if (receiveCardStatus != null && (success = receiveCardStatus.getSuccess()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(success), Boxing.boxBoolean(true))) {
                TextView textView2 = campusCardDialog.tvViewReward;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                    textView2 = null;
                }
                textView2.setText(Resource.getString(R$string.check_immediately));
                TextView textView3 = campusCardDialog.tvViewReward;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvViewReward");
                } else {
                    textView = textView3;
                }
                ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.receivePrize.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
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
                        String str3 = str2;
                        if (str3 != null) {
                            CampusCardDialog.navigate$default(campusCardDialog, str3, false, 2, null);
                        }
                    }
                });
            } else {
                String message2 = baseResponse.getMessage();
                if (message2 != null) {
                    ToastUtils.showToast$default(message2, 0, 2, null);
                }
            }
        } else if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
            ToastUtils.showToast$default(message, 0, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object scratchCard(String str, Continuation<? super Unit> continuation) {
        C229311 c229311;
        CampusCardDialog campusCardDialog;
        String message;
        if (continuation instanceof C229311) {
            c229311 = (C229311) continuation;
            int i = c229311.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229311.label = i - Integer.MIN_VALUE;
            } else {
                c229311 = new C229311(continuation);
            }
        }
        Object objScratchCard = c229311.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229311.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objScratchCard);
            CampusCardRepository campusCardRepository = CampusCardRepository.INSTANCE;
            c229311.L$0 = this;
            c229311.label = 1;
            objScratchCard = campusCardRepository.scratchCard(str, c229311);
            if (objScratchCard == coroutine_suspended) {
                return coroutine_suspended;
            }
            campusCardDialog = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            campusCardDialog = (CampusCardDialog) c229311.L$0;
            ResultKt.throwOnFailure(objScratchCard);
        }
        BaseResponse baseResponse = (BaseResponse) objScratchCard;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            campusCardDialog.updateCardView((PrizeInfo) baseResponse.getData());
        } else {
            ScratchCardView scratchCardView = null;
            if (baseResponse != null && (message = baseResponse.getMessage()) != null) {
                ToastUtils.showToast$default(message, 0, 2, null);
            }
            ScratchCardView scratchCardView2 = campusCardDialog.scratchCardView;
            if (scratchCardView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scratchCardView");
            } else {
                scratchCardView = scratchCardView2;
            }
            scratchCardView.reset();
        }
        return Unit.INSTANCE;
    }

    public final void showLoading() {
        if (this.loadingLayout == null) {
            FrameLayout frameLayout = new FrameLayout(this.activity);
            frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.setBackgroundColor(0);
            FlowerLoadingView flowerLoadingView = new FlowerLoadingView(this.activity);
            flowerLoadingView.setLoadingViewBackground(0);
            flowerLoadingView.setLoadingStyle(true);
            frameLayout.addView(flowerLoadingView);
            this.loadingLayout = frameLayout;
            PopupWindow popupWindow = new PopupWindow((View) this.loadingLayout, -1, -1, true);
            popupWindow.setBackgroundDrawable(Resource.INSTANCE.getDrawable(R.color.transparent));
            View viewFindViewById = findViewById(R.id.content);
            if (viewFindViewById != null) {
                Intrinsics.checkNotNull(viewFindViewById);
                popupWindow.showAtLocation(viewFindViewById, 17, 0, 0);
            }
            this.popupWindow = popupWindow;
        }
    }

    public final void hideLoading() {
        PopupWindow popupWindow = this.popupWindow;
        if (popupWindow != null) {
            popupWindow.dismiss();
        }
        this.loadingLayout = null;
    }

    public static /* synthetic */ void navigate$default(CampusCardDialog campusCardDialog, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        campusCardDialog.navigate(str, z);
    }

    public final void navigate(String uriStr, boolean needCloseCard) {
        try {
            Uri uri = Uri.parse(uriStr);
            INavigator iNavigator = (INavigator) DRouter.build(INavigator.class).getService(new Object[0]);
            if (iNavigator != null) {
                Activity activity = this.activity;
                Intrinsics.checkNotNull(uri);
                iNavigator.openPage(activity, uri);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (needCloseCard) {
            dismiss();
        }
    }

    public final void playPAG() {
        FixedPAGView fixedPAGView = this.pagCardAnim;
        FixedPAGView fixedPAGView2 = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView = null;
        }
        fixedPAGView.setPath("assets://pag/bg_campus_card.pag");
        FixedPAGView fixedPAGView3 = this.pagCardAnim;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView3 = null;
        }
        fixedPAGView3.setRepeatCount(-1);
        FixedPAGView fixedPAGView4 = this.pagCardAnim;
        if (fixedPAGView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView4 = null;
        }
        fixedPAGView4.addListener(new PAGView.PAGViewListener() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.playPAG.1
            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationCancel(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationEnd(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationRepeat(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationStart(@Nullable PAGView view) {
            }

            @Override // org.libpag.PAGView.PAGViewListener
            public void onAnimationUpdate(@Nullable PAGView view) {
            }
        });
        FixedPAGView fixedPAGView5 = this.pagCardAnim;
        if (fixedPAGView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
        } else {
            fixedPAGView2 = fixedPAGView5;
        }
        PAGViewExtensionsKt.safePlay(fixedPAGView2);
    }

    public final void flipCard() {
        ImageView imageView = this.ivFlip;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivFlip");
            imageView = null;
        }
        imageView.setEnabled(false);
        if (this.isCardFlipped) {
            return;
        }
        flipToBack();
        ImageView imageView3 = this.ivClose;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView3 = null;
        }
        ViewGroup.LayoutParams layoutParams = imageView3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = -this.margin12;
        ImageView imageView4 = this.ivClose;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
        } else {
            imageView2 = imageView4;
        }
        imageView2.setLayoutParams(layoutParams2);
    }

    public final void flipToBack() {
        FixedPAGView fixedPAGView = this.pagCardAnim;
        ConstraintLayout constraintLayout = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView = null;
        }
        ViewExtensionsKt.gone(fixedPAGView);
        ImageView imageView = this.ivCardTitle;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCardTitle");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        TextView textView = this.tvCardTip;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCardTip");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        TextView textView2 = this.tvCollect;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        FixedPAGView fixedPAGView2 = this.pagCardAnim;
        if (fixedPAGView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView2 = null;
        }
        PAGViewExtensionsKt.stopAndReset(fixedPAGView2);
        ImageView imageView2 = this.ivClose;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageView2 = null;
        }
        ViewExtensionsKt.visible(imageView2);
        ConstraintLayout constraintLayout2 = this.clCardContainer;
        if (constraintLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
        } else {
            constraintLayout = constraintLayout2;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "scaleX", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(objectAnimatorOfFloat);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.flipToBack.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ImageView imageView3 = CampusCardDialog.this.ivCard;
                ConstraintLayout constraintLayout3 = null;
                if (imageView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivCard");
                    imageView3 = null;
                }
                ViewExtensionsKt.gone(imageView3);
                FrameLayout frameLayout = CampusCardDialog.this.flCardBack;
                if (frameLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("flCardBack");
                    frameLayout = null;
                }
                ViewExtensionsKt.visible(frameLayout);
                ConstraintLayout constraintLayout4 = CampusCardDialog.this.clCardContainer;
                if (constraintLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
                } else {
                    constraintLayout3 = constraintLayout4;
                }
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout3, "scaleX", 0.0f, 1.0f);
                objectAnimatorOfFloat2.setDuration(300L);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.play(objectAnimatorOfFloat2);
                final CampusCardDialog campusCardDialog = CampusCardDialog.this;
                animatorSet2.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$flipToBack$1$onAnimationEnd$1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(@NotNull Animator animation2) {
                        Intrinsics.checkNotNullParameter(animation2, "animation");
                        campusCardDialog.isCardFlipped = true;
                        ImageView imageView4 = campusCardDialog.ivFlip;
                        if (imageView4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivFlip");
                            imageView4 = null;
                        }
                        imageView4.setEnabled(true);
                    }
                });
                animatorSet2.start();
            }
        });
        animatorSet.start();
    }

    public final void hideOtherElements() {
        FixedPAGView fixedPAGView = this.pagCardAnim;
        FixedPAGView fixedPAGView2 = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView = null;
        }
        ViewExtensionsKt.gone(fixedPAGView);
        ImageView imageView = this.ivCardTitle;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCardTitle");
            imageView = null;
        }
        ViewExtensionsKt.gone(imageView);
        TextView textView = this.tvCardTip;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCardTip");
            textView = null;
        }
        ViewExtensionsKt.gone(textView);
        TextView textView2 = this.tvCollect;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
            textView2 = null;
        }
        ViewExtensionsKt.gone(textView2);
        FixedPAGView fixedPAGView3 = this.pagCardAnim;
        if (fixedPAGView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
        } else {
            fixedPAGView2 = fixedPAGView3;
        }
        PAGViewExtensionsKt.stopAndReset(fixedPAGView2);
    }

    public final void showOtherElements() {
        FixedPAGView fixedPAGView = this.pagCardAnim;
        TextView textView = null;
        if (fixedPAGView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pagCardAnim");
            fixedPAGView = null;
        }
        ViewExtensionsKt.visible(fixedPAGView);
        ImageView imageView = this.ivCardTitle;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCardTitle");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        TextView textView2 = this.tvCardTip;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCardTip");
            textView2 = null;
        }
        ViewExtensionsKt.visible(textView2);
        TextView textView3 = this.tvCollect;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvCollect");
        } else {
            textView = textView3;
        }
        ViewExtensionsKt.visible(textView);
        playPAG();
    }

    public final void startCardAnimation() {
        ConstraintLayout constraintLayout = this.clCardContainer;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout = null;
        }
        constraintLayout.setScaleX(0.0f);
        ConstraintLayout constraintLayout3 = this.clCardContainer;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout3 = null;
        }
        constraintLayout3.setScaleY(0.0f);
        ConstraintLayout constraintLayout4 = this.clCardContainer;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout4 = null;
        }
        constraintLayout4.setRotationY(-90.0f);
        ConstraintLayout constraintLayout5 = this.clCardContainer;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout5 = null;
        }
        constraintLayout5.setAlpha(0.0f);
        final AnimatorSet animatorSet = new AnimatorSet();
        ConstraintLayout constraintLayout6 = this.clCardContainer;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout6 = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout6, "rotationY", -90.0f, 0.0f);
        ConstraintLayout constraintLayout7 = this.clCardContainer;
        if (constraintLayout7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout7 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout7, "scaleX", 0.0f, 1.0f);
        ConstraintLayout constraintLayout8 = this.clCardContainer;
        if (constraintLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout8 = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(constraintLayout8, "scaleY", 0.0f, 1.0f);
        ConstraintLayout constraintLayout9 = this.clCardContainer;
        if (constraintLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout9 = null;
        }
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(constraintLayout9, "alpha", 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(600L);
        objectAnimatorOfFloat2.setDuration(600L);
        objectAnimatorOfFloat3.setDuration(600L);
        objectAnimatorOfFloat4.setDuration(500L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.startCardAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                CampusCardDialog.this.showOtherElements();
            }
        });
        ConstraintLayout constraintLayout10 = this.clCardContainer;
        if (constraintLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
        } else {
            constraintLayout2 = constraintLayout10;
        }
        constraintLayout2.postDelayed(new Runnable() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CampusCardDialog.startCardAnimation$lambda$15(animatorSet);
            }
        }, 100L);
    }

    public static final void startCardAnimation$lambda$15(AnimatorSet animatorSet) {
        Intrinsics.checkNotNullParameter(animatorSet, "$animatorSet");
        animatorSet.start();
    }

    public final void startCollectAnimation() {
        View decorView;
        hideOtherElements();
        ConstraintLayout constraintLayout = this.clCardContainer;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout = null;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(constraintLayout, "translationY", 0.0f, -30.0f);
        objectAnimatorOfFloat.setDuration(180L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        ConstraintLayout constraintLayout3 = this.clCardContainer;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout3 = null;
        }
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(constraintLayout3, "scaleX", 1.0f, 1.0E-4f);
        ConstraintLayout constraintLayout4 = this.clCardContainer;
        if (constraintLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout4 = null;
        }
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(constraintLayout4, "scaleY", 1.0f, 1.0E-4f);
        objectAnimatorOfFloat2.setDuration(650L);
        objectAnimatorOfFloat3.setDuration(650L);
        objectAnimatorOfFloat2.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat3.setInterpolator(new AccelerateDecelerateInterpolator());
        ConstraintLayout constraintLayout5 = this.clCardContainer;
        if (constraintLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
            constraintLayout5 = null;
        }
        float[] fArr = new float[2];
        fArr[0] = -30.0f;
        Window window = getWindow();
        fArr[1] = (window == null || (decorView = window.getDecorView()) == null) ? 1000.0f : decorView.getHeight();
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(constraintLayout5, "translationY", fArr);
        ConstraintLayout constraintLayout6 = this.clCardContainer;
        if (constraintLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clCardContainer");
        } else {
            constraintLayout2 = constraintLayout6;
        }
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(constraintLayout2, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat4.setDuration(750L);
        objectAnimatorOfFloat5.setDuration(600L);
        objectAnimatorOfFloat4.setInterpolator(new AccelerateDecelerateInterpolator());
        objectAnimatorOfFloat5.setInterpolator(new AccelerateDecelerateInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.play(objectAnimatorOfFloat);
        AnimatorSet animatorSet3 = new AnimatorSet();
        animatorSet3.playTogether(objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5);
        animatorSet.play(animatorSet2).before(animatorSet3);
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.tmall.campus.ui.widget.dialog.CampusCardDialog.startCollectAnimation.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(@NotNull Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                Function0<Unit> onCollectClickListener = CampusCardDialog.this.getOnCollectClickListener();
                if (onCollectClickListener != null) {
                    onCollectClickListener.invoke();
                }
                CampusCardDialog.this.dismiss();
            }
        });
        animatorSet.start();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        this.onCloseClickListener = null;
        this.onCollectClickListener = null;
    }
}
