package com.tmall.campus.utils;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.Log;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.luck.picture.lib.config.PictureMimeType;
import com.p1574uc.webview.export.MimeTypeMap;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p1590io.ByteStreamsKt;
import kotlin.p1590io.CloseableKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: FileUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u001a\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0012\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\bK\u0010CJ\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u0004\u0018\u00010\u00072\u0006\u0010\f\u001a\u00020\u0007¢\u0006\u0004\b\r\u0010\u000eJ=\u0010\u0016\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u0016\u0010\u0017J$\u0010\u0018\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u0018\u0010\u0019J$\u0010\u001a\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0086@¢\u0006\u0004\b\u001a\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u00042\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\b\u0010 \u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b!\u0010\u001dJ\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010\u0006J\u001f\u0010$\u001a\u0004\u0018\u00010\u00022\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\u00042\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b&\u0010\u001dJ\u0015\u0010(\u001a\u00020\t2\u0006\u0010'\u001a\u00020\u0002¢\u0006\u0004\b(\u0010)J\u001f\u0010*\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u0004\u0018\u00010\u00072\u0006\u0010,\u001a\u00020\u0007¢\u0006\u0004\b-\u0010\u000eJ\u001f\u0010/\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020.2\u0006\u0010 \u001a\u00020\u0007¢\u0006\u0004\b1\u00102J\u001f\u00103\u001a\u00020.2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b3\u00104J\u001f\u00107\u001a\u0004\u0018\u00010\u00022\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0002¢\u0006\u0004\b7\u00108J\u001f\u00109\u001a\u0004\u0018\u00010\u00022\u0006\u00105\u001a\u00020\u00072\u0006\u00106\u001a\u00020\u0002¢\u0006\u0004\b9\u00108J!\u0010<\u001a\u0004\u0018\u00010\u00022\b\u0010;\u001a\u0004\u0018\u00010:2\u0006\u0010#\u001a\u00020\u0007¢\u0006\u0004\b<\u0010=J\r\u0010>\u001a\u00020\u0007¢\u0006\u0004\b>\u0010?J\r\u0010@\u001a\u00020.¢\u0006\u0004\b@\u0010AJ\r\u0010B\u001a\u00020\t¢\u0006\u0004\bB\u0010CJ\u0015\u0010D\u001a\u00020.2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\bD\u0010EJ\u0015\u0010G\u001a\u00020\u00072\u0006\u0010F\u001a\u00020.¢\u0006\u0004\bG\u0010HR\u001a\u0010I\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010J¨\u0006L"}, m86443d2 = {"Lcom/tmall/campus/utils/FileUtils;", "", "Ljava/io/File;", FileSchemeHandler.SCHEME, "", AtomString.ATOM_EXT_create, "(Ljava/io/File;)Z", "", FileProvider.ATTR_PATH, "", AtomString.ATOM_delete, "(Ljava/lang/String;)V", "fileUrl", "readRemoteFile2Str", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/net/Uri;", ContentProviderManager.PROVIDER_URI, "", "projections", "sortOrder", "readFileFromUri", "(Landroid/content/Context;Landroid/net/Uri;[Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "getFileNameFromUri", "(Landroid/content/Context;Landroid/net/Uri;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileExtensionFromUri", "str", "isStringAValidUri", "(Ljava/lang/String;)Z", "isUriExist", "(Landroid/content/Context;Landroid/net/Uri;)Z", "filePath", "isFilePathExist", "checkFileExist", "fileName", "findFile", "(Ljava/lang/String;Ljava/lang/String;)Ljava/io/File;", "deleteFile", "rootFile", "deleteFiles", "(Ljava/io/File;)V", "getMimeType", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "absolutePath", "getFileExtensionFromPath", "", "getFileSize", "(Landroid/content/Context;Ljava/lang/String;)J", "getFileSizeFromPath", "(Ljava/lang/String;)J", "getFileSizeFromUri", "(Landroid/content/Context;Landroid/net/Uri;)J", "httpUrl", "outputFile", "downloadFile", "(Ljava/lang/String;Ljava/io/File;)Ljava/io/File;", "downloadUseTemp", "Landroid/graphics/Bitmap;", IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP, "saveBitmapToCacheFile", "(Landroid/graphics/Bitmap;Ljava/lang/String;)Ljava/io/File;", "getCacheDirSizeStr", "()Ljava/lang/String;", "getCacheDirSize", "()J", "clearCacheDir", "()V", "getFolderSize", "(Ljava/io/File;)J", "size", "getFormatSize", "(J)Ljava/lang/String;", "MEDIA_PROJECTIONS", "[Ljava/lang/String;", "<init>", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nFileUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtils.kt\ncom/tmall/campus/utils/FileUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 Uri.kt\nandroidx/core/net/UriKt\n+ 6 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,786:1\n1#2:787\n731#3,9:788\n731#3,9:800\n37#4,2:797\n37#4,2:809\n29#5:799\n29#5:811\n29#5:816\n13309#6,2:812\n13309#6,2:814\n*S KotlinDebug\n*F\n+ 1 FileUtils.kt\ncom/tmall/campus/utils/FileUtils\n*L\n248#1:788,9\n263#1:800,9\n248#1:797,2\n263#1:809,2\n257#1:799\n325#1:811\n589#1:816\n518#1:812,2\n547#1:814,2\n*E\n"})
public final class FileUtils {

    @NotNull
    public static final FileUtils INSTANCE = new FileUtils();

    @NotNull
    public static final String[] MEDIA_PROJECTIONS = {"_data"};

    @JvmStatic
    public static final boolean create(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.exists()) {
            return true;
        }
        try {
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            file.createNewFile();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    public final void delete(@Nullable String path) {
        if (path == null) {
            return;
        }
        try {
            if (checkFileExist(new File(path))) {
                new File(path).delete();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [T, java.lang.String] */
    @Nullable
    public final String readRemoteFile2Str(@NotNull String fileUrl) throws IOException {
        Intrinsics.checkNotNullParameter(fileUrl, "fileUrl");
        URLConnection uRLConnectionOpenConnection = new URL(fileUrl).openConnection();
        Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
        try {
            httpURLConnection.setRequestMethod("GET");
            if (httpURLConnection.getResponseCode() != 200) {
                httpURLConnection.disconnect();
                return null;
            }
            InputStream inputStream = httpURLConnection.getInputStream();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            StringBuilder sb = new StringBuilder();
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            while (true) {
                ?? line = bufferedReader.readLine();
                objectRef.element = line;
                if (line != 0) {
                    sb.append((String) line);
                } else {
                    bufferedReader.close();
                    inputStream.close();
                    String string = sb.toString();
                    httpURLConnection.disconnect();
                    return string;
                }
            }
        } catch (Throwable th) {
            httpURLConnection.disconnect();
            throw th;
        }
    }

    public static /* synthetic */ String readFileFromUri$default(FileUtils fileUtils, Context context, Uri uri, String[] strArr, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            strArr = MEDIA_PROJECTIONS;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        return fileUtils.readFileFromUri(context, uri, strArr, str);
    }

    @Nullable
    public final String readFileFromUri(@NotNull Context context, @NotNull Uri uri, @Nullable String[] projections, @Nullable String sortOrder) throws Throwable {
        Cursor cursor;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Cursor cursor2 = null;
        try {
            if (!Intrinsics.areEqual("content", uri.getScheme())) {
                return uri.toString();
            }
            Cursor cursorQuery = context.getContentResolver().query(uri, projections, null, null, sortOrder);
            if (cursorQuery == null) {
                return null;
            }
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (!cursorQuery.isClosed()) {
                        cursorQuery.close();
                    }
                    return null;
                }
                String string = cursorQuery.getString(cursorQuery.getColumnIndex("_data"));
                if (!cursorQuery.isClosed()) {
                    cursorQuery.close();
                }
                return string;
            } catch (Exception e) {
                cursor = cursorQuery;
                e = e;
                try {
                    e.printStackTrace();
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    cursor2 = cursor;
                    if (cursor2 != null && !cursor2.isClosed()) {
                        cursor2.close();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                cursor2 = cursorQuery;
                th = th2;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.utils.FileUtils$getFileNameFromUri$2 */
    /* JADX INFO: compiled from: FileUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.utils.FileUtils$getFileNameFromUri$2", m86453f = "FileUtils.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230372 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230372(Uri uri, Context context, Continuation<? super C230372> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230372(this.$uri, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C230372) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.String] */
        /* JADX WARN: Type inference failed for: r2v7, types: [T, java.lang.String] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            int columnIndex;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$uri == null) {
                return null;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                if (Intrinsics.areEqual(this.$uri.getScheme(), "content")) {
                    try {
                        Cursor cursorQuery = this.$context.getContentResolver().query(this.$uri, null, null, null, null);
                        if (cursorQuery != null) {
                            Cursor cursor = cursorQuery;
                            try {
                                Cursor cursor2 = cursor;
                                if (cursor2.moveToFirst() && (columnIndex = cursor2.getColumnIndex("_display_name")) != -1) {
                                    objectRef.element = cursor2.getString(columnIndex);
                                }
                                Unit unit = Unit.INSTANCE;
                                CloseableKt.closeFinally(cursor, null);
                            } finally {
                            }
                        }
                    } catch (Exception e) {
                        Log.d("FileUtils", "getFileNameFromUri: " + e.getMessage());
                    }
                }
            } catch (Exception unused) {
            }
            if (objectRef.element == 0) {
                objectRef.element = this.$uri.getLastPathSegment();
            }
            return objectRef.element;
        }
    }

    @Nullable
    public final Object getFileNameFromUri(@NotNull Context context, @Nullable Uri uri, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230372(uri, context, null), continuation);
    }

    /* JADX INFO: renamed from: com.tmall.campus.utils.FileUtils$getFileExtensionFromUri$2 */
    /* JADX INFO: compiled from: FileUtils.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.utils.FileUtils$getFileExtensionFromUri$2", m86453f = "FileUtils.kt", m86454i = {}, m86455l = {228}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C230362 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ Uri $uri;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C230362(Uri uri, Context context, Continuation<? super C230362> continuation) {
            super(2, continuation);
            this.$uri = uri;
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C230362(this.$uri, this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super String> continuation) {
            return ((C230362) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            String extensionFromMimeType;
            int iLastIndexOf$default;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                if (this.$uri == null) {
                    return null;
                }
                String type = this.$context.getContentResolver().getType(this.$uri);
                if (type != null && type.length() > 0 && (extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(type)) != null && extensionFromMimeType.length() > 0) {
                    return extensionFromMimeType;
                }
                FileUtils fileUtils = FileUtils.INSTANCE;
                Context context = this.$context;
                Uri uri = this.$uri;
                this.label = 1;
                obj = fileUtils.getFileNameFromUri(context, uri, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            String str = (String) obj;
            if (str == null || str.length() <= 0 || (iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) str, '.', 0, false, 6, (Object) null)) <= 0 || iLastIndexOf$default >= str.length() - 1) {
                return null;
            }
            String strSubstring = str.substring(iLastIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
    }

    @Nullable
    public final Object getFileExtensionFromUri(@NotNull Context context, @Nullable Uri uri, @NotNull Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new C230362(uri, context, null), continuation);
    }

    public final boolean isStringAValidUri(@Nullable String str) {
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            return uri.getScheme() != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isUriExist(@NotNull Context context, @Nullable Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (uri == null) {
            return false;
        }
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            if (inputStreamOpenInputStream == null) {
                return true;
            }
            inputStreamOpenInputStream.close();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public final boolean isFilePathExist(@Nullable String filePath) {
        if (filePath == null || filePath.length() == 0) {
            return false;
        }
        return new File(filePath).exists();
    }

    public final boolean checkFileExist(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        try {
            return file.exists();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    @Nullable
    public final File findFile(@NotNull String path, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        try {
            if (!StringsKt__StringsJVMKt.isBlank(path) && !StringsKt__StringsJVMKt.isBlank(fileName)) {
                File file = new File(path, fileName);
                if (file.exists()) {
                    return file;
                }
                return null;
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public final boolean deleteFile(@NotNull String filePath) {
        File[] fileArrListFiles;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        try {
            if (StringsKt__StringsJVMKt.isBlank(filePath)) {
                return false;
            }
            File file = new File(filePath);
            if (file.exists() && (fileArrListFiles = file.listFiles()) != null && fileArrListFiles.length != 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isFile()) {
                        file2.delete();
                    }
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public final void deleteFiles(@NotNull File rootFile) {
        Intrinsics.checkNotNullParameter(rootFile, "rootFile");
        try {
            if (rootFile.isDirectory()) {
                File[] fileArrListFiles = rootFile.listFiles();
                Intrinsics.checkNotNull(fileArrListFiles);
                for (File file : fileArrListFiles) {
                    FileUtils fileUtils = INSTANCE;
                    Intrinsics.checkNotNull(file);
                    fileUtils.deleteFiles(file);
                }
            }
            rootFile.delete();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Nullable
    public final String getMimeType(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            return MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final String getFileExtensionFromPath(@NotNull String absolutePath) {
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) absolutePath, ".", 0, false, 6, (Object) null);
        if (iLastIndexOf$default == -1) {
            return null;
        }
        String strSubstring = absolutePath.substring(iLastIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final long getFileSize(@NotNull Context context, @Nullable String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (str == null || StringsKt__StringsJVMKt.isBlank(str)) {
            return 0L;
        }
        if (isStringAValidUri(str)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            return getFileSizeFromUri(context, uri);
        }
        return getFileSizeFromPath(str);
    }

    public final long getFileSizeFromPath(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File file = new File(filePath);
        if (file.exists()) {
            return file.length();
        }
        return 0L;
    }

    public final long getFileSizeFromUri(@NotNull Context context, @Nullable Uri uri) {
        int columnIndex;
        Intrinsics.checkNotNullParameter(context, "context");
        long j = -1;
        if (uri == null) {
            return -1L;
        }
        if (Intrinsics.areEqual(uri.getScheme(), "content")) {
            try {
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_size"}, null, null, null);
                if (cursorQuery != null) {
                    Cursor cursor = cursorQuery;
                    try {
                        Cursor cursor2 = cursor;
                        if (cursor2.moveToFirst() && (columnIndex = cursor2.getColumnIndex("_size")) != -1) {
                            j = cursor2.getLong(columnIndex);
                        }
                        Unit unit = Unit.INSTANCE;
                        CloseableKt.closeFinally(cursor, null);
                    } finally {
                    }
                }
            } catch (Exception unused) {
            }
        }
        return j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0084  */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r0v4 */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File downloadFile(@NotNull String httpUrl, @NotNull File outputFile) throws Throwable {
        HttpURLConnection httpURLConnection;
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        ?? r0 = 0;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(httpUrl).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.connect();
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(outputFile);
                            try {
                                Intrinsics.checkNotNull(inputStream);
                                ByteStreamsKt.copyTo$default(inputStream, fileOutputStream, 0, 2, null);
                                CloseableKt.closeFinally(fileOutputStream, null);
                                CloseableKt.closeFinally(inputStream, null);
                                httpURLConnection.disconnect();
                                return outputFile;
                            } finally {
                            }
                        } finally {
                        }
                    } else {
                        throw new IOException("HTTP error code: " + httpURLConnection.getResponseCode());
                    }
                } catch (Exception e) {
                    e = e;
                    e.printStackTrace();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r0 = httpUrl;
                if (r0 != 0) {
                    r0.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th2) {
            th = th2;
            if (r0 != 0) {
            }
            throw th;
        }
    }

    @Nullable
    public final File downloadUseTemp(@NotNull String httpUrl, @NotNull File outputFile) {
        Intrinsics.checkNotNullParameter(httpUrl, "httpUrl");
        Intrinsics.checkNotNullParameter(outputFile, "outputFile");
        try {
            File parentFile = outputFile.getParentFile();
            if (parentFile == null) {
                return null;
            }
            if (!parentFile.exists()) {
                parentFile.mkdirs();
            }
            File file = new File(parentFile, outputFile.getName() + ".tmp");
            if (file.exists()) {
                file.delete();
            }
            if (downloadFile(httpUrl, file) == null) {
                return null;
            }
            file.renameTo(outputFile);
            return outputFile;
        } catch (Exception unused) {
            return null;
        }
    }

    @Nullable
    public final File saveBitmapToCacheFile(@Nullable Bitmap bitmap, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        if (bitmap == null) {
            return null;
        }
        try {
            File file = new File(AppInfo.getAppContext().getCacheDir(), fileName + PictureMimeType.JPG);
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @NotNull
    public final String getCacheDirSizeStr() {
        return getFormatSize(getCacheDirSize());
    }

    public final long getCacheDirSize() {
        try {
            File cacheDir = AppInfo.getAppContext().getCacheDir();
            if (!cacheDir.exists()) {
                cacheDir.mkdirs();
            }
            Intrinsics.checkNotNull(cacheDir);
            return getFolderSize(cacheDir);
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final void clearCacheDir() {
        try {
            File cacheDir = AppInfo.getAppContext().getCacheDir();
            Intrinsics.checkNotNull(cacheDir);
            deleteFiles(cacheDir);
            cacheDir.mkdirs();
        } catch (Exception unused) {
        }
    }

    public final long getFolderSize(@NotNull File file) {
        long length;
        Intrinsics.checkNotNullParameter(file, "file");
        long j = 0;
        try {
            File[] fileArrListFiles = file.listFiles();
            int length2 = fileArrListFiles.length;
            for (int i = 0; i < length2; i++) {
                if (fileArrListFiles[i].isDirectory()) {
                    File file2 = fileArrListFiles[i];
                    Intrinsics.checkNotNullExpressionValue(file2, "get(...)");
                    length = getFolderSize(file2);
                } else {
                    length = fileArrListFiles[i].length();
                }
                j += length;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return j;
    }

    @NotNull
    public final String getFormatSize(long size) {
        double d = size / 1024.0f;
        if (d < 1.0d) {
            StringBuilder sb = new StringBuilder();
            sb.append(size);
            sb.append('B');
            return sb.toString();
        }
        double d2 = 1024.0f;
        double d3 = d / d2;
        if (d3 < 1.0d) {
            return new BigDecimal(d).setScale(2, 4).toPlainString() + "KB";
        }
        double d4 = d3 / d2;
        if (d4 < 1.0d) {
            return new BigDecimal(d3).setScale(2, 4).toPlainString() + "MB";
        }
        double d5 = d4 / d2;
        if (d5 < 1.0d) {
            return new BigDecimal(d4).setScale(2, 4).toPlainString() + "GB";
        }
        return new BigDecimal(d5).setScale(2, 4).toPlainString() + "TB";
    }
}
