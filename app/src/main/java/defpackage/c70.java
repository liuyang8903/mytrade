package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class c70 extends RuntimeException {
    private final String m;

    public c70(String str) {
        this.m = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.m;
    }

    public /* synthetic */ c70(String str, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? null : str);
    }
}
