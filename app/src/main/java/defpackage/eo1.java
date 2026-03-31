package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class eo1 extends na0 {
    public eo1() {
        super(null, 1, null);
    }

    private final void r(b32 b32Var, int i) {
        int i2 = i + 1;
        long a = b32Var.a(j()[i], j()[i2]);
        j()[i] = Float.intBitsToFloat((int) (a >> 32));
        j()[i2] = Float.intBitsToFloat((int) (a & 4294967295L));
    }

    public final void q(b32 b32Var) {
        k61.e(b32Var, "f");
        r(b32Var, 0);
        r(b32Var, 2);
        r(b32Var, 4);
        r(b32Var, 6);
    }
}
