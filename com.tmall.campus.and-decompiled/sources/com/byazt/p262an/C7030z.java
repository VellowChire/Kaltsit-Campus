package com.byazt.p262an;

import com.byazt.p430ib.EnumC8240e;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;
import java.net.ProtocolException;

/* JADX INFO: renamed from: com.byazt.an.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public final class C7030z {

    /* JADX INFO: renamed from: a */
    public final int f28530a;

    /* JADX INFO: renamed from: t */
    public final String f28531t;

    /* JADX INFO: renamed from: vf */
    public final EnumC8240e f28532vf;

    public C7030z(EnumC8240e enumC8240e, int i, String str) {
        this.f28532vf = enumC8240e;
        this.f28530a = i;
        this.f28531t = str;
    }

    /* JADX INFO: renamed from: vf */
    public static C7030z m27031vf(String str) throws IOException {
        EnumC8240e enumC8240e;
        int i;
        String strSubstring;
        if (str.startsWith("HTTP/1.")) {
            i = 9;
            if (str.length() < 9 || str.charAt(8) != ' ') {
                throw new ProtocolException("Unexpected status line: " + str);
            }
            int iCharAt = str.charAt(7) - '0';
            if (iCharAt == 0) {
                enumC8240e = EnumC8240e.HTTP_1_0;
            } else if (iCharAt == 1) {
                enumC8240e = EnumC8240e.HTTP_1_1;
            } else {
                throw new ProtocolException("Unexpected status line: " + str);
            }
        } else if (str.startsWith("ICY ")) {
            enumC8240e = EnumC8240e.HTTP_1_0;
            i = 4;
        } else {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        int i2 = i + 3;
        if (str.length() < i2) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
        try {
            int i3 = Integer.parseInt(str.substring(i, i2));
            if (str.length() <= i2) {
                strSubstring = "";
            } else {
                if (str.charAt(i2) != ' ') {
                    throw new ProtocolException("Unexpected status line: " + str);
                }
                strSubstring = str.substring(i + 4);
            }
            return new C7030z(enumC8240e, i3, strSubstring);
        } catch (NumberFormatException unused) {
            throw new ProtocolException("Unexpected status line: " + str);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f28532vf == EnumC8240e.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.f28530a);
        if (this.f28531t != null) {
            sb.append(' ');
            sb.append(this.f28531t);
        }
        return sb.toString();
    }
}
