package io.unicorn.embedding.engine.script;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.plugin.common.BinaryMessenger;
import io.unicorn.plugin.common.StringCodec;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornExecutor implements BinaryMessenger {
    private static final String TAG = "ScriptExecutor";

    @NonNull
    private final BinaryMessenger binaryMessenger;

    @NonNull
    private final FlutterJNI flutterJNI;
    private final BinaryMessenger.BinaryMessageHandler isolateChannelMessageHandler;

    @Nullable
    private String isolateServiceId;

    @Nullable
    private IsolateServiceIdListener isolateServiceIdListener;

    @NonNull
    private final UnicornMessenger unicornMessenger;

    public interface IsolateServiceIdListener {
        void onIsolateServiceIdAvailable(@NonNull String str);
    }

    public UnicornExecutor(@NonNull FlutterJNI flutterJNI) {
        BinaryMessageHandlerImpl binaryMessageHandlerImpl = new BinaryMessageHandlerImpl(this);
        this.isolateChannelMessageHandler = binaryMessageHandlerImpl;
        this.flutterJNI = flutterJNI;
        UnicornMessenger unicornMessenger = new UnicornMessenger(flutterJNI);
        this.unicornMessenger = unicornMessenger;
        unicornMessenger.setMessageHandler("unicorn/isolate", binaryMessageHandlerImpl);
        this.binaryMessenger = new DefaultBinaryMessenger(unicornMessenger);
    }

    public static void preloadClass() {
        BinaryMessageHandlerImpl.preloadClass();
        DefaultBinaryMessenger.preloadClass();
    }

    public void onAttachedToJNI() {
        Log.m86431v(TAG, "Attached to JNI. Registering the platform message handler for this Dart execution context.");
        this.flutterJNI.setPlatformMessageHandler(this.unicornMessenger);
    }

    public void onDetachedFromJNI() {
        Log.m86431v(TAG, "Detached from JNI. De-registering the platform message handler for this Dart execution context.");
        this.flutterJNI.setPlatformMessageHandler(null);
    }

    @NonNull
    public BinaryMessenger getBinaryMessenger() {
        return this.binaryMessenger;
    }

    @UiThread
    public int getPendingChannelResponseCount() {
        return this.unicornMessenger.getPendingChannelResponseCount();
    }

    @Nullable
    public String getIsolateServiceId() {
        return this.isolateServiceId;
    }

    @Override // io.unicorn.plugin.common.BinaryMessenger
    public void send(@NonNull String str, @Nullable ByteBuffer byteBuffer) {
        this.binaryMessenger.send(str, byteBuffer);
    }

    @Override // io.unicorn.plugin.common.BinaryMessenger
    public void send(@NonNull String str, @Nullable ByteBuffer byteBuffer, @Nullable BinaryMessenger.BinaryReply binaryReply) {
        this.binaryMessenger.send(str, byteBuffer, binaryReply);
    }

    @Override // io.unicorn.plugin.common.BinaryMessenger
    public void setMessageHandler(@NonNull String str, @Nullable BinaryMessenger.BinaryMessageHandler binaryMessageHandler) {
        this.binaryMessenger.setMessageHandler(str, binaryMessageHandler);
    }

    public void setIsolateServiceIdListener(@Nullable IsolateServiceIdListener isolateServiceIdListener) {
        String str;
        this.isolateServiceIdListener = isolateServiceIdListener;
        if (isolateServiceIdListener == null || (str = this.isolateServiceId) == null) {
            return;
        }
        isolateServiceIdListener.onIsolateServiceIdAvailable(str);
    }

    public void notifyLowMemoryWarning() {
        if (this.flutterJNI.isAttached()) {
            this.flutterJNI.notifyLowMemoryWarning();
        }
    }

    public static class DefaultBinaryMessenger implements BinaryMessenger {
        private final UnicornMessenger messenger;

        public static void preloadClass() {
        }

        private DefaultBinaryMessenger(@NonNull UnicornMessenger unicornMessenger) {
            this.messenger = unicornMessenger;
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger
        @UiThread
        public void send(@NonNull String str, @Nullable ByteBuffer byteBuffer) {
            this.messenger.send(str, byteBuffer, null);
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger
        @UiThread
        public void send(@NonNull String str, @Nullable ByteBuffer byteBuffer, @Nullable BinaryMessenger.BinaryReply binaryReply) {
            this.messenger.send(str, byteBuffer, binaryReply);
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger
        @UiThread
        public void setMessageHandler(@NonNull String str, @Nullable BinaryMessenger.BinaryMessageHandler binaryMessageHandler) {
            this.messenger.setMessageHandler(str, binaryMessageHandler);
        }
    }

    public static class BinaryMessageHandlerImpl implements BinaryMessenger.BinaryMessageHandler {
        private final UnicornExecutor mExecutor;

        public static void preloadClass() {
        }

        public BinaryMessageHandlerImpl(UnicornExecutor unicornExecutor) {
            this.mExecutor = unicornExecutor;
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger.BinaryMessageHandler
        public void onMessage(ByteBuffer byteBuffer, BinaryMessenger.BinaryReply binaryReply) {
            this.mExecutor.isolateServiceId = StringCodec.INSTANCE.decodeMessage(byteBuffer);
            if (this.mExecutor.isolateServiceIdListener != null) {
                this.mExecutor.isolateServiceIdListener.onIsolateServiceIdAvailable(this.mExecutor.isolateServiceId);
            }
        }
    }
}
