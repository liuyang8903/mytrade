package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class xl1 {
    protected abstract ag0 a();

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
