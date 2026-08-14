package com.byazt.nmd;

import com.byazt.p492kw.C8749w;
import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.nmd.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DANGER_BUFFER_THRESHOLD, 15})
public final class C9178t {

    /* JADX INFO: renamed from: g */
    public final int f40807g;

    /* JADX INFO: renamed from: mj */
    public final C8749w f40808mj;

    /* JADX INFO: renamed from: y */
    public final C8749w f40809y;

    /* JADX INFO: renamed from: vf */
    public static final C8749w f40805vf = C8749w.m40648vf(SymbolExpUtil.SYMBOL_COLON);

    /* JADX INFO: renamed from: a */
    public static final C8749w f40801a = C8749w.m40648vf(":status");

    /* JADX INFO: renamed from: t */
    public static final C8749w f40804t = C8749w.m40648vf(":method");

    /* JADX INFO: renamed from: dt */
    public static final C8749w f40802dt = C8749w.m40648vf(":path");

    /* JADX INFO: renamed from: i */
    public static final C8749w f40803i = C8749w.m40648vf(":scheme");

    /* JADX INFO: renamed from: w */
    public static final C8749w f40806w = C8749w.m40648vf(":authority");

    public C9178t(String str, String str2) {
        this(C8749w.m40648vf(str), C8749w.m40648vf(str2));
    }

    public C9178t(C8749w c8749w, String str) {
        this(c8749w, C8749w.m40648vf(str));
    }

    public C9178t(C8749w c8749w, C8749w c8749w2) {
        this.f40808mj = c8749w;
        this.f40809y = c8749w2;
        this.f40807g = c8749w.mo40522mj() + 32 + c8749w2.mo40522mj();
    }

    public boolean equals(Object obj) {
        if (obj instanceof C9178t) {
            C9178t c9178t = (C9178t) obj;
            if (this.f40808mj.equals(c9178t.f40808mj) && this.f40809y.equals(c9178t.f40809y)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((this.f40808mj.hashCode() + 527) * 31) + this.f40809y.hashCode();
    }

    public String toString() {
        return C9649t.m46150vf("%s: %s", this.f40808mj.mo40526vf(), this.f40809y.mo40526vf());
    }
}
