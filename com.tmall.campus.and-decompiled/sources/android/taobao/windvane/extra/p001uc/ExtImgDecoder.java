package android.taobao.windvane.extra.p001uc;

import android.content.Context;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import com.p1574uc.webview.export.extension.ExtImageDecoder;
import com.p1574uc.webview.export.extension.GlobalSettings;
import com.p1574uc.webview.export.extension.SettingKeys;
import com.taobao.android.remoteso.RemoteSo;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class ExtImgDecoder {
    public static final AtomicBoolean inited = new AtomicBoolean(false);
    public static int sDecodeErrorCount = 0;
    public static volatile ExtImgDecoder sInstance = null;
    public static boolean sUcDecoderEnable = true;
    public boolean mUseAlphaChannelDecoder;
    public DecoderListener heicDecodeListener = new DecoderListener("ftypheic");
    public DecoderListener mifDecodeListener = new DecoderListener("ftypmif1");

    public static int getDecodeErrorCount() {
        return sDecodeErrorCount;
    }

    public static void markDecodeError() {
        sDecodeErrorCount++;
    }

    public static ExtImgDecoder getInstance() {
        if (sInstance == null) {
            synchronized (ExtImgDecoder.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ExtImgDecoder();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public class DecoderListener implements ExtImageDecoder.ImageDecoderListener {
        public String format;
        public boolean imageDecodeSuccess = false;

        public DecoderListener(String str) {
            this.format = str;
        }

        @Override // com.uc.webview.export.extension.ExtImageDecoder.ImageDecoderListener
        public void onInit(int i) {
            TaoLog.m19e("ExtImgDecoder", "DecoderListener onInit " + i);
            if (i == 0) {
                TaoLog.m19e("ExtImgDecoder", AtomString.ATOM_ok);
                this.imageDecodeSuccess = true;
                AppMonitorUtil.commitSuccess("DecoderInit", this.format);
            } else if (i == 1) {
                TaoLog.m19e("ExtImgDecoder", "can't load library");
                AppMonitorUtil.commitFail("DecoderInit", i, "can't load library", this.format);
            } else if (i == 2) {
                TaoLog.m19e("ExtImgDecoder", "can't load function");
                AppMonitorUtil.commitFail("DecoderInit", i, "can't load function", this.format);
            } else if (i == 3) {
                TaoLog.m19e("ExtImgDecoder", "uc core not support");
                AppMonitorUtil.commitFail("DecoderInit", i, "uc core not support", this.format);
            } else {
                TaoLog.m19e("ExtImgDecoder", "unknown");
                AppMonitorUtil.commitFail("DecoderInit", i, "unknown", this.format);
            }
        }

        @Override // com.uc.webview.export.extension.ExtImageDecoder.ImageDecoderListener
        public void onDecode(String str, String str2, int i) {
            if (i != 0) {
                TaoLog.m19e("ExtImgDecoder", "onDecode url = " + str + " format = " + str2 + " result = " + i);
                AppMonitorUtil.commitFail("DecodeImgFailURL", i, str2, str);
                return;
            }
            AppMonitorUtil.commitCounter("DecodeImg", "success", 1.0d);
        }

        @Override // com.p1574uc.webview.base.IExtender
        public Object invoke(int i, Object[] objArr) {
            TaoLog.m19e("ExtImgDecoder", "invoke() called with: methodID = [" + i + "], params = [" + objArr + "]");
            return null;
        }
    }

    public void initDecoderSwitch(Context context) {
        try {
            TaoLog.m19e("ExtImgDecoder", "initDocederSwitch enable:" + WVCommonConfig.commonConfig.enableExtImgDecoder);
            sUcDecoderEnable = isExtImgDecoderEnable();
            GlobalSettings.set(SettingKeys.ExtImgDecoderOn, sUcDecoderEnable);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void init(Context context) {
        if (inited.compareAndSet(false, true)) {
            initInternal(context);
        }
    }

    public void initInternal(Context context) {
        try {
            TaoLog.m19e("ExtImgDecoder", "init");
            if (!isExtImgDecoderEnable()) {
                TaoLog.m19e("ExtImgDecoder", "NOT enableExtImgDecoder");
                if (isExtImgDecoderSuccess()) {
                    TaoLog.m19e("ExtImgDecoder", "Close image decoder");
                    GlobalSettings.set(SettingKeys.ExtImgDecoderOn, false);
                    return;
                }
                return;
            }
            if (!sUcDecoderEnable) {
                TaoLog.m19e("ExtImgDecoder", "ucDecoder not Enable, abort");
                return;
            }
            if (isExtImgDecoderSuccess()) {
                TaoLog.m19e("ExtImgDecoder", "setExtImageDecoderSuccessed, abort");
                return;
            }
            String str = "ucheif";
            if (WVCommonConfig.commonConfig.enableHeicWithTransparency) {
                str = "ucheif_alpha";
                this.mUseAlphaChannelDecoder = true;
            }
            TaoLog.m19e("ExtImgDecoder", "mSupportAlphaChannel " + this.mUseAlphaChannelDecoder);
            String libFullPath = RemoteSo.fetcher().fetch(str).getLibFullPath();
            if (TextUtils.isEmpty(libFullPath)) {
                inited.set(false);
                TaoLog.m19e("ExtImgDecoder", "so don't exist");
                return;
            }
            if (!WVCore.getInstance().isUCSupport()) {
                inited.set(false);
                TaoLog.m19e("ExtImgDecoder", "uc core not ready");
                return;
            }
            String[] strArr = {context.getApplicationInfo().nativeLibraryDir + "/libc++_shared.so"};
            if (new File(libFullPath).exists()) {
                ExtImageDecoder.ExtImageDecoderParam extImageDecoderParam = new ExtImageDecoder.ExtImageDecoderParam();
                extImageDecoderParam.format = "ftypheic";
                extImageDecoderParam.version = "0.1.0";
                extImageDecoderParam.filenameExtension = "heic";
                extImageDecoderParam.headerLength = 20;
                extImageDecoderParam.progressiveDecode = true;
                extImageDecoderParam.mime = "image/heic";
                extImageDecoderParam.sniffOffset = 4;
                extImageDecoderParam.decoderPath = libFullPath;
                extImageDecoderParam.dependedPath = strArr;
                ExtImageDecoder.ExtImageDecoderParam extImageDecoderParam2 = new ExtImageDecoder.ExtImageDecoderParam();
                extImageDecoderParam2.format = "ftypmif1";
                extImageDecoderParam2.version = "0.1.0";
                extImageDecoderParam2.filenameExtension = "heic";
                extImageDecoderParam2.headerLength = 20;
                extImageDecoderParam2.progressiveDecode = true;
                extImageDecoderParam2.mime = "image/heif";
                extImageDecoderParam2.sniffOffset = 4;
                extImageDecoderParam2.decoderPath = libFullPath;
                extImageDecoderParam2.dependedPath = strArr;
                ExtImageDecoder.setExtImageDecoder(extImageDecoderParam, this.heicDecodeListener);
                ExtImageDecoder.setExtImageDecoder(extImageDecoderParam2, this.mifDecodeListener);
                TaoLog.m19e("ExtImgDecoder", "setExtImageDecoder over");
                return;
            }
            inited.set(false);
            TaoLog.m19e("ExtImgDecoder", "!! error " + libFullPath);
        } catch (Throwable th) {
            inited.set(false);
            TaoLog.m19e("ExtImgDecoder", CommonUtils.getStackTrace(th));
        }
    }

    public final boolean isExtImgDecoderSuccess() {
        return this.heicDecodeListener.imageDecodeSuccess && this.mifDecodeListener.imageDecodeSuccess;
    }

    public boolean canExtImgDecoder() {
        try {
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (isExtImgDecoderEnable()) {
            if (isExtImgDecoderSuccess()) {
                return true;
            }
        }
        return false;
    }

    public boolean useAlphaChannelDecoder() {
        return this.mUseAlphaChannelDecoder;
    }

    public boolean isExtImgDecoderEnable() {
        boolean z;
        try {
            WVCommonConfig.getInstance();
            z = WVCommonConfig.commonConfig.enableExtImgDecoder;
        } catch (Throwable th) {
            th.printStackTrace();
            z = true;
        }
        if (!z) {
            TaoLog.m19e("ExtImgDecoder", "isExtImgDecoderEnable: " + z);
        }
        return z;
    }

    public boolean isExchangeImgUrlEnable() {
        boolean z;
        try {
            WVCommonConfig.getInstance();
            z = WVCommonConfig.commonConfig.enableExchangeImgUrl;
        } catch (Throwable th) {
            th.printStackTrace();
            z = true;
        }
        if (!z) {
            TaoLog.m19e("ExtImgDecoder", "enableExchangeImgUrl: " + z);
        }
        return z;
    }
}
