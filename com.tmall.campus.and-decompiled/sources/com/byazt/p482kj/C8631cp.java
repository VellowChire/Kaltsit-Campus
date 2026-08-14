package com.byazt.p482kj;

import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p717ve.InterfaceC10322vf;
import com.byazt.p729vv.EnumC10372w;
import com.byazt.p729vv.InterfaceC10369i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kj.cp */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CURRENT_DOWNLOAD_INDEX, 193})
public class C8631cp implements InterfaceC10322vf {

    /* JADX INFO: renamed from: vf */
    public final String f38262vf;

    public C8631cp(String str) {
        this.f38262vf = str;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public Object mo39985vf(Map<String, JSONObject> map) {
        Object objM39989vf;
        if (map == null || map.size() <= 0 || (objM39989vf = m39989vf(this.f38262vf, map.get("default_key"))) == JSONObject.NULL) {
            return null;
        }
        return objM39989vf;
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: vf */
    public InterfaceC10369i mo39987vf() {
        return EnumC10372w.VARIABLE;
    }

    public String toString() {
        return "VariableNode [literals=" + this.f38262vf + "]";
    }

    @Override // com.byazt.p717ve.InterfaceC10322vf
    /* JADX INFO: renamed from: a */
    public String mo39986a() {
        return this.f38262vf;
    }

    /* JADX INFO: renamed from: vf */
    public Object m39989vf(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return m39988vf(str.split("\\."), 0, jSONObject);
    }

    /* JADX INFO: renamed from: vf */
    private Object m39988vf(String[] strArr, int i, JSONObject jSONObject) {
        Object objOpt;
        if (strArr != null && strArr.length > 0 && i < strArr.length && jSONObject != null) {
            String str = strArr[i];
            int iIndexOf = str.indexOf("[");
            int iIndexOf2 = str.indexOf("]");
            if (iIndexOf < 0 || iIndexOf2 < 0 || iIndexOf > iIndexOf2) {
                objOpt = jSONObject.opt(str);
            } else {
                String strSubstring = str.substring(0, iIndexOf);
                try {
                    int i2 = Integer.parseInt(str.substring(iIndexOf + 1, iIndexOf2));
                    Object objOpt2 = jSONObject.opt(strSubstring);
                    objOpt = objOpt2 instanceof JSONArray ? ((JSONArray) objOpt2).opt(i2) : null;
                } catch (NumberFormatException e) {
                    C8826qa.m41139vf(e);
                    return null;
                }
            }
            if (i == strArr.length - 1) {
                return objOpt;
            }
            if (objOpt instanceof String) {
                try {
                    return m39988vf(strArr, i + 1, new JSONObject((String) objOpt));
                } catch (JSONException e2) {
                    C8826qa.m41139vf(e2);
                    return objOpt;
                }
            }
            if (objOpt instanceof JSONObject) {
                return m39988vf(strArr, i + 1, (JSONObject) objOpt);
            }
        }
        return null;
    }
}
