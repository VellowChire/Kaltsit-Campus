package com.byazt.p285bo;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p259aj.DownloadShortInfo;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p562oh.C9291t;
import com.byazt.p575oy.C9414td;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.function.Function;
import java.util.function.LongSupplier;

/* JADX INFO: renamed from: com.byazt.bo.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, 63})
public abstract class AbstractC7257a extends AbstractC7729dt implements DownloadStatusChangeListener, LongSupplier {
    public int mCurrentPercent;

    @Override // java.util.function.LongSupplier
    public long getAsLong() {
        return -99999981L;
    }

    public abstract void onDownloadActive(long j, long j2, String str);

    public abstract void onDownloadFailed(long j, long j2, String str);

    public abstract void onDownloadFinished(long j, long j2, String str);

    public abstract void onDownloadPaused(long j, long j2, String str);

    public abstract void onDownloadStart();

    public abstract void onInstalled(long j, long j2, String str);

    public int getCurrentPercent() {
        return this.mCurrentPercent;
    }

    private void setCurrentPercent(int i) {
        this.mCurrentPercent = i;
    }

    @Override // com.byazt.p347ei.DownloadStatusChangeListener
    public void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        if (downloadModel == null) {
            return;
        }
        setCurrentPercent(0);
        onDownloadStart();
    }

    @Override // com.byazt.p347ei.DownloadStatusChangeListener
    public void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        if (downloadShortInfo == null) {
            return;
        }
        setCurrentPercent(i);
        onDownloadActive(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    @Override // com.byazt.p347ei.DownloadStatusChangeListener
    public void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        if (downloadShortInfo == null) {
            return;
        }
        setCurrentPercent(i);
        onDownloadPaused(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    @Override // com.byazt.p347ei.DownloadStatusChangeListener
    public void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return;
        }
        onDownloadFailed(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    @Override // com.byazt.p347ei.DownloadStatusChangeListener
    public void onInstalled(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return;
        }
        setCurrentPercent(100);
        String str = downloadShortInfo.fileName;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        onInstalled(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, str);
    }

    @Override // com.byazt.p347ei.DownloadStatusChangeListener
    public void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        if (downloadShortInfo == null) {
            return;
        }
        onDownloadFinished(downloadShortInfo.totalBytes, downloadShortInfo.currentBytes, downloadShortInfo.fileName);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (pluginValueSet == null) {
            return null;
        }
        if (!C11189dt.m54926vf(C9414td.f41929dt)) {
            pluginValueSet = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-99999979, SparseArray.class)).m33673a();
        }
        switch (i) {
            case 223600:
                onIdle();
                return null;
            case 223601:
                if (pluginValueSet != null) {
                    PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a();
                    onDownloadStart((Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(223201, Function.class), (Function<SparseArray<Object>, Object>) pluginValueSetM33673a.objectValue(223203, Function.class));
                }
                return null;
            case 223602:
                if (pluginValueSet != null) {
                    PluginValueSet pluginValueSetM33673a2 = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a();
                    onDownloadActive((Function<SparseArray<Object>, Object>) pluginValueSetM33673a2.objectValue(223607, Function.class), ((Integer) pluginValueSetM33673a2.objectValue(223608, Integer.class)).intValue());
                }
                return null;
            case 223603:
                if (pluginValueSet != null) {
                    PluginValueSet pluginValueSetM33673a3 = C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a();
                    onDownloadPaused((Function<SparseArray<Object>, Object>) pluginValueSetM33673a3.objectValue(223607, Function.class), ((Integer) pluginValueSetM33673a3.objectValue(223608, Integer.class)).intValue());
                }
                return null;
            case 223604:
                if (pluginValueSet != null) {
                    onDownloadFailed((Function<SparseArray<Object>, Object>) C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a().objectValue(223607, Function.class));
                }
                return null;
            case 223605:
                if (pluginValueSet != null) {
                    onInstalled((Function<SparseArray<Object>, Object>) C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a().objectValue(223607, Function.class));
                }
                return null;
            case 223606:
                if (pluginValueSet != null) {
                    onDownloadFinished((Function<SparseArray<Object>, Object>) C7715vf.m33671vf((SparseArray<Object>) pluginValueSet.objectValue(-999902, SparseArray.class)).m33673a().objectValue(223607, Function.class));
                }
                return null;
            default:
                return null;
        }
    }

    private void onDownloadStart(Function<SparseArray<Object>, Object> function, Function<SparseArray<Object>, Object> function2) {
        if (function == null || C9291t.m43897a(function) == null) {
            return;
        }
        onDownloadStart();
    }

    private void onDownloadActive(Function<SparseArray<Object>, Object> function, int i) {
        PluginValueSet pluginValueSetM43897a;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return;
        }
        onDownloadActive(pluginValueSetM43897a.longValue(223704), pluginValueSetM43897a.longValue(223705), pluginValueSetM43897a.stringValue(223706));
    }

    private void onDownloadPaused(Function<SparseArray<Object>, Object> function, int i) {
        PluginValueSet pluginValueSetM43897a;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return;
        }
        onDownloadPaused(pluginValueSetM43897a.longValue(223704), pluginValueSetM43897a.longValue(223705), pluginValueSetM43897a.stringValue(223706));
    }

    private void onDownloadFailed(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetM43897a;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return;
        }
        onDownloadFailed(pluginValueSetM43897a.longValue(223704), pluginValueSetM43897a.longValue(223705), pluginValueSetM43897a.stringValue(223706));
    }

    private void onInstalled(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetM43897a;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return;
        }
        long jLongValue = pluginValueSetM43897a.longValue(223704);
        long jLongValue2 = pluginValueSetM43897a.longValue(223705);
        String strStringValue = pluginValueSetM43897a.stringValue(223706);
        if (strStringValue == null) {
            strStringValue = "";
        }
        onInstalled(jLongValue, jLongValue2, strStringValue);
    }

    private void onDownloadFinished(Function<SparseArray<Object>, Object> function) {
        PluginValueSet pluginValueSetM43897a;
        if (function == null || (pluginValueSetM43897a = C9291t.m43897a(function)) == null) {
            return;
        }
        onDownloadFinished(pluginValueSetM43897a.longValue(223704), pluginValueSetM43897a.longValue(223705), pluginValueSetM43897a.stringValue(223706));
    }
}
