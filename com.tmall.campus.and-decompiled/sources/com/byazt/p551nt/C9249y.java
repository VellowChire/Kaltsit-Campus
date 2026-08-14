package com.byazt.p551nt;

import android.content.Context;
import android.content.pm.Signature;
import com.byazt.p483kk.C8651a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.nt.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C9249y {

    /* JADX INFO: renamed from: vf */
    public static HashMap<String, ArrayList<String>> f41060vf = new HashMap<>();

    /* JADX INFO: renamed from: vf */
    public static ArrayList<String> m43639vf(Context context, String str) {
        ArrayList<String> arrayList = null;
        if (context != null && str != null) {
            String packageName = context.getPackageName();
            if (packageName == null) {
                return null;
            }
            if (f41060vf.get(str) != null) {
                return f41060vf.get(str);
            }
            arrayList = new ArrayList<>();
            try {
                for (Signature signature : m43637a(context, packageName)) {
                    String strM43638vf = "error!";
                    if ("MD5".equals(str)) {
                        strM43638vf = m43638vf(signature, "MD5");
                    } else if ("SHA1".equals(str)) {
                        strM43638vf = m43638vf(signature, "SHA1");
                    } else if ("SHA256".equals(str)) {
                        strM43638vf = m43638vf(signature, "SHA256");
                    }
                    arrayList.add(strM43638vf);
                }
            } catch (Exception e) {
                C8651a.m40004t(e.toString());
            }
            f41060vf.put(str, arrayList);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static Signature[] m43637a(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 64).signatures;
        } catch (Exception e) {
            C8651a.m40004t(e.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m43638vf(Signature signature, String str) {
        byte[] byteArray = signature.toByteArray();
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            if (messageDigest == null) {
                return "error!";
            }
            byte[] bArrDigest = messageDigest.digest(byteArray);
            StringBuilder sb = new StringBuilder();
            for (byte b : bArrDigest) {
                sb.append(Integer.toHexString((b & 255) | 256).substring(1, 3).toUpperCase());
                sb.append(SymbolExpUtil.SYMBOL_COLON);
            }
            return sb.substring(0, sb.length() - 1).toString();
        } catch (Exception e) {
            C8651a.m40004t(e.toString());
            return "error!";
        }
    }
}
