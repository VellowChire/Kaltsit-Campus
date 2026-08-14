package io.unicorn.embedding.engine.script;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.plugin.common.BinaryMessenger;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes8.dex */
public class UnicornMessenger implements BinaryMessenger, PlatformMessageHandler {
    private static final String TAG = "UnicornMessenger";

    @NonNull
    private final FlutterJNI flutterJNI;
    private int nextReplyId = 1;

    @NonNull
    private final Map<String, BinaryMessenger.BinaryMessageHandler> messageHandlers = new HashMap();

    @NonNull
    private final Map<Integer, BinaryMessenger.BinaryReply> pendingReplies = new HashMap();

    public static void preloadClass() {
    }

    public UnicornMessenger(@NonNull FlutterJNI flutterJNI) {
        this.flutterJNI = flutterJNI;
    }

    @Override // io.unicorn.plugin.common.BinaryMessenger
    public void setMessageHandler(@NonNull String str, @Nullable BinaryMessenger.BinaryMessageHandler binaryMessageHandler) {
        if (binaryMessageHandler == null) {
            Log.m86431v(TAG, "Removing handler for channel '" + str + DXBindingXConstant.SINGLE_QUOTE);
            this.messageHandlers.remove(str);
            return;
        }
        Log.m86431v(TAG, "Setting handler for channel '" + str + DXBindingXConstant.SINGLE_QUOTE);
        this.messageHandlers.put(str, binaryMessageHandler);
    }

    @Override // io.unicorn.plugin.common.BinaryMessenger
    @UiThread
    public void send(@NonNull String str, @NonNull ByteBuffer byteBuffer) {
        Log.m86431v(TAG, "Sending message over channel '" + str + DXBindingXConstant.SINGLE_QUOTE);
        send(str, byteBuffer, null);
    }

    @Override // io.unicorn.plugin.common.BinaryMessenger
    public void send(@NonNull String str, @Nullable ByteBuffer byteBuffer, @Nullable BinaryMessenger.BinaryReply binaryReply) {
        int i;
        Log.m86431v(TAG, "Sending message with callback over channel '" + str + DXBindingXConstant.SINGLE_QUOTE);
        if (binaryReply != null) {
            i = this.nextReplyId;
            this.nextReplyId = i + 1;
            this.pendingReplies.put(Integer.valueOf(i), binaryReply);
        } else {
            i = 0;
        }
        if (byteBuffer == null) {
            this.flutterJNI.dispatchEmptyPlatformMessage(str, i);
        } else {
            this.flutterJNI.dispatchPlatformMessage(str, byteBuffer, byteBuffer.position(), i);
        }
    }

    @Override // io.unicorn.embedding.engine.script.PlatformMessageHandler
    public void handleMessageFromScript(@NonNull String str, @Nullable byte[] bArr, int i) {
        Log.m86431v(TAG, "Received message from Dart over channel '" + str + DXBindingXConstant.SINGLE_QUOTE);
        BinaryMessenger.BinaryMessageHandler binaryMessageHandler = this.messageHandlers.get(str);
        if (binaryMessageHandler != null) {
            try {
                Log.m86431v(TAG, "Deferring to registered handler to process message.");
                binaryMessageHandler.onMessage(bArr == null ? null : ByteBuffer.wrap(bArr), new Reply(this.flutterJNI, i));
                return;
            } catch (Exception e) {
                Log.m86428e(TAG, "Uncaught exception in binary message listener", e);
                this.flutterJNI.invokePlatformMessageEmptyResponseCallback(i);
                return;
            }
        }
        Log.m86431v(TAG, "No registered handler for message. Responding to Dart with empty reply message.");
        this.flutterJNI.invokePlatformMessageEmptyResponseCallback(i);
    }

    @Override // io.unicorn.embedding.engine.script.PlatformMessageHandler
    public void handlePlatformMessageResponse(int i, @Nullable byte[] bArr) {
        Log.m86431v(TAG, "Received message reply from Dart.");
        BinaryMessenger.BinaryReply binaryReplyRemove = this.pendingReplies.remove(Integer.valueOf(i));
        if (binaryReplyRemove != null) {
            try {
                Log.m86431v(TAG, "Invoking registered callback for reply from Dart.");
                binaryReplyRemove.reply(bArr == null ? null : ByteBuffer.wrap(bArr));
            } catch (Exception e) {
                Log.m86428e(TAG, "Uncaught exception in binary message reply handler", e);
            }
        }
    }

    @UiThread
    public int getPendingChannelResponseCount() {
        return this.pendingReplies.size();
    }

    public static class Reply implements BinaryMessenger.BinaryReply {
        private final AtomicBoolean done = new AtomicBoolean(false);

        @NonNull
        private final FlutterJNI flutterJNI;
        private final int replyId;

        public Reply(@NonNull FlutterJNI flutterJNI, int i) {
            this.flutterJNI = flutterJNI;
            this.replyId = i;
        }

        @Override // io.unicorn.plugin.common.BinaryMessenger.BinaryReply
        public void reply(@Nullable ByteBuffer byteBuffer) {
            if (this.done.getAndSet(true)) {
                throw new IllegalStateException("Reply already submitted");
            }
            if (byteBuffer == null) {
                this.flutterJNI.invokePlatformMessageEmptyResponseCallback(this.replyId);
            } else {
                this.flutterJNI.invokePlatformMessageResponseCallback(this.replyId, byteBuffer, byteBuffer.position());
            }
        }
    }
}
