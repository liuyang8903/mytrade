package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e40 implements s80 {
    public static final e40 m = new e40();

    private e40() {
    }

    @Override // defpackage.s80
    public f90 getContext() {
        throw new IllegalStateException("This continuation is already complete");
    }

    @Override // defpackage.s80
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete");
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
