package com.byazt.p611qp;

import android.graphics.SurfaceTexture;
import android.util.SparseArray;
import android.view.SurfaceHolder;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p611qp.InterfaceC9641mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.qp.g */
/* JADX INFO: loaded from: classes3.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1059, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_SCFG_ADDRESS})
public class C9636g implements InterfaceC9641mj, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceC9641mj f43275a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f43276vf;

    public C9636g(InterfaceC9641mj interfaceC9641mj) {
        this.f43275a = interfaceC9641mj;
    }

    public C9636g(Function function) {
        this.f43276vf = function;
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void addIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 32);
        if (vfVar != null) {
            vfVar = new C9645y(vfVar);
        }
        sparseArray.put(1, vfVar);
        this.f43276vf.apply(sparseArray);
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                Object c9637h = sparseArray.get(1);
                if (c9637h != null) {
                    c9637h = new C9637h((Function) c9637h);
                }
                this.f43275a.setDataSource((InterfaceC9639ju) c9637h);
                return null;
            case 2:
                this.f43275a.setQuietPlay(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 3:
                this.f43275a.setSeekMode(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 4:
                this.f43275a.start(((Boolean) sparseArray.get(1)).booleanValue(), ((Long) sparseArray.get(2)).longValue(), ((Boolean) sparseArray.get(3)).booleanValue());
                return null;
            case 5:
                this.f43275a.restart();
                return null;
            case 6:
                this.f43275a.play();
                return null;
            case 7:
                this.f43275a.pause();
                return null;
            case 8:
                this.f43275a.stop();
                return null;
            case 9:
                this.f43275a.reset();
                return null;
            case 10:
                this.f43275a.release();
                return null;
            case 11:
                this.f43275a.seekTo(((Long) sparseArray.get(1)).longValue());
                return null;
            case 12:
                return Boolean.valueOf(this.f43275a.isFirstFrameSuccess());
            case 13:
                this.f43275a.setSurfaceValid(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 14:
                this.f43275a.setDisplay((SurfaceHolder) sparseArray.get(1));
                return null;
            case 15:
                return this.f43275a.getSurfaceHolder();
            case 16:
                this.f43275a.setSurface((SurfaceTexture) sparseArray.get(1));
                return null;
            case 17:
                return this.f43275a.getSurfaceTexture();
            case 18:
                return Boolean.valueOf(this.f43275a.isCompleted());
            case 19:
                return Boolean.valueOf(this.f43275a.isPrepared());
            case 20:
                return Boolean.valueOf(this.f43275a.isStarted());
            case 21:
                return Integer.valueOf(this.f43275a.getVideoWidth());
            case 22:
                return Integer.valueOf(this.f43275a.getVideoHeight());
            case 23:
                return Boolean.valueOf(this.f43275a.isPlaying());
            case 24:
                return Boolean.valueOf(this.f43275a.isPaused());
            case 25:
                return Boolean.valueOf(this.f43275a.isReleased());
            case 26:
                return Long.valueOf(this.f43275a.getTotalBufferTime());
            case 27:
                return Integer.valueOf(this.f43275a.getBufferCount());
            case 28:
                return Long.valueOf(this.f43275a.getVideoDuration());
            case 29:
                return Long.valueOf(this.f43275a.getCurrentPosition());
            case 30:
                this.f43275a.setLoop(((Boolean) sparseArray.get(1)).booleanValue());
                return null;
            case 31:
                return Boolean.valueOf(this.f43275a.isLooping());
            case 32:
                Object c9645y = sparseArray.get(1);
                if (c9645y != null) {
                    c9645y = new C9645y((Function) c9645y);
                }
                this.f43275a.addIVideoPlayerCallback((InterfaceC9641mj.vf) c9645y);
                return null;
            case 33:
                Object c9645y2 = sparseArray.get(1);
                if (c9645y2 != null) {
                    c9645y2 = new C9645y((Function) c9645y2);
                }
                this.f43275a.removeIVideoPlayerCallback((InterfaceC9641mj.vf) c9645y2);
                return null;
            case 34:
                this.f43275a.setUpdateProgressInterval(((Integer) sparseArray.get(1)).intValue());
                return null;
            case 35:
                return Integer.valueOf(this.f43275a.getUpdateProgressInterval());
            case 36:
                this.f43275a.setPlaySpeedRatio(((Float) sparseArray.get(1)).floatValue());
                return null;
            case 37:
                return this.f43275a.getCodec();
            default:
                return null;
        }
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getBufferCount() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        return ((Integer) this.f43276vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public String getCodec() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 37);
        return (String) this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getCurrentPosition() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 29);
        return ((Long) this.f43276vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceHolder getSurfaceHolder() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        return (SurfaceHolder) this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public SurfaceTexture getSurfaceTexture() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (SurfaceTexture) this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getTotalBufferTime() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        return ((Long) this.f43276vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getUpdateProgressInterval() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 35);
        return ((Integer) this.f43276vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public long getVideoDuration() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 28);
        return ((Long) this.f43276vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoHeight() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        return ((Integer) this.f43276vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public int getVideoWidth() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        return ((Integer) this.f43276vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isCompleted() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isFirstFrameSuccess() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isLooping() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 31);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPaused() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPlaying() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isPrepared() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isReleased() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public boolean isStarted() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        return ((Boolean) this.f43276vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void pause() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void play() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void release() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void removeIVideoPlayerCallback(InterfaceC9641mj.vf vfVar) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 33);
        if (vfVar != null) {
            vfVar = new C9645y(vfVar);
        }
        sparseArray.put(1, vfVar);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void reset() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void restart() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void seekTo(long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, Long.valueOf(j));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDataSource(InterfaceC9639ju interfaceC9639ju) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        if (interfaceC9639ju != null) {
            interfaceC9639ju = new C9637h(interfaceC9639ju);
        }
        sparseArray.put(1, interfaceC9639ju);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setDisplay(SurfaceHolder surfaceHolder) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, surfaceHolder);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setLoop(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 30);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setPlaySpeedRatio(float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 36);
        sparseArray.put(1, Float.valueOf(f));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setQuietPlay(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSeekMode(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurface(SurfaceTexture surfaceTexture) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, surfaceTexture);
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setSurfaceValid(boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, Boolean.valueOf(z));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void setUpdateProgressInterval(int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 34);
        sparseArray.put(1, Integer.valueOf(i));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void start(boolean z, long j, boolean z2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, Boolean.valueOf(z));
        sparseArray.put(2, Long.valueOf(j));
        sparseArray.put(3, Boolean.valueOf(z2));
        this.f43276vf.apply(sparseArray);
    }

    @Override // com.byazt.p611qp.InterfaceC9641mj
    public void stop() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        this.f43276vf.apply(sparseArray);
    }
}
