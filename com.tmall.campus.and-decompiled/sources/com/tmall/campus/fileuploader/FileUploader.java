package com.tmall.campus.fileuploader;

import com.alibaba.fastjson.JSON;
import com.alibaba.sdk.android.oss.ClientConfiguration;
import com.alibaba.sdk.android.oss.ClientException;
import com.alibaba.sdk.android.oss.OSSClient;
import com.alibaba.sdk.android.oss.ServiceException;
import com.alibaba.sdk.android.oss.callback.OSSCompletedCallback;
import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.common.OSSLog;
import com.alibaba.sdk.android.oss.common.auth.OSSStsTokenCredentialProvider;
import com.alibaba.sdk.android.oss.internal.OSSAsyncTask;
import com.alibaba.sdk.android.oss.model.PutObjectRequest;
import com.alibaba.sdk.android.oss.model.PutObjectResult;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import com.tmall.campus.apicenter.APICall;
import com.tmall.campus.apicenter.APICenter;
import com.tmall.campus.apicenter.APIResponse;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ImageUtil;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.utils.UUIDGenerator;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;
import top.zibin.luban.Luban;

/* JADX INFO: compiled from: FileUploader.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b5\u00106J\u0015\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J:\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0086@¢\u0006\u0004\b\f\u0010\rJT\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J7\u0010\u0019\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u00022\b\u0010\u0017\u001a\u0004\u0018\u00010\u00022\b\u0010\u0018\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0011\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001f\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u0002H\u0002¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0007H\u0002¢\u0006\u0004\b!\u0010\"JE\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00112\u0006\u0010#\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u00022\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b$\u0010%J+\u0010&\u001a\u0004\u0018\u00010\u000b2\u0006\u0010#\u001a\u00020\u00022\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0006\u001a\u00020\u0002H\u0002¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\u00072\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00022\u0006\u0010\u001e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b,\u0010\u0005R\u0014\u0010.\u001a\u00020-8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00101\u001a\u0002008\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00103\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00067"}, m86443d2 = {"Lcom/tmall/campus/fileuploader/FileUploader;", "", "", "objectKey", "getObjectUrl", "(Ljava/lang/String;)Ljava/lang/String;", "uploadFilePath", "", "isCompression", "needCheckSize", "ossDir", "Lcom/tmall/campus/fileuploader/OssResult;", "upload", "(Ljava/lang/String;ZZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function1;", "", "callback", "Lcom/alibaba/sdk/android/oss/internal/OSSAsyncTask;", "Lcom/alibaba/sdk/android/oss/model/PutObjectResult;", "uploadAsync", "(Ljava/lang/String;ZZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "accessKeyId", "secretKeyId", "securityToken", "dir", "initOssClient", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/tmall/campus/fileuploader/STSTokenInfo;", "getOSSToken", "()Lcom/tmall/campus/fileuploader/STSTokenInfo;", FileProvider.ATTR_PATH, "generateObjectKey", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "ensureOssClientInited", "()Z", "compressFilePath", "onUploadByAsync", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Lcom/alibaba/sdk/android/oss/internal/OSSAsyncTask;", "onUpload", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tmall/campus/fileuploader/OssResult;", "Lcom/alibaba/sdk/android/oss/ServiceException;", "serviceException", "isTokenInvalid", "(Lcom/alibaba/sdk/android/oss/ServiceException;)Z", "getFileExtension", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isInited", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Lcom/alibaba/sdk/android/oss/OSSClient;", "ossClient", "Lcom/alibaba/sdk/android/oss/OSSClient;", "currentDir", "Ljava/lang/String;", "<init>", "()V", "campus_fileuploader_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class FileUploader {

    @Nullable
    public static volatile String currentDir;
    public static OSSClient ossClient;

    @NotNull
    public static final FileUploader INSTANCE = new FileUploader();

    @NotNull
    public static final AtomicBoolean isInited = new AtomicBoolean(false);

    @NotNull
    public final String getObjectUrl(@NotNull String objectKey) {
        Intrinsics.checkNotNullParameter(objectKey, "objectKey");
        return "https://campus-content-prod.oss-cn-hangzhou.aliyuncs.com/" + objectKey;
    }

    public final void initOssClient(String accessKeyId, String secretKeyId, String securityToken, String dir) {
        currentDir = dir;
        ClientConfiguration clientConfiguration = new ClientConfiguration();
        clientConfiguration.setConnectionTimeout(15000);
        clientConfiguration.setSocketTimeout(15000);
        clientConfiguration.setMaxConcurrentRequest(5);
        clientConfiguration.setMaxErrorRetry(2);
        OSSLog.enableLog();
        ossClient = new OSSClient(AppInfo.getAppContext(), "http://oss-cn-hangzhou.aliyuncs.com", new OSSStsTokenCredentialProvider(accessKeyId, secretKeyId, securityToken), clientConfiguration);
    }

    public final STSTokenInfo getOSSToken() {
        APIResponse<STSTokenInfo> aPIResponseExecute;
        try {
            APICall<STSTokenInfo> token = ((TokenService) APICenter.get().create(TokenService.class)).getToken();
            if (token == null || (aPIResponseExecute = token.execute()) == null) {
                return null;
            }
            return aPIResponseExecute.body();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final String generateObjectKey(String path, String ossDir) {
        if (ossDir != null && ossDir.length() != 0) {
            if (StringsKt__StringsJVMKt.endsWith$default(ossDir, "/", false, 2, null)) {
                StringBuilder sb = new StringBuilder();
                sb.append(ossDir);
                UUIDGenerator uUIDGenerator = UUIDGenerator.INSTANCE;
                sb.append(uUIDGenerator.newOne());
                sb.append(DXTemplateNamePathUtil.DIR);
                sb.append(uUIDGenerator.newOne());
                sb.append('.');
                sb.append(getFileExtension(path));
                return sb.toString();
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(ossDir);
            sb2.append(DXTemplateNamePathUtil.DIR);
            UUIDGenerator uUIDGenerator2 = UUIDGenerator.INSTANCE;
            sb2.append(uUIDGenerator2.newOne());
            sb2.append(DXTemplateNamePathUtil.DIR);
            sb2.append(uUIDGenerator2.newOne());
            sb2.append('.');
            sb2.append(getFileExtension(path));
            return sb2.toString();
        }
        String str = currentDir;
        if (str != null && str.length() != 0) {
            String str2 = currentDir;
            if (str2 != null && StringsKt__StringsJVMKt.endsWith$default(str2, "/", false, 2, null)) {
                return currentDir + UUIDGenerator.INSTANCE.newOne() + '.' + getFileExtension(path);
            }
            return currentDir + DXTemplateNamePathUtil.DIR + UUIDGenerator.INSTANCE.newOne() + '.' + getFileExtension(path);
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append("user/post/");
        UUIDGenerator uUIDGenerator3 = UUIDGenerator.INSTANCE;
        sb3.append(uUIDGenerator3.newOne());
        sb3.append(DXTemplateNamePathUtil.DIR);
        sb3.append(uUIDGenerator3.newOne());
        sb3.append('.');
        sb3.append(getFileExtension(path));
        return sb3.toString();
    }

    public final synchronized boolean ensureOssClientInited() {
        AtomicBoolean atomicBoolean = isInited;
        if (atomicBoolean.compareAndSet(false, true)) {
            STSTokenInfo oSSToken = getOSSToken();
            if (oSSToken == null) {
                atomicBoolean.set(false);
                return false;
            }
            initOssClient(oSSToken.getStsAccessKeyId(), oSSToken.getStsAccessKeySecret(), oSSToken.getSecurityToken(), oSSToken.getDir());
        }
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.fileuploader.FileUploader$upload$2 */
    /* JADX INFO: compiled from: FileUploader.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/tmall/campus/fileuploader/OssResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.fileuploader.FileUploader$upload$2", m86453f = "FileUploader.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222222 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OssResult>, Object> {
        final /* synthetic */ boolean $isCompression;
        final /* synthetic */ boolean $needCheckSize;
        final /* synthetic */ String $ossDir;
        final /* synthetic */ String $uploadFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C222222(boolean z, String str, boolean z2, String str2, Continuation<? super C222222> continuation) {
            super(2, continuation);
            this.$needCheckSize = z;
            this.$uploadFilePath = str;
            this.$isCompression = z2;
            this.$ossDir = str2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222222(this.$needCheckSize, this.$uploadFilePath, this.$isCompression, this.$ossDir, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super OssResult> continuation) {
            return ((C222222) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$needCheckSize) {
                Pair<Integer, Integer> imageSize = ImageUtil.INSTANCE.getImageSize(this.$uploadFilePath);
                if (imageSize == null) {
                    return null;
                }
                int iIntValue = imageSize.component1().intValue();
                int iIntValue2 = imageSize.component2().intValue();
                Logger.d$default(Logger.INSTANCE, "FileUploader", this.$uploadFilePath + " size: " + iIntValue + 'X' + iIntValue2, null, 4, null);
                if (iIntValue > 30000 || iIntValue2 > 30000) {
                    String string = AppInfo.getAppContext().getString(R$string.image_over_max_size);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ToastUtils.showToast$default(string, 0, 2, null);
                    OssTracker ossTracker = OssTracker.INSTANCE;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iIntValue);
                    sb.append('X');
                    sb.append(iIntValue2);
                    ossTracker.fail("image over max size", sb.toString());
                    return null;
                }
            }
            String path = (this.$isCompression ? Luban.with(AppInfo.getAppContext()).load(this.$uploadFilePath).get(this.$uploadFilePath) : new File(this.$uploadFilePath)).getPath();
            FileUploader fileUploader = FileUploader.INSTANCE;
            Intrinsics.checkNotNull(path);
            return fileUploader.onUpload(path, this.$ossDir, path);
        }
    }

    public static /* synthetic */ Object upload$default(FileUploader fileUploader, String str, boolean z, boolean z2, String str2, Continuation continuation, int i, Object obj) {
        boolean z3 = (i & 2) != 0 ? true : z;
        boolean z4 = (i & 4) != 0 ? true : z2;
        if ((i & 8) != 0) {
            str2 = null;
        }
        return fileUploader.upload(str, z3, z4, str2, continuation);
    }

    @Nullable
    public final Object upload(@NotNull String str, boolean z, boolean z2, @Nullable String str2, @NotNull Continuation<? super OssResult> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C222222(z2, str, z, str2, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.fileuploader.FileUploader$uploadAsync$2 */
    /* JADX INFO: compiled from: FileUploader.kt */
    @Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Lcom/alibaba/sdk/android/oss/internal/OSSAsyncTask;", "Lcom/alibaba/sdk/android/oss/model/PutObjectResult;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.fileuploader.FileUploader$uploadAsync$2", m86453f = "FileUploader.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C222232 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super OSSAsyncTask<PutObjectResult>>, Object> {
        final /* synthetic */ Function1<OssResult, Unit> $callback;
        final /* synthetic */ boolean $isCompression;
        final /* synthetic */ boolean $needCheckSize;
        final /* synthetic */ String $ossDir;
        final /* synthetic */ String $uploadFilePath;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C222232(boolean z, String str, boolean z2, String str2, Function1<? super OssResult, Unit> function1, Continuation<? super C222232> continuation) {
            super(2, continuation);
            this.$needCheckSize = z;
            this.$uploadFilePath = str;
            this.$isCompression = z2;
            this.$ossDir = str2;
            this.$callback = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C222232(this.$needCheckSize, this.$uploadFilePath, this.$isCompression, this.$ossDir, this.$callback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super OSSAsyncTask<PutObjectResult>> continuation) {
            return ((C222232) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$needCheckSize) {
                Pair<Integer, Integer> imageSize = ImageUtil.INSTANCE.getImageSize(this.$uploadFilePath);
                if (imageSize == null) {
                    return null;
                }
                int iIntValue = imageSize.component1().intValue();
                int iIntValue2 = imageSize.component2().intValue();
                Logger.d$default(Logger.INSTANCE, "FileUploader", this.$uploadFilePath + " size: " + iIntValue + 'X' + iIntValue2, null, 4, null);
                if (iIntValue > 30000 || iIntValue2 > 30000) {
                    String string = AppInfo.getAppContext().getString(R$string.image_over_max_size);
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    ToastUtils.showToast$default(string, 0, 2, null);
                    OssTracker ossTracker = OssTracker.INSTANCE;
                    StringBuilder sb = new StringBuilder();
                    sb.append(iIntValue);
                    sb.append('X');
                    sb.append(iIntValue2);
                    ossTracker.fail("image over max size", sb.toString());
                    return null;
                }
            }
            String path = (this.$isCompression ? Luban.with(AppInfo.getAppContext()).load(this.$uploadFilePath).get(this.$uploadFilePath) : new File(this.$uploadFilePath)).getPath();
            FileUploader fileUploader = FileUploader.INSTANCE;
            Intrinsics.checkNotNull(path);
            return fileUploader.onUploadByAsync(path, this.$ossDir, this.$uploadFilePath, this.$callback);
        }
    }

    @Nullable
    public final Object uploadAsync(@NotNull String str, boolean z, boolean z2, @Nullable String str2, @NotNull Function1<? super OssResult, Unit> function1, @NotNull Continuation<? super OSSAsyncTask<PutObjectResult>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C222232(z2, str, z, str2, function1, null), continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.String] */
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
    public final OSSAsyncTask<PutObjectResult> onUploadByAsync(final String compressFilePath, final String ossDir, final String uploadFilePath, final Function1<? super OssResult, Unit> callback) {
        OSSClient oSSClient;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        try {
            if (!ensureOssClientInited()) {
                return null;
            }
            ?? GenerateObjectKey = generateObjectKey(compressFilePath, ossDir);
            objectRef.element = GenerateObjectKey;
            PutObjectRequest putObjectRequest = new PutObjectRequest("campus-content-prod", GenerateObjectKey, compressFilePath);
            putObjectRequest.setProgressCallback(new OSSProgressCallback<PutObjectRequest>() { // from class: com.tmall.campus.fileuploader.FileUploader.onUploadByAsync.1
                @Override // com.alibaba.sdk.android.oss.callback.OSSProgressCallback
                public void onProgress(@NotNull PutObjectRequest request, long currentSize, long totalSize) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Logger.d$default(Logger.INSTANCE, "FileUploader", "上传: " + currentSize + " / " + totalSize, null, 4, null);
                }
            });
            OSSClient oSSClient2 = ossClient;
            if (oSSClient2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ossClient");
                oSSClient = null;
            } else {
                oSSClient = oSSClient2;
            }
            return oSSClient.asyncPutObject(putObjectRequest, new OSSCompletedCallback<PutObjectRequest, PutObjectResult>() { // from class: com.tmall.campus.fileuploader.FileUploader$onUploadByAsync$uploadTask$1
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
                @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
                public void onSuccess(@NotNull PutObjectRequest request, @NotNull PutObjectResult result) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    Intrinsics.checkNotNullParameter(result, "result");
                    int statusCode = result.getStatusCode();
                    if (statusCode == 200) {
                        OssTracker.INSTANCE.success(objectRef.element);
                        callback.invoke(new OssResult(objectRef.element, null, null));
                        return;
                    }
                    OssTracker.INSTANCE.fail("cause by: " + statusCode, uploadFilePath, objectRef.element);
                    callback.invoke(new OssResult(objectRef.element, null, null));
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
                @Override // com.alibaba.sdk.android.oss.callback.OSSCompletedCallback
                public void onFailure(@NotNull PutObjectRequest request, @Nullable ClientException clientException, @Nullable ServiceException serviceException) {
                    Intrinsics.checkNotNullParameter(request, "request");
                    if (clientException != null) {
                        clientException.printStackTrace();
                        OssTracker.INSTANCE.fail(String.valueOf(clientException.getMessage()), uploadFilePath, objectRef.element);
                        callback.invoke(new OssResult(null, Boolean.FALSE, clientException.getMessage()));
                    } else {
                        if (serviceException != null) {
                            serviceException.printStackTrace();
                            OssTracker ossTracker = OssTracker.INSTANCE;
                            String jSONString = JSON.toJSONString(serviceException);
                            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                            ossTracker.fail(jSONString, uploadFilePath, objectRef.element);
                            FileUploader fileUploader = FileUploader.INSTANCE;
                            if (fileUploader.isTokenInvalid(serviceException)) {
                                FileUploader.isInited.compareAndSet(true, false);
                                fileUploader.onUploadByAsync(compressFilePath, ossDir, uploadFilePath, callback);
                                return;
                            } else {
                                callback.invoke(new OssResult(null, Boolean.FALSE, serviceException.getMessage()));
                                return;
                            }
                        }
                        callback.invoke(new OssResult(null, Boolean.FALSE, null));
                    }
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
            OssTracker.INSTANCE.fail(String.valueOf(e.getMessage()), uploadFilePath, objectRef.element);
            callback.invoke(new OssResult(null, Boolean.FALSE, e.getMessage()));
            return null;
        }
    }

    public final OssResult onUpload(String compressFilePath, String ossDir, String uploadFilePath) {
        try {
            if (!ensureOssClientInited()) {
                return null;
            }
            String strGenerateObjectKey = generateObjectKey(compressFilePath, ossDir);
            PutObjectRequest putObjectRequest = new PutObjectRequest("campus-content-prod", strGenerateObjectKey, compressFilePath);
            OSSClient oSSClient = ossClient;
            if (oSSClient == null) {
                Intrinsics.throwUninitializedPropertyAccessException("ossClient");
                oSSClient = null;
            }
            int statusCode = oSSClient.putObject(putObjectRequest).getStatusCode();
            if (statusCode == 200) {
                OssTracker.INSTANCE.success(strGenerateObjectKey);
                return new OssResult(strGenerateObjectKey, null, null);
            }
            OssTracker.INSTANCE.fail("cause by: " + statusCode, uploadFilePath, strGenerateObjectKey);
            return new OssResult(strGenerateObjectKey, null, null);
        } catch (ClientException e) {
            e.printStackTrace();
            OssTracker.INSTANCE.fail(String.valueOf(e.getMessage()), uploadFilePath, "");
            return new OssResult(null, Boolean.TRUE, e.getMessage());
        } catch (ServiceException e2) {
            e2.printStackTrace();
            OssTracker ossTracker = OssTracker.INSTANCE;
            String jSONString = JSON.toJSONString(e2);
            Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
            ossTracker.fail(jSONString, uploadFilePath, "");
            if (isTokenInvalid(e2)) {
                isInited.compareAndSet(true, false);
                return onUpload(compressFilePath, ossDir, uploadFilePath);
            }
            return new OssResult(null, Boolean.FALSE, e2.getMessage());
        } catch (Exception e3) {
            e3.printStackTrace();
            OssTracker.INSTANCE.fail(String.valueOf(e3.getMessage()), uploadFilePath, "");
            return new OssResult(null, Boolean.FALSE, e3.getMessage());
        }
    }

    public final boolean isTokenInvalid(ServiceException serviceException) {
        return Intrinsics.areEqual("InvalidAccessKeyId", serviceException.getErrorCode()) || Intrinsics.areEqual("SecurityTokenExpired", serviceException.getErrorCode());
    }

    public final String getFileExtension(String path) {
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) path, '.', 0, false, 6, (Object) null);
        if (iLastIndexOf$default > 0) {
            String strSubstring = path.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return "";
    }
}
