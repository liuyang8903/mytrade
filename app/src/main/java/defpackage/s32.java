package defpackage;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class s32 extends q32 {
    private final Object c;

    public s32(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // defpackage.q32, defpackage.o32
    public boolean a(Object obj) {
        boolean a;
        k61.e(obj, "instance");
        synchronized (this.c) {
            a = super.a(obj);
        }
        return a;
    }

    @Override // defpackage.q32, defpackage.o32
    public Object b() {
        Object b;
        synchronized (this.c) {
            b = super.b();
        }
        return b;
    }
}
