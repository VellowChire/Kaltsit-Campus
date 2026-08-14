package com.tmall.campus.p1490dx.base;

import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.tmall.campus.logger.Logger;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p1590io.CloseableKt;
import kotlin.p1590io.TextStreamsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: DxUtil.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0006\u001a\u00020\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m86443d2 = {"", "urlString", "downloadMockData", "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;", "", "isValidTarget", "(Lcom/taobao/android/dinamicx/template/download/DXTemplateItem;)Z", "campus_dx_release"}, m86444k = 2, m86445mv = {1, 9, 0})
public final class DxUtilKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0098  */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.net.HttpURLConnection] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String downloadMockData(@NotNull String urlString) throws Throwable {
        Throwable th;
        HttpURLConnection httpURLConnection;
        Intrinsics.checkNotNullParameter(urlString, "urlString");
        String str = null;
        try {
            try {
                URLConnection uRLConnectionOpenConnection = new URL(urlString).openConnection();
                Intrinsics.checkNotNull(uRLConnectionOpenConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                try {
                    httpURLConnection.setRequestMethod("GET");
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                    httpURLConnection.setDoInput(true);
                    if (httpURLConnection.getResponseCode() == 200) {
                        InputStream inputStream = httpURLConnection.getInputStream();
                        try {
                            InputStreamReader inputStreamReader = new InputStreamReader(inputStream);
                            try {
                                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    String text = TextStreamsKt.readText(bufferedReader);
                                    CloseableKt.closeFinally(bufferedReader, null);
                                    CloseableKt.closeFinally(inputStreamReader, null);
                                    CloseableKt.closeFinally(inputStream, null);
                                    str = text;
                                } finally {
                                }
                            } finally {
                            }
                        } finally {
                        }
                    }
                } catch (Exception e) {
                    e = e;
                    Logger.e$default(Logger.INSTANCE, "DX", "downloadDx error " + e.getMessage(), null, 4, null);
                    if (httpURLConnection != null) {
                    }
                    return str;
                }
            } catch (Throwable th2) {
                th = th2;
                if (urlString != 0) {
                    urlString.disconnect();
                }
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            httpURLConnection = null;
        } catch (Throwable th3) {
            th = th3;
            urlString = 0;
            if (urlString != 0) {
            }
            throw th;
        }
        httpURLConnection.disconnect();
        return str;
    }

    public static final boolean isValidTarget(@NotNull DXTemplateItem dXTemplateItem) {
        String str;
        Intrinsics.checkNotNullParameter(dXTemplateItem, "<this>");
        String str2 = dXTemplateItem.name;
        return (str2 == null || StringsKt__StringsJVMKt.isBlank(str2) || (str = dXTemplateItem.templateUrl) == null || StringsKt__StringsJVMKt.isBlank(str)) ? false : true;
    }
}
