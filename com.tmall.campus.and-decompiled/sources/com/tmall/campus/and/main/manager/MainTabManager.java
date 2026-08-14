package com.tmall.campus.and.main.manager;

import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.orange.util.MD5Util;
import com.tmall.campus.and.main.MainActivityViewModel;
import com.tmall.campus.and.main.MainTabDataCheck;
import com.tmall.campus.and.main.bean.MainTabUpdateEvent;
import com.tmall.campus.and.main.mapper.MainTabMapper;
import com.tmall.campus.and.main.track.MainTabTracker;
import com.tmall.campus.apicenter.bean.BaseResponse;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.community.CommunityUtils;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.home.api.MainRepository;
import com.tmall.campus.home.bean.MainTabInfo;
import com.tmall.campus.home.bean.MainTabResource;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.MD5Utils;
import com.tmall.campus.utils.p1502kv.KVPreferences;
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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.ByteStreamsKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MainTabManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b*\u0010%J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\u000b\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000e\u001a\u00020\r2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\r¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0005H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001c\u001a\u00020\r¢\u0006\u0004\b\u001c\u0010\u0015J\r\u0010\u001d\u001a\u00020\r¢\u0006\u0004\b\u001d\u0010\u0015J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0003H\u0082@¢\u0006\u0004\b\u001e\u0010\u001fJ\u001d\u0010 \u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b \u0010!J\u001a\u0010\"\u001a\u00020\r2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0082@¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0004\b$\u0010%R\u0017\u0010&\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m86443d2 = {"Lcom/tmall/campus/and/main/manager/MainTabManager;", "", "", "", "urlList", "", "downloadImage", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "list", "Lcom/tmall/campus/home/bean/MainTabResource;", "data", "resourcePrepare", "(Ljava/util/List;Lcom/tmall/campus/home/bean/MainTabResource;)V", "", "checkCompleteResource", "(Ljava/util/List;)Z", "url", "filePath", "checkResource", "(Ljava/lang/String;Ljava/lang/String;)Z", "tabBarSwitch", "()Z", "Lcom/tmall/campus/home/bean/MainTabInfo;", "tabData", "isValidTime", "(Lcom/tmall/campus/home/bean/MainTabInfo;)Z", "loadMainTabInfo", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "enableCommunityTab", "enableWdTab", "downloadImageRequest", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteOldFile", "(Ljava/util/List;)V", "compareCache", "(Lcom/tmall/campus/home/bean/MainTabResource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createAppDirs", "()V", "TAB_BASE_PATH", "Ljava/lang/String;", "getTAB_BASE_PATH", "()Ljava/lang/String;", "<init>", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMainTabManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabManager.kt\ncom/tmall/campus/and/main/manager/MainTabManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n1549#2:252\n1620#2,3:253\n1855#2,2:256\n*S KotlinDebug\n*F\n+ 1 MainTabManager.kt\ncom/tmall/campus/and/main/manager/MainTabManager\n*L\n110#1:252\n110#1:253,3\n140#1:256,2\n*E\n"})
public final class MainTabManager {

    @NotNull
    public static final MainTabManager INSTANCE = new MainTabManager();

