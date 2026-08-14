package com.tmall.campus.community.publish;

import android.graphics.BitmapFactory;
import android.util.Log;
import com.alibaba.fastjson.asm.Opcodes;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.PostUtils;
import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.community.post.bean.MediaItemMapper;
import com.tmall.campus.community.post.bean.PostPaidContent;
import com.tmall.campus.community.post.bean.PostRequest;
import com.tmall.campus.fileuploader.FileUploader;
import com.tmall.campus.fileuploader.OssResult;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ContinuationExtensionsKt;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.video.VideoCompress;
import com.tmall.campus.video.VideoUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.FilesKt__UtilsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: PublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b$\u0010%J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0086@¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\t\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0086@¢\u0006\u0004\b\t\u0010\nJ$\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00070\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00070\u000bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ,\u0010\u0011\u001a\u0016\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00102\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0011\u0010\nJ!\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0012\u001a\u00020\u0007¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00132\u0006\u0010\u000f\u001a\u00020\u0007H\u0086@¢\u0006\u0004\b\u0017\u0010\nJ\u0018\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0086@¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0002¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006&"}, m86443d2 = {"Lcom/tmall/campus/community/publish/PublishHelper;", "", "Lcom/tmall/campus/community/post/bean/PostRequest;", "postLocalRequest", "", "uploadMediaFile", "(Lcom/tmall/campus/community/post/bean/PostRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "coverFilePath", "uploadCoverPic", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "inputFilePaths", "transcodeVideo", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "filePath", "Lkotlin/Triple;", "compressVideo", FileProvider.ATTR_PATH, "Lkotlin/Pair;", "", "getWHParam", "(Ljava/lang/String;)Lkotlin/Pair;", "doUpload", "Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;", "customPostLocalRequest", "uploadPaidContentFile", "(Lcom/tmall/campus/community/post/bean/CustomPostLocalRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transcodeVideoPath", "compressVideoPath", "", "deleteTempFile", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Lcom/tmall/campus/community/post/bean/MediaItemMapper;", "mediaItemMapper", "Lcom/tmall/campus/community/post/bean/MediaItemMapper;", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPublishHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishHelper.kt\ncom/tmall/campus/community/publish/PublishHelper\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,274:1\n314#2,11:275\n314#2,11:286\n*S KotlinDebug\n*F\n+ 1 PublishHelper.kt\ncom/tmall/campus/community/publish/PublishHelper\n*L\n195#1:275,11\n247#1:286,11\n*E\n"})
public final class PublishHelper {

    @NotNull
    public static final PublishHelper INSTANCE = new PublishHelper();

