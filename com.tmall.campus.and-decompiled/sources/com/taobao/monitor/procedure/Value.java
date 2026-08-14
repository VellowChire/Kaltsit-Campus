package com.taobao.monitor.procedure;

import android.os.SystemClock;
import android.text.TextUtils;
import com.taobao.monitor.procedure.model.Biz;
import com.taobao.monitor.procedure.model.Event;
import com.taobao.monitor.procedure.model.Stage;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class Value {
    public Map<String, Biz> bizIndex;
    public List<Biz> bizs;
    public Map<String, Integer> counters;
    public List<Event> events;
    public final boolean independent;
    public final boolean parentNeedStats;
    public Map<String, Object> properties;
    public String session;
    public final String simpleTopic;
    public List<Stage> stages;
    public Map<String, Object> statistics;
    public List<Map<String, Object>> subTasks;
    public List<Value> subValues;
    public final long timestamp = SystemClock.uptimeMillis();
    public final String topic;

    public Value(String str, boolean z, boolean z2) {
        int i;
        this.topic = str;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf != -1 && str.length() > (i = iLastIndexOf + 1)) {
            this.simpleTopic = str.substring(i);
        } else {
            this.simpleTopic = str;
        }
        this.independent = z;
        this.parentNeedStats = z2;
        initialize();
    }

    public final void initialize() {
        this.subValues = new LinkedList();
        this.subTasks = new LinkedList();
        this.events = new LinkedList();
        this.stages = new LinkedList();
        this.statistics = new ConcurrentHashMap();
        this.counters = new ConcurrentHashMap();
        this.properties = new ConcurrentHashMap();
        this.bizs = new LinkedList();
        this.bizIndex = new ConcurrentHashMap();
    }

    public String topic() {
        return this.topic;
    }

    public String simpleTopic() {
        return this.simpleTopic;
    }

    public Value addSession(String str) {
        this.session = str;
        return this;
    }

    public Value event(Event event) {
        if (event != null) {
            synchronized (this.events) {
                this.events.add(event);
            }
        }
        return this;
    }

    public Value stage(Stage stage) {
        if (stage != null) {
            synchronized (this.stages) {
                this.stages.add(stage);
            }
        }
        return this;
    }

    public Value addProperty(String str, Object obj) {
        if (obj != null && str != null) {
            this.properties.put(str, obj);
        }
        return this;
    }

    public Value addStatistic(String str, Object obj) {
        if (obj != null && str != null) {
            this.statistics.put(str, obj);
        }
        return this;
    }

    public Value addBiz(String str, Map<String, Object> map) {
        if (str != null) {
            Biz biz = this.bizIndex.get(str);
            if (biz == null) {
                biz = new Biz(str, map);
                this.bizIndex.put(str, biz);
                synchronized (this.bizs) {
                    this.bizs.add(biz);
                }
            }
            biz.addProperties(map);
        }
        return this;
    }

    public Value addBizAbTest(String str, Map<String, Object> map) {
        if (str != null) {
            Biz biz = this.bizIndex.get(str);
            if (biz == null) {
                biz = new Biz(str, null);
                this.bizIndex.put(str, biz);
                synchronized (this.bizs) {
                    this.bizs.add(biz);
                }
            }
            biz.addAbTest(map);
        }
        return this;
    }

    public Value addBizStage(String str, Map<String, Object> map) {
        if (str != null) {
            Biz biz = this.bizIndex.get(str);
            if (biz == null) {
                biz = new Biz(str, null);
                this.bizIndex.put(str, biz);
                synchronized (this.bizs) {
                    this.bizs.add(biz);
                }
            }
            biz.addStage(map);
        }
        return this;
    }

    public Value addSubTask(Map<String, Object> map) {
        if (map != null && this.subTasks.size() <= 200) {
            this.subTasks.add(map);
        }
        return this;
    }

    public Value addSubValue(Value value) {
        if (value != null) {
            String str = value.simpleTopic;
            if (TextUtils.isEmpty(str)) {
                return this;
            }
            Integer num = this.counters.get(str);
            if (num == null) {
                this.counters.put(str, 1);
            } else {
                this.counters.put(str, Integer.valueOf(num.intValue() + 1));
            }
            if (value.parentNeedStats) {
                Iterator<Stage> it = value.stages.iterator();
                while (it.hasNext()) {
                    char[] charArray = it.next().name().toCharArray();
                    char c = charArray[0];
                    if (c >= 'a') {
                        charArray[0] = (char) (c - ' ');
                    }
                    String str2 = str + String.valueOf(charArray);
                    Integer num2 = this.counters.get(str2);
                    if (num2 == null) {
                        this.counters.put(str2, 1);
                    } else {
                        this.counters.put(str2, Integer.valueOf(num2.intValue() + 1));
                    }
                }
            }
            synchronized (this.subValues) {
                try {
                    if (!value.independent) {
                        this.subValues.add(value);
                    }
                } finally {
                }
            }
        }
        return this;
    }

    public Value summary() {
        Value value = new Value(this.simpleTopic, this.independent, this.parentNeedStats);
        value.stages = this.stages;
        value.properties = this.properties;
        return value;
    }

    public String session() {
        return this.session;
    }

    public long timestamp() {
        return this.timestamp;
    }

    public List<Value> subValues() {
        return this.subValues;
    }

    public List<Map<String, Object>> subTasks() {
        return this.subTasks;
    }

    public List<Event> events() {
        return this.events;
    }

    public List<Stage> stages() {
        return this.stages;
    }

    public List<Biz> bizs() {
        return this.bizs;
    }

    public Map<String, Object> statistics() {
        return this.statistics;
    }

    public Map<String, Object> properties() {
        return this.properties;
    }

    public Map<String, Integer> counters() {
        return this.counters;
    }

    public String toString() {
        return this.topic;
    }
}
