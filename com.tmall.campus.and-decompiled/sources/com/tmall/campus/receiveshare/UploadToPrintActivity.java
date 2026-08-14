package com.tmall.campus.receiveshare;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.route.RouterExtensionsKt;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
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
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UploadToPrintActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0001\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\u0016\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020#H\u0096@¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020\u001eH\u0016R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R#\u0010\n\u001a\n \u0005*\u0004\u0018\u00010\u000b0\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR#\u0010\u000f\u001a\n \u0005*\u0004\u0018\u00010\u00100\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\t\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/UploadToPrintActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "iv", "Landroid/widget/ImageView;", "kotlin.jvm.PlatformType", "getIv", "()Landroid/widget/ImageView;", "iv$delegate", "Lkotlin/Lazy;", "ll", "Landroid/view/View;", "getLl", "()Landroid/view/View;", "ll$delegate", "tv", "Landroid/widget/TextView;", "getTv", "()Landroid/widget/TextView;", "tv$delegate", "viewModel", "Lcom/tmall/campus/receiveshare/UploadToPrintViewModel;", "getViewModel", "()Lcom/tmall/campus/receiveshare/UploadToPrintViewModel;", "viewModel$delegate", "getLayoutId", "", "getTrackPageName", "", "gotoPrintList", "", WeexContainerFragment.KEY_INIT_DATA, "initView", "refresh", "force", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UploadToPrintActivity extends BaseActivity {

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<UploadToPrintViewModel>() { // from class: com.tmall.campus.receiveshare.UploadToPrintActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final UploadToPrintViewModel invoke() {
            return (UploadToPrintViewModel) new ViewModelProvider(this.this$0).get(UploadToPrintViewModel.class);
        }
    });

    /* JADX INFO: renamed from: iv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy iv = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.receiveshare.UploadToPrintActivity$iv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.f71514iv);
        }
    });

    /* JADX INFO: renamed from: tv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tv = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.receiveshare.UploadToPrintActivity$tv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.f71516tv);
        }
    });

    /* JADX INFO: renamed from: ll$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ll = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.receiveshare.UploadToPrintActivity$ll$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final View invoke() {
            return this.this$0.findViewById(R$id.f71515ll);
        }
    });

    @Nullable
    /* JADX INFO: renamed from: getTrackPageName, reason: collision with other method in class */
    public Void m87439getTrackPageName() {
        return null;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    public /* bridge */ /* synthetic */ String getTrackPageName() {
        return (String) m87439getTrackPageName();
    }

    public final UploadToPrintViewModel getViewModel() {
        return (UploadToPrintViewModel) this.viewModel.getValue();
    }

    private final ImageView getIv() {
        return (ImageView) this.iv.getValue();
    }

    public final TextView getTv() {
        return (TextView) this.tv.getValue();
    }

    public final View getLl() {
        return (View) this.ll.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_upload_to_print;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        super.initData();
        Uri uri = (Uri) getIntent().getParcelableExtra("android.intent.extra.STREAM");
        if (uri == null) {
            getViewModel().getState().setValue(PrintState.FailFileError);
        } else {
            CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C227991(uri, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintActivity$initData$1 */
    /* JADX INFO: compiled from: UploadToPrintActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintActivity$initData$1", m86453f = "UploadToPrintActivity.kt", m86454i = {}, m86455l = {32}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C227991 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C227991(Uri uri, Continuation<? super C227991> continuation) {
            super(2, continuation);
            this.$uri = uri;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UploadToPrintActivity.this.new C227991(this.$uri, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C227991) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                UploadToPrintViewModel viewModel = UploadToPrintActivity.this.getViewModel();
                Uri uri = this.$uri;
                this.label = 1;
                if (viewModel.start(uri, this) == coroutine_suspended) {
                    return coroutine_suspended;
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
    public void initView() {
        super.initView();
        ImageView iv = getIv();
        Intrinsics.checkNotNullExpressionValue(iv, "<get-iv>(...)");
        ImageViewExtensionsKt.load(iv, R$drawable.print_upload, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        String string = getString(com.tmall.campus.p1499ui.R$string.trailing_load_retry);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setRetryText(string);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        super.startWork();
        MutableLiveData<PrintState> state = getViewModel().getState();
        final Function1<PrintState, Unit> function1 = new Function1<PrintState, Unit>() { // from class: com.tmall.campus.receiveshare.UploadToPrintActivity.startWork.1

            /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintActivity$startWork$1$WhenMappings */
            /* JADX INFO: compiled from: UploadToPrintActivity.kt */
            @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                static {
                    int[] iArr = new int[PrintState.values().length];
                    try {
                        iArr[PrintState.PreCheck.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[PrintState.Upload.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[PrintState.Encode.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[PrintState.AddToList.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[PrintState.Success.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[PrintState.PreCheckRetry.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[PrintState.UploadRetry.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[PrintState.EncodeRetry.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[PrintState.AddToListRetry.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    try {
                        iArr[PrintState.FailFileError.ordinal()] = 10;
                    } catch (NoSuchFieldError unused10) {
                    }
                    try {
                        iArr[PrintState.FailFileOversize.ordinal()] = 11;
                    } catch (NoSuchFieldError unused11) {
                    }
                    try {
                        iArr[PrintState.FailSpaceNotEnough.ordinal()] = 12;
                    } catch (NoSuchFieldError unused12) {
                    }
                    try {
                        iArr[PrintState.FailFileInvalid.ordinal()] = 13;
                    } catch (NoSuchFieldError unused13) {
                    }
                    try {
                        iArr[PrintState.FailNotSelectCampus.ordinal()] = 14;
                    } catch (NoSuchFieldError unused14) {
                    }
                    try {
                        iArr[PrintState.Fail.ordinal()] = 15;
                    } catch (NoSuchFieldError unused15) {
                    }
                    $EnumSwitchMapping$0 = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PrintState printState) {
                invoke2(printState);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(PrintState printState) {
                switch (printState == null ? -1 : WhenMappings.$EnumSwitchMapping$0[printState.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        View ll = UploadToPrintActivity.this.getLl();
                        Intrinsics.checkNotNullExpressionValue(ll, "access$getLl(...)");
                        ViewExtensionsKt.visible(ll);
                        UploadToPrintActivity.this.hideErrorView();
                        UploadToPrintActivity.this.getTv().setText(printState.getText());
                        break;
                    case 5:
                        View ll2 = UploadToPrintActivity.this.getLl();
                        Intrinsics.checkNotNullExpressionValue(ll2, "access$getLl(...)");
                        ViewExtensionsKt.visible(ll2);
                        UploadToPrintActivity.this.hideErrorView();
                        UploadToPrintActivity.this.gotoPrintList();
                        break;
                    case 6:
                    case 7:
                    case 8:
                    case 9:
                        View ll3 = UploadToPrintActivity.this.getLl();
                        Intrinsics.checkNotNullExpressionValue(ll3, "access$getLl(...)");
                        ViewExtensionsKt.gone(ll3);
                        UploadToPrintActivity.this.showErrorView(R$drawable.ic_upload_fail, null, printState.getText(), true);
                        break;
                    case 10:
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        View ll4 = UploadToPrintActivity.this.getLl();
                        Intrinsics.checkNotNullExpressionValue(ll4, "access$getLl(...)");
                        ViewExtensionsKt.gone(ll4);
                        UploadToPrintActivity.this.showErrorView(R$drawable.ic_upload_fail, null, printState.getText(), false);
                        break;
                }
            }
        };
        state.observe(this, new Observer() { // from class: com.tmall.campus.receiveshare.UploadToPrintActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                UploadToPrintActivity.startWork$lambda$0(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startWork$lambda$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void gotoPrintList() {
        RouterExtensionsKt.openWebViewUrl((Activity) this, getViewModel().getPrintListUrl());
        finish();
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintActivity$refresh$2 */
    /* JADX INFO: compiled from: UploadToPrintActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintActivity$refresh$2", m86453f = "UploadToPrintActivity.kt", m86454i = {}, m86455l = {81, 85, 89, 93, 97}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C228002 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintActivity$refresh$2$WhenMappings */
        /* JADX INFO: compiled from: UploadToPrintActivity.kt */
        @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[PrintState.values().length];
                try {
                    iArr[PrintState.PreCheckRetry.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PrintState.UploadRetry.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PrintState.EncodeRetry.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PrintState.AddToListRetry.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public C228002(Continuation<? super C228002> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return UploadToPrintActivity.this.new C228002(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228002) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                PrintState value = UploadToPrintActivity.this.getViewModel().getState().getValue();
                int i2 = value == null ? -1 : WhenMappings.$EnumSwitchMapping$0[value.ordinal()];
                if (i2 == 1) {
                    UploadToPrintViewModel viewModel = UploadToPrintActivity.this.getViewModel();
                    this.label = 1;
                    if (viewModel.preCheck(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 2) {
                    UploadToPrintViewModel viewModel2 = UploadToPrintActivity.this.getViewModel();
                    this.label = 2;
                    if (viewModel2.upload(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 == 3) {
                    UploadToPrintViewModel viewModel3 = UploadToPrintActivity.this.getViewModel();
                    this.label = 3;
                    if (viewModel3.startEncode(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (i2 != 4) {
                    UploadToPrintViewModel viewModel4 = UploadToPrintActivity.this.getViewModel();
                    this.label = 5;
                    if (viewModel4.preCheck(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    UploadToPrintViewModel viewModel5 = UploadToPrintActivity.this.getViewModel();
                    this.label = 4;
                    if (viewModel5.addToPrintList(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            } else {
                if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, com.tmall.campus.ui.widget.StateView.Refresher
    @Nullable
    public Object refresh(boolean z, @NotNull Continuation<? super Unit> continuation) {
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) null, (CoroutineStart) null, (Function2) new C228002(null), 3, (Object) null);
        return Unit.INSTANCE;
    }
}
