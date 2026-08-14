package com.byazt.p757wx;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import com.byazt.p259aj.C6983a;
import com.byazt.p295cb.C7321l;
import com.byazt.p390gk.C7985t;
import com.byazt.p432ie.C8271fo;
import com.byazt.p439il.AdBaseConstants;
import com.byazt.p493kx.C8758vf;
import com.byazt.p493kx.C8759w;
import com.byazt.p498ld.C8782a;
import com.byazt.p505ln.C8826qa;
import com.byazt.p526mq.C8962vf;
import com.byazt.p532mx.Downloader;
import com.byazt.p533my.C9031ju;
import com.byazt.p533my.C9038z;
import com.byazt.p620r.C9693dt;
import com.byazt.p645s.DownloadInfo;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.InterfaceC10570ju;
import com.p1449ss.android.downloadlib.activity.TTDelegateActivity;
import java.io.File;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wx.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 707, 16})
public class C10587vf {

    /* JADX INFO: renamed from: a */
    public static C10587vf f48178a = null;

    /* JADX INFO: renamed from: vf */
    public static final String f48179vf = "vf";

    /* JADX INFO: renamed from: dt */
    public boolean f48180dt = false;

    /* JADX INFO: renamed from: i */
    public String f48181i;

    /* JADX INFO: renamed from: t */
    @NonNull
    public CopyOnWriteArrayList<C8758vf> f48182t;

    /* JADX INFO: renamed from: w */
    public C10583a f48183w;

