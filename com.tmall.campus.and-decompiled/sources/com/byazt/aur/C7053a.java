package com.byazt.aur;

import android.view.LayoutInflater;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.FieldUtils;
import com.luck.picture.lib.config.PictureConfig;

/* JADX INFO: renamed from: com.byazt.aur.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, PictureConfig.REQUEST_CAMERA, 63})
public class C7053a {
    /* JADX INFO: renamed from: vf */
    public static void m27528vf(LayoutInflater layoutInflater) {
        try {
            FieldUtils.writeField(layoutInflater, "mFactory", (Object) null);
        } catch (Throwable unused) {
            ZeusLogger.m55334w(ZeusLogger.TAG_RESOURCES, "clearFactory failed.");
        }
        try {
            FieldUtils.writeField(layoutInflater, "mFactory2", (Object) null);
        } catch (Throwable unused2) {
            ZeusLogger.m55334w(ZeusLogger.TAG_RESOURCES, "clearFactory failed.");
        }
    }
}
