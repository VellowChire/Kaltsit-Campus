package com.meishu.sdk.core.cache;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.meishu.sdk.core.bquery.C15948g;
import com.meishu.sdk.core.cache.image.C15958b;
import com.meishu.sdk.core.cache.image.C15959c;
import com.meishu.sdk.core.cache.image.InterfaceC15957a;
import com.meishu.sdk.core.utils.C16063a0;
import com.meishu.sdk.core.utils.InterfaceC16134y;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.meishu.sdk.core.cache.c */
/* JADX INFO: compiled from: ImageSourceHelper.java */
/* JADX INFO: loaded from: classes5.dex */
public class C15955c {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap<String, InterfaceC15957a> f59822a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public static void m71685a(String str, InterfaceC15956d interfaceC15956d) {
        Bitmap bitmapDecodeByteArray;
        if (TextUtils.isEmpty(str)) {
            interfaceC15956d.mo71682a(0);
            return;
        }
        try {
            File fileM71674a = C15948g.m71674a(str, (String) null);
            if (fileM71674a != null && fileM71674a.exists() && fileM71674a.length() > 0) {
                if (System.currentTimeMillis() - fileM71674a.lastModified() < 86400000) {
                    byte[] bArrM71677a = C15948g.m71677a(fileM71674a.getAbsolutePath());
                    if (bArrM71677a != null && bArrM71677a.length > 0 && (bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrM71677a, 0, bArrM71677a.length)) != null) {
                        interfaceC15956d.mo71683a(bitmapDecodeByteArray, bArrM71677a, true);
                        return;
                    }
                } else {
                    try {
                        fileM71674a.delete();
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
            String strM71679b = C15948g.m71679b(str);
            ConcurrentHashMap<String, InterfaceC15957a> concurrentHashMap = f59822a;
            if (concurrentHashMap.containsKey(strM71679b)) {
                concurrentHashMap.get(strM71679b).mo71686a(interfaceC15956d);
                interfaceC15956d.mo71681a();
            } else {
                C15959c c15959cMo71686a = new C15959c(str, new C15954b(str)).mo71686a(interfaceC15956d);
                concurrentHashMap.put(strM71679b, c15959cMo71686a);
                C16063a0.m71818a(c15959cMo71686a.f59825b, (InterfaceC16134y) new C15958b(c15959cMo71686a), false);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            interfaceC15956d.mo71682a(9);
        }
    }
}
