package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONPathSegment;
import com.alibaba.fastjson2.util.Fnv;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class JSONPathParser {
    public final boolean dollar;
    public final JSONReader jsonReader;
    public final String path;

    public JSONPathParser(String str) {
        this.path = str;
        JSONReader jSONReaderM1909of = JSONReader.m1909of(str, JSONPath.PARSE_CONTEXT);
        this.jsonReader = jSONReaderM1909of;
        char c = jSONReaderM1909of.f4403ch;
        if (c == '-') {
            throw new JSONException("not support '-'");
        }
        if (c == '$') {
            jSONReaderM1909of.next();
            this.dollar = true;
        } else {
            this.dollar = false;
        }
    }

    public JSONPath parse() {
        JSONPathSegment property;
        if (this.dollar && this.jsonReader.f4403ch == 26) {
            return JSONPath.ROOT;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            JSONReader jSONReader = this.jsonReader;
            char c = jSONReader.f4403ch;
            if (c != 26) {
                if (c == '.') {
                    jSONReader.next();
                    property = parseProperty();
                } else if (c == '[') {
                    property = parseArrayAccess();
                } else if ((c >= 'a' && c <= 'z') || ((c >= 'A' && c <= 'Z') || c == '_')) {
                    property = parseProperty();
                } else if (c == '@') {
                    jSONReader.next();
                    property = JSONPathSegment.SelfSegment.INSTANCE;
                } else {
                    throw new JSONException("not support " + c);
                }
                arrayList.add(property);
            } else {
                return new JSONPath(this.path, arrayList, false, false);
            }
        }
    }

    public final JSONPathSegment parseArrayAccess() {
        JSONPathSegment jSONPathSegmentName;
        this.jsonReader.next();
        JSONReader jSONReader = this.jsonReader;
        char c = jSONReader.f4403ch;
        if (c == '\"' || c == '\'') {
            String string = jSONReader.readString();
            if (this.jsonReader.current() == ']') {
                jSONPathSegmentName = new JSONPathSegmentName(string, Fnv.hashCode64(string));
            } else {
                if (this.jsonReader.isString()) {
                    throw new JSONException("not support multi name");
                }
                throw new JSONException("TODO : " + this.jsonReader.current());
            }
        } else if (c != '*') {
            switch (c) {
                case '0':
                case '1':
                case '2':
                case '3':
                case '4':
                case '5':
                case '6':
                case '7':
                case '8':
                case '9':
                    int int32Value = jSONReader.readInt32Value();
                    JSONReader jSONReader2 = this.jsonReader;
                    if (jSONReader2.f4403ch == ':') {
                        throw new JSONException("not support range index ':'");
                    }
                    if (jSONReader2.isNumber()) {
                        throw new JSONException("not support");
                    }
                    jSONPathSegmentName = JSONPathSegmentIndex.m1907of(int32Value);
                    break;
                    break;
                case ':':
                    throw new JSONException("not support range index ':'");
                default:
                    throw new JSONException("TODO : " + this.jsonReader.current());
            }
        } else {
            throw new JSONException("not support *");
        }
        if (this.jsonReader.nextIfArrayEnd()) {
            return jSONPathSegmentName;
        }
        throw new JSONException(this.jsonReader.info("jsonpath syntax error"));
    }

    public final JSONPathSegment parseProperty() {
        JSONReader jSONReader = this.jsonReader;
        char c = jSONReader.f4403ch;
        if (c == '*') {
            throw new JSONException("not support *");
        }
        if (c == '.') {
            throw new JSONException("not support jsonpath ..");
        }
        long fieldNameHashCodeUnquote = jSONReader.readFieldNameHashCodeUnquote();
        String fieldName = this.jsonReader.getFieldName();
        if (this.jsonReader.f4403ch == '(') {
            throw new JSONException("not support jsonpath function");
        }
        return new JSONPathSegmentName(fieldName, fieldNameHashCodeUnquote);
    }
}
