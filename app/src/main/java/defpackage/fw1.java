package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class fw1 extends Error {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fw1(String str) {
        super(str);
        k61.e(str, "message");
    }

    public /* synthetic */ fw1(String str, int i, qc0 qc0Var) {
        this((i & 1) != 0 ? "An operation is not implemented." : str);
    }
}
