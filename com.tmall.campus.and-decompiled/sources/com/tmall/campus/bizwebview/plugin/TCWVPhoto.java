package com.tmall.campus.bizwebview.plugin;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import android.util.Log;
import com.ali.user.mobile.login.model.LoginConstant;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.entity.LocalMedia;
import com.taobao.android.dinamicx.widget.DXRecyclerLayout;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.bizwebview.p1486ui.LoadingActivity;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.photoselector.PhotoSelector;
import com.tmall.campus.photoselector.R$string;
import com.tmall.campus.utils.ActivityStack;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ImageUtil;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.video.VideoCompress;
import com.tmall.campus.video.VideoUtil;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: TCWVPhoto.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 ,2\u00020\u0001:\u0001,B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0002J@\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0002\u0010\u0016J&\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0002J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001e\u001a\u00020\u0012H\u0002J(\u0010\u001f\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0002\u0010\"J \u0010#\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0082@¢\u0006\u0002\u0010$J\u000e\u0010%\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!J\u001a\u0010&\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u001a\u0010'\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\u001c\u0010(\u001a\u00020\u000e2\b\u0010\u001a\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002J\"\u0010)\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020!2\u0006\u0010*\u001a\u00020+2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006-"}, m86443d2 = {"Lcom/tmall/campus/bizwebview/plugin/TCWVPhoto;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "compressTask", "Lcom/tmall/campus/video/VideoCompress$VideoCompressTask;", "job", "Lkotlinx/coroutines/Job;", "ossAsyncTask", "Lcom/alibaba/sdk/android/oss/internal/OSSAsyncTask;", "Lcom/alibaba/sdk/android/oss/model/PutObjectResult;", "combineCDNUrl", "", "ossKey", "doUpload", "", "filePath", "videoCoverUrl", "videoDuration", "", "mimeType", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "params", "finishLoading", "getCompressThreshold", "", "getMaxVideoDuration", "handleImages", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "(Landroid/content/Context;Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleVideo", "(Ljava/lang/String;Landroid/taobao/windvane/jsbridge/WVCallBackContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", DXRecyclerLayout.LOAD_MORE_LOADING_STRING, "openCamera", "openGallery", "uploadPhoto", "verifyAndCompressFile", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "Companion", "biz_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nTCWVPhoto.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TCWVPhoto.kt\ncom/tmall/campus/bizwebview/plugin/TCWVPhoto\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,347:1\n1#2:348\n*E\n"})
public final class TCWVPhoto extends WVApiPlugin {

    @Nullable
    public VideoCompress.VideoCompressTask compressTask;

    @Nullable
    public Job job;

    @Nullable
    public OSSAsyncTask<PutObjectResult> ossAsyncTask;

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.TCWVPhoto$doUpload$1 */
    /* JADX INFO: compiled from: TCWVPhoto.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto", m86453f = "TCWVPhoto.kt", m86454i = {0, 0}, m86455l = {300}, m86456m = "doUpload", m86457n = {"this", "callback"}, m86458s = {"L$0", "L$1"})
    public static final class C215461 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C215461(Continuation<? super C215461> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TCWVPhoto.this.doUpload(null, null, null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.TCWVPhoto$handleImages$1 */
    /* JADX INFO: compiled from: TCWVPhoto.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto", m86453f = "TCWVPhoto.kt", m86454i = {0, 0}, m86455l = {235, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE}, m86456m = "handleImages", m86457n = {"this", "callback"}, m86458s = {"L$0", "L$1"})
    public static final class C215481 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C215481(Continuation<? super C215481> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TCWVPhoto.this.handleImages(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.TCWVPhoto$handleVideo$1 */
    /* JADX INFO: compiled from: TCWVPhoto.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto", m86453f = "TCWVPhoto.kt", m86454i = {0, 0, 0, 0}, m86455l = {250, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD}, m86456m = "handleVideo", m86457n = {"this", "filePath", "callback", "coverFilePath"}, m86458s = {"L$0", "L$1", "L$2", "L$3"})
    public static final class C215491 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        public C215491(Continuation<? super C215491> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return TCWVPhoto.this.handleVideo(null, null, this);
        }
    }

    public final int getMaxVideoDuration() {
        return ConfigUtils.readIntConfig("feedback_max_video_duration", 30);
    }

    public final long getCompressThreshold() {
        return ConfigUtils.readLongConfig("compress_video_threshold", 0L);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "uploadPhoto")) {
            uploadPhoto(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    public final void uploadPhoto(String params, WVCallBackContext callback) {
        IWVWebView webview;
        Context context = (callback == null || (webview = callback.getWebview()) == null) ? null : webview.getContext();
        if ((context instanceof Activity ? (Activity) context : null) == null) {
            if (callback != null) {
                WindVaneExtensionsKt.safeError(callback, (String) null);
                return;
            }
            return;
        }
        if (params == null || StringsKt__StringsJVMKt.isBlank(params)) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            return;
        }
        try {
            String string = new JSONObject(params).getString("type");
            if (Intrinsics.areEqual(string, "0")) {
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                openCamera(context2, callback);
            } else if (Intrinsics.areEqual(string, "1")) {
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                openGallery(context3, callback);
            } else {
                WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
            }
        } catch (Exception unused) {
            WindVaneExtensionsKt.safeError$default(callback, "HY_PARAM_ERR", null, null, 6, null);
        }
    }

    public final void openCamera(final Context context, final WVCallBackContext callback) {
        PhotoSelector.INSTANCE.openCamera(context, (32 & 2) != 0 ? 3 : 1, (32 & 4) != 0 ? false : true, (32 & 8) != 0 ? 0 : 0, (32 & 16) != 0 ? 30 : getMaxVideoDuration(), (32 & 32) != 0 ? 314572800L : 0L, new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto$openCamera$selectResultListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
                WVCallBackContext wVCallBackContext = callback;
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", "the user has cancelled the selection", LoginConstant.FETCH_IV_FAIL_CANCEL);
                }
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                Context context2 = context;
                CoroutineExtensionsKt.launch$default(context2, (CoroutineContext) null, (CoroutineStart) null, new TCWVPhoto$openCamera$selectResultListener$1$onResult$1(result, context2, this, callback, null), 3, (Object) null);
            }
        }, (32 & 128) != 0 ? null : new PhotoSelector.OnPermissionResultListener() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto$openCamera$permissionListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnPermissionResultListener
            public void onDenied() {
                WVCallBackContext wVCallBackContext = callback;
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", "permission denied", "PERMISSION_ERROR");
                }
            }
        });
    }

    public final void openGallery(final Context context, final WVCallBackContext callback) {
        PhotoSelector.INSTANCE.openGallery(context, (32 & 2) != 0 ? 3 : 1, true, (32 & 8) != 0 ? 0 : 0, (32 & 16) != 0 ? 30 : getMaxVideoDuration(), (32 & 32) != 0 ? 314572800L : 0L, new PhotoSelector.OnSelectResultListener() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto$openGallery$selectResultListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onResult(@NotNull List<? extends LocalMedia> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.isEmpty()) {
                    String path = result.get(0).getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    Uri uri = Uri.parse(path);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                    this.this$0.loading(context);
                    this.this$0.verifyAndCompressFile(context, uri, callback);
                    return;
                }
                WVCallBackContext wVCallBackContext = callback;
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", Resource.getString(R$string.file_common_error), "FILE_ERROR");
                }
            }

            @Override // com.tmall.campus.photoselector.PhotoSelector.OnSelectResultListener
            public void onCancel() {
                WVCallBackContext wVCallBackContext = callback;
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", "the user has cancelled the selection", LoginConstant.FETCH_IV_FAIL_CANCEL);
                }
            }
        }, (32 & 128) != 0 ? null : new PhotoSelector.OnPermissionResultListener() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto$openGallery$permissionListener$1
            @Override // com.tmall.campus.photoselector.PhotoSelector.OnPermissionResultListener
            public void onDenied() {
                WVCallBackContext wVCallBackContext = callback;
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", "permission denied", "PERMISSION_ERROR");
                }
            }
        });
    }

    public final void loading(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LoadingActivity.INSTANCE.loading(context, new Function0<Unit>() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto.loading.1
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
                VideoCompress.VideoCompressTask videoCompressTask = TCWVPhoto.this.compressTask;
                if (videoCompressTask != null) {
                    videoCompressTask.cancel(true);
                }
                OSSAsyncTask oSSAsyncTask = TCWVPhoto.this.ossAsyncTask;
                if (oSSAsyncTask != null) {
                    oSSAsyncTask.cancel();
                }
                Job job = TCWVPhoto.this.job;
                if (job != null) {
                    Job.DefaultImpls.cancel$default(job, null, 1, null);
                }
            }
        });
    }

    /* JADX INFO: renamed from: com.tmall.campus.bizwebview.plugin.TCWVPhoto$verifyAndCompressFile$1 */
    /* JADX INFO: compiled from: TCWVPhoto.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.bizwebview.plugin.TCWVPhoto$verifyAndCompressFile$1", m86453f = "TCWVPhoto.kt", m86454i = {}, m86455l = {206, 207}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C215531 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;
        final /* synthetic */ TCWVPhoto this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C215531(Context context, Uri uri, TCWVPhoto tCWVPhoto, WVCallBackContext wVCallBackContext, Continuation<? super C215531> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$uri = uri;
            this.this$0 = tCWVPhoto;
            this.$callback = wVCallBackContext;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C215531(this.$context, this.$uri, this.this$0, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C215531) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                FileUtils fileUtils = FileUtils.INSTANCE;
                String mimeType = fileUtils.getMimeType(this.$context, this.$uri);
                String fileFromUri$default = FileUtils.readFileFromUri$default(fileUtils, this.$context, this.$uri, null, null, 12, null);
                if (fileFromUri$default == null || mimeType == null) {
                    this.this$0.finishLoading();
                    WVCallBackContext wVCallBackContext = this.$callback;
                    if (wVCallBackContext != null) {
                        WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", Resource.getString(R$string.file_common_error), "FILE_ERROR");
                    }
                    return Unit.INSTANCE;
                }
                PhotoSelector photoSelector = PhotoSelector.INSTANCE;
                if (photoSelector.isImage(mimeType)) {
                    TCWVPhoto tCWVPhoto = this.this$0;
                    Context context = this.$context;
                    WVCallBackContext wVCallBackContext2 = this.$callback;
                    this.label = 1;
                    if (tCWVPhoto.handleImages(context, fileFromUri$default, wVCallBackContext2, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (photoSelector.isVideo(mimeType)) {
                    TCWVPhoto tCWVPhoto2 = this.this$0;
                    WVCallBackContext wVCallBackContext3 = this.$callback;
                    this.label = 2;
                    if (tCWVPhoto2.handleVideo(fileFromUri$default, wVCallBackContext3, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    this.this$0.finishLoading();
                    WVCallBackContext wVCallBackContext4 = this.$callback;
                    if (wVCallBackContext4 != null) {
                        WindVaneExtensionsKt.safeError$default(wVCallBackContext4, "HY_PARAM_ERR", null, null, 6, null);
                    }
                }
            } else {
                if (i != 1 && i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public final void verifyAndCompressFile(Context context, Uri uri, WVCallBackContext callback) {
        this.job = CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new C215531(context, uri, this, callback, null), 3, (Object) null);
    }

    public final void finishLoading() {
        Activity top2 = ActivityStack.INSTANCE.getTop();
        LoadingActivity loadingActivity = top2 instanceof LoadingActivity ? (LoadingActivity) top2 : null;
        if (loadingActivity != null) {
            loadingActivity.finish();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleImages(Context context, String str, WVCallBackContext wVCallBackContext, Continuation<? super Unit> continuation) {
        C215481 c215481;
        TCWVPhoto tCWVPhoto;
        if (continuation instanceof C215481) {
            c215481 = (C215481) continuation;
            int i = c215481.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215481.label = i - Integer.MIN_VALUE;
            } else {
                c215481 = new C215481(continuation);
            }
        }
        C215481 c2154812 = c215481;
        Object objDoCompressImage = c2154812.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2154812.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDoCompressImage);
            ImageUtil imageUtil = ImageUtil.INSTANCE;
            Pair<Integer, Integer> imageSize = imageUtil.getImageSize(str);
            Integer first = imageSize != null ? imageSize.getFirst() : null;
            Pair<Integer, Integer> imageSize2 = imageUtil.getImageSize(str);
            Integer second = imageSize2 != null ? imageSize2.getSecond() : null;
            if (first == null || second == null) {
                finishLoading();
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", Resource.getString(R$string.file_common_error), "FILE_ERROR");
                }
                return Unit.INSTANCE;
            }
            if (first.intValue() > 30000 || second.intValue() > 30000) {
                finishLoading();
                if (wVCallBackContext != null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", Resource.getString(R$string.image_too_large_error), "FILE_ERROR");
                }
                return Unit.INSTANCE;
            }
            PhotoSelector photoSelector = PhotoSelector.INSTANCE;
            c2154812.L$0 = this;
            c2154812.L$1 = wVCallBackContext;
            c2154812.label = 1;
            objDoCompressImage = photoSelector.doCompressImage(context, str, c2154812);
            if (objDoCompressImage == coroutine_suspended) {
                return coroutine_suspended;
            }
            tCWVPhoto = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objDoCompressImage);
                return Unit.INSTANCE;
            }
            wVCallBackContext = (WVCallBackContext) c2154812.L$1;
            TCWVPhoto tCWVPhoto2 = (TCWVPhoto) c2154812.L$0;
            ResultKt.throwOnFailure(objDoCompressImage);
            tCWVPhoto = tCWVPhoto2;
        }
        String str2 = (String) objDoCompressImage;
        if (str2 == null) {
            tCWVPhoto.finishLoading();
            if (wVCallBackContext != null) {
                WindVaneExtensionsKt.safeError(wVCallBackContext, "HY_FAILED", Resource.getString(R$string.image_compress_error), "FILE_ERROR");
            }
            return Unit.INSTANCE;
        }
        c2154812.L$0 = null;
        c2154812.L$1 = null;
        c2154812.label = 2;
        if (tCWVPhoto.doUpload(str2, null, null, "image", wVCallBackContext, c2154812) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object handleVideo(String str, WVCallBackContext wVCallBackContext, Continuation<? super Unit> continuation) {
        C215491 c215491;
        String absolutePath;
        WVCallBackContext wVCallBackContext2;
        String str2;
        String objectKey;
        TCWVPhoto tCWVPhoto;
        Object objUpload$default;
        TCWVPhoto tCWVPhoto2;
        IWVWebView webview;
        Context context;
        File cacheDir;
        String str3 = str;
        if (continuation instanceof C215491) {
            c215491 = (C215491) continuation;
            int i = c215491.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215491.label = i - Integer.MIN_VALUE;
            } else {
                c215491 = new C215491(continuation);
            }
        }
        Object obj = c215491.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c215491.label;
        String absolutePath2 = null;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Log.d("TCWVPhoto", "handleVideo: start uploadVideo");
            File videoCoverFile = VideoUtil.INSTANCE.getVideoCoverFile(str3);
            absolutePath = videoCoverFile != null ? videoCoverFile.getAbsolutePath() : null;
            if (absolutePath != null) {
                FileUploader fileUploader = FileUploader.INSTANCE;
                c215491.L$0 = this;
                c215491.L$1 = str3;
                wVCallBackContext2 = wVCallBackContext;
                c215491.L$2 = wVCallBackContext2;
                c215491.L$3 = absolutePath;
                c215491.label = 1;
                objUpload$default = FileUploader.upload$default(fileUploader, absolutePath, false, false, null, c215491, 8, null);
                if (objUpload$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                tCWVPhoto2 = this;
            } else {
                wVCallBackContext2 = wVCallBackContext;
                str2 = str3;
                objectKey = null;
                tCWVPhoto = this;
                final String strCombineCDNUrl = objectKey == null ? tCWVPhoto.combineCDNUrl(objectKey) : null;
                final Integer videoDuration = VideoUtil.INSTANCE.getVideoDuration(str2);
                if (FileUtils.INSTANCE.getFileSizeFromPath(str2) <= tCWVPhoto.getCompressThreshold()) {
                    String str4 = "compress_VID_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + PictureMimeType.MP4;
                    if (wVCallBackContext2 != null && (webview = wVCallBackContext2.getWebview()) != null && (context = webview.getContext()) != null && (cacheDir = context.getCacheDir()) != null) {
                        absolutePath2 = cacheDir.getAbsolutePath();
                    }
                    final String str5 = absolutePath2 + File.separator + str4;
                    final WVCallBackContext wVCallBackContext3 = wVCallBackContext2;
                    final TCWVPhoto tCWVPhoto3 = tCWVPhoto;
                    tCWVPhoto.compressTask = VideoCompress.compressVideoLow(str2, str5, new VideoCompress.CompressListener() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto.handleVideo.2
                        @Override // com.tmall.campus.video.VideoCompress.CompressListener
                        public void onStart() {
                            Log.d("TCWVPhoto", "onStart: ");
                        }

                        @Override // com.tmall.campus.video.VideoCompress.CompressListener
                        public void onSuccess() {
                            Log.d("TCWVPhoto", "onSuccess: ");
                            WVCallBackContext wVCallBackContext4 = wVCallBackContext3;
                            if (wVCallBackContext4 != null) {
                                WindVaneExtensionsKt.launch$default(wVCallBackContext4, Dispatchers.getIO(), null, new TCWVPhoto$handleVideo$2$onSuccess$1(tCWVPhoto3, str5, strCombineCDNUrl, videoDuration, wVCallBackContext3, null), 2, null);
                            }
                        }

                        @Override // com.tmall.campus.video.VideoCompress.CompressListener
                        public void onFail() {
                            tCWVPhoto3.finishLoading();
                            WVCallBackContext wVCallBackContext4 = wVCallBackContext3;
                            if (wVCallBackContext4 != null) {
                                WindVaneExtensionsKt.safeError(wVCallBackContext4, "HY_FAILED", Resource.getString(R$string.video_compress_error), "FILE_ERROR");
                            }
                        }

                        @Override // com.tmall.campus.video.VideoCompress.CompressListener
                        public void onProgress(float percent) {
                            Log.d("TCWVPhoto", "压缩: " + percent);
                        }
                    });
                    return Unit.INSTANCE;
                }
                c215491.L$0 = null;
                c215491.L$1 = null;
                c215491.L$2 = null;
                c215491.L$3 = null;
                c215491.label = 2;
                if (tCWVPhoto.doUpload(str2, strCombineCDNUrl, videoDuration, "video", wVCallBackContext2, c215491) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            String str6 = (String) c215491.L$3;
            WVCallBackContext wVCallBackContext4 = (WVCallBackContext) c215491.L$2;
            String str7 = (String) c215491.L$1;
            tCWVPhoto2 = (TCWVPhoto) c215491.L$0;
            ResultKt.throwOnFailure(obj);
            wVCallBackContext2 = wVCallBackContext4;
            objUpload$default = obj;
            absolutePath = str6;
            str3 = str7;
        }
        OssResult ossResult = (OssResult) objUpload$default;
        if (ossResult != null) {
            String objectKey2 = ossResult.getObjectKey();
            if (objectKey2 != null && !StringsKt__StringsJVMKt.isBlank(objectKey2)) {
                objectKey = ossResult.getObjectKey();
                str2 = str3;
                tCWVPhoto = tCWVPhoto2;
                if (objectKey == null) {
                }
                final Integer videoDuration2 = VideoUtil.INSTANCE.getVideoDuration(str2);
                if (FileUtils.INSTANCE.getFileSizeFromPath(str2) <= tCWVPhoto.getCompressThreshold()) {
                }
            } else {
                FileUtils.INSTANCE.delete(absolutePath);
                objectKey = null;
                str2 = str3;
                tCWVPhoto = tCWVPhoto2;
                if (objectKey == null) {
                }
                final Integer videoDuration22 = VideoUtil.INSTANCE.getVideoDuration(str2);
                if (FileUtils.INSTANCE.getFileSizeFromPath(str2) <= tCWVPhoto.getCompressThreshold()) {
                }
            }
        } else {
            objectKey = null;
            str2 = str3;
            tCWVPhoto = tCWVPhoto2;
            if (objectKey == null) {
            }
            final Integer videoDuration222 = VideoUtil.INSTANCE.getVideoDuration(str2);
            if (FileUtils.INSTANCE.getFileSizeFromPath(str2) <= tCWVPhoto.getCompressThreshold()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object doUpload(final String str, final String str2, final Integer num, final String str3, final WVCallBackContext wVCallBackContext, Continuation<? super Unit> continuation) {
        C215461 c215461;
        WVCallBackContext wVCallBackContext2;
        String str4;
        Object objUploadAsync;
        TCWVPhoto tCWVPhoto;
        TCWVPhoto tCWVPhoto2;
        if (continuation instanceof C215461) {
            c215461 = (C215461) continuation;
            int i = c215461.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c215461.label = i - Integer.MIN_VALUE;
            } else {
                c215461 = new C215461(continuation);
            }
        }
        C215461 c2154612 = c215461;
        Object obj = c2154612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2154612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Log.d("TCWVPhoto", "doUpload: " + str + ' ' + str2);
            final JSONObject jSONObject = new JSONObject();
            FileUploader fileUploader = FileUploader.INSTANCE;
            Function1<OssResult, Unit> function1 = new Function1<OssResult, Unit>() { // from class: com.tmall.campus.bizwebview.plugin.TCWVPhoto.doUpload.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(OssResult ossResult) {
                    invoke2(ossResult);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(@NotNull OssResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    String objectKey = it.getObjectKey();
                    if (objectKey != null && !StringsKt__StringsJVMKt.isBlank(objectKey)) {
                        String objectKey2 = it.getObjectKey();
                        if (objectKey2 != null) {
                            JSONObject jSONObject2 = jSONObject;
                            TCWVPhoto tCWVPhoto3 = TCWVPhoto.this;
                            String str5 = str;
                            String str6 = str3;
                            String str7 = str2;
                            Integer num2 = num;
                            jSONObject2.put("url", tCWVPhoto3.combineCDNUrl(objectKey2));
                            jSONObject2.put("ossKey", objectKey2);
                            jSONObject2.put("localPath", str5);
                            jSONObject2.put("mimeType", str6);
                            if (str7 != null) {
                                jSONObject2.put("videoCoverUrl", str7);
                            }
                            if (num2 != null) {
                                jSONObject2.put("videoDuration", num2.intValue() / 1000);
                            }
                        }
                        TCWVPhoto.this.finishLoading();
                        WVCallBackContext wVCallBackContext3 = wVCallBackContext;
                        if (wVCallBackContext3 != null) {
                            WindVaneExtensionsKt.safeSuccess(wVCallBackContext3, jSONObject);
                            return;
                        }
                        return;
                    }
                    Boolean isClientException = it.getIsClientException();
                    if (Intrinsics.areEqual(isClientException, Boolean.TRUE)) {
                        TCWVPhoto.this.finishLoading();
                        WVCallBackContext wVCallBackContext4 = wVCallBackContext;
                        if (wVCallBackContext4 != null) {
                            WindVaneExtensionsKt.safeError(wVCallBackContext4, "HY_FAILED", Resource.getString(com.tmall.campus.bizwebview.R$string.upload_photo_error_client), "CLIENT_ERROR");
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(isClientException, Boolean.FALSE)) {
                        TCWVPhoto.this.finishLoading();
                        WVCallBackContext wVCallBackContext5 = wVCallBackContext;
                        if (wVCallBackContext5 != null) {
                            WindVaneExtensionsKt.safeError(wVCallBackContext5, "HY_FAILED", Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), "SERVER_ERROR");
                            return;
                        }
                        return;
                    }
                    TCWVPhoto.this.finishLoading();
                    WVCallBackContext wVCallBackContext6 = wVCallBackContext;
                    if (wVCallBackContext6 != null) {
                        WindVaneExtensionsKt.safeError(wVCallBackContext6, "HY_FAILED", Resource.getString(com.tmall.campus.p1499ui.R$string.common_server_error_toast), "UNKNOWN_ERROR");
                    }
                }
            };
            c2154612.L$0 = this;
            wVCallBackContext2 = wVCallBackContext;
            c2154612.L$1 = wVCallBackContext2;
            c2154612.L$2 = this;
            c2154612.label = 1;
            str4 = "TCWVPhoto";
            objUploadAsync = fileUploader.uploadAsync(str, (8 & 2) != 0, (8 & 4) != 0, (8 & 8) != 0 ? null : null, function1, c2154612);
            if (objUploadAsync == coroutine_suspended) {
                return coroutine_suspended;
            }
            tCWVPhoto = this;
            tCWVPhoto2 = tCWVPhoto;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            TCWVPhoto tCWVPhoto3 = (TCWVPhoto) c2154612.L$2;
            WVCallBackContext wVCallBackContext3 = (WVCallBackContext) c2154612.L$1;
            TCWVPhoto tCWVPhoto4 = (TCWVPhoto) c2154612.L$0;
            ResultKt.throwOnFailure(obj);
            tCWVPhoto2 = tCWVPhoto4;
            objUploadAsync = obj;
            wVCallBackContext2 = wVCallBackContext3;
            tCWVPhoto = tCWVPhoto3;
            str4 = "TCWVPhoto";
        }
        tCWVPhoto.ossAsyncTask = (OSSAsyncTask) objUploadAsync;
        if (tCWVPhoto2.ossAsyncTask == null) {
            tCWVPhoto2.finishLoading();
            if (wVCallBackContext2 != null) {
                WindVaneExtensionsKt.safeError$default(wVCallBackContext2, "HY_FAILED", Resource.getString(R$string.file_common_error), null, 4, null);
            }
            return Unit.INSTANCE;
        }
        Log.d(str4, "doUpload: upload success");
        return Unit.INSTANCE;
    }

    public final String combineCDNUrl(String ossKey) {
        String string = new Uri.Builder().scheme("https").authority(ConfigUtils.readStringConfig("oss_file_domain_name", "")).path(ossKey).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
