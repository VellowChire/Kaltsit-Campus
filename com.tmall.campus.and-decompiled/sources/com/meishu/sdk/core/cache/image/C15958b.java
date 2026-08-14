package com.meishu.sdk.core.cache.image;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.cache.C15955c;
import com.meishu.sdk.core.cache.InterfaceC15956d;
import com.meishu.sdk.core.domain.HttpResponse;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import com.meishu.sdk.core.utils.LogUtil;
import java.io.File;
import java.io.IOException;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.meishu.sdk.core.cache.image.b */
/* JADX INFO: compiled from: ImageDownloadTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15958b implements InterfaceC16134y {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C15959c f59823a;

    public C15958b(C15959c c15959c) {
        this.f59823a = c15959c;
    }

    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    public void onFailure(@NotNull IOException iOException) {
        C15959c.m71687a(this.f59823a, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    @Override // com.meishu.sdk.core.utils.InterfaceC16134y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onResponse(HttpResponse<byte[]> httpResponse) throws IOException {
        int i;
        Iterator<SoftReference<InterfaceC15956d>> it;
        try {
            if (httpResponse.isSuccessful()) {
                C15959c c15959c = this.f59823a;
                synchronized (c15959c.f59826c) {
                    try {
                        it = c15959c.f59824a.iterator();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    } finally {
                    }
                    while (it.hasNext()) {
                        it.next().get().mo71681a();
                    }
                }
                byte[] responseBody = httpResponse.getResponseBody();
                if (responseBody == null || responseBody.length <= 0) {
                    i = 3;
                } else {
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(responseBody, 0, responseBody.length);
                    if (bitmapDecodeByteArray != null) {
                        String str = this.f59823a.f59825b;
                        try {
                            File fileM71674a = C15948g.m71674a(str, (String) null);
                            File fileM71674a2 = C15948g.m71674a(str, "temp");
                            if (fileM71674a2.exists()) {
                                fileM71674a2.delete();
                            }
                            C15948g.m71676a(fileM71674a2, responseBody);
                            if (!fileM71674a2.renameTo(fileM71674a)) {
                                Log.d("BQUtility", "storeSyncWithTemp rename error");
                            }
                            if (fileM71674a == null || !fileM71674a.exists() || fileM71674a.length() <= 0) {
                                ConcurrentHashMap<String, InterfaceC15957a> concurrentHashMap = C15955c.f59822a;
                                LogUtil.m71806w("c", "image file save error");
                            }
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            ConcurrentHashMap<String, InterfaceC15957a> concurrentHashMap2 = C15955c.f59822a;
                            LogUtil.m71806w("c", "image file save error");
                        }
                        C15959c.m71688a(this.f59823a, bitmapDecodeByteArray, responseBody);
                        return;
                    }
                    i = 4;
                }
            }
            C15959c.m71687a(this.f59823a, i);
        } catch (Throwable unused) {
            C15959c.m71687a(this.f59823a, 9);
        }
    }
}
