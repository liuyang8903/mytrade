package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class le2 {
    private a a;
    private Object b;
    private String c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public enum a {
        LOADING,
        SUCCESS,
        ERROR,
        NOT_MODIFIED
    }

    private le2(a aVar, Object obj, String str) {
        this.a = aVar;
        this.b = obj;
        this.c = str;
    }

    public static le2 a() {
        return b(null);
    }

    public static le2 b(String str) {
        return c(str, null);
    }

    public static le2 c(String str, Object obj) {
        return new le2(a.ERROR, obj, str);
    }

    public static le2 g() {
        return h(null);
    }

    public static le2 h(Object obj) {
        return new le2(a.LOADING, obj, null);
    }

    public static le2 i(Object obj) {
        return new le2(a.SUCCESS, obj, null);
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
