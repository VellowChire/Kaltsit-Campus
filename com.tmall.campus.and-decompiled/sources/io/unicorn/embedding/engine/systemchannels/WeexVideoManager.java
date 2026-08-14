package io.unicorn.embedding.engine.systemchannels;

/* JADX INFO: loaded from: classes8.dex */
public class WeexVideoManager {
    private volatile IWeexVideoFactory weexVideoFactoryImpl;

    public static class Holder {
        private static WeexVideoManager INST = new WeexVideoManager();

        private Holder() {
        }
    }

    private WeexVideoManager() {
    }

    public static WeexVideoManager getInstance() {
        return Holder.INST;
    }

    public IWeexVideoFactory getWxVideo() {
        return this.weexVideoFactoryImpl;
    }

    public void setWxVideo(IWeexVideoFactory iWeexVideoFactory) {
        this.weexVideoFactoryImpl = iWeexVideoFactory;
    }
}
