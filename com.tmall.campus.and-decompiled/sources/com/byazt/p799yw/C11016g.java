package com.byazt.p799yw;

import com.byazt.p482kj.C8634fo;
import com.byazt.p541ng.InterfaceC9137vf;
import com.byazt.p578pa.C9437a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10367a;
import com.byazt.p729vv.EnumC10368dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Deque;
import java.util.LinkedList;

/* JADX INFO: renamed from: com.byazt.yw.g */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 594, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C11016g extends AbstractC11021w {
    @Override // com.byazt.p799yw.AbstractC11021w
    /* JADX INFO: renamed from: vf */
    public int mo53804vf(String str, int i, Deque<InterfaceC10322vf> deque, InterfaceC9137vf interfaceC9137vf) {
        InterfaceC10322vf interfaceC10322vfPollFirst;
        if (')' != m53808vf(i, str)) {
            return interfaceC9137vf.mo36533vf(str, i, deque);
        }
        LinkedList<InterfaceC10322vf> linkedList = new LinkedList();
        while (true) {
            interfaceC10322vfPollFirst = deque.pollFirst();
            if (interfaceC10322vfPollFirst == null || interfaceC10322vfPollFirst.mo39987vf() == EnumC10368dt.LEFT_PAREN || ((interfaceC10322vfPollFirst instanceof C8634fo) && interfaceC10322vfPollFirst.mo39987vf() == EnumC10367a.METHOD && !((C8634fo) interfaceC10322vfPollFirst).m39992t())) {
                break;
            }
            linkedList.addFirst(interfaceC10322vfPollFirst);
        }
        if (interfaceC10322vfPollFirst == null) {
            throw new IllegalArgumentException(str.substring(0, i));
        }
        if (interfaceC10322vfPollFirst.mo39987vf() == EnumC10367a.METHOD) {
            C8634fo c8634fo = (C8634fo) interfaceC10322vfPollFirst;
            LinkedList linkedList2 = new LinkedList();
            LinkedList linkedList3 = new LinkedList();
            for (InterfaceC10322vf interfaceC10322vf : linkedList) {
                if (interfaceC10322vf.mo39987vf() == EnumC10368dt.COMMA) {
                    linkedList2.add(C9437a.m45084vf(linkedList3, str, i));
                    linkedList3.clear();
                } else {
                    linkedList3.addLast(interfaceC10322vf);
                }
            }
            if (!linkedList3.isEmpty()) {
                linkedList2.add(C9437a.m45084vf(linkedList3, str, i));
            }
            c8634fo.m39994vf((InterfaceC10322vf[]) linkedList2.toArray(new InterfaceC10322vf[linkedList2.size()]));
            c8634fo.m39993vf(true);
            int i2 = i + 1;
            deque.push(c8634fo);
            return i2;
        }
        deque.push(C9437a.m45084vf(linkedList, str, i));
        return i + 1;
    }
}
