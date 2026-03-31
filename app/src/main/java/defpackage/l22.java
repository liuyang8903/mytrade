package defpackage;

import androidx.recyclerview.widget.e;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class l22 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends e.b {
        final /* synthetic */ k22 a;
        final /* synthetic */ k22 b;
        final /* synthetic */ e.f c;
        final /* synthetic */ int d;
        final /* synthetic */ int e;

        a(k22 k22Var, k22 k22Var2, e.f fVar, int i, int i2) {
            this.a = k22Var;
            this.b = k22Var2;
            this.c = fVar;
            this.d = i;
            this.e = i2;
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean a(int i, int i2) {
            Object item = this.a.getItem(i);
            Object item2 = this.b.getItem(i2);
            if (item == item2) {
                return true;
            }
            return this.c.a(item, item2);
        }

        @Override // androidx.recyclerview.widget.e.b
        public boolean b(int i, int i2) {
            Object item = this.a.getItem(i);
            Object item2 = this.b.getItem(i2);
            if (item == item2) {
                return true;
            }
            return this.c.b(item, item2);
        }

        @Override // androidx.recyclerview.widget.e.b
        public Object c(int i, int i2) {
            Object item = this.a.getItem(i);
            Object item2 = this.b.getItem(i2);
            return item == item2 ? Boolean.TRUE : this.c.c(item, item2);
        }

        @Override // androidx.recyclerview.widget.e.b
        public int d() {
            return this.e;
        }

        @Override // androidx.recyclerview.widget.e.b
        public int e() {
            return this.d;
        }
    }

    public static final j22 a(k22 k22Var, k22 k22Var2, e.f fVar) {
        k61.e(k22Var, "<this>");
        k61.e(k22Var2, "newList");
        k61.e(fVar, "diffCallback");
        a aVar = new a(k22Var, k22Var2, fVar, k22Var.a(), k22Var2.a());
        boolean z = true;
        e.C0035e c = e.c(aVar, true);
        k61.d(c, "PlaceholderPaddedList<T>…    },\n        true\n    )");
        Iterable j = jc2.j(0, k22Var.a());
        if (!(j instanceof Collection) || !((Collection) j).isEmpty()) {
            Iterator it = j.iterator();
            while (it.hasNext()) {
                if (c.b(((z51) it).nextInt()) != -1) {
                    break;
                }
            }
        }
        z = false;
        return new j22(c, z);
    }

    public static final void b(k22 k22Var, jc1 jc1Var, k22 k22Var2, j22 j22Var) {
        k61.e(k22Var, "<this>");
        k61.e(jc1Var, "callback");
        k61.e(k22Var2, "newList");
        k61.e(j22Var, "diffResult");
        if (j22Var.b()) {
            k02.a.a(k22Var, k22Var2, jc1Var, j22Var);
        } else {
            sg0.a.b(jc1Var, k22Var, k22Var2);
        }
    }

    public static final int c(k22 k22Var, j22 j22Var, k22 k22Var2, int i) {
        int b;
        k61.e(k22Var, "<this>");
        k61.e(j22Var, "diffResult");
        k61.e(k22Var2, "newList");
        if (!j22Var.b()) {
            return jc2.g(i, jc2.j(0, k22Var2.d()));
        }
        int b2 = i - k22Var.b();
        int a2 = k22Var.a();
        if (b2 >= 0 && b2 < a2) {
            for (int i2 = 0; i2 < 30; i2++) {
                int i3 = ((i2 / 2) * (i2 % 2 == 1 ? -1 : 1)) + b2;
                if (i3 >= 0 && i3 < k22Var.a() && (b = j22Var.a().b(i3)) != -1) {
                    return b + k22Var2.b();
                }
            }
        }
        return jc2.g(i, jc2.j(0, k22Var2.d()));
    }
}
