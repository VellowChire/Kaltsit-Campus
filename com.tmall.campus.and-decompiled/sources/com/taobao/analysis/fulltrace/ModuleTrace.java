package com.taobao.analysis.fulltrace;

import android.util.Pair;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class ModuleTrace {
    public static final List<String> DEFAULT_STAGES;
    public static Map<String, List<String>> moduleStages = new HashMap();
    public JSONObject json;
    public String name;
    public String tag;
    public Map<String, Pair<Long, Long>> stages = new HashMap();
    public boolean finished = false;
    public boolean forceCommit = false;

    static {
        ArrayList arrayList = new ArrayList();
        DEFAULT_STAGES = arrayList;
        arrayList.add("process");
        arrayList.add(AtomString.ATOM_EXT_parse);
        arrayList.add("render");
    }

    public ModuleTrace(String str) {
        this.name = str;
    }

    public static void addModuleStages(String str, List<String> list) {
        moduleStages.put(str, list);
    }

    public boolean isFinished() {
        if (this.finished) {
            return true;
        }
        if (this.forceCommit) {
            setFinished(true);
            return true;
        }
        List<String> list = moduleStages.get(this.name);
        if (list == null) {
            list = DEFAULT_STAGES;
            addModuleStages(this.name, list);
        }
        if (this.stages.size() < list.size()) {
            return false;
        }
        for (Pair<Long, Long> pair : this.stages.values()) {
            if (((Long) pair.first).longValue() <= 0 || ((Long) pair.second).longValue() <= 0) {
                return false;
            }
        }
        setFinished(true);
        return true;
    }

    public final void setFinished(boolean z) {
        this.finished = z;
        toJson();
    }

    public boolean isStageValid(String str) {
        List<String> list = moduleStages.get(this.name);
        if (list == null) {
            list = DEFAULT_STAGES;
            addModuleStages(this.name, list);
        }
        return list.contains(str);
    }

    public JSONObject toJson() {
        JSONObject jSONObject;
        if (this.finished && (jSONObject = this.json) != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("tag", this.tag);
            for (Map.Entry<String, Pair<Long, Long>> entry : this.stages.entrySet()) {
                Pair<Long, Long> value = entry.getValue();
                if (value != null && ((Long) value.first).longValue() > 0 && ((Long) value.second).longValue() > 0) {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("start", value.first);
                    jSONObject3.put("end", value.second);
                    jSONObject2.put(entry.getKey(), jSONObject3);
                }
            }
        } catch (Exception unused) {
        }
        this.json = jSONObject2;
        return jSONObject2;
    }
}
