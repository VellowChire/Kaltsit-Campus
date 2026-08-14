package com.byazt.p755wv;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p376ft.InterfaceC7877i;
import com.byazt.p376ft.InterfaceC7881w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.wv.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_ASYNC, 16})
public class C10559vf {
    /* JADX INFO: renamed from: vf */
    public static long m51616vf(int i, Context context, InterfaceC7877i interfaceC7877i) {
        return m51611a(i, context, interfaceC7877i);
    }

    /* JADX INFO: renamed from: a */
    private static long m51611a(int i, Context context, InterfaceC7877i interfaceC7877i) {
        if (context == null) {
            return i;
        }
        Runtime runtime = Runtime.getRuntime();
        long jFreeMemory = runtime.freeMemory() / 1048576;
        long jMaxMemory = (runtime.maxMemory() / 1048576) - (runtime.totalMemory() / 1048576);
        if (jMaxMemory <= 0) {
            if (jFreeMemory <= 2) {
                return 1L;
            }
            if (jFreeMemory <= 10) {
                return Math.min(i, 10);
            }
            return Math.min((jFreeMemory / 2) * 10, i);
        }
        long j = ((jFreeMemory + jMaxMemory) - 10) / 2;
        if (j <= 2) {
            return 1L;
        }
        if (j <= 10) {
            return Math.min(i, 10);
        }
        return Math.min(j * 10, i);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m51617vf(InterfaceC7877i interfaceC7877i) {
        InterfaceC7881w interfaceC7881wMo34784a = interfaceC7877i.mo34784a();
        return (interfaceC7881wMo34784a == null || TextUtils.isEmpty(interfaceC7881wMo34784a.mo34842vf())) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m51612a(InterfaceC7877i interfaceC7877i) {
        InterfaceC7881w interfaceC7881wMo34784a = interfaceC7877i.mo34784a();
        return (interfaceC7881wMo34784a == null || TextUtils.isEmpty(interfaceC7881wMo34784a.mo34837a())) ? false : true;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m51615t(InterfaceC7877i interfaceC7877i) {
        InterfaceC7881w interfaceC7881wMo34784a = interfaceC7877i.mo34784a();
        return (interfaceC7881wMo34784a == null || TextUtils.isEmpty(interfaceC7881wMo34784a.mo34838dt())) ? false : true;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m51613dt(InterfaceC7877i interfaceC7877i) {
        InterfaceC7881w interfaceC7881wMo34784a = interfaceC7877i.mo34784a();
        return (interfaceC7881wMo34784a == null || TextUtils.isEmpty(interfaceC7881wMo34784a.mo34839i())) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m51614i(InterfaceC7877i interfaceC7877i) {
        InterfaceC7881w interfaceC7881wMo34784a = interfaceC7877i.mo34784a();
        return (interfaceC7881wMo34784a == null || TextUtils.isEmpty(interfaceC7881wMo34784a.mo34840t())) ? false : true;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m51618w(InterfaceC7877i interfaceC7877i) {
        InterfaceC7881w interfaceC7881wMo34784a = interfaceC7877i.mo34784a();
        return (interfaceC7881wMo34784a == null || TextUtils.isEmpty(interfaceC7881wMo34784a.mo34843w())) ? false : true;
    }
}
