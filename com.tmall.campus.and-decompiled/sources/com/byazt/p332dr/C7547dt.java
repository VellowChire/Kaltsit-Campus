package com.byazt.p332dr;

import com.byazt.p463jn.C8532fo;
import com.byazt.p463jn.C8534i;
import com.byazt.p463jn.C8535l;
import com.byazt.p463jn.C8536mj;
import com.byazt.p463jn.C8538vf;
import com.byazt.p463jn.C8539w;
import com.byazt.p463jn.C8541z;
import com.byazt.p511lx.InterfaceC8867a;
import com.byazt.p511lx.InterfaceC8873vf;
import com.byazt.p523mj.C8950dt;
import com.byazt.p523mj.C8951i;
import com.byazt.p523mj.C8952mj;
import com.byazt.p523mj.C8953t;
import com.byazt.p523mj.C8954vf;
import com.byazt.p523mj.C8955w;
import com.byazt.p523mj.C8956y;
import com.byazt.p647sb.C9885a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.dr.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_VIDEO_WINDOW_SIZE, 71})
public class C7547dt {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC8873vf m32227vf(C9885a c9885a, InterfaceC8867a interfaceC8867a) {
        if (c9885a == null) {
            return null;
        }
        int iM47765lg = c9885a.m47765lg();
        switch (c9885a.m47788ww()) {
            case 1:
                return new C8538vf(interfaceC8867a);
            case 2:
                return new C8536mj(interfaceC8867a);
            case 3:
                return new C8535l(interfaceC8867a);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (iM47765lg == 4) {
                    return new C8532fo(interfaceC8867a);
                }
                if (iM47765lg == 5) {
                    return new C8534i(interfaceC8867a);
                }
                if (iM47765lg == 3) {
                    return new C8538vf(interfaceC8867a);
                }
                return new C8532fo(interfaceC8867a);
            case 7:
                if (iM47765lg == 6) {
                    return new C8541z(interfaceC8867a);
                }
                if (iM47765lg == 7) {
                    return new C8539w(interfaceC8867a);
                }
                if (iM47765lg == 8) {
                    return new C8536mj(interfaceC8867a);
                }
                return new C8541z(interfaceC8867a);
            case 8:
                return new C8539w(interfaceC8867a);
            case 9:
                return new C8534i(interfaceC8867a);
            case 10:
                if (iM47765lg == 1) {
                    return new C8536mj(interfaceC8867a);
                }
                if (iM47765lg == 2) {
                    return new C8539w(interfaceC8867a);
                }
                return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC8873vf m32228vf(String str, C9885a c9885a, InterfaceC8867a interfaceC8867a) {
        if (c9885a == null) {
            return null;
        }
        int iM47765lg = c9885a.m47765lg();
        switch (c9885a.m47788ww()) {
            case 1:
                return new C8954vf(str, interfaceC8867a);
            case 2:
                return new C8955w(str, interfaceC8867a);
            case 3:
                return new C8956y(str, interfaceC8867a);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (iM47765lg == 4) {
                    return new C8950dt(str, interfaceC8867a);
                }
                if (iM47765lg == 5) {
                    return new C8953t(str, interfaceC8867a);
                }
                if (iM47765lg == 3) {
                    return new C8954vf(str, interfaceC8867a);
                }
                return new C8950dt(str, interfaceC8867a);
            case 7:
                if (iM47765lg == 6) {
                    return new C8952mj(str, interfaceC8867a);
                }
                if (iM47765lg == 7) {
                    return new C8951i(str, interfaceC8867a);
                }
                if (iM47765lg == 8) {
                    return new C8955w(str, interfaceC8867a);
                }
                return new C8952mj(str, interfaceC8867a);
            case 8:
                return new C8951i(str, interfaceC8867a);
            case 9:
                return new C8953t(str, interfaceC8867a);
            case 10:
                if (iM47765lg == 1) {
                    return new C8955w(str, interfaceC8867a);
                }
                if (iM47765lg == 2) {
                    return new C8951i(str, interfaceC8867a);
                }
                return null;
        }
    }
}
