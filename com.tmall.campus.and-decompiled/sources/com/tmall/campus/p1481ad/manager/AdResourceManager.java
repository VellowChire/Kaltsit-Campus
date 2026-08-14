package com.tmall.campus.p1481ad.manager;

import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.MD5Utils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.ByteStreamsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AdResourceManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001d\u0010\u0015J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u001b\u0010\n\u001a\u00020\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0016\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/ad/manager/AdResourceManager;", "", "", "", "urlList", "", "downloadImage", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "", "checkAtLeastOneResource", "(Ljava/util/List;)Z", "url", "filePath", "checkResource", "(Ljava/lang/String;Ljava/lang/String;)Z", "downloadImageRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteOldFile", "(Ljava/util/List;)V", "createAppDirs", "()V", "AD_BASE_PATH", "Ljava/lang/String;", "getAD_BASE_PATH", "()Ljava/lang/String;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "<init>", "campus_ad_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nAdResourceManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdResourceManager.kt\ncom/tmall/campus/ad/manager/AdResourceManager\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,155:1\n107#2,10:156\n1549#3:166\n1620#3,3:167\n1855#3,2:170\n*S KotlinDebug\n*F\n+ 1 AdResourceManager.kt\ncom/tmall/campus/ad/manager/AdResourceManager\n*L\n29#1:156,10\n98#1:166\n98#1:167,3\n117#1:170,2\n*E\n"})
public final class AdResourceManager {

    @NotNull
    public static final AdResourceManager INSTANCE = new AdResourceManager();

    @NotNull
    public static final String AD_BASE_PATH = AppInfo.INSTANCE.getApplication().getFilesDir().getPath() + "/ad_resource";

    @NotNull
    public static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.tmall.campus.ad.manager.AdResourceManager$downloadImage$1 */
    /* JADX INFO: compiled from: AdResourceManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.manager.AdResourceManager", m86453f = "AdResourceManager.kt", m86454i = {0, 0, 1}, m86455l = {161, 30}, m86456m = "downloadImage", m86457n = {"urlList", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m86458s = {"L$0", "L$1", "L$0"})
    public static final class C210951 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C210951(Continuation<? super C210951> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return AdResourceManager.this.downloadImage(null, this);
        }
    }

    @NotNull
    public final String getAD_BASE_PATH() {
        return AD_BASE_PATH;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadImage(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C210951 c210951;
        Mutex mutex2;
        Throwable th;
        Mutex mutex3;
        if (continuation instanceof C210951) {
            c210951 = (C210951) continuation;
            int i = c210951.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c210951.label = i - Integer.MIN_VALUE;
            } else {
                c210951 = new C210951(continuation);
            }
        }
        Object obj = c210951.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c210951.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex2 = mutex;
                c210951.L$0 = list;
                c210951.L$1 = mutex2;
                c210951.label = 1;
                if (mutex2.lock(null, c210951) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex3 = (Mutex) c210951.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        mutex3.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex3.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex4 = (Mutex) c210951.L$1;
                List<String> list2 = (List) c210951.L$0;
                ResultKt.throwOnFailure(obj);
                mutex2 = mutex4;
                list = list2;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            AdResourceManager$downloadImage$2$1 adResourceManager$downloadImage$2$1 = new AdResourceManager$downloadImage$2$1(list, null);
            c210951.L$0 = mutex2;
            c210951.L$1 = null;
            c210951.label = 2;
            Object objWithContext = BuildersKt.withContext(io2, adResourceManager$downloadImage$2$1, c210951);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
            Mutex mutex5 = mutex2;
            obj = objWithContext;
            mutex3 = mutex5;
            mutex3.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            Mutex mutex6 = mutex2;
            th = th3;
            mutex3 = mutex6;
            mutex3.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ad.manager.AdResourceManager$downloadImageRequest$2 */
    /* JADX INFO: compiled from: AdResourceManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ad.manager.AdResourceManager$downloadImageRequest$2", m86453f = "AdResourceManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C210972 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C210972(String str, Continuation<? super C210972> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C210972(this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C210972) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:47:0x00b4  */
        /* JADX WARN: Removed duplicated region for block: B:49:0x00b9  */
        /* JADX WARN: Removed duplicated region for block: B:51:0x00be  */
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
            String strMd5 = MD5Utils.INSTANCE.md5(this.$url);
            AdResourceManager adResourceManager = AdResourceManager.INSTANCE;
            File file = new File(adResourceManager.getAD_BASE_PATH(), strMd5 + ".temp");
            File file2 = new File(adResourceManager.getAD_BASE_PATH(), strMd5);
            InputStream inputStream = null;
            try {
                URLConnection uRLConnectionOpenConnection = new URL(this.$url).openConnection();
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
                Unit unit = Unit.INSTANCE;
                httpURLConnection.disconnect();
                return unit;
            }
            InputStream inputStream2 = httpURLConnection.getInputStream();
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    ByteStreamsKt.copyTo$default(inputStream2, fileOutputStream, 0, 2, null);
                    if (inputStream2 != null) {
                        inputStream2.close();
                    }
                    fileOutputStream.close();
                    httpURLConnection.disconnect();
                    if (file.exists()) {
                        file.renameTo(file2);
                    }
                } catch (Exception e3) {
                    e = e3;
                    inputStream = inputStream2;
                    try {
                        e.printStackTrace();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                    } catch (Throwable th3) {
                        th = th3;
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
                } catch (Throwable th4) {
                    th = th4;
                    inputStream = inputStream2;
                    if (inputStream != null) {
                    }
                    if (fileOutputStream != null) {
                    }
                    if (httpURLConnection != null) {
                    }
                    throw th;
                }
            } catch (Exception e4) {
                e = e4;
                fileOutputStream = null;
            } catch (Throwable th5) {
                th = th5;
                fileOutputStream = null;
            }
            return Unit.INSTANCE;
        }
    }

    public final Object downloadImageRequest(String str, Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C210972(str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: Exception -> 0x003c, TRY_LEAVE, TryCatch #0 {Exception -> 0x003c, blocks: (B:2:0x0000, B:5:0x000e, B:8:0x0015, B:9:0x0026, B:11:0x002c, B:14:0x003e, B:16:0x0043, B:18:0x004b, B:20:0x0055, B:22:0x0068), top: B:27:0x0000 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void deleteOldFile(List<String> list) {
        File[] fileArrListFiles;
        try {
            File file = new File(AD_BASE_PATH);
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
                List<String> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(MD5Utils.INSTANCE.md5((String) it.next()));
                }
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        if (arrayList.contains(file2.getName())) {
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt__StringsJVMKt.endsWith$default(name, ".temp", false, 2, null)) {
                                file2.delete();
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final boolean checkAtLeastOneResource(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (FileUtils.INSTANCE.checkFileExist(new File(AD_BASE_PATH, MD5Utils.INSTANCE.md5((String) it.next())))) {
                return true;
            }
        }
        return false;
    }

    public final boolean checkResource(@NotNull String url, @NotNull String filePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            File file = new File(filePath, MD5Utils.INSTANCE.md5(url));
            if (!FileUtils.INSTANCE.checkFileExist(file)) {
                return false;
            }
            if (file.length() != 0) {
                return true;
            }
            file.delete();
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    public final void createAppDirs() {
        File file = new File(AD_BASE_PATH);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }
}
