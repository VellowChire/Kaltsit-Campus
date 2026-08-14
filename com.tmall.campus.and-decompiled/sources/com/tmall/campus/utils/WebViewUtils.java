package com.tmall.campus.utils;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.WebView;
import androidx.annotation.RequiresApi;
import com.taobao.android.weex_framework.util.AtomString;
import io.noties.markwon.image.file.FileSchemeHandler;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WebViewUtils.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/utils/WebViewUtils;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "handleWebViewDir", "(Landroid/content/Context;)V", "Ljava/io/File;", FileSchemeHandler.SCHEME, "tryLockOrRecreateFile", "(Ljava/io/File;)V", "", "deleted", "createFile", "(Ljava/io/File;Z)V", "<init>", "()V", "campus_utils_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nWebViewUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WebViewUtils.kt\ncom/tmall/campus/utils/WebViewUtils\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,130:1\n1#2:131\n*E\n"})
public final class WebViewUtils {

    @NotNull
    public static final WebViewUtils INSTANCE = new WebViewUtils();

    public final void handleWebViewDir(@NotNull Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            HashSet hashSet = new HashSet();
            String absolutePath = context.getDataDir().getAbsolutePath();
            String currentProcessName = AppInfo.INSTANCE.getCurrentProcessName();
            OSUtils oSUtils = OSUtils.INSTANCE;
            if (oSUtils.isEmui()) {
                File file = new File(absolutePath + "/app_hws_webview");
                if (!file.exists()) {
                    file.mkdirs();
                }
            }
            if (!TextUtils.equals(context.getPackageName(), currentProcessName)) {
                if (TextUtils.isEmpty(currentProcessName)) {
                    currentProcessName = context.getPackageName();
                    Intrinsics.checkNotNullExpressionValue(currentProcessName, "getPackageName(...)");
                }
                WebView.setDataDirectorySuffix(currentProcessName);
                String str = '_' + currentProcessName;
                hashSet.add(absolutePath + "/app_webview" + str + "/webview_data.lock");
                if (oSUtils.isEmui()) {
                    hashSet.add(absolutePath + "/app_hws_webview" + str + "/webview_data.lock");
                    StringBuilder sb = new StringBuilder();
                    sb.append(absolutePath);
                    sb.append("/app_hws_webview");
                    sb.append(str);
                    File file2 = new File(sb.toString());
                    if (!file2.exists()) {
                        file2.mkdirs();
                    }
                }
            } else {
                String str2 = '_' + currentProcessName;
                hashSet.add(absolutePath + "/app_webview/webview_data.lock");
                hashSet.add(absolutePath + "/app_webview" + str2 + "/webview_data.lock");
                if (oSUtils.isEmui()) {
                    hashSet.add(absolutePath + "/app_hws_webview/webview_data.lock");
                    hashSet.add(absolutePath + "/app_hws_webview" + str2 + "/webview_data.lock");
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(absolutePath);
                    sb2.append("/app_hws_webview");
                    sb2.append(str2);
                    File file3 = new File(sb2.toString());
                    if (!file3.exists()) {
                        file3.mkdirs();
                    }
                }
            }
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                File file4 = new File((String) it.next());
                if (file4.exists()) {
                    tryLockOrRecreateFile(file4);
                    break;
                }
            }
            if (OSUtils.INSTANCE.isEmui() && (!hashSet.isEmpty())) {
                Iterator it2 = hashSet.iterator();
                while (true) {
                    obj = null;
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next = it2.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) "/app_hws_webview", false, 2, (Object) null)) {
                        obj = next;
                        break;
                    }
                }
                String str3 = (String) obj;
                if (str3 != null) {
                    File file5 = new File(str3);
                    if (file5.exists()) {
                        return;
                    }
                    try {
                        File parentFile = file5.getParentFile();
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                        file5.createNewFile();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @RequiresApi(28)
    public final void tryLockOrRecreateFile(File file) {
        if (file.exists()) {
            try {
                FileLock fileLockTryLock = new RandomAccessFile(file, "rw").getChannel().tryLock();
                if (fileLockTryLock != null) {
                    fileLockTryLock.close();
                } else {
                    createFile(file, file.delete());
                }
            } catch (Exception e) {
                e.printStackTrace();
                createFile(file, file.exists() ? file.delete() : false);
            }
        }
    }

    public final void createFile(File file, boolean deleted) {
        if (deleted) {
            try {
                if (file.exists()) {
                    return;
                }
                file.createNewFile();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
