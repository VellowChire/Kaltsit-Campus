package com.byazt.p623rd;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.byazt.ckr.C7388vf;
import com.byazt.orr.C9361i;
import com.byazt.p364fe.C7763dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11145w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.rd.l */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9726l {
    /* JADX INFO: renamed from: vf */
    public static void m46849vf(Activity activity, final String[] strArr, final InterfaceC9732w interfaceC9732w) {
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(strArr[i])) {
                    C7763dt c7763dtM44938tn = C9420y.m44864qa().m44938tn();
                    if (c7763dtM44938tn != null && interfaceC9732w != null && !c7763dtM44938tn.isCanUseWriteExternal()) {
                        interfaceC9732w.mo46894vf("android.permission.WRITE_EXTERNAL_STORAGE");
                        return;
                    }
                } else {
                    i++;
                }
            }
        }
        if (C7388vf.m31151vf(activity) < 23) {
            if (interfaceC9732w != null) {
                interfaceC9732w.mo46893vf();
                return;
            }
            return;
        }
        if (strArr == null || strArr.length <= 0) {
            if (interfaceC9732w != null) {
                interfaceC9732w.mo46893vf();
                return;
            }
            return;
        }
        long jHashCode = activity.hashCode();
        for (String str : strArr) {
            jHashCode += (long) str.hashCode();
        }
        if (activity.getApplicationInfo().targetSdkVersion >= 33 && Build.VERSION.SDK_INT >= 33 && strArr.length == 1) {
            String str2 = strArr[0];
            if (TextUtils.equals(str2, "android.permission.READ_EXTERNAL_STORAGE") || TextUtils.equals(str2, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (interfaceC9732w != null) {
                    interfaceC9732w.mo46894vf(str2);
                }
                C10944h.m53426vf().m53493vf(false, new String[]{str2});
                return;
            }
        }
        C11145w.m54679vf(String.valueOf(jHashCode), strArr, new C11145w.vf() { // from class: com.byazt.rd.l.1
            @Override // com.byazt.p817zn.C11145w.vf
            /* JADX INFO: renamed from: vf */
            public void mo46851vf() {
                InterfaceC9732w interfaceC9732w2 = interfaceC9732w;
                if (interfaceC9732w2 != null) {
                    interfaceC9732w2.mo46893vf();
                }
                C10944h.m53426vf().m53493vf(true, strArr);
            }

            @Override // com.byazt.p817zn.C11145w.vf
            /* JADX INFO: renamed from: vf */
            public void mo46852vf(String str3) {
                InterfaceC9732w interfaceC9732w2 = interfaceC9732w;
                if (interfaceC9732w2 != null) {
                    interfaceC9732w2.mo46894vf(str3);
                }
                C10944h.m53426vf().m53493vf(false, new String[]{str3});
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46850vf(Context context, String str) {
        C7763dt c7763dtM44880cz;
        if ("android.permission.WRITE_EXTERNAL_STORAGE".equalsIgnoreCase(str) && (c7763dtM44880cz = C9420y.m44864qa().m44880cz()) != null && !c7763dtM44880cz.isCanUseWriteExternal()) {
            return false;
        }
        if (context == null) {
            context = C9390c.getContext();
        }
        return C9361i.m44241vf().m44248vf(context, str);
    }
}
