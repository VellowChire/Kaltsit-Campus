package io.unicorn.plugin.common;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import io.unicorn.plugin.common.BinaryMessenger;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes8.dex */
public class MethodChannel {
    private static final String TAG = "MethodChannel#";
    private final MethodCodec codec;
    private final BinaryMessenger messenger;
    private final String name;

    public interface MethodCallHandler {
        @UiThread
        void onMethodCall(@NonNull MethodCall methodCall, @NonNull Result result);
    }

    public interface Result {
        @UiThread
        void error(String str, @Nullable String str2, @Nullable Object obj);

        @UiThread
        void notImplemented();

        @UiThread
        void success(@Nullable Object obj);
    }

    public MethodChannel(BinaryMessenger binaryMessenger, String str) {
        this(binaryMessenger, str, StandardMethodCodec.INSTANCE);
    }

    public MethodChannel(BinaryMessenger binaryMessenger, String str, MethodCodec methodCodec) {
        this.messenger = binaryMessenger;
        this.name = str;
        this.codec = methodCodec;
    }

    public static void preloadClass() {
        IncomingResultHandler.preloadClass();
        IncomingMethodCallHandler.preloadClass();
    }

    @UiThread
    public void invokeMethod(@NonNull String str, @Nullable Object obj) {
        invokeMethod(str, obj, null);
    }

    @UiThread
    public void invokeMethod(String str, @Nullable Object obj, @Nullable Result result) {
        this.messenger.send(this.name, this.codec.encodeMethodCall(new MethodCall(str, obj)), result == null ? null : new IncomingResultHandler(this, result));
    }

    @UiThread
    public void setMethodCallHandler(@Nullable MethodCallHandler methodCallHandler) {
        this.messenger.setMessageHandler(this.name, methodCallHandler == null ? null : new IncomingMethodCallHandler(this, methodCallHandler));
    }

    public void resizeChannelBuffer(int i) {
        BasicMessageChannel.resizeChannelBuffer(this.messenger, this.name, i);
    }

    public static final class IncomingResultHandler implements BinaryMessenger.BinaryReply {
        private final Result callback;
        private final MethodChannel channel;

        public static void preloadClass() {
        }

        public IncomingResultHandler(MethodChannel methodChannel, Result result) {
            this.channel = methodChannel;
            this.callback = result;
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger.BinaryReply
        @UiThread
        public void reply(ByteBuffer byteBuffer) {
            try {
                if (byteBuffer != null) {
                    try {
                        this.callback.success(this.channel.codec.decodeEnvelope(byteBuffer));
                    } catch (FlutterException e) {
                        this.callback.error(e.code, e.getMessage(), e.details);
                    }
                } else {
                    this.callback.notImplemented();
                }
            } catch (RuntimeException e2) {
                Log.e(MethodChannel.TAG + this.channel.name, "Failed to handle method call result", e2);
            }
        }
    }

    public static final class IncomingMethodCallHandler implements BinaryMessenger.BinaryMessageHandler {
        private final MethodChannel channel;
        private final MethodCallHandler handler;

        public static void preloadClass() {
        }

        public IncomingMethodCallHandler(MethodChannel methodChannel, MethodCallHandler methodCallHandler) {
            this.channel = methodChannel;
            this.handler = methodCallHandler;
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger.BinaryMessageHandler
        @UiThread
        public void onMessage(ByteBuffer byteBuffer, final BinaryMessenger.BinaryReply binaryReply) {
            try {
                this.handler.onMethodCall(this.channel.codec.decodeMethodCall(byteBuffer), new Result() { // from class: io.unicorn.plugin.common.MethodChannel.IncomingMethodCallHandler.1
                    @Override // io.unicorn.plugin.common.MethodChannel.Result
                    public void success(Object obj) {
                        binaryReply.reply(IncomingMethodCallHandler.this.channel.codec.encodeSuccessEnvelope(obj));
                    }

                    @Override // io.unicorn.plugin.common.MethodChannel.Result
                    public void error(String str, String str2, Object obj) {
                        binaryReply.reply(IncomingMethodCallHandler.this.channel.codec.encodeErrorEnvelope(str, str2, obj));
                    }

                    @Override // io.unicorn.plugin.common.MethodChannel.Result
                    public void notImplemented() {
                        binaryReply.reply(null);
                    }
                });
            } catch (RuntimeException e) {
                Log.e(MethodChannel.TAG + this.channel.name, "Failed to handle method call", e);
                binaryReply.reply(this.channel.codec.encodeErrorEnvelopeWithStacktrace("error", e.getMessage(), null, getStackTrace(e)));
            }
        }

        private String getStackTrace(Exception exc) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }
    }
}
