package com.byazt.p377fu;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.cxp.C7465w;
import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7101oi;
import com.byazt.p334dt.C7555a;
import com.byazt.p364fe.C7762a;
import com.byazt.p399gv.C8068i;
import com.byazt.p399gv.C8075y;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p568on.C9322t;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9394e;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p580pd.InterfaceC9446vf;
import com.byazt.p593ps.C9520vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p763xd.C10673y;
import com.byazt.p763xd.InterfaceC10667i;
import com.taobao.android.weex_framework.common.MUSConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fu.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 493, 73})
public class C7886i implements InterfaceC9446vf {

    /* JADX INFO: renamed from: a */
    public final WeakReference<Context> f33771a;

    /* JADX INFO: renamed from: dt */
    public String f33772dt;

    /* JADX INFO: renamed from: i */
    public boolean f33773i;

    /* JADX INFO: renamed from: t */
    public final C7885dt f33774t;

    /* JADX INFO: renamed from: vf */
    public final C7088k f33775vf;

    public C7886i(C7088k c7088k, Context context, C7885dt c7885dt, boolean z) {
        this.f33775vf = c7088k;
        this.f33771a = new WeakReference<>(context);
        this.f33774t = c7885dt;
        this.f33773i = z;
    }

    @Override // com.byazt.p580pd.InterfaceC9446vf
    /* JADX INFO: renamed from: vf */
    public boolean mo34884vf(String str, Dialog dialog) {
        if (TextUtils.isEmpty(str) || this.f33771a.get() == null || !str.startsWith("#oncall#")) {
            return false;
        }
        return m34882vf(this.f33771a.get(), str, dialog);
    }

    @Override // com.byazt.p580pd.InterfaceC9446vf
    /* JADX INFO: renamed from: vf */
    public boolean mo34883vf(C9907w c9907w, String str, Dialog dialog) {
        C9322t c9322tM34865vf = C7885dt.m34865vf();
        if (c9322tM34865vf == null || !TextUtils.equals(c9907w.getId(), c9322tM34865vf.getId()) || !TextUtils.equals(c9907w.getName(), c9322tM34865vf.getName())) {
            return false;
        }
        C8826qa.m41121a("TTAdDislikeImpl", "click feedback :" + c9907w.getName() + SymbolExpUtil.SYMBOL_COLON + c9907w.getId());
        if (this.f33773i) {
            if (this.f33772dt != null) {
                return true;
            }
            String string = UUID.randomUUID().toString();
            this.f33772dt = string;
            m34881vf(string, str);
            m34880vf(this.f33772dt);
            return true;
        }
        return m34882vf(this.f33771a.get(), str, dialog);
    }

