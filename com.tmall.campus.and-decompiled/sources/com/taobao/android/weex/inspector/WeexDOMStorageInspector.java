package com.taobao.android.weex.inspector;

import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class WeexDOMStorageInspector {

    public interface DOMStorageResultCallback {
        void finished(JSONObject jSONObject);
    }

    public static void getDOMStorageItems(String str, boolean z, final DOMStorageResultCallback dOMStorageResultCallback) {
        if (z) {
            IMUSStorageAdapter storageAdapter = WeexAdapterFactory.getStorageAdapter();
            final int length = str.length();
            storageAdapter.getItems(str, new IMUSStorageAdapter.OnResultReceivedListener() { // from class: com.taobao.android.weex.inspector.WeexDOMStorageInspector.1
                /* JADX WARN: Type inference fix 'apply assigned field type' failed
                java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
                	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
                	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
                	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
                	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
                 */
                @Override // com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter.OnResultReceivedListener
                public void onReceived(Map<String, Object> map) {
                    JSONArray jSONArray = new JSONArray();
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        JSONArray jSONArray2 = new JSONArray();
                        jSONArray2.put(entry.getKey().substring(length));
                        jSONArray2.put(entry.getValue());
                        jSONArray.put(jSONArray2);
                    }
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put(AtomString.ATOM_EXT_entries, jSONArray);
                    } catch (JSONException unused) {
                    }
                    dOMStorageResultCallback.finished(jSONObject);
                }
            });
        } else {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(AtomString.ATOM_EXT_entries, new JSONArray());
            } catch (JSONException unused) {
            }
            dOMStorageResultCallback.finished(jSONObject);
        }
    }
}
