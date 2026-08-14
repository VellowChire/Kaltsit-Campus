package com.byazt.p634rp;

import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.rp.l */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_TCP_FAST_OPEN_SUCCESS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C9812l implements InterfaceC9833z, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9833z f44088a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44089vf;

    public C9812l(InterfaceC9833z interfaceC9833z) {
        this.f44088a = interfaceC9833z;
    }

    public C9812l(Function function) {
        this.f44089vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        Function function;
        SparseArray sparseArray = (SparseArray) obj;
        int iIntValue = ((Integer) sparseArray.get(0)).intValue();
        if (iIntValue == -5) {
            return this.f44088a != null ? this.f44088a : this.f44089vf;
        }
        if (iIntValue == -4 && (function = (Function) sparseArray.get(1)) != null) {
            this.f44088a = null;
            this.f44089vf = function;
        }
        return null;
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getAdEventUploadBatch() {
        if (this.f44088a != null) {
            return this.f44088a.getAdEventUploadBatch();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        return ((Integer) this.f44089vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public long getAdEventUploadInterval() {
        if (this.f44088a != null) {
            return this.f44088a.getAdEventUploadInterval();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        return ((Long) this.f44089vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getAdLogExceptionBatch() {
        if (this.f44088a != null) {
            return this.f44088a.getAdLogExceptionBatch();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return ((Integer) this.f44089vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public String getAppLogUrl() {
        if (this.f44088a != null) {
            return this.f44088a.getAppLogUrl();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        return (String) this.f44089vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean getDisable4TypeEncryptFallbackStatus() {
        if (this.f44088a != null) {
            return this.f44088a.getDisable4TypeEncryptFallbackStatus();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        return ((Boolean) this.f44089vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public String getETAppLogUrl() {
        if (this.f44088a != null) {
            return this.f44088a.getETAppLogUrl();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        return (String) this.f44089vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getMaxMemoryEventCount() {
        if (this.f44088a != null) {
            return this.f44088a.getMaxMemoryEventCount();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        return ((Integer) this.f44089vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public int getStatsBatch() {
        if (this.f44088a != null) {
            return this.f44088a.getStatsBatch();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        return ((Integer) this.f44089vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public String getStatsUrl() {
        if (this.f44088a != null) {
            return this.f44088a.getStatsUrl();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        return (String) this.f44089vf.apply(sparseArray);
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isCypherV4() {
        if (this.f44088a != null) {
            return this.f44088a.isCypherV4();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        return ((Boolean) this.f44089vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isMiniEventUpload() {
        if (this.f44088a != null) {
            return this.f44088a.isMiniEventUpload();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        return ((Boolean) this.f44089vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isOpenMonitor() {
        if (this.f44088a != null) {
            return this.f44088a.isOpenMonitor();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        return ((Boolean) this.f44089vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p634rp.InterfaceC9833z
    public boolean isUploadEventDebugInfo() {
        if (this.f44088a != null) {
            return this.f44088a.isUploadEventDebugInfo();
        }
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        return ((Boolean) this.f44089vf.apply(sparseArray)).booleanValue();
    }
}
