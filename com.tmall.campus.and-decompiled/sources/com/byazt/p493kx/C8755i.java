package com.byazt.p493kx;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.alibaba.fastjson.asm.Opcodes;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p359ez.AdDownloadController;
import com.byazt.p359ez.AdDownloadEventConfig;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p498ld.C8782a;
import com.byazt.p498ld.InterfaceC8783vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kx.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, Opcodes.IAND, 73})
public class C8755i implements InterfaceC8783vf {

    /* JADX INFO: renamed from: a */
    public DownloadModel f38849a;

    /* JADX INFO: renamed from: dt */
    public DownloadController f38850dt;

    /* JADX INFO: renamed from: i */
    public C8782a f38851i;

    /* JADX INFO: renamed from: t */
    public DownloadEventConfig f38852t;

    /* JADX INFO: renamed from: vf */
    public long f38853vf;

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: tn */
    public int mo40693tn() {
        return 0;
    }

    public C8755i() {
    }

    public C8755i(long j, @NonNull DownloadModel downloadModel, @NonNull DownloadEventConfig downloadEventConfig, @NonNull DownloadController downloadController) {
        this.f38853vf = j;
        this.f38849a = downloadModel;
        this.f38852t = downloadEventConfig;
        this.f38850dt = downloadController;
    }

    /* JADX INFO: renamed from: e */
    public boolean m40678e() {
        DownloadModel downloadModel;
        if (this.f38853vf == 0 || (downloadModel = this.f38849a) == null || this.f38852t == null || this.f38850dt == null) {
            return true;
        }
        return downloadModel.isAd() && this.f38853vf <= 0;
    }

    /* JADX INFO: renamed from: pw */
    public boolean m40690pw() {
        if (m40678e()) {
            return false;
        }
        if (this.f38849a.isAd()) {
            DownloadModel downloadModel = this.f38849a;
            return (downloadModel instanceof AdDownloadModel) && !TextUtils.isEmpty(downloadModel.getLogExtra()) && (this.f38852t instanceof AdDownloadEventConfig) && (this.f38850dt instanceof AdDownloadController);
        }
        return this.f38849a instanceof AdDownloadModel;
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: vf */
    public String mo40694vf() {
        return this.f38849a.getDownloadUrl();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: a */
    public long mo40673a() {
        return this.f38849a.getId();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: t */
    public boolean mo40692t() {
        return this.f38849a.isAd();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: dt */
    public String mo40677dt() {
        return this.f38849a.getLogExtra();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: i */
    public String mo40682i() {
        return this.f38849a.getPackageName();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: w */
    public String mo40695w() {
        if (this.f38849a.getDeepLink() != null) {
            return this.f38849a.getDeepLink().getOpenUrl();
        }
        return null;
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: mj */
    public JSONObject mo40687mj() {
        return this.f38849a.getExtra();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: y */
    public int mo40696y() {
        if (this.f38850dt.getDownloadMode() == 2) {
            return 2;
        }
        return this.f38849a.getFunnelType();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: l */
    public long mo40685l() {
        return this.f38849a.getExtraValue();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: h */
    public List<String> mo40681h() {
        return this.f38849a.getClickTrackUrl();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: g */
    public String mo40680g() {
        return this.f38852t.getRefer();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: fo */
    public String mo40679fo() {
        return this.f38852t.getClickButtonTag();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: z */
    public JSONObject mo40697z() {
        return this.f38852t.getParamsJson();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: ju */
    public boolean mo40684ju() {
        return this.f38852t.isEnableV3Event();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: lg */
    public Object mo40686lg() {
        return this.f38852t.getExtraEventObject();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: qa */
    public JSONObject mo40691qa() {
        return this.f38852t.getExtraJson();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: cz */
    public boolean mo40676cz() {
        return this.f38850dt.enableNewActivity();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: jq */
    public JSONObject mo40683jq() {
        return this.f38849a.getDownloadSettings();
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: ot */
    public DownloadModel mo40688ot() {
        return this.f38849a;
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: cp */
    public DownloadEventConfig mo40675cp() {
        return this.f38852t;
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: p */
    public DownloadController mo40689p() {
        return this.f38850dt;
    }

    @Override // com.byazt.p498ld.InterfaceC8783vf
    /* JADX INFO: renamed from: c */
    public int mo40674c() {
        return this.f38852t.getDownloadScene();
    }
}