    /* JADX INFO: renamed from: vf */
    private void m34880vf(String str) {
        try {
            Context context = this.f33771a.get();
            if (context == null) {
                return;
            }
            ((ClipboardManager) context.getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(null, str));
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m34882vf(Context context, final String str, Dialog dialog) {
        try {
            if (this.f33772dt == null) {
                this.f33772dt = UUID.randomUUID().toString();
            }
            if (dialog != null) {
                dialog.dismiss();
            }
            new AlertDialog.Builder(context).setPositiveButton("确定", new DialogInterface.OnClickListener() { // from class: com.byazt.fu.i.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    if (dialogInterface != null) {
                        dialogInterface.dismiss();
                    }
                    C7886i c7886i = C7886i.this;
                    c7886i.m34881vf(c7886i.f33772dt, str);
                }
            }).setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.byazt.fu.i.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            }).setMessage(this.f33774t.m34867dt() + "\n\n您此次反馈的id为：" + this.f33772dt).setCancelable(true).create().show();
            return true;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34872a(final String str) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.fu.i.3
            @Override // java.lang.Runnable
            public void run() {
                if (C7886i.this.f33771a.get() != null) {
                    C8820mg.m41054vf((Context) C7886i.this.f33771a.get(), str, 1);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m34881vf(final String str, final String str2) {
        m34872a("反馈上传中，请您稍等！");
        C10182i.m49719a(new AbstractRunnableC10183mj("upload_oncall") { // from class: com.byazt.fu.i.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C7886i.this.m34873a(str, str2);
                } catch (Throwable th) {
                    C8826qa.m41123a("#oncall#", th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m34873a(String str, String str2) throws Throwable {
        HashMap map = null;
        File file = new File(C8821mj.m41055a(C9390c.getContext(), false, null), str);
        file.mkdirs();
        C9394e c9394e = (C9394e) C9390c.m44358vf();
        C7762a c7762aM28208fy = this.f33775vf.m28208fy();
        JSONObject jSONObjectM44455vf = c9394e.m44455vf(c7762aM28208fy, new C7101oi(), c7762aM28208fy.mo28807c(), false, 6, false);
        if (jSONObjectM44455vf == null) {
            return;
        }
        C8068i.m36160vf(C7465w.m31838vf().m31843a(jSONObjectM44455vf.toString()).m53871dt().toString(), new File(file, "request.info"));
        C8068i.m36160vf(C8831vf.m41167vf(C10673y.m52179vf((InterfaceC10667i) null).m52190w()).toString(), new File(file, "setting.info"));
        C8068i.m36160vf(C8831vf.m41167vf(this.f33775vf.m28288ll()).toString(), new File(file, "meta.info"));
        File fileM36156vf = C8068i.m36156vf(file, str + ".zip");
        String strM34874t = m34874t(str2, str);
        HashMap map2 = new HashMap();
        Pair<Integer, JSONObject> pairM31848vf = C7465w.m31838vf().m31848vf(strM34874t, false);
        if (pairM31848vf != null) {
            map = new HashMap();
            map2.put("deviceInfo", ((JSONObject) pairM31848vf.second).optString("message"));
            map.put("x-pglcypher", String.valueOf(pairM31848vf.first));
        }
        new C9520vf().m45628vf(this.f33774t.m34869t(), fileM36156vf, map2, new C9520vf.vf() { // from class: com.byazt.fu.i.5
            @Override // com.byazt.p593ps.C9520vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34886vf(String str3) {
                C7886i c7886i = C7886i.this;
                c7886i.m34872a(c7886i.f33773i ? "已复制广告ID\r\n请前往应用内上报问题" : "反馈上传成功！");
            }

            @Override // com.byazt.p593ps.C9520vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo34885vf(int i, String str3) {
                C7886i c7886i = C7886i.this;
                c7886i.m34872a(c7886i.f33773i ? "反馈失败\r\n 请重新复制" : "反馈失败");
            }
        }, map);
        fileM36156vf.delete();
        C8068i.m36154a(file);
    }

    /* JADX INFO: renamed from: t */
    private String m34874t(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("app_name", C9420y.m44864qa().m44879cp());
            jSONObject.putOpt("app_id", C9420y.m44864qa().m44925ot());
            jSONObject.putOpt("os_api", Integer.valueOf(Build.VERSION.SDK_INT));
            jSONObject.putOpt("os_version", Build.VERSION.RELEASE);
            jSONObject.putOpt("manufacturer", Build.MANUFACTURER);
            jSONObject.putOpt("did", ((InterfaceC9824t) C9619dt.getService("embed_applog")).getDid());
            jSONObject.putOpt(PluginConstants.KEY_SDK_VERSION, 7611);
            jSONObject.putOpt("sdk_api_version", Integer.valueOf(C9414td.f41929dt));
            jSONObject.putOpt("live_sdk_version", C9285a.m43852vf().m43860mj());
            jSONObject.putOpt("msg", str);
            jSONObject.putOpt("recordId", str2);
            jSONObject.putOpt("os", MUSConfig.ANDROID);
            jSONObject.putOpt("ad_info", this.f33775vf.m28300mi());
            C7762a c7762aM28208fy = this.f33775vf.m28208fy();
            if (c7762aM28208fy != null) {
                jSONObject.putOpt("ad_slot_type", Integer.valueOf(c7762aM28208fy.mo28807c()));
                jSONObject.putOpt("rit", c7762aM28208fy.mo28826tn());
            }
            return jSONObject.toString();
        } catch (Exception e) {
            C8826qa.m41123a("#oncall#", e);
            return str;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m34877vf(Context context, C7555a c7555a, C7088k c7088k) {
        if (c7555a == null || c7088k == null) {
            return;
        }
        boolean zM52231ci = C9390c.m44357a().m52231ci();
        C7885dt c7885dtM52268fy = C9390c.m44357a().m52268fy();
        if (c7885dtM52268fy == null || TextUtils.isEmpty(c7885dtM52268fy.m34869t())) {
            return;
        }
        if (c7885dtM52268fy.m34866a() || zM52231ci) {
            c7555a.addInterceptor(new C7886i(c7088k, context, c7885dtM52268fy, zM52231ci));
        }
    }
}
