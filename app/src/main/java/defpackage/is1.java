package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class is1 {
    protected abstract ei0 a();

    public void b(int i) {
        a().n(Integer.valueOf(i));
        a().notifyDataSetChanged();
    }

    public void c() {
        d();
    }

    public final void d() {
        a().notifyDataSetChanged();
    }
}
