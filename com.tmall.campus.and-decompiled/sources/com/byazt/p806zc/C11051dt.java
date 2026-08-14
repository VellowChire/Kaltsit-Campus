package com.byazt.p806zc;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.p271az.C7088k;
import com.byazt.p271az.C7120wh;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p468js.C8567dt;
import com.byazt.p468js.C8569g;
import com.byazt.p468js.C8575y;
import com.byazt.p500lg.C8790w;
import com.byazt.p505ln.C8820mg;
import com.byazt.p505ln.C8835yz;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.p806zc.C11052i;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11148y;
import com.byazt.uwb.InterfaceC10278fo;
import com.byazt.wuu.C10556t;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.ultron.datamodel.imp.DMRequester;
import com.tencent.p1478mm.opensdk.constants.Build;
import com.tencent.p1478mm.opensdk.modelbiz.WXLaunchMiniProgram;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Function;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.byazt.zc.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_CHECK_ENHANCE, 71})
public final class C11051dt {

    /* JADX INFO: renamed from: vf */
    public static volatile C11051dt f50656vf;

    /* JADX INFO: renamed from: a */
    public boolean f50657a;

    /* JADX INFO: renamed from: t */
    public Object f50660t;

    /* JADX INFO: renamed from: dt */
    public AtomicBoolean f50658dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public AtomicInteger f50659i = new AtomicInteger(3);

    /* JADX INFO: renamed from: w */
    public AtomicBoolean f50661w = new AtomicBoolean(false);

