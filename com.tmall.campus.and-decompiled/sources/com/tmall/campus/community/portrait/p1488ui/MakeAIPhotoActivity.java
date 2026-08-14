package com.tmall.campus.community.portrait.p1488ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.animation.TranslateAnimation;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.export.media.MessageID;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.R$string;
import com.tmall.campus.community.portrait.AIPhotoManager;
import com.tmall.campus.community.portrait.AIPhotoUtils;
import com.tmall.campus.community.portrait.OnAIPhotoMakeListener;
import com.tmall.campus.community.portrait.bean.AIPhotoMakingState;
import com.tmall.campus.community.portrait.bean.InspirationResource;
import com.tmall.campus.community.portrait.bean.ResidualTimes;
import com.tmall.campus.community.post.bean.RecognizeResult;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$anim;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.p1502kv.KVPreferences;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MakeAIPhotoActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0015\u0018\u0000 ;2\u00020\u00012\u00020\u0002:\u0001;B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u0015H\u0016J\b\u0010)\u001a\u00020\u0018H\u0016J\b\u0010*\u001a\u00020'H\u0002J\b\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020'H\u0016J\b\u0010-\u001a\u00020'H\u0002J\b\u0010.\u001a\u00020'H\u0016J\b\u0010/\u001a\u00020'H\u0002J\b\u00100\u001a\u00020'H\u0014J\b\u00101\u001a\u00020'H\u0002J\u0010\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020\u000bH\u0016J\b\u00104\u001a\u00020'H\u0002J\b\u00105\u001a\u00020'H\u0002J\b\u00106\u001a\u00020'H\u0002J\b\u00107\u001a\u00020'H\u0016J\b\u00108\u001a\u00020'H\u0002J\u0010\u00109\u001a\u00020'2\u0006\u00103\u001a\u00020\u000bH\u0002J\b\u0010:\u001a\u00020'H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u000fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082.¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001dX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u0006<"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/MakeAIPhotoActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/community/portrait/OnAIPhotoMakeListener;", "()V", "aiPhotoStyle", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoStyle;", AtomString.ATOM_EXT_button, "Landroidx/constraintlayout/widget/ConstraintLayout;", "cbCheckedAgree", "Landroid/widget/CheckBox;", "currentState", "Lcom/tmall/campus/community/portrait/bean/AIPhotoMakingState;", "groupAgreement", "Landroidx/constraintlayout/widget/Group;", "ivLoading", "Landroid/widget/ImageView;", "ivPortrait", "ivScanLoading", "maskView", "Landroid/view/View;", "residualTimes", "", "Ljava/lang/Integer;", "selectedPhoto", "", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "totalUseTimes", "tvBtnCorner", "Landroid/widget/TextView;", "tvButton", "tvRetry", "viewModel", "Lcom/tmall/campus/community/portrait/ui/PortraitViewModel;", "getViewModel", "()Lcom/tmall/campus/community/portrait/ui/PortraitViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "beforeExit", "", "getLayoutId", "getTrackPageName", "hideUploadLoading", WeexContainerFragment.KEY_INIT_DATA, "initView", "observeDataChange", "onBackPressed", "onButtonClicked", MessageID.onDestroy, "onGenerateClick", "onProcessChanged", "state", "registerListeners", "showGuideGif", "showUploadLoading", "startWork", "toSelectPic", "updateProcessState", "uploadAndRecognize", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nMakeAIPhotoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MakeAIPhotoActivity.kt\ncom/tmall/campus/community/portrait/ui/MakeAIPhotoActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,350:1\n1#2:351\n*E\n"})
public final class MakeAIPhotoActivity extends BaseActivity implements OnAIPhotoMakeListener {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public InspirationResource.AIPhotoStyle aiPhotoStyle;
    public ConstraintLayout button;
    public CheckBox cbCheckedAgree;

    @Nullable
    public AIPhotoMakingState currentState;
    public Group groupAgreement;
    public ImageView ivLoading;
    public ImageView ivPortrait;
    public ImageView ivScanLoading;
    public View maskView;

    @Nullable
    public Integer residualTimes;

    @Nullable
    public String selectedPhoto;
    public CampusTitleBar titleBar;

