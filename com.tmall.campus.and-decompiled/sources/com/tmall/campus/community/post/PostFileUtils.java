package com.tmall.campus.community.post;

import android.content.Context;
import android.net.Uri;
import com.alibaba.fastjson.JSON;
import com.anythink.core.bridge.C4492b;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.community.R$drawable;
import com.tmall.campus.community.R$string;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.utils.FileUtils;
import com.tmall.campus.utils.ToastUtils;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: PostFileUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0086@¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ \u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0012R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0012R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0012R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0012R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0012R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0012R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0012¨\u0006\u001e"}, m86443d2 = {"Lcom/tmall/campus/community/post/PostFileUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "str", "", "isPostFileValid", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fileSuffix", "isFileExtensionValid", "(Ljava/lang/String;)Z", "", "getFileTypeIcon", "FILE_TYPE_LIST", "Ljava/lang/String;", "", "IMAGE_EXTENSION_LIST", "Ljava/util/List;", "WORD_EXTENSION_LIST", "EXCEL_EXTENSION_LIST", "PPT_EXTENSION_LIST", "GIF_EXTENSION_LIST", "VISIO_EXTENSION_LIST", "OUTLOOK_EXTENSION_LIST", "RTF_EXTENSION_LIST", "TXT_EXTENSION_LIST", "PDF_EXTENSION_LIST", "<init>", "()V", "biz_community_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nPostFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostFileUtils.kt\ncom/tmall/campus/community/post/PostFileUtils\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,120:1\n29#2:121\n29#2:122\n*S KotlinDebug\n*F\n+ 1 PostFileUtils.kt\ncom/tmall/campus/community/post/PostFileUtils\n*L\n35#1:121\n68#1:122\n*E\n"})
public final class PostFileUtils {

    @NotNull
    public static final PostFileUtils INSTANCE = new PostFileUtils();

    @NotNull
    public static final String FILE_TYPE_LIST = ConfigUtils.readStringConfig("post_file_type_list", "");

