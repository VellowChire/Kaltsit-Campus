package com.byazt.p815zl;

import android.net.Uri;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.p357ew.C7716a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p815zl.C11095w;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zl.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_MALDETECT_UNSUPPORTED, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C11091l {
    /* JADX INFO: renamed from: vf */
    public static C11095w.vf m54122vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        C11095w.vf vfVar = new C11095w.vf();
        String strM33684vf = C7716a.m33684vf(str, jSONObject);
        if (strM33684vf.contains("#")) {
            strM33684vf = strM33684vf.replace("#", "%23");
        }
        Uri uri = Uri.parse(strM33684vf);
        if (uri == null) {
            return null;
        }
        vfVar.m54136t(strM33684vf);
        if (!TextUtils.isEmpty(uri.getScheme())) {
            vfVar.m54138vf(uri.getScheme());
        }
        String authority = uri.getAuthority();
        if (TextUtils.isEmpty(authority)) {
            authority = uri.getPath();
        }
        vfVar.m54131a(authority);
        vfVar.m54133dt(vfVar.m54137vf() + "://" + vfVar.m54130a());
        HashMap map = new HashMap();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames != null && queryParameterNames.size() > 0) {
            for (String str2 : queryParameterNames) {
                map.put(str2, C7716a.m33684vf(uri.getQueryParameter(str2), jSONObject));
            }
        }
        vfVar.m54139vf(map);
        return vfVar;
    }

    /* JADX INFO: renamed from: vf */
    public static C11095w.vf m54123vf(JSONObject jSONObject, JSONObject jSONObject2) {
        if (jSONObject == null) {
            return null;
        }
        C11095w.vf vfVar = new C11095w.vf();
        String strM33684vf = C7716a.m33684vf(jSONObject.optString("protocol"), jSONObject2);
        vfVar.m54131a(C7716a.m33684vf(jSONObject.optString("name"), jSONObject2));
        if (TextUtils.isEmpty(strM33684vf)) {
            vfVar.m54138vf("global");
        } else {
            vfVar.m54138vf(strM33684vf);
        }
        vfVar.m54133dt(vfVar.m54137vf() + "://" + vfVar.m54130a());
        vfVar.m54136t(String.valueOf(jSONObject.hashCode()));
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("args");
        HashMap map = new HashMap();
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, C7716a.m33683vf(jSONObjectOptJSONObject.opt(next), jSONObject2));
            }
        }
        vfVar.m54139vf(map);
        return vfVar;
    }
}
