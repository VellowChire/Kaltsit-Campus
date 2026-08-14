package com.byazt.p319dc;

import android.content.SharedPreferences;
import com.byazt.cxp.C7463t;
import com.byazt.p341eb.C7612a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.dc.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 818, 16})
public class C7477vf {

    /* JADX INFO: renamed from: vf */
    public volatile int f31592vf = -1;

    /* JADX INFO: renamed from: a */
    public volatile SharedPreferences f31591a = C9151a.m42942a(C9390c.getContext(), "sp_ad_common_config", 0);

    /* JADX INFO: renamed from: com.byazt.dc.vf$a */
    @InterfaceC10114vf(m49241vf = {0, 1, 818, MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA})
    public static class a {

        /* JADX INFO: renamed from: vf */
        public static C7477vf f31593vf = new C7477vf();
    }

    /* JADX INFO: renamed from: vf */
    public static C7477vf m31869vf() {
        return a.f31593vf;
    }

    /* JADX INFO: renamed from: a */
    public int m31870a() {
        if (this.f31592vf == -1) {
            this.f31592vf = m31871vf("store_isolate_conf", 3);
        }
        return this.f31592vf;
    }

    /* JADX INFO: renamed from: vf */
    public int m31871vf(String str, int i) {
        try {
            if (C7463t.m31802vf().m31809a()) {
                return C7612a.m32964vf("sp_ad_common_config", str, i);
            }
            return this.f31591a.getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    /* JADX INFO: renamed from: com.byazt.dc.vf$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 818, 303})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public Map<String, Object> f31594vf = new HashMap();

        /* JADX INFO: renamed from: vf */
        public vf m31873vf(int i) {
            if (C7477vf.m31869vf().f31592vf == i) {
                return this;
            }
            C7477vf.m31869vf().f31592vf = i;
            this.f31594vf.put("store_isolate_conf", Integer.valueOf(i));
            return this;
        }

        /* JADX INFO: renamed from: vf */
        public void m31874vf() {
            try {
                if (!C7463t.m31802vf().m31809a()) {
                    SharedPreferences.Editor editorEdit = C7477vf.m31869vf().f31591a.edit();
                    for (Map.Entry<String, Object> entry : this.f31594vf.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
                        } else if (value instanceof Long) {
                            editorEdit.putLong(key, ((Long) value).longValue());
                        } else if (value instanceof Float) {
                            editorEdit.putFloat(key, ((Float) value).floatValue());
                        } else if (value instanceof Integer) {
                            editorEdit.putInt(key, ((Integer) value).intValue());
                        } else if (value instanceof String) {
                            editorEdit.putString(key, (String) value);
                        }
                    }
                    editorEdit.apply();
                    return;
                }
                for (Map.Entry<String, Object> entry2 : this.f31594vf.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Boolean) {
                        C7612a.m32967vf("sp_ad_common_config", key2, (Boolean) value2);
                    } else if (value2 instanceof Long) {
                        C7612a.m32970vf("sp_ad_common_config", key2, (Long) value2);
                    } else if (value2 instanceof Float) {
                        C7612a.m32968vf("sp_ad_common_config", key2, (Float) value2);
                    } else if (value2 instanceof Integer) {
                        C7612a.m32969vf("sp_ad_common_config", key2, (Integer) value2);
                    } else if (value2 instanceof String) {
                        C7612a.m32971vf("sp_ad_common_config", key2, (String) value2);
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
    }
}
