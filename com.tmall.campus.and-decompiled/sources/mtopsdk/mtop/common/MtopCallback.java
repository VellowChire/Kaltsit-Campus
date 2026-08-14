package mtopsdk.mtop.common;

/* JADX INFO: loaded from: classes8.dex */
public class MtopCallback {

    public interface MtopCacheListener extends MtopListener {
        void onCached(MtopCacheEvent mtopCacheEvent, Object obj);
    }

    public interface MtopFinishListener extends MtopListener {
        void onFinished(MtopFinishEvent mtopFinishEvent, Object obj);
    }

    public interface MtopHeaderListener extends MtopListener {
        void onHeader(MtopHeaderEvent mtopHeaderEvent, Object obj);
    }

    @Deprecated
    public interface MtopProgressListener extends MtopListener {
        @Deprecated
        void onDataReceived(MtopProgressEvent mtopProgressEvent, Object obj);
    }

    public interface MtopStreamListener extends MtopListener {
        void onFinish(MtopFinishEvent mtopFinishEvent, Object obj);

        void onReceiveData(MtopFinishEvent mtopFinishEvent, Object obj);
    }
}