    /* JADX INFO: renamed from: com.byazt.wx.vf$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo46883vf();
    }

    private C10587vf() {
        C10583a c10583a = new C10583a();
        this.f48183w = c10583a;
        this.f48182t = c10583a.m51647vf("sp_ad_install_back_dialog", "key_uninstalled_list");
    }

    /* JADX INFO: renamed from: vf */
    public static C10587vf m51665vf() {
        if (f48178a == null) {
            f48178a = new C10587vf();
        }
        return f48178a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004f A[Catch: Exception -> 0x0014, TryCatch #0 {Exception -> 0x0014, blocks: (B:4:0x000b, B:10:0x0019, B:15:0x0024, B:17:0x002c, B:20:0x004f, B:22:0x005f, B:23:0x0069, B:25:0x006f, B:27:0x0077, B:29:0x0083, B:31:0x008b, B:33:0x009a, B:36:0x00c0, B:34:0x009e), top: B:40:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[Catch: Exception -> 0x0014, TryCatch #0 {Exception -> 0x0014, blocks: (B:4:0x000b, B:10:0x0019, B:15:0x0024, B:17:0x002c, B:20:0x004f, B:22:0x005f, B:23:0x0069, B:25:0x006f, B:27:0x0077, B:29:0x0083, B:31:0x008b, B:33:0x009a, B:36:0x00c0, B:34:0x009e), top: B:40:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf A[SYNTHETIC] */
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean m51667vf(Activity activity, DownloadInfo downloadInfo, boolean z, vf vfVar) {
        boolean z2;
        ListIterator<C8758vf> listIterator;
        if (downloadInfo == null) {
            try {
                if (this.f48182t.isEmpty()) {
                    return false;
                }
                if (activity != null && !activity.isFinishing()) {
                    z2 = true;
                    if (downloadInfo == null && this.f48182t.isEmpty()) {
                        m51671vf(activity, new C8758vf(downloadInfo.getId(), 0L, 0L, downloadInfo.getPackageName(), downloadInfo.getTitle(), null, downloadInfo.getTargetFilePath()), z, vfVar);
                        return true;
                    }
                    long jLastModified = downloadInfo == null ? new File(downloadInfo.getTargetFilePath()).lastModified() : 0L;
                    CopyOnWriteArrayList<C8758vf> copyOnWriteArrayList = this.f48182t;
                    listIterator = copyOnWriteArrayList.listIterator(copyOnWriteArrayList.size());
                    while (true) {
                        if (listIterator.hasPrevious()) {
                            z2 = false;
                            break;
                        }
                        C8758vf c8758vfPrevious = listIterator.previous();
                        if (c8758vfPrevious != null && !C9031ju.m42398i(C7321l.getContext(), c8758vfPrevious.f38867dt) && C9031ju.m42424vf(c8758vfPrevious.f38869mj)) {
                            if (new File(c8758vfPrevious.f38869mj).lastModified() >= jLastModified) {
                                m51671vf(activity, c8758vfPrevious, z, vfVar);
                            } else {
                                m51671vf(activity, new C8758vf(downloadInfo.getId(), 0L, 0L, downloadInfo.getPackageName(), downloadInfo.getTitle(), null, downloadInfo.getTargetFilePath()), z, vfVar);
                            }
                        }
                    }
                    C9038z.m42501vf(f48179vf, "tryShowInstallDialog isShow:".concat(String.valueOf(z2)), null);
                    return z2;
                }
            } catch (Exception e) {
                C8826qa.m41139vf(e);
            }
        } else if (activity != null) {
            z2 = true;
            if (downloadInfo == null) {
            }
            if (downloadInfo == null) {
            }
            CopyOnWriteArrayList<C8758vf> copyOnWriteArrayList2 = this.f48182t;
            listIterator = copyOnWriteArrayList2.listIterator(copyOnWriteArrayList2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                }
            }
            C9038z.m42501vf(f48179vf, "tryShowInstallDialog isShow:".concat(String.valueOf(z2)), null);
            return z2;
        }
        return false;
    }

    @MainThread
    /* JADX INFO: renamed from: vf */
    public boolean m51673vf(Activity activity, boolean z, vf vfVar) {
        if (C7321l.m30801g().optInt("disable_install_app_dialog") == 1 || this.f48180dt) {
            return false;
        }
        return m51667vf(activity, m51669vf(activity), z, vfVar);
    }

    /* JADX INFO: renamed from: vf */
    public void m51671vf(Context context, C8758vf c8758vf, boolean z, vf vfVar) {
        this.f48182t.clear();
        m51666vf(context, c8758vf, vfVar, z);
        this.f48180dt = true;
        C8271fo.m37735vf(context).m37743t();
        this.f48183w.m51646a("sp_ad_install_back_dialog", "key_uninstalled_list");
        C9038z.m42501vf(f48179vf, "tryShowInstallDialog isShow:true", null);
    }

    /* JADX INFO: renamed from: vf */
    public DownloadInfo m51669vf(Context context) {
        long jM37738a;
        List<DownloadInfo> successedDownloadInfosWithMimeType;
        DownloadInfo downloadInfo = null;
        try {
            jM37738a = C8271fo.m37735vf(context).m37738a();
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (C7321l.m30801g().optInt("enable_miniapp_dialog", 0) != 0 && (successedDownloadInfosWithMimeType = Downloader.getInstance(context).getSuccessedDownloadInfosWithMimeType(AdBaseConstants.MIME_APK)) != null && !successedDownloadInfosWithMimeType.isEmpty()) {
            long j = 0;
            for (DownloadInfo downloadInfo2 : successedDownloadInfosWithMimeType) {
                if (downloadInfo2 != null && !C9031ju.m42398i(context, downloadInfo2.getPackageName()) && C9031ju.m42424vf(downloadInfo2.getTargetFilePath())) {
                    long jLastModified = new File(downloadInfo2.getTargetFilePath()).lastModified();
                    if (jLastModified >= jM37738a && downloadInfo2.getExtra() != null) {
                        try {
                            if (new JSONObject(downloadInfo2.getExtra()).has("isMiniApp") && (j == 0 || jLastModified > j)) {
                                downloadInfo = downloadInfo2;
                                j = jLastModified;
                            }
                        } catch (Exception e2) {
                            C8826qa.m41139vf(e2);
                        }
                    }
                }
            }
            return downloadInfo;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m51670vf(long j, long j2, long j3, String str, String str2, String str3, String str4) {
        for (int i = 0; i < this.f48182t.size(); i++) {
            C8758vf c8758vf = this.f48182t.get(i);
            if (c8758vf != null && c8758vf.f38866a == j2) {
                this.f48182t.set(i, new C8758vf(j, j2, j3, str, str2, str3, str4));
                this.f48183w.m51648vf("sp_ad_install_back_dialog", "key_uninstalled_list", this.f48182t);
                return;
            }
        }
        this.f48182t.add(new C8758vf(j, j2, j3, str, str2, str3, str4));
        this.f48183w.m51648vf("sp_ad_install_back_dialog", "key_uninstalled_list", this.f48182t);
    }

    /* JADX INFO: renamed from: vf */
    private void m51666vf(final Context context, final C8758vf c8758vf, final vf vfVar, boolean z) {
        final C8782a c8782aM40714dt = C8759w.m40707vf().m40714dt(c8758vf.f38866a);
        if (c8782aM40714dt == null) {
            C7985t.m35686vf().m35690vf("showBackInstallDialog nativeModel null");
            return;
        }
        InterfaceC10570ju interfaceC10570juM30812t = C7321l.m30812t();
        C6983a.vf vfVarM26759vf = new C6983a.vf(context).m26759vf(z ? "应用安装确认" : "退出确认");
        Object[] objArr = new Object[1];
        objArr[0] = TextUtils.isEmpty(c8758vf.f38868i) ? "刚刚下载的应用" : c8758vf.f38868i;
        interfaceC10570juM30812t.mo39043a(vfVarM26759vf.m26753a(String.format("%1$s下载完成，是否立即安装？", objArr)).m26755t("立即安装").m26754dt(z ? "暂不安装" : String.format("退出%1$s", context.getResources().getString(context.getApplicationContext().getApplicationInfo().labelRes))).m26760vf(false).m26757vf(C9031ju.m42409vf(context, c8758vf.f38869mj)).m26758vf(new C6983a.a() { // from class: com.byazt.wx.vf.1
            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: vf */
            public void mo26744vf(DialogInterface dialogInterface) {
                C8962vf.m41961vf().m41968a("backdialog_install", c8782aM40714dt);
                C9693dt.m46295vf(context, (int) c8758vf.f38871vf);
                dialogInterface.dismiss();
            }

            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: a */
            public void mo26742a(DialogInterface dialogInterface) {
                C8962vf.m41961vf().m41968a("backdialog_exit", c8782aM40714dt);
                vf vfVar2 = vfVar;
                if (vfVar2 != null) {
                    vfVar2.mo46883vf();
                }
                C10587vf.this.m51668a("");
                dialogInterface.dismiss();
            }

            @Override // com.byazt.p259aj.C6983a.a
            /* JADX INFO: renamed from: t */
            public void mo26743t(DialogInterface dialogInterface) {
                C10587vf.this.m51668a("");
            }
        }).m26756vf(1).m26761vf());
        C8962vf.m41961vf().m41968a("backdialog_show", c8782aM40714dt);
        this.f48181i = c8758vf.f38867dt;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m51674vf(String str) {
        return TextUtils.equals(this.f48181i, str);
    }

    /* JADX INFO: renamed from: a */
    public void m51668a(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f48181i = "";
        } else if (TextUtils.equals(this.f48181i, str)) {
            this.f48181i = "";
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m51672vf(C8782a c8782a) {
        if (C7321l.m30801g().optInt("enable_open_app_dialog", 0) == 1 && !c8782a.m40784au() && c8782a.mo40676cz() && Build.VERSION.SDK_INT < 34) {
            c8782a.m40879z(true);
            TTDelegateActivity.m78431vf(c8782a);
        }
    }
}
