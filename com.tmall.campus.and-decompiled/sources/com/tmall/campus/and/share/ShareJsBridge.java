package com.tmall.campus.and.share;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.webview.IWVWebView;
import androidx.core.content.FileProvider;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.tmall.campus.route.share.ShareData;
import com.tmall.campus.route.share.ShareFileData;
import com.tmall.campus.route.share.ShareInfo;
import com.tmall.campus.utils.extensions.WindVaneExtensionsKt;
import com.tmall.campus.webview.annotations.Version;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.CloseableKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: compiled from: ShareJsBridge.kt */
/* JADX INFO: loaded from: classes7.dex */
@Version(2)
@Metadata(m86442d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J.\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u000eJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\n\u001a\u00020\u000bH\u0082@¢\u0006\u0002\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0016J\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\b\u001a\u00020\tH\u0002J\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\u0010\u0015\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\tH\u0002J\u0018\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\b\u001a\u00020\tH\u0002¨\u0006 "}, m86443d2 = {"Lcom/tmall/campus/and/share/ShareJsBridge;", "Landroid/taobao/windvane/jsbridge/WVApiPlugin;", "()V", "deleteOldFiles", "", "directory", "Ljava/io/File;", "downloadAndSharePdf", "callback", "Landroid/taobao/windvane/jsbridge/WVCallBackContext;", "fileUrl", "", "fileName", TLogEventConst.PARAM_UPLOAD_FILE_TYPE, "(Landroid/taobao/windvane/jsbridge/WVCallBackContext;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadPdf", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", IMUSWeexWatchAdapter.RECORD_EXECUTE, "", "action", "params", "panelShare", "shareInfo", "Lcom/tmall/campus/route/share/ShareInfo;", "share", "Lkotlinx/coroutines/Job;", "shareFile", "systemShare", "shareData", "Lcom/tmall/campus/route/share/ShareData;", "Companion", "campus_share_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
@SourceDebugExtension({"SMAP\nShareJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareJsBridge.kt\ncom/tmall/campus/and/share/ShareJsBridge\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n13309#2,2:180\n1#3:182\n*S KotlinDebug\n*F\n+ 1 ShareJsBridge.kt\ncom/tmall/campus/and/share/ShareJsBridge\n*L\n118#1:180,2\n*E\n"})
public final class ShareJsBridge extends WVApiPlugin {

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareJsBridge$downloadAndSharePdf$1 */
    /* JADX INFO: compiled from: ShareJsBridge.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareJsBridge", m86453f = "ShareJsBridge.kt", m86454i = {0, 0, 0, 0, 0}, m86455l = {92}, m86456m = "downloadAndSharePdf", m86457n = {"callback", "fileName", TLogEventConst.PARAM_UPLOAD_FILE_TYPE, AtomString.ATOM_EXT_context, "directory"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
    public static final class C212841 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public C212841(Continuation<? super C212841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShareJsBridge.this.downloadAndSharePdf(null, null, null, null, this);
        }
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(@Nullable String action, @Nullable String params, @Nullable WVCallBackContext callback) {
        if (Intrinsics.areEqual(action, "share")) {
            share(params, callback);
            return true;
        }
        if (Intrinsics.areEqual(action, "shareFile")) {
            shareFile(params, callback);
            return true;
        }
        if (callback == null) {
            return true;
        }
        WindVaneExtensionsKt.safeError$default(callback, "the method: " + action + " is not supported!", null, null, 6, null);
        return true;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareJsBridge$share$1 */
    /* JADX INFO: compiled from: ShareJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareJsBridge$share$1", m86453f = "ShareJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nShareJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareJsBridge.kt\ncom/tmall/campus/and/share/ShareJsBridge$share$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    public static final class C212871 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;
        final /* synthetic */ ShareJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212871(String str, WVCallBackContext wVCallBackContext, ShareJsBridge shareJsBridge, Continuation<? super C212871> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
            this.this$0 = shareJsBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212871(this.$params, this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212871) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ShareInfo shareInfo;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                shareInfo = (ShareInfo) JSON.parseObject(this.$params, ShareInfo.class);
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            if (!shareInfo.isValid()) {
                WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                return Unit.INSTANCE;
            }
            String platform = shareInfo.getPlatform();
            if (Intrinsics.areEqual(platform, "system")) {
                ShareData data = shareInfo.getData();
                if (data != null) {
                    this.this$0.systemShare(data, this.$callback);
                }
            } else if (Intrinsics.areEqual(platform, "panel") && shareInfo.getData() != null) {
                ShareJsBridge shareJsBridge = this.this$0;
                WVCallBackContext wVCallBackContext = this.$callback;
                Intrinsics.checkNotNull(shareInfo);
                shareJsBridge.panelShare(shareInfo, wVCallBackContext);
            }
            return Unit.INSTANCE;
        }
    }

    public final Job share(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C212871(params, callback, this, null), 2, null);
        }
        return null;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareJsBridge$shareFile$1 */
    /* JADX INFO: compiled from: ShareJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareJsBridge$shareFile$1", m86453f = "ShareJsBridge.kt", m86454i = {}, m86455l = {70}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212881 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ WVCallBackContext $callback;
        final /* synthetic */ String $params;
        int label;
        final /* synthetic */ ShareJsBridge this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212881(String str, WVCallBackContext wVCallBackContext, ShareJsBridge shareJsBridge, Continuation<? super C212881> continuation) {
            super(2, continuation);
            this.$params = str;
            this.$callback = wVCallBackContext;
            this.this$0 = shareJsBridge;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212881(this.$params, this.$callback, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212881) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String fileName;
            String fileType;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShareFileData shareFileData = (ShareFileData) JSON.parseObject(this.$params, ShareFileData.class);
                    if (!shareFileData.isValid()) {
                        WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                        return Unit.INSTANCE;
                    }
                    String source = shareFileData.getSource();
                    if (source != null && !StringsKt__StringsJVMKt.isBlank(source) && (fileName = shareFileData.getFileName()) != null && !StringsKt__StringsJVMKt.isBlank(fileName) && (fileType = shareFileData.getFileType()) != null && !StringsKt__StringsJVMKt.isBlank(fileType)) {
                        ShareJsBridge shareJsBridge = this.this$0;
                        WVCallBackContext wVCallBackContext = this.$callback;
                        String source2 = shareFileData.getSource();
                        Intrinsics.checkNotNull(source2);
                        String fileName2 = shareFileData.getFileName();
                        Intrinsics.checkNotNull(fileName2);
                        String fileType2 = shareFileData.getFileType();
                        Intrinsics.checkNotNull(fileType2);
                        this.label = 1;
                        if (shareJsBridge.downloadAndSharePdf(wVCallBackContext, source2, fileName2, fileType2, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    WindVaneExtensionsKt.safeError$default(this.$callback, "invalid params!", null, null, 6, null);
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } catch (Exception e) {
                WindVaneExtensionsKt.safeError(this.$callback, e.getMessage());
            }
            return Unit.INSTANCE;
        }
    }

    public final Job shareFile(String params, WVCallBackContext callback) {
        if (callback != null) {
            return WindVaneExtensionsKt.launch$default(callback, Dispatchers.getIO(), null, new C212881(params, callback, this, null), 2, null);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadAndSharePdf(WVCallBackContext wVCallBackContext, String str, String str2, String str3, Continuation<? super Unit> continuation) {
        C212841 c212841;
        Context context;
        WVCallBackContext wVCallBackContext2;
        WVCallBackContext wVCallBackContext3;
        File file;
        String str4;
        File file2;
        String str5;
        Unit unit;
        if (continuation instanceof C212841) {
            c212841 = (C212841) continuation;
            int i = c212841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212841.label = i - Integer.MIN_VALUE;
            } else {
                c212841 = new C212841(continuation);
            }
        }
        Object obj = c212841.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212841.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            IWVWebView webview = wVCallBackContext.getWebview();
            context = webview != null ? webview.getContext() : null;
            if (context != null) {
                try {
                    file = new File(context.getFilesDir(), "shareFile");
                    if (!file.exists()) {
                        try {
                            file.mkdir();
                        } catch (Exception e) {
                            e = e;
                            wVCallBackContext3 = wVCallBackContext;
                            WindVaneExtensionsKt.safeError(wVCallBackContext3, e.getMessage());
                        }
                    }
                    deleteOldFiles(file);
                    wVCallBackContext2 = wVCallBackContext;
                } catch (Exception e2) {
                    e = e2;
                    wVCallBackContext2 = wVCallBackContext;
                }
                try {
                    c212841.L$0 = wVCallBackContext2;
                    str4 = str2;
                    c212841.L$1 = str4;
                    c212841.L$2 = str3;
                    c212841.L$3 = context;
                    c212841.L$4 = file;
                    c212841.label = 1;
                    Object objDownloadPdf = downloadPdf(str, c212841);
                    if (objDownloadPdf == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    file2 = file;
                    obj = objDownloadPdf;
                    wVCallBackContext3 = wVCallBackContext2;
                    str5 = str3;
                } catch (Exception e3) {
                    e = e3;
                    wVCallBackContext3 = wVCallBackContext2;
                    WindVaneExtensionsKt.safeError(wVCallBackContext3, e.getMessage());
                }
            } else {
                unit = null;
                wVCallBackContext3 = wVCallBackContext;
                if (unit == null) {
                    WindVaneExtensionsKt.safeError(wVCallBackContext3, (String) null);
                }
                return Unit.INSTANCE;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            file2 = (File) c212841.L$4;
            context = (Context) c212841.L$3;
            str5 = (String) c212841.L$2;
            str4 = (String) c212841.L$1;
            wVCallBackContext3 = (WVCallBackContext) c212841.L$0;
            try {
                ResultKt.throwOnFailure(obj);
            } catch (Exception e4) {
                e = e4;
                WindVaneExtensionsKt.safeError(wVCallBackContext3, e.getMessage());
            }
        }
        byte[] bArr = (byte[]) obj;
        if (bArr == null) {
            WindVaneExtensionsKt.safeError$default(wVCallBackContext3, "Failed to download file.", null, null, 6, null);
            return Unit.INSTANCE;
        }
        File file3 = new File(file2, str4 + '.' + str5);
        FileOutputStream fileOutputStream = new FileOutputStream(file3);
        try {
            fileOutputStream.write(bArr);
            Unit unit2 = Unit.INSTANCE;
            CloseableKt.closeFinally(fileOutputStream, null);
            Uri uriForFile = FileProvider.getUriForFile(context, "com.tmall.campus.ui.fileprovider", file3);
            Intrinsics.checkNotNullExpressionValue(uriForFile, "getUriForFile(...)");
            WindVaneExtensionsKt.safeSuccess(wVCallBackContext3, (JSONObject) null);
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("application/pdf");
            intent.putExtra("android.intent.extra.STREAM", uriForFile);
            intent.addFlags(1);
            context.startActivity(Intent.createChooser(intent, "Share PDF"));
            unit = Unit.INSTANCE;
            if (unit == null) {
            }
            return Unit.INSTANCE;
        } finally {
        }
    }

    public final void deleteOldFiles(File directory) {
        File[] fileArrListFiles = directory.listFiles();
        if (fileArrListFiles != null) {
            for (File file : fileArrListFiles) {
                if (file.isFile()) {
                    try {
                        file.delete();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareJsBridge$downloadPdf$2 */
    /* JADX INFO: compiled from: ShareJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0012\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareJsBridge$downloadPdf$2", m86453f = "ShareJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    @SourceDebugExtension({"SMAP\nShareJsBridge.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareJsBridge.kt\ncom/tmall/campus/and/share/ShareJsBridge$downloadPdf$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,179:1\n1#2:180\n*E\n"})
    public static final class C212852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super byte[]>, Object> {
        final /* synthetic */ String $fileUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212852(String str, Continuation<? super C212852> continuation) {
            super(2, continuation);
            this.$fileUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212852(this.$fileUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super byte[]> continuation) {
            return ((C212852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            HttpURLConnection httpURLConnection;
            Throwable th;
            ByteArrayOutputStream byteArrayOutputStream;
            byte[] bArr;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.$fileUrl).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
            } catch (IOException unused) {
                httpURLConnection = null;
            } catch (Throwable th2) {
                httpURLConnection = null;
                th = th2;
            }
            try {
                httpURLConnection.setRequestMethod("GET");
                httpURLConnection.connect();
                if (httpURLConnection.getResponseCode() != 200) {
                    throw new IOException("HTTP error code: " + httpURLConnection.getResponseCode());
                }
                InputStream inputStream = httpURLConnection.getInputStream();
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        bArr = new byte[2048];
                    } finally {
                    }
                } finally {
                }
                while (true) {
                    int i = inputStream.read(bArr);
                    if (i != -1) {
                        byteArrayOutputStream.write(bArr, 0, i);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        CloseableKt.closeFinally(byteArrayOutputStream, null);
                        CloseableKt.closeFinally(inputStream, null);
                        httpURLConnection.disconnect();
                        return byteArray;
                    }
                }
            } catch (IOException unused2) {
                if (httpURLConnection == null) {
                    return null;
                }
                httpURLConnection.disconnect();
                return null;
            } catch (Throwable th3) {
                th = th3;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        }
    }

    public final Object downloadPdf(String str, Continuation<? super byte[]> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C212852(str, null), continuation);
    }

    public final void systemShare(ShareData shareData, WVCallBackContext callback) {
        Context context = callback.getWebview().getContext();
        String webpageUrl = shareData.getWebpageUrl();
        if (webpageUrl != null) {
            ShareUtils shareUtils = ShareUtils.INSTANCE;
            Intrinsics.checkNotNull(context);
            shareUtils.shareText(context, webpageUrl);
        }
        WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.share.ShareJsBridge$panelShare$1 */
    /* JADX INFO: compiled from: ShareJsBridge.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.share.ShareJsBridge$panelShare$1", m86453f = "ShareJsBridge.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212861 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ ShareInfo $shareInfo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212861(Context context, ShareInfo shareInfo, Continuation<? super C212861> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$shareInfo = shareInfo;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212861(this.$context, this.$shareInfo, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212861) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            if (context != null) {
                new ShareView(context).setShareInfo(this.$shareInfo);
            }
            return Unit.INSTANCE;
        }
    }

    public final void panelShare(ShareInfo shareInfo, WVCallBackContext callback) {
        IWVWebView webview = callback.getWebview();
        WindVaneExtensionsKt.launch$default(callback, Dispatchers.getMain(), null, new C212861(webview != null ? webview.getContext() : null, shareInfo, null), 2, null);
        WindVaneExtensionsKt.safeSuccess(callback, (JSONObject) null);
    }
}
