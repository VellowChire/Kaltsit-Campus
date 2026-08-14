package com.byazt.wuj;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.user.mobile.register.RegistConstants;
import com.byazt.ckr.C7388vf;
import com.byazt.kmn.C8661a;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7059ab;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7096mp;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8828t;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9417w;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10782e;
import com.byazt.p772xn.InterfaceC10800qa;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.xjb.C10735vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.android.metrics.ActionType;
import com.bytedance.android.metrics.EnterFromMerge;
import com.bytedance.android.metrics.EnterMethod;
import com.bytedance.android.metrics.LiveMetrics;
import com.bytedance.android.metrics.LiveMetricsBuilder;
import com.huawei.hms.adapter.internal.CommonCode;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.ubixnow.ooooo.oO00OOOo;
import com.ubixnow.ooooo.ooOOO0Oo;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wuj.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FRAME_DROPPING_TERMINATED_DTS, 16})
public class C10554vf {
    /* JADX INFO: renamed from: vf */
    public static void m51548vf(final String str, final C7088k c7088k, final long j) {
        C8075y.m36200a(new Runnable() { // from class: com.byazt.wuj.vf.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7059ab c7059abMo28143c = c7088k.mo28143c();
                    String strMo28200fo = c7088k.mo28200fo();
                    if (TextUtils.isEmpty(strMo28200fo) && c7059abMo28143c != null) {
                        strMo28200fo = c7059abMo28143c.m27577a();
                    }
                    if (TextUtils.isEmpty(strMo28200fo)) {
                        return;
                    }
                    String strM27588w = c7059abMo28143c != null ? c7059abMo28143c.m27588w() : null;
                    if (TextUtils.isEmpty(strM27588w)) {
                        strM27588w = c7088k.mo28151cp();
                    }
                    JSONObject jSONObjectFilterParam = LiveMetrics.filterParam(new LiveMetricsBuilder().roomId(Long.parseLong(strMo28200fo)).anchorId(c7059abMo28143c != null ? c7059abMo28143c.m27585vf() : "").requestId(strM27588w).enterFromMerge(C10554vf.m51542a(C11136po.m54586z(c7088k))).enterMethod(C10554vf.m51546vf(C11136po.m54586z(c7088k))).actionType(ActionType.CLICK).duration(j).build(), C10554vf.m51547vf(C9390c.getContext()));
                    jSONObjectFilterParam.put("tob_extra", c7088k.mo28488w_());
                    jSONObjectFilterParam.put("live_sdk_status", C9285a.m43852vf().m43861t());
                    jSONObjectFilterParam.put("live_auth_status", C9285a.m43852vf().m43858i());
                    jSONObjectFilterParam.put(ooOOO0Oo.OooO, SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime());
                    jSONObjectFilterParam.put("is_web", c7088k.mo28378s_());
                    C9417w.m44836a(str, jSONObjectFilterParam);
                } catch (Throwable th) {
                    C8826qa.m41128t("TTLiveVideoUtil", "Throwable : ", th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public static Map<String, String> m51547vf(Context context) {
        InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
        C10735vf.m52727i();
        HashMap map = new HashMap();
        map.put("device_id", C11128lg.m54407vf());
        map.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
        map.put("os", MUSConfig.ANDROID);
        map.put("os_version", Build.VERSION.RELEASE);
        map.put("device_model", interfaceC9811ju.getDeviceModel());
        map.put(CommonCode.MapKey.HAS_RESOLUTION, C11112ab.m54244i(context) + "x" + C11112ab.m54234dt(context));
        map.put("language", Locale.getDefault().getLanguage());
        map.put("timezone", String.valueOf(m51545vf()));
        map.put("access", C8816jq.m41019mj(context));
        map.put("openudid", DeviceUtils.m54172a());
        map.put(oO00OOOo.OooO0OO, "1371");
        map.put("display_name", C7388vf.m31154w());
        map.put("app_version", C7388vf.m31148i());
        map.put("package", C11136po.m54582y());
        map.put(RegistConstants.REGION_INFO, Locale.getDefault().getCountry());
        map.put("tz_name", Calendar.getInstance().getTimeZone().getID());
        map.put("tz_offset", String.valueOf(Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000));
        map.put("rom", ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getRom());
        String str = Build.MANUFACTURER;
        map.put("device_manufacturer", str);
        ArrayList<String> arrayListM41152vf = C8828t.m41152vf(context, "MD5");
        if (arrayListM41152vf != null && !arrayListM41152vf.isEmpty()) {
            map.put("sig_hash", str);
        }
        map.put("display_density", m51544t(interfaceC9811ju.getDisplayDpi()));
        map.put("os_api", String.valueOf(Build.VERSION.SDK_INT));
        map.put("density_dpi", String.valueOf(interfaceC9811ju.getDisplayDpi()));
        map.put("device_brand", Build.BRAND);
        map.put("build_serial", interfaceC9811ju.getBuildSerial());
        map.put("version_code", C11136po.m54497g());
        map.put("udid", DeviceUtils.m54189vf((Boolean) null));
        map.put("cpu_abi", Build.CPU_ABI);
        map.put("oaid", ((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false));
        return map;
    }

    /* JADX INFO: renamed from: vf */
    public static EnterMethod m51546vf(int i) {
        if (i == 5) {
            return EnterMethod.LIVE_CARD;
        }
        if (i == 7 || i == 8 || i == 9) {
            return EnterMethod.LIVE_CELL;
        }
        return EnterMethod.NO_VALUE;
    }

    /* JADX INFO: renamed from: a */
    public static EnterFromMerge m51542a(int i) {
        if (i == 7) {
            return EnterFromMerge.AD_UNION_EXCITATION;
        }
        if (i == 8) {
            return EnterFromMerge.AD_UNION_INSERT;
        }
        if (i == 5) {
            return EnterFromMerge.AD_UNION_FEED;
        }
        if (i == 9) {
            return EnterFromMerge.AD_UNION_DRAW;
        }
        return EnterFromMerge.NO_VALUE;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m51549vf(C7088k c7088k) {
        return C9414td.m44756i() && C7096mp.m28597vf(c7088k);
    }

    /* JADX INFO: renamed from: a */
    public static void m51543a(C7088k c7088k) {
        if (c7088k != null && m51549vf(c7088k)) {
            String strM28599y = C7096mp.m28599y(c7088k);
            String strM28590g = C7096mp.m28590g(c7088k);
            if (!TextUtils.isEmpty(strM28599y)) {
                C8661a.m40084vf(strM28599y).mo35634to(new InterfaceC10782e() { // from class: com.byazt.wuj.vf.2
                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onFailed(int i, String str, Throwable th) {
                    }

                    @Override // com.byazt.p772xn.InterfaceC10782e
                    public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                    }
                });
            }
            if (TextUtils.isEmpty(strM28590g)) {
                return;
            }
            C8661a.m40084vf(strM28590g).mo35634to(new InterfaceC10782e() { // from class: com.byazt.wuj.vf.3
                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onFailed(int i, String str, Throwable th) {
                }

                @Override // com.byazt.p772xn.InterfaceC10782e
                public void onSuccess(InterfaceC10800qa interfaceC10800qa) {
                }
            });
        }
    }

    /* JADX INFO: renamed from: t */
    private static String m51544t(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }

    /* JADX INFO: renamed from: vf */
    private static int m51545vf() {
        int rawOffset = TimeZone.getDefault().getRawOffset() / BaseConstants.Time.HOUR;
        if (rawOffset < -12) {
            rawOffset = -12;
        }
        if (rawOffset > 12) {
            return 12;
        }
        return rawOffset;
    }
}
