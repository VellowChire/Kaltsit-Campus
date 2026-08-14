package com.byazt.p799yw;

import com.byazt.p482kj.C8644qa;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9438vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10370t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Deque;

/* JADX INFO: renamed from: com.byazt.yw.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C11022y extends AbstractC11021w {
    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        if (!C9438vf.m45088dt(m53808vf(i, str))) {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        int i2 = i + 1;
        String str2 = new String(new char[]{m53808vf(i, str), m53808vf(i2, str)});
        if (EnumC10370t.m50625vf(str2) != null) {
            deque.push(new C8644qa(EnumC10370t.m50625vf(str2)));
            return i + 2;
        }
        String strValueOf = String.valueOf(m53808vf(i, str));
        if (EnumC10370t.m50625vf(strValueOf) != null) {
            deque.push(new C8644qa(EnumC10370t.m50625vf(strValueOf)));
            return i2;
        }
        throw new IllegalArgumentException("Unrecognized:" + strValueOf + "examine:" + str.substring(0, i));
    }
}