    @NotNull
    public static final String TAB_BASE_PATH = AppInfo.INSTANCE.getApplication().getFilesDir().getPath() + "/tab_resource";

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.MainTabManager$loadMainTabInfo$1 */
    /* JADX INFO: compiled from: MainTabManager.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.MainTabManager", m86453f = "MainTabManager.kt", m86454i = {0, 1, 1}, m86455l = {204, 207}, m86456m = "loadMainTabInfo", m86457n = {"this", "this", "response"}, m86458s = {"L$0", "L$0", "L$1"})
    public static final class C212781 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C212781(Continuation<? super C212781> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return MainTabManager.this.loadMainTabInfo(this);
        }
    }

    @NotNull
    public final String getTAB_BASE_PATH() {
        return TAB_BASE_PATH;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.MainTabManager$downloadImage$2 */
    /* JADX INFO: compiled from: MainTabManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.MainTabManager$downloadImage$2", m86453f = "MainTabManager.kt", m86454i = {0}, m86455l = {51}, m86456m = "invokeSuspend", m86457n = {"url"}, m86458s = {"L$1"})
    @SourceDebugExtension({"SMAP\nMainTabManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabManager.kt\ncom/tmall/campus/and/main/manager/MainTabManager$downloadImage$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,251:1\n1855#2,2:252\n*S KotlinDebug\n*F\n+ 1 MainTabManager.kt\ncom/tmall/campus/and/main/manager/MainTabManager$downloadImage$2\n*L\n45#1:252,2\n*E\n"})
    public static final class C212762 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
        final /* synthetic */ List<String> $urlList;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212762(List<String> list, Continuation<? super C212762> continuation) {
            super(2, continuation);
            this.$urlList = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212762(this.$urlList, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Job> continuation) {
            return ((C212762) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:13:0x0032). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Iterator it;
            String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MainTabManager.INSTANCE.createAppDirs();
                it = this.$urlList.iterator();
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) this.L$1;
                it = (Iterator) this.L$0;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e) {
                    MainTabTracker.INSTANCE.warn("resourceRS", 1702, "TabBar resource Download failed! url:" + str);
                    e.printStackTrace();
                }
            }
            while (it.hasNext()) {
                str = (String) it.next();
                MainTabManager mainTabManager = MainTabManager.INSTANCE;
                if (!mainTabManager.checkResource(str, mainTabManager.getTAB_BASE_PATH())) {
                    this.L$0 = it;
                    this.L$1 = str;
                    this.label = 1;
                    if (mainTabManager.downloadImageRequest(str, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new AnonymousClass2(this.$urlList, null), 3, null);
        }

        /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.MainTabManager$downloadImage$2$2, reason: invalid class name */
        /* JADX INFO: compiled from: MainTabManager.kt */
        @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
        @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.MainTabManager$downloadImage$2$2", m86453f = "MainTabManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
        public static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ List<String> $urlList;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(List<String> list, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.$urlList = list;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.$urlList, continuation);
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
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    MainTabManager.INSTANCE.deleteOldFile(this.$urlList);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Nullable
    public final Object downloadImage(@NotNull List<String> list, @NotNull Continuation<? super Unit> continuation) {
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C212762(list, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.MainTabManager$downloadImageRequest$2 */
    /* JADX INFO: compiled from: MainTabManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.MainTabManager$downloadImageRequest$2", m86453f = "MainTabManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212772 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212772(String str, Continuation<? super C212772> continuation) {
            super(2, continuation);
            this.$url = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212772(this.$url, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212772) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
            MainTabManager mainTabManager = MainTabManager.INSTANCE;
            File file = new File(mainTabManager.getTAB_BASE_PATH(), strMd5 + ".temp");
            File file2 = new File(mainTabManager.getTAB_BASE_PATH(), strMd5);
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
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C212772(str, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final void deleteOldFile(List<String> list) {
        File[] fileArrListFiles;
        File file = new File(TAB_BASE_PATH);
        if (file.exists() && (fileArrListFiles = file.listFiles()) != null) {
            List<String> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(MD5Utils.INSTANCE.md5((String) it.next()));
            }
            for (File file2 : fileArrListFiles) {
                try {
                    if (file2.isFile()) {
                        if (arrayList.contains(file2.getName())) {
                            String name = file2.getName();
                            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                            if (StringsKt__StringsJVMKt.endsWith$default(name, ".temp", false, 2, null)) {
                                file2.delete();
                            }
                        } else {
                            file2.delete();
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public final void resourcePrepare(@NotNull List<String> list, @Nullable MainTabResource data) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (checkCompleteResource(list)) {
            KVPreferences.INSTANCE.put("main_tab_config", JSON.toJSONString(data));
        }
    }

    public final boolean checkCompleteResource(@NotNull List<String> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (!FileUtils.INSTANCE.checkFileExist(new File(TAB_BASE_PATH, MD5Util.md5((String) it.next())))) {
                return false;
            }
        }
        return true;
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

    public final boolean tabBarSwitch() {
        return ConfigUtils.readBoolConfig("enable_main_tab_config", true);
    }

    public final boolean isValidTime(@Nullable MainTabInfo tabData) {
        String endTime;
        String endTime2;
        if (tabData != null) {
            try {
                endTime = tabData.getEndTime();
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            endTime = null;
        }
        if (endTime != null && !StringsKt__StringsJVMKt.isBlank(endTime) && tabData != null && (endTime2 = tabData.getEndTime()) != null) {
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(endTime2);
            if ((longOrNull != null ? longOrNull.longValue() : 0L) > System.currentTimeMillis()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadMainTabInfo(@NotNull Continuation<? super Unit> continuation) {
        C212781 c212781;
        MainTabManager mainTabManager;
        BaseResponse baseResponse;
        MainTabManager mainTabManager2;
        List<MainTabResource.MainTabData> resourceFrameList;
        MainTabResource.MainTabData mainTabData;
        if (continuation instanceof C212781) {
            c212781 = (C212781) continuation;
            int i = c212781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212781.label = i - Integer.MIN_VALUE;
            } else {
                c212781 = new C212781(continuation);
            }
        }
        Object mainTabConfigure = c212781.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212781.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(mainTabConfigure);
            if (!tabBarSwitch()) {
                KVPreferences.INSTANCE.remove("main_tab_config");
                return Unit.INSTANCE;
            }
            String stringConfig = ConfigUtils.readStringConfig("campus_main_tab_resourceId", MainActivityViewModel.INSTANCE.getRESOURCEID());
            MainRepository mainRepository = MainRepository.INSTANCE;
            c212781.L$0 = this;
            c212781.label = 1;
            mainTabConfigure = mainRepository.getMainTabConfigure(stringConfig, MUSConfig.ANDROID, c212781);
            if (mainTabConfigure == coroutine_suspended) {
                return coroutine_suspended;
            }
            mainTabManager = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                baseResponse = (BaseResponse) c212781.L$1;
                mainTabManager2 = (MainTabManager) c212781.L$0;
                ResultKt.throwOnFailure(mainTabConfigure);
                if (((Boolean) mainTabConfigure).booleanValue()) {
                    MainTabDataCheck mainTabDataCheck = MainTabDataCheck.INSTANCE;
                    Object data = baseResponse.getData();
                    Intrinsics.checkNotNull(data);
                    if (mainTabDataCheck.checkTabConfig((MainTabResource) data)) {
                        KVPreferences.INSTANCE.put("main_tab_config", JSON.toJSONString(baseResponse.getData()));
                    } else {
                        KVPreferences.INSTANCE.remove("main_tab_config");
                    }
                    LiveEventBus.send$default(LiveEventBus.INSTANCE, new MainTabUpdateEvent(), false, false, 6, null);
                } else {
                    MainTabResource mainTabResource = (MainTabResource) baseResponse.getData();
                    if (mainTabManager2.checkCompleteResource(MainTabMapper.INSTANCE.getTabResourceUrl((mainTabResource == null || (resourceFrameList = mainTabResource.getResourceFrameList()) == null || (mainTabData = (MainTabResource.MainTabData) CollectionsKt___CollectionsKt.firstOrNull((List) resourceFrameList)) == null) ? null : mainTabData.getPlanData()))) {
                        MainTabDataCheck mainTabDataCheck2 = MainTabDataCheck.INSTANCE;
                        Object data2 = baseResponse.getData();
                        Intrinsics.checkNotNull(data2);
                        if (!mainTabDataCheck2.checkTabConfig((MainTabResource) data2)) {
                            LiveEventBus.send$default(LiveEventBus.INSTANCE, new MainTabUpdateEvent(), false, false, 6, null);
                        }
                    }
                }
                return Unit.INSTANCE;
            }
            mainTabManager = (MainTabManager) c212781.L$0;
            ResultKt.throwOnFailure(mainTabConfigure);
        }
        BaseResponse baseResponse2 = (BaseResponse) mainTabConfigure;
        if (baseResponse2 != null && baseResponse2.getIsSuccessful() && baseResponse2.getData() != null) {
            MainTabTracker.INSTANCE.info("configRQ", 1700, new String[0]);
            MainTabResource mainTabResource2 = (MainTabResource) baseResponse2.getData();
            c212781.L$0 = mainTabManager;
            c212781.L$1 = baseResponse2;
            c212781.label = 2;
            Object objCompareCache = mainTabManager.compareCache(mainTabResource2, c212781);
            if (objCompareCache == coroutine_suspended) {
                return coroutine_suspended;
            }
            baseResponse = baseResponse2;
            mainTabConfigure = objCompareCache;
            mainTabManager2 = mainTabManager;
            if (((Boolean) mainTabConfigure).booleanValue()) {
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.MainTabManager$compareCache$2 */
    /* JADX INFO: compiled from: MainTabManager.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.MainTabManager$compareCache$2", m86453f = "MainTabManager.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212752 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ MainTabResource $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212752(MainTabResource mainTabResource, Continuation<? super C212752> continuation) {
            super(2, continuation);
            this.$data = mainTabResource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212752(this.$data, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C212752) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            boolean z;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String str = (String) KVPreferences.INSTANCE.get("main_tab_config", "");
            if (str.length() > 0) {
                z = Intrinsics.areEqual(JSON.toJSONString(this.$data), str);
            }
            return Boxing.boxBoolean(z);
        }
    }

    public final Object compareCache(MainTabResource mainTabResource, Continuation<? super Boolean> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C212752(mainTabResource, null), continuation);
    }

    public final boolean enableCommunityTab() {
        CommunityUtils communityUtils = CommunityUtils.INSTANCE;
        return communityUtils.enableCommunityModule() && communityUtils.containsCommunityTab();
    }

    public final boolean enableWdTab() {
        return ConfigUtils.readBoolConfig("mall_switch_enable", true);
    }

    public final void createAppDirs() {
        File file = new File(TAB_BASE_PATH);
        if (file.exists()) {
            return;
        }
        try {
            file.mkdirs();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
