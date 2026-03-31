package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class ma3 extends Exception {
    private final String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ma3(String str) {
        super(str);
        k61.e(str, "message");
        this.m = str;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.m;
    }
}
