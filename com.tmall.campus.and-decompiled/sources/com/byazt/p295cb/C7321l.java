package com.byazt.p295cb;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.p259aj.C6986vf;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p460jh.C8522a;
import com.byazt.p460jh.C8523vf;
import com.byazt.p513m.BaseException;
import com.byazt.p549nr.BaseConstants;
import com.byazt.p566ol.InterfaceC9312vf;
import com.byazt.p620r.C9693dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p669t.InterfaceC10083g;
import com.byazt.p669t.InterfaceC10090t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10560a;
import com.byazt.p756ww.InterfaceC10561c;
import com.byazt.p756ww.InterfaceC10562cp;
import com.byazt.p756ww.InterfaceC10563cz;
import com.byazt.p756ww.InterfaceC10564dt;
import com.byazt.p756ww.InterfaceC10565fo;
import com.byazt.p756ww.InterfaceC10566g;
import com.byazt.p756ww.InterfaceC10567h;
import com.byazt.p756ww.InterfaceC10568i;
import com.byazt.p756ww.InterfaceC10569jq;
import com.byazt.p756ww.InterfaceC10570ju;
import com.byazt.p756ww.InterfaceC10571l;
import com.byazt.p756ww.InterfaceC10572lg;
import com.byazt.p756ww.InterfaceC10573mj;
import com.byazt.p756ww.InterfaceC10575qa;
import com.byazt.p756ww.InterfaceC10576t;
import com.byazt.p756ww.InterfaceC10580y;
import com.byazt.p756ww.InterfaceC10581z;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cb.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7321l {

    /* JADX INFO: renamed from: a */
    public static Context f30876a;

    /* JADX INFO: renamed from: c */
    public static InterfaceC9312vf f30877c;

    /* JADX INFO: renamed from: cp */
    public static InterfaceC10561c f30878cp;

    /* JADX INFO: renamed from: cz */
    public static InterfaceC10572lg f30879cz;

    /* JADX INFO: renamed from: dt */
    public static InterfaceC10576t f30880dt;

    /* JADX INFO: renamed from: fo */
    public static InterfaceC10560a f30881fo;

    /* JADX INFO: renamed from: g */
    public static C6986vf f30882g;

    /* JADX INFO: renamed from: h */
    public static InterfaceC10575qa f30883h;

    /* JADX INFO: renamed from: i */
    public static InterfaceC10570ju f30884i;

    /* JADX INFO: renamed from: jq */
    public static InterfaceC10567h f30885jq;

    /* JADX INFO: renamed from: ju */
    public static InterfaceC10568i f30886ju;

    /* JADX INFO: renamed from: l */
    public static InterfaceC10564dt f30887l;

    /* JADX INFO: renamed from: lg */
    public static InterfaceC10571l f30888lg;

    /* JADX INFO: renamed from: mj */
    public static InterfaceC10566g f30889mj;

    /* JADX INFO: renamed from: ot */
    public static InterfaceC10569jq f30890ot;

    /* JADX INFO: renamed from: p */
    public static InterfaceC10565fo f30891p;

    /* JADX INFO: renamed from: qa */
    public static InterfaceC10562cp f30892qa;

    /* JADX INFO: renamed from: t */
    public static InterfaceC10573mj f30893t;

    /* JADX INFO: renamed from: tn */
    public static InterfaceC10563cz f30894tn;

    /* JADX INFO: renamed from: vf */
    public static final JSONObject f30895vf = new JSONObject();

    /* JADX INFO: renamed from: w */
    public static InterfaceC10580y f30896w;

    /* JADX INFO: renamed from: y */
    public static InterfaceC10581z f30897y;

    /* JADX INFO: renamed from: z */
    public static InterfaceC10083g f30898z;

    /* JADX INFO: renamed from: vf */
    public static void m30815vf(Context context) {
        if (context == null || context.getApplicationContext() == null) {
            throw new IllegalArgumentException("Context is null");
        }
        f30876a = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public static void m30794a(Context context) {
        if (f30876a != null || context == null || context.getApplicationContext() == null) {
            return;
        }
        f30876a = context.getApplicationContext();
    }

    public static Context getContext() {
        Context context = f30876a;
        if (context != null) {
            return context;
        }
        throw new IllegalArgumentException("Context is null");
    }

    /* JADX INFO: renamed from: vf */
    public static void m30825vf(@NonNull InterfaceC10573mj interfaceC10573mj) {
        f30893t = interfaceC10573mj;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30826vf(@NonNull InterfaceC10576t interfaceC10576t) {
        f30880dt = interfaceC10576t;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30824vf(@NonNull InterfaceC10570ju interfaceC10570ju) {
        f30884i = interfaceC10570ju;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30827vf(@NonNull InterfaceC10580y interfaceC10580y) {
        f30896w = interfaceC10580y;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30822vf(@NonNull InterfaceC10566g interfaceC10566g) {
        f30889mj = interfaceC10566g;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30828vf(@NonNull InterfaceC10581z interfaceC10581z) {
        f30897y = interfaceC10581z;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30816vf(@NonNull C6986vf c6986vf) {
        f30882g = c6986vf;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30819vf(@NonNull InterfaceC10560a interfaceC10560a) {
        f30881fo = interfaceC10560a;
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC10573mj m30814vf() {
        return f30893t;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static InterfaceC10576t m30793a() {
        if (f30880dt == null) {
            f30880dt = new InterfaceC10576t() { // from class: com.byazt.cb.l.1
                @Override // com.byazt.p756ww.InterfaceC10576t
                /* JADX INFO: renamed from: vf */
                public void mo30833vf(@Nullable Context context, @NonNull DownloadModel downloadModel, @Nullable DownloadController downloadController, @Nullable DownloadEventConfig downloadEventConfig, String str, @NonNull String str2) {
                }
            };
        }
        return f30880dt;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public static InterfaceC10570ju m30812t() {
        if (f30884i == null) {
            f30884i = new C8523vf();
        }
        return f30884i;
    }

    /* JADX INFO: renamed from: dt */
    public static InterfaceC10580y m30798dt() {
        return f30896w;
    }

    @NonNull
    /* JADX INFO: renamed from: i */
    public static InterfaceC10566g m30803i() {
        if (f30889mj == null) {
            f30889mj = new C8522a();
        }
        return f30889mj;
    }

    /* JADX INFO: renamed from: w */
    public static InterfaceC10083g m30830w() {
        if (f30898z == null) {
            f30898z = new InterfaceC10083g() { // from class: com.byazt.cb.l.2
                @Override // com.byazt.p669t.InterfaceC10083g
                /* JADX INFO: renamed from: vf */
                public void mo30834vf(DownloadInfo downloadInfo, BaseException baseException, int i) {
                }
            };
        }
        return f30898z;
    }

    /* JADX INFO: renamed from: mj */
    public static InterfaceC10575qa m30808mj() {
        return f30883h;
    }

    @NonNull
    /* JADX INFO: renamed from: y */
    public static InterfaceC10563cz m30831y() {
        if (f30894tn == null) {
            f30894tn = new InterfaceC10563cz() { // from class: com.byazt.cb.l.3
            };
        }
        return f30894tn;
    }

    @NonNull
    /* JADX INFO: renamed from: g */
    public static JSONObject m30801g() {
        InterfaceC10581z interfaceC10581z = f30897y;
        if (interfaceC10581z == null || interfaceC10581z.mo46886vf() == null) {
            return f30895vf;
        }
        return f30897y.mo46886vf();
    }

    @NonNull
    /* JADX INFO: renamed from: fo */
    public static C6986vf m30800fo() {
        if (f30882g == null) {
            f30882g = new C6986vf.vf().m26822vf();
        }
        return f30882g;
    }

    /* JADX INFO: renamed from: z */
    public static InterfaceC10567h m30832z() {
        return f30885jq;
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public static InterfaceC10560a m30806l() {
        return f30881fo;
    }

    @Nullable
    /* JADX INFO: renamed from: ju */
    public static InterfaceC10572lg m30805ju() {
        return f30879cz;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30829vf(String str) {
        C9693dt.m46296z().m46328vf(str);
    }

    /* JADX INFO: renamed from: vf */
    public static void m30818vf(InterfaceC10090t interfaceC10090t) {
        C9693dt.m46296z().m46325vf(interfaceC10090t);
    }

    /* JADX INFO: renamed from: h */
    public static String m30802h() {
        return "1.7.0";
    }

    /* JADX INFO: renamed from: lg */
    public static InterfaceC10564dt m30807lg() {
        return f30887l;
    }

    /* JADX INFO: renamed from: qa */
    public static InterfaceC10568i m30811qa() {
        return f30886ju;
    }

    /* JADX INFO: renamed from: cz */
    public static InterfaceC10571l m30797cz() {
        return f30888lg;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30823vf(InterfaceC10569jq interfaceC10569jq) {
        f30890ot = interfaceC10569jq;
    }

    @NonNull
    /* JADX INFO: renamed from: jq */
    public static InterfaceC10569jq m30804jq() {
        return f30890ot;
    }

    /* JADX INFO: renamed from: tn */
    public static InterfaceC10562cp m30813tn() {
        return f30892qa;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30817vf(InterfaceC9312vf interfaceC9312vf) {
        f30877c = interfaceC9312vf;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public static InterfaceC9312vf m30795c() {
        if (f30877c == null) {
            f30877c = new InterfaceC9312vf() { // from class: com.byazt.cb.l.4
                @Override // com.byazt.p566ol.InterfaceC9312vf
                /* JADX INFO: renamed from: vf */
                public void mo30835vf(Throwable th, String str) {
                }
            };
        }
        return f30877c;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30820vf(InterfaceC10561c interfaceC10561c) {
        f30878cp = interfaceC10561c;
    }

    @NonNull
    /* JADX INFO: renamed from: ot */
    public static InterfaceC10561c m30809ot() {
        if (f30878cp == null) {
            f30878cp = new InterfaceC10561c() { // from class: com.byazt.cb.l.5
                @Override // com.byazt.p756ww.InterfaceC10561c
                /* JADX INFO: renamed from: vf */
                public void mo30836vf(@Nullable Context context, @NonNull DownloadModel downloadModel, @Nullable DownloadController downloadController, @Nullable DownloadEventConfig downloadEventConfig, String str, int i) {
                }
            };
        }
        return f30878cp;
    }

    /* JADX INFO: renamed from: vf */
    public static void m30821vf(InterfaceC10565fo interfaceC10565fo) {
        f30891p = interfaceC10565fo;
    }

    /* JADX INFO: renamed from: cp */
    public static InterfaceC10565fo m30796cp() {
        return f30891p;
    }

    /* JADX INFO: renamed from: p */
    public static String m30810p() {
        try {
            int i = getContext().getApplicationInfo().targetSdkVersion;
            if (Build.VERSION.SDK_INT >= 29 && ((i == 29 && !Environment.isExternalStorageLegacy()) || i > 29)) {
                return getContext().getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS).getAbsolutePath();
            }
            return Environment.getExternalStorageDirectory().getPath() + File.separator + m30801g().optString("default_save_dir_name", BaseConstants.DOWNLOAD_DIR);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static boolean m30799e() {
        return (f30893t == null || f30896w == null || f30897y == null || f30881fo == null || f30890ot == null) ? false : true;
    }
}
