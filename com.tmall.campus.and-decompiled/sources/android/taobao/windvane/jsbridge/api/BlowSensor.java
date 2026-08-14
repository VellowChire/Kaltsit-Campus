package android.taobao.windvane.jsbridge.api;

import android.media.AudioRecord;
import android.os.Handler;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes.dex */
public class BlowSensor {

    /* JADX INFO: renamed from: ar */
    public AudioRecord f10ar;

    /* JADX INFO: renamed from: bs */
    public int f11bs;
    public byte[] buffer;
    public Handler mHandler;
    public Timer mTimer;
    public int SAMPLE_RATE_IN_HZ = 8000;
    public int number = 1;
    public long time = 1;
    public int BLOW_ACTIVI = 3000;

    public BlowSensor(Handler handler) {
        this.f11bs = 100;
        this.mHandler = handler;
        this.f11bs = AudioRecord.getMinBufferSize(8000, 16, 2);
        this.f10ar = new AudioRecord(1, this.SAMPLE_RATE_IN_HZ, 16, 2, this.f11bs);
    }

    public final void recordBlow() {
        try {
            this.number++;
            Thread.sleep(8L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i = 0;
            int i2 = this.f10ar.read(this.buffer, 0, this.f11bs) + 1;
            int i3 = 0;
            while (true) {
                byte[] bArr = this.buffer;
                if (i >= bArr.length) {
                    break;
                }
                byte b = bArr[i];
                i3 += b * b;
                i++;
            }
            int i4 = i3 / i2;
            long jCurrentTimeMillis2 = this.time + (System.currentTimeMillis() - jCurrentTimeMillis);
            this.time = jCurrentTimeMillis2;
            if ((jCurrentTimeMillis2 >= 500 || this.number > 5) && i4 > this.BLOW_ACTIVI) {
                this.mHandler.sendEmptyMessage(4101);
                this.number = 1;
                this.time = 1L;
            }
        } catch (Exception unused) {
            this.mHandler.sendEmptyMessage(4102);
            stop();
        }
    }

    public void start() {
        try {
            this.f10ar.startRecording();
            this.buffer = new byte[this.f11bs];
            Timer timer = new Timer("WVBlowTimer");
            this.mTimer = timer;
            timer.scheduleAtFixedRate(new TimerTask() { // from class: android.taobao.windvane.jsbridge.api.BlowSensor.1
                @Override // java.util.TimerTask, java.lang.Runnable
                public void run() {
                    BlowSensor.this.recordBlow();
                }
            }, 0L, 100L);
        } catch (Exception unused) {
            stop();
        }
    }

    public void stop() {
        try {
            AudioRecord audioRecord = this.f10ar;
            if (audioRecord != null) {
                audioRecord.stop();
                this.f10ar.release();
                this.f11bs = 100;
            }
        } catch (Exception unused) {
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
    }
}
