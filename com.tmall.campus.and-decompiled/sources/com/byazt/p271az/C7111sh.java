package com.byazt.p271az;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.sh */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, MediaPlayer.MEIDA_PLAYER_OPTION_IGNORE_DIRECTLY_BUFFERING})
public class C7111sh {

    /* JADX INFO: renamed from: vf */
    public List<C7097mq> f29538vf;

    public C7111sh(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || (jSONArrayOptJSONArray = jSONObject.optJSONArray("components")) == null) {
            return;
        }
        this.f29538vf = new ArrayList();
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            this.f29538vf.add(new C7097mq(jSONArrayOptJSONArray.optJSONObject(i), 3));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static List<C7097mq> m28804vf(C7088k c7088k) {
        C7111sh c7111shM28341pi;
        if (c7088k == null || (c7111shM28341pi = c7088k.m28341pi()) == null) {
            return null;
        }
        return c7111shM28341pi.f29538vf;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m28803a(C7088k c7088k) {
        C7111sh c7111shM28341pi;
        List<C7097mq> list;
        return (c7088k == null || (c7111shM28341pi = c7088k.m28341pi()) == null || (list = c7111shM28341pi.f29538vf) == null || list.isEmpty()) ? false : true;
    }
}
