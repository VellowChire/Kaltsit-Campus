package com.byazt.p429ia;

import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.lang.reflect.Type;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ia.y */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 888, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public final class C8233y {

    /* JADX INFO: renamed from: vf */
    public InterfaceC8222l f35975vf;

    /* JADX INFO: renamed from: vf */
    public static C8233y m37375vf(InterfaceC8222l interfaceC8222l) {
        return new C8233y(interfaceC8222l);
    }

    private C8233y(InterfaceC8222l interfaceC8222l) {
        this.f35975vf = interfaceC8222l;
    }

    /* JADX INFO: renamed from: vf */
    public <T> T m37377vf(String str, Type type) throws JSONException {
        m37376vf(str);
        if (type.equals(JSONObject.class) || ((type instanceof Class) && JSONObject.class.isAssignableFrom((Class) type))) {
            return (T) new JSONObject(str);
        }
        return (T) this.f35975vf.mo37313vf(str, type);
    }

    /* JADX INFO: renamed from: vf */
    public <T> String m37378vf(T t) {
        String string;
        if (t == null) {
            return "{}";
        }
        if ((t instanceof JSONObject) || (t instanceof JSONArray)) {
            string = t.toString();
        } else {
            string = this.f35975vf.mo37314vf(t);
        }
        m37376vf(string);
        return string;
    }

    /* JADX INFO: renamed from: vf */
    private static void m37376vf(String str) {
        if (str.startsWith("{") && str.endsWith(C3781i.f5608d)) {
            return;
        }
        C8217g.m37309vf(new IllegalArgumentException("Param is not allowed to be List or JSONArray, rawString:\n ".concat(str)));
    }
}
