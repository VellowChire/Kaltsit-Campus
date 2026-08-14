package com.byazt.p251a;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.byazt.p360f.C7735t;
import com.byazt.p425hx.C8187vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.a.g */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 63, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C6930g extends AbstractC6936vf {

    /* JADX INFO: renamed from: dt */
    public String f28116dt;

    /* JADX INFO: renamed from: i */
    public String f28117i;

    public C6930g(Context context, C8187vf c8187vf, String str, String str2, String str3) {
        super(context, c8187vf, str);
        this.f28116dt = str2;
        this.f28117i = str3;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a4  */
    @Override // com.byazt.p251a.InterfaceC6931i
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Intent mo26484a() {
        String str;
        String strM37114t = this.f28119a.m37114t("s");
        String strM33802vf = C7735t.m33802vf(this.f28119a.m37114t("ak"), strM37114t);
        String strM33802vf2 = C7735t.m33802vf(this.f28119a.m37114t("am"), strM37114t);
        String strM33802vf3 = C7735t.m33802vf(this.f28119a.m37114t(C3770a.f5519u), strM37114t);
        String strSubstring = null;
        if (!TextUtils.isEmpty(strM33802vf3) && strM33802vf3.split(SymbolExpUtil.SYMBOL_COMMA).length == 2) {
            String[] strArrSplit = strM33802vf3.split(SymbolExpUtil.SYMBOL_COMMA);
            String strM33802vf4 = C7735t.m33802vf(this.f28119a.m37114t("al"), strM37114t);
            String strM33802vf5 = C7735t.m33802vf(this.f28119a.m37114t(LiveConfigKey.AUDIO), strM37114t);
            if (!TextUtils.isEmpty(strM33802vf5) && strM33802vf5.split(SymbolExpUtil.SYMBOL_COMMA).length == 2) {
                String[] strArrSplit2 = strM33802vf5.split(SymbolExpUtil.SYMBOL_COMMA);
                JSONObject jSONObjectM37112dt = this.f28119a.m37112dt("download_dir");
                if (jSONObjectM37112dt != null) {
                    String strOptString = jSONObjectM37112dt.optString("dir_name");
                    if (!TextUtils.isEmpty(strOptString) && strOptString.contains("%s")) {
                        try {
                            str = String.format(strOptString, this.f28117i);
                        } catch (Throwable unused) {
                            str = this.f28117i;
                        }
                        strSubstring = str;
                        if (strSubstring.length() > 255) {
                        }
                    } else {
                        str = this.f28117i;
                        strSubstring = str;
                        if (strSubstring.length() > 255) {
                            strSubstring = strM33802vf4.substring(strSubstring.length() - 255);
                        }
                    }
                }
                Intent intent = new Intent(strM33802vf);
                intent.putExtra(strArrSplit2[0], strArrSplit2[1]);
                intent.putExtra(strM33802vf2, this.f28116dt);
                intent.putExtra(strM33802vf4, strSubstring);
                intent.putExtra(strArrSplit[0], Integer.parseInt(strArrSplit[1]));
                intent.addFlags(268468224);
                return intent;
            }
        }
        return null;
    }
}
