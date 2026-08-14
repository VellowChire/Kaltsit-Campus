package com.byazt.p623rd;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.byazt.p259aj.C6983a;
import com.byazt.p259aj.C6985t;
import com.byazt.p259aj.C6986vf;
import com.byazt.p267at.InterfaceC7049vf;
import com.byazt.p278bf.C7173i;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p356et.C7703w;
import com.byazt.p399gv.C8075y;
import com.byazt.p428i.IDownloadHttpService;
import com.byazt.p428i.InterfaceC8201g;
import com.byazt.p432ie.C8271fo;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p486ko.InterfaceC8664vf;
import com.byazt.p493kx.C8756mj;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8806c;
import com.byazt.p505ln.C8821mj;
import com.byazt.p505ln.C8826qa;
import com.byazt.p532mx.C9018t;
import com.byazt.p532mx.DownloaderBuilder;
import com.byazt.p533my.C9028g;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9035vf;
import com.byazt.p535n.InterfaceC9059mg;
import com.byazt.p535n.InterfaceC9070td;
import com.byazt.p575oy.C9389a;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p609ql.C9610fo;
import com.byazt.p620r.C9693dt;
import com.byazt.p623rd.C9723h;
import com.byazt.p623rd.InterfaceC9730t;
import com.byazt.p645s.C9879t;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10089mj;
import com.byazt.p669t.InterfaceC10090t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.byazt.p756ww.InterfaceC10560a;
import com.byazt.p756ww.InterfaceC10561c;
import com.byazt.p756ww.InterfaceC10565fo;
import com.byazt.p756ww.InterfaceC10566g;
import com.byazt.p756ww.InterfaceC10569jq;
import com.byazt.p756ww.InterfaceC10570ju;
import com.byazt.p756ww.InterfaceC10573mj;
import com.byazt.p756ww.InterfaceC10574ot;
import com.byazt.p756ww.InterfaceC10576t;
import com.byazt.p756ww.InterfaceC10577tn;
import com.byazt.p756ww.InterfaceC10580y;
import com.byazt.p756ww.InterfaceC10581z;
import com.byazt.p757wx.C10587vf;
import com.byazt.p817zn.C11136po;
import com.byazt.rzt.C9871vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11076vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.taobao.android.abilitykit.AKBaseAbility;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rd.lg */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 68})
public class C9727lg {

    /* JADX INFO: renamed from: g */
    public static final InterfaceC7049vf f43757g;

    /* JADX INFO: renamed from: mj */
    public static Map<Integer, InterfaceC9730t.vf> f43759mj;

    /* JADX INFO: renamed from: t */
    public static InterfaceC9720dt f43760t;

    /* JADX INFO: renamed from: vf */
    public static volatile String f43761vf;

    /* JADX INFO: renamed from: w */
    public static Context f43762w;

    /* JADX INFO: renamed from: y */
    public static C11074a f43763y;

    /* JADX INFO: renamed from: dt */
    public static final AtomicBoolean f43756dt = new AtomicBoolean(false);

    /* JADX INFO: renamed from: i */
    public static final AtomicBoolean f43758i = new AtomicBoolean(false);

    /* JADX INFO: renamed from: a */
    public static boolean f43755a = true;

    static {
        try {
            f43761vf = C8821mj.m41058vf(getContext(), Environment.DIRECTORY_DOWNLOADS, false, null).getPath();
        } catch (Throwable unused) {
        }
        f43757g = new InterfaceC7049vf() { // from class: com.byazt.rd.lg.2
            @Override // com.byazt.p267at.InterfaceC7049vf
            /* JADX INFO: renamed from: vf */
            public void mo27491vf(DownloadInfo downloadInfo, String str) {
                C9727lg.m46863t(str);
            }
        };
    }

    /* JADX INFO: renamed from: vf */
    public static void m46873vf(C11074a c11074a) {
        f43763y = c11074a;
    }

