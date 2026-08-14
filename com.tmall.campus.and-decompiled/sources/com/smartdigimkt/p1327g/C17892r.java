package com.smartdigimkt.p1327g;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1345j.AbstractC18089c;
import com.smartdigimkt.p1379o3.InterfaceC18412b;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.File;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.g.r */
/* JADX INFO: loaded from: classes6.dex */
public final class C17892r {

    /* JADX INFO: renamed from: A */
    public long f66131A;

    /* JADX INFO: renamed from: B */
    public long f66132B;

    /* JADX INFO: renamed from: C */
    public int f66133C;

    /* JADX INFO: renamed from: F */
    public String f66136F;

    /* JADX INFO: renamed from: G */
    public int f66137G;

    /* JADX INFO: renamed from: a */
    public String f66138a;

    /* JADX INFO: renamed from: b */
    public String f66139b;

    /* JADX INFO: renamed from: c */
    public String f66140c;

    /* JADX INFO: renamed from: d */
    public Bitmap f66141d;

    /* JADX INFO: renamed from: e */
    public String f66142e;

    /* JADX INFO: renamed from: f */
    public String f66143f;

    /* JADX INFO: renamed from: g */
    public long f66144g;

    /* JADX INFO: renamed from: h */
    public long f66145h;

    /* JADX INFO: renamed from: i */
    public long f66146i;

    /* JADX INFO: renamed from: j */
    public AbstractC18074c f66147j;

    /* JADX INFO: renamed from: k */
    public C18016a f66148k;

    /* JADX INFO: renamed from: l */
    public String f66149l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18412b f66150m;

    /* JADX INFO: renamed from: n */
    public String f66151n;

    /* JADX INFO: renamed from: o */
    public String f66152o;

    /* JADX INFO: renamed from: q */
    public int f66154q;

    /* JADX INFO: renamed from: r */
    public int f66155r;

    /* JADX INFO: renamed from: t */
    public String f66157t;

    /* JADX INFO: renamed from: u */
    public String f66158u;

    /* JADX INFO: renamed from: v */
    public String f66159v;

    /* JADX INFO: renamed from: w */
    public String f66160w;

    /* JADX INFO: renamed from: y */
    public int f66162y;

    /* JADX INFO: renamed from: z */
    public boolean f66163z;

    /* JADX INFO: renamed from: p */
    public boolean f66153p = false;

    /* JADX INFO: renamed from: s */
    public volatile EnumC17875c f66156s = EnumC17875c.IDLE;

    /* JADX INFO: renamed from: x */
    public int f66161x = 2;

    /* JADX INFO: renamed from: D */
    public int f66134D = 4;

    /* JADX INFO: renamed from: E */
    public String f66135E = "";

    /* JADX INFO: renamed from: a */
    public final String m76856a() {
        if (!TextUtils.isEmpty(this.f66160w)) {
            return this.f66160w;
        }
        String strM77178a = AbstractC18089c.m77178a(this.f66152o);
        this.f66160w = strM77178a;
        return strM77178a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m76858b() {
        if (this.f66163z) {
            return true;
        }
        if (TextUtils.isEmpty(m76856a())) {
            return false;
        }
        try {
            return new File(AbstractC18089c.m77177a(1, this.f66160w)).exists();
        } catch (Throwable th) {
            th.getMessage();
            return false;
        }
    }

    public final String toString() {
        return "ApkRequest{requestId='" + this.f66138a + "', url='" + this.f66139b + "', title='" + this.f66140c + "', icon=" + this.f66141d + ", pkgName='" + this.f66142e + "', offerId='" + this.f66143f + "', progress=" + this.f66144g + ", apkSize=" + this.f66145h + ", downloadTime=" + this.f66146i + ", baseAdContent=" + this.f66147j + ", deeplinkUrl='" + this.f66149l + "', deeplinkClickAction=" + this.f66150m + ", clickId='" + this.f66151n + "', uniqueID='" + this.f66152o + "', useWebViewUa=" + this.f66153p + ", notificationType=" + this.f66154q + ", downloadType=" + this.f66155r + ", status=" + this.f66156s + ", apkFilePath='" + this.f66160w + "', partCount=" + this.f66161x + ", enablePartDownload=" + this.f66163z + ", downloadStartTimeStamp=" + this.f66131A + ", downloadFinishTimeStamp=" + this.f66132B + ", placementId=" + this.f66157t + ", adSourceId=" + this.f66158u + ", networkFirmId=" + this.f66159v + ", installScene=" + this.f66162y + ", downloadingScene=" + this.f66133C + ", recoverDownloadScene=" + this.f66134D + ", downloadFailedSceneList=" + this.f66135E + ", actionOfferDownloadTk=" + this.f66136F + ", isUploadInstalledAgentEvent=" + this.f66137G + DinamicTokenizer.TokenRBR;
    }

    /* JADX INFO: renamed from: a */
    public final void m76857a(int i) {
        String strValueOf = String.valueOf(i);
        if (TextUtils.isEmpty(this.f66135E)) {
            this.f66135E = strValueOf;
            return;
        }
        try {
            if (this.f66135E.endsWith(strValueOf)) {
                return;
            }
            if (this.f66135E.contains(strValueOf + SymbolExpUtil.SYMBOL_COMMA)) {
                this.f66135E = this.f66135E.replace(strValueOf + SymbolExpUtil.SYMBOL_COMMA, "");
            }
        } catch (Throwable unused) {
        }
        this.f66135E += SymbolExpUtil.SYMBOL_COMMA + i;
    }
}
