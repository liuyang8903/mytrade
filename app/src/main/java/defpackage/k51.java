package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class k51 {
    public abstract j51 a(String str);

    public final j51 b(String str) {
        k61.e(str, "className");
        j51 a = a(str);
        return a == null ? l51.a(str) : a;
    }
}
