package com.bykv.p828vk.component.ttvideo.player;

import android.content.Context;
import android.os.RemoteException;
import android.view.Surface;
import com.byazt.p505ln.C8826qa;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes4.dex */
public class TTPlayerRef extends ITTPlayerRef implements IPlayerNotifyer {
    private static final String TAG = "TTPlayerRef";
    private static String mAppPath;
    private static String mLoadErr;
    private TTPlayerClient mClient;
    private Context mContext;
    private long mId = System.currentTimeMillis();
    private TTPlayer mPlayer;

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int getType() {
        return 1;
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public boolean isValid() {
        return this.mPlayer != null;
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int getLifeId() {
        return this.mPlayer.getIntOption(35, -1);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0022 A[Catch: all -> 0x0019, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001c, B:15:0x0022, B:17:0x0026, B:22:0x003c, B:27:0x004b, B:28:0x0063, B:26:0x0047, B:29:0x0064, B:30:0x006b, B:23:0x0041, B:18:0x002d), top: B:35:0x0003, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[Catch: all -> 0x0019, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001c, B:15:0x0022, B:17:0x0026, B:22:0x003c, B:27:0x004b, B:28:0x0063, B:26:0x0047, B:29:0x0064, B:30:0x006b, B:23:0x0041, B:18:0x002d), top: B:35:0x0003, inners: #0, #2, #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064 A[Catch: all -> 0x0019, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x000d, B:9:0x0013, B:14:0x001c, B:15:0x0022, B:17:0x0026, B:22:0x003c, B:27:0x004b, B:28:0x0063, B:26:0x0047, B:29:0x0064, B:30:0x006b, B:23:0x0041, B:18:0x002d), top: B:35:0x0003, inners: #0, #2, #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final synchronized TTPlayerRef create(TTPlayerClient tTPlayerClient, Context context) {
        TTPlayerRef tTPlayerRef;
        RuntimeException runtimeException;
        if (mAppPath == null) {
            mAppPath = TTPlayerConfiger.getAppFileCachePath(context);
            try {
            } catch (UnsatisfiedLinkError e) {
                mLoadErr = e.getMessage();
            }
            if (TTPlayer.getAppPath() == null) {
                TTPlayer.setTempFileDir(mAppPath);
                if (mLoadErr == null) {
                    throw new UnsatisfiedLinkError(mLoadErr);
                }
                tTPlayerRef = new TTPlayerRef(context);
                tTPlayerRef.mClient = tTPlayerClient;
                try {
                    TTPlayer tTPlayer = new TTPlayer(context, tTPlayerRef.mId);
                    tTPlayerRef.mPlayer = tTPlayer;
                    tTPlayer.setNotifyer(tTPlayerRef);
                } finally {
                }
            } else if (mLoadErr == null) {
            }
        }
        return tTPlayerRef;
    }

    public TTPlayerRef(Context context) {
        this.mContext = context;
    }

    public long getNativeObject() {
        return this.mPlayer.getNativePlayer();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void prevClose() {
        this.mPlayer.prevClose();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void close() {
        this.mPlayer.close();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void release() {
        TTPlayer tTPlayer = this.mPlayer;
        this.mPlayer = null;
        tTPlayer.release();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void start() {
        this.mPlayer.start();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void pause() {
        this.mPlayer.pause();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void reset() {
        this.mPlayer.reset();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void stop() {
        this.mPlayer.stop();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void prepare() {
        this.mPlayer.prepare();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setDataSource(String str) {
        this.mPlayer.setDataSource(str);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setDataSourceFd(int i) {
        this.mPlayer.setDataSourceFd(i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        this.mPlayer.setDataSource(iMediaDataSource);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setLooping(int i) {
        this.mPlayer.setLooping(i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setVolume(float f, float f2) {
        this.mPlayer.setVolume(f, f2);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void mouseEvent(int i, int i2, int i3) {
        this.mPlayer.mouseEvent(i, i2, i3);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void rotateCamera(float f, float f2) {
        this.mPlayer.rotateCamera(f, f2);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void seekTo(int i) {
        this.mPlayer.seekTo(i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int getIntOption(int i, int i2) {
        return this.mPlayer.getIntOption(i, i2);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setSurface(Surface surface) {
        this.mPlayer.setVideoSurface(surface);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setNotifyState(long j) {
        this.mPlayer.setNotifyerState(j);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int setIntOption(int i, int i2) {
        try {
            return this.mPlayer.setIntOption(i, i2);
        } catch (RemoteException e) {
            C8826qa.m41139vf(e);
            return -1;
        }
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setCacheFile(String str, int i) {
        this.mPlayer.setCacheFile(str, i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int setStringOption(int i, String str) {
        return this.mPlayer.setStringOption(i, str);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public String getStringOption(int i) {
        return this.mPlayer.getStringOption(i);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int setLongOption(int i, long j) {
        return this.mPlayer.setLongOption(i, j);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public long getLongOption(int i, long j) {
        return this.mPlayer.getLongOption(i, j);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.IPlayerNotifyer
    public void handlePlayerNotify(long j, int i, int i2, int i3, String str) {
        this.mClient.onPlayerNotify(i, i2, i3, str);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.IPlayerNotifyer
    public void handleErrorNotify(long j, int i, int i2, String str) {
        this.mClient.onPlayLogInfo(i, i2, str);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void takeScreenshot() {
        this.mPlayer.takeScreenshot();
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setOnScreenshotListener(MediaPlayer.OnScreenshotListener onScreenshotListener) {
        this.mPlayer.setOnScreenshotListener(onScreenshotListener);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void switchStream(int i, int i2) {
        this.mPlayer.switchStream(i, i2);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setLoadControl(LoadControl loadControl) {
        this.mPlayer.setLoadControl(loadControl);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setMaskInfo(MaskInfo maskInfo) {
        this.mPlayer.setMaskInfo(maskInfo);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setSubInfo(SubInfo subInfo) {
        this.mPlayer.setSubInfo(subInfo);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
        this.mPlayer.setFrameMetadataListener(frameMetadataListener);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setMediaTransport(MediaTransport mediaTransport) {
        this.mPlayer.setMediaTransport(mediaTransport);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        this.mPlayer.setAudioProcessor(audioProcessor);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int setFloatOption(int i, float f) {
        return this.mPlayer.setFloatOption(i, f);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public int setDoubleOption(int i, double d) {
        return this.mPlayer.setDoubleOption(i, d);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public float getFloatOption(int i, float f) {
        return this.mPlayer.getFloatOption(i, f);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public double getDoubleOption(int i, double d) {
        return this.mPlayer.getDoubleOption(i, d);
    }

    @Override // com.bykv.p828vk.component.ttvideo.player.ITTPlayerRef
    public Object getObjectOption(int i) {
        return this.mPlayer.getObjectValue(i);
    }
}
