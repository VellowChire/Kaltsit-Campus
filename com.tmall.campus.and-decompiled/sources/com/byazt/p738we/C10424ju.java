package com.byazt.p738we;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p291bw.C7303vf;
import com.byazt.p300cg.C7343vf;
import com.byazt.p306cn.C7408vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p483kk.C8651a;
import com.byazt.p483kk.C8652dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.C9151a;
import com.byazt.p575oy.C9420y;
import com.byazt.p622rc.C9709a;
import com.byazt.p672td.C10105a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p680tm.C10127a;
import com.byazt.p738we.InterfaceC10428vf;
import com.byazt.p791yk.C10923w;
import com.byazt.wft.C10438t;
import com.bytedance.pangle.wrapper.PluginActivityWrapper;
import com.bytedance.pangle.wrapper.PluginApplicationWrapper;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.we.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 692, 3})
public class C10424ju implements InterfaceC10428vf {
    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: vf */
    public void mo50914vf(InterfaceC10428vf.vf vfVar) {
        C10127a c10127aMo50934vf = vfVar.mo50934vf();
        C10105a c10105aM49378p = c10127aMo50934vf.m49378p();
        String strM31191vf = C7408vf.m31191vf(c10105aM49378p.mo49214r());
        if (!TextUtils.isEmpty(strM31191vf)) {
            c10105aM49378p.mo49182dt(2);
            C9709a c9709aM31190vf = C7408vf.m31190vf(c10127aMo50934vf.m49381qa(), strM31191vf);
            if (c9709aM31190vf != null) {
                c10127aMo50934vf.m49399vf(c9709aM31190vf);
                C8651a.m40003dt(MediationConstant.TAG, C8652dt.m40013vf(c9709aM31190vf) + "测试工具加载广告........rit_id:" + c10105aM49378p.mo49178c() + " ,slot_id:" + strM31191vf);
            } else {
                C10923w.m53313vf(c10127aMo50934vf.m49378p(), (String) null, !c10127aMo50934vf.m49408ww(), c10127aMo50934vf.m49352ab().f43696vf, 81012, (Map<String, Object>) null);
                c10127aMo50934vf.m49398vf(new C7343vf(81012, C7303vf.m30599vf(81012)));
                return;
            }
        } else if (C10438t.m50963vf() && C9420y.m44864qa().m44936tc()) {
            try {
                SharedPreferences sharedPreferencesM50921vf = m50921vf(C8155a.getContext());
                if (sharedPreferencesM50921vf == null) {
                    vfVar.mo50935vf(vfVar.mo50934vf());
                    return;
                }
                String string = sharedPreferencesM50921vf.getString(c10105aM49378p.mo49178c(), "");
                if (!TextUtils.isEmpty(string)) {
                    JSONObject jSONObject = new JSONObject(string);
                    String strOptString = jSONObject.optString("sub_rit_id");
                    if (System.currentTimeMillis() - jSONObject.optLong("save_time") > C12930bg.f54279s) {
                        sharedPreferencesM50921vf.edit().remove(c10105aM49378p.mo49178c()).apply();
                        vfVar.mo50935vf(vfVar.mo50934vf());
                        return;
                    } else {
                        C9709a c9709aM31190vf2 = C7408vf.m31190vf(c10127aMo50934vf.m49381qa(), strOptString);
                        if (c9709aM31190vf2 != null) {
                            c10127aMo50934vf.m49399vf(c9709aM31190vf2);
                        }
                    }
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        }
        vfVar.mo50935vf(vfVar.mo50934vf());
    }

    /* JADX INFO: renamed from: vf */
    private SharedPreferences m50921vf(Context context) {
        if (context == null) {
            return null;
        }
        try {
            if (context.getClass() == PluginActivityWrapper.class && ((PluginActivityWrapper) context).mOriginActivity != null) {
                return C9151a.m42942a(((PluginActivityWrapper) context).mOriginActivity, "tools_pre_view_name", 0);
            }
            if (context.getClass() == PluginApplicationWrapper.class && ((PluginApplicationWrapper) context).mOriginApplication != null) {
                return C9151a.m42942a(((PluginApplicationWrapper) context).mOriginApplication, "tools_pre_view_name", 0);
            }
            return C9151a.m42942a(context, "tools_pre_view_name", 0);
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            return null;
        }
    }

    @Override // com.byazt.p738we.InterfaceC10428vf
    /* JADX INFO: renamed from: a */
    public void mo50904a(InterfaceC10428vf.vf vfVar) {
        vfVar.mo50936vf((String) null);
    }
}
