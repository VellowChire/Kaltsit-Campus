package com.byazt.bfn;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: renamed from: com.byazt.bfn.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1112, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7190z {
    /* JADX INFO: renamed from: vf */
    public static int m29474vf(C7185mj c7185mj) {
        return (int) c7185mj.f30013vf.m29442vf().m29443a();
    }

    /* JADX INFO: renamed from: vf */
    public static byte[] m29479vf(int i) {
        return new byte[]{(byte) i, (byte) (i >> 8), (byte) (i >> 16), (byte) (i >> 24)};
    }

    /* JADX INFO: renamed from: vf */
    public static int m29475vf(byte[] bArr, int i, int i2, InterfaceC7189y interfaceC7189y) {
        if (i < 2130706432) {
            return i;
        }
        int iMo29457vf = interfaceC7189y.mo29457vf(i);
        byte[] bArrM29479vf = m29479vf(iMo29457vf);
        bArr[i2] = bArrM29479vf[0];
        bArr[i2 + 1] = bArrM29479vf[1];
        bArr[i2 + 2] = bArrM29479vf[2];
        bArr[i2 + 3] = bArrM29479vf[3];
        return iMo29457vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m29478vf(byte[] bArr, InterfaceC7189y interfaceC7189y) throws IOException {
        C7179a c7179a = new C7179a(bArr, interfaceC7189y);
        c7179a.m29420a(new ByteArrayInputStream(bArr));
        while (c7179a.m29421t() != 1) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m29477vf(String str, byte[] bArr, InterfaceC7189y interfaceC7189y) throws Throwable {
        if (!TextUtils.isEmpty(str) && interfaceC7189y.mo29458vf(str)) {
            if (str.equals("AndroidManifest.xml")) {
                m29478vf(bArr, interfaceC7189y);
                return;
            }
            if ((str.endsWith(".xml") && str.startsWith("res/")) || TextUtils.equals(str, "AndroidManifest.xml")) {
                m29478vf(bArr, interfaceC7189y);
            } else if (str.equals("resources.arsc")) {
                new C7187vf(bArr, interfaceC7189y).m29472vf();
            }
        }
    }

    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1096)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1050)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:130)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:178)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:131)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:68)
     */
    /* JADX INFO: renamed from: vf */
    public static void m29476vf(int i, byte[] bArr, int[] iArr, int i2, HashMap<Integer, Integer> map) {
        HashMap map2 = new HashMap();
        HashMap map3 = new HashMap();
        int i3 = -1;
        for (int i4 = 0; i4 < i2; i4++) {
            int i5 = iArr[(i4 * 5) + 1];
            if (map.containsKey(Integer.valueOf(i5))) {
                if (i3 == -1) {
                    i3 = i4;
                }
                int i6 = (i4 * 20) + i;
                map2.put(Integer.valueOf(i4), Arrays.copyOfRange(bArr, i6, i6 + 20));
                Integer num = map.get(Integer.valueOf(i5));
                num.intValue();
                map3.put(num, Integer.valueOf(i4));
            }
        }
        ArrayList arrayList = new ArrayList(map3.keySet());
        Collections.sort(arrayList);
        Iterator it = arrayList.iterator();
        int i7 = 0;
        while (it.hasNext()) {
            Integer num2 = (Integer) map3.get((Integer) it.next());
            num2.intValue();
            byte[] bArr2 = (byte[]) map2.get(num2);
            System.arraycopy(bArr2, 0, bArr, ((i7 + i3) * 20) + i, bArr2.length);
            i7++;
        }
    }
}
