package anet.channel.strategy;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SchemeGuesser {
    public final ConcurrentHashMap<String, String> guessSchemeMap = new ConcurrentHashMap<>();
    public boolean enabled = true;

    public static class holder {
        public static SchemeGuesser instance = new SchemeGuesser();
    }

    public static SchemeGuesser getInstance() {
        return holder.instance;
    }

    public void setEnabled(boolean z) {
        this.enabled = z;
    }

    public String guessScheme(String str) {
        if (!this.enabled) {
            return null;
        }
        String str2 = this.guessSchemeMap.get(str);
        if (str2 != null) {
            return str2;
        }
        this.guessSchemeMap.put(str, "https");
        return "https";
    }

    public void onSslFail(String str) {
        this.guessSchemeMap.put(str, "http");
    }
}
