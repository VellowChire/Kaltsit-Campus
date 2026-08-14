package com.tmall.campus.messager.photosolve;

import android.animation.ObjectAnimator;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.motion.widget.Key;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.messager.R$drawable;
import com.tmall.campus.messager.R$id;
import com.tmall.campus.messager.R$layout;
import com.tmall.campus.messager.R$string;
import com.tmall.campus.messager.photosolve.bean.MessageStatus;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveChunkInfo;
import com.tmall.campus.messager.photosolve.bean.PhotoSolveMessage;
import com.tmall.campus.messager.photosolve.bean.Role;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.adapter.BaseQuickAdapter;
import com.tmall.campus.p1499ui.adapter.QuickAdapterHelper;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.widget.CampusTitleBar;
import com.tmall.campus.photoselector.PhotoPreviewUtil;
import com.tmall.campus.utils.ClipboardUtil;
import com.tmall.campus.utils.SoftKeyBoardHelper;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.ViewPositionUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.RecyclerViewExtensionsKt;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;
import p1609qm.p1610qm.p1611qm.C25842a;

/* JADX INFO: compiled from: PhotoSolveActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/photoSolve/page")
@Metadata(m86442d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 `2\u00020\u00012\u00020\u0002:\u0001`B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010D\u001a\u00020\u00122\b\u0010E\u001a\u0004\u0018\u00010FH\u0016J\b\u0010G\u001a\u00020;H\u0016J\b\u0010H\u001a\u00020IH\u0016J\b\u0010J\u001a\u00020KH\u0016J\b\u0010L\u001a\u00020KH\u0002J\b\u0010M\u001a\u00020KH\u0016J\u001a\u0010N\u001a\u00020\u00122\b\u0010O\u001a\u0004\u0018\u00010\r2\u0006\u0010P\u001a\u00020FH\u0002J\u0010\u0010Q\u001a\u00020K2\u0006\u0010R\u001a\u00020;H\u0016J\u0010\u0010S\u001a\u00020K2\u0006\u0010R\u001a\u00020;H\u0016J\u0012\u0010T\u001a\u00020K2\b\u0010U\u001a\u0004\u0018\u00010VH\u0014J\u0012\u0010W\u001a\u00020K2\b\u0010X\u001a\u0004\u0018\u00010YH\u0014J\u0010\u0010Z\u001a\u00020K2\u0006\u0010[\u001a\u00020\\H\u0002J\u0010\u0010]\u001a\u00020K2\u0006\u0010^\u001a\u00020\\H\u0002J\b\u0010_\u001a\u00020KH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0014\u0010\u000fR\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001b\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001c\u0010\u0019R\u001b\u0010\u001e\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u000b\u001a\u0004\b\u001f\u0010\u0019R\u000e\u0010!\u001a\u00020\"X\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010#\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b%\u0010\u000b\u001a\u0004\b$\u0010\u000fR\u001b\u0010&\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\u000b\u001a\u0004\b'\u0010\u000fR\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u000b\u001a\u0004\b+\u0010,R\u000e\u0010.\u001a\u00020/X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00100\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u000103X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u00104\u001a\u0004\u0018\u000101X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u00105\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010\u000b\u001a\u0004\b7\u00108R\u000e\u0010:\u001a\u00020;X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010<\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\u000b\u001a\u0004\b=\u0010\u000fR\u001b\u0010?\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010\u000b\u001a\u0004\bA\u0010B¨\u0006a"}, m86443d2 = {"Lcom/tmall/campus/messager/photosolve/PhotoSolveActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "Lcom/tmall/campus/utils/SoftKeyBoardHelper$OnSoftKeyBoardChangeListener;", "()V", "adapter", "Lcom/tmall/campus/messager/photosolve/PhotoSolveMessageAdapter;", "et", "Landroid/widget/EditText;", "getEt", "()Landroid/widget/EditText;", "et$delegate", "Lkotlin/Lazy;", "flThinking", "Landroid/view/View;", "getFlThinking", "()Landroid/view/View;", "flThinking$delegate", "isUserScroll", "", "ivLeft", "getIvLeft", "ivLeft$delegate", "ivSend", "Landroid/widget/ImageView;", "getIvSend", "()Landroid/widget/ImageView;", "ivSend$delegate", "ivThinking", "getIvThinking", "ivThinking$delegate", "ivThinkingBg", "getIvThinkingBg", "ivThinkingBg$delegate", "keyboardHelper", "Lcom/tmall/campus/utils/SoftKeyBoardHelper;", "llEt", "getLlEt", "llEt$delegate", "llInput", "getLlInput", "llInput$delegate", "rv", "Landroidx/recyclerview/widget/RecyclerView;", "getRv", "()Landroidx/recyclerview/widget/RecyclerView;", "rv$delegate", "sendMessageTime", "", "thinkJob", "Lkotlinx/coroutines/Job;", "thinkingAnim", "Landroid/animation/ObjectAnimator;", "timeOutJob", "titleBar", "Lcom/tmall/campus/ui/widget/CampusTitleBar;", "getTitleBar", "()Lcom/tmall/campus/ui/widget/CampusTitleBar;", "titleBar$delegate", "totalScrolledDistance", "", "tvTakeMore", "getTvTakeMore", "tvTakeMore$delegate", "viewModel", "Lcom/tmall/campus/messager/photosolve/PhotoSolveViewModel;", "getViewModel", "()Lcom/tmall/campus/messager/photosolve/PhotoSolveViewModel;", "viewModel$delegate", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "getLayoutId", "getTrackPageName", "", WeexContainerFragment.KEY_INIT_DATA, "", "initObserver", "initView", "isShouldHideInput", "v", "event", "keyBoardHide", "height", "keyBoardShow", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onNewIntent", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "Landroid/content/Intent;", "saveQuestionAndStartAsk", "message", "Lcom/tmall/campus/messager/photosolve/bean/PhotoSolveMessage;", "startAsk", "question", "startWork", "Companion", "biz_messager_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nPhotoSolveActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSolveActivity.kt\ncom/tmall/campus/messager/photosolve/PhotoSolveActivity\n+ 2 TextView.kt\nandroidx/core/widget/TextViewKt\n*L\n1#1,320:1\n65#2,16:321\n93#2,3:337\n*S KotlinDebug\n*F\n+ 1 PhotoSolveActivity.kt\ncom/tmall/campus/messager/photosolve/PhotoSolveActivity\n*L\n97#1:321,16\n97#1:337,3\n*E\n"})
public final class PhotoSolveActivity extends BaseActivity implements SoftKeyBoardHelper.OnSoftKeyBoardChangeListener {
    public boolean isUserScroll;
    public SoftKeyBoardHelper keyboardHelper;
    public long sendMessageTime;

    @Nullable
    public Job thinkJob;

    @Nullable
    public ObjectAnimator thinkingAnim;

    @Nullable
    public Job timeOutJob;
    public int totalScrolledDistance;

    /* JADX INFO: renamed from: rv$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy rv = LazyKt__LazyJVMKt.lazy(new Function0<RecyclerView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$rv$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final RecyclerView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.f71502rv);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (RecyclerView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: tvTakeMore$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTakeMore = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$tvTakeMore$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.tv_take_one_more);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: et$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy et = LazyKt__LazyJVMKt.lazy(new Function0<EditText>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$et$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final EditText invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.f71500et);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (EditText) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivLeft$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivLeft = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$ivLeft$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_left);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivSend$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivSend = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$ivSend$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_send);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: flThinking$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flThinking = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$flThinking$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.fl_thinking);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivThinking$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivThinking = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$ivThinking$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_thinking);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: titleBar$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy titleBar = LazyKt__LazyJVMKt.lazy(new Function0<CampusTitleBar>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$titleBar$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final CampusTitleBar invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.title_bar);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (CampusTitleBar) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llInput$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llInput = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$llInput$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_input);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: llEt$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy llEt = LazyKt__LazyJVMKt.lazy(new Function0<View>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$llEt$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final View invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.ll_et);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: ivThinkingBg$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivThinkingBg = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$ivThinkingBg$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final ImageView invoke() {
            View viewFindViewById = this.this$0.findViewById(R$id.iv_thinking_bg);
            Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
            return (ImageView) viewFindViewById;
        }
    });

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PhotoSolveViewModel>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PhotoSolveViewModel invoke() {
            return (PhotoSolveViewModel) new ViewModelProvider(this.this$0).get(PhotoSolveViewModel.class);
        }
    });

    @NotNull
    public final PhotoSolveMessageAdapter adapter = new PhotoSolveMessageAdapter();

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getRv() {
        return (RecyclerView) this.rv.getValue();
    }

    public final View getTvTakeMore() {
        return (View) this.tvTakeMore.getValue();
    }

    public final EditText getEt() {
        return (EditText) this.et.getValue();
    }

    public final View getIvLeft() {
        return (View) this.ivLeft.getValue();
    }

    public final ImageView getIvSend() {
        return (ImageView) this.ivSend.getValue();
    }

    public final View getFlThinking() {
        return (View) this.flThinking.getValue();
    }

    public final ImageView getIvThinking() {
        return (ImageView) this.ivThinking.getValue();
    }

    private final CampusTitleBar getTitleBar() {
        return (CampusTitleBar) this.titleBar.getValue();
    }

    public final View getLlInput() {
        return (View) this.llInput.getValue();
    }

    public final View getLlEt() {
        return (View) this.llEt.getValue();
    }

    public final ImageView getIvThinkingBg() {
        return (ImageView) this.ivThinkingBg.getValue();
    }

    public final PhotoSolveViewModel getViewModel() {
        return (PhotoSolveViewModel) this.viewModel.getValue();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_photo_solve;
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @NotNull
    public String getTrackPageName() {
        return "page_photosolve";
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getViewModel().m87404getSampleList();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        getTitleBar().setRightIcon(R$drawable.ic_answer_records_black);
        getTitleBar().setOnRightClickListener(new View.OnClickListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PhotoSolveActivity.initView$lambda$0(this.f$0, view);
            }
        });
        SoftKeyBoardHelper softKeyBoardHelper = new SoftKeyBoardHelper(this);
        softKeyBoardHelper.setListener(this);
        this.keyboardHelper = softKeyBoardHelper;
        getRv().setLayoutManager(new LinearLayoutManager(this));
        getRv().setAdapter(new QuickAdapterHelper.Builder(this.adapter).build().getMAdapter());
        this.adapter.add(new PhotoSolveMessage(null, Role.EMPTY.getValue(), null, null, null, null, null, null, 128, null));
        getEt().addTextChangedListener(new TextWatcher() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$initView$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void beforeTextChanged(@Nullable CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(@Nullable CharSequence text, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(@Nullable Editable s) {
                if (s == null || s.length() == 0 || Intrinsics.areEqual(this.this$0.getViewModel().isThinking().getValue(), Boolean.TRUE)) {
                    ViewExtensionsKt.gone(this.this$0.getIvSend());
                } else {
                    ViewExtensionsKt.visible(this.this$0.getIvSend());
                }
                if (this.this$0.getEt().getLineCount() > 1) {
                    this.this$0.getLlEt().setBackgroundResource(R$drawable.bg_photo_solve_input_corner_8);
                } else {
                    this.this$0.getLlEt().setBackgroundResource(R$drawable.bg_photo_solve_input_corner_50);
                }
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getTvTakeMore(), new Function0<Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initView.4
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
                PhotoSolveActivity.this.getViewModel().setTurnOn(false);
                ((Request) DRouter.build("/tools/scan").putExtra("bootTab", "photoSolve")).start(PhotoSolveActivity.this);
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvLeft(), new Function0<Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initView.5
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
                SoftKeyBoardHelper softKeyBoardHelper2 = null;
                PhotoSolveActivity.this.getEt().setText((CharSequence) null);
                PhotoSolveActivity.this.getEt().clearFocus();
                SoftKeyBoardHelper softKeyBoardHelper3 = PhotoSolveActivity.this.keyboardHelper;
                if (softKeyBoardHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("keyboardHelper");
                } else {
                    softKeyBoardHelper2 = softKeyBoardHelper3;
                }
                softKeyBoardHelper2.hideKeyboard(PhotoSolveActivity.this.getEt().getWindowToken());
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getIvSend(), new Function0<Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initView.6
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
                String string = PhotoSolveActivity.this.getEt().getText().toString();
                if (StringsKt__StringsJVMKt.isBlank(string)) {
                    return;
                }
                PhotoSolveActivity.this.getEt().setText((CharSequence) null);
                PhotoSolveActivity.this.saveQuestionAndStartAsk(PhotoSolveActivity.this.getViewModel().genQuestionMessage(string));
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlThinking(), new Function0<Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initView.7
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
                PhotoSolveActivity.this.getViewModel().setTurnOn(false);
                PhotoSolveActivity.this.getViewModel().isThinking().postValue(Boolean.FALSE);
            }
        });
        this.adapter.addOnItemChildClickListener(R$id.iv_copy, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda1
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PhotoSolveActivity.initView$lambda$4(this.f$0, baseQuickAdapter, view, i);
            }
        });
        this.adapter.addOnItemChildClickListener(R$id.iv_retry, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda2
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PhotoSolveActivity.initView$lambda$5(this.f$0, baseQuickAdapter, view, i);
            }
        });
        this.adapter.addOnItemChildClickListener(R$id.tv_re_ask, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda3
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PhotoSolveActivity.initView$lambda$6(this.f$0, baseQuickAdapter, view, i);
            }
        });
        this.adapter.addOnItemChildClickListener(R$id.f71501iv, new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda4
            @Override // com.tmall.campus.ui.adapter.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                PhotoSolveActivity.initView$lambda$7(this.f$0, baseQuickAdapter, view, i);
            }
        });
        getRv().addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initView.12
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(@NotNull RecyclerView recyclerView, int dx, int dy) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, dx, dy);
                if (Intrinsics.areEqual(PhotoSolveActivity.this.getViewModel().isThinking().getValue(), Boolean.TRUE)) {
                    if (dy < 0) {
                        PhotoSolveActivity.this.totalScrolledDistance += -dy;
                    }
                    if (PhotoSolveActivity.this.totalScrolledDistance > 100) {
                        PhotoSolveActivity.this.isUserScroll = true;
                    }
                } else {
                    PhotoSolveActivity.this.totalScrolledDistance = 0;
                    PhotoSolveActivity.this.isUserScroll = false;
                }
                int itemCount = PhotoSolveActivity.this.adapter.getItemCount();
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
                if (linearLayoutManager != null && linearLayoutManager.findLastVisibleItemPosition() == itemCount - 1) {
                    PhotoSolveActivity.this.totalScrolledDistance = 0;
                    PhotoSolveActivity.this.isUserScroll = false;
                }
            }
        });
        initObserver();
    }

    public static final void initView$lambda$0(PhotoSolveActivity this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.startActivity(new Intent(this$0, (Class<?>) PhotoSolveListActivity.class));
    }

    public static final void initView$lambda$4(PhotoSolveActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        String content;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        PhotoSolveMessage item = this$0.adapter.getItem(i);
        if (item == null || (content = item.getContent()) == null) {
            return;
        }
        ClipboardUtil.INSTANCE.copyToClipboard(this$0, content);
        String string = this$0.getString(R$string.copied);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        ToastUtils.showToast$default(string, 0, 2, null);
    }

    public static final void initView$lambda$5(PhotoSolveActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        PhotoSolveMessage targetQuestion;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        PhotoSolveMessage item = this$0.adapter.getItem(i);
        if (item == null || (targetQuestion = item.getTargetQuestion()) == null) {
            return;
        }
        this$0.startAsk(targetQuestion);
    }

    public static final void initView$lambda$6(PhotoSolveActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(this$0.getViewModel().isThinking().getValue(), Boolean.TRUE)) {
            return;
        }
        TextView textView = view instanceof TextView ? (TextView) view : null;
        this$0.saveQuestionAndStartAsk(this$0.getViewModel().genQuestionMessage(String.valueOf(textView != null ? textView.getText() : null)));
    }

    public static final void initView$lambda$7(PhotoSolveActivity this$0, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(baseQuickAdapter, "<anonymous parameter 0>");
        Intrinsics.checkNotNullParameter(view, "view");
        PhotoSolveMessage item = this$0.adapter.getItem(i);
        if (item == null) {
            return;
        }
        String localImagePath = item.getLocalImagePath();
        if (localImagePath == null && (localImagePath = item.getImage()) == null) {
            return;
        }
        PhotoPreviewUtil.previewPicture$default(PhotoPreviewUtil.INSTANCE, this$0, 0, CollectionsKt__CollectionsJVMKt.listOf(localImagePath), false, null, 16, null);
    }

    private final void initObserver() {
        MutableLiveData<Boolean> mutableLiveDataIsThinking = getViewModel().isThinking();
        final Function1<Boolean, Unit> function1 = new Function1<Boolean, Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke2(bool);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Boolean bool) {
                Intrinsics.checkNotNull(bool);
                if (bool.booleanValue()) {
                    ViewExtensionsKt.gone(PhotoSolveActivity.this.getIvSend());
                    ViewExtensionsKt.visible(PhotoSolveActivity.this.getFlThinking());
                    PhotoSolveActivity photoSolveActivity = PhotoSolveActivity.this;
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(photoSolveActivity.getIvThinking(), Key.ROTATION, 0.0f, 360.0f);
                    objectAnimatorOfFloat.setDuration(1000L);
                    objectAnimatorOfFloat.setInterpolator(new LinearInterpolator());
                    objectAnimatorOfFloat.setRepeatCount(-1);
                    objectAnimatorOfFloat.start();
                    photoSolveActivity.thinkingAnim = objectAnimatorOfFloat;
                    return;
                }
                PhotoSolveActivity.this.isUserScroll = false;
                PhotoSolveActivity.this.totalScrolledDistance = 0;
                ViewExtensionsKt.gone(PhotoSolveActivity.this.getFlThinking());
                Editable text = PhotoSolveActivity.this.getEt().getText();
                if (text != null && !StringsKt__StringsJVMKt.isBlank(text)) {
                    ViewExtensionsKt.visible(PhotoSolveActivity.this.getIvSend());
                }
                ObjectAnimator objectAnimator = PhotoSolveActivity.this.thinkingAnim;
                if (objectAnimator != null) {
                    objectAnimator.cancel();
                }
                ImageViewExtensionsKt.load(PhotoSolveActivity.this.getIvThinkingBg(), R$drawable.bg_photo_solve, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
            }
        };
        mutableLiveDataIsThinking.observe(this, new Observer() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda5
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhotoSolveActivity.initObserver$lambda$8(function1, obj);
            }
        });
        MutableLiveData<List<String>> sampleList = getViewModel().getSampleList();
        final Function1<List<? extends String>, Unit> function12 = new Function1<List<? extends String>, Unit>() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.initObserver.2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
                invoke2((List<String>) list);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable List<String> list) {
                PhotoSolveMessageAdapter photoSolveMessageAdapter = PhotoSolveActivity.this.adapter;
                if (list == null) {
                    return;
                }
                photoSolveMessageAdapter.setSampleList(list);
            }
        };
        sampleList.observe(this, new Observer() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity$$ExternalSyntheticLambda6
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                PhotoSolveActivity.initObserver$lambda$9(function12, obj);
            }
        });
    }

    public static final void initObserver$lambda$8(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public static final void initObserver$lambda$9(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        PhotoSolveViewModel viewModel = getViewModel();
        String stringExtra = getIntent().getStringExtra(FileProvider.ATTR_PATH);
        if (stringExtra == null) {
            stringExtra = "";
        }
        viewModel.setLocalPath(stringExtra);
        PhotoSolveViewModel viewModel2 = getViewModel();
        String stringExtra2 = getIntent().getStringExtra("key");
        viewModel2.setKey(stringExtra2 != null ? stringExtra2 : "");
        getViewModel().setWith(getIntent().getIntExtra("width", 0));
        getViewModel().setHeight(getIntent().getIntExtra("height", 0));
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onNewIntent(@Nullable Intent intent) {
        super.onNewIntent(intent);
        PhotoSolveViewModel viewModel = getViewModel();
        String stringExtra = intent != null ? intent.getStringExtra(FileProvider.ATTR_PATH) : null;
        if (stringExtra == null) {
            stringExtra = "";
        }
        viewModel.setLocalPath(stringExtra);
        PhotoSolveViewModel viewModel2 = getViewModel();
        String stringExtra2 = intent != null ? intent.getStringExtra("key") : null;
        viewModel2.setKey(stringExtra2 != null ? stringExtra2 : "");
        getViewModel().setWith(intent != null ? intent.getIntExtra("width", 0) : 0);
        getViewModel().setHeight(intent != null ? intent.getIntExtra("height", 0) : 0);
        startWork();
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void startWork() {
        if ((!StringsKt__StringsJVMKt.isBlank(getViewModel().getLocalPath())) && (!StringsKt__StringsJVMKt.isBlank(getViewModel().getKey()))) {
            saveQuestionAndStartAsk(getViewModel().genImageMessage());
        }
    }

    public final void saveQuestionAndStartAsk(PhotoSolveMessage message) {
        if (this.adapter.getItemCount() > 0) {
            this.adapter.add(r0.getItemCount() - 1, message);
        }
        getViewModel().saveMessage(message);
        startAsk(message);
    }

    public final void startAsk(PhotoSolveMessage question) {
        PhotoSolveMessage photoSolveMessageGenAnswerMessage = getViewModel().genAnswerMessage("", question);
        if (this.adapter.getItemCount() > 0) {
            this.adapter.add(r1.getItemCount() - 1, photoSolveMessageGenAnswerMessage);
        }
        this.sendMessageTime = System.currentTimeMillis();
        this.thinkJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225511(question, photoSolveMessageGenAnswerMessage, null), 2, (Object) null);
        this.timeOutJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C225522(question, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveActivity$startAsk$1 */
    /* JADX INFO: compiled from: PhotoSolveActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveActivity$startAsk$1", m86453f = "PhotoSolveActivity.kt", m86454i = {}, m86455l = {257}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225511 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoSolveMessage $answer;
        final /* synthetic */ PhotoSolveMessage $question;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225511(PhotoSolveMessage photoSolveMessage, PhotoSolveMessage photoSolveMessage2, Continuation<? super C225511> continuation) {
            super(2, continuation);
            this.$question = photoSolveMessage;
            this.$answer = photoSolveMessage2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PhotoSolveActivity.this.new C225511(this.$question, this.$answer, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225511) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow<PhotoSolveChunkInfo> flowSendMessage = PhotoSolveActivity.this.getViewModel().sendMessage(this.$question);
                final PhotoSolveActivity photoSolveActivity = PhotoSolveActivity.this;
                final PhotoSolveMessage photoSolveMessage = this.$answer;
                final PhotoSolveMessage photoSolveMessage2 = this.$question;
                FlowCollector<? super PhotoSolveChunkInfo> flowCollector = new FlowCollector() { // from class: com.tmall.campus.messager.photosolve.PhotoSolveActivity.startAsk.1.1
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((PhotoSolveChunkInfo) obj2, (Continuation<? super Unit>) continuation);
                    }

                    @Nullable
                    public final Object emit(@NotNull PhotoSolveChunkInfo photoSolveChunkInfo, @NotNull Continuation<? super Unit> continuation) {
                        Job job = photoSolveActivity.timeOutJob;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, null, 1, null);
                        }
                        if (photoSolveChunkInfo.isSuccess()) {
                            photoSolveMessage.setStatus(MessageStatus.THINKING);
                            String content = photoSolveMessage.getContent();
                            if (content == null || StringsKt__StringsJVMKt.isBlank(content)) {
                                photoSolveMessage.setContent(photoSolveChunkInfo.getContent());
                                PhotoSolveTracker.INSTANCE.reportInfo("firstResponse", String.valueOf((System.currentTimeMillis() - photoSolveActivity.sendMessageTime) / ((long) 1000)), photoSolveMessage2.toString(), photoSolveChunkInfo.getContent());
                            } else {
                                PhotoSolveMessage photoSolveMessage3 = photoSolveMessage;
                                photoSolveMessage3.setContent(photoSolveMessage3.getContent() + photoSolveChunkInfo.getContent());
                            }
                        } else {
                            photoSolveMessage.setStatus(MessageStatus.FAIL);
                        }
                        if ((photoSolveChunkInfo.getDone() || !photoSolveActivity.getViewModel().getTurnOn()) && !photoSolveMessage.getSaved()) {
                            String content2 = photoSolveMessage.getContent();
                            if (content2 != null && !StringsKt__StringsJVMKt.isBlank(content2)) {
                                photoSolveActivity.getViewModel().saveMessage(photoSolveMessage);
                                APICall<Object> apiCall = photoSolveActivity.getViewModel().getApiCall();
                                if (apiCall != null) {
                                    apiCall.cancel();
                                }
                                photoSolveActivity.getViewModel().isThinking().postValue(Boxing.boxBoolean(false));
                            }
                            photoSolveMessage.setSaved(true);
                            photoSolveMessage.setStatus(MessageStatus.DONE);
                        }
                        if (photoSolveActivity.adapter.getItemCount() > 1) {
                            photoSolveActivity.adapter.notifyItemChanged(photoSolveActivity.adapter.getItemCount() - 2, C25842a.f78984d);
                        }
                        Logger.d$default(Logger.INSTANCE, "PhotoSolveActivity", "collect: " + photoSolveChunkInfo, null, 4, null);
                        if (!photoSolveActivity.isUserScroll) {
                            RecyclerViewExtensionsKt.smoothScrollToBottom(photoSolveActivity.getRv());
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowSendMessage.collect(flowCollector, this) == coroutine_suspended) {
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

    /* JADX INFO: renamed from: com.tmall.campus.messager.photosolve.PhotoSolveActivity$startAsk$2 */
    /* JADX INFO: compiled from: PhotoSolveActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.messager.photosolve.PhotoSolveActivity$startAsk$2", m86453f = "PhotoSolveActivity.kt", m86454i = {}, m86455l = {290}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C225522 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ PhotoSolveMessage $question;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C225522(PhotoSolveMessage photoSolveMessage, Continuation<? super C225522> continuation) {
            super(2, continuation);
            this.$question = photoSolveMessage;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PhotoSolveActivity.this.new C225522(this.$question, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C225522) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(5000L, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            PhotoSolveTracker.INSTANCE.reportError("timeout", String.valueOf((System.currentTimeMillis() - PhotoSolveActivity.this.sendMessageTime) / ((long) 1000)), this.$question.toString());
            return Unit.INSTANCE;
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(@Nullable MotionEvent ev) {
        if (ev != null && ev.getAction() == 0 && isShouldHideInput(getCurrentFocus(), ev)) {
            getEt().clearFocus();
            SoftKeyBoardHelper softKeyBoardHelper = this.keyboardHelper;
            if (softKeyBoardHelper == null) {
                Intrinsics.throwUninitializedPropertyAccessException("keyboardHelper");
                softKeyBoardHelper = null;
            }
            softKeyBoardHelper.hideKeyboard(getEt().getWindowToken());
        }
        return super.dispatchTouchEvent(ev);
    }

    private final boolean isShouldHideInput(View v, MotionEvent event) {
        return !ViewPositionUtils.INSTANCE.isClickInView(getLlInput(), event);
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardShow(int height) {
        ViewExtensionsKt.gone(getTvTakeMore());
        ViewExtensionsKt.visible(getIvLeft());
        RecyclerViewExtensionsKt.scrollToBottom(getRv());
    }

    @Override // com.tmall.campus.utils.SoftKeyBoardHelper.OnSoftKeyBoardChangeListener
    public void keyBoardHide(int height) {
        ViewExtensionsKt.visible(getTvTakeMore());
        ViewExtensionsKt.gone(getIvLeft());
    }
}