    /* JADX INFO: renamed from: vf */
    public static C11074a m46867vf() {
        return f43763y;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: mj */
    public static InterfaceC9720dt m46861mj() {
        if (f43760t == null) {
            f43760t = C9725ju.m46847dt();
        }
        return f43760t;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static void m46863t(String str) {
        C8782a c8782aM40721vf;
        JSONObject jSONObjectMo40687mj;
        if (TextUtils.isEmpty(str) || (c8782aM40721vf = C8759w.m40707vf().m40721vf(str)) == null || (jSONObjectMo40687mj = c8782aM40721vf.mo40687mj()) == null || m46861mj() == null) {
            return;
        }
        m46861mj().mo46827vf(jSONObjectMo40687mj, str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m46871vf(Context context) {
        if (context == null) {
            context = C9390c.getContext();
        }
        if (context == null) {
            return;
        }
        String strM40977a = C8806c.m40977a(context);
        if (strM40977a != null && strM40977a.contains(":downloader") && C9414td.f41929dt >= 7000) {
            C9018t.m42272vf(new w());
        }
        AtomicBoolean atomicBoolean = f43756dt;
        if (!atomicBoolean.get()) {
            synchronized (C9727lg.class) {
                try {
                    if (!atomicBoolean.get()) {
                        f43762w = context.getApplicationContext();
                        if (m46861mj() != null) {
                            String strMo46820vf = m46861mj().mo46820vf(f43755a);
                            if (!TextUtils.isEmpty(strMo46820vf)) {
                                f43761vf = strMo46820vf;
                            }
                        }
                        atomicBoolean.set(m46857a(f43762w));
                    }
                } finally {
                }
            }
        }
        if (atomicBoolean.get()) {
            AtomicBoolean atomicBoolean2 = f43758i;
            if (atomicBoolean2.compareAndSet(false, true)) {
                if ((m46861mj() != null ? m46861mj().mo46815a() : null) == null) {
                    atomicBoolean2.set(false);
                }
            }
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46874vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f43761vf = str;
    }

    /* JADX INFO: renamed from: a */
    public static C8271fo m46853a() {
        m46871vf(getContext());
        return C8271fo.m37735vf(getContext());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46877vf(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController, IDownloadButtonClickListener iDownloadButtonClickListener) {
        return m46853a().m37741i().mo37730vf(context, uri, downloadModel, downloadEventConfig, downloadController, iDownloadButtonClickListener);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46876vf(Context context, Uri uri, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        return m46853a().m37741i().mo37729vf(context, uri, downloadModel, downloadEventConfig, downloadController);
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46879vf(Uri uri) {
        return C9610fo.m46047vf(uri);
    }

    /* JADX INFO: renamed from: t */
    public static void m46862t() {
        m46853a().m37742mj();
        if (m46861mj() != null) {
            m46861mj().mo46816a(f43761vf);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46869vf(int i2) {
        Map<Integer, InterfaceC9730t.vf> map = f43759mj;
        if (map != null) {
            map.remove(Integer.valueOf(i2));
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46870vf(int i2, InterfaceC9730t.vf vfVar) {
        if (vfVar != null) {
            if (f43759mj == null) {
                f43759mj = Collections.synchronizedMap(new WeakHashMap());
            }
            f43759mj.put(Integer.valueOf(i2), vfVar);
        }
    }

    /* JADX INFO: renamed from: dt */
    public static Map<Integer, InterfaceC9730t.vf> m46858dt() {
        return f43759mj;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46880vf(String str, String str2, JSONObject jSONObject, Object obj) {
        Map<Integer, InterfaceC9730t.vf> mapM46858dt;
        boolean z = false;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && jSONObject != null && (mapM46858dt = m46858dt()) != null) {
            for (Map.Entry<Integer, InterfaceC9730t.vf> entry : mapM46858dt.entrySet()) {
                int iIntValue = entry.getKey().intValue();
                InterfaceC9730t.vf value = entry.getValue();
                if (value != null) {
                    boolean zMo32606vf = value.mo32606vf(iIntValue, jSONObject.toString(), str, str2, obj);
                    if (!z && !zMo32606vf) {
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    /* JADX INFO: renamed from: y */
    private static boolean m46882y() {
        return BuildConfig.FLAVOR.equals(C9414td.f41937y);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m46857a(final Context context) {
        InterfaceC8664vf interfaceC8664vfM37745vf;
        if (context == null) {
            return false;
        }
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        if (TextUtils.isEmpty(packageName)) {
            packageName = "";
        }
        if (m46882y()) {
            try {
                interfaceC8664vfM37745vf = C8271fo.m37735vf(applicationContext).m37745vf(AdBaseConstants.DownloadConfigureName.PANGOLIN);
            } catch (Throwable unused) {
                interfaceC8664vfM37745vf = C8271fo.m37735vf(applicationContext).m37744vf();
            }
        } else {
            interfaceC8664vfM37745vf = C8271fo.m37735vf(applicationContext).m37744vf();
        }
        if (interfaceC8664vfM37745vf == null) {
            return false;
        }
        interfaceC8664vfM37745vf.mo37817vf(new dt()).mo37820vf(new a()).mo37819vf(new i(applicationContext)).mo37822vf(new t()).mo37812vf(new InterfaceC10089mj() { // from class: com.byazt.rd.lg.9
            @Override // com.byazt.p669t.InterfaceC10089mj
            /* JADX INFO: renamed from: vf */
            public Uri mo46888vf(int i2, String str, String str2) {
                return C9729qa.instance(context).m46937vf(str, str2);
            }
        }).mo37813vf(new InterfaceC10090t() { // from class: com.byazt.rd.lg.8
            @Override // com.byazt.p669t.InterfaceC10090t
            /* JADX INFO: renamed from: vf */
            public Map<String, Object> mo46887vf(Object obj) {
                return C9729qa.instance(context).m46938vf(obj);
            }
        }).mo37823vf(new InterfaceC10581z() { // from class: com.byazt.rd.lg.7
            @Override // com.byazt.p756ww.InterfaceC10581z
            /* JADX INFO: renamed from: vf */
            public JSONObject mo46886vf() {
                return C9727lg.m46859g();
            }
        }).mo37816vf(new vf()).mo37814vf(new InterfaceC10560a() { // from class: com.byazt.rd.lg.6
            @Override // com.byazt.p756ww.InterfaceC10560a
            /* JADX INFO: renamed from: vf */
            public boolean mo46885vf() {
                if (C9727lg.m46861mj() != null) {
                    return C9727lg.m46861mj().mo46818t();
                }
                return false;
            }
        }).mo37810vf(new C6986vf.vf().m26818a("143").m26821vf("open_news").m26820t(C9414td.f41932i).m26819dt(String.valueOf(C9414td.f41929dt)).m26822vf()).mo37818vf(new InterfaceC10569jq() { // from class: com.byazt.rd.lg.5
            @Override // com.byazt.p756ww.InterfaceC10569jq
            /* JADX INFO: renamed from: vf */
            public byte[] mo46884vf(byte[] bArr, int i2) {
                return new byte[0];
            }
        }).mo37824vf(packageName + ".TTFileProvider").mo37815vf(new InterfaceC10561c() { // from class: com.byazt.rd.lg.4
            @Override // com.byazt.p756ww.InterfaceC10561c
            /* JADX INFO: renamed from: vf */
            public void mo30836vf(@Nullable Context context2, @Nullable DownloadModel downloadModel, @Nullable DownloadController downloadController, @Nullable DownloadEventConfig downloadEventConfig, @Nullable String str, int i2) {
                C9727lg.m46855a(downloadModel);
            }
        }).mo37821vf(new InterfaceC10576t() { // from class: com.byazt.rd.lg.1
            @Override // com.byazt.p756ww.InterfaceC10576t
            /* JADX INFO: renamed from: vf */
            public void mo30833vf(@Nullable Context context2, @NonNull DownloadModel downloadModel, @Nullable DownloadController downloadController, @Nullable DownloadEventConfig downloadEventConfig, String str, @NonNull String str2) {
                C9727lg.m46855a(downloadModel);
            }
        }).mo37811vf(m46866vf(applicationContext, m46859g())).mo37825vf();
        C9035vf.m42444vf();
        if (!C9414td.f41937y.equals(BuildConfig.FLAVOR)) {
            C8271fo.m37735vf(applicationContext).m37740dt().mo37796vf(1);
            C8271fo.m37735vf(applicationContext).m37748vf(f43757g);
            C9693dt.m46296z().m46321vf(new InterfaceC9059mg() { // from class: com.byazt.rd.lg.10
                @Override // com.byazt.p535n.InterfaceC9059mg
                /* JADX INFO: renamed from: vf */
                public boolean mo42545vf(Intent intent) {
                    return false;
                }
            });
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m46855a(DownloadModel downloadModel) {
        JSONObject extra;
        JSONObject jSONObjectOptJSONObject;
        if (downloadModel == null || (extra = downloadModel.getExtra()) == null || (jSONObjectOptJSONObject = extra.optJSONObject("open_ad_sdk_download_extra")) == null) {
            return;
        }
        String strOptString = jSONObjectOptJSONObject.optString("material_meta");
        String strOptString2 = jSONObjectOptJSONObject.optString("tag");
        if (!TextUtils.isEmpty(strOptString) && strOptString.contains("self_reward_callback") && C9031ju.m42423vf(downloadModel)) {
            C9389a.m44356vf().put("save_jump_success_time", System.currentTimeMillis());
            C9389a.m44356vf().put("save_jump_success_ad_tag", strOptString2);
            C9389a.m44356vf().put("save_download_open_app_success_meta", strOptString);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static JSONObject m46859g() {
        try {
            InterfaceC9720dt interfaceC9720dtM46861mj = m46861mj();
            if (interfaceC9720dtM46861mj != null) {
                JSONObject jSONObjectMo46821vf = interfaceC9720dtM46861mj.mo46821vf();
                if (jSONObjectMo46821vf.optInt("enable_app_install_receiver", 1) == 0) {
                    jSONObjectMo46821vf.put("enable_app_install_receiver", 0);
                }
                return jSONObjectMo46821vf;
            }
        } catch (Exception unused) {
        }
        return new JSONObject();
    }

    /* JADX INFO: renamed from: vf */
    private static DownloaderBuilder m46866vf(Context context, JSONObject jSONObject) {
        return new DownloaderBuilder(context).downloadSetting(new InterfaceC9070td() { // from class: com.byazt.rd.lg.11
            @Override // com.byazt.p535n.InterfaceC9070td
            /* JADX INFO: renamed from: vf */
            public JSONObject mo42556vf() {
                return C9727lg.m46859g();
            }
        }).httpService(new w());
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46878vf(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            List<DownloadInfo> listM46298a = C9693dt.m46296z().m46298a(context);
            if (!listM46298a.isEmpty()) {
                for (DownloadInfo downloadInfo : listM46298a) {
                    if (downloadInfo != null && str.equals(downloadInfo.getUrl())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static Context getContext() {
        Context context = f43762w;
        return context == null ? C9390c.getContext() : context;
    }

    /* JADX INFO: renamed from: vf */
    public static Bundle m46865vf(C9871vf c9871vf, int i2) {
        String str;
        boolean z;
        String str2;
        Bundle bundle = new Bundle();
        try {
            if (i2 == 101) {
                boolean zM54478a = C11136po.m54478a(c9871vf.m47454t());
                String str3 = zM54478a ? "open" : "install";
                if (zM54478a) {
                    C8756mj c8756mjM42359vf = C9028g.m42359vf(c9871vf.m47454t());
                    str2 = c8756mjM42359vf.getType() + "_" + c8756mjM42359vf.m40699vf() + "_" + c8756mjM42359vf.m40698a();
                    bundle.putString("msg", "open ".concat(String.valueOf(str2)));
                    z = true;
                } else {
                    boolean zM46295vf = C9693dt.m46295vf(f43762w, c9871vf.m47445dt());
                    if (!zM46295vf) {
                        str = "cache install";
                        zM46295vf = C9693dt.m46295vf(f43762w, m46864vf(c9871vf.m47447fo(), c9871vf.m47448g()));
                    } else {
                        str = "mem install";
                    }
                    String str4 = str;
                    z = zM46295vf;
                    str2 = str4;
                    bundle.putString("msg", "install ".concat(String.valueOf(z)));
                }
                C7173i.m29395vf(c9871vf.m47452mj(), c9871vf, str3, "media_install", str2, z ? "success" : AKBaseAbility.CALLBACK_FAILURE);
            } else {
                bundle.putString("msg", "event_type:" + i2 + " not support");
                C7173i.m29395vf(c9871vf.m47452mj(), c9871vf, "notSupport_".concat(String.valueOf(i2)), "media_install", "error", AKBaseAbility.CALLBACK_FAILURE);
            }
        } catch (Exception e) {
            bundle.putString("msg", e.getMessage());
        }
        return bundle;
    }

    /* JADX INFO: renamed from: vf */
    private static int m46864vf(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String strM33498i = C7703w.m33498i(String.format("%s_%s", str, str2));
        if (TextUtils.isEmpty(strM33498i)) {
            return 0;
        }
        return strM33498i.hashCode();
    }

    /* JADX INFO: renamed from: com.byazt.rd.lg$dt */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SESSION_RECEIVED_WINDOW})
    public static class dt implements InterfaceC10566g {
        @Override // com.byazt.p756ww.InterfaceC10566g
        /* JADX INFO: renamed from: vf */
        public void mo39039vf(Activity activity, int i, String[] strArr, int[] iArr) {
        }

        @Override // com.byazt.p756ww.InterfaceC10566g
        /* JADX INFO: renamed from: vf */
        public void mo39040vf(Activity activity, String[] strArr, final InterfaceC10574ot interfaceC10574ot) {
            if (C9727lg.m46861mj() != null) {
                C9727lg.m46861mj().mo46823vf(activity, strArr, new InterfaceC9732w() { // from class: com.byazt.rd.lg.dt.1
                    @Override // com.byazt.p623rd.InterfaceC9732w
                    /* JADX INFO: renamed from: vf */
                    public void mo46893vf() {
                        InterfaceC10574ot interfaceC10574ot2 = interfaceC10574ot;
                        if (interfaceC10574ot2 != null) {
                            interfaceC10574ot2.mo30782vf();
                        }
                    }

                    @Override // com.byazt.p623rd.InterfaceC9732w
                    /* JADX INFO: renamed from: vf */
                    public void mo46894vf(String str) {
                        InterfaceC10574ot interfaceC10574ot2 = interfaceC10574ot;
                        if (interfaceC10574ot2 != null) {
                            interfaceC10574ot2.mo30783vf(str);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.p756ww.InterfaceC10566g
        /* JADX INFO: renamed from: vf */
        public boolean mo39041vf(Context context, String str) {
            if (C9727lg.m46861mj() != null) {
                return C9727lg.m46861mj().mo46828vf(context, str);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.byazt.rd.lg$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, MediaPlayer.MEDIA_PLAYER_OPTION_SET_RADIO_MODE})
    public static class vf implements InterfaceC10565fo {
        private vf() {
        }

        @Override // com.byazt.p756ww.InterfaceC10565fo
        /* JADX INFO: renamed from: vf */
        public boolean mo46901vf(DownloadModel downloadModel, DownloadInfo downloadInfo) {
            InterfaceC9720dt interfaceC9720dtM46861mj = C9727lg.m46861mj();
            if (interfaceC9720dtM46861mj != null) {
                return interfaceC9720dtM46861mj.mo46830vf(downloadModel, downloadInfo);
            }
            return false;
        }

        @Override // com.byazt.p756ww.InterfaceC10565fo
        /* JADX INFO: renamed from: a */
        public boolean mo46899a(DownloadModel downloadModel, DownloadInfo downloadInfo) {
            InterfaceC9720dt interfaceC9720dtM46861mj = C9727lg.m46861mj();
            if (interfaceC9720dtM46861mj != null) {
                return interfaceC9720dtM46861mj.mo46817a(downloadModel, downloadInfo);
            }
            return false;
        }

        @Override // com.byazt.p756ww.InterfaceC10565fo
        /* JADX INFO: renamed from: vf */
        public boolean mo46900vf(DownloadModel downloadModel) {
            InterfaceC9720dt interfaceC9720dtM46861mj = C9727lg.m46861mj();
            if (interfaceC9720dtM46861mj != null) {
                return interfaceC9720dtM46861mj.mo46829vf(downloadModel);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.byazt.rd.lg$t */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 2361})
    public static class t implements InterfaceC10580y {
        private t() {
        }

        @Override // com.byazt.p756ww.InterfaceC10580y
        /* JADX INFO: renamed from: vf */
        public void mo46897vf(String str, String str2, Map<String, Object> map, final InterfaceC10577tn interfaceC10577tn) {
            str.hashCode();
            int i = 0;
            if (!str.equals("GET") && str.equals("POST")) {
                i = 1;
            }
            if (C9727lg.m46861mj() != null) {
                C9727lg.m46861mj().mo46822vf(i, str2, map, new InterfaceC9724i() { // from class: com.byazt.rd.lg.t.1
                    @Override // com.byazt.p623rd.InterfaceC9724i
                    /* JADX INFO: renamed from: vf */
                    public void mo46845vf(String str3) {
                        InterfaceC10577tn interfaceC10577tn2 = interfaceC10577tn;
                        if (interfaceC10577tn2 != null) {
                            interfaceC10577tn2.mo35211vf(str3);
                        }
                    }

                    @Override // com.byazt.p623rd.InterfaceC9724i
                    /* JADX INFO: renamed from: vf */
                    public void mo46846vf(Throwable th) {
                        InterfaceC10577tn interfaceC10577tn2 = interfaceC10577tn;
                        if (interfaceC10577tn2 != null) {
                            interfaceC10577tn2.mo35212vf(th);
                        }
                    }
                });
            }
        }

        @Override // com.byazt.p756ww.InterfaceC10580y
        /* JADX INFO: renamed from: vf */
        public void mo46898vf(String str, byte[] bArr, String str2, int i, final InterfaceC10577tn interfaceC10577tn) {
            if (C9727lg.m46861mj() != null) {
                C9727lg.m46861mj().mo46825vf(str, bArr, str2, new InterfaceC9724i() { // from class: com.byazt.rd.lg.t.2
                    @Override // com.byazt.p623rd.InterfaceC9724i
                    /* JADX INFO: renamed from: vf */
                    public void mo46845vf(String str3) {
                        InterfaceC10577tn interfaceC10577tn2 = interfaceC10577tn;
                        if (interfaceC10577tn2 != null) {
                            interfaceC10577tn2.mo35211vf(str3);
                        }
                    }

                    @Override // com.byazt.p623rd.InterfaceC9724i
                    /* JADX INFO: renamed from: vf */
                    public void mo46846vf(Throwable th) {
                        InterfaceC10577tn interfaceC10577tn2 = interfaceC10577tn;
                        if (interfaceC10577tn2 != null) {
                            interfaceC10577tn2.mo35212vf(th);
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: com.byazt.rd.lg$w */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 2352})
    public static class w implements IDownloadHttpService {
        @Override // com.byazt.p428i.IDownloadHttpService
        public InterfaceC8201g downloadWithConnection(int i, String str, List<C9879t> list) throws IOException {
            final C9723h.vf vfVarM46842vf = C9723h.m46842vf(str, list);
            if (vfVarM46842vf != null) {
                return new InterfaceC8201g() { // from class: com.byazt.rd.lg.w.1
                    @Override // com.byazt.p428i.InterfaceC8204mj
                    /* JADX INFO: renamed from: t */
                    public void mo32905t() {
                    }

                    @Override // com.byazt.p428i.InterfaceC8201g
                    /* JADX INFO: renamed from: vf */
                    public InputStream mo32906vf() {
                        return vfVarM46842vf.f43752vf;
                    }

                    @Override // com.byazt.p428i.InterfaceC8204mj
                    /* JADX INFO: renamed from: vf */
                    public String mo32907vf(String str2) {
                        Map<String, String> map = vfVarM46842vf.f43749a;
                        if (map != null) {
                            return map.get(str2);
                        }
                        return null;
                    }

                    @Override // com.byazt.p428i.InterfaceC8204mj
                    /* JADX INFO: renamed from: a */
                    public int mo32902a() {
                        return vfVarM46842vf.f43751t;
                    }

                    @Override // com.byazt.p428i.InterfaceC8201g
                    /* JADX INFO: renamed from: dt */
                    public void mo32903dt() {
                        try {
                            vfVarM46842vf.f43750dt.disconnect();
                        } catch (Exception unused) {
                        }
                    }
                };
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: com.byazt.rd.lg$i */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 2365})
    public static class i implements InterfaceC10570ju {

        /* JADX INFO: renamed from: vf */
        public final WeakReference<Context> f43769vf;

        public i(Context context) {
            this.f43769vf = new WeakReference<>(context);
        }

        @Override // com.byazt.p756ww.InterfaceC10570ju
        /* JADX INFO: renamed from: vf */
        public void mo39044vf(int i, final Context context, DownloadModel downloadModel, final String str, Drawable drawable, int i2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            try {
                C8075y.m36205vf((Runnable) new AbstractRunnableC10183mj("tt_download_toast") { // from class: com.byazt.rd.lg.i.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Toast.makeText(context, str, 0).show();
                    }
                });
            } catch (Exception e) {
                C8826qa.m41125dt("LibUIFactory", "showToastWithDuration e " + e.getMessage());
            }
        }

        @Override // com.byazt.p756ww.InterfaceC10570ju
        /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
        public AlertDialog mo39043a(C6983a c6983a) {
            if (c6983a != null && C9727lg.m46861mj() != null) {
                Context context = c6983a.f28251vf;
                if (context != null && (context instanceof Activity)) {
                    return C9727lg.m46861mj().mo46819vf((Activity) c6983a.f28251vf, c6983a.f28246fo == 1, m46895t(c6983a));
                }
                C9727lg.m46861mj().mo46826vf(this.f43769vf, c6983a.f28246fo == 1, m46895t(c6983a));
            }
            return null;
        }

        /* JADX INFO: renamed from: t */
        private C9731vf m46895t(final C6983a c6983a) {
            return C9731vf.m46939vf().m46945vf(c6983a.f28244a).m46940a(c6983a.f28250t).m46941dt(c6983a.f28248i).m46942t(c6983a.f28245dt).m46943vf(c6983a.f28249mj).m46944vf(new InterfaceC9719a() { // from class: com.byazt.rd.lg.i.2
                @Override // com.byazt.p623rd.InterfaceC9719a
                /* JADX INFO: renamed from: vf */
                public void mo46814vf(DialogInterface dialogInterface) {
                    C6983a.a aVar = c6983a.f28253y;
                    if (aVar != null) {
                        aVar.mo26744vf(dialogInterface);
                    }
                }

                @Override // com.byazt.p623rd.InterfaceC9719a
                /* JADX INFO: renamed from: a */
                public void mo46812a(DialogInterface dialogInterface) {
                    C6983a.a aVar = c6983a.f28253y;
                    if (aVar != null) {
                        try {
                            aVar.mo26742a(dialogInterface);
                        } catch (Exception e) {
                            C8826qa.m41139vf(e);
                        }
                    }
                }

                @Override // com.byazt.p623rd.InterfaceC9719a
                /* JADX INFO: renamed from: t */
                public void mo46813t(DialogInterface dialogInterface) {
                    C6983a.a aVar = c6983a.f28253y;
                    if (aVar != null) {
                        aVar.mo26743t(dialogInterface);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.byazt.rd.lg$a */
    @InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 1303})
    public static class a implements InterfaceC10573mj {
        @Override // com.byazt.p756ww.InterfaceC10573mj
        /* JADX INFO: renamed from: vf */
        public void mo46892vf(C6985t c6985t) {
            m46890vf(c6985t, true);
        }

        @Override // com.byazt.p756ww.InterfaceC10573mj
        /* JADX INFO: renamed from: a */
        public void mo46891a(C6985t c6985t) {
            m46890vf(c6985t, false);
            m46889t(c6985t);
        }

        /* JADX INFO: renamed from: t */
        private void m46889t(C6985t c6985t) {
            if (c6985t == null) {
                return;
            }
            Object objM26775l = c6985t.m26775l();
            C9733y c9733yM46947a = C9733y.m46946vf().m46953vf(c6985t.m26768a()).m46948a(c6985t.m26781y()).m46954vf(objM26775l instanceof JSONObject ? (JSONObject) objM26775l : null).m46947a(c6985t.m26778t());
            boolean z = "download_notification".equals(c6985t.m26768a()) || "landing_h5_download_ad_button".equals(c6985t.m26768a());
            if (C9727lg.m46861mj() != null) {
                C9727lg.m46861mj().mo46824vf(c9733yM46947a, z);
            }
        }

        /* JADX INFO: renamed from: vf */
        private void m46890vf(C6985t c6985t, boolean z) {
            InterfaceC9728mj interfaceC9728mjMo46815a;
            if (C9727lg.m46861mj() == null || (interfaceC9728mjMo46815a = C9727lg.m46861mj().mo46815a()) == null || c6985t == null) {
                return;
            }
            if (interfaceC9728mjMo46815a.m46902vf() && C9727lg.m46861mj().mo46831vf(c6985t.toString())) {
                return;
            }
            if (z) {
                C9727lg.m46854a(c6985t);
            } else {
                C9727lg.m46854a(c6985t);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static JSONObject m46854a(C6985t c6985t) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("category", c6985t.m26779vf());
            jSONObject.put("tag", c6985t.m26768a());
            jSONObject.put("label", c6985t.m26778t());
            jSONObject.put("isAd", c6985t.m26769dt());
            jSONObject.put("adId", c6985t.m26773i());
            jSONObject.put("logExtra", c6985t.m26780w());
            jSONObject.put("extValue", c6985t.m26777mj());
            jSONObject.put("extJson", c6985t.m26781y());
            jSONObject.put("paramsJson", c6985t.m26771g());
            jSONObject.put("eventSource", c6985t.m26782z());
            jSONObject.put("extraObject", c6985t.m26775l());
            jSONObject.put("clickTrackUrl", (Object) c6985t.m26770fo());
            jSONObject.put("isV3", c6985t.m26774ju());
            jSONObject.put("V3EventName", c6985t.m26772h());
            jSONObject.put("V3EventParams", c6985t.m26776lg());
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m46875vf(Activity activity, final C11076vf c11076vf) {
        return C10587vf.m51665vf().m51673vf(activity, false, new C10587vf.vf() { // from class: com.byazt.rd.lg.3
            @Override // com.byazt.p757wx.C10587vf.vf
            /* JADX INFO: renamed from: vf */
            public void mo46883vf() {
                C11076vf c11076vf2 = c11076vf;
                if (c11076vf2 != null) {
                    c11076vf2.m54027vf();
                }
            }
        });
    }
}
