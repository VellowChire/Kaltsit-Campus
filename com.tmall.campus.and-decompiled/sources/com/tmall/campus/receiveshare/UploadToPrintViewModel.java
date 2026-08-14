package com.tmall.campus.receiveshare;

import android.net.Uri;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.alibaba.fastjson.JSON;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.autonavi.base.amap.mapcore.tools.GLMapStaticValue;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.meizu.cloud.pushsdk.platform.message.BasicPushStatus;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_ability.connection.MUSConnectionModule;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseschool.SchoolUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.receiveshare.api.AskEncodeData;
import com.tmall.campus.receiveshare.api.ErrorCode;
import com.tmall.campus.receiveshare.api.FileCheckData;
import com.tmall.campus.receiveshare.api.OssTokenData;
import com.tmall.campus.receiveshare.api.PrintApiRepository;
import com.tmall.campus.receiveshare.api.PrintData;
import com.tmall.campus.receiveshare.api.PrintDataWrapper;
import com.tmall.campus.receiveshare.api.PrintResponse;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.StorageUtils;
import com.tmall.campus.utils.UriUtils;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.CloseableKt;
import kotlin.p1590io.FilesKt__UtilsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.HTTP;

/* JADX INFO: compiled from: UploadToPrintViewModel.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 *2\u00020\u0001:\u0001*B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0013\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010\u0016\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0015J\b\u0010\u0017\u001a\u00020\u0014H\u0002J\u0018\u0010\u0018\u001a\u00020\u00142\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0082@¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\bH\u0002J\u0006\u0010\u001d\u001a\u00020\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0002J\u000e\u0010 \u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010!\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u0012H\u0086@¢\u0006\u0002\u0010\"J\u000e\u0010#\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J\u000e\u0010$\u001a\u00020\u0014H\u0086@¢\u0006\u0002\u0010\u0015J$\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010\u00042\b\u0010)\u001a\u0004\u0018\u00010\u0004H\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/receiveshare/UploadToPrintViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "campusId", "", "ext", "fileName", "interval", "", "md5", "mimeType", "size", "state", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tmall/campus/receiveshare/PrintState;", "getState", "()Landroidx/lifecycle/MutableLiveData;", ContentProviderManager.PROVIDER_URI, "Landroid/net/Uri;", "addToPrintList", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "askEncodeLoop", "deleteCache", "doUpload", "data", "Lcom/tmall/campus/receiveshare/api/OssTokenData;", "(Lcom/tmall/campus/receiveshare/api/OssTokenData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMaxSize", "getPrintListUrl", "isImage", "", "preCheck", "start", "(Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startEncode", "upload", "writeFormData", "dos", "Ljava/io/DataOutputStream;", "key", "value", "Companion", "campus_receiveshare_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class UploadToPrintViewModel extends ViewModel {

    @Nullable
    public String campusId;

    @Nullable
    public String ext;

    @Nullable
    public String fileName;

    @Nullable
    public String md5;

    @Nullable
    public String mimeType;

    @Nullable
    public Uri uri;

    @NotNull
    public final MutableLiveData<PrintState> state = new MutableLiveData<>();
    public long size = -1;
    public final long interval = ConfigUtils.readLongConfig("print_convert_poll_interval", C3774b.f5560a);

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintViewModel$addToPrintList$1 */
    /* JADX INFO: compiled from: UploadToPrintViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintViewModel", m86453f = "UploadToPrintViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_RANGE_TIME}, m86456m = "addToPrintList", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C228021 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C228021(Continuation<? super C228021> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadToPrintViewModel.this.addToPrintList(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintViewModel$askEncodeLoop$1 */
    /* JADX INFO: compiled from: UploadToPrintViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintViewModel", m86453f = "UploadToPrintViewModel.kt", m86454i = {0, 0, 1, 1, 1, 2, 2}, m86455l = {235, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, MediaPlayer.MEDIA_PLAYER_ADAPTIVE_WORK_AROUND_MODE}, m86456m = "askEncodeLoop", m86457n = {"this", "retryTime", "this", "response", "retryTime", "this", "retryTime"}, m86458s = {"L$0", "I$0", "L$0", "L$1", "I$0", "L$0", "I$0"})
    public static final class C228031 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C228031(Continuation<? super C228031> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadToPrintViewModel.this.askEncodeLoop(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintViewModel$preCheck$1 */
    /* JADX INFO: compiled from: UploadToPrintViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintViewModel", m86453f = "UploadToPrintViewModel.kt", m86454i = {0, 1, 1, 2, 2, 3, 3}, m86455l = {82, 91, 93, 95}, m86456m = "preCheck", m86457n = {"this", "this", "response", "this", "response", "this", "response"}, m86458s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
    public static final class C228051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C228051(Continuation<? super C228051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadToPrintViewModel.this.preCheck(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintViewModel$startEncode$1 */
    /* JADX INFO: compiled from: UploadToPrintViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintViewModel", m86453f = "UploadToPrintViewModel.kt", m86454i = {0}, m86455l = {213, 217}, m86456m = "startEncode", m86457n = {"this"}, m86458s = {"L$0"})
    public static final class C228061 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C228061(Continuation<? super C228061> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadToPrintViewModel.this.startEncode(this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintViewModel$upload$1 */
    /* JADX INFO: compiled from: UploadToPrintViewModel.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintViewModel", m86453f = "UploadToPrintViewModel.kt", m86454i = {0, 1, 1}, m86455l = {SecExceptionCode.SEC_ERROR_INIT_RESERVE_DEPENDENCY_NOT_MEET, 122}, m86456m = "upload", m86457n = {"this", "this", "response"}, m86458s = {"L$0", "L$0", "L$1"})
    public static final class C228071 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C228071(Continuation<? super C228071> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return UploadToPrintViewModel.this.upload(this);
        }
    }

    @NotNull
    public final MutableLiveData<PrintState> getState() {
        return this.state;
    }

    @NotNull
    public final String getPrintListUrl() {
        return ConfigUtils.readStringConfig("print_list_url", "");
    }

    public final long getMaxSize() {
        return ConfigUtils.readLongConfig("print_max_size", 104857600L);
    }

    @Nullable
    public final Object start(@NotNull Uri uri, @NotNull Continuation<? super Unit> continuation) {
        this.uri = uri;
        this.md5 = MD5Utils.INSTANCE.getFileMd5AndSaveToCache(uri);
        this.fileName = UriUtils.getFileName(uri);
        this.mimeType = AppInfo.INSTANCE.getApplication().getContentResolver().getType(uri);
        String str = this.fileName;
        if (str == null) {
            str = "";
        }
        this.ext = FilesKt__UtilsKt.getExtension(new File(str));
        this.campusId = SchoolUtils.INSTANCE.getCampusId();
        this.size = UriUtils.getFileSize(uri);
        Object objPreCheck = preCheck(continuation);
        return objPreCheck == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPreCheck : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r15v22, types: [com.tmall.campus.apicenter.bean.BaseResponse, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r15v34 */
    /* JADX WARN: Type inference failed for: r15v39 */
    /* JADX WARN: Type inference failed for: r15v48 */
    /* JADX WARN: Type inference failed for: r15v49 */
    /* JADX WARN: Type inference failed for: r15v50 */
    /* JADX WARN: Type inference failed for: r15v51 */
    /* JADX WARN: Type inference failed for: r15v52 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32 */
    /* JADX WARN: Type inference failed for: r1v33 */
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
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object preCheck(@NotNull Continuation<? super Unit> continuation) {
        C228051 c228051;
        UploadToPrintViewModel uploadToPrintViewModel;
        String string;
        PrintDataWrapper printDataWrapper;
        PrintDataWrapper printDataWrapper2;
        PrintDataWrapper printDataWrapper3;
        PrintData data;
        PrintResponse response;
        String code;
        Integer intOrNull;
        ?? r1;
        Exception e;
        UploadToPrintViewModel uploadToPrintViewModel2;
        String existA4Pdf;
        String exists;
        String existA4Pdf2;
        String exists2;
        String existA4Pdf3;
        String strIsRefuse;
        PrintData data2;
        PrintResponse response2;
        if (continuation instanceof C228051) {
            c228051 = (C228051) continuation;
            int i = c228051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c228051.label = i - Integer.MIN_VALUE;
            } else {
                c228051 = new C228051(continuation);
            }
        }
        Object objCheckFile = c228051.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c228051.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objCheckFile);
            this.state.postValue(PrintState.PreCheck);
            String str = this.campusId;
            if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
                this.state.postValue(PrintState.FailNotSelectCampus);
                return Unit.INSTANCE;
            }
            long j = this.size;
            if (j == -1) {
                this.state.postValue(PrintState.FailFileError);
                PrintTracker.INSTANCE.track(2500, String.valueOf(this.uri), "size: " + this.size);
                return Unit.INSTANCE;
            }
            if (j > getMaxSize()) {
                this.state.postValue(PrintState.FailFileOversize);
                PrintTracker.INSTANCE.track(2500, String.valueOf(this.uri), "size: " + this.size);
                return Unit.INSTANCE;
            }
            StorageUtils storageUtils = StorageUtils.INSTANCE;
            if (!storageUtils.canSave(this.size)) {
                this.state.postValue(PrintState.FailSpaceNotEnough);
                PrintTracker.INSTANCE.track(2500, String.valueOf(this.uri), "size: " + this.size, "space: " + storageUtils.getAvailableSpaceInBytes());
                return Unit.INSTANCE;
            }
            PrintApiRepository printApiRepository = PrintApiRepository.INSTANCE;
            String str2 = this.md5;
            String str3 = this.fileName;
            String str4 = this.campusId;
            c228051.L$0 = this;
            c228051.label = 1;
            objCheckFile = printApiRepository.checkFile(str2, str3, str4, c228051);
            if (objCheckFile == coroutine_suspended) {
                return coroutine_suspended;
            }
            uploadToPrintViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    BaseResponse baseResponse = (BaseResponse) c228051.L$1;
                    uploadToPrintViewModel2 = (UploadToPrintViewModel) c228051.L$0;
                    r1 = baseResponse;
                } else if (i2 == 3) {
                    BaseResponse baseResponse2 = (BaseResponse) c228051.L$1;
                    uploadToPrintViewModel2 = (UploadToPrintViewModel) c228051.L$0;
                    r1 = baseResponse2;
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    BaseResponse baseResponse3 = (BaseResponse) c228051.L$1;
                    uploadToPrintViewModel2 = (UploadToPrintViewModel) c228051.L$0;
                    r1 = baseResponse3;
                }
                try {
                    ResultKt.throwOnFailure(objCheckFile);
                } catch (Exception e2) {
                    e = e2;
                    PrintTracker.INSTANCE.track(GLMapStaticValue.AM_PARAMETERNAME_ON_OFF_ASYN_TASK, String.valueOf(uploadToPrintViewModel2.uri), "preCheck fail: " + JSON.toJSONString(r1), " exception: " + e.getMessage());
                    uploadToPrintViewModel2.state.postValue(PrintState.PreCheckRetry);
                }
                return Unit.INSTANCE;
            }
            uploadToPrintViewModel = (UploadToPrintViewModel) c228051.L$0;
            ResultKt.throwOnFailure(objCheckFile);
        }
        ?? r15 = (BaseResponse) objCheckFile;
        String code2 = null;
        data = null;
        data = null;
        Object data3 = null;
        code2 = null;
        if (r15 != 0 && r15.getIsSuccessful() && (printDataWrapper3 = (PrintDataWrapper) r15.getData()) != null && (data = printDataWrapper3.getData()) != null && (response = data.getResponse()) != null && (code = response.getCode()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(code)) != null && intOrNull.intValue() == 0) {
            PrintDataWrapper printDataWrapper4 = (PrintDataWrapper) r15.getData();
            if (printDataWrapper4 != null && (data2 = printDataWrapper4.getData()) != null && (response2 = data2.getResponse()) != null) {
                data3 = response2.getData();
            }
            try {
                FileCheckData fileCheckData = (FileCheckData) JSON.parseObject(JSON.toJSONString(data3), FileCheckData.class);
                if (fileCheckData != null && (strIsRefuse = fileCheckData.isRefuse()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(strIsRefuse), Boxing.boxBoolean(true))) {
                    uploadToPrintViewModel.state.postValue(PrintState.FailFileInvalid);
                    r15 = r15;
                } else if (fileCheckData != null && (exists2 = fileCheckData.getExists()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(exists2), Boxing.boxBoolean(false)) && (existA4Pdf3 = fileCheckData.getExistA4Pdf()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(existA4Pdf3), Boxing.boxBoolean(false))) {
                    c228051.L$0 = uploadToPrintViewModel;
                    c228051.L$1 = r15;
                    c228051.label = 2;
                    Object objUpload = uploadToPrintViewModel.upload(c228051);
                    r15 = objUpload;
                    if (objUpload == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (fileCheckData != null && (exists = fileCheckData.getExists()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(exists), Boxing.boxBoolean(true)) && (existA4Pdf2 = fileCheckData.getExistA4Pdf()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(existA4Pdf2), Boxing.boxBoolean(false))) {
                    c228051.L$0 = uploadToPrintViewModel;
                    c228051.L$1 = r15;
                    c228051.label = 3;
                    Object objStartEncode = uploadToPrintViewModel.startEncode(c228051);
                    r15 = objStartEncode;
                    if (objStartEncode == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else if (fileCheckData != null && (existA4Pdf = fileCheckData.getExistA4Pdf()) != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(existA4Pdf), Boxing.boxBoolean(true))) {
                    c228051.L$0 = uploadToPrintViewModel;
                    c228051.L$1 = r15;
                    c228051.label = 4;
                    Object objAddToPrintList = uploadToPrintViewModel.addToPrintList(c228051);
                    r15 = objAddToPrintList;
                    if (objAddToPrintList == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    uploadToPrintViewModel.state.postValue(PrintState.PreCheckRetry);
                    PrintTracker.INSTANCE.track(GLMapStaticValue.AM_PARAMETERNAME_ON_OFF_ASYN_TASK, String.valueOf(uploadToPrintViewModel.uri), "preCheck fail: " + JSON.toJSONString(r15));
                    r15 = r15;
                }
            } catch (Exception e3) {
                r1 = r15;
                e = e3;
                uploadToPrintViewModel2 = uploadToPrintViewModel;
                PrintTracker.INSTANCE.track(GLMapStaticValue.AM_PARAMETERNAME_ON_OFF_ASYN_TASK, String.valueOf(uploadToPrintViewModel2.uri), "preCheck fail: " + JSON.toJSONString(r1), " exception: " + e.getMessage());
                uploadToPrintViewModel2.state.postValue(PrintState.PreCheckRetry);
            }
        } else {
            ErrorCode errorCode = ErrorCode.INSTANCE;
            if (r15 != 0 && (printDataWrapper2 = (PrintDataWrapper) r15.getData()) != null) {
                code2 = printDataWrapper2.getCode();
            }
            if (errorCode.useServerTip(code2)) {
                PrintTracker.INSTANCE.track(GLMapStaticValue.AM_PARAMETERNAME_ON_OFF_ASYN_TASK, String.valueOf(uploadToPrintViewModel.uri), "preCheck fail: " + JSON.toJSONString(r15));
                PrintState printState = PrintState.Fail;
                if (r15 == 0 || (printDataWrapper = (PrintDataWrapper) r15.getData()) == null || (string = printDataWrapper.getMsg()) == null) {
                    string = Resource.getString(R$string.pre_check_fail_retry);
                }
                printState.setText(string);
                uploadToPrintViewModel.state.postValue(printState);
            } else {
                PrintTracker.INSTANCE.track(GLMapStaticValue.AM_PARAMETERNAME_ON_OFF_ASYN_TASK, String.valueOf(uploadToPrintViewModel.uri), "preCheck fail: " + JSON.toJSONString(r15));
                uploadToPrintViewModel.state.postValue(PrintState.PreCheckRetry);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object upload(@NotNull Continuation<? super Unit> continuation) {
        C228071 c228071;
        UploadToPrintViewModel uploadToPrintViewModel;
        PrintDataWrapper printDataWrapper;
        PrintData data;
        PrintResponse response;
        String code;
        Integer intOrNull;
        BaseResponse baseResponse;
        Exception e;
        UploadToPrintViewModel uploadToPrintViewModel2;
        PrintData data2;
        PrintResponse response2;
        if (continuation instanceof C228071) {
            c228071 = (C228071) continuation;
            int i = c228071.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c228071.label = i - Integer.MIN_VALUE;
            } else {
                c228071 = new C228071(continuation);
            }
        }
        Object ossToken = c228071.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c228071.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(ossToken);
            this.state.postValue(PrintState.Upload);
            PrintApiRepository printApiRepository = PrintApiRepository.INSTANCE;
            c228071.L$0 = this;
            c228071.label = 1;
            ossToken = printApiRepository.getOssToken(c228071);
            if (ossToken == coroutine_suspended) {
                return coroutine_suspended;
            }
            uploadToPrintViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseResponse = (BaseResponse) c228071.L$1;
                uploadToPrintViewModel2 = (UploadToPrintViewModel) c228071.L$0;
                try {
                    ResultKt.throwOnFailure(ossToken);
                } catch (Exception e2) {
                    e = e2;
                    PrintTracker.INSTANCE.track(2502, String.valueOf(uploadToPrintViewModel2.uri), "upload get token fail: " + JSON.toJSONString(baseResponse), " exception: " + e.getMessage());
                    uploadToPrintViewModel2.state.postValue(PrintState.UploadRetry);
                }
                return Unit.INSTANCE;
            }
            uploadToPrintViewModel = (UploadToPrintViewModel) c228071.L$0;
            ResultKt.throwOnFailure(ossToken);
        }
        BaseResponse baseResponse2 = (BaseResponse) ossToken;
        if (baseResponse2 != null && baseResponse2.getIsSuccessful() && (printDataWrapper = (PrintDataWrapper) baseResponse2.getData()) != null && (data = printDataWrapper.getData()) != null && (response = data.getResponse()) != null && (code = response.getCode()) != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(code)) != null && intOrNull.intValue() == 0) {
            PrintDataWrapper printDataWrapper2 = (PrintDataWrapper) baseResponse2.getData();
            try {
                OssTokenData ossTokenData = (OssTokenData) JSON.parseObject(JSON.toJSONString((printDataWrapper2 == null || (data2 = printDataWrapper2.getData()) == null || (response2 = data2.getResponse()) == null) ? null : response2.getData()), OssTokenData.class);
                c228071.L$0 = uploadToPrintViewModel;
                c228071.L$1 = baseResponse2;
                c228071.label = 2;
                if (uploadToPrintViewModel.doUpload(ossTokenData, c228071) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (Exception e3) {
                baseResponse = baseResponse2;
                e = e3;
                uploadToPrintViewModel2 = uploadToPrintViewModel;
                PrintTracker.INSTANCE.track(2502, String.valueOf(uploadToPrintViewModel2.uri), "upload get token fail: " + JSON.toJSONString(baseResponse), " exception: " + e.getMessage());
                uploadToPrintViewModel2.state.postValue(PrintState.UploadRetry);
            }
        } else {
            PrintTracker.INSTANCE.track(2502, String.valueOf(uploadToPrintViewModel.uri), "upload get token fail: " + JSON.toJSONString(baseResponse2));
            uploadToPrintViewModel.state.postValue(PrintState.UploadRetry);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.receiveshare.UploadToPrintViewModel$doUpload$2 */
    /* JADX INFO: compiled from: UploadToPrintViewModel.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.receiveshare.UploadToPrintViewModel$doUpload$2", m86453f = "UploadToPrintViewModel.kt", m86454i = {0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_SLOW_PLAY_TIME}, m86456m = "invokeSuspend", m86457n = {MUSConnectionModule.NAME}, m86458s = {"L$0"})
    @SourceDebugExtension({"SMAP\nUploadToPrintViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UploadToPrintViewModel.kt\ncom/tmall/campus/receiveshare/UploadToPrintViewModel$doUpload$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,289:1\n1#2:290\n*E\n"})
    public static final class C228042 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ OssTokenData $data;
        Object L$0;
        int label;
        final /* synthetic */ UploadToPrintViewModel this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C228042(OssTokenData ossTokenData, UploadToPrintViewModel uploadToPrintViewModel, Continuation<? super C228042> continuation) {
            super(2, continuation);
            this.$data = ossTokenData;
            this.this$0 = uploadToPrintViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C228042(this.$data, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C228042) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Finally extract failed */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0246  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x028f  */
        /* JADX WARN: Type inference failed for: r2v0, types: [int] */
        /* JADX WARN: Type inference failed for: r2v1, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r2v2, types: [java.net.HttpURLConnection] */
        /* JADX WARN: Type inference failed for: r2v4 */
        /* JADX WARN: Type inference failed for: r2v5 */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            String host;
            HttpURLConnection httpURLConnection;
            Map mapMapOf;
            DataOutputStream dataOutputStream;
            UploadToPrintViewModel uploadToPrintViewModel;
            File file;
            InputStream uriInputStream;
            HttpURLConnection httpURLConnection2;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            ?? r2 = this.label;
            try {
                try {
                } catch (Exception e) {
                    e = e;
                }
                if (r2 == 0) {
                    ResultKt.throwOnFailure(obj);
                    OssTokenData ossTokenData = this.$data;
                    if (ossTokenData == null || (host = ossTokenData.getHost()) == null) {
                        host = "";
                    }
                    URLConnection uRLConnectionOpenConnection = new URL(host).openConnection();
                    Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                    httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                    try {
                        httpURLConnection.setDoOutput(true);
                        httpURLConnection.setDoInput(true);
                        httpURLConnection.setRequestMethod("POST");
                        httpURLConnection.setRequestProperty("Connection", "Keep-Alive");
                        httpURLConnection.setRequestProperty("Content-Type", "multipart/form-data; boundary=boundary");
                        Pair[] pairArr = new Pair[5];
                        OssTokenData ossTokenData2 = this.$data;
                        pairArr[0] = TuplesKt.m86450to("OSSAccessKeyId", ossTokenData2 != null ? ossTokenData2.getOssAccessKeyId() : null);
                        OssTokenData ossTokenData3 = this.$data;
                        pairArr[1] = TuplesKt.m86450to("policy", ossTokenData3 != null ? ossTokenData3.getPolicy() : null);
                        OssTokenData ossTokenData4 = this.$data;
                        pairArr[2] = TuplesKt.m86450to("Signature", ossTokenData4 != null ? ossTokenData4.getSignature() : null);
                        StringBuilder sb = new StringBuilder();
                        OssTokenData ossTokenData5 = this.$data;
                        sb.append(ossTokenData5 != null ? ossTokenData5.getDir() : null);
                        sb.append(this.this$0.md5);
                        sb.append('.');
                        sb.append(this.this$0.ext);
                        pairArr[3] = TuplesKt.m86450to("key", sb.toString());
                        pairArr[4] = TuplesKt.m86450to("success_action_status", BasicPushStatus.SUCCESS_CODE);
                        mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                        dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                        uploadToPrintViewModel = this.this$0;
                        try {
                            for (Map.Entry entry : mapMapOf.entrySet()) {
                                uploadToPrintViewModel.writeFormData(dataOutputStream, (String) entry.getKey(), (String) entry.getValue());
                            }
                            dataOutputStream.writeBytes("--boundary\r\n");
                            dataOutputStream.writeBytes("Content-Disposition: form-data; name=\"file\"; filename=\"" + uploadToPrintViewModel.md5 + '.' + uploadToPrintViewModel.ext + "\"\r\n");
                            dataOutputStream.writeBytes("Content-Type: application/octet-stream\r\n\r\n");
                            File printCacheDir = MD5Utils.INSTANCE.getPrintCacheDir();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(uploadToPrintViewModel.md5);
                            sb2.append(".tmp");
                            file = new File(printCacheDir, sb2.toString());
                            uriInputStream = UriUtils.getUriInputStream(uploadToPrintViewModel.uri);
                            if (uriInputStream == null) {
                                uriInputStream = file.exists() ? new FileInputStream(file) : null;
                            }
                        } catch (Throwable th) {
                            try {
                                throw th;
                            } catch (Throwable th2) {
                                CloseableKt.closeFinally(dataOutputStream, th);
                                throw th2;
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                        r2 = httpURLConnection;
                        PrintTracker.INSTANCE.track(2503, String.valueOf(this.this$0.uri), "doUpload exception: " + e.getMessage());
                        this.this$0.getState().postValue(PrintState.UploadRetry);
                        if (r2 != 0) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r2 = httpURLConnection;
                        if (r2 != 0) {
                            r2.disconnect();
                        }
                        throw th;
                    }
                    if (uriInputStream == null) {
                        PrintTracker.INSTANCE.track(2503, String.valueOf(uploadToPrintViewModel.uri), "doUpload fail, file is " + file + " , inputStream is null");
                        uploadToPrintViewModel.getState().postValue(PrintState.UploadRetry);
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(dataOutputStream, null);
                        httpURLConnection.disconnect();
                        return unit;
                    }
                    try {
                        byte[] bArr = new byte[8192];
                        while (true) {
                            int i = uriInputStream.read(bArr);
                            if (i == -1) {
                                break;
                            }
                            dataOutputStream.write(bArr, 0, i);
                            throw th;
                        }
                        Unit unit2 = Unit.INSTANCE;
                        CloseableKt.closeFinally(uriInputStream, null);
                        dataOutputStream.writeBytes("\r\n--boundary--\r\n");
                        dataOutputStream.flush();
                        CloseableKt.closeFinally(dataOutputStream, null);
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode != 200) {
                            PrintTracker.INSTANCE.track(2503, String.valueOf(this.this$0.uri), "doUpload fail: " + responseCode, "params: " + JSON.toJSONString(mapMapOf));
                            this.this$0.getState().postValue(PrintState.UploadRetry);
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            return Unit.INSTANCE;
                        }
                        UploadToPrintViewModel uploadToPrintViewModel2 = this.this$0;
                        this.L$0 = httpURLConnection;
                        this.label = 1;
                        if (uploadToPrintViewModel2.startEncode(this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        httpURLConnection2 = httpURLConnection;
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            CloseableKt.closeFinally(uriInputStream, th4);
                            throw th5;
                        }
                    }
                    e = e2;
                    r2 = httpURLConnection;
                    PrintTracker.INSTANCE.track(2503, String.valueOf(this.this$0.uri), "doUpload exception: " + e.getMessage());
                    this.this$0.getState().postValue(PrintState.UploadRetry);
                    if (r2 != 0) {
                        r2.disconnect();
                    }
                    return Unit.INSTANCE;
                }
                if (r2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                httpURLConnection2 = (HttpURLConnection) this.L$0;
                ResultKt.throwOnFailure(obj);
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                }
                return Unit.INSTANCE;
            } catch (Throwable th6) {
                th = th6;
            }
        }
    }

    public final Object doUpload(OssTokenData ossTokenData, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C228042(ossTokenData, this, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void writeFormData(DataOutputStream dos, String key, String value) throws IOException {
        if (key == null || value == null) {
            return;
        }
        dos.writeBytes("--boundary\r\n");
        dos.writeBytes("Content-Disposition: form-data; name=\"" + key + "\"\r\n\r\n");
        StringBuilder sb = new StringBuilder();
        sb.append(value);
        sb.append(HTTP.CRLF);
        dos.writeBytes(sb.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object startEncode(@NotNull Continuation<? super Unit> continuation) {
        C228061 c228061;
        UploadToPrintViewModel uploadToPrintViewModel;
        PrintData data;
        PrintResponse response;
        if (continuation instanceof C228061) {
            c228061 = (C228061) continuation;
            int i = c228061.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c228061.label = i - Integer.MIN_VALUE;
            } else {
                c228061 = new C228061(continuation);
            }
        }
        Object objEncode = c228061.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c228061.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objEncode);
            this.state.postValue(PrintState.Encode);
            PrintApiRepository printApiRepository = PrintApiRepository.INSTANCE;
            String str = this.md5;
            String str2 = this.fileName;
            String str3 = this.campusId;
            Boolean boolBoxBoolean = Boxing.boxBoolean(isImage());
            c228061.L$0 = this;
            c228061.label = 1;
            objEncode = printApiRepository.encode(str, str2, str3, boolBoxBoolean, c228061);
            if (objEncode == coroutine_suspended) {
                return coroutine_suspended;
            }
            uploadToPrintViewModel = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objEncode);
                return Unit.INSTANCE;
            }
            uploadToPrintViewModel = (UploadToPrintViewModel) c228061.L$0;
            ResultKt.throwOnFailure(objEncode);
        }
        BaseResponse baseResponse = (BaseResponse) objEncode;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            PrintDataWrapper printDataWrapper = (PrintDataWrapper) baseResponse.getData();
            Object data2 = (printDataWrapper == null || (data = printDataWrapper.getData()) == null || (response = data.getResponse()) == null) ? null : response.getData();
            String str4 = data2 instanceof String ? (String) data2 : null;
            if (str4 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(str4), Boxing.boxBoolean(true))) {
                c228061.L$0 = null;
                c228061.label = 2;
                if (uploadToPrintViewModel.askEncodeLoop(c228061) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            PrintTracker.INSTANCE.track(2504, String.valueOf(uploadToPrintViewModel.uri), "encode fail: " + JSON.toJSONString(baseResponse));
            uploadToPrintViewModel.state.postValue(PrintState.EncodeRetry);
        } else {
            PrintTracker.INSTANCE.track(2504, String.valueOf(uploadToPrintViewModel.uri), "encode fail: " + JSON.toJSONString(baseResponse));
            uploadToPrintViewModel.state.postValue(PrintState.EncodeRetry);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:55:0x00ef -> B:14:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object askEncodeLoop(Continuation<? super Unit> continuation) {
        C228031 c228031;
        int i;
        UploadToPrintViewModel uploadToPrintViewModel;
        Exception e;
        BaseResponse baseResponse;
        int i2;
        UploadToPrintViewModel uploadToPrintViewModel2;
        UploadToPrintViewModel uploadToPrintViewModel3;
        int i3;
        BaseResponse baseResponse2;
        String url;
        PrintData data;
        PrintResponse response;
        Object objAskEncodeSuc;
        if (continuation instanceof C228031) {
            c228031 = (C228031) continuation;
            int i4 = c228031.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c228031.label = i4 - Integer.MIN_VALUE;
            } else {
                c228031 = new C228031(continuation);
            }
        }
        Object obj = c228031.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = c228031.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            this.state.postValue(PrintState.Encode);
            i = 0;
            uploadToPrintViewModel = this;
            int i6 = i + 1;
            PrintApiRepository printApiRepository = PrintApiRepository.INSTANCE;
            String str = uploadToPrintViewModel.md5;
            String str2 = uploadToPrintViewModel.campusId;
            boolean zIsImage = uploadToPrintViewModel.isImage();
            c228031.L$0 = uploadToPrintViewModel;
            c228031.I$0 = i6;
            c228031.label = 1;
            objAskEncodeSuc = printApiRepository.askEncodeSuc(str, str2, zIsImage, c228031);
            if (objAskEncodeSuc == coroutine_suspended) {
            }
        } else {
            if (i5 == 1) {
                i3 = c228031.I$0;
                uploadToPrintViewModel3 = (UploadToPrintViewModel) c228031.L$0;
                ResultKt.throwOnFailure(obj);
                baseResponse2 = (BaseResponse) obj;
                if (baseResponse2 == null) {
                }
                PrintTracker.INSTANCE.track(2505, String.valueOf(uploadToPrintViewModel3.uri), "ask encode fail: " + JSON.toJSONString(baseResponse2) + ", retry time " + i3);
                uploadToPrintViewModel3.state.postValue(PrintState.EncodeRetry);
                return Unit.INSTANCE;
            }
            if (i5 == 2) {
                i2 = c228031.I$0;
                baseResponse = (BaseResponse) c228031.L$1;
                uploadToPrintViewModel2 = (UploadToPrintViewModel) c228031.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                } catch (Exception e2) {
                    e = e2;
                    PrintTracker.INSTANCE.track(2505, String.valueOf(uploadToPrintViewModel2.uri), "ask encode fail: " + JSON.toJSONString(baseResponse) + ", retry time " + i2 + DinamicTokenizer.TokenCMA, " exception: " + e.getMessage());
                    uploadToPrintViewModel2.state.postValue(PrintState.EncodeRetry);
                    return Unit.INSTANCE;
                }
            }
            if (i5 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = c228031.I$0;
            uploadToPrintViewModel3 = (UploadToPrintViewModel) c228031.L$0;
            ResultKt.throwOnFailure(obj);
            i = i3;
            uploadToPrintViewModel = uploadToPrintViewModel3;
            int i62 = i + 1;
            PrintApiRepository printApiRepository2 = PrintApiRepository.INSTANCE;
            String str3 = uploadToPrintViewModel.md5;
            String str22 = uploadToPrintViewModel.campusId;
            boolean zIsImage2 = uploadToPrintViewModel.isImage();
            c228031.L$0 = uploadToPrintViewModel;
            c228031.I$0 = i62;
            c228031.label = 1;
            objAskEncodeSuc = printApiRepository2.askEncodeSuc(str3, str22, zIsImage2, c228031);
            if (objAskEncodeSuc == coroutine_suspended) {
                return coroutine_suspended;
            }
            UploadToPrintViewModel uploadToPrintViewModel4 = uploadToPrintViewModel;
            i3 = i62;
            obj = objAskEncodeSuc;
            uploadToPrintViewModel3 = uploadToPrintViewModel4;
            baseResponse2 = (BaseResponse) obj;
            if (baseResponse2 == null && baseResponse2.getIsSuccessful()) {
                try {
                    PrintDataWrapper printDataWrapper = (PrintDataWrapper) baseResponse2.getData();
                    AskEncodeData askEncodeData = (AskEncodeData) JSON.parseObject(JSON.toJSONString((printDataWrapper == null || (data = printDataWrapper.getData()) == null || (response = data.getResponse()) == null) ? null : response.getData()), AskEncodeData.class);
                    if (askEncodeData != null && (url = askEncodeData.getUrl()) != null && (!StringsKt__StringsJVMKt.isBlank(url))) {
                        c228031.L$0 = uploadToPrintViewModel3;
                        c228031.L$1 = baseResponse2;
                        c228031.I$0 = i3;
                        c228031.label = 2;
                        if (uploadToPrintViewModel3.addToPrintList(c228031) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        i2 = i3;
                        uploadToPrintViewModel2 = uploadToPrintViewModel3;
                        baseResponse = baseResponse2;
                        return Unit.INSTANCE;
                    }
                    long j = uploadToPrintViewModel3.interval;
                    c228031.L$0 = uploadToPrintViewModel3;
                    c228031.I$0 = i3;
                    c228031.label = 3;
                    if (DelayKt.delay(j, c228031) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    i = i3;
                    uploadToPrintViewModel = uploadToPrintViewModel3;
                    int i622 = i + 1;
                    PrintApiRepository printApiRepository22 = PrintApiRepository.INSTANCE;
                    String str32 = uploadToPrintViewModel.md5;
                    String str222 = uploadToPrintViewModel.campusId;
                    boolean zIsImage22 = uploadToPrintViewModel.isImage();
                    c228031.L$0 = uploadToPrintViewModel;
                    c228031.I$0 = i622;
                    c228031.label = 1;
                    objAskEncodeSuc = printApiRepository22.askEncodeSuc(str32, str222, zIsImage22, c228031);
                    if (objAskEncodeSuc == coroutine_suspended) {
                    }
                } catch (Exception e3) {
                    i2 = i3;
                    baseResponse = baseResponse2;
                    e = e3;
                    uploadToPrintViewModel2 = uploadToPrintViewModel3;
                    PrintTracker.INSTANCE.track(2505, String.valueOf(uploadToPrintViewModel2.uri), "ask encode fail: " + JSON.toJSONString(baseResponse) + ", retry time " + i2 + DinamicTokenizer.TokenCMA, " exception: " + e.getMessage());
                    uploadToPrintViewModel2.state.postValue(PrintState.EncodeRetry);
                    return Unit.INSTANCE;
                }
            } else {
                PrintTracker.INSTANCE.track(2505, String.valueOf(uploadToPrintViewModel3.uri), "ask encode fail: " + JSON.toJSONString(baseResponse2) + ", retry time " + i3);
                uploadToPrintViewModel3.state.postValue(PrintState.EncodeRetry);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object addToPrintList(@NotNull Continuation<? super Unit> continuation) {
        C228021 c228021;
        UploadToPrintViewModel uploadToPrintViewModel;
        PrintData data;
        PrintResponse response;
        if (continuation instanceof C228021) {
            c228021 = (C228021) continuation;
            int i = c228021.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c228021.label = i - Integer.MIN_VALUE;
            } else {
                c228021 = new C228021(continuation);
            }
        }
        Object objAddToPrintList = c228021.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c228021.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAddToPrintList);
            this.state.postValue(PrintState.AddToList);
            PrintApiRepository printApiRepository = PrintApiRepository.INSTANCE;
            String str = this.md5;
            String str2 = this.fileName;
            String str3 = this.campusId;
            c228021.L$0 = this;
            c228021.label = 1;
            objAddToPrintList = printApiRepository.addToPrintList(str, str2, str3, c228021);
            if (objAddToPrintList == coroutine_suspended) {
                return coroutine_suspended;
            }
            uploadToPrintViewModel = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            uploadToPrintViewModel = (UploadToPrintViewModel) c228021.L$0;
            ResultKt.throwOnFailure(objAddToPrintList);
        }
        BaseResponse baseResponse = (BaseResponse) objAddToPrintList;
        if (baseResponse != null && baseResponse.getIsSuccessful()) {
            PrintDataWrapper printDataWrapper = (PrintDataWrapper) baseResponse.getData();
            Object data2 = (printDataWrapper == null || (data = printDataWrapper.getData()) == null || (response = data.getResponse()) == null) ? null : response.getData();
            String str4 = data2 instanceof String ? (String) data2 : null;
            if (str4 != null && Intrinsics.areEqual(StringsKt__StringsKt.toBooleanStrictOrNull(str4), Boxing.boxBoolean(true))) {
                uploadToPrintViewModel.state.postValue(PrintState.Success);
                uploadToPrintViewModel.deleteCache();
            } else {
                PrintTracker.INSTANCE.track(2506, String.valueOf(uploadToPrintViewModel.uri), "addToPrintList fail: " + JSON.toJSONString(baseResponse));
                uploadToPrintViewModel.state.postValue(PrintState.AddToListRetry);
            }
        } else {
            PrintTracker.INSTANCE.track(2506, String.valueOf(uploadToPrintViewModel.uri), "addToPrintList fail: " + JSON.toJSONString(baseResponse));
            uploadToPrintViewModel.state.postValue(PrintState.AddToListRetry);
        }
        return Unit.INSTANCE;
    }

    public final void deleteCache() {
        try {
            File file = new File(MD5Utils.INSTANCE.getPrintCacheDir(), this.md5 + ".tmp");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    public final boolean isImage() {
        String str = this.mimeType;
        return str != null && StringsKt__StringsJVMKt.startsWith$default(str, "image/", false, 2, null);
    }
}
