package com.smartdigimkt.p1432x0;

import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.util.HashMap;
import kotlin.jvm.internal.ByteCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.x0.c */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19190c {

    /* JADX INFO: renamed from: a */
    public static final HashMap f70762a;

    /* JADX INFO: renamed from: b */
    public static final char[] f70763b = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '+', DXTemplateNamePathUtil.DIR};

    /* JADX INFO: renamed from: c */
    public static final char[] f70764c;

    /* JADX INFO: renamed from: d */
    public static final byte[] f70765d;

    static {
        HashMap map = new HashMap();
        f70762a = map;
        map.put(AbstractC19188a.m78147a('m', map, AbstractC19188a.m78147a('K', map, AbstractC19188a.m78147a('I', map, AbstractC19188a.m78147a('O', map, AbstractC19188a.m78147a('1', map, AbstractC19188a.m78147a('P', map, AbstractC19188a.m78147a('9', map, AbstractC19188a.m78147a('b', map, AbstractC19188a.m78147a('F', map, AbstractC19188a.m78147a('2', map, AbstractC19188a.m78147a('T', map, AbstractC19188a.m78147a('A', map, AbstractC19188a.m78147a('B', map, AbstractC19188a.m78147a('e', map, AbstractC19188a.m78147a('M', map, AbstractC19188a.m78147a('X', map, AbstractC19188a.m78147a(DXTemplateNamePathUtil.DIR, map, AbstractC19188a.m78147a('w', map, AbstractC19188a.m78147a('s', map, AbstractC19188a.m78147a('8', map, AbstractC19188a.m78147a('q', map, AbstractC19188a.m78147a('u', map, AbstractC19188a.m78147a('E', map, AbstractC19188a.m78147a('g', map, AbstractC19188a.m78147a('r', map, AbstractC19188a.m78147a('Q', map, AbstractC19188a.m78147a('3', map, AbstractC19188a.m78147a('U', map, AbstractC19188a.m78147a('0', map, AbstractC19188a.m78147a('t', map, AbstractC19188a.m78147a('l', map, AbstractC19188a.m78147a('6', map, AbstractC19188a.m78147a('4', map, AbstractC19188a.m78147a('J', map, AbstractC19188a.m78147a('h', map, AbstractC19188a.m78147a('Y', map, AbstractC19188a.m78147a('L', map, AbstractC19188a.m78147a('H', map, AbstractC19188a.m78147a('D', map, AbstractC19188a.m78147a('+', map, AbstractC19188a.m78147a('k', map, AbstractC19188a.m78147a('5', map, AbstractC19188a.m78147a('V', map, AbstractC19188a.m78147a('n', map, AbstractC19188a.m78147a('Z', map, AbstractC19188a.m78147a('x', map, AbstractC19188a.m78147a('N', map, AbstractC19188a.m78147a('y', map, AbstractC19188a.m78147a('G', map, AbstractC19188a.m78147a('f', map, AbstractC19188a.m78147a('i', map, AbstractC19188a.m78147a('W', map, AbstractC19188a.m78147a('p', map, AbstractC19188a.m78147a('z', map, AbstractC19188a.m78147a('R', map, AbstractC19188a.m78147a('d', map, AbstractC19188a.m78147a('7', map, AbstractC19188a.m78147a('c', map, AbstractC19188a.m78147a('j', map, AbstractC19188a.m78147a('a', map, AbstractC19188a.m78147a('o', map, AbstractC19188a.m78147a('S', map, AbstractC19188a.m78147a('v', map, 'A', 'B'), 'C'), 'D'), 'E'), 'F'), 'G'), 'H'), 'I'), 'J'), 'K'), 'L'), 'M'), 'N'), 'O'), 'P'), 'Q'), 'R'), 'S'), 'T'), 'U'), 'V'), 'W'), 'X'), 'Y'), 'Z'), 'a'), 'b'), 'c'), 'd'), 'e'), 'f'), 'g'), 'h'), 'i'), 'j'), 'k'), 'l'), 'm'), 'n'), 'o'), 'p'), 'q'), 'r'), 's'), 't'), 'u'), 'v'), 'w'), 'x'), 'y'), 'z'), '0'), '1'), '2'), '3'), '4'), '5'), '6'), '7'), '8'), '9'), '+'), DXTemplateNamePathUtil.DIR), 'C');
        f70764c = new char[64];
        int i = 0;
        int i2 = 0;
        while (true) {
            char[] cArr = f70763b;
            if (i2 >= 64) {
                break;
            }
            f70764c[i2] = ((Character) f70762a.get(Character.valueOf(cArr[i2]))).charValue();
            i2++;
        }
        f70765d = new byte[128];
        int i3 = 0;
        while (true) {
            byte[] bArr = f70765d;
            if (i3 >= bArr.length) {
                break;
            }
            bArr[i3] = ByteCompanionObject.MAX_VALUE;
            i3++;
        }
        while (true) {
            char[] cArr2 = f70764c;
            if (i >= cArr2.length) {
                return;
            }
            f70765d[cArr2[i]] = (byte) i;
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m78149a(char[] cArr, byte[] bArr, int i) {
        try {
            char c = cArr[3];
            char c2 = c == '=' ? (char) 2 : (char) 3;
            char c3 = cArr[2];
            if (c3 == '=') {
                c2 = 1;
            }
            byte[] bArr2 = f70765d;
            byte b = bArr2[cArr[0]];
            byte b2 = bArr2[cArr[1]];
            byte b3 = bArr2[c3];
            byte b4 = bArr2[c];
            if (c2 == 1) {
                bArr[i] = (byte) (((b2 >> 4) & 3) | ((b << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF));
                return 1;
            }
            if (c2 == 2) {
                bArr[i] = (byte) ((3 & (b2 >> 4)) | ((b << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF));
                bArr[i + 1] = (byte) (((b2 << 4) & 240) | ((b3 >> 2) & 15));
                return 2;
            }
            if (c2 != 3) {
                throw new RuntimeException("Internal Error");
            }
            bArr[i] = (byte) (((b << 2) & MediaPlayer.MEDIA_PLAYER_OPTION_HW_DEC_DROP_NON_REF) | ((b2 >> 4) & 3));
            bArr[i + 1] = (byte) (((b2 << 4) & 240) | ((b3 >> 2) & 15));
            bArr[i + 2] = (byte) (((b3 << 6) & 192) | (b4 & InterfaceC5106c.f17082c));
            return 3;
        } catch (Exception unused) {
            return 0;
        }
    }
}