    private C11051dt() {
        this.f50657a = false;
        try {
            Object obj = Build.class.getDeclaredField("SDK_VERSION_NAME").get(null);
            if (obj instanceof String) {
                Locale locale = Locale.ROOT;
                this.f50657a = "android 5.3.1".toLowerCase(locale).compareTo(((String) obj).toLowerCase(locale)) <= 0;
            }
        } catch (Throwable unused) {
            this.f50657a = false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m53928vf() {
        return this.f50657a;
    }

    /* JADX INFO: renamed from: a */
    public int m53926a() {
        return this.f50657a ? 1 : 0;
    }

    /* JADX INFO: renamed from: t */
    public static C11051dt m53921t() {
        if (f50656vf == null) {
            synchronized (C11051dt.class) {
                try {
                    if (f50656vf == null) {
                        f50656vf = new C11051dt();
                    }
                } finally {
                }
            }
        }
        return f50656vf;
    }

    /* JADX INFO: renamed from: vf */
    private void m53923vf(String str) {
        Method methodM41196vf;
        Method methodM41196vf2;
        if (!this.f50658dt.get() && this.f50659i.getAndDecrement() > 0) {
            if (TextUtils.isEmpty(str)) {
                m53924vf("wc_init_fail", "error_appid");
                return;
            }
            if (!m53919dt()) {
                m53924vf("wc_init_fail", "error_no_wechat");
                return;
            }
            if (!this.f50657a) {
                m53924vf("wc_init_fail", "error_no_sdk");
                return;
            }
            try {
                Method methodM41196vf3 = C8835yz.m41196vf("com.tencent.mm.opensdk.openapi.WXAPIFactory", "createWXAPI", Context.class, String.class);
                if (methodM41196vf3 != null) {
                    Function<SparseArray<Object>, Object> functionM44907jr = C9420y.m44864qa().m44907jr();
                    Object objApply = functionM44907jr != null ? functionM44907jr.apply(C9289dt.m43885vf().m43888vf(3).m43890vf(Context.class).m43887a()) : null;
                    if (objApply == null) {
                        objApply = C9390c.getContext();
                    }
                    boolean zEquals = "oppo".equals(C9414td.f41937y);
                    if (!zEquals && objApply == null && (methodM41196vf2 = C8835yz.m41196vf("com.bytedance.sdk.openadsdk.TTAppContextHolder", "getContext", new Class[0])) != null) {
                        objApply = methodM41196vf2.invoke(null, new Object[0]);
                    }
                    if (zEquals && objApply == null && (methodM41196vf = C8835yz.m41196vf("com.bykv.vk.openvk.TTAppContextHolder", "getContext", new Class[0])) != null) {
                        objApply = methodM41196vf.invoke(null, new Object[0]);
                    }
                    if (objApply == null) {
                        m53924vf("wc_init_fail", "error_sdk");
                        return;
                    }
                    this.f50660t = methodM41196vf3.invoke(null, objApply, str);
                    m53924vf("wc_init_suc", "");
                    this.f50658dt.set(true);
                }
            } catch (Throwable th) {
                m53924vf("wc_init_fail", "error_sdk_" + th.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: dt */
    private boolean m53919dt() {
        if (C9390c.getContext() == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.addCategory("android.intent.category.LAUNCHER");
        intent.setPackage("com.tencent.mm");
        if (C11148y.m54693vf(intent, 0).size() > 0) {
            return true;
        }
        if (C11136po.m54579ww()) {
            return false;
        }
        return C11136po.m54541t("com.tencent.mm");
    }

    /* JADX INFO: renamed from: vf */
    private void m53924vf(String str, String str2) {
        try {
            final C10935a<C10935a> c10935aM53374a = C10935a.m53374a();
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("error_message", str2);
                c10935aM53374a.m53378a(jSONObject.toString());
            }
            c10935aM53374a.m53397vf(str);
            C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.zc.dt.1
                @Override // com.byazt.p331dq.InterfaceC7545vf
                /* JADX INFO: renamed from: vf */
                public InterfaceC10936vf mo27576vf() {
                    return c10935aM53374a;
                }
            }, str);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    private void m53920i() {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zc.dt.2
            @Override // java.lang.Runnable
            public void run() {
                C8820mg.m41050a(C9390c.getContext(), "跳转微信失败。", 1, 17, 0, 0);
            }
        });
    }

    /* JADX INFO: renamed from: vf */
    public void m53927vf(InterfaceC10278fo interfaceC10278fo, String str, String str2, final C11052i.vf vfVar, String str3, boolean z, Map<String, Object> map) {
        try {
            if (interfaceC10278fo == null) {
                vfVar.mo35817vf(C8790w.f39004dt);
                m53920i();
                return;
            }
            C7120wh c7120whMo28112A_ = interfaceC10278fo.mo28112A_();
            if (c7120whMo28112A_ == null) {
                m53924vf("wc_init_fail", "wechat data is null");
                vfVar.mo35817vf(C8790w.f39004dt);
                m53920i();
                return;
            }
            m53923vf(c7120whMo28112A_.m28969y());
            if (this.f50660t == null) {
                vfVar.mo35817vf(C8790w.f39013z);
                m53920i();
                return;
            }
            Object objNewInstance = WXLaunchMiniProgram.Req.class.newInstance();
            Field declaredField = WXLaunchMiniProgram.Req.class.getDeclaredField(DMRequester.KEY_USER_NAME);
            declaredField.setAccessible(true);
            declaredField.set(objNewInstance, str);
            Field declaredField2 = WXLaunchMiniProgram.Req.class.getDeclaredField(FileProvider.ATTR_PATH);
            declaredField2.setAccessible(true);
            declaredField2.set(objNewInstance, str2);
            Field declaredField3 = WXLaunchMiniProgram.Req.class.getDeclaredField("miniprogramType");
            declaredField3.setAccessible(true);
            try {
                declaredField3.set(objNewInstance, WXLaunchMiniProgram.Req.class.getDeclaredField("MINIPTOGRAM_TYPE_RELEASE").get(null));
            } catch (Throwable unused) {
                declaredField3.set(objNewInstance, 0);
            }
            Method method = this.f50660t.getClass().getMethod("sendReq", WXLaunchMiniProgram.Req.class.getSuperclass());
            c7120whMo28112A_.m28954a(2);
            C7088k c7088kM51574vf = C10556t.m51574vf(interfaceC10278fo, map);
            HashMap map2 = new HashMap();
            map2.put("source", "WeChatOpenSdkProcessor");
            C8567dt.m39501vf(c7088kM51574vf, str3, (Map<String, Object>) map2, false);
            C8567dt.m39498vf(c7088kM51574vf, str3, (Throwable) null, false, true);
            C8575y.m39660vf().m39662vf(c7088kM51574vf, str3, z, false, new C8569g.vf() { // from class: com.byazt.zc.dt.3
                @Override // com.byazt.p468js.C8569g.vf
                /* JADX INFO: renamed from: vf */
                public void mo35769vf(String str4) {
                }

                @Override // com.byazt.p468js.C8569g.vf
                /* JADX INFO: renamed from: vf */
                public void mo35768vf(long j) {
                    C11051dt.this.m53925vf(false, vfVar);
                }

                @Override // com.byazt.p468js.C8569g.vf
                /* JADX INFO: renamed from: vf */
                public void mo35770vf(boolean z2) {
                    C11051dt.this.m53925vf(true, vfVar);
                }
            });
            method.invoke(this.f50660t, objNewInstance);
        } catch (Throwable th) {
            m53924vf("wc_init_fail", "invoke:" + th.getMessage());
            vfVar.mo35817vf(C8790w.f39008l);
            m53920i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: vf */
    public void m53925vf(final boolean z, final C11052i.vf vfVar) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.zc.dt.4
            @Override // java.lang.Runnable
            public void run() {
                if (z) {
                    vfVar.mo35816vf();
                } else {
                    vfVar.mo35817vf(C8790w.f39012y);
                }
            }
        });
    }
}
