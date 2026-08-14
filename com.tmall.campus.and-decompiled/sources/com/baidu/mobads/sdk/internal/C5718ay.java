package com.baidu.mobads.sdk.internal;

import androidx.annotation.NonNull;
import androidx.exifinterface.media.ExifInterface;
import com.baidu.mobads.sdk.api.IXAdContainerFactory;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import mtopsdk.network.impl.ResponseProtocolType;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.ay */
/* JADX INFO: loaded from: classes2.dex */
public class C5718ay extends C5717ax {

    /* JADX INFO: renamed from: b */
    public static final String f21134b = "logout";

    /* JADX INFO: renamed from: c */
    private static final String[] f21135c = {"#", "#", "V", "D", "I", ExifInterface.LONGITUDE_WEST, ExifInterface.LONGITUDE_EAST, "A"};

    @Override // com.baidu.mobads.sdk.internal.C5717ax, com.baidu.mobads.sdk.internal.C5719az.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo18066a() {
        return f21134b;
    }

    @Override // com.baidu.mobads.sdk.internal.C5717ax, com.baidu.mobads.sdk.internal.C5719az.a
    /* JADX INFO: renamed from: a */
    public void mo18067a(int i, String str, String str2, Throwable th) {
        try {
            IXAdContainerFactory iXAdContainerFactoryM17904c = C5694aa.m17892a().m17904c();
            if (iXAdContainerFactoryM17904c != null) {
                iXAdContainerFactoryM17904c.getRemoteParam("debugLogout", (new SimpleDateFormat("yyyy-MM-dd hh:mm:ss.SSS", Locale.getDefault()).format(new Date()) + TextNode.PADDING_TEXT + f21135c[i] + "/" + str + ResponseProtocolType.COMMENT) + "当前线程：" + Thread.currentThread().getName() + ";  调用位置：" + m18072c() + ";  打印消息：" + str2 + "\n");
            }
        } catch (Throwable unused) {
        }
    }
}