    @NotNull
    public static final MediaItemMapper mediaItemMapper = new MediaItemMapper();

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.PublishHelper$uploadCoverPic$1 */
    /* JADX INFO: compiled from: PublishHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper", m86453f = "PublishHelper.kt", m86454i = {0}, m86455l = {Opcodes.RET}, m86456m = "uploadCoverPic", m86457n = {"coverFilePath"}, m86458s = {"L$0"})
    public static final class C218841 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C218841(Continuation<? super C218841> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublishHelper.this.uploadCoverPic(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.PublishHelper$uploadPaidContentFile$1 */
    /* JADX INFO: compiled from: PublishHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper", m86453f = "PublishHelper.kt", m86454i = {0, 0}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME}, m86456m = "uploadPaidContentFile", m86457n = {"customPostLocalRequest", AdvanceSetting.NETWORK_TYPE}, m86458s = {"L$0", "L$1"})
    public static final class C218861 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        public C218861(Continuation<? super C218861> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PublishHelper.this.uploadPaidContentFile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.publish.PublishHelper$uploadMediaFile$2 */
    /* JADX INFO: compiled from: PublishHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper$uploadMediaFile$2", m86453f = "PublishHelper.kt", m86454i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 2, 2, 2}, m86455l = {MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK, MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK, MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK}, m86456m = "invokeSuspend", m86457n = {"mediaList", "successFiles", "audioMediaItem", "videoUploadResults", "audioResult", "destination$iv$iv", "mediaList", "successFiles", "audioMediaItem", "audioResult", "mediaList", "successFiles", "audioMediaItem"}, m86458s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
    @SourceDebugExtension({"SMAP\nPublishHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishHelper.kt\ncom/tmall/campus/community/publish/PublishHelper$uploadMediaFile$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n766#2:275\n857#2,2:276\n766#2:279\n857#2,2:280\n1549#2:282\n1620#2,3:283\n1603#2,9:286\n1855#2:295\n1856#2:297\n1612#2:298\n1726#2,3:299\n766#2:302\n857#2,2:303\n1002#2,2:305\n1#3:278\n1#3:296\n*S KotlinDebug\n*F\n+ 1 PublishHelper.kt\ncom/tmall/campus/community/publish/PublishHelper$uploadMediaFile$2\n*L\n54#1:275\n54#1:276,2\n56#1:279\n56#1:280,2\n60#1:282\n60#1:283,3\n146#1:286,9\n146#1:295\n146#1:297\n146#1:298\n147#1:299,3\n150#1:302\n150#1:303,2\n153#1:305,2\n146#1:296\n*E\n"})
    public static final class C218852 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
        final /* synthetic */ PostRequest $postLocalRequest;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C218852(PostRequest postRequest, Continuation<? super C218852> continuation) {
            super(2, continuation);
            this.$postLocalRequest = postRequest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            C218852 c218852 = new C218852(this.$postLocalRequest, continuation);
            c218852.L$0 = obj;
            return c218852;
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
            return ((C218852) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:103:0x02b8  */
        /* JADX WARN: Removed duplicated region for block: B:59:0x01d3  */
        /* JADX WARN: Removed duplicated region for block: B:64:0x01f5  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x01f9  */
        /* JADX WARN: Removed duplicated region for block: B:73:0x0229 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x022a  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x0246 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x0247  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x025f  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0269  */
        /* JADX WARN: Removed duplicated region for block: B:92:0x027e  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x0285  */
        /* JADX WARN: Removed duplicated region for block: B:95:0x0288  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:60:0x01ee -> B:62:0x01f1). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(@NotNull Object obj) {
            CopyOnWriteArrayList copyOnWriteArrayList;
            CopyOnWriteArrayList copyOnWriteArrayList2;
            CopyOnWriteArrayList copyOnWriteArrayList3;
            CopyOnWriteArrayList copyOnWriteArrayList4;
            CopyOnWriteArrayList copyOnWriteArrayList5;
            Ref.ObjectRef objectRef;
            ArrayList arrayList;
            Deferred deferredAsync$default;
            Deferred deferredAsync$default2;
            Ref.ObjectRef objectRef2;
            Deferred deferred;
            Iterator it;
            Deferred deferred2;
            Collection collection;
            Ref.ObjectRef objectRef3;
            CopyOnWriteArrayList copyOnWriteArrayList6;
            CopyOnWriteArrayList copyOnWriteArrayList7;
            List listEmptyList;
            Deferred deferred3;
            List list;
            Object objAwait;
            Ref.ObjectRef objectRef4;
            CopyOnWriteArrayList copyOnWriteArrayList8;
            CopyOnWriteArrayList copyOnWriteArrayList9;
            Object objAwait2;
            Collection collection2;
            Ref.ObjectRef objectRef5;
            CopyOnWriteArrayList copyOnWriteArrayList10;
            List listPlus;
            Iterator it2;
            boolean z;
            List mutableList;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            ArrayList arrayList2 = null;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                copyOnWriteArrayList = new CopyOnWriteArrayList();
                copyOnWriteArrayList2 = new CopyOnWriteArrayList();
                List<MediaFile> mediaFiles = this.$postLocalRequest.getMediaFiles();
                MediaFile audioFile = this.$postLocalRequest.getAudioFile();
                Ref.ObjectRef objectRef6 = new Ref.ObjectRef();
                List<MediaFile> list2 = mediaFiles;
                if ((list2 == null || list2.isEmpty()) && audioFile == null) {
                    return Boxing.boxBoolean(true);
                }
                if (mediaFiles != null) {
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj2 : mediaFiles) {
                        if (Intrinsics.areEqual(((MediaFile) obj2).getMimeType(), "image")) {
                            arrayList3.add(obj2);
                        }
                    }
                    copyOnWriteArrayList3 = new CopyOnWriteArrayList(arrayList3);
                } else {
                    copyOnWriteArrayList3 = null;
                }
                if (mediaFiles != null) {
                    ArrayList arrayList4 = new ArrayList();
                    for (Object obj3 : mediaFiles) {
                        if (Intrinsics.areEqual(((MediaFile) obj3).getMimeType(), "video")) {
                            arrayList4.add(obj3);
                        }
                    }
                    copyOnWriteArrayList4 = new CopyOnWriteArrayList(arrayList4);
                } else {
                    copyOnWriteArrayList4 = null;
                }
                PublishLogger publishLogger = PublishLogger.INSTANCE;
                String[] strArr = new String[2];
                strArr[0] = "uploadMediaFile";
                StringBuilder sb = new StringBuilder();
                sb.append("imageSize: ");
                sb.append(copyOnWriteArrayList3 != null ? Boxing.boxInt(copyOnWriteArrayList3.size()) : null);
                sb.append(" videoSize: ");
                sb.append(copyOnWriteArrayList4 != null ? Boxing.boxInt(copyOnWriteArrayList4.size()) : null);
                strArr[1] = sb.toString();
                publishLogger.reportProcess(strArr);
                if (copyOnWriteArrayList3 != null) {
                    ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(copyOnWriteArrayList3, 10));
                    Iterator it3 = copyOnWriteArrayList3.iterator();
                    while (it3.hasNext()) {
                        ArrayList arrayList6 = arrayList5;
                        arrayList6.add(BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new PublishHelper$uploadMediaFile$2$imageUploadResults$1$1((MediaFile) it3.next(), copyOnWriteArrayList2, copyOnWriteArrayList, null), 2, null));
                        arrayList5 = arrayList6;
                        copyOnWriteArrayList4 = copyOnWriteArrayList4;
                        objectRef6 = objectRef6;
                    }
                    arrayList = arrayList5;
                    copyOnWriteArrayList5 = copyOnWriteArrayList4;
                    objectRef = objectRef6;
                } else {
                    copyOnWriteArrayList5 = copyOnWriteArrayList4;
                    objectRef = objectRef6;
                    arrayList = null;
                }
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new PublishHelper$uploadMediaFile$2$videoUploadResults$1(copyOnWriteArrayList5, copyOnWriteArrayList2, copyOnWriteArrayList, null), 2, null);
                deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(coroutineScope, Dispatchers.getIO(), null, new PublishHelper$uploadMediaFile$2$audioResult$1(this.$postLocalRequest, objectRef, null), 2, null);
                if (arrayList != null) {
                    ArrayList arrayList7 = new ArrayList();
                    deferred = deferredAsync$default2;
                    it = arrayList.iterator();
                    deferred2 = deferredAsync$default;
                    collection = arrayList7;
                    objectRef3 = objectRef;
                    copyOnWriteArrayList6 = copyOnWriteArrayList;
                    copyOnWriteArrayList7 = copyOnWriteArrayList2;
                    if (it.hasNext()) {
                    }
                } else {
                    objectRef2 = objectRef;
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    deferred3 = deferredAsync$default2;
                    deferred2 = deferredAsync$default;
                    objectRef3 = objectRef2;
                    copyOnWriteArrayList6 = copyOnWriteArrayList;
                    copyOnWriteArrayList7 = copyOnWriteArrayList2;
                    list = listEmptyList;
                    this.L$0 = copyOnWriteArrayList6;
                    this.L$1 = copyOnWriteArrayList7;
                    this.L$2 = objectRef3;
                    this.L$3 = deferred3;
                    this.L$4 = list;
                    this.L$5 = null;
                    this.L$6 = null;
                    this.label = 2;
                    objAwait = deferred2.await(this);
                    if (objAwait == coroutine_suspended) {
                    }
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        collection2 = (Collection) this.L$3;
                        objectRef5 = (Ref.ObjectRef) this.L$2;
                        copyOnWriteArrayList8 = (CopyOnWriteArrayList) this.L$1;
                        copyOnWriteArrayList10 = (CopyOnWriteArrayList) this.L$0;
                        ResultKt.throwOnFailure(obj);
                        objAwait2 = obj;
                        listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) collection2, objAwait2);
                        if ((listPlus instanceof Collection) || !listPlus.isEmpty()) {
                            it2 = listPlus.iterator();
                            while (it2.hasNext()) {
                                if (!((Boolean) it2.next()).booleanValue()) {
                                    z = false;
                                    break;
                                }
                            }
                            z = true;
                        } else {
                            z = true;
                        }
                        List<MediaFile> mediaFiles2 = this.$postLocalRequest.getMediaFiles();
                        mutableList = mediaFiles2 == null ? CollectionsKt___CollectionsKt.toMutableList((Collection) mediaFiles2) : null;
                        if (mutableList != null) {
                            arrayList2 = new ArrayList();
                            for (Object obj4 : mutableList) {
                                if (!copyOnWriteArrayList8.contains((MediaFile) obj4)) {
                                    arrayList2.add(obj4);
                                }
                            }
                        }
                        this.$postLocalRequest.setMediaFiles(arrayList2);
                        if (copyOnWriteArrayList10.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(copyOnWriteArrayList10, new Comparator() { // from class: com.tmall.campus.community.publish.PublishHelper$uploadMediaFile$2$invokeSuspend$$inlined$sortBy$1
                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // java.util.Comparator
                                public final int compare(T t, T t2) {
                                    return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((CustomPostLocalRequest.MediaItemWithIndex) t).getIndex()), Integer.valueOf(((CustomPostLocalRequest.MediaItemWithIndex) t2).getIndex()));
                                }
                            });
                        }
                        this.$postLocalRequest.setMediaList(PublishHelper.mediaItemMapper.transform(copyOnWriteArrayList10));
                        this.$postLocalRequest.setAudioMediaItem((CustomPostLocalRequest.AudioMediaItem) objectRef5.element);
                        return Boxing.boxBoolean(z);
                    }
                    list = (Collection) this.L$4;
                    deferred3 = (Deferred) this.L$3;
                    objectRef4 = (Ref.ObjectRef) this.L$2;
                    CopyOnWriteArrayList copyOnWriteArrayList11 = (CopyOnWriteArrayList) this.L$1;
                    copyOnWriteArrayList9 = (CopyOnWriteArrayList) this.L$0;
                    ResultKt.throwOnFailure(obj);
                    objAwait = obj;
                    copyOnWriteArrayList8 = copyOnWriteArrayList11;
                    List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) list, objAwait);
                    this.L$0 = copyOnWriteArrayList9;
                    this.L$1 = copyOnWriteArrayList8;
                    this.L$2 = objectRef4;
                    this.L$3 = listPlus2;
                    this.L$4 = null;
                    this.label = 3;
                    objAwait2 = deferred3.await(this);
                    if (objAwait2 != coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    collection2 = listPlus2;
                    objectRef5 = objectRef4;
                    copyOnWriteArrayList10 = copyOnWriteArrayList9;
                    listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) collection2, objAwait2);
                    if (listPlus instanceof Collection) {
                        it2 = listPlus.iterator();
                        while (it2.hasNext()) {
                        }
                        z = true;
                    }
                    List<MediaFile> mediaFiles22 = this.$postLocalRequest.getMediaFiles();
                    if (mediaFiles22 == null) {
                    }
                    if (mutableList != null) {
                    }
                    this.$postLocalRequest.setMediaFiles(arrayList2);
                    if (copyOnWriteArrayList10.size() > 1) {
                    }
                    this.$postLocalRequest.setMediaList(PublishHelper.mediaItemMapper.transform(copyOnWriteArrayList10));
                    this.$postLocalRequest.setAudioMediaItem((CustomPostLocalRequest.AudioMediaItem) objectRef5.element);
                    return Boxing.boxBoolean(z);
                }
                it = (Iterator) this.L$6;
                collection = (Collection) this.L$5;
                deferred = (Deferred) this.L$4;
                deferred2 = (Deferred) this.L$3;
                objectRef3 = (Ref.ObjectRef) this.L$2;
                copyOnWriteArrayList7 = (CopyOnWriteArrayList) this.L$1;
                copyOnWriteArrayList6 = (CopyOnWriteArrayList) this.L$0;
                ResultKt.throwOnFailure(obj);
                Object objAwait3 = obj;
                Boolean bool = (Boolean) objAwait3;
                if (bool != null) {
                    collection.add(bool);
                }
                if (it.hasNext()) {
                    Deferred deferred4 = (Deferred) it.next();
                    this.L$0 = copyOnWriteArrayList6;
                    this.L$1 = copyOnWriteArrayList7;
                    this.L$2 = objectRef3;
                    this.L$3 = deferred2;
                    this.L$4 = deferred;
                    this.L$5 = collection;
                    this.L$6 = it;
                    this.label = 1;
                    objAwait3 = deferred4.await(this);
                    if (objAwait3 == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    Boolean bool2 = (Boolean) objAwait3;
                    if (bool2 != null) {
                    }
                    if (it.hasNext()) {
                        listEmptyList = (List) collection;
                        if (listEmptyList == null) {
                            deferredAsync$default2 = deferred;
                            deferredAsync$default = deferred2;
                            copyOnWriteArrayList2 = copyOnWriteArrayList7;
                            copyOnWriteArrayList = copyOnWriteArrayList6;
                            objectRef2 = objectRef3;
                            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            deferred3 = deferredAsync$default2;
                            deferred2 = deferredAsync$default;
                            objectRef3 = objectRef2;
                            copyOnWriteArrayList6 = copyOnWriteArrayList;
                            copyOnWriteArrayList7 = copyOnWriteArrayList2;
                            list = listEmptyList;
                            this.L$0 = copyOnWriteArrayList6;
                            this.L$1 = copyOnWriteArrayList7;
                            this.L$2 = objectRef3;
                            this.L$3 = deferred3;
                            this.L$4 = list;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 2;
                            objAwait = deferred2.await(this);
                            if (objAwait == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            objectRef4 = objectRef3;
                            copyOnWriteArrayList8 = copyOnWriteArrayList7;
                            copyOnWriteArrayList9 = copyOnWriteArrayList6;
                            List listPlus22 = CollectionsKt___CollectionsKt.plus((Collection<? extends Object>) list, objAwait);
                            this.L$0 = copyOnWriteArrayList9;
                            this.L$1 = copyOnWriteArrayList8;
                            this.L$2 = objectRef4;
                            this.L$3 = listPlus22;
                            this.L$4 = null;
                            this.label = 3;
                            objAwait2 = deferred3.await(this);
                            if (objAwait2 != coroutine_suspended) {
                            }
                        } else {
                            deferred3 = deferred;
                            list = listEmptyList;
                            this.L$0 = copyOnWriteArrayList6;
                            this.L$1 = copyOnWriteArrayList7;
                            this.L$2 = objectRef3;
                            this.L$3 = deferred3;
                            this.L$4 = list;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.label = 2;
                            objAwait = deferred2.await(this);
                            if (objAwait == coroutine_suspended) {
                            }
                        }
                    }
                }
            }
        }
    }

    @Nullable
    public final Object uploadMediaFile(@NotNull PostRequest postRequest, @NotNull Continuation<? super Boolean> continuation) {
        return CoroutineScopeKt.coroutineScope(new C218852(postRequest, null), continuation);
    }

    public final void deleteTempFile(String transcodeVideoPath, String compressVideoPath, String coverFilePath) {
        if (StringsKt__StringsKt.contains$default((CharSequence) transcodeVideoPath, (CharSequence) "transcode_video", false, 2, (Object) null)) {
            FileUtils.INSTANCE.delete(transcodeVideoPath);
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) compressVideoPath, (CharSequence) "compress_video", false, 2, (Object) null)) {
            FileUtils.INSTANCE.delete(compressVideoPath);
        }
        if (coverFilePath == null || !StringsKt__StringsKt.contains$default((CharSequence) coverFilePath, (CharSequence) AtomString.ATOM_EXT_cover, false, 2, (Object) null)) {
            return;
        }
        FileUtils.INSTANCE.delete(coverFilePath);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadCoverPic(@Nullable String str, @NotNull Continuation<? super String> continuation) {
        C218841 c218841;
        if (continuation instanceof C218841) {
            c218841 = (C218841) continuation;
            int i = c218841.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c218841.label = i - Integer.MIN_VALUE;
            } else {
                c218841 = new C218841(continuation);
            }
        }
        C218841 c2188412 = c218841;
        Object objUpload$default = c2188412.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2188412.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpload$default);
            if (str == null) {
                return null;
            }
            FileUploader fileUploader = FileUploader.INSTANCE;
            c2188412.L$0 = str;
            c2188412.label = 1;
            objUpload$default = FileUploader.upload$default(fileUploader, str, false, false, null, c2188412, 8, null);
            if (objUpload$default == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c2188412.L$0;
            ResultKt.throwOnFailure(objUpload$default);
        }
        OssResult ossResult = (OssResult) objUpload$default;
        if (ossResult == null) {
            return null;
        }
        String objectKey = ossResult.getObjectKey();
        if (objectKey != null && !StringsKt__StringsJVMKt.isBlank(objectKey)) {
            PublishLogger.INSTANCE.reportProcess("uploadCoverPic", "upload cover success", str);
            FileUtils.INSTANCE.delete(str);
            return ossResult.getObjectKey();
        }
        PublishLogger.INSTANCE.reportProcess("uploadCoverPic", "upload cover failed", str);
        FileUtils.INSTANCE.delete(str);
        return null;
    }

    @Nullable
    public final Object transcodeVideo(@NotNull List<String> list, @NotNull Continuation<? super List<String>> continuation) {
        return VideoUtil.transcodeVideo$default(VideoUtil.INSTANCE, list, null, null, continuation, 6, null);
    }

    @NotNull
    public final Pair<Integer, Integer> getWHParam(@NotNull String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(path, options);
        return new Pair<>(Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight));
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object uploadPaidContentFile(@NotNull CustomPostLocalRequest customPostLocalRequest, @NotNull Continuation<? super Boolean> continuation) {
        C218861 c218861;
        String paidFileZipPath;
        Object objUpload$default;
        List<PostPaidContent.FileContent> content;
        if (continuation instanceof C218861) {
            c218861 = (C218861) continuation;
            int i = c218861.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c218861.label = i - Integer.MIN_VALUE;
            } else {
                c218861 = new C218861(continuation);
            }
        }
        C218861 c2188612 = c218861;
        Object obj = c2188612.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c2188612.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            paidFileZipPath = customPostLocalRequest.getPaidFileZipPath();
            if (paidFileZipPath != null) {
                if (StringsKt__StringsJVMKt.isBlank(paidFileZipPath)) {
                    return Boxing.boxBoolean(true);
                }
                FileUploader fileUploader = FileUploader.INSTANCE;
                c2188612.L$0 = customPostLocalRequest;
                c2188612.L$1 = paidFileZipPath;
                c2188612.label = 1;
                objUpload$default = FileUploader.upload$default(fileUploader, paidFileZipPath, false, false, null, c2188612, 8, null);
                if (objUpload$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Boxing.boxBoolean(true);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = (String) c2188612.L$1;
            CustomPostLocalRequest customPostLocalRequest2 = (CustomPostLocalRequest) c2188612.L$0;
            ResultKt.throwOnFailure(obj);
            objUpload$default = obj;
            paidFileZipPath = str;
            customPostLocalRequest = customPostLocalRequest2;
        }
        OssResult ossResult = (OssResult) objUpload$default;
        String objectKey = ossResult != null ? ossResult.getObjectKey() : null;
        if (objectKey != null && !StringsKt__StringsJVMKt.isBlank(objectKey)) {
            PostPaidContent paidContent = customPostLocalRequest.getPaidContent();
            if (paidContent != null && (content = paidContent.getContent()) != null) {
                Boxing.boxBoolean(content.add(new PostPaidContent.FileContent(ossResult != null ? ossResult.getObjectKey() : null, Boxing.boxLong(FileUtils.INSTANCE.getFileSize(AppInfo.getAppContext(), customPostLocalRequest.getPaidFileZipPath())))));
            }
            FileUtils.INSTANCE.delete(paidFileZipPath);
            return Boxing.boxBoolean(true);
        }
        return Boxing.boxBoolean(false);
    }

    @Nullable
    public final Object compressVideo(@NotNull String str, @NotNull Continuation<? super Triple<String, Boolean, String>> continuation) {
        final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        final CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(cancellableContinuationImpl.getContext());
        StringBuilder sb = new StringBuilder();
        sb.append("compressVideo: ");
        FileUtils fileUtils = FileUtils.INSTANCE;
        sb.append(fileUtils.getFileSizeFromPath(str));
        Log.d("PublishHelper", sb.toString());
        if (fileUtils.getFileSizeFromPath(str) <= PostUtils.INSTANCE.getCompressThreshold()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new PublishHelper$compressVideo$2$2(str, cancellableContinuationImpl, null), 3, null);
        } else {
            String str2 = FilesKt__UtilsKt.getNameWithoutExtension(new File(str)) + "_compress.mp4";
            String compress_video_path = VideoUtil.INSTANCE.getCOMPRESS_VIDEO_PATH();
            if (!new File(compress_video_path).exists()) {
                new File(compress_video_path).mkdirs();
            }
            final String str3 = compress_video_path + File.separator + str2;
            VideoCompress.compressVideoLow(str, str3, new VideoCompress.CompressListener() { // from class: com.tmall.campus.community.publish.PublishHelper$compressVideo$2$1
                @Override // com.tmall.campus.video.VideoCompress.CompressListener
                public void onProgress(float percent) {
                }

                @Override // com.tmall.campus.video.VideoCompress.CompressListener
                public void onStart() {
                    PublishLogger.INSTANCE.reportProcess("compressVideo", "onStart");
                }

                @Override // com.tmall.campus.video.VideoCompress.CompressListener
                public void onSuccess() {
                    BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new PublishHelper$compressVideo$2$1$onSuccess$1(str3, cancellableContinuationImpl, null), 3, null);
                }

                @Override // com.tmall.campus.video.VideoCompress.CompressListener
                public void onFail() {
                    PublishLogger.INSTANCE.reportProcess("compressVideo", "onFail");
                    ContinuationExtensionsKt.safeResume$default(cancellableContinuationImpl, new Triple(str3, Boolean.FALSE, null), null, 2, null);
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
    public final Object doUpload(@NotNull String str, @NotNull Continuation<? super Pair<Boolean, String>> continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(cancellableContinuationImpl.getContext()), null, null, new PublishHelper$doUpload$2$1(str, cancellableContinuationImpl, null), 3, null);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result;
    }
}
