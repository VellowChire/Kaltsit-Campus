package com.tmall.campus.scancode;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Handler;
import android.os.HandlerThread;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.alipay.mobile.bqcscanservice.BQCScanEngine;
import com.alipay.mobile.bqcscanservice.MPaasScanService;
import com.alipay.mobile.mascanengine.MaEngineService;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes7.dex */
public class ScanHandler {
    public MPaasScanService bqcScanService;
    public Context context;
    public final Handler scanHandler;
    public final HandlerThread scanHandlerThread;
    public ScanResultCallbackProducer scanResultCallbackProducer;
    public MediaPlayer shootMP;

    public interface ScanResultCallbackProducer {
        BQCScanEngine.EngineCallback makeScanResultCallback(com.tmall.campus.scancode.widget.ScanType scanType);
    }

    public static /* synthetic */ void lambda$reset$9() {
    }

    public ScanHandler() {
        HandlerThread handlerThread = new HandlerThread("Scan-Recognized", 10);
        this.scanHandlerThread = handlerThread;
        handlerThread.start();
        this.scanHandler = new Handler(handlerThread.getLooper());
    }

    public void destroy() {
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$destroy$0(countDownLatch);
                }
            });
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
        this.scanHandlerThread.quit();
    }

    public final /* synthetic */ void lambda$destroy$0(CountDownLatch countDownLatch) {
        MPaasScanService mPaasScanService = this.bqcScanService;
        if (mPaasScanService != null) {
            mPaasScanService.setScanEnable(false);
        }
        countDownLatch.countDown();
    }

    public void setBqcScanService(final MPaasScanService mPaasScanService) {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setBqcScanService$1(mPaasScanService);
            }
        });
    }

    public final /* synthetic */ void lambda$setBqcScanService$1(MPaasScanService mPaasScanService) {
        this.bqcScanService = mPaasScanService;
    }

    public void registerAllEngine() {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda8
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$registerAllEngine$2();
            }
        });
    }

    public final /* synthetic */ void lambda$registerAllEngine$2() {
        if (this.scanResultCallbackProducer == null) {
            return;
        }
        MaEngineService maEngineService = new MaEngineService();
        MPaasScanService mPaasScanService = this.bqcScanService;
        com.tmall.campus.scancode.widget.ScanType scanType = com.tmall.campus.scancode.widget.ScanType.SCAN_MA;
        mPaasScanService.regScanEngine(scanType.toBqcScanType(), maEngineService.getEngineClazz(), this.scanResultCallbackProducer.makeScanResultCallback(scanType));
    }

    public void enableScan() {
        this.scanHandler.postDelayed(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$enableScan$3();
            }
        }, 10L);
    }

    public final /* synthetic */ void lambda$enableScan$3() {
        this.bqcScanService.setScanEnable(true);
    }

    public void setScanType(final com.tmall.campus.scancode.widget.ScanType scanType, final BQCCameraParam.MaEngineType maEngineType) {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setScanType$4(scanType, maEngineType);
            }
        });
    }

    public final /* synthetic */ void lambda$setScanType$4(com.tmall.campus.scancode.widget.ScanType scanType, BQCCameraParam.MaEngineType maEngineType) {
        this.bqcScanService.setScanType(scanType.toBqcScanType(), maEngineType);
    }

    public void disableScan() {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$disableScan$5();
            }
        });
    }

    public final /* synthetic */ void lambda$disableScan$5() {
        this.bqcScanService.setScanEnable(false);
    }

    public void disableScanSync() {
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda6
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.lambda$disableScanSync$6(countDownLatch);
                }
            });
            countDownLatch.await(500L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
        }
    }

    public final /* synthetic */ void lambda$disableScanSync$6(CountDownLatch countDownLatch) {
        MPaasScanService mPaasScanService = this.bqcScanService;
        if (mPaasScanService != null) {
            mPaasScanService.setScanEnable(false);
        }
        countDownLatch.countDown();
    }

    public void shootSound() {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda10
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$shootSound$7();
            }
        });
    }

    public final /* synthetic */ void lambda$shootSound$7() {
        Context context = this.context;
        if (context == null || ((AudioManager) context.getSystemService("audio")).getStreamVolume(5) == 0) {
            return;
        }
        if (this.shootMP == null) {
            this.shootMP = MediaPlayer.create(this.context, R$raw.beep);
        }
        MediaPlayer mediaPlayer = this.shootMP;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    public void removeContext() {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$removeContext$8();
            }
        });
    }

    public final /* synthetic */ void lambda$removeContext$8() {
        this.context = null;
        this.scanResultCallbackProducer = null;
        MediaPlayer mediaPlayer = this.shootMP;
        if (mediaPlayer != null) {
            mediaPlayer.release();
            this.shootMP = null;
        }
    }

    public void reset() {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda9
            @Override // java.lang.Runnable
            public final void run() {
                ScanHandler.lambda$reset$9();
            }
        });
    }

    public void setContext(final Context context, final ScanResultCallbackProducer scanResultCallbackProducer) {
        this.scanHandler.post(new Runnable() { // from class: com.tmall.campus.scancode.ScanHandler$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.lambda$setContext$10(context, scanResultCallbackProducer);
            }
        });
    }

    public final /* synthetic */ void lambda$setContext$10(Context context, ScanResultCallbackProducer scanResultCallbackProducer) {
        this.context = context;
        this.scanResultCallbackProducer = scanResultCallbackProducer;
    }
}
