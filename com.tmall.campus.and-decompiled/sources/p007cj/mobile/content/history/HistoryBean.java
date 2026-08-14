package p007cj.mobile.content.history;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class HistoryBean {
    public String date;
    public String day;
    public String e_id;
    public List<HistoryBean> list;
    public String title;

    public HistoryBean() {
    }

    public String getDate() {
        return this.date;
    }

    public String getDay() {
        return this.day;
    }

    public String getE_id() {
        return this.e_id;
    }

    public List<HistoryBean> getList() {
        return this.list;
    }

    public String getTitle() {
        return this.title;
    }

    public void setDate(String str) {
        this.date = str;
    }

    public void setDay(String str) {
        this.day = str;
    }

    public void setE_id(String str) {
        this.e_id = str;
    }

    public void setList(List<HistoryBean> list) {
        this.list = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public HistoryBean(String str, List<HistoryBean> list) {
        this.date = str;
        this.list = list;
    }
}
