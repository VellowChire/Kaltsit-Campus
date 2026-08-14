package android.taobao.windvane.extra.core;

import android.content.Context;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.p001uc.UCCoreStartup;
import android.taobao.windvane.file.FileAccesser;
import android.taobao.windvane.file.FileManager;
import android.taobao.windvane.file.NotEnoughSpace;
import com.p1574uc.webview.export.WebView;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class WVCore {
    public static WVCore instance;
    public int usedWebMulti = 0;
    public int usedGpuMulti = 0;
    public final AtomicBoolean isUcStartInit = new AtomicBoolean(false);
    public boolean isUCSDKSupport = false;

    public static WVCore getInstance() {
        if (instance == null) {
            synchronized (WVCore.class) {
                try {
                    if (instance == null) {
                        instance = new WVCore();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public void setUCStartInit(boolean z) {
        this.isUcStartInit.set(z);
    }

    public boolean isUCStartInit() {
        return this.isUcStartInit.get();
    }

    public boolean isUCSupport() {
        return this.isUCSDKSupport && WebView.getCoreType() == 3;
    }

    public void setUCSupport(boolean z) {
        this.isUCSDKSupport = z;
    }

    public boolean innerSo(Context context) {
        if (context == null) {
            return false;
        }
        return WVCommonConfig.commonConfig.initUCCorePolicy == 0 && new File(UCCoreStartup.ucCore7ZFilePath(context)).exists();
    }

    public boolean isUCInner() {
        return WVCommonConfig.commonConfig.initUCCorePolicy == 0;
    }

    public void updateIsolatePolicy(Context context, boolean z) {
        String str;
        try {
            String str2 = FileManager.createFolder(context, "UCPolicy").getPath() + File.separator + "isolate";
            if (z) {
                str = "";
            } else {
                str = "false," + System.currentTimeMillis();
            }
            FileAccesser.write(str2, ByteBuffer.wrap(str.getBytes()));
        } catch (NotEnoughSpace e) {
            e.printStackTrace();
        }
    }

    public WVCore setUsedWebMulti(int i) {
        this.usedWebMulti = i;
        return this;
    }

    public int getUsedWebMulti() {
        return this.usedWebMulti;
    }

    public WVCore setUsedGpuMulti(int i) {
        this.usedGpuMulti = i;
        return this;
    }

    public int getUsedGpuMulti() {
        return this.usedGpuMulti;
    }
}
