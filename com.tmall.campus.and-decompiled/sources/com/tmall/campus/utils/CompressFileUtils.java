package com.tmall.campus.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CompressFileUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J.\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u0006\u0010\n\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u000b¨\u0006\f"}, m86443d2 = {"Lcom/tmall/campus/utils/CompressFileUtils;", "", "()V", "compressFile", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "inputUris", "", "", "fileName", "(Landroid/content/Context;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class CompressFileUtils {

    @NotNull
    public static final CompressFileUtils INSTANCE = new CompressFileUtils();

    /* JADX INFO: renamed from: com.tmall.campus.utils.CompressFileUtils$compressFile$2 */
    /* JADX INFO: compiled from: CompressFileUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.utils.CompressFileUtils$compressFile$2", m86453f = "CompressFileUtils.kt", m86454i = {0, 0, 0, 0}, m86455l = {36}, m86456m = "invokeSuspend", m86457n = {"outputStream", "zipOutputStream", AtomString.ATOM_EXT_buffer, ContentProviderManager.PROVIDER_URI}, m86458s = {"L$0", "L$1", "L$2", "L$4"})
    @SourceDebugExtension({"SMAP\nCompressFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompressFileUtils.kt\ncom/tmall/campus/utils/CompressFileUtils$compressFile$2\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,75:1\n29#2:76\n29#2:77\n1#3:78\n*S KotlinDebug\n*F\n+ 1 CompressFileUtils.kt\ncom/tmall/campus/utils/CompressFileUtils$compressFile$2\n*L\n36#1:76\n43#1:77\n*E\n"})
    public static final class C230342 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $fileName;
        final /* synthetic */ List<String> $inputUris;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230342(List<String> list, Context context, String str, Continuation<? super C230342> continuation) {
            super(2, continuation);
            this.$inputUris = list;
            this.$context = context;
            this.$fileName = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230342(this.$inputUris, this.$context, this.$fileName, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C230342) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:107:0x0129 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:111:0x0154 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:113:0x0160 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0097 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:46:0x00d0  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x00d1 A[Catch: all -> 0x0028, Exception -> 0x011e, TryCatch #5 {all -> 0x0028, blocks: (B:6:0x0023, B:43:0x00c2, B:38:0x009e, B:40:0x00a6, B:44:0x00c5, B:47:0x00d1, B:49:0x00d9, B:50:0x00eb, B:67:0x011e), top: B:106:0x000b }] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x0124 A[Catch: all -> 0x0119, Exception -> 0x011c, TRY_ENTER, TRY_LEAVE, TryCatch #14 {Exception -> 0x011c, all -> 0x0119, blocks: (B:35:0x0091, B:37:0x0097, B:78:0x0138, B:62:0x0114, B:76:0x0134, B:77:0x0137, B:69:0x0124), top: B:125:0x0097 }] */
        /* JADX WARN: Removed duplicated region for block: B:73:0x012e A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #7 {Exception -> 0x0131, blocks: (B:71:0x0129, B:73:0x012e), top: B:107:0x0129 }] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0138 A[Catch: all -> 0x0119, Exception -> 0x011c, TRY_LEAVE, TryCatch #14 {Exception -> 0x011c, all -> 0x0119, blocks: (B:35:0x0091, B:37:0x0097, B:78:0x0138, B:62:0x0114, B:76:0x0134, B:77:0x0137, B:69:0x0124), top: B:125:0x0097 }] */
        /* JADX WARN: Removed duplicated region for block: B:91:0x0159 A[Catch: Exception -> 0x015c, TRY_LEAVE, TryCatch #9 {Exception -> 0x015c, blocks: (B:89:0x0154, B:91:0x0159), top: B:111:0x0154 }] */
        /* JADX WARN: Removed duplicated region for block: B:97:0x0165 A[Catch: Exception -> 0x0168, TRY_LEAVE, TryCatch #13 {Exception -> 0x0168, blocks: (B:95:0x0160, B:97:0x0165), top: B:113:0x0160 }] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00bf -> B:43:0x00c2). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00c5 -> B:45:0x00ce). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) throws Throwable {
            FileOutputStream fileOutputStream;
            ZipOutputStream zipOutputStream;
            byte[] bArr;
            Iterator<String> it;
            InputStream fileInputStream;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            InputStream inputStream = null;
            InputStream inputStream2 = null;
            zipOutputStream = null;
            zipOutputStream = null;
            zipOutputStream = null;
            ZipOutputStream zipOutputStream2 = null;
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    List<String> list = this.$inputUris;
                    if (list == null || list.isEmpty()) {
                        return Boxing.boxBoolean(false);
                    }
                    try {
                        OutputStream outputStreamOpenOutputStream = this.$context.getContentResolver().openOutputStream(Uri.fromFile(new File(this.$context.getExternalCacheDir(), this.$fileName)));
                        FileOutputStream fileOutputStream2 = outputStreamOpenOutputStream instanceof FileOutputStream ? (FileOutputStream) outputStreamOpenOutputStream : null;
                        try {
                            if (fileOutputStream2 == null) {
                                return Boxing.boxBoolean(false);
                            }
                            ZipOutputStream zipOutputStream3 = new ZipOutputStream(fileOutputStream2);
                            try {
                                fileOutputStream = fileOutputStream2;
                                zipOutputStream = zipOutputStream3;
                                bArr = new byte[4096];
                                it = this.$inputUris.iterator();
                                if (!it.hasNext()) {
                                }
                            } catch (Exception unused) {
                                fileOutputStream = fileOutputStream2;
                                zipOutputStream2 = zipOutputStream3;
                                Boolean boolBoxBoolean = Boxing.boxBoolean(false);
                                if (zipOutputStream2 != null) {
                                    try {
                                        zipOutputStream2.close();
                                    } catch (Exception unused2) {
                                        return boolBoxBoolean;
                                    }
                                }
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                }
                                return boolBoxBoolean;
                            } catch (Throwable th) {
                                fileOutputStream = fileOutputStream2;
                                th = th;
                                zipOutputStream2 = zipOutputStream3;
                                if (zipOutputStream2 != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                throw th;
                            }
                        } catch (Exception unused3) {
                            fileOutputStream = fileOutputStream2;
                        } catch (Throwable th2) {
                            fileOutputStream = fileOutputStream2;
                            th = th2;
                        }
                    } catch (Exception unused4) {
                        fileOutputStream = null;
                    } catch (Throwable th3) {
                        th = th3;
                        fileOutputStream = null;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    String next = (String) this.L$4;
                    it = (Iterator) this.L$3;
                    bArr = (byte[]) this.L$2;
                    zipOutputStream = (ZipOutputStream) this.L$1;
                    fileOutputStream = (FileOutputStream) this.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        String name = (String) obj;
                        if (name != null) {
                            if (FileUtils.INSTANCE.isStringAValidUri(next)) {
                                ContentResolver contentResolver = this.$context.getContentResolver();
                                Uri uri = Uri.parse(next);
                                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                                fileInputStream = contentResolver.openInputStream(uri);
                            } else {
                                fileInputStream = new FileInputStream(new File(next));
                            }
                            if (fileInputStream != null) {
                                try {
                                    zipOutputStream.putNextEntry(new ZipEntry(name));
                                    while (true) {
                                        int i2 = fileInputStream.read(bArr);
                                        if (i2 == -1) {
                                            break;
                                        }
                                        zipOutputStream.write(bArr, 0, i2);
                                    }
                                    zipOutputStream.closeEntry();
                                    fileInputStream.close();
                                } catch (Exception unused5) {
                                    inputStream2 = fileInputStream;
                                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                                    if (inputStream2 != null) {
                                    }
                                    if (zipOutputStream != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    return boolBoxBoolean2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    inputStream = fileInputStream;
                                    if (inputStream != null) {
                                        inputStream.close();
                                    }
                                    throw th;
                                }
                            }
                        }
                        if (!it.hasNext()) {
                            try {
                                next = it.next();
                                FileUtils fileUtils = FileUtils.INSTANCE;
                                if (fileUtils.isStringAValidUri(next)) {
                                    Context context = this.$context;
                                    Uri uri2 = Uri.parse(next);
                                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                                    this.L$0 = fileOutputStream;
                                    this.L$1 = zipOutputStream;
                                    this.L$2 = bArr;
                                    this.L$3 = it;
                                    this.L$4 = next;
                                    this.label = 1;
                                    obj = fileUtils.getFileNameFromUri(context, uri2, this);
                                    if (obj == coroutine_suspended) {
                                        return coroutine_suspended;
                                    }
                                    String name2 = (String) obj;
                                    if (name2 != null) {
                                    }
                                    if (!it.hasNext()) {
                                        Boolean boolBoxBoolean3 = Boxing.boxBoolean(true);
                                        if (zipOutputStream != null) {
                                            try {
                                                zipOutputStream.close();
                                            } catch (Exception unused6) {
                                            }
                                        }
                                        if (fileOutputStream != null) {
                                            fileOutputStream.close();
                                        }
                                        return boolBoxBoolean3;
                                    }
                                } else {
                                    name2 = new File(next).getName();
                                    if (name2 != null) {
                                    }
                                    if (!it.hasNext()) {
                                    }
                                }
                            } catch (Exception unused7) {
                                zipOutputStream2 = zipOutputStream;
                                try {
                                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                                    if (zipOutputStream2 != null) {
                                    }
                                    if (fileOutputStream != null) {
                                    }
                                    return boolBoxBoolean4;
                                } catch (Throwable th5) {
                                    th = th5;
                                    if (zipOutputStream2 != null) {
                                        try {
                                            zipOutputStream2.close();
                                        } catch (Exception unused8) {
                                            throw th;
                                        }
                                    }
                                    if (fileOutputStream != null) {
                                        fileOutputStream.close();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                zipOutputStream2 = zipOutputStream;
                                if (zipOutputStream2 != null) {
                                }
                                if (fileOutputStream != null) {
                                }
                                throw th;
                            }
                        }
                    } catch (Exception unused9) {
                        Boolean boolBoxBoolean22 = Boxing.boxBoolean(false);
                        if (inputStream2 != null) {
                            inputStream2.close();
                        }
                        if (zipOutputStream != null) {
                            try {
                                zipOutputStream.close();
                            } catch (Exception unused10) {
                                return boolBoxBoolean22;
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        return boolBoxBoolean22;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
    }

    @Nullable
    public final Object compressFile(@NotNull Context context, @Nullable List<String> list, @NotNull String str, @NotNull Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230342(list, context, str, null), continuation);
    }
}
