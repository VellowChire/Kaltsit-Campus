package io.unicorn.embedding.engine.systemchannels;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.unicorn.Log;
import io.unicorn.embedding.engine.FlutterJNI;
import io.unicorn.embedding.engine.script.UnicornExecutor;
import io.unicorn.plugin.common.BasicMessageChannel;
import io.unicorn.plugin.common.JSONMessageCodec;
import io.unicorn.view.AccessibilityBridge;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class AccessibilityChannel {
    private static final String TAG = "AccessibilityChannel";

    @NonNull
    public final BasicMessageChannel<Object> channel;

    @NonNull
    public final FlutterJNI flutterJNI;

    @Nullable
    private AccessibilityMessageHandler handler;

    @VisibleForTesting
    final BasicMessageChannel.MessageHandler<Object> parsingMessageHandler;

    public interface AccessibilityMessageHandler extends FlutterJNI.AccessibilityDelegate {
        void announce(@NonNull String str);

        void onFocus(int i);

        void onLongPress(int i);

        void onTap(int i);

        void onTooltip(@NonNull String str);
    }

    public AccessibilityChannel(@NonNull UnicornExecutor unicornExecutor, @NonNull FlutterJNI flutterJNI) {
        MessageHandler messageHandler = new MessageHandler(this);
        this.parsingMessageHandler = messageHandler;
        BasicMessageChannel<Object> basicMessageChannel = new BasicMessageChannel<>(unicornExecutor, "unicorn/accessibility", JSONMessageCodec.INSTANCE);
        this.channel = basicMessageChannel;
        basicMessageChannel.setMessageHandler(messageHandler);
        this.flutterJNI = flutterJNI;
    }

    public static void preloadClass() {
        MessageHandler.preloadClass();
    }

    public void onAndroidAccessibilityEnabled() {
        this.flutterJNI.setSemanticsEnabled(true);
    }

    public void onAndroidAccessibilityDisabled() {
        this.flutterJNI.setSemanticsEnabled(false);
    }

    public void setAccessibilityFeatures(int i) {
        this.flutterJNI.setAccessibilityFeatures(i);
    }

    public void dispatchSemanticsAction(int i, @NonNull AccessibilityBridge.Action action) {
        this.flutterJNI.dispatchSemanticsAction(i, action);
    }

    public void dispatchSemanticsAction(int i, @NonNull AccessibilityBridge.Action action, @Nullable Object obj) {
        this.flutterJNI.dispatchSemanticsAction(i, action, obj);
    }

    public void setAccessibilityMessageHandler(@Nullable AccessibilityMessageHandler accessibilityMessageHandler) {
        this.handler = accessibilityMessageHandler;
        this.flutterJNI.setAccessibilityDelegate(accessibilityMessageHandler);
    }

    public static class MessageHandler implements BasicMessageChannel.MessageHandler<Object> {
        private final AccessibilityChannel mChannel;

        public static void preloadClass() {
        }

        public MessageHandler(AccessibilityChannel accessibilityChannel) {
            this.mChannel = accessibilityChannel;
        }

        @Override // io.unicorn.plugin.common.BasicMessageChannel.MessageHandler
        public void onMessage(@Nullable Object obj, @NonNull BasicMessageChannel.Reply<Object> reply) {
            int i;
            String string;
            if (this.mChannel.handler == null) {
                reply.reply(null);
                return;
            }
            JSONObject jSONObject = (JSONObject) obj;
            try {
                String string2 = jSONObject.getString("type");
                i = jSONObject.getInt("nodeId");
                string = jSONObject.getString("message");
                Log.m86431v(AccessibilityChannel.TAG, "Received " + string2 + " message.");
                string2.hashCode();
                switch (string2) {
                    case "tooltip":
                        if (string != null) {
                            this.mChannel.handler.onTooltip(string);
                            break;
                        }
                        break;
                    case "announce":
                        if (string != null) {
                            this.mChannel.handler.announce(string);
                            break;
                        }
                        break;
                    case "tap":
                        this.mChannel.handler.onTap(i);
                        break;
                    case "focus":
                        this.mChannel.handler.onFocus(i);
                        break;
                    case "longPress":
                        this.mChannel.handler.onLongPress(i);
                        break;
                }
                reply.reply(null);
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }
}
