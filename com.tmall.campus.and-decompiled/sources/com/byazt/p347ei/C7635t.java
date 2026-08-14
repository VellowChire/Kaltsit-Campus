package com.byazt.p347ei;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ei.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_FILE_SIZE, 15})
@Deprecated
public class C7635t implements DownloadController {
    @Override // com.byazt.p347ei.DownloadController
    public boolean enableAH() {
        return true;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean enableAM() {
        return true;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean enableNewActivity() {
        return true;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean enableShowComplianceDialog() {
        return true;
    }

    @Override // com.byazt.p347ei.DownloadController
    public int getDowloadChunkCount() {
        return 0;
    }

    @Override // com.byazt.p347ei.DownloadController
    public int getDownloadMode() {
        return 0;
    }

    @Override // com.byazt.p347ei.DownloadController
    public Object getExtraClickOperation() {
        return null;
    }

    @Override // com.byazt.p347ei.DownloadController
    public JSONObject getExtraJson() {
        return null;
    }

    @Override // com.byazt.p347ei.DownloadController
    public Object getExtraObject() {
        return null;
    }

    @Override // com.byazt.p347ei.DownloadController
    public int getInterceptFlag() {
        return 0;
    }

    @Override // com.byazt.p347ei.DownloadController
    public int getLinkMode() {
        return 0;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean isAddToDownloadManage() {
        return false;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean isAutoDownloadOnCardShow() {
        return false;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean isEnableBackDialog() {
        return false;
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean isEnableMultipleDownload() {
        return false;
    }

    @Override // com.byazt.p347ei.DownloadController
    public void setDownloadMode(int i) {
    }

    @Override // com.byazt.p347ei.DownloadController
    public void setEnableNewActivity(boolean z) {
    }

    @Override // com.byazt.p347ei.DownloadController
    public void setEnableShowComplianceDialog(boolean z) {
    }

    @Override // com.byazt.p347ei.DownloadController
    public void setLinkMode(int i) {
    }

    @Override // com.byazt.p347ei.DownloadController
    public boolean shouldUseNewWebView() {
        return false;
    }
}
