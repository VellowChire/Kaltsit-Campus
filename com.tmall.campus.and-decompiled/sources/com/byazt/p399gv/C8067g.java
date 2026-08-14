package com.byazt.p399gv;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.gv.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 35, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C8067g {

    /* JADX INFO: renamed from: com.byazt.gv.g$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 35, 147})
    public static class vf {

        /* JADX INFO: renamed from: a */
        public Map<String, String> f34833a;

        /* JADX INFO: renamed from: vf */
        public String f34834vf;
    }

    /* JADX INFO: renamed from: vf */
    public static vf m36152vf(String str) {
        vf vfVar = new vf();
        if (str == null) {
            return vfVar;
        }
        String strTrim = str.trim();
        if (strTrim.equals("")) {
            return vfVar;
        }
        String[] strArrSplit = strTrim.split("\\?");
        vfVar.f34834vf = strArrSplit[0];
        if (strArrSplit.length == 1) {
            return vfVar;
        }
        String[] strArrSplit2 = strArrSplit[1].split("&");
        vfVar.f34833a = new HashMap();
        for (String str2 : strArrSplit2) {
            String[] strArrSplit3 = str2.split("=");
            if (strArrSplit3.length >= 2) {
                vfVar.f34833a.put(strArrSplit3[0], strArrSplit3[1]);
            }
        }
        return vfVar;
    }

    /* JADX INFO: renamed from: vf */
    private static String m36153vf(String str, LinkedHashMap<String, String> linkedHashMap) {
        StringBuilder sb = new StringBuilder();
        if (str == null) {
            return sb.toString();
        }
        sb.append(str);
        boolean z = str.contains("?") || str.contains("&");
        if (linkedHashMap != null && linkedHashMap.size() > 0) {
            for (String str2 : linkedHashMap.keySet()) {
                if (!z) {
                    sb.append("?");
                    z = true;
                } else {
                    sb.append("&");
                }
                sb.append(str2);
                sb.append("=");
                sb.append(linkedHashMap.get(str2));
            }
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m36151a(String str) {
        vf vfVarM36152vf = m36152vf(str);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = vfVarM36152vf.f34833a;
        if (map != null) {
            if (map.containsKey("v")) {
                linkedHashMap.put("v", vfVarM36152vf.f34833a.get("v"));
                vfVarM36152vf.f34833a.remove("v");
            }
            for (Map.Entry<String, String> entry : vfVarM36152vf.f34833a.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return m36153vf(vfVarM36152vf.f34834vf, linkedHashMap);
    }
}
