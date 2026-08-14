package com.byazt.p757wx;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.byazt.p295cb.C7321l;
import com.byazt.p493kx.C8758vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p610qo.C9628w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wx.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 707, 63})
public class C10583a {
    @NonNull
    /* JADX INFO: renamed from: vf */
    public CopyOnWriteArrayList<C8758vf> m51647vf(String str, String str2) {
        CopyOnWriteArrayList<C8758vf> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = C9628w.getKVStore(C7321l.getContext(), str, 0).getString(str2, "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    C8758vf c8758vfM40704vf = C8758vf.m40704vf(jSONObject.optJSONObject(itKeys.next()));
                    if (c8758vfM40704vf != null) {
                        copyOnWriteArrayList.add(c8758vfM40704vf);
                    }
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return copyOnWriteArrayList;
    }

    /* JADX INFO: renamed from: vf */
    public void m51648vf(String str, String str2, CopyOnWriteArrayList<C8758vf> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (C8758vf c8758vf : copyOnWriteArrayList) {
                if (c8758vf != null) {
                    jSONObject.put(String.valueOf(c8758vf.f38866a), c8758vf.m40705vf());
                }
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        C9628w.getKVStore(C7321l.getContext(), str, 0).edit().putString(str2, jSONObject.toString()).apply();
    }

    /* JADX INFO: renamed from: a */
    public void m51646a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        C9628w.getKVStore(C7321l.getContext(), str, 0).edit().putString(str2, "").apply();
    }
}
