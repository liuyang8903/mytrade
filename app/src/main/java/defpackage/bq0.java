package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class bq0 extends Exception {
    protected bq0() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq0(String str) {
        super(str);
        x42.g(str, "Detail message must not be empty");
    }
}
