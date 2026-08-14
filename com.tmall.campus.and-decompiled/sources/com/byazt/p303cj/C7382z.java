package com.byazt.p303cj;

import android.content.Context;
import com.ali.user.mobile.register.RegistConstants;
import com.byazt.p600qa.C9556vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cj.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 759, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C7382z extends AbstractC7377t {

    /* JADX INFO: renamed from: i */
    public final Context f31096i;

    public C7382z(Context context) {
        super(true, true);
        this.f31096i = context;
    }

    @Override // com.byazt.p303cj.AbstractC7377t
    /* JADX INFO: renamed from: vf */
    public boolean mo31043vf(JSONObject jSONObject) throws JSONException {
        C7367g.m31050vf(jSONObject, "language", this.f31096i.getResources().getConfiguration().locale.getLanguage());
        jSONObject.put("timezone", C9556vf.m45827t());
        C7367g.m31050vf(jSONObject, RegistConstants.REGION_INFO, Locale.getDefault().getCountry());
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        C7367g.m31050vf(jSONObject, "tz_name", timeZone.getID());
        jSONObject.put("tz_offset", timeZone.getOffset(System.currentTimeMillis() / 1000));
        return true;
    }
}
