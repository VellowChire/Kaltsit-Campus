package com.tmall.campus.p1499ui.widget.community;

import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.MD5Utils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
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
import kotlin.p1590io.ByteStreamsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CommunityResManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0018\u0010\u0010J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\r\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0011\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/ui/widget/community/CommunityResManager;", "", "", "", "urlList", "", "downloadImage", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "url", "filePath", "", "checkResource", "(Ljava/lang/String;Ljava/lang/String;)Z", "downloadImageRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAppDirs", "()V", "COMMUNITY_RESOURCE_PATH", "Ljava/lang/String;", "getCOMMUNITY_RESOURCE_PATH", "()Ljava/lang/String;", "Lkotlinx/coroutines/sync/Mutex;", "mutex", "Lkotlinx/coroutines/sync/Mutex;", "<init>", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCommunityResManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CommunityResManager.kt\ncom/tmall/campus/ui/widget/community/CommunityResManager\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,149:1\n107#2,10:150\n1549#3:160\n1620#3,3:161\n1855#3,2:164\n*S KotlinDebug\n*F\n+ 1 CommunityResManager.kt\ncom/tmall/campus/ui/widget/community/CommunityResManager\n*L\n27#1:150,10\n92#1:160\n92#1:161,3\n111#1:164,2\n*E\n"})
public final class CommunityResManager {

    @NotNull
    public static final CommunityResManager INSTANCE = new CommunityResManager();

    @NotNull
    public static final String COMMUNITY_RESOURCE_PATH = AppInfo.INSTANCE.getApplication().getFilesDir().getPath() + "/community_resource";

    @NotNull
    public static final Mutex mutex = MutexKt.Mutex$default(false, 1, null);

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.CommunityResManager$downloadImage$1 */
    /* JADX INFO: compiled from: CommunityResManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.CommunityResManager", m86453f = "CommunityResManager.kt", m86454i = {0, 0, 1}, m86455l = {155, 28}, m86456m = "downloadImage", m86457n = {"urlList", "$this$withLock_u24default$iv", "$this$withLock_u24default$iv"}, m86458s = {"L$0", "L$1", "L$0"})
    public static final class C229051 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C229051(Continuation<? super C229051> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return CommunityResManager.this.downloadImage(null, this);
        }
    }

    @NotNull
    public final String getCOMMUNITY_RESOURCE_PATH() {
        return COMMUNITY_RESOURCE_PATH;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object downloadImage(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) throws Throwable {
        C229051 c229051;
        Mutex mutex2;
        Throwable th;
        Mutex mutex3;
        if (continuation instanceof C229051) {
            c229051 = (C229051) continuation;
            int i = c229051.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c229051.label = i - Integer.MIN_VALUE;
            } else {
                c229051 = new C229051(continuation);
            }
        }
        Object obj = c229051.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c229051.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                mutex2 = mutex;
                c229051.L$0 = list;
                c229051.L$1 = mutex2;
                c229051.label = 1;
                if (mutex2.lock(null, c229051) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    mutex3 = (Mutex) c229051.L$0;
                    try {
                        ResultKt.throwOnFailure(obj);
                        Unit unit = Unit.INSTANCE;
                        mutex3.unlock(null);
                        return Unit.INSTANCE;
                    } catch (Throwable th2) {
                        th = th2;
                        mutex3.unlock(null);
                        throw th;
                    }
                }
                Mutex mutex4 = (Mutex) c229051.L$1;
                List<String> list2 = (List) c229051.L$0;
                ResultKt.throwOnFailure(obj);
                mutex2 = mutex4;
                list = list2;
            }
            CoroutineDispatcher io2 = Dispatchers.getIO();
            CommunityResManager$downloadImage$2$1 communityResManager$downloadImage$2$1 = new CommunityResManager$downloadImage$2$1(list, null);
            c229051.L$0 = mutex2;
            c229051.L$1 = null;
            c229051.label = 2;
            if (BuildersKt.withContext(io2, communityResManager$downloadImage$2$1, c229051) == coroutine_suspended) {
                return coroutine_suspended;
            }
            mutex3 = mutex2;
            Unit unit2 = Unit.INSTANCE;
            mutex3.unlock(null);
            return Unit.INSTANCE;
        } catch (Throwable th3) {
            Mutex mutex5 = mutex2;
            th = th3;
            mutex3 = mutex5;
            mutex3.unlock(null);
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.ui.widget.community.CommunityResManager$downloadImageRequest$2 */
    /* JADX INFO: compiled from: CommunityResManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.ui.widget.community.CommunityResManager$downloadImageRequest$2", m86453f = "CommunityResManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C229062 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C229062(String str, Continuation<? super C229062> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C229062(this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C229062) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            CommunityResManager communityResManager = CommunityResManager.INSTANCE;
            File file = new File(communityResManager.getCOMMUNITY_RESOURCE_PATH(), strMd5 + ".temp");
            File file2 = new File(communityResManager.getCOMMUNITY_RESOURCE_PATH(), strMd5);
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
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C229062(str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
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
        File file = new File(COMMUNITY_RESOURCE_PATH);
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }
}
