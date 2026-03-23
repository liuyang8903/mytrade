package defpackage;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class hv1 extends fv1 {
    private final Object c;

    public hv1(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // defpackage.fv1, defpackage.dv1
    public boolean a(Object obj) {
        boolean a;
        v11.e(obj, "instance");
        synchronized (this.c) {
            a = super.a(obj);
        }
        return a;
    }

    @Override // defpackage.fv1, defpackage.dv1
    public Object b() {
        Object b;
        synchronized (this.c) {
            b = super.b();
        }
        return b;
    }
}
