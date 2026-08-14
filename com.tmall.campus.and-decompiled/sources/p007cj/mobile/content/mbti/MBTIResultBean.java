package p007cj.mobile.content.mbti;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MBTIResultBean {
    public String alphabet;
    public List<Characteristic> characteristic;
    public List<String> desc;
    public String occupation;
    public List<String> summarize;

    public static class Characteristic {
        public List<String> desc;
        public String title;

        public List<String> getDesc() {
            return this.desc;
        }

        public String getTitle() {
            return this.title;
        }

        public void setDesc(List<String> list) {
            this.desc = list;
        }

        public void setTitle(String str) {
            this.title = str;
        }
    }

    public String getAlphabet() {
        return this.alphabet;
    }

    public List<Characteristic> getCharacteristic() {
        return this.characteristic;
    }

    public List<String> getDesc() {
        return this.desc;
    }

    public String getOccupation() {
        return this.occupation;
    }

    public List<String> getSummarize() {
        return this.summarize;
    }

    public void setAlphabet(String str) {
        this.alphabet = str;
    }

    public void setCharacteristic(List<Characteristic> list) {
        this.characteristic = list;
    }

    public void setDesc(List<String> list) {
        this.desc = list;
    }

    public void setOccupation(String str) {
        this.occupation = str;
    }

    public void setSummarize(List<String> list) {
        this.summarize = list;
    }
}
