package com.tmall.campus.community.publish;

import com.tmall.campus.community.post.bean.CustomPostLocalRequest;
import com.tmall.campus.p1499ui.enums.CommunitySourceType;
import com.tmall.campus.photoselector.MediaFile;
import com.tmall.campus.utils.extensions.StringExtensionsKt;
import com.tmall.campus.video.VideoInfo;
import com.tmall.campus.video.VideoUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PublishHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
@DebugMetadata(m86452c = "com.tmall.campus.community.publish.PublishHelper$uploadMediaFile$2$videoUploadResults$1", m86453f = "PublishHelper.kt", m86454i = {1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2}, m86455l = {85, 93, 97}, m86456m = "invokeSuspend", m86457n = {"transcodeVideoPath", "coverFilePath", "coverHeight", "coverWidth", "index$iv", "index", "transcodeVideoPath", "coverFilePath", "coverHeight", "appendCoverKey", "coverWidth", "index$iv", "index"}, m86458s = {"L$4", "L$5", "L$6", "L$7", "I$0", "I$1", "L$4", "L$5", "L$6", "L$7", "L$8", "I$0", "I$1"})
@SourceDebugExtension({"SMAP\nPublishHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PublishHelper.kt\ncom/tmall/campus/community/publish/PublishHelper$uploadMediaFile$2$videoUploadResults$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,274:1\n1603#2,9:275\n1855#2:284\n1856#2:286\n1612#2:287\n1864#2,2:288\n1866#2:291\n1#3:285\n1#3:290\n*S KotlinDebug\n*F\n+ 1 PublishHelper.kt\ncom/tmall/campus/community/publish/PublishHelper$uploadMediaFile$2$videoUploadResults$1\n*L\n85#1:275,9\n85#1:284\n85#1:286\n85#1:287\n88#1:288,2\n88#1:291\n85#1:285\n*E\n"})
public final class PublishHelper$uploadMediaFile$2$videoUploadResults$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> $mediaList;
    final /* synthetic */ CopyOnWriteArrayList<MediaFile> $successFiles;
    final /* synthetic */ CopyOnWriteArrayList<MediaFile> $videoCopyOnWriteArray;
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PublishHelper$uploadMediaFile$2$videoUploadResults$1(CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList, CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList2, CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList3, Continuation<? super PublishHelper$uploadMediaFile$2$videoUploadResults$1> continuation) {
        super(2, continuation);
        this.$videoCopyOnWriteArray = copyOnWriteArrayList;
        this.$successFiles = copyOnWriteArrayList2;
        this.$mediaList = copyOnWriteArrayList3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PublishHelper$uploadMediaFile$2$videoUploadResults$1(this.$videoCopyOnWriteArray, this.$successFiles, this.$mediaList, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
        return ((PublishHelper$uploadMediaFile$2$videoUploadResults$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x01a8 -> B:8:0x004b). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Object objTranscodeVideo;
        CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList;
        CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList2;
        CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList3;
        Iterator it;
        int i;
        Object objUploadCoverPic;
        Iterator it2;
        String str;
        String absolutePath;
        Integer num;
        CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList4;
        Integer num2;
        int i2;
        CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList5;
        CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList6;
        int i3;
        String str2;
        Pair<Integer, Integer> pair;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = this.label;
        boolean z = true;
        String str3 = null;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList7 = this.$videoCopyOnWriteArray;
            if (copyOnWriteArrayList7 == null || copyOnWriteArrayList7.isEmpty()) {
                return Boxing.boxBoolean(true);
            }
            PublishHelper publishHelper = PublishHelper.INSTANCE;
            CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList8 = this.$videoCopyOnWriteArray;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it3 = copyOnWriteArrayList8.iterator();
            while (it3.hasNext()) {
                String filePath = ((MediaFile) it3.next()).getFilePath();
                if (filePath != null) {
                    arrayList.add(filePath);
                }
            }
            this.label = 1;
            objTranscodeVideo = publishHelper.transcodeVideo(arrayList, this);
            if (objTranscodeVideo == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i4 == 1) {
            ResultKt.throwOnFailure(obj);
            objTranscodeVideo = obj;
        } else {
            if (i4 == 2) {
                i3 = this.I$1;
                int i5 = this.I$0;
                Integer num3 = (Integer) this.L$7;
                Integer num4 = (Integer) this.L$6;
                String str4 = (String) this.L$5;
                String str5 = (String) this.L$4;
                Iterator it4 = (Iterator) this.L$3;
                CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList9 = (CopyOnWriteArrayList) this.L$2;
                CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList10 = (CopyOnWriteArrayList) this.L$1;
                CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList11 = (CopyOnWriteArrayList) this.L$0;
                ResultKt.throwOnFailure(obj);
                objUploadCoverPic = obj;
                i2 = i5;
                copyOnWriteArrayList6 = copyOnWriteArrayList10;
                str = str5;
                copyOnWriteArrayList4 = copyOnWriteArrayList9;
                absolutePath = str4;
                num2 = num3;
                copyOnWriteArrayList5 = copyOnWriteArrayList11;
                it2 = it4;
                num = num4;
                str2 = (String) objUploadCoverPic;
                if (str2 != null) {
                }
                return Boxing.boxBoolean(false);
            }
            if (i4 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.I$1;
            int i6 = this.I$0;
            Integer num5 = (Integer) this.L$8;
            String str6 = (String) this.L$7;
            Integer num6 = (Integer) this.L$6;
            absolutePath = (String) this.L$5;
            str = (String) this.L$4;
            it2 = (Iterator) this.L$3;
            CopyOnWriteArrayList<CustomPostLocalRequest.MediaItemWithIndex> copyOnWriteArrayList12 = (CopyOnWriteArrayList) this.L$2;
            copyOnWriteArrayList6 = (CopyOnWriteArrayList) this.L$1;
            copyOnWriteArrayList5 = (CopyOnWriteArrayList) this.L$0;
            ResultKt.throwOnFailure(obj);
            Object objCompressVideo = obj;
            Integer num7 = num5;
            String str7 = str6;
            Integer num8 = num6;
            i = i6;
            copyOnWriteArrayList3 = copyOnWriteArrayList12;
            CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList13 = copyOnWriteArrayList5;
            copyOnWriteArrayList2 = copyOnWriteArrayList6;
            copyOnWriteArrayList = copyOnWriteArrayList13;
            Triple triple = (Triple) objCompressVideo;
            String str8 = (String) triple.getFirst();
            if (((Boolean) triple.getSecond()).booleanValue()) {
                PublishHelper.INSTANCE.deleteTempFile(str, str8, absolutePath);
                PublishLogger.INSTANCE.reportUpload(3501, "upload video failed", str);
                return Boxing.boxBoolean(false);
            }
            PublishLogger.INSTANCE.reportUpload(3502, "upload video success", str8);
            copyOnWriteArrayList.add(copyOnWriteArrayList2.get(i3));
            VideoInfo videoInfo = VideoUtil.INSTANCE.getVideoInfo((String) triple.getFirst());
            copyOnWriteArrayList3.add(new CustomPostLocalRequest.MediaItemWithIndex(CommunitySourceType.VID.getType(), str7, num7, num8, (String) triple.getThird(), new CustomPostLocalRequest.VidInfo(videoInfo != null ? videoInfo.getBitrate() : null, String.valueOf(videoInfo != null ? videoInfo.getDuration() : null), videoInfo != null ? videoInfo.getFormat() : null, videoInfo != null ? Boxing.boxLong(videoInfo.getWidth()) : null, videoInfo != null ? Boxing.boxLong(videoInfo.getHeight()) : null, String.valueOf(videoInfo != null ? Boxing.boxFloat(videoInfo.getFrameRate()) : null)), null, null, copyOnWriteArrayList2.get(i3).getIndex()));
            PublishHelper.INSTANCE.deleteTempFile(str, str8, absolutePath);
            it = it2;
            z = true;
            str3 = null;
            if (it.hasNext()) {
                return Boxing.boxBoolean(z);
            }
            Object next = it.next();
            int i7 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str9 = (String) next;
            File videoCoverFile = VideoUtil.INSTANCE.getVideoCoverFile(str9);
            absolutePath = videoCoverFile != null ? videoCoverFile.getAbsolutePath() : str3;
            if (absolutePath == null || (pair = PublishHelper.INSTANCE.getWHParam(absolutePath)) == null) {
                pair = new Pair<>(str3, str3);
            }
            Integer numComponent1 = pair.component1();
            Integer numComponent2 = pair.component2();
            PublishHelper publishHelper2 = PublishHelper.INSTANCE;
            this.L$0 = copyOnWriteArrayList;
            this.L$1 = copyOnWriteArrayList2;
            this.L$2 = copyOnWriteArrayList3;
            this.L$3 = it;
            this.L$4 = str9;
            this.L$5 = absolutePath;
            this.L$6 = numComponent2;
            this.L$7 = numComponent1;
            this.L$8 = str3;
            this.I$0 = i7;
            this.I$1 = i;
            this.label = 2;
            objUploadCoverPic = publishHelper2.uploadCoverPic(absolutePath, this);
            if (objUploadCoverPic == coroutine_suspended) {
                return coroutine_suspended;
            }
            it2 = it;
            i3 = i;
            num2 = numComponent1;
            CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList14 = copyOnWriteArrayList2;
            copyOnWriteArrayList5 = copyOnWriteArrayList;
            copyOnWriteArrayList6 = copyOnWriteArrayList14;
            copyOnWriteArrayList4 = copyOnWriteArrayList3;
            i2 = i7;
            num = numComponent2;
            str = str9;
            str2 = (String) objUploadCoverPic;
            if (str2 != null || StringsKt__StringsJVMKt.isBlank(str2)) {
                return Boxing.boxBoolean(false);
            }
            String strAddOrReplaceQueryParam = StringExtensionsKt.addOrReplaceQueryParam(StringExtensionsKt.addOrReplaceQueryParam(str2, "tmxy_width", String.valueOf(num2)), "tmxy_height", String.valueOf(num));
            PublishHelper publishHelper3 = PublishHelper.INSTANCE;
            this.L$0 = copyOnWriteArrayList5;
            this.L$1 = copyOnWriteArrayList6;
            this.L$2 = copyOnWriteArrayList4;
            this.L$3 = it2;
            this.L$4 = str;
            this.L$5 = absolutePath;
            this.L$6 = num;
            this.L$7 = strAddOrReplaceQueryParam;
            this.L$8 = num2;
            this.I$0 = i2;
            this.I$1 = i3;
            this.label = 3;
            objCompressVideo = publishHelper3.compressVideo(str, this);
            if (objCompressVideo == coroutine_suspended) {
                return coroutine_suspended;
            }
            str7 = strAddOrReplaceQueryParam;
            num7 = num2;
            num8 = num;
            i = i2;
            copyOnWriteArrayList3 = copyOnWriteArrayList4;
            CopyOnWriteArrayList<MediaFile> copyOnWriteArrayList132 = copyOnWriteArrayList5;
            copyOnWriteArrayList2 = copyOnWriteArrayList6;
            copyOnWriteArrayList = copyOnWriteArrayList132;
            Triple triple2 = (Triple) objCompressVideo;
            String str82 = (String) triple2.getFirst();
            if (((Boolean) triple2.getSecond()).booleanValue()) {
            }
        }
        List list = (List) objTranscodeVideo;
        if (list.size() != this.$videoCopyOnWriteArray.size()) {
            return Boxing.boxBoolean(false);
        }
        copyOnWriteArrayList = this.$successFiles;
        copyOnWriteArrayList2 = this.$videoCopyOnWriteArray;
        copyOnWriteArrayList3 = this.$mediaList;
        it = list.iterator();
        i = 0;
        if (it.hasNext()) {
        }
    }
}
