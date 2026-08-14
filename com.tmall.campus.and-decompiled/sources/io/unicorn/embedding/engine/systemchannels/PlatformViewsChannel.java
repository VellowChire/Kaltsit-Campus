package io.unicorn.embedding.engine.systemchannels;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.weex_framework.util.AtomString;
import io.unicorn.embedding.engine.script.UnicornExecutor;
import io.unicorn.plugin.common.JSONMethodCodec;
import io.unicorn.plugin.common.MethodChannel;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* JADX INFO: loaded from: classes8.dex */
public class PlatformViewsChannel {
    private static final String TAG = "PlatformViewsChannel";
    private final MethodChannel channel;
    private PlatformViewsHandler handler;

    public interface PlatformViewsHandler {
        void clearFocus(int i);

        void createAndroidViewForPlatformView(@NonNull PlatformViewCreationRequest platformViewCreationRequest);

        long createVirtualDisplayForPlatformView(@NonNull PlatformViewCreationRequest platformViewCreationRequest);

        void disposeAndroidViewForPlatformView(int i);

        void disposeVirtualDisplayForPlatformView(int i);

        void onTouch(@NonNull PlatformViewTouch platformViewTouch);

        void resizePlatformView(@NonNull PlatformViewResizeRequest platformViewResizeRequest, @NonNull Runnable runnable);

        void setDirection(int i, int i2);
    }

    public static void preloadClass() {
    }

    public PlatformViewsChannel(UnicornExecutor unicornExecutor) {
        this.channel = new MethodChannel(unicornExecutor, "unicorn/platform_views", JSONMethodCodec.INSTANCE);
    }

    public void setPlatformViewsHandler(@Nullable PlatformViewsHandler platformViewsHandler) {
        this.handler = platformViewsHandler;
    }

    public MethodChannel getMethodChannel() {
        return this.channel;
    }

    public void invokeJSEvent(int i, String str, @Nullable Object obj) {
        HashMap map = new HashMap();
        map.put("viewId", Integer.valueOf(i));
        if (obj != null) {
            map.put(AtomString.ATOM_arguments, obj);
        }
        this.channel.invokeMethod(str, map);
    }

    public void invokeJSEvent(int i, String str, @Nullable Object obj, @Nullable MethodChannel.Result result) {
        HashMap map = new HashMap();
        map.put("viewId", Integer.valueOf(i));
        if (obj != null) {
            map.put(AtomString.ATOM_arguments, obj);
        }
        this.channel.invokeMethod(str, map, result);
    }

    public static class PlatformViewCreationRequest {
        public final int direction;
        public final double logicalHeight;
        public final double logicalWidth;

        @Nullable
        public final ByteBuffer params;
        public final int viewId;

        @NonNull
        public final String viewType;

        public PlatformViewCreationRequest(int i, @NonNull String str, double d, double d2, int i2, @Nullable ByteBuffer byteBuffer) {
            this.viewId = i;
            this.viewType = str;
            this.logicalWidth = d;
            this.logicalHeight = d2;
            this.direction = i2;
            this.params = byteBuffer;
        }
    }

    public static class PlatformViewResizeRequest {
        public final double newLogicalHeight;
        public final double newLogicalWidth;
        public final int viewId;

        public PlatformViewResizeRequest(int i, double d, double d2) {
            this.viewId = i;
            this.newLogicalWidth = d;
            this.newLogicalHeight = d2;
        }
    }

    public static class PlatformViewTouch {
        public final int action;
        public final int buttonState;
        public final int deviceId;

        @NonNull
        public final Number downTime;
        public final int edgeFlags;

        @NonNull
        public final Number eventTime;
        public final int flags;
        public final int metaState;
        public final long motionEventId;
        public final int pointerCount;

        @NonNull
        public final Object rawPointerCoords;

        @NonNull
        public final Object rawPointerPropertiesList;
        public final int source;
        public final int viewId;
        public final float xPrecision;
        public final float yPrecision;

        public PlatformViewTouch(int i, @NonNull Number number, @NonNull Number number2, int i2, int i3, @NonNull Object obj, @NonNull Object obj2, int i4, int i5, float f, float f2, int i6, int i7, int i8, int i9, long j) {
            this.viewId = i;
            this.downTime = number;
            this.eventTime = number2;
            this.action = i2;
            this.pointerCount = i3;
            this.rawPointerPropertiesList = obj;
            this.rawPointerCoords = obj2;
            this.metaState = i4;
            this.buttonState = i5;
            this.xPrecision = f;
            this.yPrecision = f2;
            this.deviceId = i6;
            this.edgeFlags = i7;
            this.source = i8;
            this.flags = i9;
            this.motionEventId = j;
        }
    }
}
