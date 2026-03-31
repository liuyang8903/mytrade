package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class o61 extends RuntimeException {
    private final String m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o61(String str) {
        super("Value of _fz_uniq parameter is invalid: [" + str + "]");
        k61.e(str, "uniq");
        this.m = str;
    }
}
