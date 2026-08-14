package io.unicorn.embedding.engine.systemchannels;

import android.content.Context;
import android.util.LongSparseArray;
import androidx.annotation.NonNull;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import io.unicorn.Log;
import io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo;
import io.unicorn.plugin.common.BinaryMessenger;
import io.unicorn.plugin.common.JSONMethodCodec;
import io.unicorn.plugin.common.MethodCall;
import io.unicorn.plugin.common.MethodChannel;
import io.unicorn.view.TextureRegistry;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class VideoChannel {
    private static final String TAG = "VideoChannel";
    private BinaryMessenger mBinaryMessenger;
    public final MethodChannel mChannel;
    private Context mContext;
    private TextureRegistry mTextureRegistry;
    final MethodChannel.MethodCallHandler parsingMethodCallHandler;
    private VideoEnginePlayerManger videoEnginePlayerManger;
    private final LongSparseArray<MethodChannel> mChannelNodeIds = new LongSparseArray<>();
    private final LongSparseArray<TextureRegistry.SurfaceTextureEntry> mSurfaceTextureEntryLongSparseArray = new LongSparseArray<>();

    public VideoChannel(@NonNull BinaryMessenger binaryMessenger, TextureRegistry textureRegistry, Context context) {
        MethodCallHandlerImpl methodCallHandlerImpl = new MethodCallHandlerImpl(this);
        this.parsingMethodCallHandler = methodCallHandlerImpl;
        this.mBinaryMessenger = binaryMessenger;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "unicorn/platform_video", JSONMethodCodec.INSTANCE);
        this.mChannel = methodChannel;
        methodChannel.setMethodCallHandler(methodCallHandlerImpl);
        this.mTextureRegistry = textureRegistry;
        this.mContext = context;
        this.videoEnginePlayerManger = new VideoEnginePlayerManger();
    }

    public static void preloadClass() {
        MethodCallHandlerImpl.preloadClass();
    }

    public void createVideo(Object obj, MethodChannel.Result result) {
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntryCreateSurfaceTexture = this.mTextureRegistry.createSurfaceTexture();
        JSONObject jSONObject = (JSONObject) obj;
        jSONObject.optString("video-id");
        String strOptString = jSONObject.optString("src");
        final long jOptLong = jSONObject.optLong("id");
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            map.put(next, jSONObject.opt(next));
        }
        MethodChannel methodChannel = new MethodChannel(this.mBinaryMessenger, "unicorn/platform_video/player_" + jOptLong, JSONMethodCodec.INSTANCE);
        methodChannel.setMethodCallHandler(new MethodChannel.MethodCallHandler() { // from class: io.unicorn.embedding.engine.systemchannels.VideoChannel.1
            @Override // io.unicorn.plugin.common.MethodChannel.MethodCallHandler
            public void onMethodCall(MethodCall methodCall, MethodChannel.Result result2) {
                Object obj2;
                String str = methodCall.method;
                obj2 = methodCall.arguments;
                str.hashCode();
                switch (str) {
                    case "addEvent":
                        VideoChannel.this.videoEnginePlayerManger.addEvent(jOptLong, ((JSONObject) obj2).optString("type"));
                        break;
                    case "getCurrentTime":
                        float currentTime = VideoChannel.this.videoEnginePlayerManger.getCurrentTime(jOptLong);
                        HashMap map2 = new HashMap();
                        map2.put("time", Float.valueOf(currentTime));
                        if (VideoChannel.this.mChannelNodeIds.get(jOptLong) != null) {
                            ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(jOptLong)).invokeMethod("time", map2);
                            break;
                        }
                        break;
                    case "play":
                        VideoChannel.this.videoEnginePlayerManger.play(jOptLong);
                        break;
                    case "stop":
                        VideoChannel.this.videoEnginePlayerManger.stop(jOptLong);
                        break;
                    case "pause":
                        VideoChannel.this.videoEnginePlayerManger.pause(jOptLong);
                        break;
                    case "setMuted":
                        VideoChannel.this.videoEnginePlayerManger.setMuted(jOptLong, ((JSONObject) obj2).optBoolean("muted"));
                        break;
                    case "setLoop":
                        VideoChannel.this.videoEnginePlayerManger.setLoop(jOptLong, ((JSONObject) obj2).optBoolean("loop"));
                        break;
                }
            }
        });
        this.mChannelNodeIds.put(jOptLong, methodChannel);
        this.mSurfaceTextureEntryLongSparseArray.put(jOptLong, surfaceTextureEntryCreateSurfaceTexture);
        this.videoEnginePlayerManger.create(jOptLong, surfaceTextureEntryCreateSurfaceTexture.mo86439id(), strOptString, this.mContext, map, surfaceTextureEntryCreateSurfaceTexture.surfaceTexture(), new IWeexInternalVideo.IInternalVideoStateListener() { // from class: io.unicorn.embedding.engine.systemchannels.VideoChannel.2
            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onInitialized(long j, long j2, long j3, int i, int i2, int i3) {
                HashMap map2 = new HashMap();
                map2.put("textureId", Long.valueOf(j2));
                map2.put("duration", Long.valueOf(j3));
                map2.put("width", Integer.valueOf(i));
                map2.put("height", Integer.valueOf(i2));
                map2.put("rotationCorrection", Integer.valueOf(i3));
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod("initialized", map2);
                }
            }

            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onFirstVideoFrame(long j, Map<String, Object> map2) {
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod("firstvideoframe", map2);
                }
            }

            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onTimeUpdate(long j, Map<String, Object> map2) {
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod(MUSEvent.ON_TIME_UPDATE, map2);
                }
            }

            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onPlaying(long j) {
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod("playing", null);
                }
            }

            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onPause(long j) {
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod("paused", null);
                }
            }

            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onError(long j, int i, int i2) {
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    HashMap map2 = new HashMap();
                    map2.put("code", Integer.valueOf(i));
                    map2.put("message", String.valueOf(i2));
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod("error", map2);
                }
            }

            @Override // io.unicorn.embedding.engine.systemchannels.IWeexInternalVideo.IInternalVideoStateListener
            public void onEnded(long j) {
                if (VideoChannel.this.mChannelNodeIds.get(j) != null) {
                    ((MethodChannel) VideoChannel.this.mChannelNodeIds.get(j)).invokeMethod(MUSEvent.ON_ENDED, null);
                }
            }
        });
    }

    public void destroyVideo(Object obj, MethodChannel.Result result) {
        long j;
        try {
            j = ((JSONObject) obj).getLong("id");
        } catch (JSONException e) {
            Log.m86427e(TAG, e.toString());
            j = -1;
        }
        if (j == -1) {
            return;
        }
        TextureRegistry.SurfaceTextureEntry surfaceTextureEntry = this.mSurfaceTextureEntryLongSparseArray.get(j);
        if (surfaceTextureEntry != null) {
            surfaceTextureEntry.release();
        }
        if (this.mChannelNodeIds.get(j) != null) {
            this.mChannelNodeIds.get(j).setMethodCallHandler(null);
        }
        this.videoEnginePlayerManger.destroy(j);
        this.mSurfaceTextureEntryLongSparseArray.remove(j);
        this.mChannelNodeIds.remove(j);
    }

    public void destroy() {
        for (int i = 0; i < this.mSurfaceTextureEntryLongSparseArray.size(); i++) {
            TextureRegistry.SurfaceTextureEntry surfaceTextureEntryValueAt = this.mSurfaceTextureEntryLongSparseArray.valueAt(i);
            if (surfaceTextureEntryValueAt != null) {
                surfaceTextureEntryValueAt.release();
            }
        }
        for (int i2 = 0; i2 < this.mChannelNodeIds.size(); i2++) {
            MethodChannel methodChannelValueAt = this.mChannelNodeIds.valueAt(i2);
            if (methodChannelValueAt != null) {
                methodChannelValueAt.setMethodCallHandler(null);
            }
        }
        this.videoEnginePlayerManger.destroyAll();
        this.mSurfaceTextureEntryLongSparseArray.clear();
        this.mChannelNodeIds.clear();
        this.mChannel.setMethodCallHandler(null);
    }

    public static class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler {
        private final VideoChannel videoChannel;

        public static void preloadClass() {
        }

        public MethodCallHandlerImpl(VideoChannel videoChannel) {
            this.videoChannel = videoChannel;
        }

        @Override // io.unicorn.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
            String str = methodCall.method;
            Object obj = methodCall.arguments;
            str.hashCode();
            if (str.equals(AtomString.ATOM_EXT_create)) {
                this.videoChannel.createVideo(obj, result);
            } else if (str.equals("destroy")) {
                this.videoChannel.destroyVideo(obj, result);
            }
        }
    }
}
