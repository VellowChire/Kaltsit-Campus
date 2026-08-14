package com.tmall.campus.community.community.p1487ui;

import android.app.Activity;
import android.media.MediaScannerConnection;
import android.os.Environment;
import androidx.fragment.app.FragmentManager;
import com.luck.picture.lib.config.PictureMimeType;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import com.tmall.campus.p1499ui.R$string;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.dialog.NormalConfirmDialog;
import com.tmall.campus.permission.PermissionManager;
import com.tmall.campus.permission.PermissionState;
import com.tmall.campus.permission.RTPermissions;
import com.tmall.campus.route.JumpPathUtils;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p1590io.ByteStreamsKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: ImageDownloader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u000e\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ\u001e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0010H\u0082@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\nH\u0002J\u0018\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\nH\u0002J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\u0010\u0010\u0018\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0002J\b\u0010\u0019\u001a\u00020\bH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, m86443d2 = {"Lcom/tmall/campus/community/community/ui/ImageDownloader;", "", "activity", "Landroid/app/Activity;", "fragmentManager", "Landroidx/fragment/app/FragmentManager;", "(Landroid/app/Activity;Landroidx/fragment/app/FragmentManager;)V", "checkPermission", "", "imagePath", "", "downloadImage", "downloadImageFromUrl", "", XQRichTextView.IMAGE_URL, "targetFile", "Ljava/io/File;", "(Ljava/lang/String;Ljava/io/File;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileNameFromPath", FileProvider.ATTR_PATH, "getUniqueFile", "directory", "fileName", "performDownload", "savePic", "showPermissionDialog", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ImageDownloader {

    @Nullable
    public final Activity activity;

    @Nullable
    public final FragmentManager fragmentManager;

    /* JADX INFO: compiled from: ImageDownloader.kt */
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

    public ImageDownloader(@Nullable Activity activity, @Nullable FragmentManager fragmentManager) {
        this.activity = activity;
        this.fragmentManager = fragmentManager;
    }

    public final void downloadImage(@NotNull String imagePath) {
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        checkPermission(imagePath);
    }

    public final void checkPermission(final String imagePath) {
        Activity activity = this.activity;
        if (activity == null) {
            return;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[RTPermissions.getPermissionState(activity, PermissionManager.INSTANCE.getStoragePermissions()).ordinal()];
        if (i == 1) {
            savePic(imagePath);
        } else if (i == 2) {
            showPermissionDialog();
        } else {
            RTPermissions.requestAlbum(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.community.ui.ImageDownloader.checkPermission.1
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
                        ImageDownloader.this.savePic(imagePath);
                    }
                }
            });
        }
    }

    public final void showPermissionDialog() {
        NormalConfirmDialog normalConfirmDialogNewInstance$default = NormalConfirmDialog.Companion.newInstance$default(NormalConfirmDialog.INSTANCE, Resource.getString(R$string.album_permission_title), Resource.getString(R$string.album_permission_content), null, null, 12, null);
        normalConfirmDialogNewInstance$default.setOnDismissListener(new Function1<Boolean, Unit>() { // from class: com.tmall.campus.community.community.ui.ImageDownloader.showPermissionDialog.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                invoke(bool.booleanValue());
                return Unit.INSTANCE;
            }

            public final void invoke(boolean z) {
                Activity activity;
                if (!z || (activity = ImageDownloader.this.activity) == null) {
                    return;
                }
                JumpPathUtils.openSettings(activity);
            }
        });
        FragmentManager fragmentManager = this.fragmentManager;
        if (fragmentManager != null) {
            normalConfirmDialogNewInstance$default.show(fragmentManager, (String) null);
        }
    }

    public final void savePic(String imagePath) {
        performDownload(imagePath);
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.ImageDownloader$performDownload$1 */
    /* JADX INFO: compiled from: ImageDownloader.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.ImageDownloader$performDownload$1", m86453f = "ImageDownloader.kt", m86454i = {0}, m86455l = {93, 95, 105}, m86456m = "invokeSuspend", m86457n = {"finalFile"}, m86458s = {"L$0"})
    public static final class C216311 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $imagePath;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216311(String str, Continuation<? super C216311> continuation) {
            super(2, continuation);
            this.$imagePath = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return ImageDownloader.this.new C216311(this.$imagePath, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C216311) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            File uniqueFile;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
            } catch (Exception e) {
                e.printStackTrace();
                MainCoroutineDispatcher main = Dispatchers.getMain();
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(null);
                this.L$0 = null;
                this.label = 3;
                if (BuildersKt.withContext(main, anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String fileNameFromPath = ImageDownloader.this.getFileNameFromPath(this.$imagePath);
                File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
                if (!externalStoragePublicDirectory.exists()) {
                    externalStoragePublicDirectory.mkdirs();
                }
                ImageDownloader imageDownloader = ImageDownloader.this;
                Intrinsics.checkNotNull(externalStoragePublicDirectory);
                uniqueFile = imageDownloader.getUniqueFile(externalStoragePublicDirectory, fileNameFromPath);
                ImageDownloader imageDownloader2 = ImageDownloader.this;
                String str = this.$imagePath;
                this.L$0 = uniqueFile;
                this.label = 1;
                obj = imageDownloader2.downloadImageFromUrl(str, uniqueFile, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    if (i != 2 && i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                uniqueFile = (File) this.L$0;
                ResultKt.throwOnFailure(obj);
            }
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            MainCoroutineDispatcher main2 = Dispatchers.getMain();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(zBooleanValue, uniqueFile, null);
            this.L$0 = null;
            this.label = 2;
            if (BuildersKt.withContext(main2, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.ImageDownloader$performDownload$1$1, reason: invalid class name */
        /* JADX INFO: compiled from: ImageDownloader.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.ImageDownloader$performDownload$1$1", m86453f = "ImageDownloader.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ File $finalFile;
            final /* synthetic */ boolean $success;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(boolean z, File file, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$success = z;
                this.$finalFile = file;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass1(this.$success, this.$finalFile, continuation);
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
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                if (this.$success) {
                    MediaScannerConnection.scanFile(AppInfo.getAppContext(), new String[]{this.$finalFile.getAbsolutePath()}, new String[]{"image/jpeg"}, null);
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.community.R$string.save_suc), 0, 2, null);
                } else {
                    ToastUtils.showToast$default(Resource.getString(com.tmall.campus.community.R$string.save_fail), 0, 2, null);
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.ImageDownloader$performDownload$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: ImageDownloader.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.ImageDownloader$performDownload$1$2", m86453f = "ImageDownloader.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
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
                ToastUtils.showToast$default(Resource.getString(com.tmall.campus.community.R$string.save_fail), 0, 2, null);
                return Unit.INSTANCE;
            }
        }
    }

    public final void performDownload(String imagePath) {
        Activity activity = this.activity;
        if (activity != null) {
            CoroutineExtensionsKt.launch$default(activity, (CoroutineContext) null, (CoroutineStart) null, new C216311(imagePath, null), 3, (Object) null);
        }
    }

    public final String getFileNameFromPath(String path) {
        try {
            String path2 = new URL(path).getPath();
            Intrinsics.checkNotNull(path2);
            String strSubstringAfterLast$default = StringsKt__StringsKt.substringAfterLast$default(path2, "/", (String) null, 2, (Object) null);
            if (strSubstringAfterLast$default.length() > 0 && StringsKt__StringsKt.contains$default((CharSequence) strSubstringAfterLast$default, (CharSequence) ".", false, 2, (Object) null)) {
                return strSubstringAfterLast$default;
            }
            return "image_" + System.currentTimeMillis() + PictureMimeType.JPG;
        } catch (Exception unused) {
            return "image_" + System.currentTimeMillis() + PictureMimeType.JPG;
        }
    }

    public final File getUniqueFile(File directory, String fileName) {
        String str;
        File file = new File(directory, fileName);
        String strSubstringBeforeLast$default = StringsKt__StringsKt.substringBeforeLast$default(fileName, ".", (String) null, 2, (Object) null);
        String strSubstringAfterLast = StringsKt__StringsKt.substringAfterLast(fileName, ".", "");
        int i = 1;
        while (file.exists()) {
            if (strSubstringAfterLast.length() > 0) {
                str = strSubstringBeforeLast$default + '_' + i + '.' + strSubstringAfterLast;
            } else {
                str = strSubstringBeforeLast$default + '_' + i;
            }
            i++;
            file = new File(directory, str);
        }
        return file;
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.community.ui.ImageDownloader$downloadImageFromUrl$2 */
    /* JADX INFO: compiled from: ImageDownloader.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.community.ui.ImageDownloader$downloadImageFromUrl$2", m86453f = "ImageDownloader.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C216302 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ String $imageUrl;
        final /* synthetic */ File $targetFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C216302(String str, File file, Continuation<? super C216302> continuation) {
            super(2, continuation);
            this.$imageUrl = str;
            this.$targetFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C216302(this.$imageUrl, this.$targetFile, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C216302) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:49:0x009a  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x00a4  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            HttpURLConnection httpURLConnection;
            FileOutputStream fileOutputStream;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            boolean z = false;
            InputStream inputStream = null;
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.$imageUrl).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.connect();
                } catch (Exception e) {
                    e = e;
                    fileOutputStream = null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = null;
                }
            } catch (Exception e2) {
                e = e2;
                httpURLConnection = null;
                fileOutputStream = null;
            } catch (Throwable th2) {
                th = th2;
                httpURLConnection = null;
                fileOutputStream = null;
            }
            if (httpURLConnection.getResponseCode() != 200) {
                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                httpURLConnection.disconnect();
                return boolBoxBoolean;
            }
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                fileOutputStream = new FileOutputStream(this.$targetFile);
            } catch (Exception e3) {
                fileOutputStream = null;
                inputStream = inputStream2;
                e = e3;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
            try {
                ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                fileOutputStream.close();
                httpURLConnection.disconnect();
                z = true;
            } catch (Exception e4) {
                e = e4;
                inputStream = inputStream2;
                try {
                    e.printStackTrace();
                    if (this.$targetFile.exists()) {
                        this.$targetFile.delete();
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    if (fileOutputStream != null) {
                        fileOutputStream.close();
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th5) {
                th = th5;
                inputStream = inputStream2;
                if (inputStream != null) {
                }
                if (fileOutputStream != null) {
                }
                if (httpURLConnection != null) {
                }
                throw th;
            }
            return Boxing.boxBoolean(z);
        }
    }

    public final Object downloadImageFromUrl(String str, File file, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C216302(str, file, null), continuation);
    }
}
