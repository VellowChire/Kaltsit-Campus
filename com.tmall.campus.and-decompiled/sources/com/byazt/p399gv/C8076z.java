package com.byazt.p399gv;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p309cr.C7414a;
import com.byazt.p353ep.C7669a;
import com.byazt.p484kl.C8659vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8834y;
import com.byazt.p575oy.C9390c;
import com.byazt.p611qp.InterfaceC9643vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;

/* JADX INFO: renamed from: com.byazt.gv.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8076z {

    /* JADX INFO: renamed from: a */
    public static volatile InterfaceC9643vf f34857a = null;

    /* JADX INFO: renamed from: dt */
    public static String f34858dt = null;

    /* JADX INFO: renamed from: i */
    public static String f34859i = null;

    /* JADX INFO: renamed from: t */
    public static volatile InterfaceC9643vf f34860t = null;

    /* JADX INFO: renamed from: vf */
    public static String f34861vf = null;

    /* JADX INFO: renamed from: w */
    public static int f34862w = 1;

    /* JADX INFO: renamed from: mj */
    private static InterfaceC9643vf m36214mj() {
        if (f34857a == null) {
            synchronized (C8076z.class) {
                try {
                    if (f34857a == null) {
                        C8659vf c8659vf = new C8659vf();
                        f34857a = c8659vf;
                        c8659vf.setRootDir(m36212g());
                        f34857a.clearCache();
                    }
                } finally {
                }
            }
        }
        return f34857a;
    }

    /* JADX INFO: renamed from: y */
    private static InterfaceC9643vf m36220y() {
        if (f34860t == null) {
            synchronized (C8076z.class) {
                try {
                    if (f34860t == null) {
                        InterfaceC9643vf interfaceC9643vfCreateVideoCacheDir = C7414a.m31205vf().createVideoCacheDir();
                        f34860t = interfaceC9643vfCreateVideoCacheDir;
                        interfaceC9643vfCreateVideoCacheDir.setRootDir(m36212g());
                        f34860t.clearCache();
                    }
                } finally {
                }
            }
        }
        return f34860t;
    }

    /* JADX INFO: renamed from: g */
    private static String m36212g() {
        if (!TextUtils.isEmpty(f34861vf)) {
            return f34861vf;
        }
        int iM52361qr = C9390c.m44357a().m52361qr();
        f34862w = iM52361qr;
        String strM36209a = m36209a(iM52361qr);
        f34861vf = strM36209a;
        return strM36209a;
    }

    /* JADX INFO: renamed from: a */
    private static String m36209a(int i) {
        File fileM41186vf;
        Context context = C9390c.getContext();
        if (i == 1) {
            C8826qa.m41136vf("CacheDirConstants", "使用内部存储");
            fileM41186vf = C8834y.m41178a(context, C7669a.m33293vf(), "tt_ad");
        } else {
            C8826qa.m41136vf("CacheDirConstants", "使用外部存储");
            fileM41186vf = C8834y.m41186vf(context, C7669a.m33293vf(), "tt_ad");
        }
        if (fileM41186vf.isFile()) {
            fileM41186vf.delete();
        }
        if (!fileM41186vf.exists()) {
            fileM41186vf.mkdirs();
        }
        return fileM41186vf.getAbsolutePath();
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC9643vf m36216vf(int i) {
        if (i == 1) {
            return m36220y();
        }
        return m36214mj();
    }

    /* JADX INFO: renamed from: vf */
    public static String m36217vf() {
        return m36212g() + File.separator + "video_brand";
    }

    /* JADX INFO: renamed from: a */
    public static String[] m36210a() {
        String strM36209a = m36209a(1);
        InterfaceC9643vf interfaceC9643vfCreateVideoCacheDir = C7414a.m31205vf().createVideoCacheDir();
        interfaceC9643vfCreateVideoCacheDir.setRootDir(strM36209a);
        String strM36209a2 = m36209a(0);
        InterfaceC9643vf interfaceC9643vfCreateVideoCacheDir2 = C7414a.m31205vf().createVideoCacheDir();
        interfaceC9643vfCreateVideoCacheDir2.setRootDir(strM36209a2);
        return new String[]{interfaceC9643vfCreateVideoCacheDir.getBrandCacheDir(), interfaceC9643vfCreateVideoCacheDir.getSplashCacheDir(), interfaceC9643vfCreateVideoCacheDir.getRewardFullCacheDir(), interfaceC9643vfCreateVideoCacheDir.getOtherCacheDir(), interfaceC9643vfCreateVideoCacheDir2.getBrandCacheDir(), interfaceC9643vfCreateVideoCacheDir2.getSplashCacheDir(), interfaceC9643vfCreateVideoCacheDir2.getRewardFullCacheDir(), interfaceC9643vfCreateVideoCacheDir2.getOtherCacheDir()};
    }

    /* JADX INFO: renamed from: t */
    public static long[] m36215t() {
        return new long[]{10485760, 20971520, 31457280, 20971520, 10485760, 20971520, 31457280, 20971520};
    }

    /* JADX INFO: renamed from: dt */
    public static int m36211dt() {
        return f34862w;
    }

    /* JADX INFO: renamed from: vf */
    public static String m36218vf(String str) {
        return m36212g() + File.separator + str;
    }

    /* JADX INFO: renamed from: i */
    public static String m36213i() {
        if (f34858dt == null) {
            f34858dt = m36218vf("splash_image");
        }
        return f34858dt;
    }

    /* JADX INFO: renamed from: w */
    public static String m36219w() {
        if (f34859i == null) {
            f34859i = m36218vf("image");
        }
        return f34859i;
    }
}