    @Nullable
    public Integer totalUseTimes;
    public TextView tvBtnCorner;
    public TextView tvButton;
    public TextView tvRetry;

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PortraitViewModel>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PortraitViewModel invoke() {
            return (PortraitViewModel) new ViewModelProvider(this.this$0).get(PortraitViewModel.class);
        }
    });

    /* JADX INFO: compiled from: MakeAIPhotoActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AIPhotoMakingState.values().length];
            try {
                iArr[AIPhotoMakingState.INITIALIZED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AIPhotoMakingState.PHOTO_UPLOAD_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AIPhotoMakingState.PHOTO_UPLOAD_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AIPhotoMakingState.PHOTO_UPLOADING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AIPhotoMakingState.PORTRAIT_GENERATING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final PortraitViewModel getViewModel() {
        return (PortraitViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: MakeAIPhotoActivity.kt */
    @Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\fR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/MakeAIPhotoActivity$Companion;", "", "()V", "KEY_STYLE", "", "KEY_TOTAL_USE_TIME", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "totalUseTimes", "AIPhotoStyle", "Lcom/tmall/campus/community/portrait/bean/InspirationResource$AIPhotoStyle;", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @NotNull String totalUseTimes, @NotNull InspirationResource.AIPhotoStyle AIPhotoStyle) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(totalUseTimes, "totalUseTimes");
            Intrinsics.checkNotNullParameter(AIPhotoStyle, "AIPhotoStyle");
            Intent intent = new Intent(context, (Class<?>) MakeAIPhotoActivity.class);
            intent.putExtra("total_generate_times", totalUseTimes);
            intent.putExtra("portrait_style", AIPhotoStyle);
            context.startActivity(intent);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_make_portrait;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        String stringExtra = getIntent().getStringExtra("total_generate_times");
        this.totalUseTimes = stringExtra != null ? StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra) : null;
        InspirationResource.AIPhotoStyle aIPhotoStyle = (InspirationResource.AIPhotoStyle) getIntent().getParcelableExtra("portrait_style");
        this.aiPhotoStyle = aIPhotoStyle;
        AIPhotoManager aIPhotoManager = AIPhotoManager.INSTANCE;
        aIPhotoManager.setCurrentStyleId(aIPhotoStyle != null ? aIPhotoStyle.getId() : null);
        aIPhotoManager.setTotalUseTimes(this.totalUseTimes);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
        View viewFindViewById = findViewById(R$id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.titleBar = (CampusTitleBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R$id.iv_portrait);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.ivPortrait = (ImageView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R$id.cl_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.button = (ConstraintLayout) viewFindViewById3;
        View viewFindViewById4 = findViewById(R$id.iv_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.ivLoading = (ImageView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R$id.tv_button);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        this.tvButton = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R$id.tv_button_corner);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.tvBtnCorner = (TextView) viewFindViewById6;
        View viewFindViewById7 = findViewById(R$id.group_agreement);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById7, "findViewById(...)");
        this.groupAgreement = (Group) viewFindViewById7;
        View viewFindViewById8 = findViewById(R$id.cb_ai_agreement);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById8, "findViewById(...)");
        this.cbCheckedAgree = (CheckBox) viewFindViewById8;
        View viewFindViewById9 = findViewById(R$id.view_mask);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById9, "findViewById(...)");
        this.maskView = viewFindViewById9;
        View viewFindViewById10 = findViewById(R$id.iv_scan_loading);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById10, "findViewById(...)");
        this.ivScanLoading = (ImageView) viewFindViewById10;
        View viewFindViewById11 = findViewById(R$id.tv_reupload);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById11, "findViewById(...)");
        this.tvRetry = (TextView) viewFindViewById11;
        AIPhotoManager.INSTANCE.addPortraitListener(this);
        updateProcessState(AIPhotoMakingState.INITIALIZED);
        registerListeners();
        observeDataChange();
    }

    private final void registerListeners() {
        ConstraintLayout constraintLayout = this.button;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AtomString.ATOM_EXT_button);
            constraintLayout = null;
        }
        ViewExtensionsKt.setOnThrottleClickListener(constraintLayout, new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity.registerListeners.1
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
                MakeAIPhotoActivity.this.onButtonClicked();
            }
        });
        TextView textView2 = this.tvRetry;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
        } else {
            textView = textView2;
        }
        ViewExtensionsKt.setOnThrottleClickListener(textView, new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity.registerListeners.2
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
                MakeAIPhotoActivity.this.toSelectPic();
            }
        });
    }

    public static final void observeDataChange$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void observeDataChange() {
        MutableLiveData<ResidualTimes> residualTime = getViewModel().getResidualTime();
        final Function1<ResidualTimes, Unit> function1 = new Function1<ResidualTimes, Unit>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity.observeDataChange.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResidualTimes residualTimes) {
                invoke2(residualTimes);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable ResidualTimes residualTimes) {
                String remainingDayUseTimes;
                MakeAIPhotoActivity.this.residualTimes = (residualTimes == null || (remainingDayUseTimes = residualTimes.getRemainingDayUseTimes()) == null) ? null : StringsKt__StringNumberConversionsKt.toIntOrNull(remainingDayUseTimes);
                KVPreferences.INSTANCE.put("residual_generate_times", MakeAIPhotoActivity.this.residualTimes);
            }
        };
        residualTime.observe(this, new Observer() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                MakeAIPhotoActivity.observeDataChange$lambda$0(function1, obj);
            }
        });
    }

    public final void onButtonClicked() {
        InspirationResource.AIPhotoStyle aIPhotoStyle = this.aiPhotoStyle;
        String title = aIPhotoStyle != null ? aIPhotoStyle.getTitle() : null;
        AIPhotoMakingState aIPhotoMakingState = this.currentState;
        int i = aIPhotoMakingState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[aIPhotoMakingState.ordinal()];
        if (i == 1 || i == 2) {
            Logger.INSTANCE.viewClick("page_upload_photos", BlockEnum.UPLOAD_PHOTO.getBlock(), title != null ? UTDataUtil.INSTANCE.getArgsData(null, title) : null);
            toSelectPic();
        } else {
            if (i != 3) {
                return;
            }
            Logger.INSTANCE.viewClick("page_upload_photos", BlockEnum.GENERATE_AI_BUTTON.getBlock(), title != null ? UTDataUtil.INSTANCE.getArgsData(null, title) : null);
            onGenerateClick();
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$toSelectPic$1 */
    /* JADX INFO: compiled from: MakeAIPhotoActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$toSelectPic$1", m86453f = "MakeAIPhotoActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217161 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C217161(Continuation<? super C217161> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MakeAIPhotoActivity.this.new C217161(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217161) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String filePath;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PostUtils postUtils = PostUtils.INSTANCE;
                MakeAIPhotoActivity makeAIPhotoActivity = MakeAIPhotoActivity.this;
                this.label = 1;
                obj = PostUtils.openCameraAndGallery$default(postUtils, 1, makeAIPhotoActivity, false, this, 4, null);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    MediaFile mediaFile = (MediaFile) obj;
                    ImageView imageView = null;
                    filePath = mediaFile == null ? mediaFile.getFilePath() : null;
                    if (filePath == null && !StringsKt__StringsJVMKt.isBlank(filePath)) {
                        MakeAIPhotoActivity.this.selectedPhoto = filePath;
                        ImageView imageView2 = MakeAIPhotoActivity.this.ivPortrait;
                        if (imageView2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
                        } else {
                            imageView = imageView2;
                        }
                        imageView.setImageBitmap(BitmapFactory.decodeFile(filePath));
                        MakeAIPhotoActivity.this.updateProcessState(AIPhotoMakingState.PHOTO_UPLOADING);
                        return Unit.INSTANCE;
                    }
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            List list = (List) obj;
            if (list.isEmpty()) {
                return Unit.INSTANCE;
            }
            PhotoSelector photoSelector = PhotoSelector.INSTANCE;
            MakeAIPhotoActivity makeAIPhotoActivity2 = MakeAIPhotoActivity.this;
            String str = (String) list.get(0);
            this.label = 2;
            obj = photoSelector.verifyAndCompressFile(makeAIPhotoActivity2, str, (24 & 4) != 0 ? false : true, (24 & 8) != 0 ? false : false, (24 & 16) != 0 ? 52420000L : 0L, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
            MediaFile mediaFile2 = (MediaFile) obj;
            ImageView imageView3 = null;
            if (mediaFile2 == null) {
            }
            if (filePath == null) {
            }
            return Unit.INSTANCE;
        }
    }

    public final void toSelectPic() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217161(null), 2, (Object) null);
    }

    public final void updateProcessState(AIPhotoMakingState state) {
        AIPhotoManager.INSTANCE.updatePortraitState(state);
    }

    @Override // com.tmall.campus.community.portrait.OnAIPhotoMakeListener
    public void onProcessChanged(@NotNull AIPhotoMakingState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.currentState = state;
        ConstraintLayout constraintLayout = this.button;
        TextView textView = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException(AtomString.ATOM_EXT_button);
            constraintLayout = null;
        }
        constraintLayout.setEnabled(true);
        int i = WhenMappings.$EnumSwitchMapping$0[state.ordinal()];
        if (i == 1) {
            AIPhotoManager.INSTANCE.clearPortraitMakingData();
            showGuideGif();
            TextView textView2 = this.tvRetry;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
                textView2 = null;
            }
            ViewExtensionsKt.gone(textView2);
            TextView textView3 = this.tvButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            } else {
                textView = textView3;
            }
            textView.setText(Resource.getString(R$string.portrait_upload_photo));
            hideUploadLoading();
            return;
        }
        if (i == 2) {
            TextView textView4 = this.tvRetry;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
                textView4 = null;
            }
            ViewExtensionsKt.gone(textView4);
            hideUploadLoading();
            showGuideGif();
            TextView textView5 = this.tvButton;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            } else {
                textView = textView5;
            }
            textView.setText(Resource.getString(R$string.portrait_upload_failed));
            return;
        }
        if (i != 3) {
            if (i != 4) {
                if (i != 5) {
                    return;
                }
                TextView textView6 = this.tvRetry;
                if (textView6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
                    textView6 = null;
                }
                ViewExtensionsKt.visible(textView6);
                hideUploadLoading();
                final GenerateAIPhotoDialog generateAIPhotoDialog = new GenerateAIPhotoDialog();
                generateAIPhotoDialog.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$onProcessChanged$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        invoke(bool.booleanValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(boolean z) {
                        generateAIPhotoDialog.startActivity(new Intent(this, (Class<?>) AIPhotoListActivity.class));
                        this.finish();
                    }
                });
                FragmentManager supportFragmentManager = getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                generateAIPhotoDialog.show(supportFragmentManager, (String) null);
                return;
            }
            ConstraintLayout constraintLayout2 = this.button;
            if (constraintLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(AtomString.ATOM_EXT_button);
                constraintLayout2 = null;
            }
            constraintLayout2.setEnabled(false);
            TextView textView7 = this.tvRetry;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
                textView7 = null;
            }
            ViewExtensionsKt.gone(textView7);
            TextView textView8 = this.tvButton;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            } else {
                textView = textView8;
            }
            textView.setText(Resource.getString(R$string.portrait_photo_uploading));
            showUploadLoading();
            uploadAndRecognize();
            return;
        }
        hideUploadLoading();
        TextView textView9 = this.tvButton;
        if (textView9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvButton");
            textView9 = null;
        }
        textView9.setText(Resource.getString(R$string.portrait_generate));
        TextView textView10 = this.tvBtnCorner;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvBtnCorner");
            textView10 = null;
        }
        ViewExtensionsKt.visible(textView10);
        TextView textView11 = this.tvRetry;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvRetry");
            textView11 = null;
        }
        ViewExtensionsKt.visible(textView11);
        if (this.aiPhotoStyle != null) {
            if (Intrinsics.areEqual(this.totalUseTimes, this.residualTimes)) {
                TextView textView12 = this.tvBtnCorner;
                if (textView12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBtnCorner");
                } else {
                    textView = textView12;
                }
                textView.setText(Resource.getString(R$string.portrait_day_can_usetimes, String.valueOf(this.residualTimes)));
                return;
            }
            Integer num = this.residualTimes;
            if (num != null) {
                int iIntValue = num.intValue();
                TextView textView13 = this.tvBtnCorner;
                if (textView13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvBtnCorner");
                } else {
                    textView = textView13;
                }
                textView.setText(Resource.getString(R$string.portrait_day_residual_usetimes, String.valueOf(iIntValue)));
            }
        }
    }

    public final void showUploadLoading() {
        ImageView imageView = this.ivLoading;
        ImageView imageView2 = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
            imageView = null;
        }
        ViewExtensionsKt.visible(imageView);
        View view = this.maskView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
            view = null;
        }
        ViewExtensionsKt.visible(view);
        ImageView imageView3 = this.ivScanLoading;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivScanLoading");
            imageView3 = null;
        }
        ViewExtensionsKt.visible(imageView3);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R$anim.anim_loading);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        ImageView imageView4 = this.ivLoading;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
            imageView4 = null;
        }
        imageView4.setAnimation(animationLoadAnimation);
        TranslateAnimation translateAnimation = new TranslateAnimation(2, 0.0f, 2, 0.0f, 2, 0.0f, 2, 0.9f);
        translateAnimation.setDuration(2500L);
        translateAnimation.setRepeatCount(-1);
        translateAnimation.setRepeatMode(2);
        ImageView imageView5 = this.ivScanLoading;
        if (imageView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivScanLoading");
        } else {
            imageView2 = imageView5;
        }
        imageView2.startAnimation(translateAnimation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$uploadAndRecognize$1 */
    /* JADX INFO: compiled from: MakeAIPhotoActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$uploadAndRecognize$1", m86453f = "MakeAIPhotoActivity.kt", m86454i = {1}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_RENDER_ERROR, 250}, m86456m = "invokeSuspend", m86457n = {"ossKey"}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nMakeAIPhotoActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MakeAIPhotoActivity.kt\ncom/tmall/campus/community/portrait/ui/MakeAIPhotoActivity$uploadAndRecognize$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,350:1\n1#2:351\n*E\n"})
    public static final class C217171 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        Object L$0;
        int label;

        public C217171(Continuation<? super C217171> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MakeAIPhotoActivity.this.new C217171(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217171) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x006a  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            String str;
            RecognizeResult recognizeResult;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PortraitViewModel viewModel = MakeAIPhotoActivity.this.getViewModel();
                String str2 = MakeAIPhotoActivity.this.selectedPhoto;
                this.label = 1;
                obj = viewModel.doUpload(str2, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    str = (String) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    Pair pair = (Pair) obj;
                    String str3 = (String) pair.component1();
                    recognizeResult = (RecognizeResult) pair.component2();
                    if (recognizeResult != null) {
                        MakeAIPhotoActivity.this.updateProcessState(AIPhotoMakingState.PHOTO_UPLOAD_FAILED);
                        if (str3 != null) {
                            ToastUtils.showToast$default(str3, 0, 2, null);
                        }
                        return Unit.INSTANCE;
                    }
                    AIPhotoManager aIPhotoManager = AIPhotoManager.INSTANCE;
                    aIPhotoManager.setCurrentPicOssKey(str);
                    aIPhotoManager.setCurrentGender(recognizeResult.getGender());
                    ToastUtils.showToast$default(Resource.getString(R$string.portrait_upload_success), 0, 2, null);
                    MakeAIPhotoActivity.this.updateProcessState(AIPhotoMakingState.PHOTO_UPLOAD_SUCCESS);
                    return Unit.INSTANCE;
                }
                ResultKt.throwOnFailure(obj);
            }
            String str4 = (String) obj;
            if (str4 == null || StringsKt__StringsJVMKt.isBlank(str4)) {
                MakeAIPhotoActivity.this.updateProcessState(AIPhotoMakingState.PHOTO_UPLOAD_FAILED);
                return Unit.INSTANCE;
            }
            PortraitViewModel viewModel2 = MakeAIPhotoActivity.this.getViewModel();
            this.L$0 = str4;
            this.label = 2;
            Object objRecognizeFace = viewModel2.recognizeFace(str4, this);
            if (objRecognizeFace == coroutine_suspended) {
                return coroutine_suspended;
            }
            str = str4;
            obj = objRecognizeFace;
            Pair pair2 = (Pair) obj;
            String str32 = (String) pair2.component1();
            recognizeResult = (RecognizeResult) pair2.component2();
            if (recognizeResult != null) {
            }
        }
    }

    public final void uploadAndRecognize() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217171(null), 2, (Object) null);
    }

    public final void hideUploadLoading() {
        ImageView imageView = this.ivScanLoading;
        View view = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivScanLoading");
            imageView = null;
        }
        imageView.setAnimation(null);
        ImageView imageView2 = this.ivLoading;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
            imageView2 = null;
        }
        imageView2.setAnimation(null);
        ImageView imageView3 = this.ivScanLoading;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivScanLoading");
            imageView3 = null;
        }
        ViewExtensionsKt.gone(imageView3);
        ImageView imageView4 = this.ivLoading;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivLoading");
            imageView4 = null;
        }
        ViewExtensionsKt.gone(imageView4);
        View view2 = this.maskView;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("maskView");
        } else {
            view = view2;
        }
        ViewExtensionsKt.gone(view);
    }

    public final void showGuideGif() {
        ImageView imageView;
        ImageView imageView2;
        this.selectedPhoto = null;
        ImageView imageView3 = this.ivPortrait;
        if (imageView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
            imageView3 = null;
        }
        imageView3.setImageBitmap(null);
        InspirationResource.AIPhotoStyle aIPhotoStyle = this.aiPhotoStyle;
        if (aIPhotoStyle != null) {
            String title = aIPhotoStyle.getTitle();
            if (title != null) {
                CampusTitleBar campusTitleBar = this.titleBar;
                if (campusTitleBar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("titleBar");
                    campusTitleBar = null;
                }
                campusTitleBar.setTitle(title);
            }
            String backgroundGif = aIPhotoStyle.getBackgroundGif();
            if (backgroundGif != null && !StringsKt__StringsJVMKt.isBlank(backgroundGif)) {
                ImageView imageView4 = this.ivPortrait;
                if (imageView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
                    imageView2 = null;
                } else {
                    imageView2 = imageView4;
                }
                ImageViewExtensionsKt.load(imageView2, aIPhotoStyle.getBackgroundGif(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
                return;
            }
            String backgroundImage = aIPhotoStyle.getBackgroundImage();
            if (backgroundImage == null || StringsKt__StringsJVMKt.isBlank(backgroundImage)) {
                return;
            }
            ImageView imageView5 = this.ivPortrait;
            if (imageView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
                imageView = null;
            } else {
                imageView = imageView5;
            }
            ImageViewExtensionsKt.load(imageView, aIPhotoStyle.getBackgroundImage(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
    }

    public final void onGenerateClick() {
        if (!AIPhotoUtils.INSTANCE.hasCheckedAgreement()) {
            AIAgreementDialog aIAgreementDialog = new AIAgreementDialog();
            aIAgreementDialog.setOnActionListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$onGenerateClick$1$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (z) {
                        KVPreferences.INSTANCE.put("ai_agreement_confirmed", Boolean.TRUE);
                        Integer num = this.this$0.residualTimes;
                        if (num != null && num.intValue() > 0) {
                            if (this.this$0.aiPhotoStyle != null) {
                                MakeAIPhotoActivity makeAIPhotoActivity = this.this$0;
                                AIPhotoManager.INSTANCE.createTask();
                                makeAIPhotoActivity.updateProcessState(AIPhotoMakingState.PORTRAIT_GENERATING);
                                return;
                            }
                            return;
                        }
                        ToastUtils.showToast$default(Resource.getString(R$string.ai_generate_count_exhaust), 0, 2, null);
                    }
                }
            });
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            aIAgreementDialog.show(supportFragmentManager, (String) null);
            return;
        }
        AIPhotoManager.INSTANCE.createTask();
        updateProcessState(AIPhotoMakingState.PORTRAIT_GENERATING);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$startWork$1 */
    /* JADX INFO: compiled from: MakeAIPhotoActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$startWork$1", m86453f = "MakeAIPhotoActivity.kt", m86454i = {}, m86455l = {311}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217151 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C217151(Continuation<? super C217151> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return MakeAIPhotoActivity.this.new C217151(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217151) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String id;
            Integer intOrNull;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                InspirationResource.AIPhotoStyle aIPhotoStyle = MakeAIPhotoActivity.this.aiPhotoStyle;
                if (aIPhotoStyle != null && (id = aIPhotoStyle.getId()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(id)) != null) {
                    MakeAIPhotoActivity makeAIPhotoActivity = MakeAIPhotoActivity.this;
                    int iIntValue = intOrNull.intValue();
                    PortraitViewModel viewModel = makeAIPhotoActivity.getViewModel();
                    this.label = 1;
                    if (viewModel.getResidualTimes(iIntValue, this) == coroutine_suspended) {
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

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217151(null), 2, (Object) null);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        AIPhotoMakingState aIPhotoMakingState = this.currentState;
        if (aIPhotoMakingState == AIPhotoMakingState.INITIALIZED || aIPhotoMakingState == AIPhotoMakingState.PHOTO_UPLOAD_FAILED) {
            super.onBackPressed();
            return;
        }
        NormalConfirmDialog normalConfirmDialogNewInstance = NormalConfirmDialog.INSTANCE.newInstance(Resource.getString(R$string.ai_common_title), Resource.getString(R$string.portrait_second_confirm_content), Resource.getString(R$string.portrait_second_confirm_confirm), Resource.getString(R$string.portrait_second_confirm_cancel));
        normalConfirmDialogNewInstance.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.portrait.ui.MakeAIPhotoActivity$onBackPressed$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                if (z) {
                    return;
                }
                super/*androidx.activity.ComponentActivity*/.onBackPressed();
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance.show(supportFragmentManager, (String) null);
    }

    public final void beforeExit() {
        hideUploadLoading();
        this.selectedPhoto = null;
        ImageView imageView = this.ivPortrait;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivPortrait");
            imageView = null;
        }
        imageView.setImageBitmap(null);
        AIPhotoManager.INSTANCE.removePortraitListener();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        beforeExit();
        super.onDestroy();
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_upload_photos";
    }
}