    @NotNull
    public static final List<String> IMAGE_EXTENSION_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"jpg", "png", "jpeg", "heic", "tif", "tiff", "avif", "bmp", "webp"});

    @NotNull
    public static final List<String> WORD_EXTENSION_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"doc", "docx"});

    @NotNull
    public static final List<String> EXCEL_EXTENSION_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"xls", "xlsx"});

    @NotNull
    public static final List<String> PPT_EXTENSION_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ppt", "pptx"});

    @NotNull
    public static final List<String> GIF_EXTENSION_LIST = CollectionsKt__CollectionsJVMKt.listOf("gif");

    @NotNull
    public static final List<String> VISIO_EXTENSION_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"vstx", "vsdx", "vssx", "vsdm"});

    @NotNull
    public static final List<String> OUTLOOK_EXTENSION_LIST = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{C13009t.f54758s, "ost"});

    @NotNull
    public static final List<String> RTF_EXTENSION_LIST = CollectionsKt__CollectionsJVMKt.listOf("rtf");

    @NotNull
    public static final List<String> TXT_EXTENSION_LIST = CollectionsKt__CollectionsJVMKt.listOf("txt");

    @NotNull
    public static final List<String> PDF_EXTENSION_LIST = CollectionsKt__CollectionsJVMKt.listOf(C4492b.f10576b);

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostFileUtils$getFileTypeIcon$1 */
    /* JADX INFO: compiled from: PostFileUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostFileUtils", m86453f = "PostFileUtils.kt", m86454i = {}, m86455l = {68}, m86456m = "getFileTypeIcon", m86457n = {}, m86458s = {})
    public static final class C217261 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C217261(Continuation<? super C217261> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostFileUtils.this.getFileTypeIcon(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.community.post.PostFileUtils$isPostFileValid$1 */
    /* JADX INFO: compiled from: PostFileUtils.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.community.post.PostFileUtils", m86453f = "PostFileUtils.kt", m86454i = {0, 0, 0}, m86455l = {35}, m86456m = "isPostFileValid", m86457n = {"this", AtomString.ATOM_EXT_context, "str"}, m86458s = {"L$0", "L$1", "L$2"})
    public static final class C217271 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C217271(Continuation<? super C217271> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PostFileUtils.this.isPostFileValid(null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object isPostFileValid(@NotNull Context context, @Nullable String str, @NotNull Continuation<? super Boolean> continuation) {
        C217271 c217271;
        String fileExtensionFromPath;
        PostFileUtils postFileUtils;
        if (continuation instanceof C217271) {
            c217271 = (C217271) continuation;
            int i = c217271.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c217271.label = i - Integer.MIN_VALUE;
            } else {
                c217271 = new C217271(continuation);
            }
        }
        Object fileExtensionFromUri = c217271.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c217271.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(fileExtensionFromUri);
            if (str == null) {
                return Boxing.boxBoolean(false);
            }
            FileUtils fileUtils = FileUtils.INSTANCE;
            if (fileUtils.isStringAValidUri(str)) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                c217271.L$0 = this;
                c217271.L$1 = context;
                c217271.L$2 = str;
                c217271.label = 1;
                fileExtensionFromUri = fileUtils.getFileExtensionFromUri(context, uri, c217271);
                if (fileExtensionFromUri == coroutine_suspended) {
                    return coroutine_suspended;
                }
                postFileUtils = this;
            } else {
                fileExtensionFromPath = fileUtils.getFileExtensionFromPath(str);
                postFileUtils = this;
                if (postFileUtils.isFileExtensionValid(fileExtensionFromPath)) {
                    ToastUtils.showToast$default(Resource.getString(R$string.file_invalid_type), 0, 2, null);
                    return Boxing.boxBoolean(false);
                }
                if (FileUtils.INSTANCE.getFileSize(context, str) > 5242880) {
                    ToastUtils.showToast$default(Resource.getString(R$string.file_oversize), 0, 2, null);
                    return Boxing.boxBoolean(false);
                }
                return Boxing.boxBoolean(true);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) c217271.L$2;
            context = (Context) c217271.L$1;
            postFileUtils = (PostFileUtils) c217271.L$0;
            ResultKt.throwOnFailure(fileExtensionFromUri);
        }
        fileExtensionFromPath = (String) fileExtensionFromUri;
        if (postFileUtils.isFileExtensionValid(fileExtensionFromPath)) {
        }
    }

    public final boolean isFileExtensionValid(@Nullable String fileSuffix) {
        String lowerCase;
        try {
            List array = JSON.parseArray(FILE_TYPE_LIST, String.class);
            if (fileSuffix != null) {
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                lowerCase = fileSuffix.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            return array.contains(lowerCase);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005f A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:11:0x0025, B:21:0x004e, B:23:0x0055, B:25:0x005f, B:26:0x0063, B:28:0x006d, B:29:0x0071, B:31:0x007b, B:32:0x007e, B:34:0x0088, B:35:0x008b, B:37:0x0095, B:38:0x0098, B:40:0x00a2, B:41:0x00a5, B:43:0x00af, B:44:0x00b2, B:46:0x00bc, B:47:0x00bf, B:49:0x00c9, B:50:0x00cc, B:52:0x00d6, B:53:0x00d9, B:16:0x0034, B:18:0x003c, B:22:0x0051), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063 A[Catch: Exception -> 0x00dc, TryCatch #0 {Exception -> 0x00dc, blocks: (B:11:0x0025, B:21:0x004e, B:23:0x0055, B:25:0x005f, B:26:0x0063, B:28:0x006d, B:29:0x0071, B:31:0x007b, B:32:0x007e, B:34:0x0088, B:35:0x008b, B:37:0x0095, B:38:0x0098, B:40:0x00a2, B:41:0x00a5, B:43:0x00af, B:44:0x00b2, B:46:0x00bc, B:47:0x00bf, B:49:0x00c9, B:50:0x00cc, B:52:0x00d6, B:53:0x00d9, B:16:0x0034, B:18:0x003c, B:22:0x0051), top: B:58:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object getFileTypeIcon(@NotNull Context context, @NotNull String str, @NotNull Continuation<? super Integer> continuation) {
        C217261 c217261;
        int i;
        String fileExtensionFromPath;
        if (continuation instanceof C217261) {
            c217261 = (C217261) continuation;
            int i2 = c217261.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c217261.label = i2 - Integer.MIN_VALUE;
            } else {
                c217261 = new C217261(continuation);
            }
        }
        Object fileExtensionFromUri = c217261.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c217261.label;
        try {
        } catch (Exception unused) {
            i = R$drawable.ic_type_unknown;
        }
        if (i3 == 0) {
            ResultKt.throwOnFailure(fileExtensionFromUri);
            FileUtils fileUtils = FileUtils.INSTANCE;
            if (fileUtils.isStringAValidUri(str)) {
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                c217261.label = 1;
                fileExtensionFromUri = fileUtils.getFileExtensionFromUri(context, uri, c217261);
                if (fileExtensionFromUri == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                fileExtensionFromPath = fileUtils.getFileExtensionFromPath(str);
                if (!CollectionsKt___CollectionsKt.contains(IMAGE_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_image;
                } else if (CollectionsKt___CollectionsKt.contains(WORD_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_word;
                } else if (CollectionsKt___CollectionsKt.contains(EXCEL_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_excel;
                } else if (CollectionsKt___CollectionsKt.contains(PPT_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_ppt;
                } else if (CollectionsKt___CollectionsKt.contains(GIF_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_gif;
                } else if (CollectionsKt___CollectionsKt.contains(VISIO_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_visio;
                } else if (CollectionsKt___CollectionsKt.contains(OUTLOOK_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_outlook;
                } else if (CollectionsKt___CollectionsKt.contains(RTF_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_rtf;
                } else if (CollectionsKt___CollectionsKt.contains(TXT_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_txt;
                } else if (CollectionsKt___CollectionsKt.contains(PDF_EXTENSION_LIST, fileExtensionFromPath)) {
                    i = R$drawable.ic_type_pdf;
                } else {
                    i = R$drawable.ic_type_unknown;
                }
                return Boxing.boxInt(i);
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(fileExtensionFromUri);
        }
        fileExtensionFromPath = (String) fileExtensionFromUri;
        if (!CollectionsKt___CollectionsKt.contains(IMAGE_EXTENSION_LIST, fileExtensionFromPath)) {
        }
        return Boxing.boxInt(i);
    }
}
