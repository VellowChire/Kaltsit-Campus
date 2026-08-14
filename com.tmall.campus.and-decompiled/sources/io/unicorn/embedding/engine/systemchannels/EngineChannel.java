package io.unicorn.embedding.engine.systemchannels;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.bindingx.DXBindingXConstant;
import com.taobao.android.weex.WeexExternalEvent;
import com.taobao.android.weex_framework.p1469ui.GestureStateListener;
import com.taobao.android.weex_framework.p1469ui.IRenderComponent;
import io.unicorn.Log;
import io.unicorn.plugin.common.BinaryMessenger;
import io.unicorn.plugin.common.JSONMethodCodec;
import io.unicorn.plugin.common.MethodCall;
import io.unicorn.plugin.common.MethodChannel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class EngineChannel {
    private static final String TAG = "EngineChannel";

    @NonNull
    public final MethodChannel channel;

    @Nullable
    private GestureStateListener gestureMessageHandler;
    private List<IRenderComponent.GestureEventListener> gestureStateListeners = new ArrayList();
    private IRenderComponent.OverscrollListener overscrollListener;

    @NonNull
    final MethodChannel.MethodCallHandler parsingMethodCallHandler;

    public EngineChannel(@NonNull BinaryMessenger binaryMessenger) {
        MethodCallHandlerImpl methodCallHandlerImpl = new MethodCallHandlerImpl(this);
        this.parsingMethodCallHandler = methodCallHandlerImpl;
        MethodChannel methodChannel = new MethodChannel(binaryMessenger, "unicorn/engine_events", JSONMethodCodec.INSTANCE);
        this.channel = methodChannel;
        methodChannel.setMethodCallHandler(methodCallHandlerImpl);
    }

    public static void preloadClass() {
        MethodCallHandlerImpl.preloadClass();
    }

    public void setEventConsumptionMode(boolean z, GestureStateListener gestureStateListener, IRenderComponent.GestureEventListener gestureEventListener) {
        Log.m86431v(TAG, "Sending message to set consumption mode '" + z + DXBindingXConstant.SINGLE_QUOTE);
        this.gestureMessageHandler = gestureStateListener;
        if (gestureEventListener != null) {
            this.gestureStateListeners.add(gestureEventListener);
        }
        this.channel.invokeMethod("setConsumptionMode", Integer.valueOf(z ? 1 : 0));
    }

    public void setOnOverscrollListener(IRenderComponent.OverscrollListener overscrollListener) {
        if (overscrollListener != null) {
            this.overscrollListener = overscrollListener;
            this.channel.invokeMethod("handleOverscroll", Boolean.TRUE);
        }
    }

    public void clear() {
        this.gestureMessageHandler = null;
        this.gestureStateListeners.clear();
        this.overscrollListener = null;
    }

    public void forceBeginFrame() {
        this.channel.invokeMethod("forceBeginFrame", null);
    }

    public void stopListScroll() {
        this.channel.invokeMethod("StopListScroll", null);
    }

    public void refreshPixelCheckTime() {
        this.channel.invokeMethod("refreshPixelCheckTime", null);
    }

    public void stopPixelCheck() {
        this.channel.invokeMethod("stopPixelCheck", null);
    }

    public void dispatchExternalEvent(@NonNull WeexExternalEvent weexExternalEvent) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", weexExternalEvent.getType().value());
            jSONObject.put("x", weexExternalEvent.getX());
            jSONObject.put("y", weexExternalEvent.getY());
            jSONObject.put("width", weexExternalEvent.getWidth());
            jSONObject.put("height", weexExternalEvent.getHeight());
            jSONObject.put("eventType", weexExternalEvent.getExternalEventType().value());
            jSONObject.put("timeStamp", weexExternalEvent.getTimeStamp() * 1000);
            this.channel.invokeMethod("external.event", jSONObject);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void invokeMethod(@NonNull String str, @Nullable Object obj) {
        this.channel.invokeMethod(str, obj);
    }

    public static class MethodCallHandlerImpl implements MethodChannel.MethodCallHandler {
        private final EngineChannel channel;

        public static void preloadClass() {
        }

        public MethodCallHandlerImpl(EngineChannel engineChannel) {
            this.channel = engineChannel;
        }

        @Override // io.unicorn.plugin.common.MethodChannel.MethodCallHandler
        public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
            String str = methodCall.method;
            Object obj = methodCall.arguments;
            Log.m86429i(EngineChannel.TAG, "Received '" + str + "' message.");
            if (this.channel.gestureMessageHandler != null && "gestureState".equals(str) && (obj instanceof JSONObject)) {
                try {
                    this.channel.gestureMessageHandler.onGestureState(((JSONObject) obj).getBoolean("gestureState"));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            if (this.channel.gestureStateListeners != null && "gestureState".equals(str) && (obj instanceof JSONObject)) {
                try {
                    Iterator it = this.channel.gestureStateListeners.iterator();
                    while (it.hasNext()) {
                        ((IRenderComponent.GestureEventListener) it.next()).gestureResult(((JSONObject) obj).getBoolean("gestureState"), ((JSONObject) obj).getString("acceptGestureType"));
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
            }
            if (this.channel.overscrollListener != null && "onOverscroll".equals(str) && (obj instanceof JSONObject)) {
                try {
                    this.channel.overscrollListener.onOverscroll(((JSONObject) obj).getDouble("value"), ((JSONObject) obj).getDouble("velocity"), ((JSONObject) obj).getString("axis"), ((JSONObject) obj).getJSONObject("contentOffset"));
                } catch (JSONException e3) {
                    e3.printStackTrace();
                }
            }
        }
    }
}
