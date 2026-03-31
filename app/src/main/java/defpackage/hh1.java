package defpackage;

import defpackage.eh1;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class hh1 implements gh1 {
    hh1() {
    }

    private static int i(int i, Object obj, Object obj2) {
        fh1 fh1Var = (fh1) obj;
        eh1 eh1Var = (eh1) obj2;
        int i2 = 0;
        if (fh1Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry entry : fh1Var.entrySet()) {
            i2 += eh1Var.a(i, entry.getKey(), entry.getValue());
        }
        return i2;
    }

    private static fh1 j(Object obj, Object obj2) {
        fh1 fh1Var = (fh1) obj;
        fh1 fh1Var2 = (fh1) obj2;
        if (!fh1Var2.isEmpty()) {
            if (!fh1Var.p()) {
                fh1Var = fh1Var.s();
            }
            fh1Var.r(fh1Var2);
        }
        return fh1Var;
    }

    @Override // defpackage.gh1
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // defpackage.gh1
    public Object b(Object obj) {
        ((fh1) obj).q();
        return obj;
    }

    @Override // defpackage.gh1
    public eh1.a c(Object obj) {
        return ((eh1) obj).c();
    }

    @Override // defpackage.gh1
    public Map d(Object obj) {
        return (fh1) obj;
    }

    @Override // defpackage.gh1
    public Object e(Object obj) {
        return fh1.k().s();
    }

    @Override // defpackage.gh1
    public int f(int i, Object obj, Object obj2) {
        return i(i, obj, obj2);
    }

    @Override // defpackage.gh1
    public boolean g(Object obj) {
        return !((fh1) obj).p();
    }

    @Override // defpackage.gh1
    public Map h(Object obj) {
        return (fh1) obj;
    }
}
