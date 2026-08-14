package com.p1574uc.webview.internal.setup.component;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.base.GlobalSettings;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.cyclone.BSError;
import com.p1574uc.webview.base.cyclone.BSPatch;
import com.p1574uc.webview.base.cyclone.BSPatchResult;
import com.p1574uc.webview.base.p1576io.C23700d;
import com.p1574uc.webview.export.extension.ICoreVersion;
import com.p1574uc.webview.internal.setup.component.C23774d;
import com.p1574uc.webview.internal.setup.component.C23779i;
import com.p1574uc.webview.internal.setup.component.InterfaceC23777g;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: renamed from: com.uc.webview.internal.setup.component.w */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
class C23793w {

    /* JADX INFO: renamed from: g */
    static final /* synthetic */ boolean f74567g = true;

    /* JADX INFO: renamed from: a */
    final String f74568a;

    /* JADX INFO: renamed from: b */
    final C23779i f74569b;

    /* JADX INFO: renamed from: c */
    final C23784n f74570c;

    /* JADX INFO: renamed from: d */
    final String f74571d;

    /* JADX INFO: renamed from: e */
    int f74572e;

    /* JADX INFO: renamed from: f */
    boolean f74573f;

    /* JADX INFO: renamed from: h */
    private final String f74574h;

    /* JADX INFO: renamed from: i */
    private C23774d.i f74575i;

