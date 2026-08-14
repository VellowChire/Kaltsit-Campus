package com.byazt.p759wz;

import android.content.Context;
import android.graphics.Color;
import android.os.Looper;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.byazt.p271az.C7063c;
import com.byazt.p271az.C7071dt;
import com.byazt.p271az.C7077g;
import com.byazt.p271az.C7083i;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7115tn;
import com.byazt.p271az.C7119w;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8832w;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.InterfaceC9007fo;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9400jq;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p794yq.C10944h;
import com.byazt.p794yq.C10945i;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11124i;
import com.byazt.p817zn.C11136po;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wz.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 708, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class C10635y {
    /* JADX INFO: renamed from: vf */
    public static int m51845vf(C7088k c7088k) {
        if (c7088k == null || c7088k.m28523yk() != 1) {
            return 0;
        }
        if (c7088k.m28541zn() == 0) {
            return 1;
        }
        return c7088k.m28541zn() == 1 ? m51842mj(c7088k) ? 0 : 1 : c7088k.m28541zn() == 2 ? 2 : 1;
    }

    /* JADX INFO: renamed from: vf */
    public static String m51848vf(C7088k c7088k, String str, boolean z) {
        int iM27627h = C7063c.m27627h(c7088k);
        String strM44940vf = C9420y.m44864qa().m44940vf(c7088k);
        if (!TextUtils.isEmpty(strM44940vf) && !TextUtils.isEmpty(str) && iM27627h > 0) {
            strM44940vf = strM44940vf + File.separator + C8832w.m41168a(str);
        }
        if (TextUtils.isEmpty(str) && !z && C10945i.m53498vf("dl_download_url_empty", 0.0d)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("message", "download_url is null");
                if (c7088k != null) {
                    jSONObject.put("reqId", c7088k.mo28151cp());
                    jSONObject.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
                    jSONObject.put("rit", C11136po.m54554vf(c7088k, ""));
                    jSONObject.put(AtomString.ATOM_meta, c7088k.m28288ll());
                }
                th = null;
            } catch (Throwable th) {
                th = th;
            }
            C10944h.m53426vf().m53489vf("dl_download_url_empty", jSONObject, th);
        }
        return strM44940vf;
    }

    /* JADX INFO: renamed from: a */
    public static int m51835a(C7088k c7088k) {
        DownloadInfo downloadInfoMo32683a;
        if (c7088k == null) {
            return Integer.MIN_VALUE;
        }
        try {
            InterfaceC9007fo interfaceC9007foM42251pw = C9018t.m42251pw();
            if (interfaceC9007foM42251pw == null) {
                return Integer.MIN_VALUE;
            }
            if (c7088k.mo28284lg() == null || TextUtils.isEmpty(c7088k.mo28284lg().m28034a())) {
                String strM54543td = C11136po.m54543td(c7088k);
                List<DownloadInfo> listMo32685a = interfaceC9007foM42251pw.mo32685a();
                if (listMo32685a != null) {
                    for (DownloadInfo downloadInfo : listMo32685a) {
                        if (downloadInfo != null && TextUtils.equals(strM54543td, downloadInfo.getPackageName())) {
                            downloadInfoMo32683a = downloadInfo;
                            break;
                        }
                    }
                    downloadInfoMo32683a = null;
                } else {
                    downloadInfoMo32683a = null;
                }
            } else {
                String strM28034a = c7088k.mo28284lg().m28034a();
                downloadInfoMo32683a = interfaceC9007foM42251pw.mo32683a(C9018t.m42263vf(strM28034a, m51848vf(c7088k, strM28034a, true)));
            }
            if (downloadInfoMo32683a == null) {
                return Integer.MIN_VALUE;
            }
            int status = downloadInfoMo32683a.getStatus();
            downloadInfoMo32683a.getStatusAtDbInit();
            downloadInfoMo32683a.getRealStatus();
            return status;
        } catch (Exception e) {
            C10944h.m53426vf().m53487vf("createAdDownloadModel", e);
            return Integer.MIN_VALUE;
        }
    }

    /* JADX INFO: renamed from: t */
    public static String m51843t(C7088k c7088k) {
        if (c7088k == null) {
            return "";
        }
        C7083i c7083iMo28284lg = c7088k.mo28284lg();
        if (c7083iMo28284lg != null && !TextUtils.isEmpty(c7083iMo28284lg.m28041t())) {
            return c7083iMo28284lg.m28041t();
        }
        if (!TextUtils.isEmpty(c7088k.m28340pe())) {
            return c7088k.m28340pe();
        }
        if (!TextUtils.isEmpty(c7088k.m28345pr())) {
            return c7088k.m28345pr();
        }
        if (TextUtils.isEmpty(c7088k.m28255jc())) {
            return "";
        }
        return c7088k.m28255jc();
    }

    /* JADX INFO: renamed from: mj */
    private static boolean m51842mj(C7088k c7088k) {
        if (c7088k == null) {
            return false;
        }
        return m51856y(c7088k);
    }

    /* JADX INFO: renamed from: y */
    private static boolean m51856y(C7088k c7088k) {
        C7119w c7119wMo28259jq = c7088k.mo28259jq();
        return (c7119wMo28259jq == null || TextUtils.isEmpty(c7119wMo28259jq.m28933h()) || TextUtils.isEmpty(c7119wMo28259jq.m28934i()) || TextUtils.isEmpty(c7119wMo28259jq.m28938mj()) || c7119wMo28259jq.m28942vf() == null || c7119wMo28259jq.m28942vf().size() <= 0 || TextUtils.isEmpty(c7119wMo28259jq.m28949y()) || TextUtils.isEmpty(c7119wMo28259jq.m28931g())) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51851vf(final Context context, C7088k c7088k, String str) {
        if (context == null) {
            context = C9390c.getContext();
        }
        m51852vf(c7088k, str);
        if (Looper.getMainLooper() == Looper.myLooper()) {
            C8820mg.m41054vf(context, "应用信息缺失，暂无法响应下载", 1);
        } else {
            C9400jq.m44657w().post(new AbstractRunnableC10183mj("tt_download_toast") { // from class: com.byazt.wz.y.1
                @Override // java.lang.Runnable
                public void run() {
                    C8820mg.m41054vf(context, "应用信息缺失，暂无法响应下载", 1);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m51852vf(C7088k c7088k, String str) {
        if (c7088k != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("reqId", c7088k.mo28151cp());
                jSONObject.putOpt(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
                jSONObject.putOpt("adId", c7088k.mo28335p());
                jSONObject.putOpt("dlscene", str);
            } catch (Exception unused) {
            }
            C10944h.m53426vf().m53489vf("download_no_response", jSONObject, (Throwable) null);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static C7119w m51847vf(String str) {
        JSONObject jSONObject = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException unused) {
        }
        return C9416vf.m44818i(jSONObject);
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m51839dt(C7088k c7088k) {
        int iM54586z;
        return (c7088k == null || c7088k.m28387sx() == null || C7084if.m28061vf(c7088k) == 1 || c7088k.m28362qw() != 1 || (iM54586z = C11136po.m54586z(c7088k)) == 1 || iM54586z == 2 || iM54586z == 5 || iM54586z == 6) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51849vf(int i, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectM52278gq = C9390c.m44357a().m52278gq();
            int iOptInt = jSONObjectM52278gq != null ? jSONObjectM52278gq.optInt("resume_download_max_count", 5) : 5;
            if ((i & 1) != 0) {
                jSONObject.put("failed_resume_max_count", iOptInt);
            }
            if ((i & 2) != 0) {
                jSONObject.put("paused_resume_max_count", iOptInt);
                jSONObject.put("enable_notification_ui", 2);
            }
            if ((i & 4) != 0) {
                jSONObject.put("uninstall_resume_max_count", iOptInt);
            }
            if ((i & 8) != 0) {
                jSONObject.put("install_queue_enable", 1);
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m51841i(C7088k c7088k) {
        C7063c c7063cMo28414u_;
        if (c7088k != null && (c7063cMo28414u_ = c7088k.mo28414u_()) != null && c7063cMo28414u_.m27649t() && c7088k.m28362qw() == 1) {
            return m51839dt(c7088k);
        }
        return false;
    }

    /* JADX INFO: renamed from: w */
    public static boolean m51855w(C7088k c7088k) {
        return (c7088k == null || c7088k.mo28414u_() == null || c7088k.m28362qw() != 1 || !m51841i(c7088k) || C7115tn.m28855ju(c7088k)) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static FrameLayout m51846vf(final Context context, final C7088k c7088k, C7071dt c7071dt, int i) {
        String strM27774vf;
        String strM27773t;
        String strM27769a;
        String strM28951z;
        String str;
        String strM27771i;
        int i2;
        int i3;
        String str2;
        int i4;
        int i5;
        int i6;
        if (context == null) {
            return null;
        }
        C7119w c7119wMo28259jq = c7088k.mo28259jq();
        final String strM54473a = C11136po.m54473a(c7088k);
        if (c7071dt != null) {
            strM27774vf = c7071dt.m27774vf();
            strM27773t = c7071dt.m27773t();
            strM27769a = c7071dt.m27769a();
            strM28951z = c7071dt.m27777w();
            String strM27778y = c7071dt.m27778y();
            strM27771i = c7071dt.m27771i();
            str = strM27778y;
        } else if (c7119wMo28259jq != null) {
            String strM28933h = c7119wMo28259jq.m28933h();
            String strM28938mj = c7119wMo28259jq.m28938mj();
            String strM28934i = c7119wMo28259jq.m28934i();
            str = null;
            strM27771i = null;
            strM28951z = c7119wMo28259jq.m28951z();
            strM27774vf = strM28933h;
            strM27773t = strM28938mj;
            strM27769a = strM28934i;
        } else {
            strM27774vf = null;
            strM27773t = null;
            strM27769a = null;
            strM28951z = null;
            str = null;
            strM27771i = null;
        }
        if (TextUtils.isEmpty(strM27774vf) || TextUtils.isEmpty(strM27773t)) {
            return null;
        }
        final int color = Color.parseColor("#99FFFFFF");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder("点击");
        sb2.append(i == 8 ? "下" : "上");
        sb2.append("方按钮 立即下载应用");
        sb.append(sb2.toString());
        sb.append("\n应用名称：");
        sb.append(strM27774vf);
        sb.append("   |   开发者：");
        sb.append(strM27773t);
        sb.append("\n版本号：");
        sb.append(strM27769a);
        if (TextUtils.isEmpty(strM28951z)) {
            sb.append("  |  功能  |  权限  |  隐私  ");
        } else {
            sb.append("  |  功能  |  权限  |  隐私  |  备案  ");
        }
        SpannableString spannableString = new SpannableString(sb.toString());
        int iIndexOf = sb.indexOf("功能");
        int i7 = iIndexOf + 2;
        int iIndexOf2 = sb.indexOf("隐私");
        int i8 = iIndexOf2 + 2;
        int iIndexOf3 = sb.indexOf("权限");
        int i9 = iIndexOf3 + 2;
        if (TextUtils.isEmpty(strM28951z)) {
            i2 = i9;
            i3 = iIndexOf3;
            str2 = str;
            i4 = iIndexOf2;
            i5 = i8;
            i6 = 34;
        } else {
            int iIndexOf4 = sb.indexOf("备案");
            int i10 = iIndexOf4 + 2;
            spannableString.setSpan(new StyleSpan(1), iIndexOf4, i10, 34);
            i4 = iIndexOf2;
            i5 = i8;
            i6 = 34;
            final String str3 = str;
            i2 = i9;
            str2 = str;
            i3 = iIndexOf3;
            spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.wz.y.2
                @Override // android.text.style.ClickableSpan
                public void onClick(@NonNull View view) {
                    C10635y.m51853vf(c7088k, str3, context, strM54473a);
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public void updateDrawState(@NonNull TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    if (textPaint != null) {
                        textPaint.setColor(color);
                        textPaint.setUnderlineText(false);
                        textPaint.bgColor = 0;
                    }
                }
            }, iIndexOf4, i10, 34);
        }
        spannableString.setSpan(new StyleSpan(1), iIndexOf, i7, i6);
        final String str4 = strM27771i;
        spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.wz.y.3
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                C10635y.m51837a(c7088k, str4, context, strM54473a);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(color);
                    textPaint.setUnderlineText(false);
                    textPaint.bgColor = 0;
                }
            }
        }, iIndexOf, i7, i6);
        int i11 = i4;
        int i12 = i5;
        spannableString.setSpan(new StyleSpan(1), i11, i12, i6);
        final String str5 = str2;
        spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.wz.y.4
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                C10635y.m51854w(c7088k, str5, context, strM54473a);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(color);
                    textPaint.setUnderlineText(false);
                    textPaint.bgColor = 0;
                }
            }
        }, i11, i12, i6);
        int i13 = i2;
        int i14 = i3;
        spannableString.setSpan(new StyleSpan(1), i14, i13, i6);
        spannableString.setSpan(new ClickableSpan() { // from class: com.byazt.wz.y.5
            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                C10635y.m51840i(c7088k, str5, context, strM54473a);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                if (textPaint != null) {
                    textPaint.setColor(color);
                    textPaint.setUnderlineText(false);
                    textPaint.bgColor = 0;
                }
            }
        }, i14, i13, i6);
        TextView textView = new TextView(context);
        FrameLayout frameLayout = new FrameLayout(context);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setTextColor(color);
        textView.setTextSize(1, 10.0f);
        textView.setLineSpacing(9.0f, 1.0f);
        textView.setText(spannableString);
        textView.setGravity(17);
        textView.setHighlightColor(0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(textView, layoutParams);
        return frameLayout;
    }

    /* JADX INFO: renamed from: vf */
    private static void m51850vf(Context context, C7088k c7088k) {
        HashMap map = new HashMap();
        map.put("downloadstatuscontroller_type", 2);
        String strM54473a = C11136po.m54473a(c7088k);
        C7077g.vf vfVar = new C7077g.vf();
        float fM54288w = C11112ab.m54288w(context);
        int displayDpi = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getDisplayDpi();
        C8567dt.m39506vf("click", c7088k, vfVar.m27949vf(fM54288w).m27931a(displayDpi).m27948vf((byte) 3).m27930a(C11112ab.m54251mj(context)).m27950vf(m51835a(c7088k)).m27956vf(), strM54473a, true, map, 1, false, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static void m51840i(C7088k c7088k, String str, Context context, String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m51850vf(context, c7088k);
        C11124i.m54366t(c7088k, str, context, str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static void m51854w(C7088k c7088k, String str, Context context, String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m51850vf(context, c7088k);
        C11124i.m54359a(c7088k, str, context, str2);
    }

    /* JADX INFO: renamed from: vf */
    public static void m51853vf(C7088k c7088k, String str, Context context, String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m51850vf(context, c7088k);
        C11124i.m54383vf(c7088k, str, context, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m51837a(C7088k c7088k, String str, Context context, String str2) {
        if (c7088k == null || context == null || TextUtils.isEmpty(str2)) {
            return;
        }
        m51850vf(context, c7088k);
        C11124i.m54373vf(context, str, c7088k, str2);
    }

    /* JADX INFO: renamed from: a */
    public static void m51836a(C7088k c7088k, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (c7088k == null) {
                jSONObject.put("message", "meta is null");
            } else {
                C7063c c7063cMo28414u_ = c7088k.mo28414u_();
                if (c7063cMo28414u_ == null) {
                    jSONObject.put("message", "download_conf is null");
                } else {
                    JSONObject jSONObject2 = new JSONObject();
                    c7063cMo28414u_.m27651vf(jSONObject2);
                    jSONObject.put("message", jSONObject2);
                }
                jSONObject.put("req_id", c7088k.mo28151cp());
                jSONObject.put(InnoMain.INNO_KEY_CID, c7088k.mo28171dt());
                jSONObject.put("rit", C11136po.m54554vf(c7088k, ""));
            }
            jSONObject.put("dl_type", str);
        } catch (Exception unused) {
        }
        C10944h.m53426vf().m53489vf("download_no_suspend", jSONObject, (Throwable) null);
    }
}
