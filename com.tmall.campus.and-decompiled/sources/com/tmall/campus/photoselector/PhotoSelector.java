package com.tmall.campus.photoselector;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.luck.picture.lib.basic.PictureSelectionModel;
import com.luck.picture.lib.basic.PictureSelector;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.engine.CropFileEngine;
import com.luck.picture.lib.entity.LocalMedia;
import com.luck.picture.lib.interfaces.OnPermissionsInterceptListener;
import com.luck.picture.lib.interfaces.OnRequestPermissionListener;
import com.luck.picture.lib.interfaces.OnResultCallbackListener;
import com.meishu.sdk.platform.gdt.GDTConstants;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionScene;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ImageUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import com.tmall.campus.video.VideoCompress;
import com.yalantis.ucrop.UCrop;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import top.zibin.luban.CompressionPredicate;
import top.zibin.luban.Luban;
import top.zibin.luban.OnCompressListener;

/* JADX INFO: compiled from: PhotoSelector.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u0011\n\u0002\b\b\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002QRB\t\b\u0002¢\u0006\u0004\bO\u0010PJM\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J#\u0010\u0013\u001a\u00020\u000e2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014JI\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ,\u0010\"\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u0006H\u0082@¢\u0006\u0004\b\"\u0010#Ju\u0010'\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010$\u001a\u00020\u00062\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00182\n\b\u0002\u0010&\u001a\u0004\u0018\u00010%2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b'\u0010(J[\u0010+\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J]\u0010-\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b-\u0010,JH\u00105\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0003\u001a\u00020.2\u0006\u00100\u001a\u00020/2\u0006\u00101\u001a\u00020/2\b\b\u0002\u00102\u001a\u00020\u00182\b\b\u0002\u00103\u001a\u00020\u00182\b\b\u0002\u00104\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b5\u00106J)\u0010:\u001a\b\u0012\u0004\u0012\u00020\u0018072\u0006\u0010\u001e\u001a\u00020\u001d2\f\u00109\u001a\b\u0012\u0004\u0012\u00020807¢\u0006\u0004\b:\u0010;J@\u0010?\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010<\u001a\u00020\u00182\b\b\u0002\u0010 \u001a\u00020\u00062\b\b\u0002\u0010=\u001a\u00020\u00062\b\b\u0002\u0010>\u001a\u00020\nH\u0086@¢\u0006\u0004\b?\u0010@J4\u0010=\u001a\u0004\u0018\u00010!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u00182\b\b\u0002\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\nH\u0086@¢\u0006\u0004\b=\u0010AJ\"\u0010B\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bB\u0010CJ\"\u0010E\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u001f\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u0018H\u0086@¢\u0006\u0004\bE\u0010FJ\u0017\u0010H\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bH\u0010IJ\u0017\u0010J\u001a\u00020\u00062\b\u0010G\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bJ\u0010IR\u001a\u0010L\u001a\b\u0012\u0004\u0012\u00020\u00180K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010MR\u001a\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00180K8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010M¨\u0006S"}, m86443d2 = {"Lcom/tmall/campus/photoselector/PhotoSelector;", "", "Landroid/app/Activity;", "activity", "", "maxCount", "", "supportVideo", "minVideoDuration", GDTConstants.MAX_VIDEO_DURATION, "", "maxFileSize", "Lcom/tmall/campus/photoselector/PhotoSelector$OnSelectResultListener;", "listener", "", "selectPicsOrVideos", "(Landroid/app/Activity;IZIIJLcom/tmall/campus/photoselector/PhotoSelector$OnSelectResultListener;)V", "Lcom/luck/picture/lib/interfaces/OnRequestPermissionListener;", "call", "interceptCameraPermission", "(Landroid/app/Activity;Lcom/luck/picture/lib/interfaces/OnRequestPermissionListener;)V", "Landroidx/appcompat/app/AppCompatActivity;", "openCameraInternal", "(Landroidx/appcompat/app/AppCompatActivity;IZIIJLcom/tmall/campus/photoselector/PhotoSelector$OnSelectResultListener;)V", "", "title", "content", "showPermissionDialog", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "filePath", "compressImage", "Lcom/tmall/campus/photoselector/MediaFile;", "compressImages", "(Landroid/content/Context;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "needAllPermission", "Lcom/tmall/campus/permission/PermissionScene;", "scene", "openCameraAndGallery", "(Landroid/content/Context;IZIIJZLjava/lang/String;Lcom/tmall/campus/permission/PermissionScene;Lcom/tmall/campus/photoselector/PhotoSelector$OnSelectResultListener;)V", "Lcom/tmall/campus/photoselector/PhotoSelector$OnPermissionResultListener;", "permissionListener", "openGallery", "(Landroid/content/Context;IZIIJLcom/tmall/campus/photoselector/PhotoSelector$OnSelectResultListener;Lcom/tmall/campus/photoselector/PhotoSelector$OnPermissionResultListener;)V", "openCamera", "Landroidx/fragment/app/FragmentActivity;", "", "xRatio", "yRatio", "denyTitle", "denyContent", "requestTip", "cropPic", "(Landroidx/fragment/app/FragmentActivity;FFLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lcom/luck/picture/lib/entity/LocalMedia;", "result", "getRealAbsolutePath", "(Landroid/content/Context;Ljava/util/List;)Ljava/util/List;", "absolutePath", "compressVideo", "videoThresholdSize", "verifyAndCompressFile", "(Landroid/content/Context;Ljava/lang/String;ZZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroid/content/Context;Ljava/lang/String;ZJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "doCompressImage", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dstPath", "doCompressVideo", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "suffix", "isImage", "(Ljava/lang/String;)Z", "isVideo", "", "allPermissions", "[Ljava/lang/String;", "storagePermission", "<init>", "()V", "OnPermissionResultListener", "OnSelectResultListener", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPhotoSelector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoSelector.kt\ncom/tmall/campus/photoselector/PhotoSelector\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,597:1\n314#2,11:598\n314#2,11:617\n314#2,11:628\n1549#3:609\n1620#3,3:610\n1855#3:613\n1856#3:615\n29#4:614\n29#4:616\n*S KotlinDebug\n*F\n+ 1 PhotoSelector.kt\ncom/tmall/campus/photoselector/PhotoSelector\n*L\n305#1:598,11\n505#1:617,11\n532#1:628,11\n367#1:609\n367#1:610,3\n369#1:613\n369#1:615\n370#1:614\n394#1:616\n*E\n"})
public final class PhotoSelector {

    @NotNull
    public static final PhotoSelector INSTANCE = new PhotoSelector();

    @NotNull
    public static final String[] allPermissions = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE", "android.permission.CAMERA"};

    @NotNull
    public static final String[] storagePermission = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    /* JADX INFO: compiled from: PhotoSelector.kt */
    @Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&¨\u0006\u0004"}, m86443d2 = {"Lcom/tmall/campus/photoselector/PhotoSelector$OnPermissionResultListener;", "", "onDenied", "", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnPermissionResultListener {
        void onDenied();
    }

    /* JADX INFO: compiled from: PhotoSelector.kt */
    @Metadata(m86442d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0016\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H&¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/photoselector/PhotoSelector$OnSelectResultListener;", "", "onCancel", "", "onResult", "result", "", "Lcom/luck/picture/lib/entity/LocalMedia;", "campus_photoselector_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface OnSelectResultListener {
        void onCancel();

        void onResult(@NotNull List<? extends LocalMedia> result);
    }

    /* JADX INFO: compiled from: PhotoSelector.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PermissionState.values().length];
            try {
                iArr[PermissionState.DENY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PermissionState.ALLOWED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PermissionState.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.photoselector.PhotoSelector$compressImages$1 */
    /* JADX INFO: compiled from: PhotoSelector.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.photoselector.PhotoSelector", m86453f = "PhotoSelector.kt", m86454i = {}, m86455l = {470}, m86456m = "compressImages", m86457n = {}, m86458s = {})
    public static final class C226011 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C226011(Continuation<? super C226011> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoSelector.this.compressImages(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.photoselector.PhotoSelector$compressVideo$1 */
    /* JADX INFO: compiled from: PhotoSelector.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.photoselector.PhotoSelector", m86453f = "PhotoSelector.kt", m86454i = {}, m86455l = {495}, m86456m = "compressVideo", m86457n = {}, m86458s = {})
    public static final class C226021 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C226021(Continuation<? super C226021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PhotoSelector.this.compressVideo(null, null, false, 0L, this);
        }
    }

    public final void openCameraAndGallery(@NotNull Context context, final int maxCount, final boolean supportVideo, final int minVideoDuration, final int maxVideoDuration, final long maxFileSize, boolean needAllPermission, @Nullable String content, @Nullable PermissionScene scene, @Nullable final OnSelectResultListener listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        final AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            if (listener != null) {
                listener.onCancel();
                return;
            }
            return;
        }
        String string = Resource.getString(needAllPermission ? com.tmall.campus.p1499ui.R$string.camera_and_storage_permission_title : com.tmall.campus.permission.R$string.storage_guide_title);
        String string2 = content == null ? Resource.getString(needAllPermission ? com.tmall.campus.p1499ui.R$string.camera_and_storage_permission_content : com.tmall.campus.p1499ui.R$string.album_permission_content) : content;
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(appCompatActivity, needAllPermission ? allPermissions : storagePermission).ordinal()];
        if (i != 1) {
            if (i == 2) {
                selectPicsOrVideos(appCompatActivity, maxCount, supportVideo, minVideoDuration, maxVideoDuration, maxFileSize, listener);
            } else if (i == 3) {
                RTPermissions.requestPermissions(needAllPermission ? allPermissions : storagePermission, string2, scene, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.photoselector.PhotoSelector.openCameraAndGallery.1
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
                        if (z) {
                            PhotoSelector.INSTANCE.selectPicsOrVideos(appCompatActivity, maxCount, supportVideo, minVideoDuration, maxVideoDuration, maxFileSize, listener);
                        }
                    }
                });
            }
            return;
        }
        showPermissionDialog(appCompatActivity, string, string2);
        if (listener != null) {
            listener.onCancel();
        }
    }

    public final void openGallery(@NotNull Context context, final int maxCount, final boolean supportVideo, final int minVideoDuration, final int maxVideoDuration, final long maxFileSize, @Nullable final OnSelectResultListener listener, @Nullable final OnPermissionResultListener permissionListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        final AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            if (listener != null) {
                listener.onCancel();
                return;
            }
            return;
        }
        PermissionManager permissionManager = PermissionManager.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(appCompatActivity, permissionManager.getStoragePermissions()).ordinal()];
        if (i != 1) {
            if (i == 2) {
                selectPicsOrVideos(appCompatActivity, maxCount, supportVideo, minVideoDuration, maxVideoDuration, maxFileSize, listener);
            } else if (i == 3) {
                RTPermissions.requestPermissions(permissionManager.getStoragePermissions(), Resource.getString(com.tmall.campus.p1499ui.R$string.album_permission_content), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.photoselector.PhotoSelector.openGallery.1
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
                        if (z) {
                            PhotoSelector.INSTANCE.selectPicsOrVideos(appCompatActivity, maxCount, supportVideo, minVideoDuration, maxVideoDuration, maxFileSize, listener);
                            return;
                        }
                        OnSelectResultListener onSelectResultListener = listener;
                        if (onSelectResultListener != null) {
                            onSelectResultListener.onCancel();
                        }
                        OnPermissionResultListener onPermissionResultListener = permissionListener;
                        if (onPermissionResultListener != null) {
                            onPermissionResultListener.onDenied();
                        }
                    }
                });
            }
            return;
        }
        showPermissionDialog(appCompatActivity, Resource.getString(com.tmall.campus.p1499ui.R$string.album_permission_title), Resource.getString(com.tmall.campus.p1499ui.R$string.album_permission_content));
        if (listener != null) {
            listener.onCancel();
        }
        if (permissionListener != null) {
            permissionListener.onDenied();
        }
    }

    public final void openCamera(@NotNull Context context, final int maxCount, final boolean supportVideo, final int minVideoDuration, final int maxVideoDuration, final long maxFileSize, @Nullable final OnSelectResultListener listener, @Nullable final OnPermissionResultListener permissionListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        final AppCompatActivity appCompatActivity = context instanceof AppCompatActivity ? (AppCompatActivity) context : null;
        if (appCompatActivity == null) {
            if (listener != null) {
                listener.onCancel();
                return;
            }
            return;
        }
        PermissionManager permissionManager = PermissionManager.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(appCompatActivity, permissionManager.getCameraPermissions()).ordinal()];
        if (i != 1) {
            if (i == 2) {
                openCameraInternal(appCompatActivity, maxCount, supportVideo, minVideoDuration, maxVideoDuration, maxFileSize, listener);
            } else if (i == 3) {
                RTPermissions.requestPermissions(permissionManager.getCameraPermissions(), Resource.getString(com.tmall.campus.p1499ui.R$string.camera_permission_content), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.photoselector.PhotoSelector.openCamera.1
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
                        if (z) {
                            PhotoSelector.INSTANCE.openCameraInternal(appCompatActivity, maxCount, supportVideo, minVideoDuration, maxVideoDuration, maxFileSize, listener);
                            return;
                        }
                        OnPermissionResultListener onPermissionResultListener = permissionListener;
                        if (onPermissionResultListener != null) {
                            onPermissionResultListener.onDenied();
                        }
                    }
                });
            }
            return;
        }
        showPermissionDialog(appCompatActivity, Resource.getString(com.tmall.campus.p1499ui.R$string.camera_and_storage_permission_title), Resource.getString(com.tmall.campus.p1499ui.R$string.camera_permission_content));
        if (permissionListener != null) {
            permissionListener.onDenied();
        }
    }

    public final void selectPicsOrVideos(Activity activity, int maxCount, boolean supportVideo, int minVideoDuration, int maxVideoDuration, long maxFileSize, final OnSelectResultListener listener) {
        String absolutePath;
        PictureSelectionModel selectMaxFileSize = PictureSelector.create(activity).openGallery(supportVideo ? SelectMimeType.ofAll() : SelectMimeType.ofImage()).setSelectorUIStyle(new DefaultSelectorUIStyle()).setImageEngine(GlideEngine.INSTANCE.createGlideEngine()).setMaxSelectNum(maxCount).setMaxVideoSelectNum(maxCount).isWithSelectVideoImage(true).setSelectMinDurationSecond(minVideoDuration).setSelectMaxDurationSecond(maxVideoDuration).setSelectMaxFileSize(maxFileSize);
        if (Intrinsics.areEqual(Build.MODEL, "GAR-AN00") && Build.VERSION.SDK_INT >= 29) {
            absolutePath = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES).getAbsolutePath();
        } else {
            absolutePath = "";
        }
        selectMaxFileSize.setOutputCameraDir(absolutePath).setPermissionsInterceptListener(new OnPermissionsInterceptListener() { // from class: com.tmall.campus.photoselector.PhotoSelector.selectPicsOrVideos.1
            @Override // com.luck.picture.lib.interfaces.OnPermissionsInterceptListener
            public boolean hasPermissions(@Nullable Fragment fragment, @Nullable String[] permissionArray) {
                return false;
            }

            @Override // com.luck.picture.lib.interfaces.OnPermissionsInterceptListener
            public void requestPermission(@Nullable Fragment fragment, @Nullable String[] permissionArray, @Nullable OnRequestPermissionListener call) {
                if (Intrinsics.areEqual(permissionArray != null ? permissionArray[0] : null, "android.permission.CAMERA")) {
                    PhotoSelector.INSTANCE.interceptCameraPermission(fragment != null ? fragment.getActivity() : null, call);
                }
            }
        }).forResult(new OnResultCallbackListener<LocalMedia>() { // from class: com.tmall.campus.photoselector.PhotoSelector.selectPicsOrVideos.2
            @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
            public void onResult(@Nullable ArrayList<LocalMedia> result) {
                List<? extends LocalMedia> listFilterNotNull;
                OnSelectResultListener onSelectResultListener;
                SelectorTracker.INSTANCE.reportOriginResult(String.valueOf(result));
                if (result == null || (listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(result)) == null || (onSelectResultListener = listener) == null) {
                    return;
                }
                onSelectResultListener.onResult(listFilterNotNull);
            }

            @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
            public void onCancel() {
                OnSelectResultListener onSelectResultListener = listener;
                if (onSelectResultListener != null) {
                    onSelectResultListener.onCancel();
                }
            }
        });
    }

    public final void interceptCameraPermission(Activity activity, final OnRequestPermissionListener call) {
        if (activity == null) {
            return;
        }
        PermissionManager permissionManager = PermissionManager.INSTANCE;
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(activity, permissionManager.getCameraPermissions()).ordinal()];
        if (i == 1) {
            showPermissionDialog(activity, Resource.getString(com.tmall.campus.p1499ui.R$string.camera_and_storage_permission_title), Resource.getString(com.tmall.campus.p1499ui.R$string.camera_permission_content));
            return;
        }
        if (i != 2) {
            if (i != 3) {
                return;
            }
            RTPermissions.requestPermissions(permissionManager.getCameraPermissions(), Resource.getString(com.tmall.campus.p1499ui.R$string.camera_permission_content), new Function1<Boolean, Unit>() { // from class: com.tmall.campus.photoselector.PhotoSelector.interceptCameraPermission.1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    OnRequestPermissionListener onRequestPermissionListener;
                    if (!z || (onRequestPermissionListener = call) == null) {
                        return;
                    }
                    onRequestPermissionListener.onCall(PermissionManager.INSTANCE.getCameraPermissions(), true);
                }
            });
        } else if (call != null) {
            call.onCall(permissionManager.getCameraPermissions(), true);
        }
    }

    public final void openCameraInternal(final AppCompatActivity activity, int maxCount, boolean supportVideo, int minVideoDuration, int maxVideoDuration, long maxFileSize, final OnSelectResultListener listener) {
        PictureSelector.create(activity).openCamera(supportVideo ? SelectMimeType.ofAll() : SelectMimeType.ofImage()).setSelectMaxDurationSecond(maxVideoDuration).setRecordVideoMaxSecond(maxVideoDuration).setSelectMinDurationSecond(minVideoDuration).setMaxVideoSelectNum(maxCount).setSelectMaxFileSize(maxFileSize).forResult(new OnResultCallbackListener<LocalMedia>() { // from class: com.tmall.campus.photoselector.PhotoSelector.openCameraInternal.1
            @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
            public void onResult(@Nullable ArrayList<LocalMedia> result) {
                CoroutineExtensionsKt.launch$default(activity, (CoroutineContext) null, (CoroutineStart) null, (Function2) new PhotoSelector$openCameraInternal$1$onResult$1(result, listener, null), 3, (Object) null);
            }

            @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
            public void onCancel() {
                OnSelectResultListener onSelectResultListener = listener;
                if (onSelectResultListener != null) {
                    onSelectResultListener.onCancel();
                }
            }
        });
    }

    @Nullable
    public final Object cropPic(@NotNull final FragmentActivity fragmentActivity, final float f, final float f2, @NotNull final String str, @NotNull final String str2, @NotNull final String str3, @NotNull Continuation<? super String> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(fragmentActivity, allPermissions).ordinal()];
        if (i == 1) {
            INSTANCE.showPermissionDialog(fragmentActivity, str, str2);
            ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
        } else if (i == 2) {
            PictureSelector.create(fragmentActivity).openGallery(SelectMimeType.ofImage()).setSelectorUIStyle(new DefaultSelectorUIStyle()).setImageEngine(GlideEngine.INSTANCE.createGlideEngine()).setCropEngine(new CropFileEngine() { // from class: com.tmall.campus.photoselector.PhotoSelector$cropPic$2$1
                @Override // com.luck.picture.lib.engine.CropFileEngine
                public final void onStartCrop(Fragment fragment, Uri uri, Uri uri2, ArrayList<String> arrayList, int i2) {
                    UCrop.m86378of(uri, uri2, arrayList).withAspectRatio(f, f2).start(fragmentActivity, fragment, i2);
                }
            }).setMaxSelectNum(1).forResult(new OnResultCallbackListener<LocalMedia>() { // from class: com.tmall.campus.photoselector.PhotoSelector$cropPic$2$2
                @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
                public void onResult(@Nullable ArrayList<LocalMedia> result) {
                    LocalMedia localMedia;
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, (result == null || (localMedia = (LocalMedia) CollectionsKt___CollectionsKt.firstOrNull((List) result)) == null) ? null : localMedia.getCutPath(), null, 2, null);
                }

                @Override // com.luck.picture.lib.interfaces.OnResultCallbackListener
                public void onCancel() {
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                }
            });
        } else if (i == 3) {
            RTPermissions.requestPermissions(allPermissions, str3, new Function1<Boolean, Unit>() { // from class: com.tmall.campus.photoselector.PhotoSelector$cropPic$2$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    invoke(bool.booleanValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(boolean z) {
                    if (!z) {
                        ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
                    }
                    CoroutineExtensionsKt.launch$default(fragmentActivity, Dispatchers.getMain(), (CoroutineStart) null, new C226031(cancellableContinuationImpl, fragmentActivity, f, f2, str, str2, str3, null), 2, (Object) null);
                }

                /* JADX INFO: renamed from: com.tmall.campus.photoselector.PhotoSelector$cropPic$2$3$1 */
                /* JADX INFO: compiled from: PhotoSelector.kt */
                @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
                @DebugMetadata(m86452c = "com.tmall.campus.photoselector.PhotoSelector$cropPic$2$3$1", m86453f = "PhotoSelector.kt", m86454i = {}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SET_CHECK_SILENCE_INTERVAL}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
                public static final class C226031 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ FragmentActivity $activity;
                    final /* synthetic */ String $denyContent;
                    final /* synthetic */ String $denyTitle;
                    final /* synthetic */ CancellableContinuation<String> $it;
                    final /* synthetic */ String $requestTip;
                    final /* synthetic */ float $xRatio;
                    final /* synthetic */ float $yRatio;
                    Object L$0;
                    int label;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C226031(CancellableContinuation<? super String> cancellableContinuation, FragmentActivity fragmentActivity, float f, float f2, String str, String str2, String str3, Continuation<? super C226031> continuation) {
                        super(2, continuation);
                        this.$it = cancellableContinuation;
                        this.$activity = fragmentActivity;
                        this.$xRatio = f;
                        this.$yRatio = f2;
                        this.$denyTitle = str;
                        this.$denyContent = str2;
                        this.$requestTip = str3;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C226031(this.$it, this.$activity, this.$xRatio, this.$yRatio, this.$denyTitle, this.$denyContent, this.$requestTip, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    @Nullable
                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
                    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                        return ((C226031) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        Continuation continuation;
                        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i = this.label;
                        if (i == 0) {
                            ResultKt.throwOnFailure(obj);
                            CancellableContinuation<String> cancellableContinuation = this.$it;
                            PhotoSelector photoSelector = PhotoSelector.INSTANCE;
                            FragmentActivity fragmentActivity = this.$activity;
                            float f = this.$xRatio;
                            float f2 = this.$yRatio;
                            String str = this.$denyTitle;
                            String str2 = this.$denyContent;
                            String str3 = this.$requestTip;
                            this.L$0 = cancellableContinuation;
                            this.label = 1;
                            Object objCropPic = photoSelector.cropPic(fragmentActivity, f, f2, str, str2, str3, this);
                            if (objCropPic == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            continuation = cancellableContinuation;
                            obj = objCropPic;
                        } else {
                            if (i != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            continuation = (Continuation) this.L$0;
                            ResultKt.throwOnFailure(obj);
                        }
                        ContinuationExtensionsKt.safeResume$default(continuation, obj, null, 2, null);
                        return Unit.INSTANCE;
                    }
                }
            });
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object doCompressImage(@NotNull Context context, @NotNull String str, @NotNull Continuation<? super String> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        Luban.with(context).load(str).ignoreBy(100).filter(new CompressionPredicate() { // from class: com.tmall.campus.photoselector.PhotoSelector$doCompressImage$2$1
            @Override // top.zibin.luban.CompressionPredicate
            public boolean apply(@Nullable String path) {
                if (!PictureMimeType.isUrlHasImage(path) || PictureMimeType.isHasHttp(path)) {
                    return !PictureMimeType.isUrlHasGif(path);
                }
                return true;
            }
        }).setCompressListener(new OnCompressListener() { // from class: com.tmall.campus.photoselector.PhotoSelector$doCompressImage$2$2
            @Override // top.zibin.luban.OnCompressListener
            public void onStart() {
            }

            @Override // top.zibin.luban.OnCompressListener
            public void onSuccess(@Nullable File compressFile) {
                if ((compressFile != null ? compressFile.getAbsolutePath() : null) == null) {
                    return;
                }
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, compressFile.getAbsolutePath(), null, 2, null);
            }

            @Override // top.zibin.luban.OnCompressListener
            public void onError(@Nullable Throwable throwable) {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        }).launch();
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    @Nullable
    public final Object doCompressVideo(@NotNull String str, @NotNull final String str2, @NotNull Continuation<? super String> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        VideoCompress.compressVideoLow(str, str2, new VideoCompress.CompressListener() { // from class: com.tmall.campus.photoselector.PhotoSelector$doCompressVideo$2$1
            @Override // com.tmall.campus.video.VideoCompress.CompressListener
            public void onProgress(float percent) {
            }

            @Override // com.tmall.campus.video.VideoCompress.CompressListener
            public void onStart() {
            }

            @Override // com.tmall.campus.video.VideoCompress.CompressListener
            public void onSuccess() {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, str2, null, 2, null);
            }

            @Override // com.tmall.campus.video.VideoCompress.CompressListener
            public void onFail() {
                ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, null, null, 2, null);
            }
        });
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }

    public final void showPermissionDialog(final Activity activity, String title, String content) {
        if (activity instanceof FragmentActivity) {
            NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, title, content, null, null, 12, null);
            normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.photoselector.PhotoSelector.showPermissionDialog.1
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
                    if (z) {
                        JumpPathUtils.openSettings(activity);
                    }
                }
            });
            FragmentManager supportFragmentManager = ((FragmentActivity) activity).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            normalConfirmDialogNewInstance$default.show(supportFragmentManager, (String) null);
        }
    }

    @NotNull
    public final List<String> getRealAbsolutePath(@NotNull Context context, @NotNull List<? extends LocalMedia> result) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(result, "result");
        SelectorTracker.INSTANCE.reportTransformedResult(result.toString());
        ArrayList arrayList = new ArrayList();
        List<? extends LocalMedia> list = result;
        ArrayList<String> arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(((LocalMedia) it.next()).getPath());
        }
        if (Build.VERSION.SDK_INT < 29) {
            arrayList.addAll(arrayList2);
        } else {
            for (String str : arrayList2) {
                FileUtils fileUtils = FileUtils.INSTANCE;
                Intrinsics.checkNotNull(str);
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                String fileFromUri$default = FileUtils.readFileFromUri$default(fileUtils, context, uri, null, null, 12, null);
                if (fileFromUri$default != null) {
                    arrayList.add(fileFromUri$default);
                }
            }
        }
        return arrayList;
    }

    @Nullable
    public final Object verifyAndCompressFile(@NotNull Context context, @NotNull String str, boolean z, boolean z2, long j, @NotNull Continuation<? super MediaFile> continuation) {
        String fileExtensionFromPath = FileUtils.INSTANCE.getFileExtensionFromPath(str);
        if (fileExtensionFromPath == null) {
            ToastUtils.showToast$default(Resource.getString(R$string.file_common_error), 0, 2, null);
            return null;
        }
        if (isImage(fileExtensionFromPath)) {
            return compressImages(context, str, z, continuation);
        }
        if (isVideo(fileExtensionFromPath)) {
            return compressVideo(context, str, z2, j, continuation);
        }
        ToastUtils.showToast$default(Resource.getString(R$string.file_wrong_format), 0, 2, null);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object compressImages(Context context, String str, boolean z, Continuation<? super MediaFile> continuation) {
        C226011 c226011;
        if (continuation instanceof C226011) {
            c226011 = (C226011) continuation;
            int i = c226011.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c226011.label = i - Integer.MIN_VALUE;
            } else {
                c226011 = new C226011(continuation);
            }
        }
        Object objDoCompressImage = c226011.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c226011.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDoCompressImage);
            ImageUtil imageUtil = ImageUtil.INSTANCE;
            Pair<Integer, Integer> imageSize = imageUtil.getImageSize(str);
            Integer first = imageSize != null ? imageSize.getFirst() : null;
            Pair<Integer, Integer> imageSize2 = imageUtil.getImageSize(str);
            Integer second = imageSize2 != null ? imageSize2.getSecond() : null;
            if (first == null || second == null) {
                ToastUtils.showToast$default(Resource.getString(R$string.file_common_error), 0, 2, null);
                return null;
            }
            if (first.intValue() > 30000 || second.intValue() > 30000) {
                ToastUtils.showToast$default(Resource.getString(R$string.image_too_large_error), 0, 2, null);
                return null;
            }
            if (z) {
                c226011.label = 1;
                objDoCompressImage = doCompressImage(context, str, c226011);
                if (objDoCompressImage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return new MediaFile(str, "image", 0, 4, null);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDoCompressImage);
        }
        String str2 = (String) objDoCompressImage;
        if (str2 == null) {
            ToastUtils.showToast$default(Resource.getString(R$string.image_compress_error), 0, 2, null);
            return null;
        }
        return new MediaFile(str2, "image", 0, 4, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object compressVideo(@NotNull Context context, @NotNull String str, boolean z, long j, @NotNull Continuation<? super MediaFile> continuation) {
        C226021 c226021;
        if (continuation instanceof C226021) {
            c226021 = (C226021) continuation;
            int i = c226021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c226021.label = i - Integer.MIN_VALUE;
            } else {
                c226021 = new C226021(continuation);
            }
        }
        Object objDoCompressVideo = c226021.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c226021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objDoCompressVideo);
            if (z && FileUtils.INSTANCE.getFileSizeFromPath(str) > j) {
                String str2 = "compress_VID_" + new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date()) + PictureMimeType.MP4;
                File cacheDir = context.getCacheDir();
                String str3 = (cacheDir != null ? cacheDir.getAbsolutePath() : null) + File.separator + str2;
                c226021.label = 1;
                objDoCompressVideo = doCompressVideo(str, str3, c226021);
                if (objDoCompressVideo == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                MediaFile mediaFile = new MediaFile(str, "video", 0, 4, null);
                return mediaFile;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objDoCompressVideo);
        }
        return new MediaFile((String) objDoCompressVideo, "video", 0, 4, null);
    }

    public final boolean isImage(@Nullable String suffix) {
        String lowerCase;
        try {
            List array = JSON.parseArray(ConfigUtils.readStringConfig("image_suffix_list", ""), String.class);
            if (suffix != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = suffix.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (array.contains(lowerCase)) {
                return true;
            }
            SelectorTracker.INSTANCE.reportMissingSuffix("image: " + suffix);
            return false;
        } catch (Exception e) {
            SelectorTracker.INSTANCE.reportMissingSuffix(String.valueOf(suffix), String.valueOf(e.getMessage()));
            return false;
        }
    }

    public final boolean isVideo(@Nullable String suffix) {
        String lowerCase;
        try {
            List array = JSON.parseArray(ConfigUtils.readStringConfig("video_suffix_list", ""), String.class);
            if (suffix != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = suffix.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            if (array.contains(lowerCase)) {
                return true;
            }
            SelectorTracker.INSTANCE.reportMissingSuffix("video: " + suffix);
            return false;
        } catch (Exception e) {
            SelectorTracker.INSTANCE.reportMissingSuffix(String.valueOf(suffix), String.valueOf(e.getMessage()));
            return false;
        }
    }
}
