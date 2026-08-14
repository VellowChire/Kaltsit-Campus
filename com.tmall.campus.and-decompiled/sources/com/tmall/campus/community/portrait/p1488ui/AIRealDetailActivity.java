package com.tmall.campus.community.portrait.p1488ui;

import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.Layout;
import android.text.SpannableString;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.alibaba.fastjson.JSON;
import com.bumptech.glide.request.RequestListener;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.didi.drouter.annotation.Router;
import com.didi.drouter.api.DRouter;
import com.didi.drouter.router.Request;
import com.luck.picture.lib.config.PictureMimeType;
import com.meishu.sdk.core.view.DownloadView;
import com.p1574uc.webview.export.media.MessageID;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.community.DimensionExtensionsKt;
import com.tmall.campus.community.R$color;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$id;
import com.tmall.campus.community.R$layout;
import com.tmall.campus.community.portrait.bean.AIPhotoDetailResource;
import com.tmall.campus.community.portrait.p1488ui.AIRealDetailActivity;
import com.tmall.campus.community.portrait.utils.AIPhotoDownloadUtils;
import com.tmall.campus.community.post.PostViewModel;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.imageloader.ImageViewExtensionsKt;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.p1499ui.R$dimen;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.base.BaseActivity;
import com.tmall.campus.p1499ui.enums.BlockEnum;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.util.UTDataUtil;
import com.tmall.campus.p1499ui.widget.CenterImageSpan;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.user.UserCenter;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.DecryptUtil;
import com.tmall.campus.utils.DeviceUtils;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.StatusBarUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.CloseableKt;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: AIRealDetailActivity.kt */
/* JADX INFO: loaded from: classes7.dex */
@Router(path = "/aiPortrait/detail")
@Metadata(m86442d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 h2\u00020\u0001:\u0001hB\u0005¢\u0006\u0002\u0010\u0002J\u000f\u00106\u001a\u0004\u0018\u00010)H\u0002¢\u0006\u0002\u00107J\b\u00108\u001a\u000209H\u0002J\u0014\u0010:\u001a\u0004\u0018\u00010;2\b\b\u0002\u0010<\u001a\u00020\u0012H\u0002J\u0010\u0010=\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\u0010\u0010>\u001a\u0002092\u0006\u0010?\u001a\u00020@H\u0002J \u0010A\u001a\u0002092\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020;H\u0002J \u0010G\u001a\u0002092\u0006\u0010B\u001a\u00020C2\u0006\u0010D\u001a\u00020E2\u0006\u0010F\u001a\u00020;H\u0002J\u0012\u0010H\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u001f\u001a\u00020 H\u0002J\u0016\u0010I\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010JH\u0002J\u0018\u0010K\u001a\u0004\u0018\u00010;2\u0006\u0010L\u001a\u00020 H\u0082@¢\u0006\u0002\u0010MJ\b\u0010N\u001a\u00020\"H\u0016J\u0016\u0010O\u001a\u0010\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\"\u0018\u00010JH\u0002J\n\u0010P\u001a\u0004\u0018\u00010 H\u0016J \u0010Q\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010R\u001a\u00020\u00152\u0006\u0010S\u001a\u00020\u0015H\u0002J\b\u0010T\u001a\u000209H\u0016J\b\u0010U\u001a\u000209H\u0002J\b\u0010V\u001a\u000209H\u0016J\b\u0010W\u001a\u00020\u0012H\u0002J\b\u0010X\u001a\u000209H\u0014J\b\u0010Y\u001a\u000209H\u0002J\u0018\u0010Z\u001a\u0002092\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020;H\u0002J\u0018\u0010^\u001a\u00020\u00122\u0006\u0010]\u001a\u00020;2\u0006\u0010L\u001a\u00020 H\u0002J\u0010\u0010_\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010`\u001a\u000209H\u0002J\u0010\u0010a\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010b\u001a\u000209H\u0002J\b\u0010c\u001a\u000209H\u0016J\u001a\u0010d\u001a\u0002092\u0006\u0010e\u001a\u00020\u00152\b\b\u0002\u0010f\u001a\u00020\u0012H\u0002J\u0010\u0010g\u001a\u0002092\u0006\u0010\u0003\u001a\u00020\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0005\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\n\u001a\u0004\b\f\u0010\bR\u001b\u0010\u000e\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\n\u001a\u0004\b\u000f\u0010\bR\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\n\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\n\u001a\u0004\b\u001a\u0010\u0017R\u001b\u0010\u001c\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001d\u0010\u0017R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00020 0$X\u0082\u0004¢\u0006\u0004\n\u0002\u0010%R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u0004\u0018\u00010)X\u0082\u000e¢\u0006\u0004\n\u0002\u0010*R\u0010\u0010+\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\n\u001a\u0004\b.\u0010/R\u001b\u00101\u001a\u0002028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\n\u001a\u0004\b3\u00104¨\u0006i"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIRealDetailActivity;", "Lcom/tmall/campus/ui/base/BaseActivity;", "()V", "data", "Lcom/tmall/campus/community/portrait/bean/AIPhotoDetailResource$AIPhotoDetailInfo;", "flPhotoDuplicate", "Landroid/widget/FrameLayout;", "getFlPhotoDuplicate", "()Landroid/widget/FrameLayout;", "flPhotoDuplicate$delegate", "Lkotlin/Lazy;", "flSaveAlbum", "getFlSaveAlbum", "flSaveAlbum$delegate", "flShareCommunity", "getFlShareCommunity", "flShareCommunity$delegate", "isProcessing", "", "isShowWatermark", "ivAiMark", "Landroid/widget/ImageView;", "getIvAiMark", "()Landroid/widget/ImageView;", "ivAiMark$delegate", "ivAiReal", "getIvAiReal", "ivAiReal$delegate", "ivBack", "getIvBack", "ivBack$delegate", "jsonData", "", TypedValues.CycleType.S_WAVE_OFFSET, "", DownloadView.CLICK_DOWNLOAD_INFO_TYPE_PERMISSION, "", "[Ljava/lang/String;", "routeJob", "Lkotlinx/coroutines/Job;", "scaleFactor", "", "Ljava/lang/Float;", "taskId", "tvTitle", "Landroid/widget/TextView;", "getTvTitle", "()Landroid/widget/TextView;", "tvTitle$delegate", "viewModel", "Lcom/tmall/campus/community/post/PostViewModel;", "getViewModel", "()Lcom/tmall/campus/community/post/PostViewModel;", "viewModel$delegate", "calculateScaleFactor", "()Ljava/lang/Float;", "checkPermission", "", "createBitmapWithMark", "Landroid/graphics/Bitmap;", "isWatermark", "createFlPhotoDuplicate", "deleteFile", FileSchemeHandler.SCHEME, "Ljava/io/File;", "drawCampusWatermarks", "paint", "Landroid/text/TextPaint;", "canvas", "Landroid/graphics/Canvas;", "original", "drawNikeWatermarks", "getAIRealDetailInfo", "getGenerateImageWH", "Lkotlin/Pair;", "getImageBitmap", "url", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLayoutId", "getMarkImageWH", "getTrackPageName", "handlePhotoView", "originalImage", "markImage", WeexContainerFragment.KEY_INIT_DATA, "initListener", "initView", "isExistMark", MessageID.onDestroy, "registerDataChange", "saveBitmapToAlbum", AtomString.ATOM_EXT_context, "Landroid/content/Context;", IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, "saveBitmapToFile", "saveImageWithWatermark", "setStatusBar", "shareToCommunity", "showPermissionDialog", "startWork", "updateImageWH", "imageView", "isMark", "updateView", "Companion", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nAIRealDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRealDetailActivity.kt\ncom/tmall/campus/community/portrait/ui/AIRealDetailActivity\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n1#2:527\n*E\n"})
public final class AIRealDetailActivity extends BaseActivity {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Nullable
    public AIPhotoDetailResource.AIPhotoDetailInfo data;
    public boolean isProcessing;
    public boolean isShowWatermark;

    @Nullable
    public String jsonData;

    @Nullable
    public Job routeJob;

    @Nullable
    public Float scaleFactor;

    @Nullable
    public String taskId;

    /* JADX INFO: renamed from: ivBack$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivBack = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$ivBack$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.iv_back);
        }
    });

    /* JADX INFO: renamed from: ivAiReal$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivAiReal = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$ivAiReal$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.iv_ai_real);
        }
    });

    /* JADX INFO: renamed from: ivAiMark$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy ivAiMark = LazyKt__LazyJVMKt.lazy(new Function0<ImageView>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$ivAiMark$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final ImageView invoke() {
            return (ImageView) this.this$0.findViewById(R$id.iv_ai_mark);
        }
    });

    /* JADX INFO: renamed from: tvTitle$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTitle = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$tvTitle$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final TextView invoke() {
            return (TextView) this.this$0.findViewById(R$id.tv_title);
        }
    });

    /* JADX INFO: renamed from: flSaveAlbum$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flSaveAlbum = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$flSaveAlbum$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.fl_save_album);
        }
    });

    /* JADX INFO: renamed from: flShareCommunity$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flShareCommunity = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$flShareCommunity$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.fl_share_community);
        }
    });

    /* JADX INFO: renamed from: flPhotoDuplicate$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy flPhotoDuplicate = LazyKt__LazyJVMKt.lazy(new Function0<FrameLayout>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$flPhotoDuplicate$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final FrameLayout invoke() {
            return (FrameLayout) this.this$0.findViewById(R$id.fl_photo_duplicate);
        }
    });
    public int offset = (int) Resource.getDimens(R$dimen.dp_37_5);

    /* JADX INFO: renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    public final Lazy viewModel = LazyKt__LazyJVMKt.lazy(new Function0<PostViewModel>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$viewModel$2
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final PostViewModel invoke() {
            return (PostViewModel) new ViewModelProvider(this.this$0).get(PostViewModel.class);
        }
    });

    @NotNull
    public final String[] permission = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};

    /* JADX INFO: compiled from: AIRealDetailActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.DENY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$getImageBitmap$1 */
    /* JADX INFO: compiled from: AIRealDetailActivity.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIRealDetailActivity", m86453f = "AIRealDetailActivity.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CONFIG_CACHED}, m86456m = "getImageBitmap", m86457n = {FileProvider.ATTR_PATH}, m86458s = {"L$0"})
    public static final class C217001 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C217001(Continuation<? super C217001> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AIRealDetailActivity.this.getImageBitmap(null, this);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.IPageTracker
    @Nullable
    public String getTrackPageName() {
        return null;
    }

    private final ImageView getIvBack() {
        Object value = this.ivBack.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView getIvAiReal() {
        Object value = this.ivAiReal.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    public final ImageView getIvAiMark() {
        Object value = this.ivAiMark.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    private final TextView getTvTitle() {
        Object value = this.tvTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public final FrameLayout getFlSaveAlbum() {
        Object value = this.flSaveAlbum.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout getFlShareCommunity() {
        Object value = this.flShareCommunity.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final FrameLayout getFlPhotoDuplicate() {
        Object value = this.flPhotoDuplicate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    public final PostViewModel getViewModel() {
        return (PostViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: compiled from: AIRealDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00042\b\u0010\n\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m86443d2 = {"Lcom/tmall/campus/community/portrait/ui/AIRealDetailActivity$Companion;", "", "()V", "ENABLE_AI_WATERMARK", "", "start", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "taskId", "jsonData", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final void start(@NotNull Context context, @Nullable String taskId, @Nullable String jsonData) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) AIRealDetailActivity.class);
            intent.putExtra("id", taskId);
            intent.putExtra("jsonData", jsonData);
            context.startActivity(intent);
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public int getLayoutId() {
        return R$layout.activity_post_ai_real_detail;
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initData() {
        Intent intent = getIntent();
        this.taskId = intent != null ? intent.getStringExtra("id") : null;
        Intent intent2 = getIntent();
        String stringExtra = intent2 != null ? intent2.getStringExtra("jsonData") : null;
        this.jsonData = stringExtra;
        this.data = stringExtra != null ? getAIRealDetailInfo(stringExtra) : null;
        this.isShowWatermark = ConfigUtils.readBoolConfig("enable_ai_watermark", false);
    }

    public final AIPhotoDetailResource.AIPhotoDetailInfo getAIRealDetailInfo(String jsonData) {
        try {
            return (AIPhotoDetailResource.AIPhotoDetailInfo) JSON.parseObject(jsonData, AIPhotoDetailResource.AIPhotoDetailInfo.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Override // com.tmall.campus.p1499ui.base.BaseActivity
    public void initView() {
        AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.data;
        if (aIPhotoDetailInfo != null) {
            updateView(aIPhotoDetailInfo);
        }
        setStatusBar();
        initListener();
        registerDataChange();
    }

    private final void registerDataChange() {
        MutableLiveData<BaseResponse<AIPhotoDetailResource>> aiRealDetailLiveData = getViewModel().getAiRealDetailLiveData();
        final Function1<BaseResponse<AIPhotoDetailResource>, Unit> function1 = new Function1<BaseResponse<AIPhotoDetailResource>, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity.registerDataChange.1
            {
                super(1);
            }

            /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$registerDataChange$1$1, reason: invalid class name */
            /* JADX INFO: compiled from: AIRealDetailActivity.kt */
            @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
            @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIRealDetailActivity$registerDataChange$1$1", m86453f = "AIRealDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
            @SourceDebugExtension({"SMAP\nAIRealDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRealDetailActivity.kt\ncom/tmall/campus/community/portrait/ui/AIRealDetailActivity$registerDataChange$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n1#2:527\n*E\n"})
            public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                final /* synthetic */ BaseResponse<AIPhotoDetailResource> $response;
                int label;
                final /* synthetic */ AIRealDetailActivity this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(BaseResponse<AIPhotoDetailResource> baseResponse, AIRealDetailActivity aIRealDetailActivity, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.$response = baseResponse;
                    this.this$0 = aIRealDetailActivity;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.$response, this.this$0, continuation);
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
                    AIPhotoDetailResource.AIPhotoDetailInfo myTask;
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    BaseResponse<AIPhotoDetailResource> baseResponse = this.$response;
                    if (baseResponse == null) {
                        return Unit.INSTANCE;
                    }
                    if (baseResponse.getIsSuccessful()) {
                        if (this.$response.getData() == null) {
                            return Unit.INSTANCE;
                        }
                        AIPhotoDetailResource data = this.$response.getData();
                        if (data != null && (myTask = data.getMyTask()) != null) {
                            AIRealDetailActivity aIRealDetailActivity = this.this$0;
                            if (!Intrinsics.areEqual(JSON.toJSONString(myTask), aIRealDetailActivity.jsonData)) {
                                aIRealDetailActivity.data = myTask;
                                aIRealDetailActivity.updateView(myTask);
                            }
                        }
                    } else {
                        String message = this.$response.getMessage();
                        if (message != null) {
                            ToastUtils.showToast$default(message, 0, 2, null);
                        }
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BaseResponse<AIPhotoDetailResource> baseResponse) {
                invoke2(baseResponse);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable BaseResponse<AIPhotoDetailResource> baseResponse) {
                CoroutineExtensionsKt.launch$default((AppCompatActivity) AIRealDetailActivity.this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new AnonymousClass1(baseResponse, AIRealDetailActivity.this, null), 2, (Object) null);
            }
        };
        aiRealDetailLiveData.observe(this, new Observer() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$$ExternalSyntheticLambda0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AIRealDetailActivity.registerDataChange$lambda$2(function1, obj);
            }
        });
    }

    public static final void registerDataChange$lambda$2(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    public final void updateView(AIPhotoDetailResource.AIPhotoDetailInfo data) {
        String styleTitle = data.getStyleTitle();
        if (styleTitle != null && !StringsKt__StringsJVMKt.isBlank(styleTitle)) {
            getTvTitle().setText(data.getStyleTitle());
        }
        this.scaleFactor = calculateScaleFactor();
        handlePhotoView(data, getIvAiReal(), getIvAiMark());
    }

    public final Float calculateScaleFactor() {
        String styleMaskImageWidth;
        String generateImageWidth;
        try {
            if (!isExistMark()) {
                return null;
            }
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.data;
            Float floatOrNull = (aIPhotoDetailInfo == null || (generateImageWidth = aIPhotoDetailInfo.getGenerateImageWidth()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(generateImageWidth);
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo2 = this.data;
            Float floatOrNull2 = (aIPhotoDetailInfo2 == null || (styleMaskImageWidth = aIPhotoDetailInfo2.getStyleMaskImageWidth()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(styleMaskImageWidth);
            if (floatOrNull != null && floatOrNull2 != null) {
                return Float.valueOf(floatOrNull.floatValue() / floatOrNull2.floatValue());
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final void handlePhotoView(AIPhotoDetailResource.AIPhotoDetailInfo data, ImageView originalImage, ImageView markImage) {
        String styleMaskImage = data.getStyleMaskImage();
        if (styleMaskImage != null && !StringsKt__StringsJVMKt.isBlank(styleMaskImage)) {
            updateImageWH(markImage, true);
            ImageViewExtensionsKt.load(markImage, data.getStyleMaskImage(), (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        String generateImage = data.getGenerateImage();
        if (generateImage != null) {
            ImageViewExtensionsKt.load(originalImage, generateImage, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 2) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 4) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 8) != 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 16) != 0 ? false : false, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 32) == 0 ? 0 : 0, (MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 64) != 0 ? null : null, (RequestListener<Drawable>) ((MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE & 128) == 0 ? null : null));
        }
        updateImageWH$default(this, originalImage, false, 2, null);
        String styleMaskImage2 = data.getStyleMaskImage();
        if (styleMaskImage2 == null || StringsKt__StringsJVMKt.isBlank(styleMaskImage2)) {
            ViewExtensionsKt.gone(markImage);
        } else {
            ViewExtensionsKt.visible(markImage);
        }
    }

    public static /* synthetic */ void updateImageWH$default(AIRealDetailActivity aIRealDetailActivity, ImageView imageView, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        aIRealDetailActivity.updateImageWH(imageView, z);
    }

    public final void updateImageWH(ImageView imageView, boolean isMark) {
        Pair<Integer, Integer> markImageWH = isMark ? getMarkImageWH() : getGenerateImageWH();
        if (markImageWH == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = markImageWH.getFirst().intValue();
        layoutParams.height = markImageWH.getSecond().intValue();
        imageView.setLayoutParams(layoutParams);
    }

    public final Pair<Integer, Integer> getGenerateImageWH() {
        String styleMaskImageWidth;
        String generateImageHeight;
        String generateImageWidth;
        try {
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.data;
            Float floatOrNull = (aIPhotoDetailInfo == null || (generateImageWidth = aIPhotoDetailInfo.getGenerateImageWidth()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(generateImageWidth);
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo2 = this.data;
            Float floatOrNull2 = (aIPhotoDetailInfo2 == null || (generateImageHeight = aIPhotoDetailInfo2.getGenerateImageHeight()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(generateImageHeight);
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo3 = this.data;
            Float floatOrNull3 = (aIPhotoDetailInfo3 == null || (styleMaskImageWidth = aIPhotoDetailInfo3.getStyleMaskImageWidth()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(styleMaskImageWidth);
            if (floatOrNull != null && floatOrNull2 != null) {
                int screenWidth = DeviceUtils.INSTANCE.getScreenWidth() - (this.offset * 2);
                if (isExistMark() && floatOrNull3 != null) {
                    screenWidth = (int) Math.ceil((screenWidth / floatOrNull3.floatValue()) * floatOrNull.floatValue());
                }
                return new Pair<>(Integer.valueOf(screenWidth), Integer.valueOf((int) ((screenWidth / floatOrNull.floatValue()) * floatOrNull2.floatValue())));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final Pair<Integer, Integer> getMarkImageWH() {
        String styleMaskImageHeight;
        String styleMaskImageWidth;
        try {
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.data;
            Float floatOrNull = (aIPhotoDetailInfo == null || (styleMaskImageWidth = aIPhotoDetailInfo.getStyleMaskImageWidth()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(styleMaskImageWidth);
            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo2 = this.data;
            Float floatOrNull2 = (aIPhotoDetailInfo2 == null || (styleMaskImageHeight = aIPhotoDetailInfo2.getStyleMaskImageHeight()) == null) ? null : StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(styleMaskImageHeight);
            if (floatOrNull != null && floatOrNull2 != null) {
                int screenWidth = DeviceUtils.INSTANCE.getScreenWidth() - (this.offset * 2);
                return new Pair<>(Integer.valueOf(screenWidth), Integer.valueOf((int) ((screenWidth / floatOrNull.floatValue()) * floatOrNull2.floatValue())));
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final boolean isExistMark() {
        AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.data;
        String styleMaskImage = aIPhotoDetailInfo != null ? aIPhotoDetailInfo.getStyleMaskImage() : null;
        return !(styleMaskImage == null || StringsKt__StringsJVMKt.isBlank(styleMaskImage));
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$startWork$1 */
    /* JADX INFO: compiled from: AIRealDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIRealDetailActivity$startWork$1", m86453f = "AIRealDetailActivity.kt", m86454i = {}, m86455l = {227}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nAIRealDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIRealDetailActivity.kt\ncom/tmall/campus/community/portrait/ui/AIRealDetailActivity$startWork$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,526:1\n1#2:527\n*E\n"})
    public static final class C217101 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        public C217101(Continuation<? super C217101> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return AIRealDetailActivity.this.new C217101(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217101) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AIRealDetailActivity aIRealDetailActivity;
            String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strEncryptUserId = DecryptUtil.INSTANCE.encryptUserId(AppInfo.INSTANCE.getUtdid());
                if (strEncryptUserId != null && (str = (aIRealDetailActivity = AIRealDetailActivity.this).taskId) != null) {
                    PostViewModel viewModel = aIRealDetailActivity.getViewModel();
                    this.label = 1;
                    if (viewModel.getAIRealDetail(strEncryptUserId, str, this) == coroutine_suspended) {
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
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217101(null), 2, (Object) null);
    }

    public final void initListener() {
        ViewExtensionsKt.setOnThrottleClickListener(getIvBack(), new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity.initListener.1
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
                AIRealDetailActivity.this.finish();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlSaveAlbum(), new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity.initListener.2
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
                Logger logger = Logger.INSTANCE;
                String block = BlockEnum.SAVE_BUTTON.getBlock();
                AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = AIRealDetailActivity.this.data;
                logger.viewClick("page_AI_photo_detail", block, aIPhotoDetailInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, aIPhotoDetailInfo) : null);
                AIRealDetailActivity.this.checkPermission();
            }
        });
        ViewExtensionsKt.setOnThrottleClickListener(getFlShareCommunity(), new Function0<Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity.initListener.3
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
                Logger logger = Logger.INSTANCE;
                String block = BlockEnum.SHARE_BUTTON.getBlock();
                AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = AIRealDetailActivity.this.data;
                logger.viewClick("page_AI_photo_detail", block, aIPhotoDetailInfo != null ? UTDataUtil.INSTANCE.getArgsData(null, aIPhotoDetailInfo) : null);
                AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo2 = AIRealDetailActivity.this.data;
                if (aIPhotoDetailInfo2 != null) {
                    AIRealDetailActivity.this.shareToCommunity(aIPhotoDetailInfo2);
                }
            }
        });
    }

    public final void setStatusBar() {
        StatusBarUtil.setTranslucentStatus(this);
        StatusBarUtil.INSTANCE.setStatusBarDarkTheme(this, true);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$shareToCommunity$1 */
    /* JADX INFO: compiled from: AIRealDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIRealDetailActivity$shareToCommunity$1", m86453f = "AIRealDetailActivity.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_HTTP_RES_FINSIH_TIME}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217071 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIPhotoDetailResource.AIPhotoDetailInfo $data;
        int label;
        final /* synthetic */ AIRealDetailActivity this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217071(AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo, AIRealDetailActivity aIRealDetailActivity, Continuation<? super C217071> continuation) {
            super(2, continuation);
            this.$data = aIPhotoDetailInfo;
            this.this$0 = aIRealDetailActivity;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C217071(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217071) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    if (this.$data.getGenerateImage() == null) {
                        return Unit.INSTANCE;
                    }
                    this.this$0.createFlPhotoDuplicate(this.$data);
                    FrameLayout flPhotoDuplicate = this.this$0.getFlPhotoDuplicate();
                    final AIRealDetailActivity aIRealDetailActivity = this.this$0;
                    final AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.$data;
                    flPhotoDuplicate.postDelayed(new Runnable() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$shareToCommunity$1$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AIRealDetailActivity.C217071.invokeSuspend$lambda$0(aIRealDetailActivity, aIPhotoDetailInfo);
                        }
                    }, 100L);
                } catch (Exception unused) {
                    MainCoroutineDispatcher main = Dispatchers.getMain();
                    AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                    this.label = 1;
                    if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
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

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(AIRealDetailActivity aIRealDetailActivity, AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo) {
            Bitmap bitmapCreateBitmapWithMark$default = AIRealDetailActivity.createBitmapWithMark$default(aIRealDetailActivity, false, 1, null);
            if (bitmapCreateBitmapWithMark$default != null && aIRealDetailActivity.saveBitmapToFile(bitmapCreateBitmapWithMark$default, aIPhotoDetailInfo.getGenerateImage())) {
                ((Request) ((Request) ((Request) DRouter.build("/publish/post").putExtra("aiPhotoStyleId", aIPhotoDetailInfo.getStyleId())).putExtra("photoPath", AIPhotoDownloadUtils.INSTANCE.getAI_REAL_PATH() + "/merge_" + MD5Utils.INSTANCE.md5(aIPhotoDetailInfo.getGenerateImage()))).putExtra("loginRequired", true)).start(aIRealDetailActivity);
                aIRealDetailActivity.finish();
                return;
            }
            ToastUtils.showToast$default("图片分享失败，请稍后重试！", 0, 2, null);
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$shareToCommunity$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: AIRealDetailActivity.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIRealDetailActivity$shareToCommunity$1$2", m86453f = "AIRealDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            int label;

            public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            @Nullable
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                ToastUtils.showToast$default("图片分享失败，请稍后重试！", 0, 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    public final void shareToCommunity(AIPhotoDetailResource.AIPhotoDetailInfo data) {
        if (this.routeJob != null) {
            return;
        }
        this.routeJob = CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217071(data, this, null), 2, (Object) null);
    }

    public final void checkPermission() {
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(this, this.permission).ordinal()];
        if (i != 1) {
            if (i == 2) {
                showPermissionDialog();
                return;
            } else {
                RTPermissions.requestAlbum(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity.checkPermission.2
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
                            AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = AIRealDetailActivity.this.data;
                            if (aIPhotoDetailInfo != null) {
                                AIRealDetailActivity.this.saveImageWithWatermark(aIPhotoDetailInfo);
                                return;
                            }
                            return;
                        }
                        ToastUtils.showToast$default("权限申请失败", 0, 2, null);
                    }
                });
                return;
            }
        }
        AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo = this.data;
        if (aIPhotoDetailInfo != null) {
            saveImageWithWatermark(aIPhotoDetailInfo);
        }
    }

    public final void showPermissionDialog() {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.album_permission_title), Resource.getString(R$string.album_permission_content), null, null, 12, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity.showPermissionDialog.1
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
                    JumpPathUtils.openSettings(AIRealDetailActivity.this);
                }
            }
        });
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
    }

    public final void saveImageWithWatermark(AIPhotoDetailResource.AIPhotoDetailInfo data) {
        if (this.isProcessing) {
            return;
        }
        this.isProcessing = true;
        CoroutineExtensionsKt.launch$default((AppCompatActivity) this, (CoroutineContext) Dispatchers.getMain(), (CoroutineStart) null, (Function2) new C217051(data, null), 2, (Object) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$saveImageWithWatermark$1 */
    /* JADX INFO: compiled from: AIRealDetailActivity.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.portrait.ui.AIRealDetailActivity$saveImageWithWatermark$1", m86453f = "AIRealDetailActivity.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C217051 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ AIPhotoDetailResource.AIPhotoDetailInfo $data;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C217051(AIPhotoDetailResource.AIPhotoDetailInfo aIPhotoDetailInfo, Continuation<? super C217051> continuation) {
            super(2, continuation);
            this.$data = aIPhotoDetailInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C217051 c217051 = AIRealDetailActivity.this.new C217051(this.$data, continuation);
            c217051.L$0 = obj;
            return c217051;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C217051) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                try {
                    try {
                        AIRealDetailActivity.this.createFlPhotoDuplicate(this.$data);
                        FrameLayout flPhotoDuplicate = AIRealDetailActivity.this.getFlPhotoDuplicate();
                        final AIRealDetailActivity aIRealDetailActivity = AIRealDetailActivity.this;
                        flPhotoDuplicate.postDelayed(new Runnable() { // from class: com.tmall.campus.community.portrait.ui.AIRealDetailActivity$saveImageWithWatermark$1$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() throws FileNotFoundException {
                                AIRealDetailActivity.C217051.invokeSuspend$lambda$2(aIRealDetailActivity, coroutineScope);
                            }
                        }, 100L);
                    } catch (Exception unused) {
                        ToastUtils.showToast$default("保存失败，请稍后重试！", 0, 2, null);
                    }
                    return Unit.INSTANCE;
                } finally {
                    AIRealDetailActivity.this.isProcessing = false;
                }
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$2(AIRealDetailActivity aIRealDetailActivity, CoroutineScope coroutineScope) throws FileNotFoundException {
            Unit unit;
            Bitmap bitmapCreateBitmapWithMark = aIRealDetailActivity.createBitmapWithMark(true);
            if (bitmapCreateBitmapWithMark != null) {
                aIRealDetailActivity.saveBitmapToAlbum(aIRealDetailActivity, bitmapCreateBitmapWithMark);
                ToastUtils.showToast$default("保存成功", 0, 2, null);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                ToastUtils.showToast$default("保存失败，请稍后重试！", 0, 2, null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getImageBitmap(String str, Continuation<? super Bitmap> continuation) {
        C217001 c217001;
        String str2;
        if (continuation instanceof C217001) {
            c217001 = (C217001) continuation;
            int i = c217001.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217001.label = i - Integer.MIN_VALUE;
            } else {
                c217001 = new C217001(continuation);
            }
        }
        Object obj = c217001.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217001.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            StringBuilder sb = new StringBuilder();
            AIPhotoDownloadUtils aIPhotoDownloadUtils = AIPhotoDownloadUtils.INSTANCE;
            sb.append(aIPhotoDownloadUtils.getAI_REAL_PATH());
            sb.append(DXTemplateNamePathUtil.DIR);
            sb.append(MD5Utils.INSTANCE.md5(str));
            String string = sb.toString();
            if (new File(string).exists()) {
                return BitmapFactory.decodeFile(string);
            }
            String ai_real_path = aIPhotoDownloadUtils.getAI_REAL_PATH();
            c217001.L$0 = string;
            c217001.label = 1;
            if (aIPhotoDownloadUtils.downloadImage(str, ai_real_path, c217001) == coroutine_suspended) {
                return coroutine_suspended;
            }
            str2 = string;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) c217001.L$0;
            ResultKt.throwOnFailure(obj);
        }
        return BitmapFactory.decodeFile(str2);
    }

    public final void createFlPhotoDuplicate(AIPhotoDetailResource.AIPhotoDetailInfo data) {
        getFlPhotoDuplicate().removeAllViews();
        ImageView imageView = new ImageView(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        imageView.setScaleType(scaleType);
        ImageView imageView2 = new ImageView(this);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        imageView2.setLayoutParams(layoutParams2);
        imageView2.setScaleType(scaleType);
        getFlPhotoDuplicate().addView(imageView);
        getFlPhotoDuplicate().addView(imageView2);
        handlePhotoView(data, imageView, imageView2);
    }

    public static /* synthetic */ Bitmap createBitmapWithMark$default(AIRealDetailActivity aIRealDetailActivity, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return aIRealDetailActivity.createBitmapWithMark(z);
    }

    public final Bitmap createBitmapWithMark(boolean isWatermark) {
        DeviceUtils deviceUtils = DeviceUtils.INSTANCE;
        int screenWidth = deviceUtils.getScreenWidth();
        float width = screenWidth / getFlPhotoDuplicate().getWidth();
        float height = getFlPhotoDuplicate().getHeight() * width;
        float screenHeight = deviceUtils.getScreenHeight();
        if (height > screenHeight) {
            height = screenHeight;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(screenWidth, (int) height, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        Matrix matrix = new Matrix();
        matrix.preScale(width, width);
        matrix.postTranslate(0.0f, 0.0f);
        canvas.concat(matrix);
        getFlPhotoDuplicate().draw(canvas);
        if (this.isShowWatermark && isWatermark) {
            TextPaint textPaint = new TextPaint(1);
            textPaint.setColor(-1);
            textPaint.setTextSize(28.0f);
            textPaint.setShadowLayer(2.0f, 0.0f, 2.0f, Resource.INSTANCE.getColor(R$color.ai_real_watermark_shadow));
            Intrinsics.checkNotNull(bitmapCreateBitmap);
            drawNikeWatermarks(textPaint, canvas, bitmapCreateBitmap);
            drawCampusWatermarks(textPaint, canvas, bitmapCreateBitmap);
        }
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final boolean saveBitmapToFile(Bitmap bitmap, String url) {
        File file = new File(AIPhotoDownloadUtils.INSTANCE.getAI_REAL_PATH());
        if (!file.exists()) {
            file.mkdirs();
        }
        deleteFile(file);
        try {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(file, "merge_" + MD5Utils.INSTANCE.md5(url)));
                bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                fileOutputStream.flush();
                fileOutputStream.close();
                bitmap.recycle();
                bitmap = 1;
            } catch (IOException e) {
                e.printStackTrace();
                bitmap.recycle();
                bitmap = 0;
            }
            return bitmap;
        } catch (Throwable th) {
            bitmap.recycle();
            throw th;
        }
    }

    public final void deleteFile(File file) {
        try {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                file2.delete();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void drawCampusWatermarks(TextPaint paint, Canvas canvas, Bitmap original) {
        String string = Resource.getString(com.tmall.campus.community.R$string.ai_real_campus_watermark);
        SpannableString spannableString = new SpannableString(' ' + string);
        spannableString.setSpan(new CenterImageSpan(this, R$drawable.ic_ai_real_campus_watermark, 1), 0, 1, 17);
        StaticLayout staticLayout = new StaticLayout(spannableString, paint, original.getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        float fMeasureText = paint.measureText(string);
        canvas.save();
        canvas.translate(((original.getWidth() - fMeasureText) - r9.getDrawable().getIntrinsicWidth()) - DimensionExtensionsKt.getMargin12(), original.getHeight() - DimensionExtensionsKt.getMargin36());
        staticLayout.draw(canvas);
        canvas.restore();
    }

    public final void drawNikeWatermarks(TextPaint paint, Canvas canvas, Bitmap original) {
        String str = DinamicTokenizer.TokenDLR + UserCenter.INSTANCE.getNickName();
        canvas.drawText(str, (original.getWidth() - paint.measureText(str)) - DimensionExtensionsKt.getMargin12(), original.getHeight() - DimensionExtensionsKt.getMargin12(), paint);
    }

    public final void saveBitmapToAlbum(Context context, Bitmap bitmap) throws FileNotFoundException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", "ai_real_image_" + jCurrentTimeMillis + PictureMimeType.PNG);
        contentValues.put("mime_type", "image/png");
        contentValues.put("relative_path", "Pictures");
        contentValues.put("is_pending", (Integer) 1);
        Uri uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        if (uriInsert != null) {
            OutputStream outputStreamOpenOutputStream = context.getContentResolver().openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream != null) {
                try {
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStreamOpenOutputStream);
                    CloseableKt.closeFinally(outputStreamOpenOutputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        CloseableKt.closeFinally(outputStreamOpenOutputStream, th);
                        throw th2;
                    }
                }
            }
            contentValues.clear();
            contentValues.put("is_pending", (Integer) 0);
            context.getContentResolver().update(uriInsert, contentValues, null, null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.routeJob = null;
    }
}
