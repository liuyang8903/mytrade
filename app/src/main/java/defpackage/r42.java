package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class r42 {
    private a a;
    private Object b;
    private String c;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public enum a {
        LOADING,
        SUCCESS,
        ERROR,
        NOT_MODIFIED
    }

    private r42(a aVar, Object obj, String str) {
        this.a = aVar;
        this.b = obj;
        this.c = str;
    }

    public static r42 a() {
        return b(null);
    }

    public static r42 b(String str) {
        return c(str, null);
    }

    public static r42 c(String str, Object obj) {
        return new r42(a.ERROR, obj, str);
    }

    public static r42 g() {
        return h(null);
    }

    public static r42 h(Object obj) {
        return new r42(a.LOADING, obj, null);
    }

    public static r42 i(Object obj) {
        return new r42(a.SUCCESS, obj, null);
    }

    public Object d() {
        return this.b;
    }

    public String e() {
        return this.c;
    }

    public a f() {
        return this.a;
    }

    public String toString() {
        return "Resource{status=" + this.a + ", data=" + this.b + ", error=" + this.c + '}';
    }
}
