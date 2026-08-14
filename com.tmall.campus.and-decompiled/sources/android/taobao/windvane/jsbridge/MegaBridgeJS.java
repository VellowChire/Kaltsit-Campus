package android.taobao.windvane.jsbridge;

import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.util.TaoLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MegaBridgeJS.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m86442d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0004R\u001b\u0010\t\u001a\u00020\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\u0004¨\u0006\f"}, m86443d2 = {"Landroid/taobao/windvane/jsbridge/MegaBridgeJS;", "", "", "getMegaBridgeJS", "()Ljava/lang/String;", "getMegaBridgeJSInternal", "LAZY_BRIDGE_JS$delegate", "Lkotlin/Lazy;", "getLAZY_BRIDGE_JS", "LAZY_BRIDGE_JS", "<init>", "()V", "windvane_core_release"}, m86444k = 1, m86445mv = {1, 4, 1})
public final class MegaBridgeJS {

    @NotNull
    public static final MegaBridgeJS INSTANCE = new MegaBridgeJS();

    /* JADX INFO: renamed from: LAZY_BRIDGE_JS$delegate, reason: from kotlin metadata */
    public static final Lazy LAZY_BRIDGE_JS = LazyKt__LazyJVMKt.lazy(new Function0<String>() { // from class: android.taobao.windvane.jsbridge.MegaBridgeJS$LAZY_BRIDGE_JS$2
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return MegaBridgeJS.INSTANCE.getMegaBridgeJSInternal();
        }
    });

    public final String getLAZY_BRIDGE_JS() {
        return (String) LAZY_BRIDGE_JS.getValue();
    }

    @JvmStatic
    @NotNull
    public static final String getMegaBridgeJS() {
        return INSTANCE.getLAZY_BRIDGE_JS();
    }

    public final String getMegaBridgeJSInternal() {
        boolean z = WVCommonConfig.commonConfig.enableNewMegaJSBridge;
        TaoLog.m22i("WindVane/Bridge", "enableNewMegaJSBridge: " + z);
        if (z) {
            return "\n    // Build Time: 2/7/2025, 4:35:26 PM\n    !function(){function n(t){return n=\"function\"==typeof Symbol&&\"symbol\"==typeof Symbol.iterator?function(n){return typeof n}:function(n){return n&&\"function\"==typeof Symbol&&n.constructor===Symbol&&n!==Symbol.prototype?\"symbol\":typeof n},n(t)}!function(t,o,i){var a=new Map,e=0,_=\"object\"===n(t.ucweb)&&\"object\"===n(t.__windvane_async__)&&\"function\"==typeof t.__windvane_async__.invokeNativeMethod&&void 0===t.__windvane_async__.onmessage,c=null!==(o=null==t||null===(i=t.performance)||void 0===i||null===(i=i.timing)||void 0===i?void 0:i.navigationStart)&&void 0!==o?o:Math.floor(65536*Math.random());function r(n,o,i,_){var r=\"cb_\".concat(c,\"_\").concat(e++);a.set(r,_);var l={ability:n,action:o,options:i,token:r};t.__windvane_async__.invokeNativeMethod(\"WVMega\",\"call\",JSON.stringify(l),r)}_&&(t.__windvane_async__.onmessage=function(n,t,o,i){var e=a.get(o);\"function\"==typeof e&&(\"string\"==typeof t&&(t=JSON.parse(t)),e(t.data),i||a.delete(o))}),t.__megability_bridge__={asyncCall:function(n,o,i,a){if(_)return r(n,o,i,a);\"string\"!=typeof i&&(i=JSON.stringify(i)),t.__windvane__.call(\"WVMega.call\",{ability:n,action:o,options:i},(function(n){var t=n.data;\"function\"==typeof a&&a(t)}),(function(n){var t=n.data;\"function\"==typeof a&&a(t)}))},syncCall:function(n,t,o){\"string\"!=typeof o&&(o=JSON.stringify(o));var i=__sync_mega__.nativeCall(n,t,o);try{i=JSON.parse(i)}catch(n){console.log(\"syncCall parse data error: \"+i)}return i}},t.__megability_bridge__.shouldUseNewAsyncCall=_,t.__megability_bridge__.sessionId=c}(window)}();\n    ";
        }
        return "\n        (function(win){win.__megability_bridge__={asyncCall:function asyncCall(a,b,c,d){if(typeof c!==\"string\"){c=JSON.stringify(c)}win.__windvane__.call(\"WVMega.call\",{ability:a,action:b,options:c},function(res){var data=res[\"data\"];if(typeof d===\"function\"){d(data)}},function(res){var data=res[\"data\"];if(typeof d===\"function\"){d(data)}})},syncCall:function syncCall(a,b,c){if(typeof c!==\"string\"){c=JSON.stringify(c)}var res=__sync_mega__.nativeCall(a,b,c);try{res=JSON.parse(res)}catch(e){console.log(\"syncCall parse data error: \"+res)}return res}}})(window);\n    ";
    }
}