    private C23793w(String str, C23779i c23779i, C23784n c23784n, String str2, String str3) {
        this.f74568a = str;
        this.f74569b = c23779i;
        this.f74570c = c23784n;
        this.f74571d = str2;
        this.f74574h = str3;
        m82037a(c23779i.f74449b[0], (C23784n) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m82037a(C23784n c23784n, C23784n c23784n2) {
        int i = c23784n.f74509a.f74528b;
        if (i == 100) {
            this.f74572e = 0;
            return;
        }
        if (i != 99) {
            if (c23784n2 == null) {
                this.f74572e = 1;
                return;
            } else {
                this.f74572e = 2;
                return;
            }
        }
        if (c23784n2 == null) {
            this.f74572e = 3;
        } else {
            this.f74572e = 4;
        }
    }

    public String toString() {
        return "{" + this.f74569b.f74450c + ", " + this.f74570c + C3781i.f5608d;
    }

    /* JADX INFO: renamed from: a */
    public final Collection<C23784n> m82036a() {
        ArrayList arrayList = new ArrayList();
        for (C23784n c23784n : this.f74569b.f74449b) {
            if (c23784n.f74509a.f74528b != 100 && c23784n.f74512d != null) {
                arrayList.add(c23784n);
            }
        }
        C23784n c23784n2 = this.f74570c;
        if (c23784n2.f74512d != null) {
            arrayList.add(c23784n2);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public final C23784n m82035a(String str) {
        C23784n c23784n;
        C23779i c23779i = this.f74569b;
        if (c23779i.m81932a()) {
            c23784n = null;
        } else {
            C23784n[] c23784nArr = c23779i.f74449b;
            int length = c23784nArr.length;
            for (int i = 0; i < length; i++) {
                c23784n = c23784nArr[i];
                if (c23784n.f74509a.f74532f.equals(str)) {
                    break;
                }
            }
            c23784n = null;
        }
        if (c23784n == null) {
            return this.f74570c.f74509a.f74532f.equals(str) ? this.f74570c : null;
        }
        return c23784n;
    }

    /* JADX INFO: renamed from: b */
    public final int m82040b() {
        C23776f c23776f = this.f74570c.f74512d;
        if (c23776f == null) {
            return 0;
        }
        if (GlobalSettings.isAccessible(MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_TRAN_CONNECT_TIME, c23776f.f74440i)) {
            return -262;
        }
        if (!TextUtils.isEmpty(this.f74571d) && !this.f74570c.f74512d.f74441j.equals(this.f74571d)) {
            return -261;
        }
        C23779i c23779i = this.f74569b;
        C23784n c23784n = this.f74570c;
        C23784n c23784nM81931a = c23779i.m81931a(c23784n.f74512d.f74438g, true);
        if (c23784nM81931a == null) {
            if (c23779i.m81933a(c23784n, true)) {
                return 0;
            }
            c23784nM81931a = c23779i.m81931a(c23784n.f74512d.f74438g, false);
            if (c23784nM81931a == null && c23779i.m81933a(c23784n, false)) {
                return 0;
            }
        }
        if (c23784nM81931a != null) {
            C23779i.b bVar = c23779i.f74450c;
            bVar.f74455a = c23784nM81931a;
            bVar.f74456b = null;
            return 0;
        }
        for (C23784n c23784n2 : c23779i.f74448a) {
            if (c23784n2.f74512d == null) {
                return 0;
            }
        }
        return -260;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m82038a(InterfaceC23777g.a aVar) {
        int iM82040b = m82040b();
        if (iM82040b != 0) {
            aVar.mo81871a(iM82040b, new C23774d.l(this, iM82040b));
            if (iM82040b != -260 || this.f74569b.m81932a()) {
                this.f74570c.m82001b(this.f74568a);
            }
        }
        return iM82040b == 0;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m82041c() {
        C23779i.b bVar = this.f74569b.f74450c;
        C23784n c23784n = bVar.f74455a;
        if (c23784n == null || c23784n.f74512d == null) {
            return false;
        }
        C23784n c23784n2 = bVar.f74456b;
        return (c23784n2 == null || c23784n2.f74512d != null) && this.f74570c.f74512d != null;
    }

    /* JADX INFO: renamed from: d */
    private C23774d.i m82034d() {
        if (this.f74575i == null) {
            this.f74575i = new C23774d.i(this);
        }
        return this.f74575i;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0116  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m82039a(InterfaceC23777g.a aVar, InterfaceC23791u interfaceC23791u) {
        C23779i.a aVar2;
        int i;
        int iErrCode;
        int i2;
        File fileMo82031b = interfaceC23791u.mo82031b(this.f74570c.f74512d);
        C23779i.b bVar = this.f74569b.f74450c;
        if (bVar.f74456b == null) {
            aVar2 = new C23779i.a(bVar.f74455a.f74512d.f74434c.getAbsolutePath());
        } else {
            aVar2 = new C23779i.a(bVar.f74455a.f74512d.f74434c.getAbsolutePath(), bVar.f74456b.f74512d.f74434c.getAbsolutePath(), C23771a.m81854a(bVar.f74456b.f74512d));
        }
        String absolutePath = this.f74570c.f74512d.f74434c.getAbsolutePath();
        ICoreVersion iCoreVersionMo82028a = null;
        if (fileMo82031b.exists()) {
            C23700d.m81638a(this.f74568a, fileMo82031b, false, (ArrayList<File>) null);
        }
        aVar.mo81871a(BSError.BSDIFF_PATCH_OPEN_DIR_FAILED, m82034d());
        if (!this.f74573f) {
            BSPatchResult bSPatchResultPatch = BSPatch.patch(aVar2.f74452a, aVar2.f74453b, absolutePath, fileMo82031b.getAbsolutePath(), this.f74574h, aVar2.f74454c);
            m82034d().m81902a();
            i = bSPatchResultPatch.res;
            if (!bSPatchResultPatch.success()) {
                iErrCode = bSPatchResultPatch.f74077ec;
                i2 = iErrCode == -123 ? -270 : -271;
            } else if (!this.f74573f) {
                aVar.mo81871a(BSError.BSDIFF_PATCH_FILE_NOT_EXISTS, new C23774d.d(fileMo82031b.getName()));
                try {
                    C23776f c23776f = this.f74570c.f74512d;
                    iCoreVersionMo82028a = interfaceC23791u.mo82028a(c23776f.f74440i, c23776f.m81911a(), fileMo82031b.getAbsolutePath());
                    if (aVar2.f74454c != null) {
                        File file = new File(aVar2.f74454c);
                        if (file.exists()) {
                            C23771a.m81855a(file);
                            C23779i.b bVar2 = this.f74569b.f74450c;
                            String str = this.f74568a;
                            C23784n c23784n = bVar2.f74455a;
                            if (c23784n != null) {
                                c23784n.m82000a(str);
                            }
                            C23784n c23784n2 = bVar2.f74456b;
                            if (c23784n2 != null) {
                                c23784n2.m82000a(str);
                            }
                            aVar.mo81873b(BSError.BSDIFF_PATCH_FILE_DEC_FAILED);
                        } else {
                            aVar.mo81873b(BSError.BSDIFF_PATCH_UNZIP_FAILED);
                        }
                    }
                    iErrCode = 0;
                    i2 = -143;
                } catch (UCKnownException e) {
                    iErrCode = e.errCode();
                    i2 = -272;
                }
            }
            if (!this.f74573f) {
                aVar.mo81871a(-7, new C23774d.n(this, i, iErrCode, fileMo82031b));
                if (fileMo82031b.exists()) {
                    C23700d.m81637a(this.f74568a, fileMo82031b);
                }
                return false;
            }
            if (i2 == -143) {
                aVar.mo81871a(BSError.BSDIFF_PATCH_FILE_INVALID_CHECKSUM, m82034d());
                aVar.mo81917a(iCoreVersionMo82028a);
                this.f74570c.m82000a(this.f74568a);
                return true;
            }
            aVar.mo81871a(BSError.BSDIFF_PATCH_WORKDIR_NOT_PROVIDED, new C23774d.n(this, i, iErrCode, fileMo82031b));
            if (fileMo82031b.exists()) {
                C23700d.m81637a(this.f74568a, fileMo82031b);
            }
            aVar.mo81916a(i2, i, iErrCode);
            C23779i.b bVar3 = this.f74569b.f74450c;
            String str2 = this.f74568a;
            C23784n c23784n3 = bVar3.f74455a;
            if (c23784n3 != null) {
                c23784n3.m82001b(str2);
            }
            C23784n c23784n4 = bVar3.f74456b;
            if (c23784n4 != null) {
                c23784n4.m82001b(str2);
            }
            this.f74570c.m82001b(this.f74568a);
            return false;
        }
        i = -1;
        iErrCode = 0;
        i2 = -7;
        if (!this.f74573f) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static C23793w m82033a(String str, int i, String str2, String str3, InterfaceC23777g.a aVar) {
        return new C23793w(str, new C23779i(i, aVar), C23784n.m81996f(i), str2, str3);
    }
}
